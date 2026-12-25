package G1;

import T2.F;
import T2.Q;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0769s;
import p069s0.J;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Q1.h, InterfaceC0769s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f1389a = F.b(new P0.a(D.f1315a));

    @Override // p069s0.InterfaceC0769s
    public final I e(J j4, G g4, long j5) {
        P0.a aVar = new P0.a(j5);
        Q q4 = this.f1389a;
        q4.getClass();
        q4.i(null, aVar);
        p069s0.Q qC = g4.c(j5);
        return j4.R(qC.f10624d, qC.f10625e, p067r2.u.f10571d, new v(qC, 0));
    }

    @Override // Q1.h
    public final Object f(F1.i iVar) {
        return F.j(new q(this.f1389a, 1), iVar);
    }
}
