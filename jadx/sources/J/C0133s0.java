package J;

/* JADX INFO: renamed from: J.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0133s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0136u f2099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0101c f2100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D2.e f2101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p041l.x f2103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p041l.A f2104g;

    public C0133s0(C0136u c0136u) {
        this.f2099b = c0136u;
    }

    public static boolean a(G g4, p041l.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>", g4);
        W w3 = g4.f1877f;
        if (w3 == null) {
            w3 = W.f1975i;
        }
        return !w3.a(g4.i().f1845f, a3.e(g4));
    }

    public final boolean b() {
        if (this.f2099b == null) {
            return false;
        }
        C0101c c0101c = this.f2100c;
        return c0101c != null ? c0101c.a() : false;
    }

    public final int c(Object obj) {
        int iP;
        C0136u c0136u = this.f2099b;
        if (c0136u == null || (iP = c0136u.p(this, obj)) == 0) {
            return 1;
        }
        return iP;
    }

    public final void d() {
        C0136u c0136u = this.f2099b;
        if (c0136u != null) {
            c0136u.f2135r = true;
        }
        this.f2099b = null;
        this.f2103f = null;
        this.f2104g = null;
    }

    public final void e(boolean z3) {
        if (z3) {
            this.f2098a |= 32;
        } else {
            this.f2098a &= -33;
        }
    }

    public final void f(D2.e eVar) {
        this.f2101d = eVar;
    }
}
