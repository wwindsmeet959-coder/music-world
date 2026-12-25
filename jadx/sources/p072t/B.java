package p072t;

import B.h;
import E1.b;
import P0.a;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class B extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10735q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10736r;

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iJ;
        int iH;
        int iG;
        int iC;
        if (!a.d(j5) || this.f10735q == 1) {
            iJ = a.j(j5);
            iH = a.h(j5);
        } else {
            iJ = b.C(Math.round(a.h(j5) * this.f10736r), a.j(j5), a.h(j5));
            iH = iJ;
        }
        if (!a.c(j5) || this.f10735q == 2) {
            int i4 = a.i(j5);
            iG = a.g(j5);
            iC = i4;
        } else {
            iC = b.C(Math.round(a.g(j5) * this.f10736r), a.i(j5), a.g(j5));
            iG = iC;
        }
        Q qC = g4.c(l.d(iJ, iH, iC, iG));
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(qC, 9));
    }
}
