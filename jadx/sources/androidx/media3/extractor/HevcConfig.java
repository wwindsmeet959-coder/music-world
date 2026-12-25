package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class HevcConfig {
    public final int bitdepthChroma;
    public final int bitdepthLuma;
    public final String codecs;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    public final int height;
    public final List<byte[]> initializationData;
    public final int maxNumReorderPics;
    public final int nalUnitLengthFieldLength;
    public final float pixelWidthHeightRatio;
    public final int stereoMode;
    public final NalUnitUtil.H265VpsData vpsData;
    public final int width;

    private HevcConfig(List<byte[]> list, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f4, int i13, String str, NalUnitUtil.H265VpsData h265VpsData) {
        this.initializationData = list;
        this.nalUnitLengthFieldLength = i4;
        this.width = i5;
        this.height = i6;
        this.bitdepthLuma = i7;
        this.bitdepthChroma = i8;
        this.colorSpace = i9;
        this.colorRange = i10;
        this.colorTransfer = i11;
        this.stereoMode = i12;
        this.pixelWidthHeightRatio = f4;
        this.maxNumReorderPics = i13;
        this.codecs = str;
        this.vpsData = h265VpsData;
    }

    public static HevcConfig parse(ParsableByteArray parsableByteArray) {
        return parseImpl(parsableByteArray, false, null);
    }

    private static HevcConfig parseImpl(ParsableByteArray parsableByteArray, boolean z3, NalUnitUtil.H265VpsData h265VpsData) throws ParserException {
        int i4;
        NalUnitUtil.H265Sei3dRefDisplayInfoData h265Sei3dRefDisplayInfo;
        try {
            if (z3) {
                parsableByteArray.skipBytes(4);
            } else {
                parsableByteArray.skipBytes(21);
            }
            int unsignedByte = parsableByteArray.readUnsignedByte() & 3;
            int unsignedByte2 = parsableByteArray.readUnsignedByte();
            int position = parsableByteArray.getPosition();
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < unsignedByte2; i7++) {
                parsableByteArray.skipBytes(1);
                int unsignedShort = parsableByteArray.readUnsignedShort();
                for (int i8 = 0; i8 < unsignedShort; i8++) {
                    int unsignedShort2 = parsableByteArray.readUnsignedShort();
                    i6 += unsignedShort2 + 4;
                    parsableByteArray.skipBytes(unsignedShort2);
                }
            }
            parsableByteArray.setPosition(position);
            byte[] bArr = new byte[i6];
            NalUnitUtil.H265VpsData h265VpsData2 = h265VpsData;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f4 = 1.0f;
            String strBuildHevcCodecString = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < unsignedByte2) {
                int unsignedByte3 = parsableByteArray.readUnsignedByte() & 63;
                int unsignedShort3 = parsableByteArray.readUnsignedShort();
                int i20 = i5;
                NalUnitUtil.H265VpsData h265VpsNalUnit = h265VpsData2;
                while (i20 < unsignedShort3) {
                    int unsignedShort4 = parsableByteArray.readUnsignedShort();
                    byte[] bArr2 = NalUnitUtil.NAL_START_CODE;
                    int i21 = unsignedByte2;
                    System.arraycopy(bArr2, i5, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(parsableByteArray.getData(), parsableByteArray.getPosition(), bArr, length, unsignedShort4);
                    if (unsignedByte3 == 32 && i20 == 0) {
                        h265VpsNalUnit = NalUnitUtil.parseH265VpsNalUnit(bArr, length, length + unsignedShort4);
                        i4 = i5;
                        unsignedShort3 = unsignedShort3;
                    } else if (unsignedByte3 == 33 && i20 == 0) {
                        NalUnitUtil.H265SpsData h265SpsNalUnit = NalUnitUtil.parseH265SpsNalUnit(bArr, length, length + unsignedShort4, h265VpsNalUnit);
                        int i22 = h265SpsNalUnit.width;
                        int i23 = h265SpsNalUnit.height;
                        i11 = h265SpsNalUnit.bitDepthLumaMinus8 + 8;
                        i12 = h265SpsNalUnit.bitDepthChromaMinus8 + 8;
                        int i24 = h265SpsNalUnit.colorSpace;
                        int i25 = h265SpsNalUnit.colorRange;
                        int i26 = h265SpsNalUnit.colorTransfer;
                        float f5 = h265SpsNalUnit.pixelWidthHeightRatio;
                        int i27 = h265SpsNalUnit.maxNumReorderPics;
                        NalUnitUtil.H265ProfileTierLevel h265ProfileTierLevel = h265SpsNalUnit.profileTierLevel;
                        if (h265ProfileTierLevel != null) {
                            strBuildHevcCodecString = CodecSpecificDataUtil.buildHevcCodecString(h265ProfileTierLevel.generalProfileSpace, h265ProfileTierLevel.generalTierFlag, h265ProfileTierLevel.generalProfileIdc, h265ProfileTierLevel.generalProfileCompatibilityFlags, h265ProfileTierLevel.constraintBytes, h265ProfileTierLevel.generalLevelIdc);
                        }
                        i9 = i22;
                        i10 = i23;
                        i4 = 0;
                        i14 = i25;
                        i13 = i24;
                        i17 = i27;
                        f4 = f5;
                        i15 = i26;
                    } else {
                        unsignedShort3 = unsignedShort3;
                        if (unsignedByte3 != 39 || i20 != 0 || (h265Sei3dRefDisplayInfo = NalUnitUtil.parseH265Sei3dRefDisplayInfo(bArr, length, length + unsignedShort4)) == null || h265VpsNalUnit == null) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                            i16 = h265Sei3dRefDisplayInfo.leftViewId == ((NalUnitUtil.H265LayerInfo) h265VpsNalUnit.layerInfos.get(0)).viewId ? 4 : 5;
                        }
                    }
                    i19 = length + unsignedShort4;
                    parsableByteArray.skipBytes(unsignedShort4);
                    i20++;
                    unsignedShort3 = unsignedShort3;
                    i5 = i4;
                    unsignedByte2 = i21;
                }
                i18++;
                h265VpsData2 = h265VpsNalUnit;
            }
            return new HevcConfig(i6 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), unsignedByte + 1, i9, i10, i11, i12, i13, i14, i15, i16, f4, i17, strBuildHevcCodecString, h265VpsData2);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw ParserException.createForMalformedContainer("Error parsing".concat(z3 ? "L-HEVC config" : "HEVC config"), e4);
        }
    }

    public static HevcConfig parseLayered(ParsableByteArray parsableByteArray, NalUnitUtil.H265VpsData h265VpsData) {
        return parseImpl(parsableByteArray, true, h265VpsData);
    }
}
