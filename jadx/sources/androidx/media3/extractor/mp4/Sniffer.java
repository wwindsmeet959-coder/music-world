package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.session.legacy.PlaybackStateCompat;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Mp4Box.TYPE_avc1, Mp4Box.TYPE_hvc1, Mp4Box.TYPE_hev1, Mp4Box.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i4, boolean z3) {
        if ((i4 >>> 8) == 3368816) {
            return true;
        }
        if (i4 == 1751476579 && z3) {
            return true;
        }
        for (int i5 : COMPATIBLE_BRANDS) {
            if (i5 == i4) {
                return true;
            }
        }
        return false;
    }

    public static SniffFailure sniffFragmented(ExtractorInput extractorInput) {
        return sniffInternal(extractorInput, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129 A[RETURN] */
    private static SniffFailure sniffInternal(ExtractorInput extractorInput, boolean z3, boolean z4) {
        int i4;
        int i5;
        int i6;
        boolean z5;
        int[] iArr;
        long length = extractorInput.getLength();
        long j4 = -1;
        long j5 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j5 = length;
        }
        int i7 = (int) j5;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i8 = 0;
        int i9 = 0;
        boolean z6 = false;
        while (true) {
            if (i9 < i7) {
                parsableByteArray.reset(8);
                if (extractorInput.peekFully(parsableByteArray.getData(), i8, 8, true)) {
                    long unsignedInt = parsableByteArray.readUnsignedInt();
                    int i10 = parsableByteArray.readInt();
                    if (unsignedInt == 1) {
                        extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                        i5 = 16;
                        parsableByteArray.setLimit(16);
                        unsignedInt = parsableByteArray.readLong();
                    } else {
                        if (unsignedInt == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j4) {
                                unsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i5 = 8;
                    }
                    long j6 = unsignedInt;
                    long j7 = i5;
                    if (j6 < j7) {
                        return new AtomSizeTooSmallSniffFailure(i10, j6, i5);
                    }
                    i9 += i5;
                    if (i10 == 1836019574) {
                        i7 += (int) j6;
                        if (length != -1 && i7 > length) {
                            i7 = (int) length;
                        }
                    } else if (i10 == 1836019558 || i10 == 1836475768) {
                        i4 = 1;
                    } else {
                        long j8 = length;
                        if (i10 == 1835295092) {
                            z6 = true;
                        }
                        if ((((long) i9) + j6) - j7 >= i7) {
                            i4 = 0;
                        } else {
                            int i11 = (int) (j6 - j7);
                            i9 += i11;
                            if (i10 != 1718909296) {
                                i6 = 0;
                                if (i11 != 0) {
                                    extractorInput.advancePeekPosition(i11);
                                }
                            } else {
                                if (i11 < 8) {
                                    return new AtomSizeTooSmallSniffFailure(i10, i11, 8);
                                }
                                parsableByteArray.reset(i11);
                                i6 = 0;
                                extractorInput.peekFully(parsableByteArray.getData(), 0, i11);
                                int i12 = parsableByteArray.readInt();
                                if (isCompatibleBrand(i12, z4)) {
                                    z6 = true;
                                }
                                parsableByteArray.skipBytes(4);
                                int iBytesLeft = parsableByteArray.bytesLeft() / 4;
                                if (!z6 && iBytesLeft > 0) {
                                    iArr = new int[iBytesLeft];
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 >= iBytesLeft) {
                                            z5 = z6;
                                            break;
                                        }
                                        int i14 = parsableByteArray.readInt();
                                        iArr[i13] = i14;
                                        if (isCompatibleBrand(i14, z4)) {
                                            z5 = true;
                                            break;
                                        }
                                        i13++;
                                    }
                                } else {
                                    z5 = z6;
                                    iArr = null;
                                }
                                if (!z5) {
                                    return new UnsupportedBrandsSniffFailure(i12, iArr);
                                }
                                z6 = z5;
                            }
                            i8 = i6;
                            length = j8;
                        }
                    }
                    j4 = -1;
                }
                if (!z6) {
                    return NoDeclaredBrandSniffFailure.INSTANCE;
                }
                if (z3 != i4) {
                    return i4 != 0 ? IncorrectFragmentationSniffFailure.FILE_FRAGMENTED : IncorrectFragmentationSniffFailure.FILE_NOT_FRAGMENTED;
                }
                return null;
            }
            i4 = i8;
            if (!z6) {
                return NoDeclaredBrandSniffFailure.INSTANCE;
            }
            if (z3 != i4) {
                if (i4 != 0) {
                }
            }
            return null;
        }
    }

    public static SniffFailure sniffUnfragmented(ExtractorInput extractorInput, boolean z3) {
        return sniffInternal(extractorInput, false, z3);
    }
}
