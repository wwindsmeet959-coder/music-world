package p094z;

import D2.a;
import p001a0.s;
import p054o0.C;
import p054o0.i;
import p054o0.j;
import p054o0.w;
import p057p.D0;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.AbstractC0815n;
import p077u0.InterfaceC0823w;
import p077u0.k0;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0815n implements InterfaceC0823w, k0, p001a0.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f12712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f12713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C f12714u;

    public c(a aVar) {
        this.f12712s = aVar;
        b bVar = new b(this, null);
        i iVar = w.f9516a;
        C c4 = new C(null, null, null, bVar);
        I0(c4);
        this.f12714u = c4;
    }

    @Override // p001a0.c
    public final void Y(s sVar) {
        this.f12713t = sVar.a();
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iS = j4.S(androidx.compose.foundation.text.handwriting.a.f5788a);
        int iS2 = j4.S(androidx.compose.foundation.text.handwriting.a.f5789b);
        int i4 = iS2 * 2;
        int i5 = iS * 2;
        Q qC = g4.c(l.V(i4, j5, i5));
        int i6 = qC.f10625e - i5;
        return j4.R(qC.f10624d - i4, i6, u.f10571d, new D0(iS2, iS, 2, qC));
    }

    @Override // p077u0.k0
    public final void f0() {
        this.f12714u.f0();
    }

    @Override // p077u0.k0
    public final void t0(i iVar, j jVar, long j4) {
        this.f12714u.t0(iVar, jVar, j4);
    }
}
