package u3;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import p013d1.AbstractC0551d;

/* JADX INFO: renamed from: u3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0837k implements Serializable, Comparable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0837k f11490g = new C0837k(new byte[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f11491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f11492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient String f11493f;

    public C0837k(byte[] bArr) {
        E2.l.e("data", bArr);
        this.f11491d = bArr;
    }

    public static int f(C0837k c0837k, C0837k c0837k2) {
        c0837k.getClass();
        E2.l.e("other", c0837k2);
        return c0837k.e(0, c0837k2.f11491d);
    }

    public static int j(C0837k c0837k, C0837k c0837k2) {
        c0837k.getClass();
        E2.l.e("other", c0837k2);
        return c0837k.i(-1234567890, c0837k2.f11491d);
    }

    public static /* synthetic */ C0837k n(C0837k c0837k, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i4 = 0;
        }
        if ((i6 & 2) != 0) {
            i5 = -1234567890;
        }
        return c0837k.m(i4, i5);
    }

    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(u3.C0837k r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            E2.l.e(r0, r10)
            int r0 = r9.c()
            int r1 = r10.c()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.h(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.h(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.C0837k.compareTo(u3.k):int");
    }

    public C0837k b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f11491d, 0, c());
        byte[] bArrDigest = messageDigest.digest();
        E2.l.b(bArrDigest);
        return new C0837k(bArrDigest);
    }

    public int c() {
        return this.f11491d.length;
    }

    public String d() {
        byte[] bArr = this.f11491d;
        char[] cArr = new char[bArr.length * 2];
        int i4 = 0;
        for (byte b4 : bArr) {
            int i5 = i4 + 1;
            char[] cArr2 = v3.b.f12128a;
            cArr[i4] = cArr2[(b4 >> 4) & 15];
            i4 += 2;
            cArr[i5] = cArr2[b4 & 15];
        }
        return new String(cArr);
    }

    public int e(int i4, byte[] bArr) {
        E2.l.e("other", bArr);
        byte[] bArr2 = this.f11491d;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i4, 0);
        if (iMax <= length) {
            while (!AbstractC0551d.e(bArr2, iMax, 0, bArr, bArr.length)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0837k) {
            C0837k c0837k = (C0837k) obj;
            int iC = c0837k.c();
            byte[] bArr = this.f11491d;
            if (iC == bArr.length && c0837k.l(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte[] g() {
        return this.f11491d;
    }

    public byte h(int i4) {
        return this.f11491d[i4];
    }

    public int hashCode() {
        int i4 = this.f11492e;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = Arrays.hashCode(this.f11491d);
        this.f11492e = iHashCode;
        return iHashCode;
    }

    public int i(int i4, byte[] bArr) {
        E2.l.e("other", bArr);
        if (i4 == -1234567890) {
            i4 = c();
        }
        byte[] bArr2 = this.f11491d;
        for (int iMin = Math.min(i4, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC0551d.e(bArr2, iMin, 0, bArr, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean k(int i4, C0837k c0837k, int i5) {
        E2.l.e("other", c0837k);
        return c0837k.l(0, this.f11491d, i4, i5);
    }

    public boolean l(int i4, byte[] bArr, int i5, int i6) {
        E2.l.e("other", bArr);
        if (i4 >= 0) {
            byte[] bArr2 = this.f11491d;
            if (i4 <= bArr2.length - i6 && i5 >= 0 && i5 <= bArr.length - i6 && AbstractC0551d.e(bArr2, i4, i5, bArr, i6)) {
                return true;
            }
        }
        return false;
    }

    public C0837k m(int i4, int i5) {
        if (i5 == -1234567890) {
            i5 = c();
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f11491d;
        if (i5 > bArr.length) {
            throw new IllegalArgumentException(B.j.l(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (i5 - i4 >= 0) {
            return (i4 == 0 && i5 == bArr.length) ? this : new C0837k(p067r2.k.D(bArr, i4, i5));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public C0837k o() {
        int i4 = 0;
        while (true) {
            byte[] bArr = this.f11491d;
            if (i4 >= bArr.length) {
                return this;
            }
            byte b4 = bArr[i4];
            if (b4 >= 65 && b4 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                E2.l.d("copyOf(...)", bArrCopyOf);
                bArrCopyOf[i4] = (byte) (b4 + 32);
                for (int i5 = i4 + 1; i5 < bArrCopyOf.length; i5++) {
                    byte b5 = bArrCopyOf[i5];
                    if (b5 >= 65 && b5 <= 90) {
                        bArrCopyOf[i5] = (byte) (b5 + 32);
                    }
                }
                return new C0837k(bArrCopyOf);
            }
            i4++;
        }
    }

    public final String p() {
        String str = this.f11493f;
        if (str != null) {
            return str;
        }
        byte[] bArrG = g();
        E2.l.e("<this>", bArrG);
        String str2 = new String(bArrG, N2.a.f2613a);
        this.f11493f = str2;
        return str2;
    }

    public void q(C0834h c0834h, int i4) {
        E2.l.e("buffer", c0834h);
        c0834h.W(this.f11491d, 0, i4);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c A[EDGE_INSN: B:22:0x003c->B:180:0x01a6 BREAK  A[LOOP:0: B:6:0x000f->B:238:0x000f]] */
    public String toString() {
        byte b4;
        int i4;
        byte[] bArr = this.f11491d;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        loop0: while (i5 < length) {
            byte b5 = bArr[i5];
            if (b5 < 0) {
                if ((b5 >> 5) != -2) {
                    if ((b5 >> 4) != -2) {
                        if ((b5 >> 3) != -2) {
                            if (i7 == 64) {
                                break;
                            }
                            i6 = -1;
                            break;
                        }
                        int i8 = i5 + 3;
                        if (length > i8) {
                            byte b6 = bArr[i5 + 1];
                            if ((b6 & 192) != 128) {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                            byte b7 = bArr[i5 + 2];
                            if ((b7 & 192) != 128) {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                            byte b8 = bArr[i8];
                            if ((b8 & 192) != 128) {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                            int i9 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b5 << 18);
                            if (i9 <= 1114111) {
                                if (55296 <= i9 && i9 < 57344) {
                                    if (i7 == 64) {
                                        break;
                                    }
                                    i6 = -1;
                                    break;
                                }
                                if (i9 >= 65536) {
                                    i4 = i7 + 1;
                                    if (i7 == 64) {
                                        break;
                                    }
                                    if ((i9 != 10 && i9 != 13 && ((i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160))) || i9 == 65533) {
                                        i6 = -1;
                                        break;
                                    }
                                    i6 += i9 < 65536 ? 1 : 2;
                                    i5 += 4;
                                    i7 = i4;
                                } else {
                                    if (i7 == 64) {
                                        break;
                                    }
                                    i6 = -1;
                                    break;
                                }
                            } else {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                        } else {
                            if (i7 == 64) {
                                break;
                            }
                            i6 = -1;
                            break;
                        }
                    } else {
                        int i10 = i5 + 2;
                        if (length > i10) {
                            byte b9 = bArr[i5 + 1];
                            if ((b9 & 192) != 128) {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                            byte b10 = bArr[i10];
                            if ((b10 & 192) != 128) {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                            int i11 = ((b10 ^ (-123008)) ^ (b9 << 6)) ^ (b5 << 12);
                            if (i11 >= 2048) {
                                if (55296 <= i11 && i11 < 57344) {
                                    if (i7 == 64) {
                                        break;
                                    }
                                    i6 = -1;
                                    break;
                                }
                                i4 = i7 + 1;
                                if (i7 == 64) {
                                    break;
                                }
                                if ((i11 != 10 && i11 != 13 && ((i11 >= 0 && i11 < 32) || (127 <= i11 && i11 < 160))) || i11 == 65533) {
                                    i6 = -1;
                                    break;
                                }
                                i6 += i11 < 65536 ? 1 : 2;
                                i5 += 3;
                                i7 = i4;
                            } else {
                                if (i7 == 64) {
                                    break;
                                }
                                i6 = -1;
                                break;
                            }
                        } else {
                            if (i7 == 64) {
                                break;
                            }
                            i6 = -1;
                            break;
                        }
                    }
                } else {
                    int i12 = i5 + 1;
                    if (length > i12) {
                        byte b11 = bArr[i12];
                        if ((b11 & 192) != 128) {
                            if (i7 == 64) {
                                break;
                            }
                            i6 = -1;
                            break;
                        }
                        int i13 = (b11 ^ 3968) ^ (b5 << 6);
                        if (i13 >= 128) {
                            i4 = i7 + 1;
                            if (i7 == 64) {
                                break;
                            }
                            if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 < 32) || (127 <= i13 && i13 < 160))) || i13 == 65533) {
                                i6 = -1;
                                break;
                            }
                            i6 += i13 < 65536 ? 1 : 2;
                            i5 += 2;
                            i7 = i4;
                        } else {
                            if (i7 == 64) {
                                break;
                            }
                            i6 = -1;
                            break;
                        }
                    } else {
                        if (i7 == 64) {
                            break;
                        }
                        i6 = -1;
                        break;
                    }
                }
            } else {
                int i14 = i7 + 1;
                if (i7 == 64) {
                    break;
                }
                if ((b5 == 10 || b5 == 13 || ((b5 < 0 || b5 >= 32) && (127 > b5 || b5 >= 160))) && b5 != 65533) {
                    i6 += b5 < 65536 ? 1 : 2;
                    i5++;
                    while (true) {
                        i7 = i14;
                        if (i5 < length && (b4 = bArr[i5]) >= 0) {
                            i5++;
                            i14 = i7 + 1;
                            if (i7 == 64) {
                                break loop0;
                            }
                            if ((b4 == 10 || b4 == 13 || ((b4 < 0 || b4 >= 32) && (127 > b4 || b4 >= 160))) && b4 != 65533) {
                                i6 += b4 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i6 = -1;
                break;
            }
        }
        if (i6 == -1) {
            if (bArr.length <= 64) {
                return "[hex=" + d() + ']';
            }
            StringBuilder sb = new StringBuilder("[size=");
            sb.append(bArr.length);
            sb.append(" hex=");
            if (64 > bArr.length) {
                throw new IllegalArgumentException(B.j.l(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
            }
            sb.append((64 == bArr.length ? this : new C0837k(p067r2.k.D(bArr, 0, 64))).d());
            sb.append("…]");
            return sb.toString();
        }
        String strP = p();
        String strSubstring = strP.substring(0, i6);
        E2.l.d("substring(...)", strSubstring);
        String strQ0 = N2.v.q0(N2.v.q0(N2.v.q0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (i6 >= strP.length()) {
            return "[text=" + strQ0 + ']';
        }
        return "[size=" + bArr.length + " text=" + strQ0 + "…]";
    }
}
