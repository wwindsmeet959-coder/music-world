package T2;

/* JADX INFO: renamed from: T2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0191e implements InterfaceC0192f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0192f f3467d;

    public C0191e(InterfaceC0192f interfaceC0192f) {
        this.f3467d = interfaceC0192f;
    }

    @Override // T2.InterfaceC0192f
    public final Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        E2.w wVar = new E2.w();
        wVar.f881d = U2.c.f3607b;
        Object objCollect = this.f3467d.collect(new C0190d(this, wVar, interfaceC0193g, 0), dVar);
        return objCollect == p083v2.a.f12117d ? objCollect : p064q2.y.f10150a;
    }
}
