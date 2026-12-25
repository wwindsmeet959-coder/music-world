package V1;

import J.C0110g0;
import J.InterfaceC0102c0;

/* JADX INFO: renamed from: V1.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0320w3 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0110g0 f5003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f5005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S2 f5006i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0320w3(C0110g0 c0110g0, InterfaceC0102c0 interfaceC0102c0, double d4, S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f5003f = c0110g0;
        this.f5004g = interfaceC0102c0;
        this.f5005h = d4;
        this.f5006i = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0320w3 c0320w3 = new C0320w3(this.f5003f, this.f5004g, this.f5005h, this.f5006i, dVar);
        c0320w3.f5002e = obj;
        return c0320w3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0320w3) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f5001d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f5002e;
            final InterfaceC0102c0 interfaceC0102c0 = this.f5004g;
            C0110g0 c0110g0 = this.f5003f;
            R2.c cVar = new R2.c(c0110g0, interfaceC0102c0, 7);
            final double d4 = this.f5005h;
            final S2 s3 = this.f5006i;
            D2.a aVar2 = new D2.a() { // from class: V1.v3
                @Override // D2.a
                public final Object a() {
                    InterfaceC0102c0 interfaceC0102c1 = interfaceC0102c0;
                    Float f4 = (Float) interfaceC0102c1.getValue();
                    if (f4 != null) {
                        float fFloatValue = f4.floatValue();
                        double d5 = d4;
                        if (d5 > 0.0d) {
                            s3.S(((double) fFloatValue) * d5);
                        }
                    }
                    interfaceC0102c1.setValue(null);
                    return p064q2.y.f10150a;
                }
            };
            C0267m c0267m = new C0267m(interfaceC0102c0, 12);
            C0266l3 c0266l3 = new C0266l3(c0110g0, interfaceC0102c0);
            this.f5001d = 1;
            float f4 = p065r.F.f10224a;
            Object objD = p018f.b.d(c4, new p065r.C(cVar, c0266l3, aVar2, c0267m, null), this);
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
