package U2;

import T2.InterfaceC0192f;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {
    @Override // U2.g
    public final g b(p079u2.i iVar, int i4, S2.a aVar) {
        return new j(i4, aVar, this.f3621g, iVar);
    }

    @Override // U2.g
    public final InterfaceC0192f c() {
        return this.f3621g;
    }

    @Override // U2.i
    public final Object d(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        Object objCollect = this.f3621g.collect(interfaceC0193g, dVar);
        return objCollect == p083v2.a.f12117d ? objCollect : p064q2.y.f10150a;
    }
}
