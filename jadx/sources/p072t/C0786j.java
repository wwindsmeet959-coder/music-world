package p072t;

import B.h;
import P0.a;
import P0.j;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.d;
import p3.l;

/* JADX INFO: renamed from: t.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0786j extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10868r;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        return i4 != Integer.MAX_VALUE ? Math.round(i4 / this.f10867q) : g4.d(i4);
    }

    public final long I0(long j4, boolean z3) {
        int iRound;
        int iG = a.g(j4);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.f10867q)) <= 0) {
            return 0L;
        }
        long jF = d.f(iRound, iG);
        if (!z3 || l.T(j4, jF)) {
            return jF;
        }
        return 0L;
    }

    public final long J0(long j4, boolean z3) {
        int iRound;
        int iH = a.h(j4);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.f10867q)) <= 0) {
            return 0L;
        }
        long jF = d.f(iH, iRound);
        if (!z3 || l.T(j4, jF)) {
            return jF;
        }
        return 0L;
    }

    public final long K0(long j4, boolean z3) {
        int i4 = a.i(j4);
        int iRound = Math.round(i4 * this.f10867q);
        if (iRound <= 0) {
            return 0L;
        }
        long jF = d.f(iRound, i4);
        if (!z3 || l.T(j4, jF)) {
            return jF;
        }
        return 0L;
    }

    public final long L0(long j4, boolean z3) {
        int iJ = a.j(j4);
        int iRound = Math.round(iJ / this.f10867q);
        if (iRound <= 0) {
            return 0L;
        }
        long jF = d.f(iJ, iRound);
        if (!z3 || l.T(j4, jF)) {
            return jF;
        }
        return 0L;
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        return i4 != Integer.MAX_VALUE ? Math.round(i4 / this.f10867q) : g4.j0(i4);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        long jI0;
        if (this.f10868r) {
            jI0 = I0(j5, true);
            if (j.a(jI0, 0L)) {
                jI0 = J0(j5, true);
                if (j.a(jI0, 0L)) {
                    jI0 = K0(j5, true);
                    if (j.a(jI0, 0L)) {
                        jI0 = L0(j5, true);
                        if (j.a(jI0, 0L)) {
                            jI0 = I0(j5, false);
                            if (j.a(jI0, 0L)) {
                                jI0 = J0(j5, false);
                                if (j.a(jI0, 0L)) {
                                    jI0 = K0(j5, false);
                                    if (j.a(jI0, 0L)) {
                                        jI0 = L0(j5, false);
                                        if (j.a(jI0, 0L)) {
                                            jI0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jI0 = J0(j5, true);
            if (j.a(jI0, 0L)) {
                jI0 = I0(j5, true);
                if (j.a(jI0, 0L)) {
                    jI0 = L0(j5, true);
                    if (j.a(jI0, 0L)) {
                        jI0 = K0(j5, true);
                        if (j.a(jI0, 0L)) {
                            jI0 = J0(j5, false);
                            if (j.a(jI0, 0L)) {
                                jI0 = I0(j5, false);
                                if (j.a(jI0, 0L)) {
                                    jI0 = L0(j5, false);
                                    if (j.a(jI0, 0L)) {
                                        jI0 = K0(j5, false);
                                        if (j.a(jI0, 0L)) {
                                            jI0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!j.a(jI0, 0L)) {
            int i4 = (int) (jI0 >> 32);
            int i5 = (int) (4294967295L & jI0);
            if (i4 < 0 || i5 < 0) {
                p000a.a.B0("width(" + i4 + ") and height(" + i5 + ") must be >= 0");
                throw null;
            }
            j5 = l.B(i4, i4, i5, i5);
        }
        Q qC = g4.c(j5);
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(qC, 8));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        return i4 != Integer.MAX_VALUE ? Math.round(i4 * this.f10867q) : g4.i0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        return i4 != Integer.MAX_VALUE ? Math.round(i4 * this.f10867q) : g4.f0(i4);
    }
}
