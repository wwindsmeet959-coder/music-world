package p084w;

import D2.a;
import Q2.AbstractC0180y;
import V.p;
import h3.e;
import p005b0.d;
import p064q2.y;
import p065r.C0720k;
import p069s0.r;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0822v;
import p077u0.Z;
import p077u0.p0;
import p078u1.c;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p implements a, InterfaceC0822v, p0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c f12198s = new c(8);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0720k f12199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12200r;

    public static final d I0(i iVar, Z z3, a aVar) {
        d dVar;
        if (!iVar.f3701p || !iVar.f12200r) {
            return null;
        }
        Z zU = AbstractC0807f.u(iVar);
        if (!z3.V0().f3701p) {
            z3 = null;
        }
        if (z3 == null || (dVar = (d) aVar.a()) == null) {
            return null;
        }
        d dVarU = zU.u(z3, false);
        return dVar.h(p000a.a.P(dVarU.f7062a, dVarU.f7063b));
    }

    @Override // p077u0.InterfaceC0822v
    public final void K(r rVar) {
        this.f12200r = true;
    }

    @Override // p077u0.p0
    public final Object l() {
        return f12198s;
    }

    @Override // p084w.a
    public final Object p0(Z z3, a aVar, w2.c cVar) {
        Object objE = AbstractC0180y.e(new h(this, z3, aVar, new e(this, z3, aVar), null), cVar);
        return objE == p083v2.a.f12117d ? objE : y.f10150a;
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
