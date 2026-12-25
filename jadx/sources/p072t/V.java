package p072t;

import B.h;
import P0.a;
import V.p;
import androidx.media3.common.util.Log;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class V extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10817r;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        return g4.d(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        return g4.j0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iF0 = this.f10816q == 1 ? g4.f0(a.g(j5)) : g4.i0(a.g(j5));
        if (iF0 < 0) {
            iF0 = 0;
        }
        if (iF0 >= 0) {
            long jB = l.B(iF0, iF0, 0, Log.LOG_LEVEL_OFF);
            if (this.f10817r) {
                jB = l.y(j5, jB);
            }
            Q qC = g4.c(jB);
            return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(qC, 10));
        }
        p000a.a.B0("width(" + iF0 + ") must be >= 0");
        throw null;
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        return this.f10816q == 1 ? g4.f0(i4) : g4.i0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        return this.f10816q == 1 ? g4.f0(i4) : g4.i0(i4);
    }
}
