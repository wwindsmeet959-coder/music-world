package androidx.media3.extractor.mkv;

import Z1.Y;
import Z1.z0;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class MatroskaExtractor implements Extractor {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_ADD_ID_TYPE_DVCC = 1685480259;
    private static final int BLOCK_ADD_ID_TYPE_DVVC = 1685485123;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_AV1 = "V_AV1";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_FLOAT = "A_PCM/FLOAT/IEEE";
    private static final String CODEC_ID_PCM_INT_BIG = "A_PCM/INT/BIG";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String CODEC_ID_VTT = "S_TEXT/WEBVTT";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    public static final int FLAG_EMIT_RAW_SUBTITLE_DATA = 2;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_H263 = 859189832;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_ADDITIONAL = 165;
    private static final int ID_BLOCK_ADDITIONS = 30113;
    private static final int ID_BLOCK_ADDITION_MAPPING = 16868;
    private static final int ID_BLOCK_ADD_ID = 238;
    private static final int ID_BLOCK_ADD_ID_EXTRA_DATA = 16877;
    private static final int ID_BLOCK_ADD_ID_TYPE = 16871;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_BLOCK_MORE = 166;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_BITS_PER_CHANNEL = 21938;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISCARD_PADDING = 30114;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_NAME = 21358;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_POSE_PITCH = 30324;
    private static final int ID_PROJECTION_POSE_ROLL = 30325;
    private static final int ID_PROJECTION_POSE_YAW = 30323;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_PROJECTION_TYPE = 30321;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final Map<String, Integer> TRACK_NAME_TO_ROTATION_DEGREES;
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int VTT_PREFIX_END_TIMECODE_OFFSET = 25;
    private static final String VTT_TIMECODE_FORMAT = "%02d:%02d:%02d.%03d";
    private static final long VTT_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private int blockAdditionalId;
    private long blockDurationUs;
    private int blockFlags;
    private long blockGroupDiscardPaddingNs;
    private boolean blockHasReferenceBlock;
    private int blockSampleCount;
    private int blockSampleIndex;
    private int[] blockSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private boolean haveOutputSample;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final boolean parseSubtitlesDuringExtraction;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final SubtitleParser.Factory subtitleParserFactory;
    private final ParsableByteArray subtitleSample;
    private final ParsableByteArray supplementalData;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    @Deprecated
    public static final ExtractorsFactory FACTORY = new androidx.media3.extractor.a(4);
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] VTT_PREFIX = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public final class InnerEbmlProcessor implements EbmlProcessor {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private InnerEbmlProcessor() {
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void binaryElement(int i4, int i5, ExtractorInput extractorInput) throws ParserException {
            MatroskaExtractor.this.binaryElement(i4, i5, extractorInput);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i4) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void floatElement(int i4, double d4) {
            MatroskaExtractor.this.floatElement(i4, d4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public int getElementType(int i4) {
            return MatroskaExtractor.this.getElementType(i4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void integerElement(int i4, long j4) throws ParserException {
            MatroskaExtractor.this.integerElement(i4, j4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i4) {
            return MatroskaExtractor.this.isLevel1Element(i4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i4, long j4, long j5) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i4, j4, j5);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void stringElement(int i4, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i4, str);
        }
    }

    public static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        private int blockAddIdType;
        public String codecId;
        public byte[] codecPrivate;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public byte[] dolbyVisionConfigBytes;
        public DrmInitData drmInitData;
        public boolean flagForced;
        public boolean hasContentEncryption;
        public int maxBlockAdditionId;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public byte[] sampleStrippedBytes;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public int width = -1;
        public int height = -1;
        public int bitsPerChannel = -1;
        public int displayWidth = -1;
        public int displayHeight = -1;
        public int displayUnit = 0;
        public int projectionType = -1;
        public float projectionPoseYaw = 0.0f;
        public float projectionPosePitch = 0.0f;
        public float projectionPoseRoll = 0.0f;
        public byte[] projectionData = null;
        public int stereoMode = -1;
        public boolean hasColorInfo = false;
        public int colorSpace = -1;
        public int colorTransfer = -1;
        public int colorRange = -1;
        public int maxContentLuminance = 1000;
        public int maxFrameAverageLuminance = DEFAULT_MAX_FALL;
        public float primaryRChromaticityX = -1.0f;
        public float primaryRChromaticityY = -1.0f;
        public float primaryGChromaticityX = -1.0f;
        public float primaryGChromaticityY = -1.0f;
        public float primaryBChromaticityX = -1.0f;
        public float primaryBChromaticityY = -1.0f;
        public float whitePointChromaticityX = -1.0f;
        public float whitePointChromaticityY = -1.0f;
        public float maxMasteringLuminance = -1.0f;
        public float minMasteringLuminance = -1.0f;
        public int channelCount = 1;
        public int audioBitDepth = -1;
        public int sampleRate = 8000;
        public long codecDelayNs = 0;
        public long seekPreRollNs = 0;
        public boolean flagDefault = true;
        private String language = "eng";

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull({"output"})
        public void assertOutputInitialized() {
            Assertions.checkNotNull(this.output);
        }

        @EnsuresNonNull({"codecPrivate"})
        private byte[] getCodecPrivate(String str) throws ParserException {
            byte[] bArr = this.codecPrivate;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.maxMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) (this.minMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) this.maxContentLuminance);
            byteBufferOrder.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long littleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    Log.w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] data = parsableByteArray.getData();
                for (int position = parsableByteArray.getPosition() + 20; position < data.length - 4; position++) {
                    if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                        return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                parsableByteArray.setPosition(24);
                return parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            int i4;
            int i5;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i6 = 0;
                int i7 = 1;
                while (true) {
                    i4 = bArr[i7];
                    if ((i4 & 255) != 255) {
                        break;
                    }
                    i6 += 255;
                    i7++;
                }
                int i8 = i7 + 1;
                int i9 = i6 + (i4 & 255);
                int i10 = 0;
                while (true) {
                    i5 = bArr[i8];
                    if ((i5 & 255) != 255) {
                        break;
                    }
                    i10 += 255;
                    i8++;
                }
                int i11 = i8 + 1;
                int i12 = i10 + (i5 & 255);
                if (bArr[i11] != 1) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i9];
                System.arraycopy(bArr, i11, bArr2, 0, i9);
                int i13 = i11 + i9;
                if (bArr[i13] != 3) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i14 = i13 + i12;
                if (bArr[i14] != 5) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i14];
                System.arraycopy(bArr, i14, bArr3, 0, bArr.length - i14);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean samplesHaveSupplementalData(boolean z3) {
            if (MatroskaExtractor.CODEC_ID_OPUS.equals(this.codecId)) {
                return z3;
            }
            return this.maxBlockAdditionId > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:210:0x040e  */
        /* JADX WARN: Code duplicated, block: B:215:0x0427  */
        /* JADX WARN: Code duplicated, block: B:216:0x0429  */
        /* JADX WARN: Code duplicated, block: B:219:0x0436  */
        /* JADX WARN: Code duplicated, block: B:220:0x0448  */
        /* JADX WARN: Code duplicated, block: B:222:0x044e  */
        /* JADX WARN: Code duplicated, block: B:224:0x0452  */
        /* JADX WARN: Code duplicated, block: B:226:0x0457  */
        /* JADX WARN: Code duplicated, block: B:229:0x045f  */
        /* JADX WARN: Code duplicated, block: B:231:0x0464  */
        /* JADX WARN: Code duplicated, block: B:234:0x0469  */
        /* JADX WARN: Code duplicated, block: B:237:0x0477  */
        /* JADX WARN: Code duplicated, block: B:240:0x047d  */
        /* JADX WARN: Code duplicated, block: B:243:0x04b0  */
        /* JADX WARN: Code duplicated, block: B:248:0x04d0  */
        /* JADX WARN: Code duplicated, block: B:267:0x051c  */
        /* JADX WARN: Code duplicated, block: B:269:0x0542  */
        /* JADX WARN: Code duplicated, block: B:271:0x0548  */
        /* JADX WARN: Code duplicated, block: B:287:0x0573  */
        /* JADX WARN: Code duplicated, block: B:4:0x002a  */
        @EnsuresNonNull({"this.output"})
        @RequiresNonNull({"codecId"})
        public void initializeOutput(ExtractorOutput extractorOutput, int i4) throws ParserException {
            int i5;
            List<byte[]> list;
            String str;
            int i6;
            List<byte[]> list2;
            int i7;
            List<byte[]> list3;
            List<byte[]> list4;
            List<byte[]> list5;
            String str2;
            List<byte[]> list6;
            int pcmEncoding;
            List<byte[]> list7;
            List<byte[]> list8;
            String str3;
            int i8;
            Format.Builder builder;
            int i9;
            int iIntValue;
            int i10;
            float f4;
            int i11;
            int i12;
            int i13;
            DolbyVisionConfig dolbyVisionConfig;
            String str4 = this.codecId;
            str4.getClass();
            String str5 = MimeTypes.AUDIO_RAW;
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i5 = 0;
                    byte[] bArr = this.codecPrivate;
                    List<byte[]> listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = MimeTypes.VIDEO_MP4V;
                    list4 = listSingletonList;
                    str = null;
                    list = list4;
                    i6 = -1;
                    list2 = list;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null && (dolbyVisionConfig = DolbyVisionConfig.parse(new ParsableByteArray(this.dolbyVisionConfigBytes))) != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z3 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i14 = i8 | (z3 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i12 = this.displayWidth;
                            iIntValue = -1;
                            if (i12 == -1) {
                                i12 = this.width;
                            }
                            this.displayWidth = i12;
                            i13 = this.displayHeight;
                            if (i13 == -1) {
                                i13 = this.height;
                            }
                            this.displayHeight = i13;
                        } else {
                            iIntValue = -1;
                        }
                        i10 = this.displayWidth;
                        if (i10 != iIntValue || (i11 = this.displayHeight) == iIntValue) {
                            f4 = -1.0f;
                        } else {
                            f4 = (this.height * i10) / (this.width * i11);
                        }
                        ColorInfo colorInfoBuild = this.hasColorInfo ? new ColorInfo.Builder().setColorSpace(this.colorSpace).setColorRange(this.colorRange).setColorTransfer(this.colorTransfer).setHdrStaticInfo(getHdrStaticInfo()).setLumaBitdepth(this.bitsPerChannel).setChromaBitdepth(this.bitsPerChannel).build() : null;
                        if (this.name != null && MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                        }
                        if (this.projectionType == 0 || Float.compare(this.projectionPoseYaw, 0.0f) != 0 || Float.compare(this.projectionPosePitch, 0.0f) != 0) {
                            i5 = iIntValue;
                        } else if (Float.compare(this.projectionPoseRoll, 0.0f) != 0) {
                            if (Float.compare(this.projectionPoseRoll, 90.0f) == 0) {
                                i5 = 90;
                            } else if (Float.compare(this.projectionPoseRoll, -180.0f) == 0 || Float.compare(this.projectionPoseRoll, 180.0f) == 0) {
                                i5 = 180;
                            } else if (Float.compare(this.projectionPoseRoll, -90.0f) == 0) {
                                i5 = 270;
                            } else {
                                i5 = iIntValue;
                            }
                        }
                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                        i9 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3) && !MimeTypes.TEXT_SSA.equals(str3) && !MimeTypes.TEXT_VTT.equals(str3) && !MimeTypes.APPLICATION_VOBSUB.equals(str3) && !MimeTypes.APPLICATION_PGS.equals(str3) && !MimeTypes.APPLICATION_DVBSUBS.equals(str3)) {
                            throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                        }
                        i9 = 3;
                    }
                    if (this.name != null && !MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.containsKey(this.name)) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i14 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack;
                    trackOutputTrack.format(formatBuild);
                    return;
                case "A_MS/ACM":
                    i5 = 0;
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)))) {
                        int pcmEncoding2 = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding2 == 0) {
                            Log.w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i6 = pcmEncoding2;
                            list2 = null;
                            str = null;
                        }
                        i7 = -1;
                        list3 = list2;
                        if (this.dolbyVisionConfigBytes != null) {
                            str = dolbyVisionConfig.codecs;
                            str5 = MimeTypes.VIDEO_DOLBY_VISION;
                        }
                        str3 = str5;
                        boolean z4 = this.flagDefault;
                        if (this.flagForced) {
                            i8 = 2;
                        } else {
                            i8 = i5;
                        }
                        int i15 = i8 | (z4 ? 1 : 0);
                        builder = new Format.Builder();
                        if (MimeTypes.isAudio(str3)) {
                            if (MimeTypes.isVideo(str3)) {
                                if (this.displayUnit == 0) {
                                    i12 = this.displayWidth;
                                    iIntValue = -1;
                                    if (i12 == -1) {
                                        i12 = this.width;
                                    }
                                    this.displayWidth = i12;
                                    i13 = this.displayHeight;
                                    if (i13 == -1) {
                                        i13 = this.height;
                                    }
                                    this.displayHeight = i13;
                                } else {
                                    iIntValue = -1;
                                }
                                i10 = this.displayWidth;
                                if (i10 != iIntValue) {
                                    f4 = -1.0f;
                                } else {
                                    f4 = -1.0f;
                                }
                                if (this.hasColorInfo) {
                                }
                                if (this.name != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                                }
                                if (this.projectionType == 0) {
                                    i5 = iIntValue;
                                } else {
                                    i5 = iIntValue;
                                }
                                builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                                i9 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                }
                                i9 = 3;
                            }
                            break;
                        } else {
                            builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                            i9 = 1;
                        }
                        if (this.name != null) {
                            builder.setLabel(this.name);
                        }
                        Format formatBuild2 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i15 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                        TrackOutput trackOutputTrack2 = extractorOutput.track(this.number, i9);
                        this.output = trackOutputTrack2;
                        trackOutputTrack2.format(formatBuild2);
                        return;
                    }
                    Log.w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    list = null;
                    str = null;
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    i6 = -1;
                    list2 = list;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z5 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i16 = i8 | (z5 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild3 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i16 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack3;
                    trackOutputTrack3.format(formatBuild3);
                    return;
                case "A_TRUEHD":
                    i5 = 0;
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str5 = MimeTypes.AUDIO_TRUEHD;
                    list = null;
                    str = null;
                    i6 = -1;
                    list2 = list;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z6 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i17 = i8 | (z6 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild4 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i17 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack4;
                    trackOutputTrack4.format(formatBuild4);
                    return;
                case "A_VORBIS":
                    i5 = 0;
                    List<byte[]> vorbisCodecPrivate = parseVorbisCodecPrivate(getCodecPrivate(this.codecId));
                    str5 = MimeTypes.AUDIO_VORBIS;
                    i7 = 8192;
                    str = null;
                    i6 = -1;
                    list3 = vorbisCodecPrivate;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z7 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i18 = i8 | (z7 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild5 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i18 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack5;
                    trackOutputTrack5.format(formatBuild5);
                    return;
                case "A_MPEG/L2":
                    i5 = 0;
                    str5 = MimeTypes.AUDIO_MPEG_L2;
                    list3 = null;
                    str = null;
                    i6 = -1;
                    i7 = 4096;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z8 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i19 = i8 | (z8 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild6 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i19 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack6;
                    trackOutputTrack6.format(formatBuild6);
                    return;
                case "A_MPEG/L3":
                    i5 = 0;
                    str5 = MimeTypes.AUDIO_MPEG;
                    list3 = null;
                    str = null;
                    i6 = -1;
                    i7 = 4096;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z9 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i110 = i8 | (z9 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild7 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i110 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack7;
                    trackOutputTrack7.format(formatBuild7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i5 = 0;
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    str5 = (String) fourCcPrivate.first;
                    list4 = (List) fourCcPrivate.second;
                    str = null;
                    list = list4;
                    i6 = -1;
                    list2 = list;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z10 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i111 = i8 | (z10 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild8 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i111 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack8;
                    trackOutputTrack8.format(formatBuild8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i5 = 0;
                    System.arraycopy(getCodecPrivate(this.codecId), 0, bArr2, 0, 4);
                    z0 z0VarT = Y.t(bArr2);
                    str5 = MimeTypes.APPLICATION_DVBSUBS;
                    list4 = z0VarT;
                    str = null;
                    list = list4;
                    i6 = -1;
                    list2 = list;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z11 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i112 = i8 | (z11 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild9 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i112 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack9;
                    trackOutputTrack9.format(formatBuild9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list5 = avcConfig.initializationData;
                    this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                    str2 = avcConfig.codecs;
                    str5 = MimeTypes.VIDEO_H264;
                    i6 = -1;
                    i5 = 0;
                    i7 = -1;
                    List<byte[]> list9 = list5;
                    str = str2;
                    list3 = list9;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z12 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i113 = i8 | (z12 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild10 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i113 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack10;
                    trackOutputTrack10.format(formatBuild10);
                    return;
                case "S_VOBSUB":
                    z0 z0VarT2 = Y.t(getCodecPrivate(this.codecId));
                    str5 = MimeTypes.APPLICATION_VOBSUB;
                    list8 = z0VarT2;
                    str = null;
                    list7 = list8;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z13 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i114 = i8 | (z13 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild11 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i114 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack11;
                    trackOutputTrack11.format(formatBuild11);
                    return;
                case "A_DTS/LOSSLESS":
                    str5 = MimeTypes.AUDIO_DTS_HD;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z14 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i115 = i8 | (z14 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild12 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i115 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack12;
                    trackOutputTrack12.format(formatBuild12);
                    return;
                case "A_AAC":
                    List<byte[]> listSingletonList2 = Collections.singletonList(getCodecPrivate(this.codecId));
                    AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(this.codecPrivate);
                    this.sampleRate = audioSpecificConfig.sampleRateHz;
                    this.channelCount = audioSpecificConfig.channelCount;
                    str = audioSpecificConfig.codecs;
                    str5 = MimeTypes.AUDIO_AAC;
                    list7 = listSingletonList2;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z15 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i116 = i8 | (z15 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild13 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i116 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack13;
                    trackOutputTrack13.format(formatBuild13);
                    return;
                case "A_AC3":
                    str5 = MimeTypes.AUDIO_AC3;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z16 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i117 = i8 | (z16 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild14 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i117 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack14;
                    trackOutputTrack14.format(formatBuild14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str5 = MimeTypes.AUDIO_DTS;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z17 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i118 = i8 | (z17 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild15 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i118 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack15;
                    trackOutputTrack15.format(formatBuild15);
                    return;
                case "V_AV1":
                    str5 = MimeTypes.VIDEO_AV1;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z18 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i119 = i8 | (z18 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild16 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i119 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack16;
                    trackOutputTrack16.format(formatBuild16);
                    return;
                case "V_VP8":
                    str5 = MimeTypes.VIDEO_VP8;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z19 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1110 = i8 | (z19 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild17 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1110 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack17;
                    trackOutputTrack17.format(formatBuild17);
                    return;
                case "V_VP9":
                    str5 = MimeTypes.VIDEO_VP9;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z110 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1111 = i8 | (z110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild18 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1111 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack18;
                    trackOutputTrack18.format(formatBuild18);
                    return;
                case "S_HDMV/PGS":
                    str5 = MimeTypes.APPLICATION_PGS;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z111 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1112 = i8 | (z111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild19 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1112 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack19;
                    trackOutputTrack19.format(formatBuild19);
                    return;
                case "V_THEORA":
                    str5 = MimeTypes.VIDEO_UNKNOWN;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z112 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1113 = i8 | (z112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild110 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1113 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack110;
                    trackOutputTrack110.format(formatBuild110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.audioBitDepth == 32) {
                        list6 = null;
                        str = null;
                        i6 = 4;
                    } else {
                        Log.w(MatroskaExtractor.TAG, "Unsupported floating point PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        list7 = null;
                        str = null;
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        i6 = -1;
                        list6 = list7;
                    }
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z113 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1114 = i8 | (z113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild111 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1114 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack111 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack111;
                    trackOutputTrack111.format(formatBuild111);
                    return;
                case "A_PCM/INT/BIG":
                    int i20 = this.audioBitDepth;
                    if (i20 == 8) {
                        i6 = 3;
                    } else {
                        if (i20 == 16) {
                            pcmEncoding = 268435456;
                        } else if (i20 == 24) {
                            pcmEncoding = C.ENCODING_PCM_24BIT_BIG_ENDIAN;
                        } else {
                            if (i20 != 32) {
                                Log.w(MatroskaExtractor.TAG, "Unsupported big endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                list7 = null;
                                str = null;
                                str5 = MimeTypes.AUDIO_UNKNOWN;
                                i6 = -1;
                                list6 = list7;
                                i5 = 0;
                                list2 = list6;
                                i7 = -1;
                                list3 = list2;
                                if (this.dolbyVisionConfigBytes != null) {
                                    str = dolbyVisionConfig.codecs;
                                    str5 = MimeTypes.VIDEO_DOLBY_VISION;
                                }
                                str3 = str5;
                                boolean z114 = this.flagDefault;
                                if (this.flagForced) {
                                    i8 = 2;
                                } else {
                                    i8 = i5;
                                }
                                int i1115 = i8 | (z114 ? 1 : 0);
                                builder = new Format.Builder();
                                if (MimeTypes.isAudio(str3)) {
                                    if (MimeTypes.isVideo(str3)) {
                                        if (this.displayUnit == 0) {
                                            i12 = this.displayWidth;
                                            iIntValue = -1;
                                            if (i12 == -1) {
                                                i12 = this.width;
                                            }
                                            this.displayWidth = i12;
                                            i13 = this.displayHeight;
                                            if (i13 == -1) {
                                                i13 = this.height;
                                            }
                                            this.displayHeight = i13;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        i10 = this.displayWidth;
                                        if (i10 != iIntValue) {
                                            f4 = -1.0f;
                                        } else {
                                            f4 = -1.0f;
                                        }
                                        if (this.hasColorInfo) {
                                        }
                                        if (this.name != null) {
                                            iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                                        }
                                        if (this.projectionType == 0) {
                                            i5 = iIntValue;
                                        } else {
                                            i5 = iIntValue;
                                        }
                                        builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                                        i9 = 2;
                                    } else {
                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                        }
                                        i9 = 3;
                                    }
                                    break;
                                } else {
                                    builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                                    i9 = 1;
                                }
                                if (this.name != null) {
                                    builder.setLabel(this.name);
                                }
                                Format formatBuild112 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1115 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                                TrackOutput trackOutputTrack112 = extractorOutput.track(this.number, i9);
                                this.output = trackOutputTrack112;
                                trackOutputTrack112.format(formatBuild112);
                                return;
                            }
                            pcmEncoding = C.ENCODING_PCM_32BIT_BIG_ENDIAN;
                        }
                        i6 = pcmEncoding;
                    }
                    list6 = null;
                    str = null;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z115 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1116 = i8 | (z115 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild113 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1116 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack113;
                    trackOutputTrack113.format(formatBuild113);
                    return;
                case "A_PCM/INT/LIT":
                    pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        Log.w(MatroskaExtractor.TAG, "Unsupported little endian PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        list7 = null;
                        str = null;
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        i6 = -1;
                        list6 = list7;
                        i5 = 0;
                        list2 = list6;
                        i7 = -1;
                        list3 = list2;
                        if (this.dolbyVisionConfigBytes != null) {
                            str = dolbyVisionConfig.codecs;
                            str5 = MimeTypes.VIDEO_DOLBY_VISION;
                        }
                        str3 = str5;
                        boolean z116 = this.flagDefault;
                        if (this.flagForced) {
                            i8 = 2;
                        } else {
                            i8 = i5;
                        }
                        int i1117 = i8 | (z116 ? 1 : 0);
                        builder = new Format.Builder();
                        if (MimeTypes.isAudio(str3)) {
                            if (MimeTypes.isVideo(str3)) {
                                if (this.displayUnit == 0) {
                                    i12 = this.displayWidth;
                                    iIntValue = -1;
                                    if (i12 == -1) {
                                        i12 = this.width;
                                    }
                                    this.displayWidth = i12;
                                    i13 = this.displayHeight;
                                    if (i13 == -1) {
                                        i13 = this.height;
                                    }
                                    this.displayHeight = i13;
                                } else {
                                    iIntValue = -1;
                                }
                                i10 = this.displayWidth;
                                if (i10 != iIntValue) {
                                    f4 = -1.0f;
                                } else {
                                    f4 = -1.0f;
                                }
                                if (this.hasColorInfo) {
                                }
                                if (this.name != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                                }
                                if (this.projectionType == 0) {
                                    i5 = iIntValue;
                                } else {
                                    i5 = iIntValue;
                                }
                                builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                                i9 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                }
                                i9 = 3;
                            }
                            break;
                        } else {
                            builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                            i9 = 1;
                        }
                        if (this.name != null) {
                            builder.setLabel(this.name);
                        }
                        Format formatBuild114 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1117 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                        TrackOutput trackOutputTrack114 = extractorOutput.track(this.number, i9);
                        this.output = trackOutputTrack114;
                        trackOutputTrack114.format(formatBuild114);
                        return;
                    }
                    i6 = pcmEncoding;
                    list6 = null;
                    str = null;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z117 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1118 = i8 | (z117 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild115 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1118 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack115;
                    trackOutputTrack115.format(formatBuild115);
                    return;
                case "S_TEXT/ASS":
                    z0 z0VarU = Y.u(MatroskaExtractor.SSA_DIALOGUE_FORMAT, getCodecPrivate(this.codecId));
                    str5 = MimeTypes.TEXT_SSA;
                    list8 = z0VarU;
                    str = null;
                    list7 = list8;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z118 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i1119 = i8 | (z118 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild116 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i1119 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack116;
                    trackOutputTrack116.format(formatBuild116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    HevcConfig hevcConfig = HevcConfig.parse(new ParsableByteArray(getCodecPrivate(this.codecId)));
                    list5 = hevcConfig.initializationData;
                    this.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str2 = hevcConfig.codecs;
                    str5 = MimeTypes.VIDEO_H265;
                    i6 = -1;
                    i5 = 0;
                    i7 = -1;
                    List<byte[]> list10 = list5;
                    str = str2;
                    list3 = list10;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z119 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11110 = i8 | (z119 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild117 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11110 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack117;
                    trackOutputTrack117.format(formatBuild117);
                    return;
                case "S_TEXT/WEBVTT":
                    str5 = MimeTypes.TEXT_VTT;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1110 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11111 = i8 | (z1110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild118 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11111 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack118;
                    trackOutputTrack118.format(formatBuild118);
                    return;
                case "S_TEXT/UTF8":
                    str5 = MimeTypes.APPLICATION_SUBRIP;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1111 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11112 = i8 | (z1111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild119 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11112 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack119;
                    trackOutputTrack119.format(formatBuild119);
                    return;
                case "V_MPEG2":
                    str5 = MimeTypes.VIDEO_MPEG2;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1112 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11113 = i8 | (z1112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1110 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11113 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1110 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack1110;
                    trackOutputTrack1110.format(formatBuild1110);
                    return;
                case "A_EAC3":
                    str5 = MimeTypes.AUDIO_E_AC3;
                    list7 = null;
                    str = null;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1113 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11114 = i8 | (z1113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1111 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11114 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1111 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack1111;
                    trackOutputTrack1111.format(formatBuild1111);
                    return;
                case "A_FLAC":
                    List<byte[]> listSingletonList3 = Collections.singletonList(getCodecPrivate(this.codecId));
                    str5 = MimeTypes.AUDIO_FLAC;
                    list8 = listSingletonList3;
                    str = null;
                    list7 = list8;
                    i6 = -1;
                    list6 = list7;
                    i5 = 0;
                    list2 = list6;
                    i7 = -1;
                    list3 = list2;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1114 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11115 = i8 | (z1114 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1112 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11115 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1112 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack1112;
                    trackOutputTrack1112.format(formatBuild1112);
                    return;
                case "A_OPUS":
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(getCodecPrivate(this.codecId));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    arrayList.add(byteBufferAllocate.order(byteOrder).putLong(this.codecDelayNs).array());
                    arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.seekPreRollNs).array());
                    str5 = MimeTypes.AUDIO_OPUS;
                    i7 = MatroskaExtractor.OPUS_MAX_INPUT_SIZE;
                    str = null;
                    i6 = -1;
                    i5 = 0;
                    list3 = arrayList;
                    if (this.dolbyVisionConfigBytes != null) {
                        str = dolbyVisionConfig.codecs;
                        str5 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                    str3 = str5;
                    boolean z1115 = this.flagDefault;
                    if (this.flagForced) {
                        i8 = 2;
                    } else {
                        i8 = i5;
                    }
                    int i11116 = i8 | (z1115 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i12 = this.displayWidth;
                                iIntValue = -1;
                                if (i12 == -1) {
                                    i12 = this.width;
                                }
                                this.displayWidth = i12;
                                i13 = this.displayHeight;
                                if (i13 == -1) {
                                    i13 = this.height;
                                }
                                this.displayHeight = i13;
                            } else {
                                iIntValue = -1;
                            }
                            i10 = this.displayWidth;
                            if (i10 != iIntValue) {
                                f4 = -1.0f;
                            } else {
                                f4 = -1.0f;
                            }
                            if (this.hasColorInfo) {
                            }
                            if (this.name != null) {
                                iIntValue = ((Integer) MatroskaExtractor.TRACK_NAME_TO_ROTATION_DEGREES.get(this.name)).intValue();
                            }
                            if (this.projectionType == 0) {
                                i5 = iIntValue;
                            } else {
                                i5 = iIntValue;
                            }
                            builder.setWidth(this.width).setHeight(this.height).setPixelWidthHeightRatio(f4).setRotationDegrees(i5).setProjectionData(this.projectionData).setStereoMode(this.stereoMode).setColorInfo(colorInfoBuild);
                            i9 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i9 = 3;
                        }
                        break;
                    } else {
                        builder.setChannelCount(this.channelCount).setSampleRate(this.sampleRate).setPcmEncoding(i6);
                        i9 = 1;
                    }
                    if (this.name != null) {
                        builder.setLabel(this.name);
                    }
                    Format formatBuild1113 = builder.setId(i4).setSampleMimeType(str3).setMaxInputSize(i7).setLanguage(this.language).setSelectionFlags(i11116 == true ? 1 : 0).setInitializationData(list3).setCodecs(str).setDrmInitData(this.drmInitData).build();
                    TrackOutput trackOutputTrack1113 = extractorOutput.track(this.number, i9);
                    this.output = trackOutputTrack1113;
                    trackOutputTrack1113.format(formatBuild1113);
                    return;
                default:
                    throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
            }
        }

        @RequiresNonNull({"output"})
        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this.output, this.cryptoData);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public MatroskaExtractor() {
        this(new DefaultEbmlReader(), 2, SubtitleParser.Factory.UNSUPPORTED);
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private void assertInCues(int i4) throws ParserException {
        if (this.cueTimesUs == null || this.cueClusterPositions == null) {
            throw ParserException.createForMalformedContainer("Element " + i4 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private void assertInTrackEntry(int i4) throws ParserException {
        if (this.currentTrack != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i4 + " must be in a TrackEntry", null);
    }

    @EnsuresNonNull({"extractorOutput"})
    private void assertInitialized() {
        Assertions.checkStateNotNull(this.extractorOutput);
    }

    private SeekMap buildSeekMap(LongArray longArray, LongArray longArray2) {
        int i4;
        if (this.segmentContentPosition == -1 || this.durationUs == C.TIME_UNSET || longArray == null || longArray.size() == 0 || longArray2 == null || longArray2.size() != longArray.size()) {
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = longArray.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jArrCopyOf3[i6] = longArray.get(i6);
            jArrCopyOf[i6] = longArray2.get(i6) + this.segmentContentPosition;
        }
        while (true) {
            i4 = size - 1;
            if (i5 >= i4) {
                break;
            }
            int i7 = i5 + 1;
            iArrCopyOf[i5] = (int) (jArrCopyOf[i7] - jArrCopyOf[i5]);
            jArrCopyOf2[i5] = jArrCopyOf3[i7] - jArrCopyOf3[i5];
            i5 = i7;
        }
        int i8 = i4;
        while (i8 > 0 && jArrCopyOf3[i8] > this.durationUs) {
            i8--;
        }
        iArrCopyOf[i8] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArrCopyOf[i8]);
        jArrCopyOf2[i8] = this.durationUs - jArrCopyOf3[i8];
        if (i8 < i4) {
            Log.w(TAG, "Discarding trailing cue points with timestamps greater than total duration");
            int i9 = i8 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i9);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i9);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i9);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @RequiresNonNull({"#1.output"})
    private void commitSampleToOutput(Track track, long j4, int i4, int i5, int i6) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track.output, j4, i4, i5, i6, track.cryptoData);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId) || CODEC_ID_ASS.equals(track.codecId) || CODEC_ID_VTT.equals(track.codecId)) {
                if (this.blockSampleCount > 1) {
                    Log.w(TAG, "Skipping subtitle sample in laced block.");
                } else {
                    long j5 = this.blockDurationUs;
                    if (j5 == C.TIME_UNSET) {
                        Log.w(TAG, "Skipping subtitle sample with no duration.");
                    } else {
                        setSubtitleEndTime(track.codecId, j5, this.subtitleSample.getData());
                        for (int position = this.subtitleSample.getPosition(); position < this.subtitleSample.limit(); position++) {
                            if (this.subtitleSample.getData()[position] == 0) {
                                this.subtitleSample.setLimit(position);
                                break;
                            }
                        }
                        TrackOutput trackOutput = track.output;
                        ParsableByteArray parsableByteArray = this.subtitleSample;
                        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
                        i5 += this.subtitleSample.limit();
                    }
                }
            }
            if ((268435456 & i4) != 0) {
                if (this.blockSampleCount > 1) {
                    this.supplementalData.reset(0);
                } else {
                    int iLimit = this.supplementalData.limit();
                    track.output.sampleData(this.supplementalData, iLimit, 2);
                    i5 += iLimit;
                }
            }
            track.output.sampleMetadata(j4, i4, i5, i6, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i4) {
        if (iArr == null) {
            return new int[i4];
        }
        return iArr.length >= i4 ? iArr : new int[Math.max(iArr.length * 2, i4)];
    }

    private int finishWriteSampleData() {
        int i4 = this.sampleBytesWritten;
        resetWriteSampleData();
        return i4;
    }

    private static byte[] formatSubtitleTimecode(long j4, String str, long j5) {
        Assertions.checkArgument(j4 != C.TIME_UNSET);
        int i4 = (int) (j4 / 3600000000L);
        long j6 = j4 - (((long) i4) * 3600000000L);
        int i5 = (int) (j6 / 60000000);
        long j7 = j6 - (((long) i5) * 60000000);
        int i6 = (int) (j7 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf((int) ((j7 - (((long) i6) * 1000000)) / j5))));
    }

    private static boolean isCodecSupported(String str) {
        str.getClass();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$newFactory$0(SubtitleParser.Factory factory) {
        return new Extractor[]{new MatroskaExtractor(factory)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$1() {
        return new Extractor[]{new MatroskaExtractor(SubtitleParser.Factory.UNSUPPORTED, 2)};
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j4) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j4;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j5 = this.seekPositionAfterBuildingCues;
            if (j5 != -1) {
                positionHolder.position = j5;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    public static ExtractorsFactory newFactory(SubtitleParser.Factory factory) {
        return new a(factory, 0);
    }

    private void readScratch(ExtractorInput extractorInput, int i4) {
        if (this.scratch.limit() >= i4) {
            return;
        }
        if (this.scratch.capacity() < i4) {
            ParsableByteArray parsableByteArray = this.scratch;
            parsableByteArray.ensureCapacity(Math.max(parsableByteArray.capacity() * 2, i4));
        }
        extractorInput.readFully(this.scratch.getData(), this.scratch.limit(), i4 - this.scratch.limit());
        this.scratch.setLimit(i4);
    }

    private void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset(0);
    }

    private long scaleTimecodeToUs(long j4) throws ParserException {
        long j5 = this.timecodeScale;
        if (j5 != C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j4, j5, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void setSubtitleEndTime(String str, long j4, byte[] bArr) {
        byte[] subtitleTimecode;
        int i4;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                subtitleTimecode = formatSubtitleTimecode(j4, SSA_TIMECODE_FORMAT, 10000L);
                i4 = 21;
                break;
            case "S_TEXT/WEBVTT":
                subtitleTimecode = formatSubtitleTimecode(j4, VTT_TIMECODE_FORMAT, 1000L);
                i4 = 25;
                break;
            case "S_TEXT/UTF8":
                subtitleTimecode = formatSubtitleTimecode(j4, SUBRIP_TIMECODE_FORMAT, 1000L);
                i4 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(subtitleTimecode, 0, bArr, i4, subtitleTimecode.length);
    }

    @RequiresNonNull({"#2.output"})
    private int writeSampleData(ExtractorInput extractorInput, Track track, int i4, boolean z3) throws ParserException {
        int i5;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i4);
            return finishWriteSampleData();
        }
        if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i4);
            return finishWriteSampleData();
        }
        if (CODEC_ID_VTT.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, VTT_PREFIX, i4);
            return finishWriteSampleData();
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.getData(), 0, 1);
                    this.sampleBytesRead++;
                    if ((this.scratch.getData()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.sampleSignalByte = this.scratch.getData()[0];
                    this.sampleSignalByteRead = true;
                }
                byte b4 = this.sampleSignalByte;
                if ((b4 & 1) == 1) {
                    boolean z4 = (b4 & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.getData(), 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        this.scratch.getData()[0] = (byte) ((z4 ? 128 : 0) | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8, 1);
                        this.sampleBytesWritten += 8;
                    }
                    if (z4) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.getData(), 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i6 = this.samplePartitionCount * 4;
                        this.scratch.reset(i6);
                        extractorInput.readFully(this.scratch.getData(), 0, i6);
                        this.sampleBytesRead += i6;
                        short s3 = (short) ((this.samplePartitionCount / 2) + 1);
                        int i7 = (s3 * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i7);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s3);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i5 = this.samplePartitionCount;
                            if (i8 >= i5) {
                                break;
                            }
                            int unsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i8 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (unsignedIntToInt - i9));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(unsignedIntToInt - i9);
                            }
                            i8++;
                            i9 = unsignedIntToInt;
                        }
                        int i10 = (i4 - this.sampleBytesRead) - i9;
                        if (i5 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i10);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i10);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i7);
                        trackOutput.sampleData(this.encryptionSubsampleData, i7, 1);
                        this.sampleBytesWritten += i7;
                    }
                }
            } else {
                byte[] bArr = track.sampleStrippedBytes;
                if (bArr != null) {
                    this.sampleStrippedBytes.reset(bArr, bArr.length);
                }
            }
            if (track.samplesHaveSupplementalData(z3)) {
                this.blockFlags |= 268435456;
                this.supplementalData.reset(0);
                int iLimit = (this.sampleStrippedBytes.limit() + i4) - this.sampleBytesRead;
                this.scratch.reset(4);
                this.scratch.getData()[0] = (byte) ((iLimit >> 24) & 255);
                this.scratch.getData()[1] = (byte) ((iLimit >> 16) & 255);
                this.scratch.getData()[2] = (byte) ((iLimit >> 8) & 255);
                this.scratch.getData()[3] = (byte) (iLimit & 255);
                trackOutput.sampleData(this.scratch, 4, 2);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int iLimit2 = this.sampleStrippedBytes.limit() + i4;
        if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                Assertions.checkState(this.sampleStrippedBytes.limit() == 0);
                track.trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i11 = this.sampleBytesRead;
                if (i11 >= iLimit2) {
                    break;
                }
                int iWriteToOutput = writeToOutput(extractorInput, trackOutput, iLimit2 - i11);
                this.sampleBytesRead += iWriteToOutput;
                this.sampleBytesWritten += iWriteToOutput;
            }
        } else {
            byte[] data = this.nalLength.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i12 = track.nalUnitLengthFieldLength;
            int i13 = 4 - i12;
            while (this.sampleBytesRead < iLimit2) {
                int i14 = this.sampleCurrentNalBytesRemaining;
                if (i14 == 0) {
                    writeToTarget(extractorInput, data, i13, i12);
                    this.sampleBytesRead += i12;
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    int iWriteToOutput2 = writeToOutput(extractorInput, trackOutput, i14);
                    this.sampleBytesRead += iWriteToOutput2;
                    this.sampleBytesWritten += iWriteToOutput2;
                    this.sampleCurrentNalBytesRemaining -= iWriteToOutput2;
                }
            }
        }
        if (CODEC_ID_VORBIS.equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
        return finishWriteSampleData();
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i4) {
        int length = bArr.length + i4;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.reset(Arrays.copyOf(bArr, length + i4));
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.getData(), 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.getData(), bArr.length, i4);
        this.subtitleSample.setPosition(0);
        this.subtitleSample.setLimit(length);
    }

    private int writeToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i4) {
        int iBytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (iBytesLeft <= 0) {
            return trackOutput.sampleData((DataReader) extractorInput, i4, false);
        }
        int iMin = Math.min(i4, iBytesLeft);
        trackOutput.sampleData(this.sampleStrippedBytes, iMin);
        return iMin;
    }

    private void writeToTarget(ExtractorInput extractorInput, byte[] bArr, int i4, int i5) {
        int iMin = Math.min(i5, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i4 + iMin, i5 - iMin);
        if (iMin > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i4, iMin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x027f  */
    public void binaryElement(int i4, int i5, ExtractorInput extractorInput) throws ParserException {
        Track track;
        int i6;
        Track track2;
        Track track3;
        long j4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 1;
        if (i4 != ID_BLOCK && i4 != ID_SIMPLE_BLOCK) {
            if (i4 == ID_BLOCK_ADDITIONAL) {
                if (this.blockState != 2) {
                    return;
                }
                handleBlockAdditionalData(this.tracks.get(this.blockTrackNumber), this.blockAdditionalId, extractorInput, i5);
                return;
            }
            if (i4 == ID_BLOCK_ADD_ID_EXTRA_DATA) {
                handleBlockAddIDExtraData(getCurrentTrack(i4), extractorInput, i5);
                return;
            }
            if (i4 == ID_CONTENT_COMPRESSION_SETTINGS) {
                assertInTrackEntry(i4);
                byte[] bArr = new byte[i5];
                this.currentTrack.sampleStrippedBytes = bArr;
                extractorInput.readFully(bArr, 0, i5);
                return;
            }
            if (i4 == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr2 = new byte[i5];
                extractorInput.readFully(bArr2, 0, i5);
                getCurrentTrack(i4).cryptoData = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i4 == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.getData(), (byte) 0);
                extractorInput.readFully(this.seekEntryIdBytes.getData(), 4 - i5, i5);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            if (i4 == ID_CODEC_PRIVATE) {
                assertInTrackEntry(i4);
                byte[] bArr3 = new byte[i5];
                this.currentTrack.codecPrivate = bArr3;
                extractorInput.readFully(bArr3, 0, i5);
                return;
            }
            if (i4 != ID_PROJECTION_PRIVATE) {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i4, null);
            }
            assertInTrackEntry(i4);
            byte[] bArr4 = new byte[i5];
            this.currentTrack.projectionData = bArr4;
            extractorInput.readFully(bArr4, 0, i5);
            return;
        }
        if (this.blockState == 0) {
            this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = C.TIME_UNSET;
            this.blockState = 1;
            this.scratch.reset(0);
        }
        Track track4 = this.tracks.get(this.blockTrackNumber);
        if (track4 == null) {
            extractorInput.skipFully(i5 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        track4.assertOutputInitialized();
        if (this.blockState == 1) {
            readScratch(extractorInput, 3);
            int i13 = (this.scratch.getData()[2] & 6) >> 1;
            byte b4 = 255;
            if (i13 == 0) {
                this.blockSampleCount = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.blockSampleSizes, 1);
                this.blockSampleSizes = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i5 - this.blockTrackNumberLength) - 3;
            } else {
                int i14 = 4;
                readScratch(extractorInput, 4);
                int i15 = (this.scratch.getData()[3] & 255) + 1;
                this.blockSampleCount = i15;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.blockSampleSizes, i15);
                this.blockSampleSizes = iArrEnsureArrayCapacity2;
                if (i13 == 2) {
                    int i16 = (i5 - this.blockTrackNumberLength) - 4;
                    int i17 = this.blockSampleCount;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i17, i16 / i17);
                } else {
                    if (i13 == 1) {
                        int i18 = 0;
                        int i19 = 0;
                        while (true) {
                            i7 = this.blockSampleCount;
                            if (i18 >= i7 - 1) {
                                break;
                            }
                            this.blockSampleSizes[i18] = 0;
                            while (true) {
                                i8 = i14 + 1;
                                readScratch(extractorInput, i8);
                                int i20 = this.scratch.getData()[i14] & 255;
                                int[] iArr = this.blockSampleSizes;
                                i9 = iArr[i18] + i20;
                                iArr[i18] = i9;
                                if (i20 != 255) {
                                    break;
                                } else {
                                    i14 = i8;
                                }
                            }
                            i19 += i9;
                            i18++;
                            i14 = i8;
                        }
                        this.blockSampleSizes[i7 - 1] = ((i5 - this.blockTrackNumberLength) - i14) - i19;
                    } else {
                        if (i13 != 3) {
                            throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i13, null);
                        }
                        int i21 = 0;
                        int i22 = 0;
                        while (true) {
                            int i23 = this.blockSampleCount;
                            if (i21 >= i23 - 1) {
                                track2 = track4;
                                this.blockSampleSizes[i23 - 1] = ((i5 - this.blockTrackNumberLength) - i14) - i22;
                                break;
                            }
                            this.blockSampleSizes[i21] = i11;
                            int i24 = i14 + 1;
                            readScratch(extractorInput, i24);
                            if (this.scratch.getData()[i14] == 0) {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i25 = i11;
                            while (true) {
                                if (i25 >= 8) {
                                    track3 = track4;
                                    j4 = 0;
                                    break;
                                }
                                int i26 = i12 << (7 - i25);
                                if ((this.scratch.getData()[i14] & i26) != 0) {
                                    i24 += i25;
                                    readScratch(extractorInput, i24);
                                    track3 = track4;
                                    j4 = (~i26) & this.scratch.getData()[i14] & b4;
                                    int i27 = i14 + 1;
                                    while (i27 < i24) {
                                        j4 = (j4 << 8) | ((long) (this.scratch.getData()[i27] & b4));
                                        i27++;
                                        b4 = 255;
                                    }
                                    if (i21 <= 0) {
                                        break;
                                    }
                                    j4 -= (1 << ((i25 * 7) + 6)) - 1;
                                    break;
                                }
                                i25++;
                                i12 = 1;
                                b4 = 255;
                            }
                            i14 = i24;
                            if (j4 < -2147483648L || j4 > 2147483647L) {
                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i28 = (int) j4;
                            int[] iArr2 = this.blockSampleSizes;
                            if (i21 != 0) {
                                i28 += iArr2[i21 - 1];
                            }
                            iArr2[i21] = i28;
                            i22 += i28;
                            i21++;
                            track4 = track3;
                            i11 = 0;
                            i12 = 1;
                            b4 = 255;
                        }
                    }
                    this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((this.scratch.getData()[0] << 8) | (this.scratch.getData()[1] & 255));
                    track = track2;
                    if (track.type != 2 || (i4 == ID_SIMPLE_BLOCK && (this.scratch.getData()[2] & 128) == 128)) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    this.blockFlags = i10;
                    this.blockState = 2;
                    this.blockSampleIndex = 0;
                    i6 = ID_SIMPLE_BLOCK;
                }
            }
            track2 = track4;
            this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((this.scratch.getData()[0] << 8) | (this.scratch.getData()[1] & 255));
            track = track2;
            if (track.type != 2) {
                i10 = 1;
            } else {
                i10 = 1;
            }
            this.blockFlags = i10;
            this.blockState = 2;
            this.blockSampleIndex = 0;
            i6 = ID_SIMPLE_BLOCK;
        } else {
            track = track4;
            i6 = ID_SIMPLE_BLOCK;
        }
        if (i4 == i6) {
            while (true) {
                int i29 = this.blockSampleIndex;
                if (i29 >= this.blockSampleCount) {
                    this.blockState = 0;
                    return;
                }
                commitSampleToOutput(track, ((long) ((this.blockSampleIndex * track.defaultSampleDurationNs) / 1000)) + this.blockTimeUs, this.blockFlags, writeSampleData(extractorInput, track, this.blockSampleSizes[i29], false), 0);
                this.blockSampleIndex++;
            }
        } else {
            while (true) {
                int i30 = this.blockSampleIndex;
                if (i30 >= this.blockSampleCount) {
                    return;
                }
                int[] iArr3 = this.blockSampleSizes;
                iArr3[i30] = writeSampleData(extractorInput, track, iArr3[i30], true);
                this.blockSampleIndex++;
            }
        }
    }

    public void endMasterElement(int i4) throws ParserException {
        assertInitialized();
        if (i4 == 160) {
            if (this.blockState != 2) {
                return;
            }
            Track track = this.tracks.get(this.blockTrackNumber);
            track.assertOutputInitialized();
            if (this.blockGroupDiscardPaddingNs > 0 && CODEC_ID_OPUS.equals(track.codecId)) {
                this.supplementalData.reset(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.blockGroupDiscardPaddingNs).array());
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.blockSampleCount; i6++) {
                i5 += this.blockSampleSizes[i6];
            }
            int i7 = 0;
            while (i7 < this.blockSampleCount) {
                long j4 = this.blockTimeUs + ((long) ((track.defaultSampleDurationNs * i7) / 1000));
                int i8 = this.blockFlags;
                if (i7 == 0 && !this.blockHasReferenceBlock) {
                    i8 |= 1;
                }
                int i9 = this.blockSampleSizes[i7];
                int i10 = i5 - i9;
                commitSampleToOutput(track, j4, i8, i9, i10);
                i7++;
                i5 = i10;
            }
            this.blockState = 0;
            return;
        }
        if (i4 == ID_TRACK_ENTRY) {
            Track track2 = (Track) Assertions.checkStateNotNull(this.currentTrack);
            String str = track2.codecId;
            if (str == null) {
                throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (isCodecSupported(str)) {
                track2.initializeOutput(this.extractorOutput, track2.number);
                this.tracks.put(track2.number, track2);
            }
            this.currentTrack = null;
            return;
        }
        if (i4 == ID_SEEK) {
            int i11 = this.seekEntryId;
            if (i11 != -1) {
                long j5 = this.seekEntryPosition;
                if (j5 != -1) {
                    if (i11 == ID_CUES) {
                        this.cuesContentPosition = j5;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i4 == ID_CONTENT_ENCODING) {
            assertInTrackEntry(i4);
            Track track3 = this.currentTrack;
            if (track3.hasContentEncryption) {
                if (track3.cryptoData == null) {
                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                track3.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C.UUID_NIL, MimeTypes.VIDEO_WEBM, this.currentTrack.cryptoData.encryptionKey));
                return;
            }
            return;
        }
        if (i4 == ID_CONTENT_ENCODINGS) {
            assertInTrackEntry(i4);
            Track track4 = this.currentTrack;
            if (track4.hasContentEncryption && track4.sampleStrippedBytes != null) {
                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i4 == 357149030) {
            if (this.timecodeScale == C.TIME_UNSET) {
                this.timecodeScale = 1000000L;
            }
            long j6 = this.durationTimecode;
            if (j6 != C.TIME_UNSET) {
                this.durationUs = scaleTimecodeToUs(j6);
                return;
            }
            return;
        }
        if (i4 == ID_TRACKS) {
            if (this.tracks.size() == 0) {
                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
            }
            this.extractorOutput.endTracks();
        } else {
            if (i4 != ID_CUES) {
                return;
            }
            if (!this.sentSeekMap) {
                this.extractorOutput.seekMap(buildSeekMap(this.cueTimesUs, this.cueClusterPositions));
                this.sentSeekMap = true;
            }
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
        }
    }

    public void floatElement(int i4, double d4) {
        if (i4 == ID_SAMPLING_FREQUENCY) {
            getCurrentTrack(i4).sampleRate = (int) d4;
        }
        if (i4 == ID_DURATION) {
            this.durationTimecode = (long) d4;
            return;
        }
        switch (i4) {
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                getCurrentTrack(i4).primaryRChromaticityX = (float) d4;
                break;
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                getCurrentTrack(i4).primaryRChromaticityY = (float) d4;
                break;
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                getCurrentTrack(i4).primaryGChromaticityX = (float) d4;
                break;
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                getCurrentTrack(i4).primaryGChromaticityY = (float) d4;
                break;
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                getCurrentTrack(i4).primaryBChromaticityX = (float) d4;
                break;
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                getCurrentTrack(i4).primaryBChromaticityY = (float) d4;
                break;
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                getCurrentTrack(i4).whitePointChromaticityX = (float) d4;
                break;
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                getCurrentTrack(i4).whitePointChromaticityY = (float) d4;
                break;
            case ID_LUMNINANCE_MAX /* 21977 */:
                getCurrentTrack(i4).maxMasteringLuminance = (float) d4;
                break;
            case ID_LUMNINANCE_MIN /* 21978 */:
                getCurrentTrack(i4).minMasteringLuminance = (float) d4;
                break;
            default:
                switch (i4) {
                    case ID_PROJECTION_POSE_YAW /* 30323 */:
                        getCurrentTrack(i4).projectionPoseYaw = (float) d4;
                        break;
                    case ID_PROJECTION_POSE_PITCH /* 30324 */:
                        getCurrentTrack(i4).projectionPosePitch = (float) d4;
                        break;
                    case ID_PROJECTION_POSE_ROLL /* 30325 */:
                        getCurrentTrack(i4).projectionPoseRoll = (float) d4;
                        break;
                }
                break;
        }
    }

    public Track getCurrentTrack(int i4) throws ParserException {
        assertInTrackEntry(i4);
        return this.currentTrack;
    }

    public int getElementType(int i4) {
        switch (i4) {
            case ID_TRACK_TYPE /* 131 */:
            case 136:
            case ID_BLOCK_DURATION /* 155 */:
            case ID_CHANNELS /* 159 */:
            case ID_PIXEL_WIDTH /* 176 */:
            case ID_CUE_TIME /* 179 */:
            case ID_PIXEL_HEIGHT /* 186 */:
            case ID_TRACK_NUMBER /* 215 */:
            case ID_TIME_CODE /* 231 */:
            case ID_BLOCK_ADD_ID /* 238 */:
            case ID_CUE_CLUSTER_POSITION /* 241 */:
            case ID_REFERENCE_BLOCK /* 251 */:
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
            case ID_EBML_READ_VERSION /* 17143 */:
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
            case ID_CONTENT_ENCODING_ORDER /* 20529 */:
            case ID_CONTENT_ENCODING_SCOPE /* 20530 */:
            case ID_SEEK_POSITION /* 21420 */:
            case ID_STEREO_MODE /* 21432 */:
            case ID_DISPLAY_WIDTH /* 21680 */:
            case ID_DISPLAY_UNIT /* 21682 */:
            case ID_DISPLAY_HEIGHT /* 21690 */:
            case ID_FLAG_FORCED /* 21930 */:
            case ID_COLOUR_BITS_PER_CHANNEL /* 21938 */:
            case ID_COLOUR_RANGE /* 21945 */:
            case ID_COLOUR_TRANSFER /* 21946 */:
            case ID_COLOUR_PRIMARIES /* 21947 */:
            case ID_MAX_CLL /* 21948 */:
            case ID_MAX_FALL /* 21949 */:
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
            case ID_CODEC_DELAY /* 22186 */:
            case ID_SEEK_PRE_ROLL /* 22203 */:
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
            case ID_DISCARD_PADDING /* 30114 */:
            case ID_PROJECTION_TYPE /* 30321 */:
            case ID_DEFAULT_DURATION /* 2352003 */:
            case ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case 134:
            case ID_DOC_TYPE /* 17026 */:
            case ID_NAME /* 21358 */:
            case ID_LANGUAGE /* 2274716 */:
                return 3;
            case 160:
            case ID_BLOCK_MORE /* 166 */:
            case ID_TRACK_ENTRY /* 174 */:
            case ID_CUE_TRACK_POSITIONS /* 183 */:
            case ID_CUE_POINT /* 187 */:
            case 224:
            case ID_AUDIO /* 225 */:
            case ID_BLOCK_ADDITION_MAPPING /* 16868 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case ID_SEEK /* 19899 */:
            case ID_CONTENT_COMPRESSION /* 20532 */:
            case ID_CONTENT_ENCRYPTION /* 20533 */:
            case ID_COLOUR /* 21936 */:
            case ID_MASTERING_METADATA /* 21968 */:
            case ID_CONTENT_ENCODING /* 25152 */:
            case ID_CONTENT_ENCODINGS /* 28032 */:
            case ID_BLOCK_ADDITIONS /* 30113 */:
            case ID_PROJECTION /* 30320 */:
            case ID_SEEK_HEAD /* 290298740 */:
            case 357149030:
            case ID_TRACKS /* 374648427 */:
            case ID_SEGMENT /* 408125543 */:
            case ID_EBML /* 440786851 */:
            case ID_CUES /* 475249515 */:
            case ID_CLUSTER /* 524531317 */:
                return 1;
            case ID_BLOCK /* 161 */:
            case ID_SIMPLE_BLOCK /* 163 */:
            case ID_BLOCK_ADDITIONAL /* 165 */:
            case ID_BLOCK_ADD_ID_EXTRA_DATA /* 16877 */:
            case ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
            case ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
            case ID_SEEK_ID /* 21419 */:
            case ID_CODEC_PRIVATE /* 25506 */:
            case ID_PROJECTION_PRIVATE /* 30322 */:
                return 4;
            case ID_SAMPLING_FREQUENCY /* 181 */:
            case ID_DURATION /* 17545 */:
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
            case ID_LUMNINANCE_MAX /* 21977 */:
            case ID_LUMNINANCE_MIN /* 21978 */:
            case ID_PROJECTION_POSE_YAW /* 30323 */:
            case ID_PROJECTION_POSE_PITCH /* 30324 */:
            case ID_PROJECTION_POSE_ROLL /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    public void handleBlockAddIDExtraData(Track track, ExtractorInput extractorInput, int i4) {
        if (track.blockAddIdType != 1685485123 && track.blockAddIdType != 1685480259) {
            extractorInput.skipFully(i4);
            return;
        }
        byte[] bArr = new byte[i4];
        track.dolbyVisionConfigBytes = bArr;
        extractorInput.readFully(bArr, 0, i4);
    }

    public void handleBlockAdditionalData(Track track, int i4, ExtractorInput extractorInput, int i5) {
        if (i4 != 4 || !CODEC_ID_VP9.equals(track.codecId)) {
            extractorInput.skipFully(i5);
        } else {
            this.supplementalData.reset(i5);
            extractorInput.readFully(this.supplementalData.getData(), 0, i5);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        if (this.parseSubtitlesDuringExtraction) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
    }

    public void integerElement(int i4, long j4) throws ParserException {
        if (i4 == ID_CONTENT_ENCODING_ORDER) {
            if (j4 == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j4 + " not supported", null);
        }
        if (i4 == ID_CONTENT_ENCODING_SCOPE) {
            if (j4 == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j4 + " not supported", null);
        }
        switch (i4) {
            case ID_TRACK_TYPE /* 131 */:
                getCurrentTrack(i4).type = (int) j4;
                return;
            case 136:
                getCurrentTrack(i4).flagDefault = j4 == 1;
                return;
            case ID_BLOCK_DURATION /* 155 */:
                this.blockDurationUs = scaleTimecodeToUs(j4);
                return;
            case ID_CHANNELS /* 159 */:
                getCurrentTrack(i4).channelCount = (int) j4;
                return;
            case ID_PIXEL_WIDTH /* 176 */:
                getCurrentTrack(i4).width = (int) j4;
                return;
            case ID_CUE_TIME /* 179 */:
                assertInCues(i4);
                this.cueTimesUs.add(scaleTimecodeToUs(j4));
                return;
            case ID_PIXEL_HEIGHT /* 186 */:
                getCurrentTrack(i4).height = (int) j4;
                return;
            case ID_TRACK_NUMBER /* 215 */:
                getCurrentTrack(i4).number = (int) j4;
                return;
            case ID_TIME_CODE /* 231 */:
                this.clusterTimecodeUs = scaleTimecodeToUs(j4);
                return;
            case ID_BLOCK_ADD_ID /* 238 */:
                this.blockAdditionalId = (int) j4;
                return;
            case ID_CUE_CLUSTER_POSITION /* 241 */:
                if (this.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                assertInCues(i4);
                this.cueClusterPositions.add(j4);
                this.seenClusterPositionForCurrentCuePoint = true;
                return;
            case ID_REFERENCE_BLOCK /* 251 */:
                this.blockHasReferenceBlock = true;
                return;
            case ID_BLOCK_ADD_ID_TYPE /* 16871 */:
                getCurrentTrack(i4).blockAddIdType = (int) j4;
                return;
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                if (j4 == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j4 + " not supported", null);
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
                if (j4 < 1 || j4 > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j4 + " not supported", null);
                }
                return;
            case ID_EBML_READ_VERSION /* 17143 */:
                if (j4 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j4 + " not supported", null);
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                if (j4 == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j4 + " not supported", null);
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                if (j4 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j4 + " not supported", null);
            case ID_SEEK_POSITION /* 21420 */:
                this.seekEntryPosition = j4 + this.segmentContentPosition;
                return;
            case ID_STEREO_MODE /* 21432 */:
                int i5 = (int) j4;
                assertInTrackEntry(i4);
                if (i5 == 0) {
                    this.currentTrack.stereoMode = 0;
                    return;
                }
                if (i5 == 1) {
                    this.currentTrack.stereoMode = 2;
                    return;
                } else if (i5 == 3) {
                    this.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i5 != 15) {
                        return;
                    }
                    this.currentTrack.stereoMode = 3;
                    return;
                }
            case ID_DISPLAY_WIDTH /* 21680 */:
                getCurrentTrack(i4).displayWidth = (int) j4;
                return;
            case ID_DISPLAY_UNIT /* 21682 */:
                getCurrentTrack(i4).displayUnit = (int) j4;
                return;
            case ID_DISPLAY_HEIGHT /* 21690 */:
                getCurrentTrack(i4).displayHeight = (int) j4;
                return;
            case ID_FLAG_FORCED /* 21930 */:
                getCurrentTrack(i4).flagForced = j4 == 1;
                return;
            case ID_COLOUR_BITS_PER_CHANNEL /* 21938 */:
                assertInTrackEntry(i4);
                Track track = this.currentTrack;
                track.hasColorInfo = true;
                track.bitsPerChannel = (int) j4;
                return;
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
                getCurrentTrack(i4).maxBlockAdditionId = (int) j4;
                return;
            case ID_CODEC_DELAY /* 22186 */:
                getCurrentTrack(i4).codecDelayNs = j4;
                return;
            case ID_SEEK_PRE_ROLL /* 22203 */:
                getCurrentTrack(i4).seekPreRollNs = j4;
                return;
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
                getCurrentTrack(i4).audioBitDepth = (int) j4;
                return;
            case ID_DISCARD_PADDING /* 30114 */:
                this.blockGroupDiscardPaddingNs = j4;
                return;
            case ID_PROJECTION_TYPE /* 30321 */:
                assertInTrackEntry(i4);
                int i6 = (int) j4;
                if (i6 == 0) {
                    this.currentTrack.projectionType = 0;
                    return;
                }
                if (i6 == 1) {
                    this.currentTrack.projectionType = 1;
                    return;
                } else if (i6 == 2) {
                    this.currentTrack.projectionType = 2;
                    return;
                } else {
                    if (i6 != 3) {
                        return;
                    }
                    this.currentTrack.projectionType = 3;
                    return;
                }
            case ID_DEFAULT_DURATION /* 2352003 */:
                getCurrentTrack(i4).defaultSampleDurationNs = (int) j4;
                return;
            case ID_TIMECODE_SCALE /* 2807729 */:
                this.timecodeScale = j4;
                return;
            default:
                switch (i4) {
                    case ID_COLOUR_RANGE /* 21945 */:
                        assertInTrackEntry(i4);
                        int i7 = (int) j4;
                        if (i7 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i7 != 2) {
                                return;
                            }
                            this.currentTrack.colorRange = 1;
                            return;
                        }
                    case ID_COLOUR_TRANSFER /* 21946 */:
                        assertInTrackEntry(i4);
                        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j4);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.currentTrack.colorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case ID_COLOUR_PRIMARIES /* 21947 */:
                        assertInTrackEntry(i4);
                        this.currentTrack.hasColorInfo = true;
                        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j4);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.currentTrack.colorSpace = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case ID_MAX_CLL /* 21948 */:
                        getCurrentTrack(i4).maxContentLuminance = (int) j4;
                        return;
                    case ID_MAX_FALL /* 21949 */:
                        getCurrentTrack(i4).maxFrameAverageLuminance = (int) j4;
                        return;
                    default:
                        return;
                }
        }
    }

    public boolean isLevel1Element(int i4) {
        return i4 == 357149030 || i4 == ID_CLUSTER || i4 == ID_CUES || i4 == ID_TRACKS;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        this.haveOutputSample = false;
        boolean z3 = true;
        while (z3 && !this.haveOutputSample) {
            z3 = this.reader.read(extractorInput);
            if (z3 && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z3) {
            return 0;
        }
        for (int i4 = 0; i4 < this.tracks.size(); i4++) {
            Track trackValueAt = this.tracks.valueAt(i4);
            trackValueAt.assertOutputInitialized();
            trackValueAt.outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j4, long j5) {
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetWriteSampleData();
        for (int i4 = 0; i4 < this.tracks.size(); i4++) {
            this.tracks.valueAt(i4).reset();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        return new Sniffer().sniff(extractorInput);
    }

    public void startMasterElement(int i4, long j4, long j5) throws ParserException {
        assertInitialized();
        if (i4 == 160) {
            this.blockHasReferenceBlock = false;
            this.blockGroupDiscardPaddingNs = 0L;
            return;
        }
        if (i4 == ID_TRACK_ENTRY) {
            this.currentTrack = new Track();
            return;
        }
        if (i4 == ID_CUE_POINT) {
            this.seenClusterPositionForCurrentCuePoint = false;
            return;
        }
        if (i4 == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1L;
            return;
        }
        if (i4 == ID_CONTENT_ENCRYPTION) {
            getCurrentTrack(i4).hasContentEncryption = true;
            return;
        }
        if (i4 == ID_MASTERING_METADATA) {
            getCurrentTrack(i4).hasColorInfo = true;
            return;
        }
        if (i4 == ID_SEGMENT) {
            long j6 = this.segmentContentPosition;
            if (j6 != -1 && j6 != j4) {
                throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.segmentContentPosition = j4;
            this.segmentContentSize = j5;
            return;
        }
        if (i4 == ID_CUES) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (i4 == ID_CLUSTER && !this.sentSeekMap) {
            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                this.seekForCues = true;
            } else {
                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                this.sentSeekMap = true;
            }
        }
    }

    public void stringElement(int i4, String str) throws ParserException {
        if (i4 == 134) {
            getCurrentTrack(i4).codecId = str;
            return;
        }
        if (i4 != ID_DOC_TYPE) {
            if (i4 == ID_NAME) {
                getCurrentTrack(i4).name = str;
                return;
            } else {
                if (i4 != ID_LANGUAGE) {
                    return;
                }
                getCurrentTrack(i4).language = str;
                return;
            }
        }
        if (DOC_TYPE_WEBM.equals(str) || DOC_TYPE_MATROSKA.equals(str)) {
            return;
        }
        throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public MatroskaExtractor(int i4) {
        this(new DefaultEbmlReader(), i4 | 2, SubtitleParser.Factory.UNSUPPORTED);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory) {
        this(new DefaultEbmlReader(), 0, factory);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory, int i4) {
        this(new DefaultEbmlReader(), i4, factory);
    }

    public MatroskaExtractor(EbmlReader ebmlReader, int i4, SubtitleParser.Factory factory) {
        this.segmentContentPosition = -1L;
        this.timecodeScale = C.TIME_UNSET;
        this.durationTimecode = C.TIME_UNSET;
        this.durationUs = C.TIME_UNSET;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = C.TIME_UNSET;
        this.reader = ebmlReader;
        ebmlReader.init(new InnerEbmlProcessor());
        this.subtitleParserFactory = factory;
        this.seekForCuesEnabled = (i4 & 1) == 0;
        this.parseSubtitlesDuringExtraction = (i4 & 2) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.supplementalData = new ParsableByteArray();
        this.blockSampleSizes = new int[1];
    }
}
