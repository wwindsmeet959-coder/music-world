package K;

import C.C0031o;
import I0.C0091h;
import J.C0103d;
import J.C0134t;
import J.H0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p3.l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2333q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2335s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2337u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2339w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C[] f2332p = new C[16];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f2334r = new int[16];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object[] f2336t = new Object[16];

    public static final int c0(D d4, int i4) {
        d4.getClass();
        if (i4 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i4);
    }

    public final void d0() {
        this.f2333q = 0;
        this.f2335s = 0;
        p067r2.k.F(this.f2336t, 0, this.f2337u);
        this.f2337u = 0;
    }

    public final void e0(C0091h c0091h, H0 h4, C0134t c0134t) {
        D d4;
        int i4;
        if (g0()) {
            C0031o c0031o = new C0031o(this);
            do {
                d4 = (D) c0031o.f517e;
                C c4 = d4.f2332p[c0031o.f514b];
                E2.l.b(c4);
                c4.a(c0031o, c0091h, h4, c0134t);
                int i5 = c0031o.f514b;
                if (i5 >= d4.f2333q) {
                    break;
                }
                C c5 = d4.f2332p[i5];
                E2.l.b(c5);
                c0031o.f515c += c5.f2330a;
                c0031o.f516d += c5.f2331b;
                i4 = c0031o.f514b + 1;
                c0031o.f514b = i4;
            } while (i4 < d4.f2333q);
        }
        d0();
    }

    public final boolean f0() {
        return this.f2333q == 0;
    }

    public final boolean g0() {
        return this.f2333q != 0;
    }

    public final C h0() {
        C c4 = this.f2332p[this.f2333q - 1];
        E2.l.b(c4);
        return c4;
    }

    public final void i0(C c4) {
        int i4 = c4.f2330a;
        int i5 = c4.f2331b;
        if (i4 == 0 && i5 == 0) {
            j0(c4);
            return;
        }
        C0103d.X("Cannot push " + c4 + " without arguments because it expects " + i4 + " ints and " + i5 + " objects.");
        throw null;
    }

    public final void j0(C c4) {
        this.f2338v = 0;
        this.f2339w = 0;
        int i4 = this.f2333q;
        C[] cArr = this.f2332p;
        if (i4 == cArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(cArr, i4 + (i4 > 1024 ? 1024 : i4));
            E2.l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f2332p = (C[]) objArrCopyOf;
        }
        int i5 = this.f2335s + c4.f2330a;
        int[] iArr = this.f2334r;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = length + (length > 1024 ? 1024 : length);
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
            E2.l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f2334r = iArrCopyOf;
        }
        int i7 = this.f2337u;
        int i8 = c4.f2331b;
        int i9 = i7 + i8;
        Object[] objArr = this.f2336t;
        int length2 = objArr.length;
        if (i9 > length2) {
            int i10 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i10 >= i9) {
                i9 = i10;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i9);
            E2.l.d("copyOf(this, newSize)", objArrCopyOf2);
            this.f2336t = objArrCopyOf2;
        }
        C[] cArr2 = this.f2332p;
        int i11 = this.f2333q;
        this.f2333q = i11 + 1;
        cArr2[i11] = c4;
        this.f2335s += c4.f2330a;
        this.f2337u += i8;
    }
}
