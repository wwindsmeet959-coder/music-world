package p008c;

import E2.l;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.lifecycle.r;
import d.e;

/* JADX INFO: loaded from: classes.dex */
public final class x implements r, InterfaceC0498c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f7180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f7181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f7182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f7183g;

    public x(z zVar, N n4, e eVar) {
        l.e("onBackPressedCallback", eVar);
        this.f7183g = zVar;
        this.f7180d = n4;
        this.f7181e = eVar;
        n4.a(this);
    }

    @Override // p008c.InterfaceC0498c
    public final void cancel() {
        this.f7180d.i(this);
        this.f7181e.f7401b.remove(this);
        y yVar = this.f7182f;
        if (yVar != null) {
            yVar.cancel();
        }
        this.f7182f = null;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        if (enumC0420n != EnumC0420n.ON_START) {
            if (enumC0420n != EnumC0420n.ON_STOP) {
                if (enumC0420n == EnumC0420n.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                y yVar = this.f7182f;
                if (yVar != null) {
                    yVar.cancel();
                    return;
                }
                return;
            }
        }
        z zVar = this.f7183g;
        zVar.getClass();
        e eVar = this.f7181e;
        l.e("onBackPressedCallback", eVar);
        zVar.f7187b.addLast(eVar);
        y yVar2 = new y(zVar, eVar);
        eVar.f7401b.add(yVar2);
        zVar.d();
        eVar.f7402c = new p001a0.e(0, zVar, z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 3);
        this.f7182f = yVar2;
    }
}
