package p009c0;

import A.w;
import D2.c;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;

/* JADX INFO: renamed from: c0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0512n extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f7282q;

    public C0512n(c cVar) {
        this.f7282q = cVar;
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(j5);
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new w(qC, this, 14));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f7282q + ')';
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
