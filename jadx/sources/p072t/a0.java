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
public final class a0 extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Z f10836q;

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        float f4 = 0;
        if (Float.compare(this.f10836q.a(j4.getLayoutDirection()), f4) < 0 || Float.compare(this.f10836q.f10829b, f4) < 0 || Float.compare(this.f10836q.b(j4.getLayoutDirection()), f4) < 0 || Float.compare(this.f10836q.f10831d, f4) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iS = j4.S(this.f10836q.b(j4.getLayoutDirection())) + j4.S(this.f10836q.a(j4.getLayoutDirection()));
        int iS2 = j4.S(this.f10836q.f10831d) + j4.S(this.f10836q.f10829b);
        Q qC = g4.c(l.V(-iS, j5, -iS2));
        return j4.R(l.A(qC.f10624d + iS, j5), l.z(qC.f10625e + iS2, j5), u.f10571d, new h(qC, j4, this, 8));
    }
}
