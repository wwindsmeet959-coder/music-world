package J;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T2.O f1950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0126o0 f1951f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(T2.O o4, C0126o0 c0126o0, p079u2.d dVar) {
        super(2, dVar);
        this.f1950e = o4;
        this.f1951f = c0126o0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new S0(this.f1950e, this.f1951f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((S0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1949d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            R0 r0 = new R0(this.f1951f, 1);
            this.f1949d = 1;
            if (this.f1950e.collect(r0, this) == aVar) {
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
