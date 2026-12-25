package p065r;

import D2.e;
import E2.v;
import P0.o;
import Q2.AbstractC0180y;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0736s0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0744w0 f10486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f10487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f10490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ v f10492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f10493k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0736s0(C0744w0 c0744w0, v vVar, long j4, d dVar) {
        super(2, dVar);
        this.f10491i = c0744w0;
        this.f10492j = vVar;
        this.f10493k = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0736s0 c0736s0 = new C0736s0(this.f10491i, this.f10492j, this.f10493k, dVar);
        c0736s0.f10490h = obj;
        return c0736s0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0736s0) create((C0738t0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0744w0 c0744w0;
        v vVar;
        long j4;
        C0744w0 c0744w1;
        a aVar = a.f12117d;
        int i4 = this.f10489g;
        T t4 = T.f10319e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0738t0 c0738t0 = (C0738t0) this.f10490h;
            c0744w0 = this.f10491i;
            C0734r0 c0734r0 = new C0734r0(c0744w0, c0738t0);
            C0724m c0724m = c0744w0.f10511c;
            vVar = this.f10492j;
            long j5 = vVar.f880d;
            T t5 = c0744w0.f10512d;
            long j6 = this.f10493k;
            float fC = c0744w0.c(t5 == t4 ? o.b(j6) : o.c(j6));
            this.f10490h = c0744w0;
            this.f10486d = c0744w0;
            this.f10487e = vVar;
            this.f10488f = j5;
            this.f10489g = 1;
            c0724m.getClass();
            obj = AbstractC0180y.y(c0724m.f10440b, new C0722l(fC, c0724m, c0734r0, null), this);
            if (obj == aVar) {
                return aVar;
            }
            j4 = j5;
            c0744w1 = c0744w0;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = this.f10488f;
            vVar = this.f10487e;
            c0744w0 = this.f10486d;
            c0744w1 = (C0744w0) this.f10490h;
            p064q2.a.e(obj);
        }
        float fC2 = c0744w1.c(((Number) obj).floatValue());
        vVar.f880d = c0744w0.f10512d == t4 ? o.a(j4, fC2, 0.0f, 2) : o.a(j4, 0.0f, fC2, 1);
        return y.f10150a;
    }
}
