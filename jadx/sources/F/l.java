package F;

import Q2.InterfaceC0178w;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
import p053o.C0643d;
import p053o.m0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f947e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, p079u2.d dVar) {
        super(2, dVar);
        this.f947e = pVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new l(this.f947e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f946d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0643d c0643d = this.f947e.f961h;
            Float f4 = new Float(1.0f);
            m0 m0VarM = AbstractC0644e.m(225, 0, AbstractC0663y.f9429c, 2);
            this.f946d = 1;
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
