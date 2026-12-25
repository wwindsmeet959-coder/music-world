package androidx.lifecycle;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class B extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.e f6170f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D2.e eVar, p079u2.d dVar) {
        super(2, dVar);
        this.f6170f = eVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        B b4 = new B(this.f6170f, dVar);
        b4.f6169e = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f6168d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f6169e;
            this.f6168d = 1;
            if (this.f6170f.invoke(interfaceC0178w, this) == aVar) {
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
