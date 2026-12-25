package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int BYTES_PER_SAMPLE = 2;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private double accumulatedSpeedAdjustmentError;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int i4, int i5, float f4, float f5, int i6) {
        this.inputSampleRateHz = i4;
        this.channelCount = i5;
        this.speed = f4;
        this.pitch = f5;
        this.rate = i4 / i6;
        this.minPeriod = i4 / MAXIMUM_PITCH;
        int i7 = i4 / MINIMUM_PITCH;
        this.maxPeriod = i7;
        int i8 = i7 * 2;
        this.maxRequiredFrameCount = i8;
        this.downSampleBuffer = new short[i8];
        this.inputBuffer = new short[i8 * i5];
        this.outputBuffer = new short[i8 * i5];
        this.pitchBuffer = new short[i8 * i5];
    }

    private void adjustRate(float f4, int i4) {
        int i5;
        int i6;
        if (this.outputFrameCount == i4) {
            return;
        }
        int i7 = this.inputSampleRateHz;
        long j4 = (long) (i7 / f4);
        long j5 = i7;
        while (j4 != 0 && j5 != 0 && j4 % 2 == 0 && j5 % 2 == 0) {
            j4 /= 2;
            j5 /= 2;
        }
        moveNewSamplesToPitchBuffer(i4);
        int i8 = 0;
        while (true) {
            int i9 = this.pitchFrameCount;
            if (i8 >= i9 - 1) {
                removePitchFrames(i9 - 1);
                return;
            }
            while (true) {
                i5 = this.oldRatePosition;
                long j6 = ((long) (i5 + 1)) * j4;
                i6 = this.newRatePosition;
                if (j6 <= ((long) i6) * j5) {
                    break;
                }
                this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                int i10 = 0;
                while (true) {
                    int i11 = this.channelCount;
                    if (i10 < i11) {
                        this.outputBuffer[(this.outputFrameCount * i11) + i10] = interpolate(this.pitchBuffer, (i11 * i8) + i10, j5, j4);
                        i10++;
                    }
                }
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            int i12 = i5 + 1;
            this.oldRatePosition = i12;
            if (i12 == j5) {
                this.oldRatePosition = 0;
                Assertions.checkState(((long) i6) == j4);
                this.newRatePosition = 0;
            }
            i8++;
        }
    }

    private void changeSpeed(double d4) {
        int iInsertPitchPeriod;
        int i4 = this.inputFrameCount;
        if (i4 < this.maxRequiredFrameCount) {
            return;
        }
        int iSkipPitchPeriod = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iInsertPitchPeriod = copyInputToOutput(iSkipPitchPeriod);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, iSkipPitchPeriod);
                if (d4 > 1.0d) {
                    iSkipPitchPeriod = iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, iSkipPitchPeriod, d4, iFindPitchPeriod) + iSkipPitchPeriod;
                } else {
                    iInsertPitchPeriod = insertPitchPeriod(this.inputBuffer, iSkipPitchPeriod, d4, iFindPitchPeriod);
                }
            }
            iSkipPitchPeriod += iInsertPitchPeriod;
        } while (this.maxRequiredFrameCount + iSkipPitchPeriod <= i4);
        removeProcessedInputFrames(iSkipPitchPeriod);
    }

    private int copyInputToOutput(int i4) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, i4, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i4, int i5) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i5);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i6 = this.channelCount;
        System.arraycopy(sArr, i4 * i6, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i6, i6 * i5);
        this.outputFrameCount += i5;
    }

    private void downSampleInput(short[] sArr, int i4, int i5) {
        int i6 = this.maxRequiredFrameCount / i5;
        int i7 = this.channelCount;
        int i8 = i5 * i7;
        int i9 = i4 * i7;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                i11 += sArr[(i10 * i8) + i9 + i12];
            }
            this.downSampleBuffer[i10] = (short) (i11 / i8);
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i4, int i5) {
        int length = sArr.length;
        int i6 = this.channelCount;
        int i7 = length / i6;
        return i4 + i5 <= i7 ? sArr : Arrays.copyOf(sArr, (((i7 * 3) / 2) + i5) * i6);
    }

    private int findPitchPeriod(short[] sArr, int i4) {
        int iFindPitchPeriodInRange;
        int i5 = this.inputSampleRateHz;
        int i6 = i5 > AMDF_FREQUENCY ? i5 / AMDF_FREQUENCY : 1;
        if (this.channelCount == 1 && i6 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i4, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(sArr, i4, i6);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i6, this.maxPeriod / i6);
            if (i6 != 1) {
                int i7 = iFindPitchPeriodInRange2 * i6;
                int i8 = i6 * 4;
                int i9 = i7 - i8;
                int i10 = i7 + i8;
                int i11 = this.minPeriod;
                if (i9 < i11) {
                    i9 = i11;
                }
                int i12 = this.maxPeriod;
                if (i10 > i12) {
                    i10 = i12;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i4, i9, i10);
                } else {
                    downSampleInput(sArr, i4, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i9, i10);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i13 = previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i13;
    }

    private int findPitchPeriodInRange(short[] sArr, int i4, int i5, int i6) {
        int i7 = i4 * this.channelCount;
        int i8 = 255;
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        while (i5 <= i6) {
            int iAbs = 0;
            for (int i12 = 0; i12 < i5; i12++) {
                iAbs += Math.abs(sArr[i7 + i12] - sArr[(i7 + i5) + i12]);
            }
            if (iAbs * i10 < i9 * i5) {
                i10 = i5;
                i9 = iAbs;
            }
            if (iAbs * i8 > i11 * i5) {
                i8 = i5;
                i11 = iAbs;
            }
            i5++;
        }
        this.minDiff = i9 / i10;
        this.maxDiff = i11 / i8;
        return i10;
    }

    private int insertPitchPeriod(short[] sArr, int i4, double d4, int i5) {
        int i6;
        if (d4 < 0.5d) {
            double d5 = ((((double) i5) * d4) / (1.0d - d4)) + this.accumulatedSpeedAdjustmentError;
            int iRound = (int) Math.round(d5);
            this.accumulatedSpeedAdjustmentError = d5 - ((double) iRound);
            i6 = iRound;
        } else {
            double d6 = ((((2.0d * d4) - 1.0d) * ((double) i5)) / (1.0d - d4)) + this.accumulatedSpeedAdjustmentError;
            int iRound2 = (int) Math.round(d6);
            this.remainingInputToCopyFrameCount = iRound2;
            this.accumulatedSpeedAdjustmentError = d6 - ((double) iRound2);
            i6 = i5;
        }
        int i7 = i5 + i6;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i7);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i8 = this.channelCount;
        System.arraycopy(sArr, i4 * i8, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i8, i8 * i5);
        overlapAdd(i6, this.channelCount, this.outputBuffer, this.outputFrameCount + i5, sArr, i4 + i5, sArr, i4);
        this.outputFrameCount += i7;
        return i6;
    }

    private short interpolate(short[] sArr, int i4, long j4, long j5) {
        short s3 = sArr[i4];
        short s4 = sArr[i4 + this.channelCount];
        long j6 = ((long) this.newRatePosition) * j4;
        int i5 = this.oldRatePosition;
        long j7 = ((long) i5) * j5;
        long j8 = ((long) (i5 + 1)) * j5;
        long j9 = j8 - j6;
        long j10 = j8 - j7;
        return (short) ((((j10 - j9) * ((long) s4)) + (((long) s3) * j9)) / j10);
    }

    private void moveNewSamplesToPitchBuffer(int i4) {
        int i5 = this.outputFrameCount - i4;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i5);
        this.pitchBuffer = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.outputBuffer;
        int i6 = this.channelCount;
        System.arraycopy(sArr, i4 * i6, sArrEnsureSpaceForAdditionalFrames, this.pitchFrameCount * i6, i6 * i5);
        this.outputFrameCount = i4;
        this.pitchFrameCount += i5;
    }

    private static void overlapAdd(int i4, int i5, short[] sArr, int i6, short[] sArr2, int i7, short[] sArr3, int i8) {
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i6 * i5) + i9;
            int i11 = (i8 * i5) + i9;
            int i12 = (i7 * i5) + i9;
            for (int i13 = 0; i13 < i4; i13++) {
                sArr[i10] = (short) (((sArr3[i11] * i13) + ((i4 - i13) * sArr2[i12])) / i4);
                i10 += i5;
                i12 += i5;
                i11 += i5;
            }
        }
    }

    private boolean previousPeriodBetter(int i4, int i5) {
        return i4 != 0 && this.prevPeriod != 0 && i5 <= i4 * 3 && i4 * 2 > this.prevMinDiff * 3;
    }

    private void processStreamInput() {
        int i4 = this.outputFrameCount;
        float f4 = this.speed;
        float f5 = this.pitch;
        double d4 = f4 / f5;
        float f6 = this.rate * f5;
        if (d4 > 1.00001d || d4 < 0.99999d) {
            changeSpeed(d4);
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f6 != 1.0f) {
            adjustRate(f6, i4);
        }
    }

    private void removePitchFrames(int i4) {
        if (i4 == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        int i5 = this.channelCount;
        System.arraycopy(sArr, i4 * i5, sArr, 0, (this.pitchFrameCount - i4) * i5);
        this.pitchFrameCount -= i4;
    }

    private void removeProcessedInputFrames(int i4) {
        int i5 = this.inputFrameCount - i4;
        short[] sArr = this.inputBuffer;
        int i6 = this.channelCount;
        System.arraycopy(sArr, i4 * i6, sArr, 0, i6 * i5);
        this.inputFrameCount = i5;
    }

    private int skipPitchPeriod(short[] sArr, int i4, double d4, int i5) {
        int iRound;
        if (d4 >= 2.0d) {
            double d5 = (((double) i5) / (d4 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
            iRound = (int) Math.round(d5);
            this.accumulatedSpeedAdjustmentError = d5 - ((double) iRound);
        } else {
            double d6 = (((2.0d - d4) * ((double) i5)) / (d4 - 1.0d)) + this.accumulatedSpeedAdjustmentError;
            int iRound2 = (int) Math.round(d6);
            this.remainingInputToCopyFrameCount = iRound2;
            this.accumulatedSpeedAdjustmentError = d6 - ((double) iRound2);
            iRound = i5;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, iRound);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(iRound, this.channelCount, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount, sArr, i4, sArr, i4 + i5);
        this.outputFrameCount += iRound;
        return iRound;
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
        this.accumulatedSpeedAdjustmentError = 0.0d;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * iMin);
        int i4 = this.outputFrameCount - iMin;
        this.outputFrameCount = i4;
        short[] sArr = this.outputBuffer;
        int i5 = this.channelCount;
        System.arraycopy(sArr, iMin * i5, sArr, 0, i4 * i5);
    }

    public int getOutputSize() {
        return this.outputFrameCount * this.channelCount * 2;
    }

    public int getPendingInputBytes() {
        return this.inputFrameCount * this.channelCount * 2;
    }

    public void queueEndOfStream() {
        int i4;
        int i5 = this.inputFrameCount;
        float f4 = this.speed;
        float f5 = this.pitch;
        double d4 = f4 / f5;
        double d5 = this.rate * f5;
        int i6 = this.remainingInputToCopyFrameCount;
        int i7 = this.outputFrameCount + ((int) ((((((((double) (i5 - i6)) / d4) + ((double) i6)) + this.accumulatedSpeedAdjustmentError) + ((double) this.pitchFrameCount)) / d5) + 0.5d));
        this.accumulatedSpeedAdjustmentError = 0.0d;
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, i5, (this.maxRequiredFrameCount * 2) + i5);
        int i8 = 0;
        while (true) {
            i4 = this.maxRequiredFrameCount;
            int i9 = this.channelCount;
            if (i8 >= i4 * 2 * i9) {
                break;
            }
            this.inputBuffer[(i9 * i5) + i8] = 0;
            i8++;
        }
        this.inputFrameCount = (i4 * 2) + this.inputFrameCount;
        processStreamInput();
        if (this.outputFrameCount > i7) {
            this.outputFrameCount = i7;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i4 = this.channelCount;
        int i5 = iRemaining / i4;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, i5);
        this.inputBuffer = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.inputFrameCount * this.channelCount, ((i4 * i5) * 2) / 2);
        this.inputFrameCount += i5;
        processStreamInput();
    }
}
