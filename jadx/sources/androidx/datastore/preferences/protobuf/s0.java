package androidx.datastore.preferences.protobuf;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.ts.PsExtractor;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6137c;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.datastore.preferences.protobuf.u0.<clinit>():void] */
    public /* synthetic */ s0(int i4) {
        this.f6137c = i4;
    }

    public static int g(long j4, byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            d0 d0Var = u0.f6138a;
            if (i4 > -12) {
                return -1;
            }
            return i4;
        }
        if (i5 == 1) {
            return u0.c(i4, r0.g(j4, bArr));
        }
        if (i5 == 2) {
            return u0.d(i4, r0.g(j4, bArr), r0.g(j4 + 1, bArr));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:2: B:23:0x0054->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.d0
    public final String a(byte[] bArr, int i4, int i5) throws C0405y {
        int i6;
        byte b4;
        int i7;
        byte b5;
        byte b6;
        byte b7;
        switch (this.f6137c) {
            case 0:
                if ((i4 | i5 | ((bArr.length - i4) - i5)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
                }
                int i8 = i4 + i5;
                char[] cArr = new char[i5];
                int i9 = 0;
                while (i4 < i8) {
                    byte b8 = bArr[i4];
                    if (b8 < 0) {
                        while (i4 < i8) {
                            i6 = i4 + 1;
                            b4 = bArr[i4];
                            if (b4 < 0) {
                                i7 = i9 + 1;
                                cArr[i9] = (char) b4;
                                while (i6 < i8) {
                                    b5 = bArr[i6];
                                    if (b5 >= 0) {
                                        i6++;
                                        cArr[i7] = (char) b5;
                                        i7++;
                                    } else {
                                        i9 = i7;
                                        i4 = i6;
                                    }
                                }
                                i9 = i7;
                                i4 = i6;
                            } else if (b4 < -32) {
                                if (i6 < i8) {
                                    throw C0405y.a();
                                }
                                i4 += 2;
                                byte b9 = bArr[i6];
                                int i10 = i9 + 1;
                                if (b4 >= -62 || d0.d(b9)) {
                                    throw C0405y.a();
                                }
                                cArr[i9] = (char) ((b9 & 63) | ((b4 & 31) << 6));
                                i9 = i10;
                            } else {
                                if (b4 >= -16) {
                                    if (i6 < i8 - 2) {
                                        throw C0405y.a();
                                    }
                                    b7 = bArr[i6];
                                    int i11 = i4 + 3;
                                    byte b10 = bArr[i4 + 2];
                                    i4 += 4;
                                    byte b11 = bArr[i11];
                                    int i12 = i9 + 1;
                                    if (!d0.d(b7)) {
                                        if ((((b7 + 112) + (b4 << 28)) >> 30) != 0 && !d0.d(b10) && !d0.d(b11)) {
                                            int i13 = ((b7 & 63) << 12) | ((b4 & 7) << 18) | ((b10 & 63) << 6) | (b11 & 63);
                                            cArr[i9] = (char) ((i13 >>> 10) + 55232);
                                            cArr[i12] = (char) ((i13 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
                                            i9 += 2;
                                        }
                                    }
                                    throw C0405y.a();
                                }
                                if (i6 < i8 - 1) {
                                    throw C0405y.a();
                                }
                                int i14 = i4 + 2;
                                b6 = bArr[i6];
                                i4 += 3;
                                byte b12 = bArr[i14];
                                int i15 = i9 + 1;
                                if (!d0.d(b6) || ((b4 == -32 && b6 < -96) || ((b4 == -19 && b6 >= -96) || d0.d(b12)))) {
                                    throw C0405y.a();
                                }
                                cArr[i9] = (char) (((b6 & 63) << 6) | ((b4 & 15) << 12) | (b12 & 63));
                                i9 = i15;
                            }
                        }
                        return new String(cArr, 0, i9);
                    }
                    i4++;
                    cArr[i9] = (char) b8;
                    i9++;
                }
                while (i4 < i8) {
                    i6 = i4 + 1;
                    b4 = bArr[i4];
                    if (b4 < 0) {
                        if (b4 < -32) {
                            if (i6 < i8) {
                                throw C0405y.a();
                            }
                            i4 += 2;
                            byte b13 = bArr[i6];
                            int i16 = i9 + 1;
                            if (b4 >= -62) {
                            }
                            throw C0405y.a();
                        }
                        if (b4 >= -16) {
                            if (i6 < i8 - 1) {
                                throw C0405y.a();
                            }
                            int i17 = i4 + 2;
                            b6 = bArr[i6];
                            i4 += 3;
                            byte b14 = bArr[i17];
                            int i18 = i9 + 1;
                            if (d0.d(b6)) {
                            }
                            throw C0405y.a();
                        }
                        if (i6 < i8 - 2) {
                            throw C0405y.a();
                        }
                        b7 = bArr[i6];
                        int i19 = i4 + 3;
                        byte b15 = bArr[i4 + 2];
                        i4 += 4;
                        byte b16 = bArr[i19];
                        int i110 = i9 + 1;
                        if (!d0.d(b7)) {
                            if ((((b7 + 112) + (b4 << 28)) >> 30) != 0) {
                            }
                        }
                        throw C0405y.a();
                    }
                    i7 = i9 + 1;
                    cArr[i9] = (char) b4;
                    while (i6 < i8) {
                        b5 = bArr[i6];
                        if (b5 >= 0) {
                            i6++;
                            cArr[i7] = (char) b5;
                            i7++;
                        } else {
                            i9 = i7;
                            i4 = i6;
                        }
                    }
                    i9 = i7;
                    i4 = i6;
                }
                return new String(cArr, 0, i9);
            default:
                Charset charset = AbstractC0403w.f6139a;
                String str = new String(bArr, i4, i5, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i4, i5 + i4))) {
                    throw C0405y.a();
                }
                return str;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final int b(String str, byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        char cCharAt;
        long j4;
        String str2;
        String str3;
        int i8;
        char cCharAt2;
        switch (this.f6137c) {
            case 0:
                int length = str.length();
                int i9 = i5 + i4;
                int i10 = 0;
                while (i10 < length && (i7 = i10 + i4) < i9 && (cCharAt = str.charAt(i10)) < 128) {
                    bArr[i7] = (byte) cCharAt;
                    i10++;
                }
                if (i10 == length) {
                    return i4 + length;
                }
                int i11 = i4 + i10;
                while (i10 < length) {
                    char cCharAt3 = str.charAt(i10);
                    if (cCharAt3 < 128 && i11 < i9) {
                        bArr[i11] = (byte) cCharAt3;
                        i11++;
                    } else if (cCharAt3 < 2048 && i11 <= i9 - 2) {
                        int i12 = i11 + 1;
                        bArr[i11] = (byte) ((cCharAt3 >>> 6) | 960);
                        i11 += 2;
                        bArr[i12] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i11 > i9 - 3) {
                            if (i11 > i9 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i6 = i10 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i6)))) {
                                    throw new t0(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i11);
                            }
                            int i13 = i10 + 1;
                            if (i13 != str.length()) {
                                char cCharAt4 = str.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i11] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    bArr[i11 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i14 = i11 + 3;
                                    bArr[i11 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i11 += 4;
                                    bArr[i14] = (byte) ((codePoint & 63) | 128);
                                    i10 = i13;
                                } else {
                                    i10 = i13;
                                }
                            }
                            throw new t0(i10 - 1, length);
                        }
                        bArr[i11] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i15 = i11 + 2;
                        bArr[i11 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i11 += 3;
                        bArr[i15] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i10++;
                }
                return i11;
            default:
                long j5 = i4;
                long j6 = ((long) i5) + j5;
                int length2 = str.length();
                String str4 = " at index ";
                String str5 = "Failed writing ";
                if (length2 > i5 || bArr.length - i5 < i4) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i4 + i5));
                }
                int i16 = 0;
                while (true) {
                    j4 = 1;
                    if (i16 < length2 && (cCharAt2 = str.charAt(i16)) < 128) {
                        r0.n(bArr, j5, (byte) cCharAt2);
                        i16++;
                        j5 = 1 + j5;
                    }
                }
                if (i16 != length2) {
                    while (i16 < length2) {
                        char cCharAt5 = str.charAt(i16);
                        if (cCharAt5 < 128 && j5 < j6) {
                            r0.n(bArr, j5, (byte) cCharAt5);
                            str3 = str5;
                            j5 += j4;
                            str2 = str4;
                        } else if (cCharAt5 >= 2048 || j5 > j6 - 2) {
                            str2 = str4;
                            str3 = str5;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j5 > j6 - 3) {
                                if (j5 > j6 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i8 = i16 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i8)))) {
                                        throw new t0(i16, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str3 + cCharAt5 + str2 + j5);
                                }
                                int i17 = i16 + 1;
                                if (i17 != length2) {
                                    char cCharAt6 = str.charAt(i17);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        r0.n(bArr, j5, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        r0.n(bArr, j5 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j7 = 3 + j5;
                                        r0.n(bArr, j5 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j5 += 4;
                                        r0.n(bArr, j7, (byte) ((codePoint2 & 63) | 128));
                                        i16 = i17;
                                    } else {
                                        i16 = i17;
                                    }
                                }
                                throw new t0(i16 - 1, length2);
                            }
                            r0.n(bArr, j5, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j8 = j5 + 2;
                            r0.n(bArr, j5 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j5 += 3;
                            r0.n(bArr, j8, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str2 = str4;
                            str3 = str5;
                            long j9 = j5 + j4;
                            r0.n(bArr, j5, (byte) ((cCharAt5 >>> 6) | 960));
                            j5 += 2;
                            r0.n(bArr, j9, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i16++;
                        str4 = str2;
                        str5 = str3;
                        j4 = 1;
                    }
                }
                return (int) j5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    @Override // androidx.datastore.preferences.protobuf.d0
    public final int e(byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        long j4;
        byte bG;
        long j5;
        byte bG2;
        long j6;
        int i8 = i4;
        switch (this.f6137c) {
            case 0:
                break;
            default:
                if ((i8 | i5 | (bArr.length - i5)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
                }
                long j7 = i8;
                int i9 = (int) (((long) i5) - j7);
                long j8 = 1;
                if (i9 < 16) {
                    i6 = 0;
                } else {
                    int i10 = 8 - (((int) j7) & 7);
                    long j9 = j7;
                    i6 = 0;
                    while (true) {
                        if (i6 < i10) {
                            long j10 = j9 + 1;
                            if (r0.g(j9, bArr) >= 0) {
                                i6++;
                                j9 = j10;
                            }
                        } else {
                            while (true) {
                                int i11 = i6 + 8;
                                if (i11 <= i9) {
                                    if ((r0.f6130c.h(r0.f6133f + j9, bArr) & (-9187201950435737472L)) == 0) {
                                        j9 += 8;
                                        i6 = i11;
                                    }
                                }
                            }
                            while (true) {
                                if (i6 < i9) {
                                    long j11 = j9 + 1;
                                    if (r0.g(j9, bArr) >= 0) {
                                        i6++;
                                        j9 = j11;
                                    }
                                } else {
                                    i6 = i9;
                                }
                            }
                        }
                    }
                }
                int i12 = i9 - i6;
                long j12 = j7 + ((long) i6);
                while (true) {
                    byte bG3 = 0;
                    while (i12 > 0) {
                        long j13 = j12 + j8;
                        bG3 = r0.g(j12, bArr);
                        if (bG3 < 0) {
                            j12 = j13;
                            if (i12 == 0) {
                                return 0;
                            }
                            i7 = i12 - 1;
                            if (bG3 < -32) {
                                if (i7 == 0) {
                                    return bG3;
                                }
                                i12 -= 2;
                                if (bG3 >= -62) {
                                    j6 = j12 + j8;
                                    if (r0.g(j12, bArr) > -65) {
                                        j12 = j6;
                                        j8 = 1;
                                    }
                                }
                                return -1;
                            }
                            if (bG3 < -16) {
                                if (i7 < 2) {
                                    return g(j12, bArr, bG3, i7);
                                }
                                i12 -= 3;
                                long j14 = j12 + j8;
                                bG2 = r0.g(j12, bArr);
                                if (bG2 > -65 && ((bG3 != -32 || bG2 >= -96) && (bG3 != -19 || bG2 < -96))) {
                                    j12 += 2;
                                    if (r0.g(j14, bArr) <= -65) {
                                        j8 = 1;
                                    }
                                }
                                return -1;
                            }
                            if (i7 < 3) {
                                return g(j12, bArr, bG3, i7);
                            }
                            i12 -= 4;
                            j4 = j12 + j8;
                            bG = r0.g(j12, bArr);
                            if (bG <= -65) {
                                if ((((bG + 112) + (bG3 << 28)) >> 30) == 0) {
                                    j5 = j12 + 2;
                                    if (r0.g(j4, bArr) <= -65) {
                                        j12 += 3;
                                        if (r0.g(j5, bArr) > -65) {
                                            j8 = 1;
                                        }
                                    }
                                }
                            }
                            return -1;
                        }
                        i12--;
                        j12 = j13;
                    }
                    if (i12 == 0) {
                        return 0;
                    }
                    i7 = i12 - 1;
                    if (bG3 < -32) {
                        if (i7 == 0) {
                            return bG3;
                        }
                        i12 -= 2;
                        if (bG3 >= -62) {
                            j6 = j12 + j8;
                            if (r0.g(j12, bArr) > -65) {
                                j12 = j6;
                                j8 = 1;
                            }
                        }
                        return -1;
                    }
                    if (bG3 < -16) {
                        if (i7 < 2) {
                            return g(j12, bArr, bG3, i7);
                        }
                        i12 -= 3;
                        long j15 = j12 + j8;
                        bG2 = r0.g(j12, bArr);
                        if (bG2 > -65) {
                        }
                        return -1;
                    }
                    if (i7 < 3) {
                        return g(j12, bArr, bG3, i7);
                    }
                    i12 -= 4;
                    j4 = j12 + j8;
                    bG = r0.g(j12, bArr);
                    if (bG <= -65) {
                        if ((((bG + 112) + (bG3 << 28)) >> 30) == 0) {
                            j5 = j12 + 2;
                            if (r0.g(j4, bArr) <= -65) {
                                j12 += 3;
                                if (r0.g(j5, bArr) > -65) {
                                    j8 = 1;
                                }
                            }
                        }
                    }
                    return -1;
                }
        }
        while (i8 < i5 && bArr[i8] >= 0) {
            i8++;
        }
        if (i8 >= i5) {
            return 0;
        }
        while (i8 < i5) {
            int i13 = i8 + 1;
            byte b4 = bArr[i8];
            if (b4 < 0) {
                if (b4 < -32) {
                    if (i13 >= i5) {
                        return b4;
                    }
                    if (b4 >= -62) {
                        i8 += 2;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (b4 < -16) {
                    if (i13 >= i5 - 1) {
                        return u0.a(bArr, i13, i5);
                    }
                    int i14 = i8 + 2;
                    byte b5 = bArr[i13];
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        i8 += 3;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (i13 >= i5 - 2) {
                    return u0.a(bArr, i13, i5);
                }
                int i15 = i8 + 2;
                byte b6 = bArr[i13];
                if (b6 <= -65) {
                    if ((((b6 + 112) + (b4 << 28)) >> 30) == 0) {
                        int i16 = i8 + 3;
                        if (bArr[i15] <= -65) {
                            i8 += 4;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i8 = i13;
        }
        return 0;
    }
}
