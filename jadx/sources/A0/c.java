package A0;

import Q2.InterfaceC0178w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Runnable runnable, p079u2.d dVar) {
        super(2, dVar);
        this.f112e = hVar;
        this.f113f = runnable;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new c(this.f112e, this.f113f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f111d;
        y yVar = y.f10150a;
        h hVar = this.f112e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            k kVar = hVar.f139e;
            this.f111d = 1;
            Object objB = kVar.b(0.0f - kVar.f146b, this);
            if (objB != aVar) {
                objB = yVar;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        m mVar = hVar.f137c;
        mVar.f148a.setValue(Boolean.FALSE);
        this.f113f.run();
        return yVar;
    }
}
