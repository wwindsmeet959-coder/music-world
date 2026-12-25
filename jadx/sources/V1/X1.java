package V1;

import J.C0112h0;

/* JADX INFO: loaded from: classes.dex */
public final class X1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0112h0 f4371f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X1(C0112h0 c0112h0, p079u2.d dVar) {
        super(2, dVar);
        this.f4371f = c0112h0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        X1 x3 = new X1(this.f4371f, dVar);
        x3.f4370e = obj;
        return x3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((X1) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4369d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f4370e;
            W1 w3 = new W1(this.f4371f, null);
            this.f4369d = 1;
            if (c4.I0(w3, this) == aVar) {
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
