package P1;

import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.InterfaceC0411e;
import androidx.lifecycle.InterfaceC0424s;
import androidx.lifecycle.N;

/* JADX INFO: loaded from: classes.dex */
public final class g extends N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f2809e = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f2810f = new f();

    @Override // androidx.lifecycle.N
    public final void a(InterfaceC0424s interfaceC0424s) {
        if (!(interfaceC0424s instanceof InterfaceC0411e)) {
            throw new IllegalArgumentException((interfaceC0424s + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC0411e interfaceC0411e = (InterfaceC0411e) interfaceC0424s;
        interfaceC0411e.getClass();
        f fVar = f2810f;
        E2.l.e("owner", fVar);
        interfaceC0411e.i(fVar);
        interfaceC0411e.b(fVar);
    }

    @Override // androidx.lifecycle.N
    public final EnumC0421o f() {
        return EnumC0421o.f6251h;
    }

    @Override // androidx.lifecycle.N
    public final void i(InterfaceC0424s interfaceC0424s) {
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
