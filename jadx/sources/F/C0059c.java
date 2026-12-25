package F;

import Q2.InterfaceC0178w;
import p077u0.AbstractC0807f;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0059c extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0060d f923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p068s.k f924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059c(p pVar, C0060d c0060d, p068s.k kVar, p079u2.d dVar) {
        super(2, dVar);
        this.f922e = pVar;
        this.f923f = c0060d;
        this.f924g = kVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0059c(this.f922e, this.f923f, this.f924g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0059c) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f921d;
        p068s.k kVar = this.f924g;
        C0060d c0060d = this.f923f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                p pVar = this.f922e;
                this.f921d = 1;
                if (pVar.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            c0060d.f925A.g(kVar);
            AbstractC0807f.n(c0060d);
            return p064q2.y.f10150a;
        } catch (Throwable th) {
            c0060d.f925A.g(kVar);
            AbstractC0807f.n(c0060d);
            throw th;
        }
    }
}
