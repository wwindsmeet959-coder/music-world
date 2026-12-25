package V1;

import J.InterfaceC0102c0;

/* JADX INFO: renamed from: V1.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0271m3 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2 f4778h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0271m3(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4776f = interfaceC0102c0;
        this.f4777g = interfaceC0102c1;
        this.f4778h = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0271m3 c0271m3 = new C0271m3(this.f4776f, this.f4777g, this.f4778h, dVar);
        c0271m3.f4775e = obj;
        return c0271m3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0271m3) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4774d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f4775e;
            InterfaceC0102c0 interfaceC0102c0 = this.f4776f;
            InterfaceC0102c0 interfaceC0102c1 = this.f4777g;
            C0211a3 c0211a3 = new C0211a3(interfaceC0102c0, interfaceC0102c1, 1);
            C0261k3 c0261k3 = new C0261k3(this.f4778h, interfaceC0102c1, interfaceC0102c0, 0);
            Y0 y3 = new Y0(interfaceC0102c0, interfaceC0102c1, 6);
            C0266l3 c0266l3 = new C0266l3(interfaceC0102c0, interfaceC0102c1);
            this.f4774d = 1;
            float f4 = p065r.F.f10224a;
            Object objD = p018f.b.d(c4, new p065r.B(p065r.A.f10171f, new E2.v(), null, new C.f0(2, c0211a3), c0266l3, y3, new C.d0(c0261k3, 1), null), this);
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
