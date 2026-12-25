package androidx.media3.extractor;

import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class MpegAudioUtil {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {44100, OpusUtil.SAMPLE_RATE, 32000};
    private static final int[] BITRATE_V1_L1 = {32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] BITRATE_V2_L1 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] BITRATE_V1_L2 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
    public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
    private static final int[] BITRATE_V1_L3 = {32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
    private static final int[] BITRATE_V2 = {8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};

    public static final class Header {
        public int bitrate;
        public int channels;
        public int frameSize;
        public String mimeType;
        public int sampleRate;
        public int samplesPerFrame;
        public int version;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Header() {
        }

        public boolean setForHeaderData(int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            if (!MpegAudioUtil.isMagicPresent(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
                return false;
            }
            this.version = i5;
            this.mimeType = MpegAudioUtil.MIME_TYPE_BY_LAYER[3 - i6];
            int i9 = MpegAudioUtil.SAMPLING_RATE_V1[i8];
            this.sampleRate = i9;
            if (i5 == 2) {
                this.sampleRate = i9 / 2;
            } else if (i5 == 0) {
                this.sampleRate = i9 / 4;
            }
            int i10 = (i4 >>> 9) & 1;
            this.samplesPerFrame = MpegAudioUtil.getFrameSizeInSamples(i5, i6);
            if (i6 == 3) {
                int i11 = i5 == 3 ? MpegAudioUtil.BITRATE_V1_L1[i7 - 1] : MpegAudioUtil.BITRATE_V2_L1[i7 - 1];
                this.bitrate = i11;
                this.frameSize = (((i11 * 12) / this.sampleRate) + i10) * 4;
            } else {
                if (i5 == 3) {
                    int i12 = i6 == 2 ? MpegAudioUtil.BITRATE_V1_L2[i7 - 1] : MpegAudioUtil.BITRATE_V1_L3[i7 - 1];
                    this.bitrate = i12;
                    this.frameSize = ((i12 * 144) / this.sampleRate) + i10;
                } else {
                    int i13 = MpegAudioUtil.BITRATE_V2[i7 - 1];
                    this.bitrate = i13;
                    this.frameSize = (((i6 == 1 ? 72 : 144) * i13) / this.sampleRate) + i10;
                }
            }
            this.channels = ((i4 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Header(Header header) {
            this.version = header.version;
            this.mimeType = header.mimeType;
            this.frameSize = header.frameSize;
            this.sampleRate = header.sampleRate;
            this.channels = header.channels;
            this.bitrate = header.bitrate;
            this.samplesPerFrame = header.samplesPerFrame;
        }
    }

    private MpegAudioUtil() {
    }

    public static int getFrameSize(int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (!isMagicPresent(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
            return -1;
        }
        int i10 = SAMPLING_RATE_V1[i8];
        if (i5 == 2) {
            i10 /= 2;
        } else if (i5 == 0) {
            i10 /= 4;
        }
        int i11 = (i4 >>> 9) & 1;
        if (i6 == 3) {
            return ((((i5 == 3 ? BITRATE_V1_L1[i7 - 1] : BITRATE_V2_L1[i7 - 1]) * 12) / i10) + i11) * 4;
        }
        if (i5 == 3) {
            i9 = i6 == 2 ? BITRATE_V1_L2[i7 - 1] : BITRATE_V1_L3[i7 - 1];
        } else {
            i9 = BITRATE_V2[i7 - 1];
        }
        if (i5 == 3) {
            return ((i9 * 144) / i10) + i11;
        }
        return (((i6 == 1 ? 72 : 144) * i9) / i10) + i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFrameSizeInSamples(int i4, int i5) {
        if (i5 == 1) {
            if (i4 == 3) {
                return 1152;
            }
            return SAMPLES_PER_FRAME_L3_V2;
        }
        if (i5 == 2) {
            return 1152;
        }
        if (i5 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMagicPresent(int i4) {
        return (i4 & (-2097152)) == -2097152;
    }

    public static int parseMpegAudioFrameSampleCount(int i4) {
        int i5;
        int i6;
        if (!isMagicPresent(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0) {
            return -1;
        }
        int i7 = (i4 >>> 12) & 15;
        int i8 = (i4 >>> 10) & 3;
        if (i7 == 0 || i7 == 15 || i8 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i5, i6);
    }
}
