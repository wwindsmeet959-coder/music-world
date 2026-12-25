package J;

import Q2.InterfaceC0178w;

/* JADX INFO: renamed from: J.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0139v0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0145y0 f2144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X f2145g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0139v0(C0145y0 c0145y0, X x3, p079u2.d dVar) {
        super(2, dVar);
        this.f2144f = c0145y0;
        this.f2145g = x3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0139v0 c0139v0 = new C0139v0(this.f2144f, this.f2145g, dVar);
        c0139v0.f2143e = obj;
        return c0139v0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0139v0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f2142d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f2143e;
        this.f2142d = 1;
        this.f2144f.b(interfaceC0178w, this.f2145g, this);
        return aVar;
    }
}
