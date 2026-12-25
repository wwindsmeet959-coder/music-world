package p057p;

import V.p;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0817p;
import p077u0.Z;
import p077u0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class O extends p implements p0, InterfaceC0817p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final n0 f9790s = new n0(5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9791q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Z f9792r;

    public final P I0() {
        if (!this.f3701p) {
            return null;
        }
        p0 p0VarJ = AbstractC0807f.j(this, P.f9793r);
        if (p0VarJ instanceof P) {
            return (P) p0VarJ;
        }
        return null;
    }

    @Override // p077u0.InterfaceC0817p
    public final void h(Z z3) {
        P pI0;
        this.f9792r = z3;
        if (this.f9791q) {
            if (!z3.V0().f3701p) {
                P pI1 = I0();
                if (pI1 != null) {
                    pI1.I0(null);
                    return;
                }
                return;
            }
            Z z4 = this.f9792r;
            if (z4 == null || !z4.V0().f3701p || (pI0 = I0()) == null) {
                return;
            }
            pI0.I0(this.f9792r);
        }
    }

    @Override // p077u0.p0
    public final Object l() {
        return f9790s;
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
