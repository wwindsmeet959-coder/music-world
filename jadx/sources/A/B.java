package A;

import Q2.InterfaceC0178w;
import p081v0.AbstractC0908y0;

/* JADX INFO: loaded from: classes.dex */
public final class B extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f4e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0010g f5f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c4, C0010g c0010g, p079u2.d dVar) {
        super(2, dVar);
        this.f4e = c4;
        this.f5f = c0010g;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new B(this.f4e, this.f5f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((B) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            throw new B1.c();
        }
        p064q2.a.e(obj);
        this.f3d = 1;
        AbstractC0908y0.a(this.f4e, this.f5f, this);
        return aVar;
    }
}
