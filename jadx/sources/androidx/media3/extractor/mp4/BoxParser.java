package androidx.media3.extractor.mp4;

import B.j;
import E1.b;
import Y1.d;
import Z1.V;
import Z1.Y;
import Z1.z0;
import android.util.Pair;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4Box;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import androidx.media3.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class BoxParser {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "BoxParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z3) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z3;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i4 = this.index + 1;
            this.index = i4;
            if (i4 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i5 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i5;
                this.nextSamplesPerChunkChangeIndex = i5 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public static final class EsdsData {
        private final long bitrate;
        private final byte[] initializationData;
        private final String mimeType;
        private final long peakBitrate;

        public EsdsData(String str, byte[] bArr, long j4, long j5) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = j4;
            this.peakBitrate = j5;
        }
    }

    public static final class EyesData {
        private final StriData striData;

        public EyesData(StriData striData) {
            this.striData = striData;
        }
    }

    public static final class MdhdData {
        private final String language;
        private final long mediaDurationUs;
        private final long timescale;

        public MdhdData(long j4, long j5, String str) {
            this.timescale = j4;
            this.mediaDurationUs = j5;
            this.language = str;
        }
    }

    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public static final class StriData {
        private final boolean eyeViewsReversed;
        private final boolean hasAdditionalViews;
        private final boolean hasLeftEyeView;
        private final boolean hasRightEyeView;

        public StriData(boolean z3, boolean z4, boolean z5, boolean z6) {
            this.hasLeftEyeView = z3;
            this.hasRightEyeView = z4;
            this.eyeViewsReversed = z5;
            this.hasAdditionalViews = z6;
        }
    }

    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i4) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i4];
        }
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Mp4Box.LeafBox leafBox, Format format) {
            ParsableByteArray parsableByteArray = leafBox.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(BoxParser.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int readNextSampleSize() {
            int i4 = this.fixedSampleSize;
            return i4 == -1 ? this.data.readUnsignedIntToInt() : i4;
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Mp4Box.LeafBox leafBox) {
            ParsableByteArray parsableByteArray = leafBox.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public int readNextSampleSize() {
            int i4 = this.fieldSize;
            if (i4 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i4 == 16) {
                return this.data.readUnsignedShort();
            }
            int i5 = this.sampleIndex;
            this.sampleIndex = i5 + 1;
            if (i5 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i4, long j4, int i5) {
            this.id = i4;
            this.duration = j4;
            this.rotationDegrees = i5;
        }
    }

    public static final class VexuData {
        private final EyesData eyesData;

        public VexuData(EyesData eyesData) {
            this.eyesData = eyesData;
        }

        public boolean hasBothEyeViews() {
            EyesData eyesData = this.eyesData;
            return eyesData != null && eyesData.striData.hasLeftEyeView && this.eyesData.striData.hasRightEyeView;
        }
    }

    private BoxParser() {
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j4, long j5, long j6) {
        int length = jArr.length - 1;
        return jArr[0] <= j5 && j5 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j6 && j6 <= j4;
    }

    private static int findBoxPosition(ParsableByteArray parsableByteArray, int i4, int i5, int i6) throws ParserException {
        int position = parsableByteArray.getPosition();
        ExtractorUtil.checkContainerInput(position >= i5, null);
        while (position - i5 < i6) {
            parsableByteArray.setPosition(position);
            int i7 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i7 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i4) {
                return position;
            }
            position += i7;
        }
        return -1;
    }

    private static int getTrackTypeForHdlr(int i4) {
        if (i4 == TYPE_soun) {
            return 1;
        }
        if (i4 == TYPE_vide) {
            return 2;
        }
        if (i4 == TYPE_text || i4 == TYPE_sbtl || i4 == TYPE_subt || i4 == TYPE_clcp) {
            return 3;
        }
        return i4 == 1835365473 ? 5 : -1;
    }

    public static void maybeSkipRemainingMetaBoxHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x020e  */
    /* JADX WARN: Code duplicated, block: B:151:0x022b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0231  */
    /* JADX WARN: Code duplicated, block: B:159:0x024f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0254  */
    /* JADX WARN: Code duplicated, block: B:163:0x025f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0269  */
    /* JADX WARN: Code duplicated, block: B:166:0x026e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0279  */
    /* JADX WARN: Code duplicated, block: B:172:0x0287  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:212:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:216:0x0404  */
    /* JADX WARN: Code duplicated, block: B:218:0x040c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0411  */
    /* JADX WARN: Code duplicated, block: B:221:0x0419  */
    /* JADX WARN: Code duplicated, block: B:238:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i4, int i5, int i6, int i7, String str, boolean z3, DrmInitData drmInitData, StsdData stsdData, int i8) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        int i9;
        int i10;
        String str2;
        int i11;
        String str3;
        List<byte[]> listT;
        EsdsData esdsFromParent;
        int i12;
        boolean z4;
        int i13;
        String str4;
        int iFindBoxPosition;
        byte[] bArr;
        int unsignedByte;
        byte[] bArr2;
        int unsignedByte2;
        String str5;
        byte[] bArr3;
        z0 z0VarU;
        int iIntValue = i4;
        int i14 = i5;
        int i15 = i6;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i14 + 16);
        if (z3) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            parsableByteArray.setPosition(parsableByteArray.getPosition() - 4);
            int i16 = parsableByteArray.readInt();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
            i9 = i16;
            i10 = -1;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(4);
            int unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
            int unsignedIntToInt3 = parsableByteArray.readUnsignedIntToInt();
            boolean z5 = (unsignedIntToInt3 & 1) != 0;
            boolean z6 = (unsignedIntToInt3 & 2) != 0;
            if (z5) {
                if (unsignedIntToInt2 == 32) {
                    i10 = 4;
                } else {
                    i10 = -1;
                }
            } else if (unsignedIntToInt2 == 8) {
                i10 = 3;
            } else if (unsignedIntToInt2 == 16) {
                i10 = z6 ? 268435456 : 2;
            } else if (unsignedIntToInt2 == 24) {
                i10 = z6 ? C.ENCODING_PCM_24BIT_BIG_ENDIAN : 21;
            } else if (unsignedIntToInt2 == 32) {
                i10 = z6 ? C.ENCODING_PCM_32BIT_BIG_ENDIAN : 22;
            } else {
                i10 = -1;
            }
            parsableByteArray.skipBytes(8);
            i9 = 0;
        }
        if (iIntValue == 1767992678) {
            unsignedFixedPoint1616 = -1;
            unsignedIntToInt = -1;
        }
        int position = parsableByteArray.getPosition();
        if (iIntValue == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i14, i15);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i8] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str6 = MimeTypes.AUDIO_MPEGH_MHM1;
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = MimeTypes.AUDIO_DTS_X;
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                if (iIntValue == 1936684916) {
                    str2 = MimeTypes.AUDIO_RAW;
                    i11 = 2;
                } else if (iIntValue == 1953984371) {
                    str2 = MimeTypes.AUDIO_RAW;
                    i11 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i10 == -1) {
                        str2 = MimeTypes.AUDIO_RAW;
                        i11 = 2;
                    } else {
                        i11 = i10;
                        str2 = MimeTypes.AUDIO_RAW;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1835557169) {
                    str2 = MimeTypes.AUDIO_MPEGH_MHA1;
                } else if (iIntValue == 1835560241) {
                    i11 = i10;
                    str2 = MimeTypes.AUDIO_MPEGH_MHM1;
                } else if (iIntValue == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else if (iIntValue == 1835823201) {
                    str2 = MimeTypes.AUDIO_TRUEHD;
                } else if (iIntValue == 1767992678) {
                    str2 = MimeTypes.AUDIO_IAMF;
                } else {
                    i11 = i10;
                    str2 = null;
                }
                int i17 = i11;
                str3 = null;
                listT = null;
                esdsFromParent = null;
                while (position - i14 < i15) {
                    parsableByteArray.setPosition(position);
                    i12 = parsableByteArray.readInt();
                    if (i12 > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ExtractorUtil.checkContainerInput(z4, "childAtomSize must be positive");
                    i13 = parsableByteArray.readInt();
                    if (i13 == 1835557187) {
                        parsableByteArray.setPosition(position + 8);
                        parsableByteArray.skipBytes(1);
                        unsignedByte2 = parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(1);
                        if (Objects.equals(str2, str6)) {
                            str5 = String.format("mhm1.%02X", Integer.valueOf(unsignedByte2));
                        } else {
                            str5 = String.format("mha1.%02X", Integer.valueOf(unsignedByte2));
                        }
                        String str7 = str5;
                        int unsignedShort3 = parsableByteArray.readUnsignedShort();
                        bArr3 = new byte[unsignedShort3];
                        parsableByteArray.readBytes(bArr3, 0, unsignedShort3);
                        if (listT == null) {
                            z0VarU = Y.t(bArr3);
                        } else {
                            z0VarU = Y.u(bArr3, listT.get(0));
                        }
                        listT = z0VarU;
                        str3 = str7;
                    } else {
                        if (i13 == 1835557200) {
                            parsableByteArray.setPosition(position + 8);
                            unsignedByte = parsableByteArray.readUnsignedByte();
                            if (unsignedByte > 0) {
                                bArr2 = new byte[unsignedByte];
                                str4 = str6;
                                parsableByteArray.readBytes(bArr2, 0, unsignedByte);
                                if (listT == null) {
                                    listT = Y.t(bArr2);
                                } else {
                                    listT = Y.u(listT.get(0), bArr2);
                                }
                            }
                        } else {
                            str4 = str6;
                            if (i13 != 1702061171 || (z3 && i13 == 2002876005)) {
                                if (i13 == 1702061171) {
                                    iFindBoxPosition = position;
                                } else {
                                    iFindBoxPosition = findBoxPosition(parsableByteArray, Mp4Box.TYPE_esds, position, i12);
                                }
                                if (iFindBoxPosition != -1) {
                                    esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                                    str2 = esdsFromParent.mimeType;
                                    bArr = esdsFromParent.initializationData;
                                    if (bArr != null) {
                                        if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                            listT = VorbisUtil.parseVorbisCsdFromEsdsInitializationData(bArr);
                                        } else {
                                            if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                                AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
                                                int i18 = audioSpecificConfig.sampleRateHz;
                                                unsignedIntToInt = audioSpecificConfig.channelCount;
                                                str3 = audioSpecificConfig.codecs;
                                                unsignedFixedPoint1616 = i18;
                                            }
                                            listT = Y.t(bArr);
                                        }
                                    }
                                }
                            } else if (i13 == 1684103987) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                            } else if (i13 == 1684366131) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                            } else if (i13 == 1684103988) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i7), str, drmInitDataCopyWithSchemeType);
                            } else if (i13 == 1684892784) {
                                if (i9 <= 0) {
                                    throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i9, null);
                                }
                                unsignedFixedPoint1616 = i9;
                                unsignedIntToInt = 2;
                            } else if (i13 == 1684305011 || i13 == 1969517683) {
                                stsdData.format = new Format.Builder().setId(i7).setSampleMimeType(str2).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                            } else if (i13 == 1682927731) {
                                int i19 = i12 - 8;
                                byte[] bArr4 = opusMagic;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i19);
                                parsableByteArray.setPosition(position + 8);
                                parsableByteArray.readBytes(bArrCopyOf, bArr4.length, i19);
                                listT = OpusUtil.buildInitializationData(bArrCopyOf);
                            } else if (i13 == 1684425825) {
                                byte[] bArr5 = new byte[i12 - 8];
                                bArr5[0] = 102;
                                bArr5[1] = 76;
                                bArr5[2] = 97;
                                bArr5[3] = 67;
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr5, 4, i12 - 12);
                                listT = Y.t(bArr5);
                            } else if (i13 == 1634492771) {
                                int i20 = i12 - 12;
                                byte[] bArr6 = new byte[i20];
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr6, 0, i20);
                                Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr6);
                                int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                int iIntValue3 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                listT = Y.t(bArr6);
                                unsignedFixedPoint1616 = iIntValue2;
                                unsignedIntToInt = iIntValue3;
                            } else if (i13 == 1767990114) {
                                parsableByteArray.setPosition(position + 9);
                                int unsignedLeb128ToInt = parsableByteArray.readUnsignedLeb128ToInt();
                                byte[] bArr7 = new byte[unsignedLeb128ToInt];
                                parsableByteArray.readBytes(bArr7, 0, unsignedLeb128ToInt);
                                listT = Y.t(bArr7);
                            }
                            position += i12;
                            i14 = i5;
                            i15 = i6;
                            str6 = str4;
                        }
                        position += i12;
                        i14 = i5;
                        i15 = i6;
                        str6 = str4;
                    }
                    str4 = str6;
                    position += i12;
                    i14 = i5;
                    i15 = i6;
                    str6 = str4;
                }
                if (stsdData.format == null || str2 == null) {
                }
                Format.Builder language = new Format.Builder().setId(i7).setSampleMimeType(str2).setCodecs(str3).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i17).setInitializationData(listT).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
                if (esdsFromParent != null) {
                    language.setAverageBitrate(b.Z(esdsFromParent.bitrate)).setPeakBitrate(b.Z(esdsFromParent.peakBitrate));
                }
                stsdData.format = language.build();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        i11 = i10;
        int i110 = i11;
        str3 = null;
        listT = null;
        esdsFromParent = null;
        while (position - i14 < i15) {
            parsableByteArray.setPosition(position);
            i12 = parsableByteArray.readInt();
            if (i12 > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            ExtractorUtil.checkContainerInput(z4, "childAtomSize must be positive");
            i13 = parsableByteArray.readInt();
            if (i13 == 1835557187) {
                parsableByteArray.setPosition(position + 8);
                parsableByteArray.skipBytes(1);
                unsignedByte2 = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(1);
                if (Objects.equals(str2, str6)) {
                    str5 = String.format("mhm1.%02X", Integer.valueOf(unsignedByte2));
                } else {
                    str5 = String.format("mha1.%02X", Integer.valueOf(unsignedByte2));
                }
                String str8 = str5;
                int unsignedShort4 = parsableByteArray.readUnsignedShort();
                bArr3 = new byte[unsignedShort4];
                parsableByteArray.readBytes(bArr3, 0, unsignedShort4);
                if (listT == null) {
                    z0VarU = Y.t(bArr3);
                } else {
                    z0VarU = Y.u(bArr3, listT.get(0));
                }
                listT = z0VarU;
                str3 = str8;
            } else {
                if (i13 == 1835557200) {
                    parsableByteArray.setPosition(position + 8);
                    unsignedByte = parsableByteArray.readUnsignedByte();
                    if (unsignedByte > 0) {
                        bArr2 = new byte[unsignedByte];
                        str4 = str6;
                        parsableByteArray.readBytes(bArr2, 0, unsignedByte);
                        if (listT == null) {
                            listT = Y.t(bArr2);
                        } else {
                            listT = Y.u(listT.get(0), bArr2);
                        }
                    }
                } else {
                    str4 = str6;
                    if (i13 != 1702061171) {
                        if (i13 == 1702061171) {
                            iFindBoxPosition = position;
                        } else {
                            iFindBoxPosition = findBoxPosition(parsableByteArray, Mp4Box.TYPE_esds, position, i12);
                        }
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                            str2 = esdsFromParent.mimeType;
                            bArr = esdsFromParent.initializationData;
                            if (bArr != null) {
                                if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                    listT = VorbisUtil.parseVorbisCsdFromEsdsInitializationData(bArr);
                                } else {
                                    if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                        AacUtil.Config audioSpecificConfig2 = AacUtil.parseAudioSpecificConfig(bArr);
                                        int i111 = audioSpecificConfig2.sampleRateHz;
                                        unsignedIntToInt = audioSpecificConfig2.channelCount;
                                        str3 = audioSpecificConfig2.codecs;
                                        unsignedFixedPoint1616 = i111;
                                    }
                                    listT = Y.t(bArr);
                                }
                            }
                        }
                    } else {
                        if (i13 == 1702061171) {
                            iFindBoxPosition = position;
                        } else {
                            iFindBoxPosition = findBoxPosition(parsableByteArray, Mp4Box.TYPE_esds, position, i12);
                        }
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                            str2 = esdsFromParent.mimeType;
                            bArr = esdsFromParent.initializationData;
                            if (bArr != null) {
                                if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                    listT = VorbisUtil.parseVorbisCsdFromEsdsInitializationData(bArr);
                                } else {
                                    if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                        AacUtil.Config audioSpecificConfig3 = AacUtil.parseAudioSpecificConfig(bArr);
                                        int i112 = audioSpecificConfig3.sampleRateHz;
                                        unsignedIntToInt = audioSpecificConfig3.channelCount;
                                        str3 = audioSpecificConfig3.codecs;
                                        unsignedFixedPoint1616 = i112;
                                    }
                                    listT = Y.t(bArr);
                                }
                            }
                        }
                    }
                    position += i12;
                    i14 = i5;
                    i15 = i6;
                    str6 = str4;
                }
                position += i12;
                i14 = i5;
                i15 = i6;
                str6 = str4;
            }
            str4 = str6;
            position += i12;
            i14 = i5;
            i15 = i6;
            str6 = str4;
        }
        if (stsdData.format == null) {
        }
    }

    private static ColorInfo parseAv1c(ParsableByteArray parsableByteArray) {
        ColorInfo.Builder builder = new ColorInfo.Builder();
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.getData());
        parsableBitArray.setPosition(parsableByteArray.getPosition() * 8);
        parsableBitArray.skipBytes(1);
        int bits = parsableBitArray.readBits(3);
        parsableBitArray.skipBits(6);
        boolean bit = parsableBitArray.readBit();
        boolean bit2 = parsableBitArray.readBit();
        if (bits == 2 && bit) {
            builder.setLumaBitdepth(bit2 ? 12 : 10);
            builder.setChromaBitdepth(bit2 ? 12 : 10);
        } else if (bits <= 2) {
            builder.setLumaBitdepth(bit ? 10 : 8);
            builder.setChromaBitdepth(bit ? 10 : 8);
        }
        parsableBitArray.skipBits(13);
        parsableBitArray.skipBit();
        int bits2 = parsableBitArray.readBits(4);
        if (bits2 != 1) {
            Log.i(TAG, "Unsupported obu_type: " + bits2);
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported obu_extension_flag");
            return builder.build();
        }
        boolean bit3 = parsableBitArray.readBit();
        parsableBitArray.skipBit();
        if (bit3 && parsableBitArray.readBits(8) > 127) {
            Log.i(TAG, "Excessive obu_size");
            return builder.build();
        }
        int bits3 = parsableBitArray.readBits(3);
        parsableBitArray.skipBit();
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported reduced_still_picture_header");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported timing_info_present_flag");
            return builder.build();
        }
        if (parsableBitArray.readBit()) {
            Log.i(TAG, "Unsupported initial_display_delay_present_flag");
            return builder.build();
        }
        int bits4 = parsableBitArray.readBits(5);
        boolean z3 = false;
        for (int i4 = 0; i4 <= bits4; i4++) {
            parsableBitArray.skipBits(12);
            if (parsableBitArray.readBits(5) > 7) {
                parsableBitArray.skipBit();
            }
        }
        int bits5 = parsableBitArray.readBits(4);
        int bits6 = parsableBitArray.readBits(4);
        parsableBitArray.skipBits(bits5 + 1);
        parsableBitArray.skipBits(bits6 + 1);
        if (parsableBitArray.readBit()) {
            parsableBitArray.skipBits(7);
        }
        parsableBitArray.skipBits(7);
        boolean bit4 = parsableBitArray.readBit();
        if (bit4) {
            parsableBitArray.skipBits(2);
        }
        if ((parsableBitArray.readBit() ? 2 : parsableBitArray.readBits(1)) > 0 && !parsableBitArray.readBit()) {
            parsableBitArray.skipBits(1);
        }
        if (bit4) {
            parsableBitArray.skipBits(3);
        }
        parsableBitArray.skipBits(3);
        boolean bit5 = parsableBitArray.readBit();
        if (bits3 == 2 && bit5) {
            parsableBitArray.skipBit();
        }
        if (bits3 != 1 && parsableBitArray.readBit()) {
            z3 = true;
        }
        if (parsableBitArray.readBit()) {
            int bits7 = parsableBitArray.readBits(8);
            int bits8 = parsableBitArray.readBits(8);
            builder.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits7)).setColorRange(((z3 || bits7 != 1 || bits8 != 13 || parsableBitArray.readBits(8) != 0) ? parsableBitArray.readBits(1) : 1) != 1 ? 2 : 1).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8));
        }
        return builder.build();
    }

    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i4, int i5) throws ParserException {
        int i6 = i4 + 8;
        int i7 = -1;
        int i8 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i6 - i4 < i5) {
            parsableByteArray.setPosition(i6);
            int i9 = parsableByteArray.readInt();
            int i10 = parsableByteArray.readInt();
            if (i10 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i10 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i10 == 1935894633) {
                i7 = i6;
                i8 = i9;
            }
            i6 += i9;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i7 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i7, i8, string);
        ExtractorUtil.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(schiFromParent));
    }

    private static Pair<long[], long[]> parseEdts(Mp4Box.ContainerBox containerBox) {
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_elst);
        if (leafBoxOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType.data;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i4 = 0; i4 < unsignedIntToInt; i4++) {
            jArr[i4] = fullBoxVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i4] = fullBoxVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static EsdsData parseEsdsFromParent(ParsableByteArray parsableByteArray, int i4) {
        parsableByteArray.setPosition(i4 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return new EsdsData(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long unsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return new EsdsData(mimeTypeFromMp4ObjectType, bArr, unsignedInt2 > 0 ? unsignedInt2 : -1L, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i4 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i4 = (i4 << 7) | (unsignedByte & 127);
        }
        return i4;
    }

    public static int parseFullBoxFlags(int i4) {
        return i4 & 16777215;
    }

    public static int parseFullBoxVersion(int i4) {
        return (i4 >> 24) & 255;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i4) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i4) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static MdhdData parseMdhd(ParsableByteArray parsableByteArray) {
        long jScaleLargeTimestamp;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        int position = parsableByteArray.getPosition();
        int i4 = fullBoxVersion == 0 ? 4 : 8;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                parsableByteArray.skipBytes(i4);
                break;
            }
            if (parsableByteArray.getData()[position + i5] != -1) {
                long unsignedInt2 = fullBoxVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt2 == 0) {
                    break;
                }
                jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedInt2, 1000000L, unsignedInt);
                int unsignedShort = parsableByteArray.readUnsignedShort();
                return new MdhdData(unsignedInt, jScaleLargeTimestamp, "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
            }
            i5++;
        }
        jScaleLargeTimestamp = -9223372036854775807L;
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        return new MdhdData(unsignedInt, jScaleLargeTimestamp, "" + ((char) (((unsignedShort2 >> 10) & 31) + 96)) + ((char) (((unsignedShort2 >> 5) & 31) + 96)) + ((char) ((unsignedShort2 & 31) + 96)));
    }

    public static Metadata parseMdtaFromMeta(Mp4Box.ContainerBox containerBox) {
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_hdlr);
        Mp4Box.LeafBox leafBoxOfType2 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_keys);
        Mp4Box.LeafBox leafBoxOfType3 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_ilst);
        if (leafBoxOfType == null || leafBoxOfType2 == null || leafBoxOfType3 == null || parseHdlr(leafBoxOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType2.data;
        parsableByteArray.setPosition(12);
        int i4 = parsableByteArray.readInt();
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i5] = parsableByteArray.readString(i6 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafBoxOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i7 = parsableByteArray2.readInt();
            int i8 = parsableByteArray2.readInt() - 1;
            if (i8 < 0 || i8 >= i4) {
                j.v("Skipped metadata with unknown key index: ", TAG, i8);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i7, strArr[i8]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            parsableByteArray2.setPosition(position + i7);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i4, int i5, int i6, StsdData stsdData) {
        parsableByteArray.setPosition(i5 + 16);
        if (i4 == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                stsdData.format = new Format.Builder().setId(i6).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static Mp4TimestampData parseMvhd(ParsableByteArray parsableByteArray) {
        long unsignedInt;
        long unsignedInt2;
        parsableByteArray.setPosition(8);
        if (parseFullBoxVersion(parsableByteArray.readInt()) == 0) {
            unsignedInt = parsableByteArray.readUnsignedInt();
            unsignedInt2 = parsableByteArray.readUnsignedInt();
        } else {
            unsignedInt = parsableByteArray.readLong();
            unsignedInt2 = parsableByteArray.readLong();
        }
        return new Mp4TimestampData(unsignedInt, unsignedInt2, parsableByteArray.readUnsignedInt());
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i4) {
        parsableByteArray.setPosition(i4 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i4, int i5) {
        int i6 = i4 + 8;
        while (i6 - i4 < i5) {
            parsableByteArray.setPosition(i6);
            int i7 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i6, i7 + i6);
            }
            i6 += i7;
        }
        return null;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i4, int i5) throws ParserException {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i4 < i5) {
            parsableByteArray.setPosition(position);
            int i6 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i6 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i6)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i6;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i4, int i5, String str) {
        int i6;
        int i7;
        int i8 = i4 + 8;
        while (true) {
            byte[] bArr = null;
            if (i8 - i4 >= i5) {
                return null;
            }
            parsableByteArray.setPosition(i8);
            int i9 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullBoxVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i7 = 0;
                    i6 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i6 = unsignedByte & 15;
                    i7 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z3 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z3 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z3, str, unsignedByte2, bArr2, i7, i6, bArr);
            }
            i8 += i9;
        }
    }

    public static TrackSampleTable parseStbl(Track track, Mp4Box.ContainerBox containerBox, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z3;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        int[] iArr;
        long j4;
        long[] jArr;
        long[] jArr2;
        int i7;
        int[] iArr2;
        int i8;
        int i9;
        int[] iArr3;
        int[] iArr4;
        int i10;
        int[] iArr5;
        int i11;
        Track trackCopyWithFormat = track;
        Mp4Box.LeafBox leafBoxOfType = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stsz);
        if (leafBoxOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafBoxOfType, trackCopyWithFormat.format);
        } else {
            Mp4Box.LeafBox leafBoxOfType2 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stz2);
            if (leafBoxOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafBoxOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (trackCopyWithFormat.type == 2) {
            long j5 = trackCopyWithFormat.mediaDurationUs;
            if (j5 > 0) {
                trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(trackCopyWithFormat.format.buildUpon().setFrameRate(sampleCount / (j5 / 1000000.0f)).build());
            }
        }
        Track trackCopyWithFormat2 = trackCopyWithFormat;
        Mp4Box.LeafBox leafBoxOfType3 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stco);
        if (leafBoxOfType3 == null) {
            leafBoxOfType3 = (Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_co64));
            z3 = true;
        } else {
            z3 = false;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_stts))).data;
        Mp4Box.LeafBox leafBoxOfType4 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafBoxOfType4 != null ? leafBoxOfType4.data : null;
        Mp4Box.LeafBox leafBoxOfType5 = containerBox.getLeafBoxOfType(Mp4Box.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafBoxOfType5 != null ? leafBoxOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z3);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                unsignedIntToInt2 = -1;
                parsableByteArray4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
        }
        int fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str = trackCopyWithFormat2.format.sampleMimeType;
        if (fixedSampleSize != -1 && (MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0) {
            int i12 = chunkIterator.length;
            long[] jArr3 = new long[i12];
            int[] iArr6 = new int[i12];
            while (chunkIterator.moveNext()) {
                int i13 = chunkIterator.index;
                jArr3[i13] = chunkIterator.offset;
                iArr6[i13] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr3, iArr6, unsignedIntToInt6);
            long[] jArr4 = resultsRechunk.offsets;
            int[] iArr7 = resultsRechunk.sizes;
            jArr = jArr4;
            iArr2 = iArr7;
            i7 = resultsRechunk.maximumSize;
            jArr2 = resultsRechunk.timestamps;
            iArr = resultsRechunk.flags;
            j4 = resultsRechunk.duration;
        } else {
            long[] jArrCopyOf = new long[sampleCount];
            int[] iArrCopyOf = new int[sampleCount];
            long[] jArrCopyOf2 = new long[sampleCount];
            int i14 = unsignedIntToInt3;
            int[] iArrCopyOf2 = new int[sampleCount];
            int i15 = unsignedIntToInt4;
            int i16 = unsignedIntToInt5;
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            long j6 = 0;
            long j7 = 0;
            int i20 = 0;
            int unsignedIntToInt8 = 0;
            int i21 = i14;
            int i22 = unsignedIntToInt;
            int i23 = unsignedIntToInt6;
            while (true) {
                if (i17 >= sampleCount) {
                    i4 = i16;
                    i5 = i19;
                    break;
                }
                long j8 = j7;
                int i24 = i19;
                boolean zMoveNext = true;
                while (i24 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i25 = i23;
                    long j9 = chunkIterator.offset;
                    i24 = chunkIterator.numSamples;
                    j8 = j9;
                    i23 = i25;
                    i16 = i16;
                    sampleCount = sampleCount;
                }
                int i26 = sampleCount;
                int i27 = i23;
                i4 = i16;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i17);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i17);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i17);
                    sampleCount = i17;
                    i5 = i24;
                    break;
                }
                int i28 = i22;
                if (parsableByteArray5 != null) {
                    while (unsignedIntToInt8 == 0 && i28 > 0) {
                        unsignedIntToInt8 = parsableByteArray5.readUnsignedIntToInt();
                        i20 = parsableByteArray5.readInt();
                        i28--;
                    }
                    unsignedIntToInt8--;
                }
                int i29 = i20;
                jArrCopyOf[i17] = j8;
                int nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArrCopyOf[i17] = nextSampleSize;
                ChunkIterator chunkIterator2 = chunkIterator;
                if (nextSampleSize > i18) {
                    i18 = nextSampleSize;
                }
                SampleSizeBox sampleSizeBox = stz2SampleSizeBox;
                jArrCopyOf2[i17] = j6 + ((long) i29);
                iArrCopyOf2[i17] = parsableByteArray4 == null ? 1 : 0;
                if (i17 == unsignedIntToInt7) {
                    iArrCopyOf2[i17] = 1;
                    i21--;
                    if (i21 > 0) {
                        unsignedIntToInt7 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                    }
                }
                int[] iArr8 = iArrCopyOf2;
                int i30 = unsignedIntToInt7;
                j6 += (long) i27;
                int unsignedIntToInt9 = i4 - 1;
                if (unsignedIntToInt9 != 0 || i15 <= 0) {
                    i8 = i27;
                } else {
                    unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
                    i8 = parsableByteArray3.readInt();
                    i15--;
                }
                int i31 = unsignedIntToInt9;
                long j10 = j8 + ((long) iArrCopyOf[i17]);
                int i32 = i24 - 1;
                i17++;
                j7 = j10;
                i20 = i29;
                iArrCopyOf2 = iArr8;
                stz2SampleSizeBox = sampleSizeBox;
                i23 = i8;
                sampleCount = i26;
                unsignedIntToInt7 = i30;
                i22 = i28;
                i16 = i31;
                i19 = i32;
                chunkIterator = chunkIterator2;
            }
            long j11 = j6 + ((long) i20);
            if (parsableByteArray5 == null) {
                z4 = true;
                break;
            }
            int i33 = i22;
            while (true) {
                if (i33 <= 0) {
                    z4 = true;
                    break;
                }
                if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                    z4 = false;
                    break;
                }
                parsableByteArray5.readInt();
                i33--;
            }
            if (i21 == 0 && i4 == 0 && i5 == 0 && i15 == 0) {
                i6 = unsignedIntToInt8;
                if (i6 == 0 && z4) {
                    trackCopyWithFormat2 = trackCopyWithFormat2;
                }
                iArr = iArrCopyOf2;
                j4 = j11;
                jArr = jArrCopyOf;
                jArr2 = jArrCopyOf2;
                i7 = i18;
                iArr2 = iArrCopyOf;
            } else {
                i6 = unsignedIntToInt8;
            }
            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
            trackCopyWithFormat2 = trackCopyWithFormat2;
            sb.append(trackCopyWithFormat2.id);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i21);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i4);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i5);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i15);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i6);
            sb.append(!z4 ? ", ctts invalid" : "");
            Log.w(TAG, sb.toString());
            iArr = iArrCopyOf2;
            j4 = j11;
            jArr = jArrCopyOf;
            jArr2 = jArrCopyOf2;
            i7 = i18;
            iArr2 = iArrCopyOf;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j4, 1000000L, trackCopyWithFormat2.timescale);
        long[] jArr5 = trackCopyWithFormat2.editListDurations;
        if (jArr5 == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, trackCopyWithFormat2.timescale);
            return new TrackSampleTable(trackCopyWithFormat2, jArr, iArr2, i7, jArr2, iArr, jScaleLargeTimestamp);
        }
        if (jArr5.length == 1 && trackCopyWithFormat2.type == 1 && jArr2.length >= 2) {
            long j12 = ((long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes))[0];
            long jScaleLargeTimestamp2 = j12 + Util.scaleLargeTimestamp(trackCopyWithFormat2.editListDurations[0], trackCopyWithFormat2.timescale, trackCopyWithFormat2.movieTimescale);
            iArr4 = iArr2;
            i10 = i7;
            int[] iArr9 = iArr;
            if (canApplyEditWithGaplessInfo(jArr2, j4, j12, jScaleLargeTimestamp2)) {
                long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j12 - jArr2[0], trackCopyWithFormat2.format.sampleRate, trackCopyWithFormat2.timescale);
                i9 = sampleCount;
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j4 - jScaleLargeTimestamp2, trackCopyWithFormat2.format.sampleRate, trackCopyWithFormat2.timescale);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, trackCopyWithFormat2.timescale);
                    return new TrackSampleTable(trackCopyWithFormat2, jArr, iArr4, i10, jArr2, iArr9, Util.scaleLargeTimestamp(trackCopyWithFormat2.editListDurations[0], 1000000L, trackCopyWithFormat2.movieTimescale));
                }
            } else {
                i9 = sampleCount;
            }
            iArr3 = iArr9;
        } else {
            i9 = sampleCount;
            iArr3 = iArr;
            iArr4 = iArr2;
            i10 = i7;
        }
        long[] jArr6 = trackCopyWithFormat2.editListDurations;
        if (jArr6.length == 1 && jArr6[0] == 0) {
            long j13 = ((long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes))[0];
            for (int i34 = 0; i34 < jArr2.length; i34++) {
                jArr2[i34] = Util.scaleLargeTimestamp(jArr2[i34] - j13, 1000000L, trackCopyWithFormat2.timescale);
            }
            return new TrackSampleTable(trackCopyWithFormat2, jArr, iArr4, i10, jArr2, iArr3, Util.scaleLargeTimestamp(j4 - j13, 1000000L, trackCopyWithFormat2.timescale));
        }
        boolean z5 = trackCopyWithFormat2.type == 1;
        int[] iArr10 = new int[jArr6.length];
        int[] iArr11 = new int[jArr6.length];
        long[] jArr7 = (long[]) Assertions.checkNotNull(trackCopyWithFormat2.editListMediaTimes);
        int i35 = 0;
        boolean z6 = false;
        int i36 = 0;
        int i37 = 0;
        while (true) {
            long[] jArr8 = trackCopyWithFormat2.editListDurations;
            if (i35 >= jArr8.length) {
                break;
            }
            long j14 = jArr7[i35];
            if (j14 != -1) {
                int i38 = i36;
                int i39 = i37;
                long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr8[i35], trackCopyWithFormat2.timescale, trackCopyWithFormat2.movieTimescale);
                iArr10[i35] = Util.binarySearchFloor(jArr2, j14, true, true);
                while (true) {
                    int i40 = iArr10[i35];
                    if (i40 < 0 || (iArr3[i40] & 1) != 0) {
                        break;
                    }
                    iArr10[i35] = i40 - 1;
                }
                long j15 = j14 + jScaleLargeTimestamp5;
                iArr11[i35] = Util.binarySearchCeil(jArr2, j15, z5, false);
                if (trackCopyWithFormat2.type == 2) {
                    while (true) {
                        int i41 = iArr11[i35];
                        if (i41 >= jArr2.length - 1 || jArr2[i41 + 1] > j15) {
                            break;
                        }
                        iArr11[i35] = i41 + 1;
                    }
                }
                i37 = iArr11[i35];
                int i42 = iArr10[i35];
                i11 = (i37 - i42) + i38;
                z6 |= i39 != i42;
            } else {
                i11 = i36;
            }
            i35++;
            i36 = i11;
        }
        int i43 = i36;
        int i44 = 0;
        boolean z7 = z6 | (i43 != i9);
        long[] jArr9 = z7 ? new long[i43] : jArr;
        int[] iArr12 = z7 ? new int[i43] : iArr4;
        int i45 = z7 ? 0 : i10;
        int[] iArr13 = z7 ? new int[i43] : iArr3;
        long[] jArr10 = new long[i43];
        boolean z8 = false;
        int i46 = 0;
        int i47 = i45;
        long j16 = 0;
        while (i44 < trackCopyWithFormat2.editListDurations.length) {
            long j17 = trackCopyWithFormat2.editListMediaTimes[i44];
            int i48 = iArr10[i44];
            int[] iArr14 = iArr10;
            int i49 = iArr11[i44];
            int[] iArr15 = iArr11;
            if (z7) {
                int i50 = i49 - i48;
                System.arraycopy(jArr, i48, jArr9, i46, i50);
                iArr5 = iArr4;
                System.arraycopy(iArr5, i48, iArr12, i46, i50);
                System.arraycopy(iArr3, i48, iArr13, i46, i50);
            } else {
                iArr5 = iArr4;
            }
            boolean z9 = z8;
            int i51 = i47;
            while (i48 < i49) {
                int[] iArr16 = iArr3;
                int i52 = i44;
                long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(j16, 1000000L, trackCopyWithFormat2.movieTimescale);
                long j18 = j16;
                long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(jArr2[i48] - j17, 1000000L, trackCopyWithFormat2.timescale);
                boolean z10 = jScaleLargeTimestamp7 < 0 ? true : z9;
                jArr10[i46] = jScaleLargeTimestamp6 + jScaleLargeTimestamp7;
                if (z7 && iArr12[i46] > i51) {
                    i51 = iArr5[i48];
                }
                i46++;
                i48++;
                z9 = z10;
                j16 = j18;
                iArr3 = iArr16;
                i44 = i52;
            }
            int i53 = i44;
            j16 += trackCopyWithFormat2.editListDurations[i53];
            i44 = i53 + 1;
            z8 = z9;
            i47 = i51;
            iArr4 = iArr5;
            iArr10 = iArr14;
            iArr11 = iArr15;
            jArr = jArr;
            iArr3 = iArr3;
        }
        long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(j16, 1000000L, trackCopyWithFormat2.movieTimescale);
        if (z8) {
            trackCopyWithFormat2 = trackCopyWithFormat2.copyWithFormat(trackCopyWithFormat2.format.buildUpon().setHasPrerollSamples(true).build());
        }
        return new TrackSampleTable(trackCopyWithFormat2, jArr9, iArr12, i47, jArr10, iArr13, jScaleLargeTimestamp8);
    }

    private static EyesData parseStereoViewBox(ParsableByteArray parsableByteArray, int i4, int i5) throws ParserException {
        parsableByteArray.setPosition(i4 + 8);
        int position = parsableByteArray.getPosition();
        while (position - i4 < i5) {
            parsableByteArray.setPosition(position);
            int i6 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i6 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1937011305) {
                parsableByteArray.skipBytes(4);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                return new EyesData(new StriData((unsignedByte & 1) == 1, (unsignedByte & 2) == 2, (unsignedByte & 8) == 8, (unsignedByte & 4) == 4));
            }
            position += i6;
        }
        return null;
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i4, int i5, String str, DrmInitData drmInitData, boolean z3) throws ParserException {
        int i6;
        parsableByteArray.setPosition(12);
        int i7 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            int position = parsableByteArray.getPosition();
            int i9 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i9 > 0, "childAtomSize must be positive");
            int i10 = parsableByteArray.readInt();
            if (i10 == 1635148593 || i10 == 1635148595 || i10 == 1701733238 || i10 == 1831958048 || i10 == 1836070006 || i10 == 1752589105 || i10 == 1751479857 || i10 == 1932670515 || i10 == 1211250227 || i10 == 1748121139 || i10 == 1987063864 || i10 == 1987063865 || i10 == 1635135537 || i10 == 1685479798 || i10 == 1685479729 || i10 == 1685481573 || i10 == 1685481521) {
                i6 = position;
                parseVideoSampleEntry(parsableByteArray, i10, i6, i9, i4, i5, drmInitData, stsdData, i8);
            } else if (i10 == 1836069985 || i10 == 1701733217 || i10 == 1633889587 || i10 == 1700998451 || i10 == 1633889588 || i10 == 1835823201 || i10 == 1685353315 || i10 == 1685353317 || i10 == 1685353320 || i10 == 1685353324 || i10 == 1685353336 || i10 == 1935764850 || i10 == 1935767394 || i10 == 1819304813 || i10 == 1936684916 || i10 == 1953984371 || i10 == 778924082 || i10 == 778924083 || i10 == 1835557169 || i10 == 1835560241 || i10 == 1634492771 || i10 == 1634492791 || i10 == 1970037111 || i10 == 1332770163 || i10 == 1716281667 || i10 == 1767992678) {
                i6 = position;
                parseAudioSampleEntry(parsableByteArray, i10, position, i9, i4, str, z3, drmInitData, stsdData, i8);
            } else {
                if (i10 == 1414810956 || i10 == 1954034535 || i10 == 2004251764 || i10 == 1937010800 || i10 == 1664495672) {
                    parseTextSampleEntry(parsableByteArray, i10, position, i9, i4, str, stsdData);
                } else if (i10 == 1835365492) {
                    parseMetaDataSampleEntry(parsableByteArray, i10, position, i4, stsdData);
                } else if (i10 == 1667329389) {
                    stsdData.format = new Format.Builder().setId(i4).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
                }
                i6 = position;
            }
            parsableByteArray.setPosition(i6 + i9);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i4, int i5, int i6, int i7, String str, StsdData stsdData) {
        parsableByteArray.setPosition(i5 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        z0 z0VarT = null;
        long j4 = Long.MAX_VALUE;
        if (i4 != 1414810956) {
            if (i4 == 1954034535) {
                int i8 = i6 - 16;
                byte[] bArr = new byte[i8];
                parsableByteArray.readBytes(bArr, 0, i8);
                z0VarT = Y.t(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i4 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i4 == 1937010800) {
                j4 = 0;
            } else {
                if (i4 != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = new Format.Builder().setId(i7).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j4).setInitializationData(z0VarT).build();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j4;
        parsableByteArray.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        int i4 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i5 = fullBoxVersion == 0 ? 4 : 8;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j4 = C.TIME_UNSET;
            if (i7 >= i5) {
                parsableByteArray.skipBytes(i5);
                break;
            }
            if (parsableByteArray.getData()[position + i7] != -1) {
                long unsignedInt = fullBoxVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j4 = unsignedInt;
                break;
            }
            i7++;
        }
        parsableByteArray.skipBytes(16);
        int i8 = parsableByteArray.readInt();
        int i9 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i10 = parsableByteArray.readInt();
        int i11 = parsableByteArray.readInt();
        if (i8 == 0 && i9 == 65536 && i10 == -65536 && i11 == 0) {
            i6 = 90;
        } else if (i8 == 0 && i9 == -65536 && i10 == 65536 && i11 == 0) {
            i6 = 270;
        } else if (i8 == -65536 && i9 == 0 && i10 == 0 && i11 == -65536) {
            i6 = 180;
        }
        return new TkhdData(i4, j4, i6);
    }

    public static Track parseTrak(Mp4Box.ContainerBox containerBox, Mp4Box.LeafBox leafBox, long j4, DrmInitData drmInitData, boolean z3, boolean z4) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Mp4Box.ContainerBox containerBoxOfType;
        Pair<long[], long[]> edts;
        Mp4Box.ContainerBox containerBox2 = (Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox.getContainerBoxOfType(Mp4Box.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox2.getLeafBoxOfType(Mp4Box.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_tkhd))).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        long j5 = j4 == C.TIME_UNSET ? tkhd.duration : j4;
        long j6 = parseMvhd(leafBox.data).timescale;
        if (j5 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j5, 1000000L, j6);
        }
        long j7 = jScaleLargeTimestamp;
        Mp4Box.ContainerBox containerBox3 = (Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox2.getContainerBoxOfType(Mp4Box.TYPE_minf))).getContainerBoxOfType(Mp4Box.TYPE_stbl));
        MdhdData mdhd = parseMdhd(((Mp4Box.LeafBox) Assertions.checkNotNull(containerBox2.getLeafBoxOfType(Mp4Box.TYPE_mdhd))).data);
        Mp4Box.LeafBox leafBoxOfType = containerBox3.getLeafBoxOfType(Mp4Box.TYPE_stsd);
        if (leafBoxOfType == null) {
            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        StsdData stsd = parseStsd(leafBoxOfType.data, tkhd.id, tkhd.rotationDegrees, mdhd.language, drmInitData, z4);
        if (z3 || (containerBoxOfType = containerBox.getContainerBoxOfType(Mp4Box.TYPE_edts)) == null || (edts = parseEdts(containerBoxOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, trackTypeForHdlr, mdhd.timescale, j6, j7, mdhd.mediaDurationUs, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static List<TrackSampleTable> parseTraks(Mp4Box.ContainerBox containerBox, GaplessInfoHolder gaplessInfoHolder, long j4, DrmInitData drmInitData, boolean z3, boolean z4, d dVar) {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < containerBox.containerChildren.size(); i4++) {
            Mp4Box.ContainerBox containerBox2 = containerBox.containerChildren.get(i4);
            if (containerBox2.type == 1953653099 && (track = (Track) dVar.apply(parseTrak(containerBox2, (Mp4Box.LeafBox) Assertions.checkNotNull(containerBox.getLeafBoxOfType(Mp4Box.TYPE_mvhd)), j4, drmInitData, z3, z4))) != null) {
                arrayList.add(parseStbl(track, (Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(((Mp4Box.ContainerBox) Assertions.checkNotNull(containerBox2.getContainerBoxOfType(Mp4Box.TYPE_mdia))).getContainerBoxOfType(Mp4Box.TYPE_minf))).getContainerBoxOfType(Mp4Box.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Metadata parseUdta(Mp4Box.LeafBox leafBox) {
        ParsableByteArray parsableByteArray = leafBox.data;
        parsableByteArray.setPosition(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i4 = parsableByteArray.readInt();
            int i5 = parsableByteArray.readInt();
            if (i5 == 1835365473) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(parseUdtaMeta(parsableByteArray, position + i4));
            } else if (i5 == 1936553057) {
                parsableByteArray.setPosition(position);
                metadata = metadata.copyWithAppendedEntriesFrom(SmtaAtomUtil.parseSmta(parsableByteArray, position + i4));
            } else if (i5 == -1451722374) {
                metadata = metadata.copyWithAppendedEntriesFrom(parseXyz(parsableByteArray));
            }
            parsableByteArray.setPosition(position + i4);
        }
        return metadata;
    }

    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i4) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaBoxHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i4) {
            int position = parsableByteArray.getPosition();
            int i5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i5);
            }
            parsableByteArray.setPosition(position + i5);
        }
        return null;
    }

    public static VexuData parseVideoExtendedUsageBox(ParsableByteArray parsableByteArray, int i4, int i5) throws ParserException {
        parsableByteArray.setPosition(i4 + 8);
        int position = parsableByteArray.getPosition();
        EyesData stereoViewBox = null;
        while (position - i4 < i5) {
            parsableByteArray.setPosition(position);
            int i6 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i6 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1702454643) {
                stereoViewBox = parseStereoViewBox(parsableByteArray, position, i6);
            }
            position += i6;
        }
        if (stereoViewBox == null) {
            return null;
        }
        return new VexuData(stereoViewBox);
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i4, int i5, int i6, int i7, int i8, DrmInitData drmInitData, StsdData stsdData, int i9) throws ParserException {
        String str;
        DrmInitData drmInitData2;
        int i10;
        int i11;
        List<byte[]> list;
        int i12;
        int i13;
        int i14;
        int i15 = i5;
        int i16 = i6;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.setPosition(i15 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i4;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i15, i16);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData2.trackEncryptionBoxes[i9] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str2 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str = MimeTypes.VIDEO_MPEG;
        } else {
            str = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        int i17 = 8;
        float paspFromParent = 1.0f;
        List<byte[]> listT = null;
        String str3 = null;
        byte[] projFromParent = null;
        int i18 = -1;
        int i19 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i20 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferAllocateHdrStaticInfo = null;
        EsdsData esdsFromParent = null;
        NalUnitUtil.H265VpsData h265VpsData = null;
        boolean z3 = false;
        int i21 = 8;
        while (position - i15 < i16) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i22 = parsableByteArray.readInt();
            if (i22 == 0 && parsableByteArray.getPosition() - i15 == i16) {
                break;
            }
            ExtractorUtil.checkContainerInput(i22 > 0, "childAtomSize must be positive");
            int i23 = parsableByteArray.readInt();
            if (i23 == 1635148611) {
                ExtractorUtil.checkContainerInput(str == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listT = avcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z3) {
                    paspFromParent = avcConfig.pixelWidthHeightRatio;
                }
                String str4 = avcConfig.codecs;
                int i24 = avcConfig.maxNumReorderFrames;
                int i25 = avcConfig.colorSpace;
                int i26 = avcConfig.colorRange;
                int i27 = avcConfig.colorTransfer;
                int i28 = avcConfig.bitdepthLuma;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                unsignedShort2 = unsignedShort2;
                iIntValue = iIntValue;
                i19 = i24;
                iIsoColorPrimariesToColorSpace = i25;
                i10 = i26;
                iIsoTransferCharacteristicsToColorTransfer = i27;
                i21 = avcConfig.bitdepthChroma;
                i17 = i28;
                str3 = str4;
                str = MimeTypes.VIDEO_H264;
            } else if (i23 == 1752589123) {
                ExtractorUtil.checkContainerInput(str == null, null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listT = hevcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                if (!z3) {
                    paspFromParent = hevcConfig.pixelWidthHeightRatio;
                }
                int i29 = hevcConfig.maxNumReorderPics;
                String str5 = hevcConfig.codecs;
                int i30 = hevcConfig.stereoMode;
                if (i30 != -1) {
                    i18 = i30;
                }
                int i31 = hevcConfig.colorSpace;
                int i32 = hevcConfig.colorRange;
                int i33 = hevcConfig.colorTransfer;
                int i34 = hevcConfig.bitdepthLuma;
                int i35 = hevcConfig.bitdepthChroma;
                h265VpsData = hevcConfig.vpsData;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                unsignedShort2 = unsignedShort2;
                iIntValue = iIntValue;
                iIsoColorPrimariesToColorSpace = i31;
                i10 = i32;
                iIsoTransferCharacteristicsToColorTransfer = i33;
                i17 = i34;
                i21 = i35;
                i19 = i29;
                str3 = str5;
                str = MimeTypes.VIDEO_H265;
            } else {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                if (i23 == 1818785347) {
                    ExtractorUtil.checkContainerInput(MimeTypes.VIDEO_H265.equals(str), "lhvC must follow hvcC atom");
                    NalUnitUtil.H265VpsData h265VpsData2 = h265VpsData;
                    ExtractorUtil.checkContainerInput(h265VpsData2 != null && h265VpsData2.layerInfos.size() >= 2, "must have at least two layers");
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig layered = HevcConfig.parseLayered(parsableByteArray, (NalUnitUtil.H265VpsData) Assertions.checkNotNull(h265VpsData2));
                    ExtractorUtil.checkContainerInput(stsdData2.nalUnitLengthFieldLength == layered.nalUnitLengthFieldLength, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                    int i36 = layered.colorSpace;
                    int i37 = iIsoColorPrimariesToColorSpace;
                    if (i36 != -1) {
                        ExtractorUtil.checkContainerInput(i37 == i36, "colorSpace must be the same for both views");
                    }
                    int i38 = layered.colorRange;
                    int i39 = i20;
                    if (i38 != -1) {
                        ExtractorUtil.checkContainerInput(i39 == i38, "colorRange must be the same for both views");
                    }
                    int i40 = layered.colorTransfer;
                    if (i40 != -1) {
                        int i41 = iIsoTransferCharacteristicsToColorTransfer;
                        i14 = i41;
                        ExtractorUtil.checkContainerInput(i41 == i40, "colorTransfer must be the same for both views");
                    } else {
                        i14 = iIsoTransferCharacteristicsToColorTransfer;
                    }
                    ExtractorUtil.checkContainerInput(i17 == layered.bitdepthLuma, "bitdepthLuma must be the same for both views");
                    ExtractorUtil.checkContainerInput(i21 == layered.bitdepthChroma, "bitdepthChroma must be the same for both views");
                    if (listT != null) {
                        V vN = Y.n();
                        vN.e(listT);
                        vN.e(layered.initializationData);
                        listT = vN.h();
                    } else {
                        ExtractorUtil.checkContainerInput(false, "initializationData must be already set from hvcC atom");
                    }
                    String str6 = layered.codecs;
                    h265VpsData = h265VpsData2;
                    str = MimeTypes.VIDEO_MV_HEVC;
                    iIsoColorPrimariesToColorSpace = i37;
                    i10 = i39;
                    iIsoTransferCharacteristicsToColorTransfer = i14;
                    str3 = str6;
                } else {
                    iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                    i10 = i20;
                    iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                    NalUnitUtil.H265VpsData h265VpsData3 = h265VpsData;
                    if (i23 == 1986361461) {
                        VexuData videoExtendedUsageBox = parseVideoExtendedUsageBox(parsableByteArray, position2, i22);
                        if (videoExtendedUsageBox == null || videoExtendedUsageBox.eyesData == null) {
                            i13 = i18;
                            i18 = i13;
                        } else if (h265VpsData3 == null || h265VpsData3.layerInfos.size() < 2) {
                            i13 = i18;
                            if (i13 == -1) {
                                i18 = videoExtendedUsageBox.eyesData.striData.eyeViewsReversed ? 5 : 4;
                            } else {
                                i18 = i13;
                            }
                        } else {
                            ExtractorUtil.checkContainerInput(videoExtendedUsageBox.hasBothEyeViews(), "both eye views must be marked as available");
                            ExtractorUtil.checkContainerInput(!videoExtendedUsageBox.eyesData.striData.eyeViewsReversed, "for MV-HEVC, eye_views_reversed must be set to false");
                            i13 = i18;
                            i18 = i13;
                        }
                        h265VpsData = h265VpsData3;
                        iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                        iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                    } else {
                        int i42 = i18;
                        if (i23 == 1685480259 || i23 == 1685485123) {
                            i11 = i42;
                            unsignedShort2 = unsignedShort2;
                            iIntValue = iIntValue;
                            i17 = i17;
                            list = listT;
                            i21 = i21;
                            i12 = iIsoTransferCharacteristicsToColorTransfer;
                            DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                            if (dolbyVisionConfig != null) {
                                String str7 = dolbyVisionConfig.codecs;
                                str = MimeTypes.VIDEO_DOLBY_VISION;
                                str3 = str7;
                            }
                        } else if (i23 == 1987076931) {
                            ExtractorUtil.checkContainerInput(str == null, null);
                            String str8 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                            parsableByteArray.setPosition(position2 + 12);
                            byte unsignedByte = (byte) parsableByteArray.readUnsignedByte();
                            byte unsignedByte2 = (byte) parsableByteArray.readUnsignedByte();
                            int unsignedByte3 = parsableByteArray.readUnsignedByte();
                            int i43 = unsignedByte3 >> 4;
                            byte b4 = (byte) ((unsignedByte3 >> 1) & 7);
                            if (str8.equals(MimeTypes.VIDEO_VP9)) {
                                listT = CodecSpecificDataUtil.buildVp9CodecPrivateInitializationData(unsignedByte, unsignedByte2, (byte) i43, b4);
                            }
                            boolean z4 = (unsignedByte3 & 1) != 0;
                            int unsignedByte4 = parsableByteArray.readUnsignedByte();
                            int unsignedByte5 = parsableByteArray.readUnsignedByte();
                            int iIsoColorPrimariesToColorSpace2 = ColorInfo.isoColorPrimariesToColorSpace(unsignedByte4);
                            int i44 = z4 ? 1 : 2;
                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedByte5);
                            iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace2;
                            i17 = i43;
                            i21 = i17;
                            h265VpsData = h265VpsData3;
                            i10 = i44;
                            str = str8;
                            i18 = i42;
                        } else if (i23 == 1635135811) {
                            int i45 = i22 - 8;
                            byte[] bArr = new byte[i45];
                            parsableByteArray.readBytes(bArr, 0, i45);
                            listT = Y.t(bArr);
                            parsableByteArray.setPosition(position2 + 8);
                            ColorInfo av1c = parseAv1c(parsableByteArray);
                            int i46 = av1c.lumaBitdepth;
                            int i47 = av1c.chromaBitdepth;
                            int i48 = av1c.colorSpace;
                            int i49 = av1c.colorRange;
                            iIsoTransferCharacteristicsToColorTransfer = av1c.colorTransfer;
                            iIsoColorPrimariesToColorSpace = i48;
                            i10 = i49;
                            str = MimeTypes.VIDEO_AV1;
                            h265VpsData = h265VpsData3;
                            i17 = i46;
                            i18 = i42;
                            i21 = i47;
                        } else if (i23 == 1668050025) {
                            if (byteBufferAllocateHdrStaticInfo == null) {
                                byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                            }
                            ByteBuffer byteBuffer = byteBufferAllocateHdrStaticInfo;
                            byteBuffer.position(21);
                            byteBuffer.putShort(parsableByteArray.readShort());
                            byteBuffer.putShort(parsableByteArray.readShort());
                            byteBufferAllocateHdrStaticInfo = byteBuffer;
                            unsignedShort2 = unsignedShort2;
                            iIntValue = iIntValue;
                            iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                            h265VpsData = h265VpsData3;
                            iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                            i18 = i42;
                        } else {
                            if (i23 == 1835295606) {
                                if (byteBufferAllocateHdrStaticInfo == null) {
                                    byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                                }
                                ByteBuffer byteBuffer2 = byteBufferAllocateHdrStaticInfo;
                                short s3 = parsableByteArray.readShort();
                                short s4 = parsableByteArray.readShort();
                                iIntValue = iIntValue;
                                short s5 = parsableByteArray.readShort();
                                short s6 = parsableByteArray.readShort();
                                int i50 = i21;
                                short s7 = parsableByteArray.readShort();
                                int i51 = i17;
                                short s8 = parsableByteArray.readShort();
                                List<byte[]> list2 = listT;
                                short s9 = parsableByteArray.readShort();
                                i11 = i42;
                                short s10 = parsableByteArray.readShort();
                                long unsignedInt = parsableByteArray.readUnsignedInt();
                                long unsignedInt2 = parsableByteArray.readUnsignedInt();
                                unsignedShort2 = unsignedShort2;
                                byteBuffer2.position(1);
                                byteBuffer2.putShort(s7);
                                byteBuffer2.putShort(s8);
                                byteBuffer2.putShort(s3);
                                byteBuffer2.putShort(s4);
                                byteBuffer2.putShort(s5);
                                byteBuffer2.putShort(s6);
                                byteBuffer2.putShort(s9);
                                byteBuffer2.putShort(s10);
                                byteBuffer2.putShort((short) (unsignedInt / Renderer.DEFAULT_DURATION_TO_PROGRESS_US));
                                byteBuffer2.putShort((short) (unsignedInt2 / Renderer.DEFAULT_DURATION_TO_PROGRESS_US));
                                byteBufferAllocateHdrStaticInfo = byteBuffer2;
                                iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                                i21 = i50;
                                i17 = i51;
                                iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                                listT = list2;
                            } else {
                                i11 = i42;
                                unsignedShort2 = unsignedShort2;
                                iIntValue = iIntValue;
                                i17 = i17;
                                list = listT;
                                i21 = i21;
                                if (i23 == 1681012275) {
                                    ExtractorUtil.checkContainerInput(str == null, null);
                                    str = str2;
                                } else if (i23 == 1702061171) {
                                    ExtractorUtil.checkContainerInput(str == null, null);
                                    esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                                    String str9 = esdsFromParent.mimeType;
                                    byte[] bArr2 = esdsFromParent.initializationData;
                                    listT = bArr2 != null ? Y.t(bArr2) : list;
                                    str = str9;
                                } else if (i23 == 1885434736) {
                                    paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                                    iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                                    i21 = i21;
                                    i17 = i17;
                                    iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                                    listT = list;
                                    z3 = true;
                                } else if (i23 == 1937126244) {
                                    projFromParent = parseProjFromParent(parsableByteArray, position2, i22);
                                } else if (i23 == 1936995172) {
                                    int unsignedByte6 = parsableByteArray.readUnsignedByte();
                                    parsableByteArray.skipBytes(3);
                                    if (unsignedByte6 == 0) {
                                        int unsignedByte7 = parsableByteArray.readUnsignedByte();
                                        if (unsignedByte7 == 0) {
                                            i11 = 0;
                                        } else if (unsignedByte7 == 1) {
                                            i11 = 1;
                                        } else if (unsignedByte7 == 2) {
                                            i11 = 2;
                                        } else if (unsignedByte7 == 3) {
                                            i11 = 3;
                                        }
                                    }
                                } else if (i23 == 1668246642) {
                                    i12 = iIsoTransferCharacteristicsToColorTransfer;
                                    if (iIsoColorPrimariesToColorSpace == -1 && i12 == -1) {
                                        int i52 = parsableByteArray.readInt();
                                        if (i52 == TYPE_nclx || i52 == TYPE_nclc) {
                                            int unsignedShort3 = parsableByteArray.readUnsignedShort();
                                            int unsignedShort4 = parsableByteArray.readUnsignedShort();
                                            parsableByteArray.skipBytes(2);
                                            boolean z5 = i22 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                                            i10 = z5 ? 1 : 2;
                                            i21 = i21;
                                            i17 = i17;
                                            listT = list;
                                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                        } else {
                                            Log.w(TAG, "Unsupported color type: " + Mp4Box.getBoxTypeString(i52));
                                        }
                                    }
                                } else {
                                    i12 = iIsoTransferCharacteristicsToColorTransfer;
                                }
                                listT = list;
                            }
                            h265VpsData = h265VpsData3;
                            i18 = i11;
                        }
                        iIsoColorPrimariesToColorSpace = iIsoColorPrimariesToColorSpace;
                        i21 = i21;
                        i17 = i17;
                        listT = list;
                        iIsoTransferCharacteristicsToColorTransfer = i12;
                        h265VpsData = h265VpsData3;
                        i18 = i11;
                    }
                }
            }
            position += i22;
            i15 = i5;
            i16 = i6;
            stsdData2 = stsdData;
            str2 = str2;
            iIntValue = iIntValue;
            drmInitDataCopyWithSchemeType = drmInitData2;
            i20 = i10;
            unsignedShort2 = unsignedShort2;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i53 = unsignedShort2;
        int i54 = i17;
        List<byte[]> list3 = listT;
        int i55 = i18;
        int i56 = iIsoColorPrimariesToColorSpace;
        int i57 = i20;
        int i58 = iIsoTransferCharacteristicsToColorTransfer;
        int i59 = i21;
        if (str == null) {
            return;
        }
        Format.Builder colorInfo = new Format.Builder().setId(i7).setSampleMimeType(str).setCodecs(str3).setWidth(unsignedShort).setHeight(i53).setPixelWidthHeightRatio(paspFromParent).setRotationDegrees(i8).setProjectionData(projFromParent).setStereoMode(i55).setInitializationData(list3).setMaxNumReorderSamples(i19).setDrmInitData(drmInitData3).setColorInfo(new ColorInfo.Builder().setColorSpace(i56).setColorRange(i57).setColorTransfer(i58).setHdrStaticInfo(byteBufferAllocateHdrStaticInfo != null ? byteBufferAllocateHdrStaticInfo.array() : null).setLumaBitdepth(i54).setChromaBitdepth(i59).build());
        if (esdsFromParent != null) {
            colorInfo.setAverageBitrate(b.Z(esdsFromParent.bitrate)).setPeakBitrate(b.Z(esdsFromParent.peakBitrate));
        }
        stsdData.format = colorInfo.build();
    }

    private static Metadata parseXyz(ParsableByteArray parsableByteArray) {
        short s3 = parsableByteArray.readShort();
        parsableByteArray.skipBytes(2);
        String string = parsableByteArray.readString(s3);
        int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }
}
