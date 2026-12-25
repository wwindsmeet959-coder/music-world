package p070s1;

import E2.l;
import Q2.C0175t;
import Q2.InterfaceC0178w;
import Q2.X;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable, InterfaceC0178w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f10697d;

    public a(i iVar) {
        l.e("coroutineContext", iVar);
        this.f10697d = iVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        X x3 = (X) this.f10697d.f(C0175t.f2992e);
        if (x3 != null) {
            x3.b(null);
        }
    }

    @Override // Q2.InterfaceC0178w
    public final i n() {
        return this.f10697d;
    }
}
