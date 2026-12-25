package p067r2;

import E2.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import p013d1.S;
import p016e1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends S {
    public static void A(char[] cArr, char[] cArr2, int i4, int i5, int i6) {
        l.e("<this>", cArr);
        l.e("destination", cArr2);
        System.arraycopy(cArr, i5, cArr2, i4, i6 - i5);
    }

    public static /* synthetic */ void B(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = iArr.length;
        }
        x(i4, 0, i5, iArr, iArr2);
    }

    public static /* synthetic */ void C(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        y(0, i4, i5, objArr, objArr2);
    }

    public static byte[] D(byte[] bArr, int i4, int i5) {
        l.e("<this>", bArr);
        S.g(i5, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
        l.d("copyOfRange(...)", bArrCopyOfRange);
        return bArrCopyOfRange;
    }

    public static Object[] E(Object[] objArr, int i4, int i5) {
        l.e("<this>", objArr);
        S.g(i5, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i4, i5);
        l.d("copyOfRange(...)", objArrCopyOfRange);
        return objArrCopyOfRange;
    }

    public static void F(Object[] objArr, int i4, int i5) {
        l.e("<this>", objArr);
        Arrays.fill(objArr, i4, i5, (Object) null);
    }

    public static void G(long[] jArr) {
        int length = jArr.length;
        l.e("<this>", jArr);
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static int I(Object[] objArr, Object obj) {
        l.e("<this>", objArr);
        int i4 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i4 < length) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i4 < length2) {
            if (obj.equals(objArr[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public static char J(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static List K(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new i(objArr, false)) : f.l(objArr[0]);
        }
        return t.f10570d;
    }

    public static List u(Object[] objArr) {
        l.e("<this>", objArr);
        List listAsList = Arrays.asList(objArr);
        l.d("asList(...)", listAsList);
        return listAsList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static boolean v(long[] jArr, long j4) {
        int length = jArr.length;
        int i4 = 0;
        while (i4 < length) {
            if (j4 == jArr[i4]) {
                if (i4 >= 0) {
                    return true;
                }
                return false;
            }
            i4++;
        }
        i4 = -1;
        if (i4 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean w(Object[] objArr, Object obj) {
        l.e("<this>", objArr);
        return I(objArr, obj) >= 0;
    }

    public static void x(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        l.e("<this>", iArr);
        l.e("destination", iArr2);
        System.arraycopy(iArr, i5, iArr2, i4, i6 - i5);
    }

    public static void y(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        l.e("<this>", objArr);
        l.e("destination", objArr2);
        System.arraycopy(objArr, i5, objArr2, i4, i6 - i5);
    }

    public static void z(byte[] bArr, int i4, int i5, byte[] bArr2, int i6) {
        l.e("<this>", bArr);
        l.e("destination", bArr2);
        System.arraycopy(bArr, i5, bArr2, i4, i6 - i5);
    }
}
