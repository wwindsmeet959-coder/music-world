package p057p;

import D2.c;
import J.C0110g0;
import J.C0131r0;
import P0.a;
import T.i;
import T.u;
import V.p;
import androidx.media3.common.util.Log;
import p065r.T;
import p067r2.x;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0 f9760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9762s;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        return this.f9762s ? g4.d(i4) : g4.d(Log.LOG_LEVEL_OFF);
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        return this.f9762s ? g4.j0(i4) : g4.j0(Log.LOG_LEVEL_OFF);
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        x.g(j5, this.f9762s ? T.f10318d : T.f10319e);
        boolean z3 = this.f9762s;
        int iH = Log.LOG_LEVEL_OFF;
        int iG = z3 ? Integer.MAX_VALUE : a.g(j5);
        if (this.f9762s) {
            iH = a.h(j5);
        }
        Q qC = g4.c(a.a(j5, 0, iH, 0, iG, 5));
        int i4 = qC.f10624d;
        int iH2 = a.h(j5);
        if (i4 > iH2) {
            i4 = iH2;
        }
        int i5 = qC.f10625e;
        int iG2 = a.g(j5);
        if (i5 > iG2) {
            i5 = iG2;
        }
        int i6 = qC.f10625e - i5;
        int i7 = qC.f10624d - i4;
        if (!this.f9762s) {
            i6 = i7;
        }
        C0 c4 = this.f9760q;
        C0110g0 c0110g0 = c4.f9746d;
        C0110g0 c0110g1 = c4.f9743a;
        c0110g0.i(i6);
        i iVarC = u.c();
        c cVarF = iVarC != null ? iVarC.f() : null;
        i iVarD = u.d(iVarC);
        try {
            if (c0110g1.f() > i6) {
                c0110g1.i(i6);
            }
            u.f(iVarC, iVarD, cVarF);
            this.f9760q.f9744b.i(this.f9762s ? i5 : i4);
            return j4.R(i4, i5, p067r2.u.f10571d, new C0131r0(i6, 1, this, qC));
        } catch (Throwable th) {
            u.f(iVarC, iVarD, cVarF);
            throw th;
        }
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        return this.f9762s ? g4.i0(Log.LOG_LEVEL_OFF) : g4.i0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        return this.f9762s ? g4.f0(Log.LOG_LEVEL_OFF) : g4.f0(i4);
    }
}
