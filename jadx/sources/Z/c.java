package Z;

import A.G;
import C.c0;
import E2.l;
import E2.m;
import P0.k;
import V.p;
import p013d1.r;
import p077u0.AbstractC0807f;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.b0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p implements b0, b, InterfaceC0816o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f5353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public D2.c f5355s;

    public c(d dVar, D2.c cVar) {
        this.f5353q = dVar;
        this.f5355s = cVar;
        dVar.f5356d = this;
    }

    @Override // V.p
    public final void B0() {
    }

    public final void I0() {
        this.f5354r = false;
        this.f5353q.f5357e = null;
        AbstractC0807f.n(this);
    }

    @Override // p077u0.b0
    public final void M() {
        I0();
    }

    @Override // Z.b
    public final P0.b a() {
        return AbstractC0807f.v(this).f11143t;
    }

    @Override // Z.b
    public final long b() {
        return p3.d.R(AbstractC0807f.t(this, 128).f10626f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [D2.c, E2.m] */
    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        boolean z3 = this.f5354r;
        d dVar = this.f5353q;
        if (!z3) {
            dVar.f5357e = null;
            AbstractC0807f.s(this, new c0(this, dVar, 2));
            if (dVar.f5357e == null) {
                r.s("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f5354r = true;
        }
        G g4 = dVar.f5357e;
        l.b(g4);
        ((m) g4.f30e).invoke(f4);
    }

    @Override // Z.b
    public final k getLayoutDirection() {
        return AbstractC0807f.v(this).f11144u;
    }

    @Override // p077u0.InterfaceC0816o
    public final void n0() {
        I0();
    }
}
