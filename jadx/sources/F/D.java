package F;

import Q2.InterfaceC0178w;
import p053o.C0643d;
import p053o.m0;

/* JADX INFO: loaded from: classes.dex */
public final class D extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f892g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(F f4, float f5, m0 m0Var, p079u2.d dVar) {
        super(2, dVar);
        this.f890e = f4;
        this.f891f = f5;
        this.f892g = m0Var;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new D(this.f890e, this.f891f, this.f892g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f889d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0643d c0643d = (C0643d) this.f890e.f898c;
            Float f4 = new Float(this.f891f);
            this.f889d = 1;
            if (C0643d.c(c0643d, f4, this.f892g, null, this, 12) == aVar) {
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
