package T2;

/* JADX INFO: loaded from: classes.dex */
public final class A implements O, InterfaceC0192f, U2.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f3400d;

    public A(y yVar) {
        this.f3400d = yVar;
    }

    @Override // T2.InterfaceC0192f
    public final Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        ((Q) this.f3400d).collect(interfaceC0193g, dVar);
        return p083v2.a.f12117d;
    }

    @Override // U2.q
    public final InterfaceC0192f e(p079u2.i iVar, int i4, S2.a aVar) {
        return (((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != S2.a.f3184e) ? F.k(this, iVar, i4, aVar) : this;
    }

    @Override // T2.O
    public final Object getValue() {
        return ((Q) this.f3400d).getValue();
    }
}
