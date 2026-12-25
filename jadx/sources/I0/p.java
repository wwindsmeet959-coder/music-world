package I0;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class p extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0088e f1759e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0088e c0088e, p079u2.d dVar) {
        super(2, dVar);
        this.f1759e = c0088e;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new p(this.f1759e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1758d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f1758d = 1;
            if (this.f1759e.a(this) == aVar) {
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
