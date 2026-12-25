package p054o0;

import E2.s;
import E2.w;
import V.p;
import Y.c;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0813l;
import p077u0.k0;
import p077u0.p0;
import p081v0.AbstractC0871f0;
import p081v0.C0892q;
import p081v0.I;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p implements p0, k0, InterfaceC0813l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0665a f9479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9481s;

    @Override // V.p
    public final void B0() {
        K0();
    }

    public final void I0() {
        w wVar = new w();
        AbstractC0807f.y(this, new l(wVar, 2));
        m mVar = (m) wVar.f881d;
        C0665a c0665a = mVar != null ? mVar.f9479q : this.f9479q;
        p pVar = (p) AbstractC0807f.i(this, AbstractC0871f0.f11919s);
        if (pVar != null) {
            I.f11753a.a(((C0892q) pVar).f11991a, c0665a);
        }
    }

    public final void J0() {
        s sVar = new s();
        sVar.f877d = true;
        if (!this.f9480r) {
            AbstractC0807f.z(this, new c(sVar, 1));
        }
        if (sVar.f877d) {
            I0();
        }
    }

    public final void K0() {
        y yVar;
        p pVar;
        if (this.f9481s) {
            this.f9481s = false;
            if (this.f3701p) {
                w wVar = new w();
                AbstractC0807f.y(this, new l(wVar, 0));
                m mVar = (m) wVar.f881d;
                if (mVar != null) {
                    mVar.I0();
                    yVar = y.f10150a;
                } else {
                    yVar = null;
                }
                if (yVar != null || (pVar = (p) AbstractC0807f.i(this, AbstractC0871f0.f11919s)) == null) {
                    return;
                }
                o.f9483a.getClass();
                I.f11753a.a(((C0892q) pVar).f11991a, q.f9484a);
            }
        }
    }

    @Override // p077u0.k0
    public final void f0() {
        K0();
    }

    @Override // p077u0.p0
    public final /* bridge */ /* synthetic */ Object l() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p077u0.k0
    public final void t0(i iVar, j jVar, long j4) {
        if (jVar == j.f9474e) {
            if (q.d(iVar.f9472c, 4)) {
                this.f9481s = true;
                J0();
            } else if (q.d(iVar.f9472c, 5)) {
                K0();
            }
        }
    }
}
