package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SilenceSkippingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    private static final int AVOID_TRUNCATION_FACTOR = 1000;
    public static final long DEFAULT_MAX_SILENCE_TO_KEEP_DURATION_US = 2000000;
    public static final long DEFAULT_MINIMUM_SILENCE_DURATION_US = 100000;
    public static final int DEFAULT_MIN_VOLUME_TO_KEEP_PERCENTAGE = 10;

    @Deprecated
    public static final long DEFAULT_PADDING_SILENCE_US = 20000;
    public static final float DEFAULT_SILENCE_RETENTION_RATIO = 0.2f;
    public static final short DEFAULT_SILENCE_THRESHOLD_LEVEL = 1024;
    private static final int DO_NOT_CHANGE_VOLUME = 3;
    private static final int FADE_IN = 2;
    private static final int FADE_OUT = 0;
    private static final int MUTE = 1;
    private static final int STATE_NOISY = 0;
    private static final int STATE_SHORTENING_SILENCE = 1;
    private int bytesPerFrame;
    private byte[] contiguousOutputBuffer;
    private boolean enabled;
    private final long maxSilenceToKeepDurationUs;
    private byte[] maybeSilenceBuffer;
    private int maybeSilenceBufferContentsSize;
    private int maybeSilenceBufferStartIndex;
    private final int minVolumeToKeepPercentageWhenMuting;
    private final long minimumSilenceDurationUs;
    private int outputSilenceFramesSinceNoise;
    private final float silenceRetentionRatio;
    private final short silenceThresholdLevel;
    private long skippedFrames;
    private int state;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SilenceSkippingAudioProcessor() {
        this(DEFAULT_MINIMUM_SILENCE_DURATION_US, 0.2f, DEFAULT_MAX_SILENCE_TO_KEEP_DURATION_US, 10, DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int alignToBytePerFrameBoundary(int i4) {
        int i5 = this.bytesPerFrame;
        return (i4 / i5) * i5;
    }

    private int calculateFadeInPercentage(int i4, int i5) {
        int i6 = this.minVolumeToKeepPercentageWhenMuting;
        return ((((i4 * 1000) * (100 - i6)) / i5) / 1000) + i6;
    }

    private int calculateFadeOutPercentage(int i4, int i5) {
        return ((((i4 * 1000) / i5) * (this.minVolumeToKeepPercentageWhenMuting - 100)) / 1000) + 100;
    }

    private int calculateShortenedSilenceLength(int i4) {
        int iDurationUsToFrames = ((durationUsToFrames(this.maxSilenceToKeepDurationUs) - this.outputSilenceFramesSinceNoise) * this.bytesPerFrame) - (this.maybeSilenceBuffer.length / 2);
        Assertions.checkState(iDurationUsToFrames >= 0);
        return alignToBytePerFrameBoundary(Math.min((i4 * this.silenceRetentionRatio) + 0.5f, iDurationUsToFrames));
    }

    private int durationUsToFrames(long j4) {
        return (int) ((j4 * ((long) this.inputAudioFormat.sampleRate)) / 1000000);
    }

    private int findNoiseLimit(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (isNoise(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i4 = this.bytesPerFrame;
                return ((iLimit / i4) * i4) + i4;
            }
        }
        return byteBuffer.position();
    }

    private int findNoisePosition(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (isNoise(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i4 = this.bytesPerFrame;
                return (iPosition / i4) * i4;
            }
        }
        return byteBuffer.limit();
    }

    private boolean isNoise(byte b4, byte b5) {
        return Math.abs(twoByteSampleToInt(b4, b5)) > this.silenceThresholdLevel;
    }

    private void modifyVolume(byte[] bArr, int i4, int i5) {
        if (i5 == 3) {
            return;
        }
        for (int i6 = 0; i6 < i4; i6 += 2) {
            sampleIntToTwoBigEndianBytes(bArr, i6, (twoByteSampleToInt(bArr[i6 + 1], bArr[i6]) * (i5 == 0 ? calculateFadeOutPercentage(i6, i4 - 1) : i5 == 2 ? calculateFadeInPercentage(i6, i4 - 1) : this.minVolumeToKeepPercentageWhenMuting)) / 100);
        }
    }

    private void output(ByteBuffer byteBuffer) {
        replaceOutputBuffer(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void outputRange(byte[] bArr, int i4, int i5) {
        Assertions.checkArgument(i4 % this.bytesPerFrame == 0, "byteOutput size is not aligned to frame size " + i4);
        modifyVolume(bArr, i4, i5);
        replaceOutputBuffer(i4).put(bArr, 0, i4).flip();
    }

    private void outputShortenedSilenceBuffer(boolean z3) {
        int length;
        int iCalculateShortenedSilenceLength;
        int i4 = this.maybeSilenceBufferContentsSize;
        byte[] bArr = this.maybeSilenceBuffer;
        if (i4 == bArr.length || z3) {
            if (this.outputSilenceFramesSinceNoise == 0) {
                if (z3) {
                    outputSilence(i4, 3);
                    length = i4;
                } else {
                    Assertions.checkState(i4 >= bArr.length / 2);
                    length = this.maybeSilenceBuffer.length / 2;
                    outputSilence(length, 0);
                }
                iCalculateShortenedSilenceLength = length;
            } else if (z3) {
                int length2 = i4 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iCalculateShortenedSilenceLength2 = calculateShortenedSilenceLength(length2) + (this.maybeSilenceBuffer.length / 2);
                outputSilence(iCalculateShortenedSilenceLength2, 2);
                iCalculateShortenedSilenceLength = iCalculateShortenedSilenceLength2;
                length = length3;
            } else {
                length = i4 - (bArr.length / 2);
                iCalculateShortenedSilenceLength = calculateShortenedSilenceLength(length);
                outputSilence(iCalculateShortenedSilenceLength, 1);
            }
            Assertions.checkState(length % this.bytesPerFrame == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            Assertions.checkState(i4 >= iCalculateShortenedSilenceLength);
            this.maybeSilenceBufferContentsSize -= length;
            int i5 = this.maybeSilenceBufferStartIndex + length;
            this.maybeSilenceBufferStartIndex = i5;
            this.maybeSilenceBufferStartIndex = i5 % this.maybeSilenceBuffer.length;
            int i6 = this.outputSilenceFramesSinceNoise;
            int i7 = this.bytesPerFrame;
            this.outputSilenceFramesSinceNoise = (iCalculateShortenedSilenceLength / i7) + i6;
            this.skippedFrames += (long) ((length - iCalculateShortenedSilenceLength) / i7);
        }
    }

    private void outputSilence(int i4, int i5) {
        if (i4 == 0) {
            return;
        }
        Assertions.checkArgument(this.maybeSilenceBufferContentsSize >= i4);
        if (i5 == 2) {
            int i6 = this.maybeSilenceBufferStartIndex;
            int i7 = this.maybeSilenceBufferContentsSize;
            int i8 = i6 + i7;
            byte[] bArr = this.maybeSilenceBuffer;
            if (i8 <= bArr.length) {
                System.arraycopy(bArr, (i6 + i7) - i4, this.contiguousOutputBuffer, 0, i4);
            } else {
                int length = i7 - (bArr.length - i6);
                if (length >= i4) {
                    System.arraycopy(bArr, length - i4, this.contiguousOutputBuffer, 0, i4);
                } else {
                    int i9 = i4 - length;
                    System.arraycopy(bArr, bArr.length - i9, this.contiguousOutputBuffer, 0, i9);
                    System.arraycopy(this.maybeSilenceBuffer, 0, this.contiguousOutputBuffer, i9, length);
                }
            }
        } else {
            int i10 = this.maybeSilenceBufferStartIndex;
            int i11 = i10 + i4;
            byte[] bArr2 = this.maybeSilenceBuffer;
            if (i11 <= bArr2.length) {
                System.arraycopy(bArr2, i10, this.contiguousOutputBuffer, 0, i4);
            } else {
                int length2 = bArr2.length - i10;
                System.arraycopy(bArr2, i10, this.contiguousOutputBuffer, 0, length2);
                System.arraycopy(this.maybeSilenceBuffer, 0, this.contiguousOutputBuffer, length2, i4 - length2);
            }
        }
        Assertions.checkArgument(i4 % this.bytesPerFrame == 0, "sizeToOutput is not aligned to frame size: " + i4);
        Assertions.checkState(this.maybeSilenceBufferStartIndex < this.maybeSilenceBuffer.length);
        outputRange(this.contiguousOutputBuffer, i4, i5);
    }

    private void processNoisy(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.maybeSilenceBuffer.length));
        int iFindNoiseLimit = findNoiseLimit(byteBuffer);
        if (iFindNoiseLimit == byteBuffer.position()) {
            this.state = 1;
        } else {
            byteBuffer.limit(Math.min(iFindNoiseLimit, byteBuffer.capacity()));
            output(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void sampleIntToTwoBigEndianBytes(byte[] bArr, int i4, int i5) {
        if (i5 >= 32767) {
            bArr[i4] = -1;
            bArr[i4 + 1] = 127;
        } else if (i5 <= -32768) {
            bArr[i4] = 0;
            bArr[i4 + 1] = -128;
        } else {
            bArr[i4] = (byte) (i5 & 255);
            bArr[i4 + 1] = (byte) (i5 >> 8);
        }
    }

    private void shortenSilenceSilenceUntilNoise(ByteBuffer byteBuffer) {
        int length;
        int i4;
        Assertions.checkState(this.maybeSilenceBufferStartIndex < this.maybeSilenceBuffer.length);
        int iLimit = byteBuffer.limit();
        int iFindNoisePosition = findNoisePosition(byteBuffer);
        int iPosition = iFindNoisePosition - byteBuffer.position();
        int i5 = this.maybeSilenceBufferStartIndex;
        int i6 = this.maybeSilenceBufferContentsSize;
        int i7 = i5 + i6;
        byte[] bArr = this.maybeSilenceBuffer;
        if (i7 < bArr.length) {
            length = bArr.length - (i6 + i5);
            i4 = i5 + i6;
        } else {
            int length2 = i6 - (bArr.length - i5);
            length = i5 - length2;
            i4 = length2;
        }
        boolean z3 = iFindNoisePosition < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.maybeSilenceBuffer, i4, iMin);
        int i8 = this.maybeSilenceBufferContentsSize + iMin;
        this.maybeSilenceBufferContentsSize = i8;
        Assertions.checkState(i8 <= this.maybeSilenceBuffer.length);
        boolean z4 = z3 && iPosition < length;
        outputShortenedSilenceBuffer(z4);
        if (z4) {
            this.state = 0;
            this.outputSilenceFramesSinceNoise = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int twoByteSampleToInt(byte b4, byte b5) {
        return (b4 << 8) | (b5 & 255);
    }

    public long getSkippedFrames() {
        return this.skippedFrames;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive() && this.enabled;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.encoding == 2) {
            return audioFormat.sampleRate == -1 ? AudioProcessor.AudioFormat.NOT_SET : audioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onFlush() {
        if (isActive()) {
            this.bytesPerFrame = this.inputAudioFormat.channelCount * 2;
            int iAlignToBytePerFrameBoundary = alignToBytePerFrameBoundary(durationUsToFrames(this.minimumSilenceDurationUs) / 2) * 2;
            if (this.maybeSilenceBuffer.length != iAlignToBytePerFrameBoundary) {
                this.maybeSilenceBuffer = new byte[iAlignToBytePerFrameBoundary];
                this.contiguousOutputBuffer = new byte[iAlignToBytePerFrameBoundary];
            }
        }
        this.state = 0;
        this.skippedFrames = 0L;
        this.outputSilenceFramesSinceNoise = 0;
        this.maybeSilenceBufferStartIndex = 0;
        this.maybeSilenceBufferContentsSize = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
        if (this.maybeSilenceBufferContentsSize > 0) {
            outputShortenedSilenceBuffer(true);
            this.outputSilenceFramesSinceNoise = 0;
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onReset() {
        this.enabled = false;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        this.maybeSilenceBuffer = bArr;
        this.contiguousOutputBuffer = bArr;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !hasPendingOutput()) {
            int i4 = this.state;
            if (i4 == 0) {
                processNoisy(byteBuffer);
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException();
                }
                shortenSilenceSilenceUntilNoise(byteBuffer);
            }
        }
    }

    public void setEnabled(boolean z3) {
        this.enabled = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public SilenceSkippingAudioProcessor(long j4, long j5, short s3) {
        this(j4, j5 / j4, j4, 0, s3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private int alignToBytePerFrameBoundary(float f4) {
        return alignToBytePerFrameBoundary((int) f4);
    }

    public SilenceSkippingAudioProcessor(long j4, float f4, long j5, int i4, short s3) {
        boolean z3 = false;
        this.outputSilenceFramesSinceNoise = 0;
        this.maybeSilenceBufferStartIndex = 0;
        this.maybeSilenceBufferContentsSize = 0;
        if (f4 >= 0.0f && f4 <= 1.0f) {
            z3 = true;
        }
        Assertions.checkArgument(z3);
        this.minimumSilenceDurationUs = j4;
        this.silenceRetentionRatio = f4;
        this.maxSilenceToKeepDurationUs = j5;
        this.minVolumeToKeepPercentageWhenMuting = i4;
        this.silenceThresholdLevel = s3;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        this.maybeSilenceBuffer = bArr;
        this.contiguousOutputBuffer = bArr;
    }
}
