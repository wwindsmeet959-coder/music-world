package p077u0;

import p069s0.C0762k;
import p069s0.C0768q;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p3.l;

/* JADX INFO: renamed from: u0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0823w extends InterfaceC0814m {
    default int H(N n4, G g4, int i4) {
        int i5 = 2;
        return e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, i5, i5, 2), l.e(i4, 0, 13)).d();
    }

    default int V(N n4, G g4, int i4) {
        return e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 1, 2, 2), l.e(i4, 0, 13)).d();
    }

    I e(J j4, G g4, long j5);

    default int k0(N n4, G g4, int i4) {
        return e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 2, 1, 2), l.e(0, i4, 7)).k();
    }

    default int u(N n4, G g4, int i4) {
        int i5 = 1;
        return e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, i5, i5, 2), l.e(0, i4, 7)).k();
    }
}
