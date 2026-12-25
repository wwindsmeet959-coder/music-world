package p072t;

import S.h;
import V.p;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10823q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10824r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10825s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10826t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10827u;

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        int iS = j4.S(this.f10825s) + j4.S(this.f10823q);
        int iS2 = j4.S(this.f10826t) + j4.S(this.f10824r);
        Q qC = g4.c(l.V(-iS, j5, -iS2));
        return j4.R(l.A(qC.f10624d + iS, j5), l.z(qC.f10625e + iS2, j5), u.f10571d, new h(this, qC, j4, 7));
    }
}
