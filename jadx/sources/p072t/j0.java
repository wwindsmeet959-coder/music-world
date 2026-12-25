package p072t;

import B.h;
import P0.a;
import P0.e;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10870r;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        int iD = g4.d(i4);
        int iS = !e.a(this.f10870r, Float.NaN) ? n4.S(this.f10870r) : 0;
        return iD < iS ? iS : iD;
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        int iJ0 = g4.j0(i4);
        int iS = !e.a(this.f10870r, Float.NaN) ? n4.S(this.f10870r) : 0;
        return iJ0 < iS ? iS : iJ0;
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iJ;
        int i4 = 0;
        if (e.a(this.f10869q, Float.NaN) || a.j(j5) != 0) {
            iJ = a.j(j5);
        } else {
            iJ = j4.S(this.f10869q);
            int iH = a.h(j5);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = a.h(j5);
        if (e.a(this.f10870r, Float.NaN) || a.i(j5) != 0) {
            i4 = a.i(j5);
        } else {
            int iS = j4.S(this.f10870r);
            int iG = a.g(j5);
            if (iS > iG) {
                iS = iG;
            }
            if (iS >= 0) {
                i4 = iS;
            }
        }
        Q qC = g4.c(l.d(iJ, iH2, i4, a.g(j5)));
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(qC, 12));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        int iI0 = g4.i0(i4);
        int iS = !e.a(this.f10869q, Float.NaN) ? n4.S(this.f10869q) : 0;
        return iI0 < iS ? iS : iI0;
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        int iF0 = g4.f0(i4);
        int iS = !e.a(this.f10869q, Float.NaN) ? n4.S(this.f10869q) : 0;
        return iF0 < iS ? iS : iF0;
    }
}
