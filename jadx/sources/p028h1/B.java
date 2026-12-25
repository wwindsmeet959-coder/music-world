package p028h1;

import D2.c;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f7989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f7991f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(P p4, d dVar) {
        super(1, dVar);
        this.f7991f = p4;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new B(this.f7991f, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((B) create((d) obj)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        a0 t4;
        a aVar = a.f12117d;
        int i4 = this.f7990e;
        P p4 = this.f7991f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                this.f7990e = 1;
                obj = P.e(p4, true, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.f7989d;
                    p064q2.a.e(obj);
                    t4 = new T(th, ((Number) obj).intValue());
                    return new p064q2.i(t4, Boolean.TRUE);
                }
                p064q2.a.e(obj);
            }
            t4 = (a0) obj;
        } catch (Throwable th2) {
            Z zF = p4.f();
            this.f7989d = th2;
            this.f7990e = 2;
            Integer numA = zF.a();
            if (numA == aVar) {
                return aVar;
            }
            th = th2;
            obj = numA;
        }
        return new p064q2.i(t4, Boolean.TRUE);
    }
}
