package androidx.media3.common.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AudioMixingUtil {
    private static final float FLOAT_PCM_MAX_VALUE = 1.0f;
    private static final float FLOAT_PCM_MIN_VALUE = -1.0f;

    private AudioMixingUtil() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean canMix(AudioProcessor.AudioFormat audioFormat) {
        if (audioFormat.sampleRate == -1 || audioFormat.channelCount == -1) {
            return false;
        }
        int i4 = audioFormat.encoding;
        return i4 == 2 || i4 == 4;
    }

    private static float floatSampleToInt16Pcm(float f4) {
        return Util.constrainValue(f4 * (f4 < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
    }

    private static float getPcmSample(ByteBuffer byteBuffer, boolean z3, boolean z4) {
        if (z4) {
            return z3 ? byteBuffer.getShort() : floatSampleToInt16Pcm(byteBuffer.getFloat());
        }
        return z3 ? int16SampleToFloatPcm(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    private static float int16SampleToFloatPcm(short s3) {
        return s3 / (s3 < 0 ? 32768 : 32767);
    }

    public static ByteBuffer mix(ByteBuffer byteBuffer, AudioProcessor.AudioFormat audioFormat, ByteBuffer byteBuffer2, AudioProcessor.AudioFormat audioFormat2, ChannelMixingMatrix channelMixingMatrix, int i4, boolean z3, boolean z4) {
        boolean z5 = audioFormat.encoding == 2;
        boolean z6 = audioFormat2.encoding == 2;
        int inputChannelCount = channelMixingMatrix.getInputChannelCount();
        int outputChannelCount = channelMixingMatrix.getOutputChannelCount();
        float[] fArr = new float[inputChannelCount];
        float[] fArr2 = new float[outputChannelCount];
        for (int i5 = 0; i5 < i4; i5++) {
            if (z3) {
                int iPosition = byteBuffer2.position();
                for (int i6 = 0; i6 < outputChannelCount; i6++) {
                    fArr2[i6] = getPcmSample(byteBuffer2, z6, z6);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i7 = 0; i7 < inputChannelCount; i7++) {
                fArr[i7] = getPcmSample(byteBuffer, z5, z6);
            }
            for (int i8 = 0; i8 < outputChannelCount; i8++) {
                for (int i9 = 0; i9 < inputChannelCount; i9++) {
                    fArr2[i8] = (channelMixingMatrix.getMixingCoefficient(i9, i8) * fArr[i9]) + fArr2[i8];
                }
                if (z6) {
                    byteBuffer2.putShort((short) Util.constrainValue(fArr2[i8], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z4 ? Util.constrainValue(fArr2[i8], FLOAT_PCM_MIN_VALUE, 1.0f) : fArr2[i8]);
                }
                fArr2[i8] = 0.0f;
            }
        }
        return byteBuffer2;
    }

    public static boolean canMix(AudioProcessor.AudioFormat audioFormat, AudioProcessor.AudioFormat audioFormat2) {
        return audioFormat.sampleRate == audioFormat2.sampleRate && canMix(audioFormat) && canMix(audioFormat2);
    }
}
