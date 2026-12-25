package p072t;

import S.h;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;

/* JADX INFO: loaded from: classes.dex */
public final class X extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10822s;

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(j5);
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new h(this, qC, j4, 6));
    }
}
