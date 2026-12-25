package androidx.media3.container;

import B.j;
import Z1.AbstractC0374y;
import Z1.S;
import Z1.V;
import Z1.W;
import Z1.Y;
import Z1.z0;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.UnstableApi;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p007b2.b;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class NalUnitUtil {
    public static final int EXTENDED_SAR = 255;
    public static final int H264_NAL_UNIT_TYPE_AUD = 9;
    public static final int H264_NAL_UNIT_TYPE_IDR = 5;
    public static final int H264_NAL_UNIT_TYPE_NON_IDR = 1;
    public static final int H264_NAL_UNIT_TYPE_PARTITION_A = 2;
    public static final int H264_NAL_UNIT_TYPE_PPS = 8;
    public static final int H264_NAL_UNIT_TYPE_PREFIX = 14;
    public static final int H264_NAL_UNIT_TYPE_SEI = 6;
    public static final int H264_NAL_UNIT_TYPE_SPS = 7;
    public static final int H265_NAL_UNIT_TYPE_AUD = 35;
    public static final int H265_NAL_UNIT_TYPE_BLA_W_LP = 16;
    public static final int H265_NAL_UNIT_TYPE_CRA = 21;
    public static final int H265_NAL_UNIT_TYPE_PPS = 34;
    public static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final int H265_NAL_UNIT_TYPE_RASL_R = 9;
    public static final int H265_NAL_UNIT_TYPE_SPS = 33;
    public static final int H265_NAL_UNIT_TYPE_SUFFIX_SEI = 40;
    public static final int H265_NAL_UNIT_TYPE_VPS = 32;
    private static final int INVALID_ID = -1;

    @Deprecated
    public static final int NAL_UNIT_TYPE_AUD = 9;

    @Deprecated
    public static final int NAL_UNIT_TYPE_IDR = 5;

    @Deprecated
    public static final int NAL_UNIT_TYPE_NON_IDR = 1;

    @Deprecated
    public static final int NAL_UNIT_TYPE_PARTITION_A = 2;

    @Deprecated
    public static final int NAL_UNIT_TYPE_PPS = 8;

    @Deprecated
    public static final int NAL_UNIT_TYPE_PREFIX = 14;

    @Deprecated
    public static final int NAL_UNIT_TYPE_SEI = 6;

    @Deprecated
    public static final int NAL_UNIT_TYPE_SPS = 7;
    private static final String TAG = "NalUnitUtil";
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object scratchEscapePositionsLock = new Object();
    private static int[] scratchEscapePositions = new int[10];

    public static final class H265LayerInfo {
        public final int layerIdInVps;
        public final int viewId;

        public H265LayerInfo(int i4, int i5) {
            this.layerIdInVps = i4;
            this.viewId = i5;
        }
    }

    public static final class H265NalHeader {
        public final int layerId;
        public final int nalUnitType;
        public final int temporalId;

        public H265NalHeader(int i4, int i5, int i6) {
            this.nalUnitType = i4;
            this.layerId = i5;
            this.temporalId = i6;
        }
    }

    public static final class H265ProfileTierLevel {
        public final int[] constraintBytes;
        public final int generalLevelIdc;
        public final int generalProfileCompatibilityFlags;
        public final int generalProfileIdc;
        public final int generalProfileSpace;
        public final boolean generalTierFlag;

        public H265ProfileTierLevel(int i4, boolean z3, int i5, int i6, int[] iArr, int i7) {
            this.generalProfileSpace = i4;
            this.generalTierFlag = z3;
            this.generalProfileIdc = i5;
            this.generalProfileCompatibilityFlags = i6;
            this.constraintBytes = iArr;
            this.generalLevelIdc = i7;
        }
    }

    public static final class H265ProfileTierLevelsAndIndices {
        public final int[] indices;
        public final Y profileTierLevels;

        public H265ProfileTierLevelsAndIndices(List<H265ProfileTierLevel> list, int[] iArr) {
            this.profileTierLevels = Y.o(list);
            this.indices = iArr;
        }
    }

    public static final class H265RepFormat {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int chromaFormatIdc;
        public final int height;
        public final int width;

        public H265RepFormat(int i4, int i5, int i6, int i7, int i8) {
            this.chromaFormatIdc = i4;
            this.bitDepthLumaMinus8 = i5;
            this.bitDepthChromaMinus8 = i6;
            this.width = i7;
            this.height = i8;
        }
    }

    public static final class H265RepFormatsAndIndices {
        public final int[] indices;
        public final Y repFormats;

        public H265RepFormatsAndIndices(List<H265RepFormat> list, int[] iArr) {
            this.repFormats = Y.o(list);
            this.indices = iArr;
        }
    }

    public static final class H265Sei3dRefDisplayInfoData {
        public final int exponentRefDisplayWidth;
        public final int exponentRefViewingDist;
        public final int leftViewId;
        public final int mantissaRefDisplayWidth;
        public final int mantissaRefViewingDist;
        public final int numRefDisplays;
        public final int precRefDisplayWidth;
        public final int precRefViewingDist;
        public final int rightViewId;

        public H265Sei3dRefDisplayInfoData(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            this.precRefDisplayWidth = i4;
            this.precRefViewingDist = i5;
            this.numRefDisplays = i6;
            this.leftViewId = i7;
            this.rightViewId = i8;
            this.exponentRefDisplayWidth = i9;
            this.mantissaRefDisplayWidth = i10;
            this.exponentRefViewingDist = i11;
            this.mantissaRefViewingDist = i12;
        }
    }

    public static final class H265SpsData {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int chromaFormatIdc;
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int height;
        public final int maxNumReorderPics;
        public final H265NalHeader nalHeader;
        public final float pixelWidthHeightRatio;
        public final H265ProfileTierLevel profileTierLevel;
        public final int seqParameterSetId;
        public final int width;

        public H265SpsData(H265NalHeader h265NalHeader, H265ProfileTierLevel h265ProfileTierLevel, int i4, int i5, int i6, int i7, int i8, int i9, float f4, int i10, int i11, int i12, int i13) {
            this.nalHeader = h265NalHeader;
            this.profileTierLevel = h265ProfileTierLevel;
            this.chromaFormatIdc = i4;
            this.bitDepthLumaMinus8 = i5;
            this.bitDepthChromaMinus8 = i6;
            this.seqParameterSetId = i7;
            this.width = i8;
            this.height = i9;
            this.pixelWidthHeightRatio = f4;
            this.maxNumReorderPics = i10;
            this.colorSpace = i11;
            this.colorRange = i12;
            this.colorTransfer = i13;
        }
    }

    public static final class H265VideoSignalInfo {
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;

        public H265VideoSignalInfo(int i4, int i5, int i6) {
            this.colorSpace = i4;
            this.colorRange = i5;
            this.colorTransfer = i6;
        }
    }

    public static final class H265VideoSignalInfosAndIndices {
        public final int[] indices;
        public final Y videoSignalInfos;

        public H265VideoSignalInfosAndIndices(List<H265VideoSignalInfo> list, int[] iArr) {
            this.videoSignalInfos = Y.o(list);
            this.indices = iArr;
        }
    }

    public static final class H265VpsData {
        public final Y layerInfos;
        public final H265NalHeader nalHeader;
        public final H265ProfileTierLevelsAndIndices profileTierLevelsAndIndices;
        public final H265RepFormatsAndIndices repFormatsAndIndices;
        public final H265VideoSignalInfosAndIndices videoSignalInfosAndIndices;

        public H265VpsData(H265NalHeader h265NalHeader, List<H265LayerInfo> list, H265ProfileTierLevelsAndIndices h265ProfileTierLevelsAndIndices, H265RepFormatsAndIndices h265RepFormatsAndIndices, H265VideoSignalInfosAndIndices h265VideoSignalInfosAndIndices) {
            Y yO;
            this.nalHeader = h265NalHeader;
            if (list != null) {
                yO = Y.o(list);
            } else {
                W w3 = Y.f5444e;
                yO = z0.f5540h;
            }
            this.layerInfos = yO;
            this.profileTierLevelsAndIndices = h265ProfileTierLevelsAndIndices;
            this.repFormatsAndIndices = h265RepFormatsAndIndices;
            this.videoSignalInfosAndIndices = h265VideoSignalInfosAndIndices;
        }
    }

    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int i4, int i5, boolean z3) {
            this.picParameterSetId = i4;
            this.seqParameterSetId = i5;
            this.bottomFieldPicOrderInFramePresentFlag = z3;
        }
    }

    public static final class SpsData {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int constraintsFlagsAndReservedZero2Bits;
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int levelIdc;
        public final int maxNumRefFrames;
        public final int maxNumReorderFrames;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthHeightRatio;
        public final int profileIdc;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f4, int i11, int i12, boolean z3, boolean z4, int i13, int i14, int i15, boolean z5, int i16, int i17, int i18, int i19) {
            this.profileIdc = i4;
            this.constraintsFlagsAndReservedZero2Bits = i5;
            this.levelIdc = i6;
            this.seqParameterSetId = i7;
            this.maxNumRefFrames = i8;
            this.width = i9;
            this.height = i10;
            this.pixelWidthHeightRatio = f4;
            this.bitDepthLumaMinus8 = i11;
            this.bitDepthChromaMinus8 = i12;
            this.separateColorPlaneFlag = z3;
            this.frameMbsOnlyFlag = z4;
            this.frameNumLength = i13;
            this.picOrderCountType = i14;
            this.picOrderCntLsbLength = i15;
            this.deltaPicOrderAlwaysZeroFlag = z5;
            this.colorSpace = i16;
            this.colorRange = i17;
            this.colorTransfer = i18;
            this.maxNumReorderFrames = i19;
        }
    }

    private NalUnitUtil() {
    }

    private static int applyConformanceWindowToHeight(int i4, int i5, int i6, int i7) {
        return i4 - ((i6 + i7) * (i5 == 1 ? 2 : 1));
    }

    private static int applyConformanceWindowToWidth(int i4, int i5, int i6, int i7) {
        int i8 = 2;
        if (i5 != 1 && i5 != 2) {
            i8 = 1;
        }
        return i4 - ((i6 + i7) * i8);
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static String createCodecStringFromH265SpsPalyoad(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        parsableNalUnitBitArray.skipBits(4);
        int bits = parsableNalUnitBitArray.readBits(3);
        parsableNalUnitBitArray.skipBit();
        H265ProfileTierLevel h265ProfileTierLevel = parseH265ProfileTierLevel(parsableNalUnitBitArray, true, bits, null);
        return CodecSpecificDataUtil.buildHevcCodecString(h265ProfileTierLevel.generalProfileSpace, h265ProfileTierLevel.generalTierFlag, h265ProfileTierLevel.generalProfileIdc, h265ProfileTierLevel.generalProfileCompatibilityFlags, h265ProfileTierLevel.constraintBytes, h265ProfileTierLevel.generalLevelIdc);
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 1;
            if (i6 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i7 = byteBuffer.get(i4) & 255;
            if (i5 == 3) {
                if (i7 == 1 && (byteBuffer.get(i6) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i4 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i7 == 0) {
                i5++;
            }
            if (i7 != 0) {
                i5 = 0;
            }
            i4 = i6;
        }
    }

    public static int findNalUnit(byte[] bArr, int i4, int i5, boolean[] zArr) {
        int i6 = i5 - i4;
        Assertions.checkState(i6 >= 0);
        if (i6 == 0) {
            return i5;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i4 - 3;
        }
        if (i6 > 1 && zArr[1] && bArr[i4] == 1) {
            clearPrefixFlags(zArr);
            return i4 - 2;
        }
        if (i6 > 2 && zArr[2] && bArr[i4] == 0 && bArr[i4 + 1] == 1) {
            clearPrefixFlags(zArr);
            return i4 - 1;
        }
        int i7 = i5 - 1;
        int i8 = i4 + 2;
        while (i8 < i7) {
            byte b4 = bArr[i8];
            if ((b4 & 254) == 0) {
                int i9 = i8 - 2;
                if (bArr[i9] == 0 && bArr[i8 - 1] == 0 && b4 == 1) {
                    clearPrefixFlags(zArr);
                    return i9;
                }
                i8 -= 2;
            }
            i8 += 3;
        }
        zArr[0] = i6 <= 2 ? !(i6 != 2 ? !(zArr[1] && bArr[i7] == 1) : !(zArr[2] && bArr[i5 + (-2)] == 0 && bArr[i7] == 1)) : bArr[i5 + (-3)] == 0 && bArr[i5 + (-2)] == 0 && bArr[i7] == 1;
        zArr[1] = i6 <= 1 ? zArr[2] && bArr[i7] == 0 : bArr[i5 + (-2)] == 0 && bArr[i7] == 0;
        zArr[2] = bArr[i7] == 0;
        return i5;
    }

    private static Y findNalUnitPositions(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        V vN = Y.n();
        int i4 = 0;
        while (i4 < bArr.length) {
            int iFindNalUnit = findNalUnit(bArr, i4, bArr.length, zArr);
            if (iFindNalUnit != bArr.length) {
                vN.a(Integer.valueOf(iFindNalUnit));
            }
            i4 = iFindNalUnit + 3;
        }
        return vN.h();
    }

    private static int findNextUnescapeIndex(byte[] bArr, int i4, int i5) {
        while (i4 < i5 - 2) {
            if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public static String getH265BaseLayerCodecsString(List<byte[]> list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            byte[] bArr = list.get(i4);
            int length = bArr.length;
            if (length > 3) {
                Y yFindNalUnitPositions = findNalUnitPositions(bArr);
                for (int i5 = 0; i5 < yFindNalUnitPositions.size(); i5++) {
                    if (((Integer) yFindNalUnitPositions.get(i5)).intValue() + 3 < length) {
                        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, ((Integer) yFindNalUnitPositions.get(i5)).intValue() + 3, length);
                        H265NalHeader h265NalHeader = parseH265NalHeader(parsableNalUnitBitArray);
                        if (h265NalHeader.nalUnitType == 33 && h265NalHeader.layerId == 0) {
                            return createCodecStringFromH265SpsPalyoad(parsableNalUnitBitArray);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int getH265NalUnitType(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i4) {
        return bArr[i4 + 3] & 31;
    }

    public static boolean isH264NalUnitDependedOn(byte b4) {
        if (((b4 & 96) >> 5) != 0) {
            return true;
        }
        int i4 = b4 & 31;
        return (i4 == 1 || i4 == 9 || i4 == 14) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isNalUnitSei(String str, byte b4) {
        if (MimeTypes.VIDEO_H264.equals(str) && (b4 & 31) == 6) {
            return true;
        }
        return MimeTypes.VIDEO_H265.equals(str) && ((b4 & 126) >> 1) == 39;
    }

    private static H265NalHeader parseH265NalHeader(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        parsableNalUnitBitArray.skipBit();
        return new H265NalHeader(parsableNalUnitBitArray.readBits(6), parsableNalUnitBitArray.readBits(6), parsableNalUnitBitArray.readBits(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    private static H265ProfileTierLevel parseH265ProfileTierLevel(ParsableNalUnitBitArray parsableNalUnitBitArray, boolean z3, int i4, H265ProfileTierLevel h265ProfileTierLevel) {
        int[] iArr;
        int i5;
        boolean z4;
        int i6;
        int i7;
        boolean bit;
        int bits;
        int i8;
        int i9;
        int[] iArr2 = new int[6];
        if (!z3) {
            if (h265ProfileTierLevel != null) {
                int i10 = h265ProfileTierLevel.generalProfileSpace;
                bit = h265ProfileTierLevel.generalTierFlag;
                bits = h265ProfileTierLevel.generalProfileIdc;
                i8 = h265ProfileTierLevel.generalProfileCompatibilityFlags;
                iArr2 = h265ProfileTierLevel.constraintBytes;
                i5 = i10;
            } else {
                iArr = iArr2;
                i5 = 0;
                z4 = false;
                i6 = 0;
                i7 = 0;
            }
            int bits2 = parsableNalUnitBitArray.readBits(8);
            i9 = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                if (parsableNalUnitBitArray.readBit()) {
                    i9 += 88;
                }
                if (parsableNalUnitBitArray.readBit()) {
                    i9 += 8;
                }
            }
            parsableNalUnitBitArray.skipBits(i9);
            if (i4 > 0) {
                parsableNalUnitBitArray.skipBits((8 - i4) * 2);
            }
            return new H265ProfileTierLevel(i5, z4, i6, i7, iArr, bits2);
        }
        int bits3 = parsableNalUnitBitArray.readBits(2);
        bit = parsableNalUnitBitArray.readBit();
        bits = parsableNalUnitBitArray.readBits(5);
        i8 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (parsableNalUnitBitArray.readBit()) {
                i8 |= 1 << i12;
            }
        }
        for (int i13 = 0; i13 < 6; i13++) {
            iArr2[i13] = parsableNalUnitBitArray.readBits(8);
        }
        i5 = bits3;
        iArr = iArr2;
        z4 = bit;
        i6 = bits;
        i7 = i8;
        int bits4 = parsableNalUnitBitArray.readBits(8);
        i9 = 0;
        while (i11 < i4) {
            if (parsableNalUnitBitArray.readBit()) {
                i9 += 88;
            }
            if (parsableNalUnitBitArray.readBit()) {
                i9 += 8;
            }
        }
        parsableNalUnitBitArray.skipBits(i9);
        if (i4 > 0) {
            parsableNalUnitBitArray.skipBits((8 - i4) * 2);
        }
        return new H265ProfileTierLevel(i5, z4, i6, i7, iArr, bits4);
    }

    private static H265RepFormat parseH265RepFormat(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int i4;
        int i5;
        int bits;
        int bits2 = parsableNalUnitBitArray.readBits(16);
        int bits3 = parsableNalUnitBitArray.readBits(16);
        if (parsableNalUnitBitArray.readBit()) {
            int bits4 = parsableNalUnitBitArray.readBits(2);
            if (bits4 == 3) {
                parsableNalUnitBitArray.skipBit();
            }
            int bits5 = parsableNalUnitBitArray.readBits(4);
            bits = parsableNalUnitBitArray.readBits(4);
            i5 = bits5;
            i4 = bits4;
        } else {
            i4 = 0;
            i5 = 0;
            bits = 0;
        }
        if (parsableNalUnitBitArray.readBit()) {
            int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            bits2 = applyConformanceWindowToWidth(bits2, i4, unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2);
            bits3 = applyConformanceWindowToHeight(bits3, i4, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt4);
        }
        return new H265RepFormat(i4, i5, bits, bits2, bits3);
    }

    private static H265RepFormatsAndIndices parseH265RepFormatsAndIndices(ParsableNalUnitBitArray parsableNalUnitBitArray, int i4) {
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int i5 = unsignedExpGolombCodedInt + 1;
        W w3 = Y.f5444e;
        AbstractC0374y.b(i5, "expectedSize");
        AbstractC0374y.b(i5, "initialCapacity");
        Object[] objArrCopyOf = new Object[i5];
        int[] iArr = new int[i4];
        int i6 = 0;
        int i7 = 0;
        boolean z3 = false;
        while (i6 < i5) {
            H265RepFormat h265RepFormat = parseH265RepFormat(parsableNalUnitBitArray);
            h265RepFormat.getClass();
            int iG = S.g(objArrCopyOf.length, i7 + 1);
            if (iG > objArrCopyOf.length || z3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iG);
                z3 = false;
            }
            objArrCopyOf[i7] = h265RepFormat;
            i6++;
            i7++;
        }
        if (i5 <= 1 || !parsableNalUnitBitArray.readBit()) {
            for (int i8 = 1; i8 < i4; i8++) {
                iArr[i8] = Math.min(i8, unsignedExpGolombCodedInt);
            }
        } else {
            int iC = b.c(i5, RoundingMode.CEILING);
            for (int i9 = 1; i9 < i4; i9++) {
                iArr[i9] = parsableNalUnitBitArray.readBits(iC);
            }
        }
        return new H265RepFormatsAndIndices(Y.m(objArrCopyOf, i7), iArr);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0004 */
    public static H265Sei3dRefDisplayInfoData parseH265Sei3dRefDisplayInfo(byte[] bArr, int i4, int i5) {
        byte b4;
        int i6 = i4 + 2;
        do {
            i5--;
            b4 = bArr[i5];
            if (b4 != 0) {
                break;
            }
        } while (i5 > i6);
        if (b4 != 0 && i5 > i6) {
            ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i6, i5 + 1);
            while (parsableNalUnitBitArray.canReadBits(16)) {
                int bits = parsableNalUnitBitArray.readBits(8);
                int i7 = 0;
                while (bits == 255) {
                    i7 += 255;
                    bits = parsableNalUnitBitArray.readBits(8);
                }
                int i8 = i7 + bits;
                int bits2 = parsableNalUnitBitArray.readBits(8);
                int i9 = 0;
                while (bits2 == 255) {
                    i9 += 255;
                    bits2 = parsableNalUnitBitArray.readBits(8);
                }
                int i10 = i9 + bits2;
                if (i10 == 0 || !parsableNalUnitBitArray.canReadBits(i10)) {
                    break;
                }
                if (i8 == 176) {
                    int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    boolean bit = parsableNalUnitBitArray.readBit();
                    int unsignedExpGolombCodedInt2 = bit ? parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() : 0;
                    int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    int unsignedExpGolombCodedInt4 = -1;
                    int unsignedExpGolombCodedInt5 = -1;
                    int bits3 = -1;
                    int bits4 = -1;
                    int bits5 = -1;
                    int bits6 = -1;
                    for (int i11 = 0; i11 <= unsignedExpGolombCodedInt3; i11++) {
                        unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                        unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                        bits3 = parsableNalUnitBitArray.readBits(6);
                        if (bits3 == 63) {
                            return null;
                        }
                        bits4 = parsableNalUnitBitArray.readBits(bits3 == 0 ? Math.max(0, unsignedExpGolombCodedInt - 30) : Math.max(0, (bits3 + unsignedExpGolombCodedInt) - 31));
                        if (bit) {
                            bits5 = parsableNalUnitBitArray.readBits(6);
                            if (bits5 == 63) {
                                return null;
                            }
                            bits6 = parsableNalUnitBitArray.readBits(bits5 == 0 ? Math.max(0, unsignedExpGolombCodedInt2 - 30) : Math.max(0, (bits5 + unsignedExpGolombCodedInt2) - 31));
                        }
                        if (parsableNalUnitBitArray.readBit()) {
                            parsableNalUnitBitArray.skipBits(10);
                        }
                    }
                    return new H265Sei3dRefDisplayInfoData(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3 + 1, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, bits3, bits4, bits5, bits6);
                }
            }
        }
        return null;
    }

    public static H265SpsData parseH265SpsNalUnit(byte[] bArr, int i4, int i5, H265VpsData h265VpsData) {
        return parseH265SpsNalUnitPayload(bArr, i4 + 2, i5, parseH265NalHeader(new ParsableNalUnitBitArray(bArr, i4, i5)), h265VpsData);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    public static H265SpsData parseH265SpsNalUnitPayload(byte[] bArr, int i4, int i5, H265NalHeader h265NalHeader, H265VpsData h265VpsData) {
        int unsignedExpGolombCodedInt;
        int i6;
        int i7;
        int i8;
        int i9;
        int iMax;
        float f4;
        int i10;
        int i11;
        int i12;
        int i13;
        int iIsoColorPrimariesToColorSpace;
        int i14;
        H265VideoSignalInfosAndIndices h265VideoSignalInfosAndIndices;
        int i15;
        int iIsoTransferCharacteristicsToColorTransfer;
        H265RepFormatsAndIndices h265RepFormatsAndIndices;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i4, i5);
        parsableNalUnitBitArray.skipBits(4);
        int bits = parsableNalUnitBitArray.readBits(3);
        boolean z3 = h265NalHeader.layerId != 0 && bits == 7;
        int i16 = (h265VpsData == null || h265VpsData.layerInfos.isEmpty()) ? 0 : ((H265LayerInfo) h265VpsData.layerInfos.get(Math.min(h265NalHeader.layerId, h265VpsData.layerInfos.size() - 1))).layerIdInVps;
        H265ProfileTierLevel h265ProfileTierLevel = null;
        if (!z3) {
            parsableNalUnitBitArray.skipBit();
            h265ProfileTierLevel = parseH265ProfileTierLevel(parsableNalUnitBitArray, true, bits, null);
        } else if (h265VpsData != null) {
            H265ProfileTierLevelsAndIndices h265ProfileTierLevelsAndIndices = h265VpsData.profileTierLevelsAndIndices;
            int i17 = h265ProfileTierLevelsAndIndices.indices[i16];
            if (h265ProfileTierLevelsAndIndices.profileTierLevels.size() > i17) {
                h265ProfileTierLevel = (H265ProfileTierLevel) h265VpsData.profileTierLevelsAndIndices.profileTierLevels.get(i17);
            }
        }
        int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (z3) {
            int bits2 = parsableNalUnitBitArray.readBit() ? parsableNalUnitBitArray.readBits(8) : -1;
            if (h265VpsData == null || (h265RepFormatsAndIndices = h265VpsData.repFormatsAndIndices) == null) {
                i8 = 0;
                i9 = 0;
                i7 = 0;
                unsignedExpGolombCodedInt = 0;
                i6 = 0;
            } else {
                if (bits2 == -1) {
                    bits2 = h265RepFormatsAndIndices.indices[i16];
                }
                if (bits2 == -1 || h265RepFormatsAndIndices.repFormats.size() <= bits2) {
                    i8 = 0;
                    i9 = 0;
                    i7 = 0;
                    unsignedExpGolombCodedInt = 0;
                    i6 = 0;
                } else {
                    H265RepFormat h265RepFormat = (H265RepFormat) h265VpsData.repFormatsAndIndices.repFormats.get(bits2);
                    int i18 = h265RepFormat.chromaFormatIdc;
                    i6 = h265RepFormat.width;
                    i9 = h265RepFormat.height;
                    i7 = h265RepFormat.bitDepthLumaMinus8;
                    unsignedExpGolombCodedInt = h265RepFormat.bitDepthChromaMinus8;
                    i8 = i18;
                }
            }
        } else {
            int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            if (unsignedExpGolombCodedInt3 == 3) {
                parsableNalUnitBitArray.skipBit();
            }
            int unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            if (parsableNalUnitBitArray.readBit()) {
                int unsignedExpGolombCodedInt6 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt7 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt8 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt9 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                unsignedExpGolombCodedInt4 = applyConformanceWindowToWidth(unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt7);
                unsignedExpGolombCodedInt5 = applyConformanceWindowToHeight(unsignedExpGolombCodedInt5, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt8, unsignedExpGolombCodedInt9);
            }
            int unsignedExpGolombCodedInt10 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            i6 = unsignedExpGolombCodedInt4;
            i7 = unsignedExpGolombCodedInt10;
            i8 = unsignedExpGolombCodedInt3;
            i9 = unsignedExpGolombCodedInt5;
        }
        int unsignedExpGolombCodedInt11 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (z3) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i19 = parsableNalUnitBitArray.readBit() ? 0 : bits; i19 <= bits; i19++) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                iMax = Math.max(parsableNalUnitBitArray.readUnsignedExpGolombCodedInt(), iMax);
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
        }
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (parsableNalUnitBitArray.readBit()) {
            if (z3 ? parsableNalUnitBitArray.readBit() : false) {
                parsableNalUnitBitArray.skipBits(6);
            } else if (parsableNalUnitBitArray.readBit()) {
                skipH265ScalingList(parsableNalUnitBitArray);
            }
        }
        parsableNalUnitBitArray.skipBits(2);
        if (parsableNalUnitBitArray.readBit()) {
            parsableNalUnitBitArray.skipBits(8);
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
        }
        skipH265ShortTermReferencePictureSets(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.readBit()) {
            int unsignedExpGolombCodedInt12 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            for (int i20 = 0; i20 < unsignedExpGolombCodedInt12; i20++) {
                parsableNalUnitBitArray.skipBits(unsignedExpGolombCodedInt11 + 5);
            }
        }
        parsableNalUnitBitArray.skipBits(2);
        float f5 = 1.0f;
        if (parsableNalUnitBitArray.readBit()) {
            if (parsableNalUnitBitArray.readBit()) {
                int bits3 = parsableNalUnitBitArray.readBits(8);
                if (bits3 == 255) {
                    int bits4 = parsableNalUnitBitArray.readBits(16);
                    int bits5 = parsableNalUnitBitArray.readBits(16);
                    if (bits4 != 0 && bits5 != 0) {
                        f5 = bits4 / bits5;
                    }
                } else {
                    float[] fArr = ASPECT_RATIO_IDC_VALUES;
                    if (bits3 < fArr.length) {
                        f5 = fArr[bits3];
                    } else {
                        j.v("Unexpected aspect_ratio_idc value: ", TAG, bits3);
                    }
                }
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBit();
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBits(3);
                i14 = parsableNalUnitBitArray.readBit() ? 1 : 2;
                if (parsableNalUnitBitArray.readBit()) {
                    int bits6 = parsableNalUnitBitArray.readBits(8);
                    int bits7 = parsableNalUnitBitArray.readBits(8);
                    parsableNalUnitBitArray.skipBits(8);
                    iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(bits6);
                    iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits7);
                } else {
                    iIsoColorPrimariesToColorSpace = -1;
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                }
            } else if (h265VpsData == null || (h265VideoSignalInfosAndIndices = h265VpsData.videoSignalInfosAndIndices) == null || h265VideoSignalInfosAndIndices.videoSignalInfos.size() <= (i15 = h265VideoSignalInfosAndIndices.indices[i16])) {
                iIsoColorPrimariesToColorSpace = -1;
                i14 = -1;
                iIsoTransferCharacteristicsToColorTransfer = -1;
            } else {
                H265VideoSignalInfo h265VideoSignalInfo = (H265VideoSignalInfo) h265VpsData.videoSignalInfosAndIndices.videoSignalInfos.get(i15);
                int i21 = h265VideoSignalInfo.colorSpace;
                int i22 = h265VideoSignalInfo.colorRange;
                iIsoTransferCharacteristicsToColorTransfer = h265VideoSignalInfo.colorTransfer;
                iIsoColorPrimariesToColorSpace = i21;
                i14 = i22;
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
            parsableNalUnitBitArray.skipBit();
            if (parsableNalUnitBitArray.readBit()) {
                i9 *= 2;
            }
            i11 = iIsoColorPrimariesToColorSpace;
            i12 = i14;
            i13 = iIsoTransferCharacteristicsToColorTransfer;
            f4 = f5;
            i10 = i9;
        } else {
            f4 = 1.0f;
            i10 = i9;
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        return new H265SpsData(h265NalHeader, h265ProfileTierLevel, i8, i7, unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, i6, i10, f4, iMax, i11, i12, i13);
    }

    private static H265VideoSignalInfo parseH265VideoSignalInfo(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        parsableNalUnitBitArray.skipBits(3);
        int i4 = parsableNalUnitBitArray.readBit() ? 1 : 2;
        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(parsableNalUnitBitArray.readBits(8));
        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(parsableNalUnitBitArray.readBits(8));
        parsableNalUnitBitArray.skipBits(8);
        return new H265VideoSignalInfo(iIsoColorPrimariesToColorSpace, i4, iIsoTransferCharacteristicsToColorTransfer);
    }

    private static H265VideoSignalInfosAndIndices parseH265VideoSignalInfosAndIndices(ParsableNalUnitBitArray parsableNalUnitBitArray, int i4, int i5, int[] iArr) {
        if (!parsableNalUnitBitArray.readBit() ? parsableNalUnitBitArray.readBit() : true) {
            parsableNalUnitBitArray.skipBit();
        }
        boolean bit = parsableNalUnitBitArray.readBit();
        boolean bit2 = parsableNalUnitBitArray.readBit();
        if (bit || bit2) {
            for (int i6 = 0; i6 < i5; i6++) {
                for (int i7 = 0; i7 < iArr[i6]; i7++) {
                    boolean bit3 = bit ? parsableNalUnitBitArray.readBit() : false;
                    boolean bit4 = bit2 ? parsableNalUnitBitArray.readBit() : false;
                    if (bit3) {
                        parsableNalUnitBitArray.skipBits(32);
                    }
                    if (bit4) {
                        parsableNalUnitBitArray.skipBits(18);
                    }
                }
            }
        }
        boolean bit5 = parsableNalUnitBitArray.readBit();
        int bits = bit5 ? parsableNalUnitBitArray.readBits(4) + 1 : i4;
        W w3 = Y.f5444e;
        AbstractC0374y.b(bits, "expectedSize");
        AbstractC0374y.b(bits, "initialCapacity");
        Object[] objArrCopyOf = new Object[bits];
        int[] iArr2 = new int[i4];
        int i8 = 0;
        int i9 = 0;
        boolean z3 = false;
        while (i8 < bits) {
            H265VideoSignalInfo h265VideoSignalInfo = parseH265VideoSignalInfo(parsableNalUnitBitArray);
            h265VideoSignalInfo.getClass();
            int iG = S.g(objArrCopyOf.length, i9 + 1);
            if (iG > objArrCopyOf.length || z3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iG);
                z3 = false;
            }
            objArrCopyOf[i9] = h265VideoSignalInfo;
            i8++;
            i9++;
        }
        if (bit5 && bits > 1) {
            for (int i10 = 0; i10 < i4; i10++) {
                iArr2[i10] = parsableNalUnitBitArray.readBits(4);
            }
        }
        return new H265VideoSignalInfosAndIndices(Y.m(objArrCopyOf, i9), iArr2);
    }

    public static H265VpsData parseH265VpsNalUnit(byte[] bArr, int i4, int i5) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i4, i5);
        return parseH265VpsNalUnitPayload(parsableNalUnitBitArray, parseH265NalHeader(parsableNalUnitBitArray));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r15v29, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r18v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r18v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v55, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private static H265VpsData parseH265VpsNalUnitPayload(ParsableNalUnitBitArray parsableNalUnitBitArray, H265NalHeader h265NalHeader) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        H265VideoSignalInfosAndIndices h265VideoSignalInfosAndIndices;
        int i7;
        int i8;
        boolean[][] zArr;
        int i9;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        parsableNalUnitBitArray.skipBits(4);
        boolean bit = parsableNalUnitBitArray.readBit();
        boolean bit2 = parsableNalUnitBitArray.readBit();
        int bits = parsableNalUnitBitArray.readBits(6);
        int i10 = bits + 1;
        int bits2 = parsableNalUnitBitArray.readBits(3);
        parsableNalUnitBitArray.skipBits(17);
        boolean z3 = true;
        H265ProfileTierLevel h265ProfileTierLevel = parseH265ProfileTierLevel(parsableNalUnitBitArray, true, bits2, null);
        for (int i11 = parsableNalUnitBitArray.readBit() ? 0 : bits2; i11 <= bits2; i11++) {
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        }
        int bits3 = parsableNalUnitBitArray.readBits(6);
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        H265ProfileTierLevelsAndIndices h265ProfileTierLevelsAndIndices = new H265ProfileTierLevelsAndIndices(Y.t(h265ProfileTierLevel), new int[1]);
        Object[] objArr = i10 >= 2 && unsignedExpGolombCodedInt >= 2;
        Object[] objArr2 = bit && bit2;
        int i12 = bits3 + 1;
        Object[] objArr3 = i12 >= i10;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, unsignedExpGolombCodedInt, i12);
        int[] iArr5 = new int[unsignedExpGolombCodedInt];
        int[] iArr6 = new int[unsignedExpGolombCodedInt];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i13 = 1; i13 < unsignedExpGolombCodedInt; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 <= bits3; i15++) {
                if (parsableNalUnitBitArray.readBit()) {
                    iArr4[i13][i14] = i15;
                    iArr6[i13] = i15;
                    i14++;
                }
                iArr5[i13] = i14;
            }
        }
        if (parsableNalUnitBitArray.readBit()) {
            parsableNalUnitBitArray.skipBits(64);
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
            int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int i16 = 0;
            while (i16 < unsignedExpGolombCodedInt2) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                if (i16 != 0 && !parsableNalUnitBitArray.readBit()) {
                    z3 = false;
                }
                skipH265HrdParameters(parsableNalUnitBitArray, z3, bits2);
                i16++;
                z3 = true;
            }
        }
        if (!parsableNalUnitBitArray.readBit()) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        parsableNalUnitBitArray.byteAlign();
        H265ProfileTierLevel h265ProfileTierLevel2 = parseH265ProfileTierLevel(parsableNalUnitBitArray, false, bits2, h265ProfileTierLevel);
        boolean bit3 = parsableNalUnitBitArray.readBit();
        boolean[] zArr3 = new boolean[16];
        int i17 = 0;
        for (int i18 = 0; i18 < 16; i18++) {
            boolean bit4 = parsableNalUnitBitArray.readBit();
            zArr3[i18] = bit4;
            if (bit4) {
                i17++;
            }
        }
        if (i17 == 0 || !zArr3[1]) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int[] iArr7 = new int[i17];
        for (int i19 = 0; i19 < i17 - (bit3 ? 1 : 0); i19++) {
            iArr7[i19] = parsableNalUnitBitArray.readBits(3);
        }
        int[] iArr8 = new int[i17 + 1];
        if (bit3) {
            int i20 = 1;
            while (i20 < i17) {
                int[][] iArr9 = iArr4;
                for (int i21 = 0; i21 < i20; i21++) {
                    iArr8[i20] = iArr7[i21] + 1 + iArr8[i20];
                }
                i20++;
                iArr4 = iArr9;
            }
            iArr = iArr4;
            iArr8[i17] = 6;
        } else {
            iArr = iArr4;
        }
        int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i17);
        int[] iArr11 = new int[i10];
        iArr11[0] = 0;
        boolean bit5 = parsableNalUnitBitArray.readBit();
        int i22 = 1;
        while (i22 < i10) {
            if (bit5) {
                iArr11[i22] = parsableNalUnitBitArray.readBits(6);
            } else {
                iArr11[i22] = i22;
            }
            if (bit3) {
                iArr3 = iArr7;
                int i23 = 0;
                while (i23 < i17) {
                    int i24 = i23 + 1;
                    iArr10[i22][i23] = (iArr11[i22] & ((1 << iArr8[i24]) - 1)) >> iArr8[i23];
                    i23 = i24;
                }
            } else {
                int i25 = 0;
                while (i25 < i17) {
                    iArr10[i22][i25] = parsableNalUnitBitArray.readBits(iArr7[i25] + 1);
                    i25++;
                    iArr7 = iArr7;
                }
                iArr3 = iArr7;
            }
            i22++;
            bits2 = bits2;
            iArr7 = iArr3;
        }
        int i26 = bits2;
        int[] iArr12 = new int[i12];
        int i27 = 1;
        for (int i28 = 0; i28 < i10; i28++) {
            iArr12[iArr11[i28]] = -1;
            int i29 = 0;
            for (int i30 = 0; i30 < 16; i30++) {
                if (zArr3[i30]) {
                    if (i30 == 1) {
                        iArr12[iArr11[i28]] = iArr10[i28][i29];
                    }
                    i29++;
                }
            }
            if (i28 > 0) {
                int i31 = 0;
                while (true) {
                    if (i31 >= i28) {
                        i27++;
                        break;
                    }
                    if (iArr12[iArr11[i28]] == iArr12[iArr11[i31]]) {
                        break;
                    }
                    i31++;
                }
            }
        }
        int bits4 = parsableNalUnitBitArray.readBits(4);
        if (i27 < 2 || bits4 == 0) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int[] iArr13 = new int[i27];
        for (int i32 = 0; i32 < i27; i32++) {
            iArr13[i32] = parsableNalUnitBitArray.readBits(bits4);
        }
        int[] iArr14 = new int[i12];
        for (int i33 = 0; i33 < i10; i33++) {
            iArr14[Math.min(iArr11[i33], bits3)] = i33;
        }
        V vN = Y.n();
        int i34 = 0;
        while (i34 <= bits3) {
            int iMin = Math.min(iArr12[i34], i27 - 1);
            vN.c(new H265LayerInfo(iArr14[i34], iMin >= 0 ? iArr13[iMin] : -1));
            i34++;
            iArr12 = iArr12;
        }
        z0 z0VarH = vN.h();
        if (((H265LayerInfo) z0VarH.get(0)).viewId == -1) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int i35 = 1;
        while (true) {
            if (i35 > bits3) {
                i4 = -1;
                i5 = -1;
                break;
            }
            i4 = -1;
            if (((H265LayerInfo) z0VarH.get(i35)).viewId != -1) {
                i5 = i35;
                break;
            }
            i35++;
        }
        if (i5 == i4) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, i10, i10);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls, i10, i10);
        for (int i36 = 1; i36 < i10; i36++) {
            for (int i37 = 0; i37 < i36; i37++) {
                boolean[] zArr6 = zArr4[i36];
                boolean[] zArr7 = zArr5[i36];
                boolean bit6 = parsableNalUnitBitArray.readBit();
                zArr7[i37] = bit6;
                zArr6[i37] = bit6;
            }
        }
        for (int i38 = 1; i38 < i10; i38++) {
            for (int i39 = 0; i39 < bits; i39++) {
                for (int i40 = 0; i40 < i38; i40++) {
                    boolean[] zArr8 = zArr5[i38];
                    if (zArr8[i40] && zArr5[i40][i39]) {
                        zArr8[i39] = true;
                        break;
                    }
                }
            }
        }
        int[] iArr15 = new int[i12];
        for (int i41 = 0; i41 < i10; i41++) {
            int i42 = 0;
            for (int i43 = 0; i43 < i41; i43++) {
                i42 += zArr4[i41][i43] ? 1 : 0;
            }
            iArr15[iArr11[i41]] = i42;
        }
        int i44 = 0;
        for (int i45 = 0; i45 < i10; i45++) {
            if (iArr15[iArr11[i45]] == 0) {
                i44++;
            }
        }
        if (i44 > 1) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int[] iArr16 = new int[i10];
        int[] iArr17 = new int[unsignedExpGolombCodedInt];
        if (parsableNalUnitBitArray.readBit()) {
            for (int i46 = 0; i46 < i10; i46++) {
                iArr16[i46] = parsableNalUnitBitArray.readBits(3);
            }
            i6 = i26;
        } else {
            i6 = i26;
            Arrays.fill(iArr16, 0, i10, i6);
        }
        int i47 = 0;
        while (i47 < unsignedExpGolombCodedInt) {
            boolean[][] zArr9 = zArr5;
            int[] iArr18 = iArr15;
            int[] iArr19 = iArr11;
            int iMax = 0;
            for (int i48 = 0; i48 < iArr5[i47]; i48++) {
                iMax = Math.max(iMax, iArr16[((H265LayerInfo) z0VarH.get(iArr[i47][i48])).layerIdInVps]);
            }
            iArr17[i47] = iMax + 1;
            i47++;
            iArr11 = iArr19;
            iArr15 = iArr18;
            zArr5 = zArr9;
        }
        boolean[][] zArr10 = zArr5;
        int[] iArr20 = iArr15;
        int[] iArr21 = iArr11;
        if (parsableNalUnitBitArray.readBit()) {
            int i49 = 0;
            while (i49 < bits) {
                int i50 = i49 + 1;
                for (int i51 = i50; i51 < i10; i51++) {
                    if (zArr4[i51][i49]) {
                        parsableNalUnitBitArray.skipBits(3);
                    }
                }
                i49 = i50;
            }
        }
        parsableNalUnitBitArray.skipBit();
        int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        V vN2 = Y.n();
        vN2.c(h265ProfileTierLevel);
        if (unsignedExpGolombCodedInt3 > 1) {
            H265ProfileTierLevel h265ProfileTierLevel3 = h265ProfileTierLevel2;
            vN2.c(h265ProfileTierLevel3);
            for (int i52 = 2; i52 < unsignedExpGolombCodedInt3; i52++) {
                h265ProfileTierLevel3 = parseH265ProfileTierLevel(parsableNalUnitBitArray, parsableNalUnitBitArray.readBit(), i6, h265ProfileTierLevel3);
                vN2.c(h265ProfileTierLevel3);
            }
        }
        z0 z0VarH2 = vN2.h();
        int unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + unsignedExpGolombCodedInt;
        if (unsignedExpGolombCodedInt4 > unsignedExpGolombCodedInt) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        int bits5 = parsableNalUnitBitArray.readBits(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, unsignedExpGolombCodedInt4, i12);
        int[] iArr22 = new int[unsignedExpGolombCodedInt4];
        int[] iArr23 = new int[unsignedExpGolombCodedInt4];
        int i53 = 0;
        while (i53 < unsignedExpGolombCodedInt) {
            int i54 = unsignedExpGolombCodedInt;
            iArr22[i53] = 0;
            iArr23[i53] = iArr6[i53];
            if (bits5 == 0) {
                zArr2 = zArr4;
                iArr2 = iArr17;
                i9 = i10;
                Arrays.fill(zArr11[i53], 0, iArr5[i53], true);
                iArr22[i53] = iArr5[i53];
            } else {
                i9 = i10;
                zArr2 = zArr4;
                iArr2 = iArr17;
                if (bits5 == 1) {
                    int i55 = iArr6[i53];
                    for (int i56 = 0; i56 < iArr5[i53]; i56++) {
                        zArr11[i53][i56] = iArr[i53][i56] == i55;
                    }
                    iArr22[i53] = 1;
                } else {
                    zArr11[0][0] = true;
                    iArr22[0] = 1;
                }
                i53++;
                unsignedExpGolombCodedInt = i54;
                zArr4 = zArr2;
                iArr17 = iArr2;
                i10 = i9;
            }
            i53++;
            unsignedExpGolombCodedInt = i54;
            zArr4 = zArr2;
            iArr17 = iArr2;
            i10 = i9;
        }
        int i57 = i10;
        boolean[][] zArr12 = zArr4;
        int[] iArr24 = iArr17;
        int i58 = unsignedExpGolombCodedInt;
        int[] iArr25 = new int[i12];
        int i59 = 2;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, unsignedExpGolombCodedInt4, i12);
        int i60 = 1;
        int i61 = 0;
        while (i60 < unsignedExpGolombCodedInt4) {
            if (bits5 == i59) {
                for (int i62 = 0; i62 < iArr5[i60]; i62++) {
                    zArr11[i60][i62] = parsableNalUnitBitArray.readBit();
                    int i63 = iArr22[i60];
                    boolean z4 = zArr11[i60][i62];
                    iArr22[i60] = i63 + (z4 ? 1 : 0);
                    if (z4) {
                        iArr23[i60] = iArr[i60][i62];
                    }
                }
            }
            if (i61 == 0 && iArr[i60][0] == 0 && zArr11[i60][0]) {
                for (int i64 = 1; i64 < iArr5[i60]; i64++) {
                    if (iArr[i60][i64] == i5 && zArr11[i60][i5]) {
                        i61 = i60;
                    }
                }
            }
            int i65 = 0;
            while (i65 < iArr5[i60]) {
                if (unsignedExpGolombCodedInt3 > 1) {
                    zArr13[i60][i65] = zArr11[i60][i65];
                    zArr = zArr11;
                    i7 = unsignedExpGolombCodedInt3;
                    int iC = b.c(unsignedExpGolombCodedInt3, RoundingMode.CEILING);
                    if (zArr13[i60][i65]) {
                        i8 = i5;
                        break;
                    }
                    int i66 = ((H265LayerInfo) z0VarH.get(iArr[i60][i65])).layerIdInVps;
                    int i67 = 0;
                    while (true) {
                        if (i67 >= i65) {
                            i8 = i5;
                            break;
                        }
                        i8 = i5;
                        if (zArr10[i66][((H265LayerInfo) z0VarH.get(iArr[i60][i67])).layerIdInVps]) {
                            zArr13[i60][i65] = true;
                            break;
                        }
                        i67++;
                        i5 = i8;
                    }
                    if (zArr13[i60][i65]) {
                        if (i61 <= 0 || i60 != i61) {
                            parsableNalUnitBitArray.skipBits(iC);
                        } else {
                            iArr25[i65] = parsableNalUnitBitArray.readBits(iC);
                        }
                    }
                } else {
                    i7 = unsignedExpGolombCodedInt3;
                    i8 = i5;
                    zArr = zArr11;
                }
                i65++;
                zArr11 = zArr;
                unsignedExpGolombCodedInt3 = i7;
                i5 = i8;
            }
            int i68 = unsignedExpGolombCodedInt3;
            int i69 = i5;
            boolean[][] zArr14 = zArr11;
            if (iArr22[i60] == 1 && iArr20[iArr23[i60]] > 0) {
                parsableNalUnitBitArray.skipBit();
            }
            i60++;
            zArr11 = zArr14;
            unsignedExpGolombCodedInt3 = i68;
            i5 = i69;
            i59 = 2;
        }
        if (i61 == 0) {
            return new H265VpsData(h265NalHeader, null, h265ProfileTierLevelsAndIndices, null, null);
        }
        H265RepFormatsAndIndices h265RepFormatsAndIndices = parseH265RepFormatsAndIndices(parsableNalUnitBitArray, i57);
        parsableNalUnitBitArray.skipBits(2);
        for (int i70 = 1; i70 < i57; i70++) {
            if (iArr20[iArr21[i70]] == 0) {
                parsableNalUnitBitArray.skipBit();
            }
        }
        skipH265DpbSize(parsableNalUnitBitArray, unsignedExpGolombCodedInt4, iArr24, iArr5, zArr13);
        skipToH265VuiPresentFlagAfterDpbSize(parsableNalUnitBitArray, i57, zArr12);
        if (parsableNalUnitBitArray.readBit()) {
            parsableNalUnitBitArray.byteAlign();
            h265VideoSignalInfosAndIndices = parseH265VideoSignalInfosAndIndices(parsableNalUnitBitArray, i57, i58, iArr24);
        } else {
            h265VideoSignalInfosAndIndices = null;
        }
        return new H265VpsData(h265NalHeader, z0VarH, new H265ProfileTierLevelsAndIndices(z0VarH2, iArr25), h265RepFormatsAndIndices, h265VideoSignalInfosAndIndices);
    }

    public static PpsData parsePpsNalUnit(byte[] bArr, int i4, int i5) {
        return parsePpsNalUnitPayload(bArr, i4 + 1, i5);
    }

    public static PpsData parsePpsNalUnitPayload(byte[] bArr, int i4, int i5) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i4, i5);
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        return new PpsData(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, parsableNalUnitBitArray.readBit());
    }

    public static SpsData parseSpsNalUnit(byte[] bArr, int i4, int i5) {
        return parseSpsNalUnitPayload(bArr, i4 + 1, i5);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01be  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:127:0x021c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:84:0x015e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:96:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197  */
    public static SpsData parseSpsNalUnitPayload(byte[] bArr, int i4, int i5) {
        int unsignedExpGolombCodedInt;
        boolean bit;
        int unsignedExpGolombCodedInt2;
        int unsignedExpGolombCodedInt3;
        int unsignedExpGolombCodedInt4;
        boolean z3;
        boolean bit2;
        int i6;
        int i7;
        int unsignedExpGolombCodedInt5;
        int iIsoColorPrimariesToColorSpace;
        float f4;
        int i8;
        int i9;
        float f5;
        int i10;
        int iIsoTransferCharacteristicsToColorTransfer;
        int i11;
        boolean bit3;
        boolean bit4;
        int bits;
        float[] fArr;
        int bits2;
        int bits3;
        int i12;
        int i13;
        int i14;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i4, i5);
        int bits4 = parsableNalUnitBitArray.readBits(8);
        int bits5 = parsableNalUnitBitArray.readBits(8);
        int bits6 = parsableNalUnitBitArray.readBits(8);
        int unsignedExpGolombCodedInt6 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (bits4 == 100 || bits4 == 110 || bits4 == 122 || bits4 == 244 || bits4 == 44 || bits4 == 83 || bits4 == 86 || bits4 == 118 || bits4 == 128 || bits4 == 138) {
            unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            bit = unsignedExpGolombCodedInt == 3 ? parsableNalUnitBitArray.readBit() : false;
            unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
            if (parsableNalUnitBitArray.readBit()) {
                int i15 = unsignedExpGolombCodedInt == 3 ? 12 : 8;
                int i16 = 0;
                while (i16 < i15) {
                    if (parsableNalUnitBitArray.readBit()) {
                        skipScalingList(parsableNalUnitBitArray, i16 < 6 ? 16 : 64);
                    }
                    i16++;
                }
            }
        } else {
            unsignedExpGolombCodedInt = 1;
            bit = false;
            unsignedExpGolombCodedInt2 = 0;
            unsignedExpGolombCodedInt3 = 0;
        }
        int unsignedExpGolombCodedInt7 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 4;
        int unsignedExpGolombCodedInt8 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt8 != 0) {
            if (unsignedExpGolombCodedInt8 == 1) {
                boolean bit5 = parsableNalUnitBitArray.readBit();
                parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                bits4 = bits4;
                long unsignedExpGolombCodedInt9 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                for (int i17 = 0; i17 < unsignedExpGolombCodedInt9; i17++) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                z3 = bit5;
                unsignedExpGolombCodedInt4 = 0;
            } else {
                unsignedExpGolombCodedInt4 = 0;
            }
            int unsignedExpGolombCodedInt10 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
            int unsignedExpGolombCodedInt11 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
            int unsignedExpGolombCodedInt12 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
            bit2 = parsableNalUnitBitArray.readBit();
            int i18 = (2 - (bit2 ? 1 : 0)) * unsignedExpGolombCodedInt12;
            if (!bit2) {
                parsableNalUnitBitArray.skipBit();
            }
            parsableNalUnitBitArray.skipBit();
            i6 = unsignedExpGolombCodedInt11 * 16;
            i7 = i18 * 16;
            if (parsableNalUnitBitArray.readBit()) {
                int unsignedExpGolombCodedInt13 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt14 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt15 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt16 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                if (unsignedExpGolombCodedInt == 0) {
                    i14 = 2 - (bit2 ? 1 : 0);
                    i12 = 1;
                } else {
                    if (unsignedExpGolombCodedInt == 3) {
                        i12 = 1;
                    } else {
                        i12 = 2;
                    }
                    if (unsignedExpGolombCodedInt == 1) {
                        i13 = 2;
                    } else {
                        i13 = 1;
                    }
                    i14 = i13 * (2 - (bit2 ? 1 : 0));
                }
                i6 -= (unsignedExpGolombCodedInt13 + unsignedExpGolombCodedInt14) * i12;
                i7 -= (unsignedExpGolombCodedInt15 + unsignedExpGolombCodedInt16) * i14;
            }
            int i19 = i7;
            int i20 = bits4;
            int i21 = i6;
            unsignedExpGolombCodedInt5 = ((i20 != 44 || i20 == 86 || i20 == 100 || i20 == 110 || i20 == 122 || i20 == 244) && (bits5 & 16) != 0) ? 0 : 16;
            iIsoColorPrimariesToColorSpace = -1;
            f4 = 1.0f;
            if (parsableNalUnitBitArray.readBit()) {
                if (parsableNalUnitBitArray.readBit()) {
                    bits = parsableNalUnitBitArray.readBits(8);
                    if (bits == 255) {
                        bits2 = parsableNalUnitBitArray.readBits(16);
                        bits3 = parsableNalUnitBitArray.readBits(16);
                        if (bits2 != 0 && bits3 != 0) {
                            f4 = bits2 / bits3;
                        }
                    } else {
                        fArr = ASPECT_RATIO_IDC_VALUES;
                        if (bits < fArr.length) {
                            f4 = fArr[bits];
                        } else {
                            j.v("Unexpected aspect_ratio_idc value: ", TAG, bits);
                        }
                    }
                }
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.skipBit();
                }
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.skipBits(3);
                    i11 = parsableNalUnitBitArray.readBit() ? 1 : 2;
                    if (parsableNalUnitBitArray.readBit()) {
                        int bits7 = parsableNalUnitBitArray.readBits(8);
                        int bits8 = parsableNalUnitBitArray.readBits(8);
                        parsableNalUnitBitArray.skipBits(8);
                        iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(bits7);
                        iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8);
                    } else {
                        iIsoTransferCharacteristicsToColorTransfer = -1;
                    }
                } else {
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                    i11 = -1;
                }
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.skipBits(65);
                }
                bit3 = parsableNalUnitBitArray.readBit();
                if (bit3) {
                    skipHrdParameters(parsableNalUnitBitArray);
                }
                bit4 = parsableNalUnitBitArray.readBit();
                if (bit4) {
                    skipHrdParameters(parsableNalUnitBitArray);
                }
                if (bit3 || bit4) {
                    parsableNalUnitBitArray.skipBit();
                }
                parsableNalUnitBitArray.skipBit();
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.skipBit();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                i8 = unsignedExpGolombCodedInt5;
                i9 = iIsoTransferCharacteristicsToColorTransfer;
                f5 = f4;
                i10 = i11;
            } else {
                i8 = unsignedExpGolombCodedInt5;
                i9 = -1;
                f5 = 1.0f;
                i10 = -1;
            }
            return new SpsData(i20, bits5, bits6, unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt10, i21, i19, f5, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3, bit, bit2, unsignedExpGolombCodedInt7, unsignedExpGolombCodedInt8, unsignedExpGolombCodedInt4, z3, iIsoColorPrimariesToColorSpace, i10, i9, i8);
        }
        unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 4;
        z3 = false;
        int unsignedExpGolombCodedInt17 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        int unsignedExpGolombCodedInt18 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        int unsignedExpGolombCodedInt19 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        bit2 = parsableNalUnitBitArray.readBit();
        int i110 = (2 - (bit2 ? 1 : 0)) * unsignedExpGolombCodedInt19;
        if (!bit2) {
            parsableNalUnitBitArray.skipBit();
        }
        parsableNalUnitBitArray.skipBit();
        i6 = unsignedExpGolombCodedInt18 * 16;
        i7 = i110 * 16;
        if (parsableNalUnitBitArray.readBit()) {
            int unsignedExpGolombCodedInt110 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt111 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt112 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt113 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            if (unsignedExpGolombCodedInt == 0) {
                i14 = 2 - (bit2 ? 1 : 0);
                i12 = 1;
            } else {
                if (unsignedExpGolombCodedInt == 3) {
                    i12 = 1;
                } else {
                    i12 = 2;
                }
                if (unsignedExpGolombCodedInt == 1) {
                    i13 = 2;
                } else {
                    i13 = 1;
                }
                i14 = i13 * (2 - (bit2 ? 1 : 0));
            }
            i6 -= (unsignedExpGolombCodedInt110 + unsignedExpGolombCodedInt111) * i12;
            i7 -= (unsignedExpGolombCodedInt112 + unsignedExpGolombCodedInt113) * i14;
        }
        int i111 = i7;
        int i22 = bits4;
        int i23 = i6;
        if (i22 != 44) {
        }
        iIsoColorPrimariesToColorSpace = -1;
        f4 = 1.0f;
        if (parsableNalUnitBitArray.readBit()) {
            if (parsableNalUnitBitArray.readBit()) {
                bits = parsableNalUnitBitArray.readBits(8);
                if (bits == 255) {
                    bits2 = parsableNalUnitBitArray.readBits(16);
                    bits3 = parsableNalUnitBitArray.readBits(16);
                    if (bits2 != 0) {
                        f4 = bits2 / bits3;
                    }
                } else {
                    fArr = ASPECT_RATIO_IDC_VALUES;
                    if (bits < fArr.length) {
                        f4 = fArr[bits];
                    } else {
                        j.v("Unexpected aspect_ratio_idc value: ", TAG, bits);
                    }
                }
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBit();
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBits(3);
                if (parsableNalUnitBitArray.readBit()) {
                }
                if (parsableNalUnitBitArray.readBit()) {
                    int bits9 = parsableNalUnitBitArray.readBits(8);
                    int bits10 = parsableNalUnitBitArray.readBits(8);
                    parsableNalUnitBitArray.skipBits(8);
                    iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(bits9);
                    iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits10);
                } else {
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                }
            } else {
                iIsoTransferCharacteristicsToColorTransfer = -1;
                i11 = -1;
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBits(65);
            }
            bit3 = parsableNalUnitBitArray.readBit();
            if (bit3) {
                skipHrdParameters(parsableNalUnitBitArray);
            }
            bit4 = parsableNalUnitBitArray.readBit();
            if (bit4) {
                skipHrdParameters(parsableNalUnitBitArray);
            }
            if (bit3) {
                parsableNalUnitBitArray.skipBit();
            } else {
                parsableNalUnitBitArray.skipBit();
            }
            parsableNalUnitBitArray.skipBit();
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBit();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
            i8 = unsignedExpGolombCodedInt5;
            i9 = iIsoTransferCharacteristicsToColorTransfer;
            f5 = f4;
            i10 = i11;
        } else {
            i8 = unsignedExpGolombCodedInt5;
            i9 = -1;
            f5 = 1.0f;
            i10 = -1;
        }
        return new SpsData(i22, bits5, bits6, unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt17, i23, i111, f5, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3, bit, bit2, unsignedExpGolombCodedInt7, unsignedExpGolombCodedInt8, unsignedExpGolombCodedInt4, z3, iIsoColorPrimariesToColorSpace, i10, i9, i8);
    }

    private static void skipH265DpbSize(ParsableNalUnitBitArray parsableNalUnitBitArray, int i4, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i5 = 1; i5 < i4; i5++) {
            boolean bit = parsableNalUnitBitArray.readBit();
            int i6 = 0;
            while (i6 < iArr[i5]) {
                if ((i6 <= 0 || !bit) ? i6 == 0 : parsableNalUnitBitArray.readBit()) {
                    for (int i7 = 0; i7 < iArr2[i5]; i7++) {
                        if (zArr[i5][i7]) {
                            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                        }
                    }
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                i6++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static void skipH265HrdParameters(ParsableNalUnitBitArray parsableNalUnitBitArray, boolean z3, int i4) {
        ?? r9;
        ?? r4;
        boolean bit;
        boolean bit2;
        if (z3) {
            boolean bit3 = parsableNalUnitBitArray.readBit();
            boolean bit4 = parsableNalUnitBitArray.readBit();
            if (bit3 || bit4) {
                bit = parsableNalUnitBitArray.readBit();
                if (bit) {
                    parsableNalUnitBitArray.skipBits(19);
                }
                parsableNalUnitBitArray.skipBits(8);
                if (bit) {
                    parsableNalUnitBitArray.skipBits(4);
                }
                parsableNalUnitBitArray.skipBits(15);
                r4 = bit4;
                r9 = bit3;
            } else {
                bit = false;
                r4 = bit4;
                r9 = bit3;
            }
        } else {
            r9 = 0;
            r4 = 0;
            bit = false;
        }
        for (int i5 = 0; i5 <= i4; i5++) {
            boolean bit5 = parsableNalUnitBitArray.readBit();
            if (!bit5) {
                bit5 = parsableNalUnitBitArray.readBit();
            }
            if (bit5) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                bit2 = false;
            } else {
                bit2 = parsableNalUnitBitArray.readBit();
            }
            int unsignedExpGolombCodedInt = !bit2 ? parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() : 0;
            int i6 = r9 + r4;
            for (int i7 = 0; i7 < i6; i7++) {
                for (int i8 = 0; i8 <= unsignedExpGolombCodedInt; i8++) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    if (bit) {
                        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    }
                    parsableNalUnitBitArray.skipBit();
                }
            }
        }
    }

    private static void skipH265ScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i4 = 0; i4 < 4; i4++) {
            int i5 = 0;
            while (i5 < 6) {
                int i6 = 1;
                if (parsableNalUnitBitArray.readBit()) {
                    int iMin = Math.min(64, 1 << ((i4 << 1) + 4));
                    if (i4 > 1) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                    for (int i7 = 0; i7 < iMin; i7++) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                } else {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                if (i4 == 3) {
                    i6 = 3;
                }
                i5 += i6;
            }
        }
    }

    private static void skipH265ShortTermReferencePictureSets(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < unsignedExpGolombCodedInt; i6++) {
            if (i6 == 0 || !parsableNalUnitBitArray.readBit()) {
                int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int[] iArr2 = new int[unsignedExpGolombCodedInt2];
                int i7 = 0;
                while (i7 < unsignedExpGolombCodedInt2) {
                    iArr2[i7] = (i7 > 0 ? iArr2[i7 - 1] : 0) - (parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1);
                    parsableNalUnitBitArray.skipBit();
                    i7++;
                }
                int[] iArr3 = new int[unsignedExpGolombCodedInt3];
                int i8 = 0;
                while (i8 < unsignedExpGolombCodedInt3) {
                    iArr3[i8] = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1 + (i8 > 0 ? iArr3[i8 - 1] : 0);
                    parsableNalUnitBitArray.skipBit();
                    i8++;
                }
                i4 = unsignedExpGolombCodedInt2;
                iArr = iArr2;
                i5 = unsignedExpGolombCodedInt3;
                iArrCopyOf = iArr3;
            } else {
                int i9 = i4 + i5;
                int unsignedExpGolombCodedInt4 = (1 - ((parsableNalUnitBitArray.readBit() ? 1 : 0) * 2)) * (parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1);
                int i10 = i9 + 1;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 <= i9; i11++) {
                    if (parsableNalUnitBitArray.readBit()) {
                        zArr[i11] = true;
                    } else {
                        zArr[i11] = parsableNalUnitBitArray.readBit();
                    }
                }
                int[] iArr4 = new int[i10];
                int[] iArr5 = new int[i10];
                int i12 = 0;
                for (int i13 = i5 - 1; i13 >= 0; i13--) {
                    int i14 = iArrCopyOf[i13] + unsignedExpGolombCodedInt4;
                    if (i14 < 0 && zArr[i4 + i13]) {
                        iArr4[i12] = i14;
                        i12++;
                    }
                }
                if (unsignedExpGolombCodedInt4 < 0 && zArr[i9]) {
                    iArr4[i12] = unsignedExpGolombCodedInt4;
                    i12++;
                }
                for (int i15 = 0; i15 < i4; i15++) {
                    int i16 = iArr[i15] + unsignedExpGolombCodedInt4;
                    if (i16 < 0 && zArr[i15]) {
                        iArr4[i12] = i16;
                        i12++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i12);
                int i17 = 0;
                for (int i18 = i4 - 1; i18 >= 0; i18--) {
                    int i19 = iArr[i18] + unsignedExpGolombCodedInt4;
                    if (i19 > 0 && zArr[i18]) {
                        iArr5[i17] = i19;
                        i17++;
                    }
                }
                if (unsignedExpGolombCodedInt4 > 0 && zArr[i9]) {
                    iArr5[i17] = unsignedExpGolombCodedInt4;
                    i17++;
                }
                for (int i20 = 0; i20 < i5; i20++) {
                    int i21 = iArrCopyOf[i20] + unsignedExpGolombCodedInt4;
                    if (i21 > 0 && zArr[i4 + i20]) {
                        iArr5[i17] = i21;
                        i17++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i17);
                iArr = iArrCopyOf2;
                i4 = i12;
                i5 = i17;
            }
        }
    }

    private static void skipHrdParameters(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        parsableNalUnitBitArray.skipBits(8);
        for (int i4 = 0; i4 < unsignedExpGolombCodedInt; i4++) {
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
        }
        parsableNalUnitBitArray.skipBits(20);
    }

    private static void skipScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray, int i4) {
        int signedExpGolombCodedInt = 8;
        int i5 = 8;
        for (int i6 = 0; i6 < i4; i6++) {
            if (signedExpGolombCodedInt != 0) {
                signedExpGolombCodedInt = ((parsableNalUnitBitArray.readSignedExpGolombCodedInt() + i5) + 256) % 256;
            }
            if (signedExpGolombCodedInt != 0) {
                i5 = signedExpGolombCodedInt;
            }
        }
    }

    private static void skipToH265VuiPresentFlagAfterDpbSize(ParsableNalUnitBitArray parsableNalUnitBitArray, int i4, boolean[][] zArr) {
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 2;
        if (parsableNalUnitBitArray.readBit()) {
            parsableNalUnitBitArray.skipBits(unsignedExpGolombCodedInt);
        } else {
            for (int i5 = 1; i5 < i4; i5++) {
                for (int i6 = 0; i6 < i5; i6++) {
                    if (zArr[i5][i6]) {
                        parsableNalUnitBitArray.skipBits(unsignedExpGolombCodedInt);
                    }
                }
            }
        }
        int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        for (int i7 = 1; i7 <= unsignedExpGolombCodedInt2; i7++) {
            parsableNalUnitBitArray.skipBits(8);
        }
    }

    public static int unescapeStream(byte[] bArr, int i4) {
        int i5;
        synchronized (scratchEscapePositionsLock) {
            int iFindNextUnescapeIndex = 0;
            int i6 = 0;
            while (iFindNextUnescapeIndex < i4) {
                try {
                    iFindNextUnescapeIndex = findNextUnescapeIndex(bArr, iFindNextUnescapeIndex, i4);
                    if (iFindNextUnescapeIndex < i4) {
                        int[] iArr = scratchEscapePositions;
                        if (iArr.length <= i6) {
                            scratchEscapePositions = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        scratchEscapePositions[i6] = iFindNextUnescapeIndex;
                        iFindNextUnescapeIndex += 3;
                        i6++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i5 = i4 - i6;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                int i10 = scratchEscapePositions[i9] - i8;
                System.arraycopy(bArr, i8, bArr, i7, i10);
                int i11 = i7 + i10;
                int i12 = i11 + 1;
                bArr[i11] = 0;
                i7 = i11 + 2;
                bArr[i12] = 0;
                i8 += i10 + 3;
            }
            System.arraycopy(bArr, i8, bArr, i7, i5 - i7);
        }
        return i5;
    }

    public static boolean isNalUnitSei(Format format, byte b4) {
        if ((Objects.equals(format.sampleMimeType, MimeTypes.VIDEO_H264) || MimeTypes.containsCodecsCorrespondingToMimeType(format.codecs, MimeTypes.VIDEO_H264)) && (b4 & 31) == 6) {
            return true;
        }
        return (Objects.equals(format.sampleMimeType, MimeTypes.VIDEO_H265) || MimeTypes.containsCodecsCorrespondingToMimeType(format.codecs, MimeTypes.VIDEO_H265)) && ((b4 & 126) >> 1) == 39;
    }
}
