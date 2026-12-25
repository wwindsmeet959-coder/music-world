package p043l1;

import D2.e;
import T2.InterfaceC0192f;
import p028h1.InterfaceC0598h;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0598h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0598h f8828a;

    public d(InterfaceC0598h interfaceC0598h) {
        this.f8828a = interfaceC0598h;
    }

    @Override // p028h1.InterfaceC0598h
    public final Object a(e eVar, p079u2.d dVar) {
        return this.f8828a.a(new c(eVar, null), dVar);
    }

    @Override // p028h1.InterfaceC0598h
    public final InterfaceC0192f b() {
        return this.f8828a.b();
    }
}
