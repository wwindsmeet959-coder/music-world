package J;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f1884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f1886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f1887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f1888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p041l.s f1889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final O f1899p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final O f1900q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final O f1901r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p041l.s f1902s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1903t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1904u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1905v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1906w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public A.G f1907x;

    public H0(F0 f4) {
        this.f1884a = f4;
        int[] iArr = f4.f1866d;
        this.f1885b = iArr;
        Object[] objArr = f4.f1868f;
        this.f1886c = objArr;
        this.f1887d = f4.f1873k;
        this.f1888e = f4.f1874l;
        this.f1889f = f4.f1875m;
        int i4 = f4.f1867e;
        this.f1890g = i4;
        this.f1891h = (iArr.length / 5) - i4;
        int i5 = f4.f1869g;
        this.f1894k = i5;
        this.f1895l = objArr.length - i5;
        this.f1896m = i4;
        this.f1899p = new O();
        this.f1900q = new O();
        this.f1901r = new O();
        this.f1904u = i4;
        this.f1905v = -1;
    }

    public static int h(int i4, int i5, int i6, int i7) {
        return i4 > i5 ? -(((i7 - i6) - i4) + 1) : i4;
    }

    public final boolean A() {
        if (this.f1897n != 0) {
            C0103d.y("Cannot remove group while inserting");
            throw null;
        }
        int i4 = this.f1903t;
        int i5 = this.f1892i;
        int iF = f(this.f1885b, p(i4));
        int iP = p(this.f1903t);
        int iM = C0103d.m(this.f1885b, iP) + this.f1903t;
        this.f1903t = iM;
        this.f1892i = f(this.f1885b, p(iM));
        int iR = C0103d.p(this.f1885b, iP) ? 1 : C0103d.r(this.f1885b, iP);
        G(this.f1905v);
        A.G g4 = this.f1907x;
        if (g4 != null) {
            while (true) {
                List list = (List) g4.f30e;
                if (list.isEmpty() || ((Number) p067r2.l.H(list)).intValue() < i4) {
                    break;
                }
                g4.A();
            }
        }
        boolean zB = B(i4, this.f1903t - i4);
        C(iF, this.f1892i - iF, i4 - 1);
        this.f1903t = i4;
        this.f1892i = i5;
        this.f1898o -= iR;
        return zB;
    }

    public final boolean B(int i4, int i5) {
        boolean z3 = false;
        if (i5 > 0) {
            ArrayList arrayList = this.f1887d;
            u(i4);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f1888e;
                int i6 = i4 + i5;
                int iQ = C0103d.q(this.f1887d, i6, m() - this.f1891h);
                if (iQ >= this.f1887d.size()) {
                    iQ--;
                }
                int i7 = iQ + 1;
                int i8 = 0;
                while (iQ >= 0) {
                    C0101c c0101c = (C0101c) this.f1887d.get(iQ);
                    int iC = c(c0101c);
                    if (iC < i4) {
                        break;
                    }
                    if (iC < i6) {
                        c0101c.f1989a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i8 == 0) {
                            i8 = iQ + 1;
                        }
                        i7 = iQ;
                    }
                    iQ--;
                }
                z3 = i7 < i8;
                if (z3) {
                    this.f1887d.subList(i7, i8).clear();
                }
            }
            this.f1890g = i4;
            this.f1891h += i5;
            int i9 = this.f1896m;
            if (i9 > i4) {
                this.f1896m = Math.max(i4, i9 - i5);
            }
            int i10 = this.f1904u;
            if (i10 >= this.f1890g) {
                this.f1904u = i10 - i5;
            }
            int i11 = this.f1905v;
            if (i11 >= 0 && C0103d.k(this.f1885b, p(i11))) {
                L(i11);
            }
        }
        return z3;
    }

    public final void C(int i4, int i5, int i6) {
        if (i5 > 0) {
            int i7 = this.f1895l;
            int i8 = i4 + i5;
            v(i8, i6);
            this.f1894k = i4;
            this.f1895l = i7 + i5;
            p067r2.k.F(this.f1886c, i4, i8);
            int i9 = this.f1893j;
            if (i9 >= i4) {
                this.f1893j = i9 - i5;
            }
        }
    }

    public final void D() {
        int i4 = this.f1904u;
        this.f1903t = i4;
        this.f1892i = f(this.f1885b, p(i4));
    }

    public final int E(int[] iArr, int i4) {
        if (i4 >= m()) {
            return this.f1886c.length - this.f1895l;
        }
        int iU = C0103d.u(iArr, i4);
        return iU < 0 ? (this.f1886c.length - this.f1895l) + iU + 1 : iU;
    }

    public final int F(int i4, int i5) {
        int iE = E(this.f1885b, p(i4));
        int i6 = iE + i5;
        if (i6 >= iE && i6 < f(this.f1885b, p(i4 + 1))) {
            return i6;
        }
        C0103d.y("Write to an invalid slot index " + i5 + " for group " + i4);
        throw null;
    }

    public final N G(int i4) {
        C0101c c0101cJ;
        HashMap map = this.f1888e;
        if (map == null || (c0101cJ = J(i4)) == null) {
            return null;
        }
        return (N) map.get(c0101cJ);
    }

    public final void H() {
        if (this.f1897n != 0) {
            C0103d.y("Key must be supplied when inserting");
            throw null;
        }
        W w3 = C0119l.f2024a;
        I(0, w3, w3, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i4, Object obj, Object obj2, boolean z3) {
        int i5;
        int i6 = this.f1905v;
        Object[] objArr = this.f1897n > 0;
        this.f1901r.b(this.f1898o);
        W w3 = C0119l.f2024a;
        if (objArr == true) {
            int i7 = this.f1903t;
            int iF = f(this.f1885b, p(i7));
            r(1);
            this.f1892i = iF;
            this.f1893j = iF;
            int iP = p(i7);
            int i8 = obj != w3 ? 1 : 0;
            int i9 = (z3 || obj2 == w3) ? 0 : 1;
            int iH = h(iF, this.f1894k, this.f1895l, this.f1886c.length);
            if (iH >= 0 && this.f1896m < i7) {
                iH = -(((this.f1886c.length - this.f1895l) - iH) + 1);
            }
            int[] iArr = this.f1885b;
            int i10 = this.f1905v;
            int i11 = z3 ? 1073741824 : 0;
            int i12 = i8 != 0 ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 0;
            int i13 = i9 != 0 ? 268435456 : 0;
            int i14 = iP * 5;
            iArr[i14] = i4;
            iArr[i14 + 1] = i11 | i12 | i13;
            iArr[i14 + 2] = i10;
            iArr[i14 + 3] = 0;
            iArr[i14 + 4] = iH;
            int i15 = (z3 ? 1 : 0) + i8 + i9;
            if (i15 > 0) {
                s(i15, i7);
                Object[] objArr2 = this.f1886c;
                int i16 = this.f1892i;
                if (z3) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                if (i8 != 0) {
                    objArr2[i16] = obj;
                    i16++;
                }
                if (i9 != 0) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                this.f1892i = i16;
            }
            this.f1898o = 0;
            i5 = i7 + 1;
            this.f1905v = i7;
            this.f1903t = i5;
            if (i6 >= 0) {
                G(i6);
            }
        } else {
            this.f1899p.b(i6);
            this.f1900q.b((m() - this.f1891h) - this.f1904u);
            int i17 = this.f1903t;
            int iP2 = p(i17);
            if (!E2.l.a(obj2, w3)) {
                if (z3) {
                    M(this.f1903t, obj2);
                } else {
                    K(obj2);
                }
            }
            this.f1892i = E(this.f1885b, iP2);
            this.f1893j = f(this.f1885b, p(this.f1903t + 1));
            this.f1898o = C0103d.r(this.f1885b, iP2);
            this.f1905v = i17;
            this.f1903t = i17 + 1;
            i5 = i17 + this.f1885b[(iP2 * 5) + 3];
        }
        this.f1904u = i5;
    }

    public final C0101c J(int i4) {
        ArrayList arrayList;
        int iU;
        if (i4 < 0 || i4 >= n() || (iU = C0103d.U((arrayList = this.f1887d), i4, n())) < 0) {
            return null;
        }
        return (C0101c) arrayList.get(iU);
    }

    public final void K(Object obj) {
        int iP = p(this.f1903t);
        if (!C0103d.n(this.f1885b, iP)) {
            C0103d.y("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f1886c;
        int[] iArr = this.f1885b;
        objArr[g(C0103d.A(iArr[(iP * 5) + 1] >> 29) + f(iArr, iP))] = obj;
    }

    public final void L(int i4) {
        if (i4 >= 0) {
            A.G g4 = this.f1907x;
            if (g4 == null) {
                g4 = new A.G(6);
                this.f1907x = g4;
            }
            g4.c(i4);
        }
    }

    public final void M(int i4, Object obj) {
        int iP = p(i4);
        int[] iArr = this.f1885b;
        if (iP < iArr.length && C0103d.p(iArr, iP)) {
            this.f1886c[g(f(this.f1885b, iP))] = obj;
            return;
        }
        C0103d.y("Updating the node of a group at " + i4 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i4) {
        boolean z3 = false;
        if (!(i4 >= 0)) {
            C0103d.y("Cannot seek backwards");
            throw null;
        }
        if (!(this.f1897n <= 0)) {
            C0103d.Y("Cannot call seek() while inserting");
            throw null;
        }
        if (i4 == 0) {
            return;
        }
        int i5 = this.f1903t + i4;
        if (i5 >= this.f1905v && i5 <= this.f1904u) {
            z3 = true;
        }
        if (z3) {
            this.f1903t = i5;
            int iF = f(this.f1885b, p(i5));
            this.f1892i = iF;
            this.f1893j = iF;
            return;
        }
        C0103d.y("Cannot seek outside the current group (" + this.f1905v + '-' + this.f1904u + ')');
        throw null;
    }

    public final C0101c b(int i4) {
        ArrayList arrayList = this.f1887d;
        int iU = C0103d.U(arrayList, i4, n());
        if (iU >= 0) {
            return (C0101c) arrayList.get(iU);
        }
        if (i4 > this.f1890g) {
            i4 = -(n() - i4);
        }
        C0101c c0101c = new C0101c(i4);
        arrayList.add(-(iU + 1), c0101c);
        return c0101c;
    }

    public final int c(C0101c c0101c) {
        int i4 = c0101c.f1989a;
        return i4 < 0 ? i4 + n() : i4;
    }

    public final void d() {
        int i4 = this.f1897n;
        this.f1897n = i4 + 1;
        if (i4 == 0) {
            this.f1900q.b((m() - this.f1891h) - this.f1904u);
        }
    }

    public final void e(boolean z3) {
        this.f1906w = true;
        if (z3 && this.f1899p.f1925b == 0) {
            u(n());
            v(this.f1886c.length - this.f1895l, this.f1890g);
            int i4 = this.f1894k;
            p067r2.k.F(this.f1886c, i4, this.f1895l + i4);
            z();
        }
        int[] iArr = this.f1885b;
        int i5 = this.f1890g;
        Object[] objArr = this.f1886c;
        int i6 = this.f1894k;
        ArrayList arrayList = this.f1887d;
        HashMap map = this.f1888e;
        p041l.s sVar = this.f1889f;
        F0 f4 = this.f1884a;
        f4.getClass();
        if (!f4.f1871i) {
            C0103d.X("Unexpected writer close()");
            throw null;
        }
        f4.f1871i = false;
        f4.f1866d = iArr;
        f4.f1867e = i5;
        f4.f1868f = objArr;
        f4.f1869g = i6;
        f4.f1873k = arrayList;
        f4.f1874l = map;
        f4.f1875m = sVar;
    }

    public final int f(int[] iArr, int i4) {
        if (i4 >= m()) {
            return this.f1886c.length - this.f1895l;
        }
        int iL = C0103d.l(iArr, i4);
        return iL < 0 ? (this.f1886c.length - this.f1895l) + iL + 1 : iL;
    }

    public final int g(int i4) {
        return i4 < this.f1894k ? i4 : i4 + this.f1895l;
    }

    public final void i() {
        p041l.y yVar;
        boolean z3 = this.f1897n > 0;
        int i4 = this.f1903t;
        int i5 = this.f1904u;
        int i6 = this.f1905v;
        int iP = p(i6);
        int i7 = this.f1898o;
        int i8 = i4 - i6;
        boolean zP = C0103d.p(this.f1885b, iP);
        O o4 = this.f1901r;
        if (z3) {
            p041l.s sVar = this.f1902s;
            if (sVar != null && (yVar = (p041l.y) sVar.f(i6)) != null) {
                Object[] objArr = yVar.f8812a;
                int i9 = yVar.f8813b;
                for (int i10 = 0; i10 < i9; i10++) {
                    y(objArr[i10]);
                }
            }
            C0103d.v(iP, i8, this.f1885b);
            C0103d.w(iP, i7, this.f1885b);
            int iA = o4.a();
            if (zP) {
                i7 = 1;
            }
            this.f1898o = iA + i7;
            int iX = x(this.f1885b, i6);
            this.f1905v = iX;
            int iN = iX < 0 ? n() : p(iX + 1);
            int iF = iN >= 0 ? f(this.f1885b, iN) : 0;
            this.f1892i = iF;
            this.f1893j = iF;
            return;
        }
        if (i4 != i5) {
            C0103d.y("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f1885b;
        int i11 = iArr[(iP * 5) + 3];
        int iR = C0103d.r(iArr, iP);
        C0103d.v(iP, i8, this.f1885b);
        C0103d.w(iP, i7, this.f1885b);
        int iA2 = this.f1899p.a();
        this.f1904u = (m() - this.f1891h) - this.f1900q.a();
        this.f1905v = iA2;
        int iX2 = x(this.f1885b, i6);
        int iA3 = o4.a();
        this.f1898o = iA3;
        if (iX2 == iA2) {
            this.f1898o = iA3 + (zP ? 0 : i7 - iR);
            return;
        }
        int i12 = i8 - i11;
        int i13 = zP ? 0 : i7 - iR;
        if (i12 != 0 || i13 != 0) {
            while (iX2 != 0 && iX2 != iA2 && (i13 != 0 || i12 != 0)) {
                int iP2 = p(iX2);
                if (i12 != 0) {
                    int[] iArr2 = this.f1885b;
                    C0103d.v(iP2, iArr2[(iP2 * 5) + 3] + i12, iArr2);
                }
                if (i13 != 0) {
                    int[] iArr3 = this.f1885b;
                    C0103d.w(iP2, C0103d.r(iArr3, iP2) + i13, iArr3);
                }
                if (C0103d.p(this.f1885b, iP2)) {
                    i13 = 0;
                }
                iX2 = x(this.f1885b, iX2);
            }
        }
        this.f1898o += i13;
    }

    public final void j() {
        int i4 = this.f1897n;
        if (!(i4 > 0)) {
            C0103d.Y("Unbalanced begin/end insert");
            throw null;
        }
        int i5 = i4 - 1;
        this.f1897n = i5;
        if (i5 == 0) {
            if (this.f1901r.f1925b == this.f1899p.f1925b) {
                this.f1904u = (m() - this.f1891h) - this.f1900q.a();
            } else {
                C0103d.y("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i4) {
        boolean z3 = false;
        if (!(this.f1897n <= 0)) {
            C0103d.y("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i5 = this.f1905v;
        if (i5 != i4) {
            if (i4 >= i5 && i4 < this.f1904u) {
                z3 = true;
            }
            if (!z3) {
                C0103d.y("Started group at " + i4 + " must be a subgroup of the group at " + i5);
                throw null;
            }
            int i6 = this.f1903t;
            int i7 = this.f1892i;
            int i8 = this.f1893j;
            this.f1903t = i4;
            H();
            this.f1903t = i6;
            this.f1892i = i7;
            this.f1893j = i8;
        }
    }

    public final void l(int i4, int i5, int i6) {
        if (i4 >= this.f1890g) {
            i4 = -((n() - i4) + 2);
        }
        while (i6 < i5) {
            this.f1885b[(p(i6) * 5) + 2] = i4;
            int i7 = this.f1885b[(p(i6) * 5) + 3] + i6;
            l(i6, i7, i6 + 1);
            i6 = i7;
        }
    }

    public final int m() {
        return this.f1885b.length / 5;
    }

    public final int n() {
        return m() - this.f1891h;
    }

    public final int o() {
        return this.f1886c.length - this.f1895l;
    }

    public final int p(int i4) {
        return i4 < this.f1890g ? i4 : i4 + this.f1891h;
    }

    public final int q(int i4) {
        return C0103d.m(this.f1885b, p(i4));
    }

    public final void r(int i4) {
        if (i4 > 0) {
            int i5 = this.f1903t;
            u(i5);
            int i6 = this.f1890g;
            int i7 = this.f1891h;
            int[] iArr = this.f1885b;
            int length = iArr.length / 5;
            int i8 = length - i7;
            if (i7 < i4) {
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                int[] iArr2 = new int[iMax * 5];
                int i9 = iMax - i8;
                p067r2.k.x(0, 0, i6 * 5, iArr, iArr2);
                p067r2.k.x((i6 + i9) * 5, (i7 + i6) * 5, length * 5, iArr, iArr2);
                this.f1885b = iArr2;
                i7 = i9;
            }
            int i10 = this.f1904u;
            if (i10 >= i6) {
                this.f1904u = i10 + i4;
            }
            int i11 = i6 + i4;
            this.f1890g = i11;
            this.f1891h = i7 - i4;
            int iH = h(i8 > 0 ? f(this.f1885b, p(i5 + i4)) : 0, this.f1896m >= i6 ? this.f1894k : 0, this.f1895l, this.f1886c.length);
            for (int i12 = i6; i12 < i11; i12++) {
                this.f1885b[(i12 * 5) + 4] = iH;
            }
            int i13 = this.f1896m;
            if (i13 >= i6) {
                this.f1896m = i13 + i4;
            }
        }
    }

    public final void s(int i4, int i5) {
        if (i4 > 0) {
            v(this.f1892i, i5);
            int i6 = this.f1894k;
            int i7 = this.f1895l;
            if (i7 < i4) {
                Object[] objArr = this.f1886c;
                int length = objArr.length;
                int i8 = length - i7;
                int iMax = Math.max(Math.max(length * 2, i8 + i4), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i9 = 0; i9 < iMax; i9++) {
                    objArr2[i9] = null;
                }
                int i10 = iMax - i8;
                p067r2.k.y(0, 0, i6, objArr, objArr2);
                p067r2.k.y(i6 + i10, i7 + i6, length, objArr, objArr2);
                this.f1886c = objArr2;
                i7 = i10;
            }
            int i11 = this.f1893j;
            if (i11 >= i6) {
                this.f1893j = i11 + i4;
            }
            this.f1894k = i6 + i4;
            this.f1895l = i7 - i4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void t(F0 f4, int i4) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z3 = false;
        C0103d.T(this.f1897n > 0);
        if (i4 == 0 && this.f1903t == 0 && this.f1884a.f1867e == 0) {
            int[] iArr = f4.f1866d;
            int i5 = iArr[(i4 * 5) + 3];
            int i6 = f4.f1867e;
            if (i5 == i6) {
                int[] iArr2 = this.f1885b;
                Object[] objArr3 = this.f1886c;
                ArrayList arrayList = this.f1887d;
                HashMap map = this.f1888e;
                p041l.s sVar = this.f1889f;
                Object[] objArr4 = f4.f1868f;
                int i7 = f4.f1869g;
                HashMap map2 = f4.f1874l;
                p041l.s sVar2 = f4.f1875m;
                this.f1885b = iArr;
                this.f1886c = objArr4;
                this.f1887d = f4.f1873k;
                this.f1890g = i6;
                this.f1891h = (iArr.length / 5) - i6;
                this.f1894k = i7;
                this.f1895l = objArr4.length - i7;
                this.f1896m = i6;
                this.f1888e = map2;
                this.f1889f = sVar2;
                f4.f1866d = iArr2;
                f4.f1867e = objArr2 == true ? 1 : 0;
                f4.f1868f = objArr3;
                f4.f1869g = objArr == true ? 1 : 0;
                f4.f1873k = arrayList;
                f4.f1874l = map;
                f4.f1875m = sVar;
                return;
            }
        }
        H0 h0I = f4.i();
        try {
            C0103d.K(h0I, i4, this, true, true, false);
        } finally {
            h0I.e(z3);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f1903t + " end=" + this.f1904u + " size = " + n() + " gap=" + this.f1890g + '-' + (this.f1890g + this.f1891h) + ')';
    }

    public final void u(int i4) {
        C0101c c0101c;
        int i5;
        C0101c c0101c2;
        int i6;
        int i7;
        int i8 = this.f1891h;
        int i9 = this.f1890g;
        if (i9 != i4) {
            if (!this.f1887d.isEmpty()) {
                int iM = m() - this.f1891h;
                if (i9 < i4) {
                    for (int iQ = C0103d.q(this.f1887d, i9, iM); iQ < this.f1887d.size() && (i6 = (c0101c2 = (C0101c) this.f1887d.get(iQ)).f1989a) < 0 && (i7 = i6 + iM) < i4; iQ++) {
                        c0101c2.f1989a = i7;
                    }
                } else {
                    for (int iQ2 = C0103d.q(this.f1887d, i4, iM); iQ2 < this.f1887d.size() && (i5 = (c0101c = (C0101c) this.f1887d.get(iQ2)).f1989a) >= 0; iQ2++) {
                        c0101c.f1989a = -(iM - i5);
                    }
                }
            }
            if (i8 > 0) {
                int[] iArr = this.f1885b;
                int i10 = i4 * 5;
                int i11 = i8 * 5;
                int i12 = i9 * 5;
                if (i4 < i9) {
                    p067r2.k.x(i11 + i10, i10, i12, iArr, iArr);
                } else {
                    p067r2.k.x(i12, i12 + i11, i10 + i11, iArr, iArr);
                }
            }
            if (i4 < i9) {
                i9 = i4 + i8;
            }
            int iM2 = m();
            C0103d.T(i9 < iM2);
            while (i9 < iM2) {
                int i13 = (i9 * 5) + 2;
                int i14 = this.f1885b[i13];
                int iN = i14 > -2 ? i14 : (n() + i14) - (-2);
                if (iN >= i4) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != i14) {
                    this.f1885b[i13] = iN;
                }
                i9++;
                if (i9 == i4) {
                    i9 += i8;
                }
            }
        }
        this.f1890g = i4;
    }

    public final void v(int i4, int i5) {
        int i6 = this.f1895l;
        int i7 = this.f1894k;
        int i8 = this.f1896m;
        if (i7 != i4) {
            Object[] objArr = this.f1886c;
            if (i4 < i7) {
                p067r2.k.y(i4 + i6, i4, i7, objArr, objArr);
            } else {
                p067r2.k.y(i7, i7 + i6, i4 + i6, objArr, objArr);
            }
        }
        int iMin = Math.min(i5 + 1, n());
        if (i8 != iMin) {
            int length = this.f1886c.length - i6;
            if (iMin < i8) {
                int iP = p(iMin);
                int iP2 = p(i8);
                int i9 = this.f1890g;
                while (iP < iP2) {
                    int[] iArr = this.f1885b;
                    int i10 = (iP * 5) + 4;
                    int i11 = iArr[i10];
                    if (i11 < 0) {
                        C0103d.y("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i10] = -((length - i11) + 1);
                    iP++;
                    if (iP == i9) {
                        iP += this.f1891h;
                    }
                }
            } else {
                int iP3 = p(i8);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.f1885b;
                    int i12 = (iP3 * 5) + 4;
                    int i13 = iArr2[i12];
                    if (i13 >= 0) {
                        C0103d.y("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i12] = i13 + length + 1;
                    iP3++;
                    if (iP3 == this.f1890g) {
                        iP3 += this.f1891h;
                    }
                }
            }
            this.f1896m = iMin;
        }
        this.f1894k = i4;
    }

    public final Object w(int i4) {
        int iP = p(i4);
        if (C0103d.p(this.f1885b, iP)) {
            return this.f1886c[g(f(this.f1885b, iP))];
        }
        return null;
    }

    public final int x(int[] iArr, int i4) {
        int iS = C0103d.s(iArr, p(i4));
        return iS > -2 ? iS : n() + iS + 2;
    }

    public final Object y(Object obj) {
        if (this.f1897n > 0) {
            s(1, this.f1905v);
        }
        Object[] objArr = this.f1886c;
        int i4 = this.f1892i;
        this.f1892i = i4 + 1;
        Object obj2 = objArr[g(i4)];
        int i5 = this.f1892i;
        if (i5 <= this.f1893j) {
            this.f1886c[g(i5 - 1)] = obj;
            return obj2;
        }
        C0103d.y("Writing to an invalid slot");
        throw null;
    }

    public final void z() {
        boolean z3;
        A.G g4 = this.f1907x;
        if (g4 != null) {
            while (!((List) g4.f30e).isEmpty()) {
                int iA = g4.A();
                int iP = p(iA);
                int iQ = iA + 1;
                int iQ2 = q(iA) + iA;
                while (true) {
                    if (iQ >= iQ2) {
                        z3 = false;
                        break;
                    } else {
                        if ((this.f1885b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z3 = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (C0103d.k(this.f1885b, iP) != z3) {
                    int[] iArr = this.f1885b;
                    int i4 = (iP * 5) + 1;
                    if (z3) {
                        iArr[i4] = iArr[i4] | androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        iArr[i4] = iArr[i4] & (-67108865);
                    }
                    int iX = x(iArr, iA);
                    if (iX >= 0) {
                        g4.c(iX);
                    }
                }
            }
        }
    }
}
