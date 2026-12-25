package G1;

import A.G;
import J.C0103d;
import J.C0108f0;
import J.C0110g0;
import J.C0116j0;
import J.W;
import android.os.SystemClock;
import p009c0.C0510l;
import p069s0.InterfaceC0761j;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p027h0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p027h0.b f1395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p027h0.b f1396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0761j f1397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f1399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f1400m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1403p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0110g0 f1401n = C0103d.M(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1402o = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0108f0 f1404q = C0103d.L(1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0116j0 f1405r = C0103d.N(null, W.f1975i);

    public z(p027h0.b bVar, p027h0.b bVar2, InterfaceC0761j interfaceC0761j, int i4, boolean z3, boolean z4) {
        this.f1395h = bVar;
        this.f1396i = bVar2;
        this.f1397j = interfaceC0761j;
        this.f1398k = i4;
        this.f1399l = z3;
        this.f1400m = z4;
    }

    @Override // p027h0.b
    public final void b(float f4) {
        this.f1404q.i(f4);
    }

    @Override // p027h0.b
    public final void e(C0510l c0510l) {
        this.f1405r.setValue(c0510l);
    }

    @Override // p027h0.b
    public final long h() {
        p027h0.b bVar = this.f1395h;
        long jH = bVar != null ? bVar.h() : 0L;
        p027h0.b bVar2 = this.f1396i;
        long jH2 = bVar2 != null ? bVar2.h() : 0L;
        boolean z3 = jH != 9205357640488583168L;
        boolean z4 = jH2 != 9205357640488583168L;
        if (z3 && z4) {
            return p3.d.m(Math.max(p005b0.f.e(jH), p005b0.f.e(jH2)), Math.max(p005b0.f.b(jH), p005b0.f.b(jH2)));
        }
        if (this.f1400m) {
            if (z3) {
                return jH;
            }
            if (z4) {
                return jH2;
            }
        }
        return 9205357640488583168L;
    }

    @Override // p027h0.b
    public final void i(F f4) {
        boolean z3 = this.f1403p;
        C0108f0 c0108f0 = this.f1404q;
        p027h0.b bVar = this.f1396i;
        if (z3) {
            j(f4, bVar, c0108f0.f());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f1402o == -1) {
            this.f1402o = jUptimeMillis;
        }
        float f5 = (jUptimeMillis - this.f1402o) / this.f1398k;
        float f6 = c0108f0.f() * E1.b.B(f5, 0.0f, 1.0f);
        float f7 = this.f1399l ? c0108f0.f() - f6 : c0108f0.f();
        this.f1403p = f5 >= 1.0f;
        j(f4, this.f1395h, f7);
        j(f4, bVar, f6);
        if (this.f1403p) {
            this.f1395h = null;
        } else {
            C0110g0 c0110g0 = this.f1401n;
            c0110g0.i(c0110g0.f() + 1);
        }
    }

    public final void j(F f4, p027h0.b bVar, float f5) {
        if (bVar == null || f5 <= 0.0f) {
            return;
        }
        p015e0.b bVar2 = f4.f11158d;
        long jB = bVar2.b();
        long jH = bVar.h();
        long jI = (jH == 9205357640488583168L || p005b0.f.f(jH) || jB == 9205357640488583168L || p005b0.f.f(jB)) ? jB : p069s0.W.i(jH, this.f1397j.a(jH, jB));
        C0116j0 c0116j0 = this.f1405r;
        if (jB == 9205357640488583168L || p005b0.f.f(jB)) {
            bVar.g(f4, jI, f5, (C0510l) c0116j0.getValue());
            return;
        }
        float f6 = 2;
        float fE = (p005b0.f.e(jB) - p005b0.f.e(jI)) / f6;
        float fB = (p005b0.f.b(jB) - p005b0.f.b(jI)) / f6;
        ((G) bVar2.f7680e.f1744e).n(fE, fB, fE, fB);
        bVar.g(f4, jI, f5, (C0510l) c0116j0.getValue());
        float f7 = -fE;
        float f8 = -fB;
        ((G) bVar2.f7680e.f1744e).n(f7, f8, f7, f8);
    }
}
