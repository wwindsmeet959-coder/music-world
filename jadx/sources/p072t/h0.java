package p072t;

import B.h;
import P0.a;
import P0.e;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0766o;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10858u;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        long jI0 = I0(n4);
        return a.e(jI0) ? a.g(jI0) : l.z(g4.d(i4), jI0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long I0(InterfaceC0766o interfaceC0766o) {
        int iS;
        int iS2;
        int iS3;
        int i4 = 0;
        if (e.a(this.f10856s, Float.NaN)) {
            iS = Integer.MAX_VALUE;
        } else {
            iS = interfaceC0766o.S(this.f10856s);
            if (iS < 0) {
                iS = 0;
            }
        }
        if (e.a(this.f10857t, Float.NaN)) {
            iS2 = Integer.MAX_VALUE;
        } else {
            iS2 = interfaceC0766o.S(this.f10857t);
            if (iS2 < 0) {
                iS2 = 0;
            }
        }
        if (e.a(this.f10854q, Float.NaN)) {
            iS3 = 0;
        } else {
            iS3 = interfaceC0766o.S(this.f10854q);
            if (iS3 > iS) {
                iS3 = iS;
            }
            if (iS3 < 0) {
                iS3 = 0;
            }
            if (iS3 == Integer.MAX_VALUE) {
                iS3 = 0;
            }
        }
        if (!e.a(this.f10855r, Float.NaN)) {
            int iS4 = interfaceC0766o.S(this.f10855r);
            if (iS4 > iS2) {
                iS4 = iS2;
            }
            if (iS4 < 0) {
                iS4 = 0;
            }
            if (iS4 != Integer.MAX_VALUE) {
                i4 = iS4;
            }
        }
        return l.d(iS3, iS, i4, iS2);
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        long jI0 = I0(n4);
        return a.e(jI0) ? a.g(jI0) : l.z(g4.j0(i4), jI0);
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iJ;
        int iH;
        int i4;
        int iG;
        long jD;
        long jI0 = I0(j4);
        if (this.f10858u) {
            jD = l.y(j5, jI0);
        } else {
            if (e.a(this.f10854q, Float.NaN)) {
                iJ = a.j(j5);
                int iH2 = a.h(jI0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = a.j(jI0);
            }
            if (e.a(this.f10856s, Float.NaN)) {
                iH = a.h(j5);
                int iJ2 = a.j(jI0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = a.h(jI0);
            }
            if (e.a(this.f10855r, Float.NaN)) {
                i4 = a.i(j5);
                int iG2 = a.g(jI0);
                if (i4 > iG2) {
                    i4 = iG2;
                }
            } else {
                i4 = a.i(jI0);
            }
            if (e.a(this.f10857t, Float.NaN)) {
                iG = a.g(j5);
                int i5 = a.i(jI0);
                if (iG < i5) {
                    iG = i5;
                }
            } else {
                iG = a.g(jI0);
            }
            jD = l.d(iJ, iH, i4, iG);
        }
        Q qC = g4.c(jD);
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(qC, 11));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        long jI0 = I0(n4);
        return a.f(jI0) ? a.h(jI0) : l.A(g4.i0(i4), jI0);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        long jI0 = I0(n4);
        return a.f(jI0) ? a.h(jI0) : l.A(g4.f0(i4), jI0);
    }
}
