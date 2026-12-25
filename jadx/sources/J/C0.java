package J;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.c f1837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(D2.c cVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1837e = cVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0(this.f1837e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1836d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f1836d = 1;
            if (AbstractC0180y.f(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return this.f1837e.invoke(new Long(System.nanoTime()));
    }
}
