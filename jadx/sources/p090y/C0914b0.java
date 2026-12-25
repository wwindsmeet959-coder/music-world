package p090y;

import A.A;
import D0.AbstractC0049h;
import D0.C0048g;
import D2.c;
import J.C0103d;
import J.C0116j0;
import J.C0133s0;
import J.W;
import J0.C;
import J0.j;
import J0.w;
import P0.e;
import T2.I;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p069s0.r;
import p081v0.I0;

/* JADX INFO: renamed from: y.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0914b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f12394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0133s0 f12395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0 f12396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f12397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C f12398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f12399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0116j0 f12400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f12401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0116j0 f12402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0048g f12403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0116j0 f12404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0116j0 f12405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0116j0 f12406m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0116j0 f12407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0116j0 f12408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0116j0 f12410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Y f12411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f12412s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A f12413t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final A f12414u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final I f12415v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f12416w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0116j0 f12417x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0116j0 f12418y;

    public C0914b0(l0 l0Var, C0133s0 c0133s0, I0 i1) {
        this.f12394a = l0Var;
        this.f12395b = c0133s0;
        this.f12396c = i1;
        A a3 = new A(4, false);
        C0048g c0048g = AbstractC0049h.f659a;
        long j4 = D0.I.f625b;
        w wVar = new w(c0048g, j4, (D0.I) null);
        a3.f1e = wVar;
        a3.f2f = new j(c0048g, wVar.f2272b);
        this.f12397d = a3;
        Boolean bool = Boolean.FALSE;
        W w3 = W.f1975i;
        this.f12399f = C0103d.N(bool, w3);
        this.f12400g = C0103d.N(new e(0), w3);
        this.f12402i = C0103d.N(null, w3);
        this.f12404k = C0103d.N(P.f12354d, w3);
        this.f12405l = C0103d.N(bool, w3);
        this.f12406m = C0103d.N(bool, w3);
        this.f12407n = C0103d.N(bool, w3);
        this.f12408o = C0103d.N(bool, w3);
        this.f12409p = true;
        this.f12410q = C0103d.N(Boolean.TRUE, w3);
        this.f12411r = new Y(i1);
        this.f12412s = C0927i.f12449i;
        this.f12413t = new A(this, 5);
        this.f12414u = new A(this, 4);
        this.f12415v = AbstractC0514p.g();
        this.f12416w = C0518u.f7299h;
        this.f12417x = C0103d.N(new D0.I(j4), w3);
        this.f12418y = C0103d.N(new D0.I(j4), w3);
    }

    public final P a() {
        return (P) this.f12404k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f12399f.getValue()).booleanValue();
    }

    public final r c() {
        r rVar = this.f12401h;
        if (rVar == null || !rVar.U()) {
            return null;
        }
        return rVar;
    }

    public final D0 d() {
        return (D0) this.f12402i.getValue();
    }

    public final void e(long j4) {
        this.f12418y.setValue(new D0.I(j4));
    }

    public final void f(long j4) {
        this.f12417x.setValue(new D0.I(j4));
    }
}
