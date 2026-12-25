package C;

import p090y.C0914b0;
import p090y.D0;
import p090y.m0;

/* JADX INFO: loaded from: classes.dex */
public final class V implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f418b;

    public V(X x3, boolean z3) {
        this.f417a = x3;
        this.f418b = z3;
    }

    @Override // p090y.m0
    public final void a() {
        X x3 = this.f417a;
        x3.f435o.setValue(null);
        x3.f436p.setValue(null);
        x3.p(true);
    }

    @Override // p090y.m0
    public final void b() {
        X x3 = this.f417a;
        x3.f435o.setValue(null);
        x3.f436p.setValue(null);
        x3.p(true);
    }

    @Override // p090y.m0
    public final void c(long j4) {
    }

    @Override // p090y.m0
    public final void d() {
        D0 d0D;
        boolean z3 = this.f418b;
        p090y.O o4 = z3 ? p090y.O.f12351e : p090y.O.f12352f;
        X x3 = this.f417a;
        x3.f435o.setValue(o4);
        long jI = x3.i(z3);
        float f4 = E.f365a;
        long jP = p000a.a.P(p005b0.c.d(jI), p005b0.c.e(jI) - 1.0f);
        C0914b0 c0914b0 = x3.f424d;
        if (c0914b0 == null || (d0D = c0914b0.d()) == null) {
            return;
        }
        long jE = d0D.e(jP);
        x3.f432l = jE;
        x3.f436p.setValue(new p005b0.c(jE));
        x3.f434n = 0L;
        x3.f437q = -1;
        C0914b0 c0914b1 = x3.f424d;
        if (c0914b1 != null) {
            c0914b1.f12410q.setValue(Boolean.TRUE);
        }
        x3.p(false);
    }

    @Override // p090y.m0
    public final void e(long j4) {
        X x3 = this.f417a;
        long jH = p005b0.c.h(x3.f434n, j4);
        x3.f434n = jH;
        x3.f436p.setValue(new p005b0.c(p005b0.c.h(x3.f432l, jH)));
        J0.w wVarJ = x3.j();
        p005b0.c cVarG = x3.g();
        E2.l.b(cVarG);
        r rVar = C0034s.f530g;
        X.a(x3, wVarJ, cVarG.f7060a, false, this.f418b, rVar, true);
        x3.p(false);
    }

    @Override // p090y.m0
    public final void onCancel() {
    }
}
