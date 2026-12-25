package v3;

import E2.l;
import java.io.EOFException;
import u3.C0834h;
import u3.E;
import u3.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f12127a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(N2.a.f2613a);
        l.d("getBytes(...)", bytes);
        f12127a = bytes;
    }

    public static final String a(C0834h c0834h, long j4) throws EOFException {
        l.e("<this>", c0834h);
        if (j4 > 0) {
            long j5 = j4 - 1;
            if (c0834h.i(j5) == 13) {
                String strR = c0834h.R(j5, N2.a.f2613a);
                c0834h.S(2L);
                return strR;
            }
        }
        String strR2 = c0834h.R(j4, N2.a.f2613a);
        c0834h.S(1L);
        return strR2;
    }

    public static final int b(C0834h c0834h, y yVar, boolean z3) {
        int i4;
        int i5;
        E e4;
        byte[] bArr;
        int i6;
        l.e("<this>", c0834h);
        l.e("options", yVar);
        E e5 = c0834h.f11488d;
        int i7 = -2;
        if (e5 == null) {
            return z3 ? -2 : -1;
        }
        int i8 = e5.f11451b;
        int i9 = e5.f11452c;
        byte[] bArr2 = e5.f11450a;
        E e6 = e5;
        int i10 = -1;
        int i11 = 0;
        loop0: while (true) {
            int i12 = i11 + 1;
            int[] iArr = yVar.f11528e;
            int i13 = iArr[i11];
            int i14 = i11 + 2;
            int i15 = iArr[i12];
            if (i15 != -1) {
                i10 = i15;
            }
            if (e6 == null) {
                break;
            }
            if (i13 >= 0) {
                int i16 = i8 + 1;
                int i17 = bArr2[i8] & 255;
                int i18 = i14 + i13;
                while (i14 != i18) {
                    if (i17 == iArr[i14]) {
                        i4 = iArr[i14 + i13];
                        if (i16 == i9) {
                            e6 = e6.f11455f;
                            l.b(e6);
                            i5 = e6.f11451b;
                            i9 = e6.f11452c;
                            bArr2 = e6.f11450a;
                            if (e6 == e5) {
                                e6 = null;
                            }
                        } else {
                            i5 = i16;
                        }
                    } else {
                        i14++;
                    }
                }
                return i10;
            }
            int i19 = (i13 * (-1)) + i14;
            while (true) {
                int i20 = i8 + 1;
                int i21 = i14 + 1;
                if ((bArr2[i8] & 255) != iArr[i14]) {
                    return i10;
                }
                boolean z4 = i21 == i19;
                if (i20 == i9) {
                    l.b(e6);
                    E e7 = e6.f11455f;
                    l.b(e7);
                    i6 = e7.f11451b;
                    int i22 = e7.f11452c;
                    bArr = e7.f11450a;
                    if (e7 != e5) {
                        e4 = e7;
                        i9 = i22;
                    } else {
                        if (!z4) {
                            break loop0;
                        }
                        i9 = i22;
                        e4 = null;
                    }
                } else {
                    e4 = e6;
                    bArr = bArr2;
                    i6 = i20;
                }
                if (z4) {
                    i4 = iArr[i21];
                    i5 = i6;
                    bArr2 = bArr;
                    e6 = e4;
                    break;
                }
                i8 = i6;
                bArr2 = bArr;
                e6 = e4;
                i14 = i21;
            }
            if (i4 >= 0) {
                return i4;
            }
            i11 = -i4;
            i8 = i5;
            i7 = -2;
        }
        return z3 ? i7 : i10;
    }
}
