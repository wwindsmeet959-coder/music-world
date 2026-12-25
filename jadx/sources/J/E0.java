package J;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f1847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f1850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O f1856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1860n;

    public E0(F0 f4) {
        this.f1847a = f4;
        this.f1848b = f4.f1866d;
        int i4 = f4.f1867e;
        this.f1849c = i4;
        this.f1850d = f4.f1868f;
        this.f1851e = f4.f1869g;
        this.f1854h = i4;
        this.f1855i = -1;
        this.f1856j = new O();
    }

    public final C0101c a(int i4) {
        ArrayList arrayList = this.f1847a.f1873k;
        int iU = C0103d.U(arrayList, i4, this.f1849c);
        if (iU >= 0) {
            return (C0101c) arrayList.get(iU);
        }
        C0101c c0101c = new C0101c(i4);
        arrayList.add(-(iU + 1), c0101c);
        return c0101c;
    }

    public final Object b(int[] iArr, int i4) {
        int iA;
        if (!C0103d.n(iArr, i4)) {
            return C0119l.f2024a;
        }
        int i5 = i4 * 5;
        if (i5 >= iArr.length) {
            iA = iArr.length;
        } else {
            iA = C0103d.A(iArr[i5 + 1] >> 29) + iArr[i5 + 4];
        }
        return this.f1850d[iA];
    }

    public final void c() {
        int i4;
        this.f1852f = true;
        F0 f4 = this.f1847a;
        f4.getClass();
        if (this.f1847a != f4 || (i4 = f4.f1870h) <= 0) {
            C0103d.y("Unexpected reader close()");
            throw null;
        }
        f4.f1870h = i4 - 1;
    }

    public final void d() {
        if (this.f1857k == 0) {
            if (!(this.f1853g == this.f1854h)) {
                C0103d.y("endGroup() not called at the end of a group");
                throw null;
            }
            int i4 = this.f1855i;
            int[] iArr = this.f1848b;
            int iS = C0103d.s(iArr, i4);
            this.f1855i = iS;
            int i5 = this.f1849c;
            this.f1854h = iS < 0 ? i5 : C0103d.m(iArr, iS) + iS;
            int iA = this.f1856j.a();
            if (iA < 0) {
                this.f1858l = 0;
                this.f1859m = 0;
            } else {
                this.f1858l = iA;
                this.f1859m = iS >= i5 - 1 ? this.f1851e : C0103d.l(iArr, iS + 1);
            }
        }
    }

    public final Object e() {
        int i4 = this.f1853g;
        if (i4 < this.f1854h) {
            return b(this.f1848b, i4);
        }
        return 0;
    }

    public final int f() {
        int i4 = this.f1853g;
        if (i4 >= this.f1854h) {
            return 0;
        }
        return this.f1848b[i4 * 5];
    }

    public final Object g(int i4, int i5) {
        int[] iArr = this.f1848b;
        int iU = C0103d.u(iArr, i4);
        int i6 = i4 + 1;
        int i7 = iU + i5;
        return i7 < (i6 < this.f1849c ? iArr[(i6 * 5) + 4] : this.f1851e) ? this.f1850d[i7] : C0119l.f2024a;
    }

    public final Object h() {
        int i4;
        if (this.f1857k > 0 || (i4 = this.f1858l) >= this.f1859m) {
            this.f1860n = false;
            return C0119l.f2024a;
        }
        this.f1860n = true;
        this.f1858l = i4 + 1;
        return this.f1850d[i4];
    }

    public final Object i(int i4) {
        int[] iArr = this.f1848b;
        if (!C0103d.p(iArr, i4)) {
            return null;
        }
        if (!C0103d.p(iArr, i4)) {
            return C0119l.f2024a;
        }
        return this.f1850d[iArr[(i4 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i4) {
        if (!C0103d.o(iArr, i4)) {
            return null;
        }
        int i5 = i4 * 5;
        return this.f1850d[C0103d.A(iArr[i5 + 1] >> 30) + iArr[i5 + 4]];
    }

    public final void k(int i4) {
        if (!(this.f1857k == 0)) {
            C0103d.y("Cannot reposition while in an empty region");
            throw null;
        }
        this.f1853g = i4;
        int[] iArr = this.f1848b;
        int i5 = this.f1849c;
        int iS = i4 < i5 ? C0103d.s(iArr, i4) : -1;
        this.f1855i = iS;
        if (iS < 0) {
            this.f1854h = i5;
        } else {
            this.f1854h = C0103d.m(iArr, iS) + iS;
        }
        this.f1858l = 0;
        this.f1859m = 0;
    }

    public final int l() {
        if (!(this.f1857k == 0)) {
            C0103d.y("Cannot skip while in an empty region");
            throw null;
        }
        int i4 = this.f1853g;
        int[] iArr = this.f1848b;
        int iR = C0103d.p(iArr, i4) ? 1 : C0103d.r(iArr, this.f1853g);
        int i5 = this.f1853g;
        this.f1853g = C0103d.m(iArr, i5) + i5;
        return iR;
    }

    public final void m() {
        if (!(this.f1857k == 0)) {
            C0103d.y("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f1853g = this.f1854h;
        this.f1858l = 0;
        this.f1859m = 0;
    }

    public final void n() {
        if (this.f1857k <= 0) {
            int i4 = this.f1855i;
            int i5 = this.f1853g;
            int[] iArr = this.f1848b;
            if (!(C0103d.s(iArr, i5) == i4)) {
                C0103d.X("Invalid slot table detected");
                throw null;
            }
            int i6 = this.f1858l;
            int i7 = this.f1859m;
            O o4 = this.f1856j;
            if (i6 == 0 && i7 == 0) {
                o4.b(-1);
            } else {
                o4.b(i6);
            }
            this.f1855i = i5;
            this.f1854h = C0103d.m(iArr, i5) + i5;
            int i8 = i5 + 1;
            this.f1853g = i8;
            this.f1858l = C0103d.u(iArr, i5);
            this.f1859m = i5 >= this.f1849c - 1 ? this.f1851e : C0103d.l(iArr, i8);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f1853g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f1855i);
        sb.append(", end=");
        return B.j.l(sb, this.f1854h, ')');
    }
}
