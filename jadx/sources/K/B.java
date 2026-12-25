package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;
import J.InterfaceC0115j;

/* JADX INFO: loaded from: classes.dex */
public final class B extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f2329c;

    static {
        int i4 = 0;
        f2329c = new B(i4, i4, 3);
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        Object objK = c0091h.k();
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback", objK);
        ((InterfaceC0115j) objK).a();
    }
}
