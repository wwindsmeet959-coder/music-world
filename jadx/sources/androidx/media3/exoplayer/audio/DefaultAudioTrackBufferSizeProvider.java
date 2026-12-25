package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {
    private static final int AC3_BUFFER_MULTIPLICATION_FACTOR = 2;
    private static final int DTSHD_BUFFER_MULTIPLICATION_FACTOR = 4;
    private static final int MAX_PCM_BUFFER_DURATION_US = 750000;
    private static final int MIN_PCM_BUFFER_DURATION_US = 250000;
    private static final int OFFLOAD_BUFFER_DURATION_US = 50000000;
    private static final int PASSTHROUGH_BUFFER_DURATION_US = 250000;
    private static final int PCM_BUFFER_MULTIPLICATION_FACTOR = 4;
    public final int ac3BufferMultiplicationFactor;
    public final int dtshdBufferMultiplicationFactor;
    protected final int maxPcmBufferDurationUs;
    protected final int minPcmBufferDurationUs;
    protected final int offloadBufferDurationUs;
    protected final int passthroughBufferDurationUs;
    protected final int pcmBufferMultiplicationFactor;

    public static class Builder {
        private int minPcmBufferDurationUs = 250000;
        private int maxPcmBufferDurationUs = DefaultAudioTrackBufferSizeProvider.MAX_PCM_BUFFER_DURATION_US;
        private int pcmBufferMultiplicationFactor = 4;
        private int passthroughBufferDurationUs = 250000;
        private int offloadBufferDurationUs = DefaultAudioTrackBufferSizeProvider.OFFLOAD_BUFFER_DURATION_US;
        private int ac3BufferMultiplicationFactor = 2;
        private int dtshdBufferMultiplicationFactor = 4;

        public DefaultAudioTrackBufferSizeProvider build() {
            return new DefaultAudioTrackBufferSizeProvider(this);
        }

        @CanIgnoreReturnValue
        public Builder setAc3BufferMultiplicationFactor(int i4) {
            this.ac3BufferMultiplicationFactor = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDtshdBufferMultiplicationFactor(int i4) {
            this.dtshdBufferMultiplicationFactor = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMaxPcmBufferDurationUs(int i4) {
            this.maxPcmBufferDurationUs = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMinPcmBufferDurationUs(int i4) {
            this.minPcmBufferDurationUs = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOffloadBufferDurationUs(int i4) {
            this.offloadBufferDurationUs = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPassthroughBufferDurationUs(int i4) {
            this.passthroughBufferDurationUs = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPcmBufferMultiplicationFactor(int i4) {
            this.pcmBufferMultiplicationFactor = i4;
            return this;
        }
    }

    public DefaultAudioTrackBufferSizeProvider(Builder builder) {
        this.minPcmBufferDurationUs = builder.minPcmBufferDurationUs;
        this.maxPcmBufferDurationUs = builder.maxPcmBufferDurationUs;
        this.pcmBufferMultiplicationFactor = builder.pcmBufferMultiplicationFactor;
        this.passthroughBufferDurationUs = builder.passthroughBufferDurationUs;
        this.offloadBufferDurationUs = builder.offloadBufferDurationUs;
        this.ac3BufferMultiplicationFactor = builder.ac3BufferMultiplicationFactor;
        this.dtshdBufferMultiplicationFactor = builder.dtshdBufferMultiplicationFactor;
    }

    public static int durationUsToBytes(int i4, int i5, int i6) {
        return E1.b.x(((((long) i4) * ((long) i5)) * ((long) i6)) / 1000000);
    }

    public static int getMaximumEncodedRateBytesPerSecond(int i4) {
        if (i4 == 20) {
            return OpusUtil.MAX_BYTES_PER_SECOND;
        }
        if (i4 == 30) {
            return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
        }
        switch (i4) {
            case 5:
                return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
                return 768000;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return 7000;
            default:
                switch (i4) {
                    case 14:
                        return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
                    case 15:
                        return 8000;
                    case 16:
                        return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
                    case 17:
                        return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public int get1xBufferSizeInBytes(int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i6 == 0) {
            return getPcmBufferSizeInBytes(i4, i8, i7);
        }
        if (i6 == 1) {
            return getOffloadBufferSizeInBytes(i5);
        }
        if (i6 == 2) {
            return getPassthroughBufferSizeInBytes(i5, i9);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioTrackBufferSizeProvider
    public int getBufferSizeInBytes(int i4, int i5, int i6, int i7, int i8, int i9, double d4) {
        return (((Math.max(i4, (int) (((double) get1xBufferSizeInBytes(i4, i5, i6, i7, i8, i9)) * d4)) + i7) - 1) / i7) * i7;
    }

    public int getOffloadBufferSizeInBytes(int i4) {
        return E1.b.x((((long) this.offloadBufferDurationUs) * ((long) getMaximumEncodedRateBytesPerSecond(i4))) / 1000000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0021, please report this as an issue */
    public int getPassthroughBufferSizeInBytes(int i4, int i5) {
        int i6;
        int maximumEncodedRateBytesPerSecond;
        RoundingMode roundingMode;
        int i7;
        int i8;
        int iAbs;
        boolean z3;
        int i9 = this.passthroughBufferDurationUs;
        if (i4 != 5) {
            if (i4 == 8) {
                i6 = this.dtshdBufferMultiplicationFactor;
            }
            if (i5 != -1) {
                roundingMode = RoundingMode.CEILING;
                roundingMode.getClass();
                maximumEncodedRateBytesPerSecond = i5 / 8;
                i7 = i5 - (8 * maximumEncodedRateBytesPerSecond);
                if (i7 != 0) {
                    i8 = ((i5 ^ 8) >> 31) | 1;
                    switch (p007b2.c.f7080a[roundingMode.ordinal()]) {
                        case 1:
                            if (i7 != 0) {
                                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                            }
                            break;
                        case 2:
                            break;
                        case 3:
                            if (i8 < 0) {
                                maximumEncodedRateBytesPerSecond += i8;
                            }
                            break;
                        case 4:
                            maximumEncodedRateBytesPerSecond += i8;
                            break;
                        case 5:
                            if (i8 > 0) {
                                maximumEncodedRateBytesPerSecond += i8;
                            }
                            break;
                        case 6:
                        case 7:
                        case 8:
                            int iAbs2 = Math.abs(i7);
                            iAbs = iAbs2 - (Math.abs(8) - iAbs2);
                            if (iAbs == 0) {
                                if (iAbs > 0) {
                                    maximumEncodedRateBytesPerSecond += i8;
                                }
                            } else if (roundingMode == RoundingMode.HALF_UP) {
                                if (roundingMode == RoundingMode.HALF_EVEN) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 & ((maximumEncodedRateBytesPerSecond & 1) != 0)) {
                                    maximumEncodedRateBytesPerSecond += i8;
                                }
                            } else {
                                maximumEncodedRateBytesPerSecond += i8;
                            }
                            break;
                        default:
                            throw new AssertionError();
                    }
                }
            } else {
                maximumEncodedRateBytesPerSecond = getMaximumEncodedRateBytesPerSecond(i4);
            }
            return E1.b.x((((long) i9) * ((long) maximumEncodedRateBytesPerSecond)) / 1000000);
        }
        i6 = this.ac3BufferMultiplicationFactor;
        i9 *= i6;
        if (i5 != -1) {
            roundingMode = RoundingMode.CEILING;
            roundingMode.getClass();
            maximumEncodedRateBytesPerSecond = i5 / 8;
            i7 = i5 - (8 * maximumEncodedRateBytesPerSecond);
            if (i7 != 0) {
                i8 = ((i5 ^ 8) >> 31) | 1;
                switch (p007b2.c.f7080a[roundingMode.ordinal()]) {
                    case 1:
                        if (i7 != 0) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                        break;
                    case 2:
                        break;
                    case 3:
                        if (i8 < 0) {
                            maximumEncodedRateBytesPerSecond += i8;
                        }
                        break;
                    case 4:
                        maximumEncodedRateBytesPerSecond += i8;
                        break;
                    case 5:
                        if (i8 > 0) {
                            maximumEncodedRateBytesPerSecond += i8;
                        }
                        break;
                    case 6:
                    case 7:
                    case 8:
                        int iAbs3 = Math.abs(i7);
                        iAbs = iAbs3 - (Math.abs(8) - iAbs3);
                        if (iAbs == 0) {
                            if (iAbs > 0) {
                                maximumEncodedRateBytesPerSecond += i8;
                            }
                        } else if (roundingMode == RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3 & ((maximumEncodedRateBytesPerSecond & 1) != 0)) {
                                maximumEncodedRateBytesPerSecond += i8;
                            }
                        } else {
                            maximumEncodedRateBytesPerSecond += i8;
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            }
        } else {
            maximumEncodedRateBytesPerSecond = getMaximumEncodedRateBytesPerSecond(i4);
        }
        return E1.b.x((((long) i9) * ((long) maximumEncodedRateBytesPerSecond)) / 1000000);
    }

    public int getPcmBufferSizeInBytes(int i4, int i5, int i6) {
        return Util.constrainValue(i4 * this.pcmBufferMultiplicationFactor, durationUsToBytes(this.minPcmBufferDurationUs, i5, i6), durationUsToBytes(this.maxPcmBufferDurationUs, i5, i6));
    }
}
