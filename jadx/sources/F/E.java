package F;

import Q2.InterfaceC0178w;
import p053o.C0643d;
import p053o.m0;

/* JADX INFO: loaded from: classes.dex */
public final class E extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f4, m0 m0Var, p079u2.d dVar) {
        super(2, dVar);
        this.f894e = f4;
        this.f895f = m0Var;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new E(this.f894e, this.f895f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f893d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0643d c0643d = (C0643d) this.f894e.f898c;
            Float f4 = new Float(0.0f);
            this.f893d = 1;
            if (C0643d.c(c0643d, f4, this.f895f, null, this, 12) == aVar) {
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
