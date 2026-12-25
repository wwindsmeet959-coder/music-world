package androidx.media3.common.audio;

import B.j;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class ChannelMixingMatrix {
    private final float[] coefficients;
    private final int inputChannelCount;
    private final boolean isDiagonal;
    private final boolean isIdentity;
    private final boolean isZero;
    private final int outputChannelCount;

    public ChannelMixingMatrix(int i4, int i5, float[] fArr) {
        boolean z3 = false;
        Assertions.checkArgument(i4 > 0, "Input channel count must be positive.");
        Assertions.checkArgument(i5 > 0, "Output channel count must be positive.");
        Assertions.checkArgument(fArr.length == i4 * i5, "Coefficient array length is invalid.");
        this.inputChannelCount = i4;
        this.outputChannelCount = i5;
        this.coefficients = checkCoefficientsValid(fArr);
        int i6 = 0;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        while (i6 < i4) {
            int i7 = 0;
            while (i7 < i5) {
                float mixingCoefficient = getMixingCoefficient(i6, i7);
                boolean z7 = i6 == i7;
                if (mixingCoefficient != 1.0f && z7) {
                    z6 = false;
                }
                if (mixingCoefficient != 0.0f) {
                    z4 = false;
                    if (!z7) {
                        z5 = false;
                    }
                }
                i7++;
            }
            i6++;
        }
        this.isZero = z4;
        boolean z8 = isSquare() && z5;
        this.isDiagonal = z8;
        if (z8 && z6) {
            z3 = true;
        }
        this.isIdentity = z3;
    }

    private static float[] checkCoefficientsValid(float[] fArr) {
        for (int i4 = 0; i4 < fArr.length; i4++) {
            if (fArr[i4] < 0.0f) {
                throw new IllegalArgumentException(j.j("Coefficient at index ", " is negative.", i4));
            }
        }
        return fArr;
    }

    public static ChannelMixingMatrix create(int i4, int i5) {
        return new ChannelMixingMatrix(i4, i5, createMixingCoefficients(i4, i5));
    }

    private static float[] createMixingCoefficients(int i4, int i5) {
        if (i4 == i5) {
            return initializeIdentityMatrix(i5);
        }
        if (i4 == 1 && i5 == 2) {
            return new float[]{1.0f, 1.0f};
        }
        if (i4 == 2 && i5 == 1) {
            return new float[]{0.5f, 0.5f};
        }
        throw new UnsupportedOperationException("Default channel mixing coefficients for " + i4 + "->" + i5 + " are not yet implemented.");
    }

    private static float[] initializeIdentityMatrix(int i4) {
        float[] fArr = new float[i4 * i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[(i4 * i5) + i5] = 1.0f;
        }
        return fArr;
    }

    public int getInputChannelCount() {
        return this.inputChannelCount;
    }

    public float getMixingCoefficient(int i4, int i5) {
        return this.coefficients[(i4 * this.outputChannelCount) + i5];
    }

    public int getOutputChannelCount() {
        return this.outputChannelCount;
    }

    public boolean isDiagonal() {
        return this.isDiagonal;
    }

    public boolean isIdentity() {
        return this.isIdentity;
    }

    public boolean isSquare() {
        return this.inputChannelCount == this.outputChannelCount;
    }

    public boolean isZero() {
        return this.isZero;
    }

    public ChannelMixingMatrix scaleBy(float f4) {
        float[] fArr = new float[this.coefficients.length];
        int i4 = 0;
        while (true) {
            float[] fArr2 = this.coefficients;
            if (i4 >= fArr2.length) {
                return new ChannelMixingMatrix(this.inputChannelCount, this.outputChannelCount, fArr);
            }
            fArr[i4] = fArr2[i4] * f4;
            i4++;
        }
    }
}
