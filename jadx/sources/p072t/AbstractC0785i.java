package p072t;

/* JADX INFO: renamed from: t.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0785i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f10859a = new g0(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f10860b = new g0(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0779c f10861c = new C0779c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0779c f10862d = new C0779c(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0780d f10863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0780d f10864f;

    static {
        new C0780d(0);
        f10863e = new C0780d(3);
        f10864f = new C0780d(2);
        new C0780d(1);
    }

    public static C0780d a() {
        return f10864f;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:11:0x002a */
    public static void b(int i4, int[] iArr, int[] iArr2, boolean z3) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float f4 = (i4 - i6) / 2;
        if (!z3) {
            int length = iArr.length;
            int i8 = 0;
            while (i5 < length) {
                int i9 = iArr[i5];
                iArr2[i8] = Math.round(f4);
                f4 += i9;
                i5++;
                i8++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i10 = iArr[length2];
            iArr2[length2] = Math.round(f4);
            f4 += i10;
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:8:0x0016 */
    public static void c(int[] iArr, int[] iArr2, boolean z3) {
        int i4 = 0;
        if (!z3) {
            int length = iArr.length;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length) {
                int i7 = iArr[i4];
                iArr2[i5] = i6;
                i6 += i7;
                i4++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i4;
            i4 += i8;
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:11:0x0021 */
    public static void d(int i4, int[] iArr, int[] iArr2, boolean z3) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        int i8 = i4 - i6;
        if (!z3) {
            int length = iArr.length;
            int i9 = 0;
            while (i5 < length) {
                int i10 = iArr[i5];
                iArr2[i9] = i8;
                i8 += i10;
                i5++;
                i9++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i11 = iArr[length2];
            iArr2[length2] = i8;
            i8 += i11;
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:15:0x0034 */
    public static void e(int i4, int[] iArr, int[] iArr2, boolean z3) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float length = iArr.length == 0 ? 0.0f : (i4 - i6) / iArr.length;
        float f4 = length / 2;
        if (!z3) {
            int length2 = iArr.length;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                iArr2[i8] = Math.round(f4);
                f4 += i9 + length;
                i5++;
                i8++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i10 = iArr[length3];
            iArr2[length3] = Math.round(f4);
            f4 += i10 + length;
        }
    }

    public static void f(int i4, int[] iArr, int[] iArr2, boolean z3) {
        if (iArr.length == 0) {
            return;
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float fMax = (i4 - i6) / Math.max(iArr.length - 1, 1);
        float f4 = (z3 && iArr.length == 1) ? fMax : 0.0f;
        if (z3) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i8 = iArr[length];
                iArr2[length] = Math.round(f4);
                f4 += i8 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        while (i5 < length2) {
            int i10 = iArr[i5];
            iArr2[i9] = Math.round(f4);
            f4 += i10 + fMax;
            i5++;
            i9++;
        }
    }

    public static void g(int i4, int[] iArr, int[] iArr2, boolean z3) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 : iArr) {
            i6 += i7;
        }
        float length = (i4 - i6) / (iArr.length + 1);
        if (z3) {
            float f4 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i8 = iArr[length2];
                iArr2[length2] = Math.round(f4);
                f4 += i8 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f5 = length;
        int i9 = 0;
        while (i5 < length3) {
            int i10 = iArr[i5];
            iArr2[i9] = Math.round(f5);
            f5 += i10 + length;
            i5++;
            i9++;
        }
    }

    public static C0782f h(float f4) {
        return new C0782f(f4, C0784h.f10853e);
    }
}
