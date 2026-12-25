package p049n;

import P0.h;
import P0.j;
import android.support.v4.media.session.b;
import p053o.AbstractC0644e;
import p053o.InterfaceC0664z;
import p053o.S;
import p053o.m0;
import p053o.n0;
import p053o.o0;
import p053o.t0;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S f9078c;

    static {
        n0 n0Var = o0.f9387a;
        f9076a = AbstractC0644e.l(0.0f, 400.0f, null, 5);
        Object obj = t0.f9412a;
        f9077b = AbstractC0644e.l(0.0f, 400.0f, new h(b.d(1, 1)), 1);
        f9078c = AbstractC0644e.l(0.0f, 400.0f, new j(d.f(1, 1)), 1);
    }

    public static v a(m0 m0Var, int i4) {
        InterfaceC0664z interfaceC0664zL = m0Var;
        if ((i4 & 1) != 0) {
            interfaceC0664zL = AbstractC0644e.l(0.0f, 400.0f, null, 5);
        }
        return new v(new E(new x(0.0f, interfaceC0664zL), null, null, false, null, 62));
    }
}
