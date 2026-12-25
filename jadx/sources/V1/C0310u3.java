package V1;

import J.C0110g0;

/* JADX INFO: renamed from: V1.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0310u3 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f4950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0110g0 f4952h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0310u3(double d4, S2 s3, C0110g0 c0110g0, p079u2.d dVar) {
        super(2, dVar);
        this.f4950f = d4;
        this.f4951g = s3;
        this.f4952h = c0110g0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0310u3 c0310u3 = new C0310u3(this.f4950f, this.f4951g, this.f4952h, dVar);
        c0310u3.f4949e = obj;
        return c0310u3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0310u3) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4948d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f4949e;
            final S2 s3 = this.f4951g;
            final C0110g0 c0110g0 = this.f4952h;
            final double d4 = this.f4950f;
            D2.c cVar = new D2.c() { // from class: V1.t3
                @Override // D2.c
                public final Object invoke(Object obj2) {
                    p005b0.c cVar2 = (p005b0.c) obj2;
                    double d5 = d4;
                    if (d5 > 0.0d) {
                        s3.S(((double) E1.b.B(p005b0.c.d(cVar2.f7060a) / c0110g0.f(), 0.0f, 1.0f)) * d5);
                    }
                    return p064q2.y.f10150a;
                }
            };
            this.f4948d = 1;
            if (p065r.V0.d(c4, cVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
