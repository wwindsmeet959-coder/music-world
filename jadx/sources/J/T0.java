package J;

import Q2.AbstractC0180y;

/* JADX INFO: loaded from: classes.dex */
public final class T0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p079u2.i f1957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T2.O f1958g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(p079u2.i iVar, T2.O o4, p079u2.d dVar) {
        super(2, dVar);
        this.f1957f = iVar;
        this.f1958g = o4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        T0 t4 = new T0(this.f1957f, this.f1958g, dVar);
        t4.f1956e = obj;
        return t4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T0) create((C0126o0) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1955d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0126o0 c0126o0 = (C0126o0) this.f1956e;
            p079u2.j jVar = p079u2.j.f11434d;
            p079u2.i iVar = this.f1957f;
            boolean zA = E2.l.a(iVar, jVar);
            T2.O o4 = this.f1958g;
            if (zA) {
                R0 r0 = new R0(c0126o0, 0);
                this.f1955d = 1;
                if (o4.collect(r0, this) == aVar) {
                    return aVar;
                }
            } else {
                S0 s3 = new S0(o4, c0126o0, null);
                this.f1955d = 2;
                if (AbstractC0180y.y(iVar, s3, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
