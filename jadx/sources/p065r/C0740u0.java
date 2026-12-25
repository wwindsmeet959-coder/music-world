package p065r;

import D2.e;
import I0.C0091h;
import P0.o;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0740u0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ long f10499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10500g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0740u0(C0744w0 c0744w0, d dVar) {
        super(2, dVar);
        this.f10500g = c0744w0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0740u0 c0740u0 = new C0740u0(this.f10500g, dVar);
        c0740u0.f10499f = ((o) obj).f2779a;
        return c0740u0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        long j4 = ((o) obj).f2779a;
        C0740u0 c0740u0 = new C0740u0(this.f10500g, (d) obj2);
        c0740u0.f10499f = j4;
        return c0740u0.invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        long j4;
        Object objG;
        Object objB;
        long j5;
        long j6;
        Object objF;
        long j7;
        a aVar = a.f12117d;
        int i4 = this.f10498e;
        C0744w0 c0744w0 = this.f10500g;
        if (i4 != 0) {
            if (i4 == 1) {
                j4 = this.f10499f;
                p064q2.a.e(obj);
                objG = obj;
            } else if (i4 == 2) {
                j5 = this.f10497d;
                j4 = this.f10499f;
                p064q2.a.e(obj);
                objB = obj;
                j6 = ((o) objB).f2779a;
                C0091h c0091h = c0744w0.f10514f;
                long jD = o.d(j5, j6);
                this.f10499f = j4;
                this.f10497d = j6;
                this.f10498e = 3;
                objF = c0091h.f(jD, j6, this);
                if (objF == aVar) {
                    return aVar;
                }
                j7 = j4;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j8 = this.f10497d;
                j7 = this.f10499f;
                p064q2.a.e(obj);
                j6 = j8;
                objF = obj;
            }
            return new o(o.d(j7, o.d(j6, ((o) objF).f2779a)));
        }
        p064q2.a.e(obj);
        j4 = this.f10499f;
        C0091h c0091h2 = c0744w0.f10514f;
        this.f10499f = j4;
        this.f10498e = 1;
        objG = c0091h2.g(j4, this);
        if (objG == aVar) {
            return aVar;
        }
        long jD2 = o.d(j4, ((o) objG).f2779a);
        this.f10499f = j4;
        this.f10497d = jD2;
        this.f10498e = 2;
        objB = c0744w0.b(jD2, this);
        if (objB == aVar) {
            return aVar;
        }
        j5 = jD2;
        j6 = ((o) objB).f2779a;
        C0091h c0091h3 = c0744w0.f10514f;
        long jD3 = o.d(j5, j6);
        this.f10499f = j4;
        this.f10497d = j6;
        this.f10498e = 3;
        objF = c0091h3.f(jD3, j6, this);
        if (objF == aVar) {
            return aVar;
        }
        j7 = j4;
        return new o(o.d(j7, o.d(j6, ((o) objF).f2779a)));
    }
}
