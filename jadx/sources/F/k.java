package F;

import Q2.InterfaceC0178w;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
import p053o.C0643d;
import p053o.m0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f945e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, p079u2.d dVar) {
        super(2, dVar);
        this.f945e = pVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new k(this.f945e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f944d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0643d c0643d = this.f945e.f960g;
            Float f4 = new Float(1.0f);
            m0 m0VarM = AbstractC0644e.m(225, 0, AbstractC0663y.f9427a, 2);
            this.f944d = 1;
            if (C0643d.c(c0643d, f4, m0VarM, null, this, 12) == aVar) {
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
