package F;

import C.J;
import Q2.InterfaceC0178w;

/* JADX INFO: renamed from: F.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0063g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p068s.i f932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0057a f933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0063g(p068s.i iVar, C0057a c0057a, p079u2.d dVar) {
        super(2, dVar);
        this.f932f = iVar;
        this.f933g = c0057a;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0063g c0063g = new C0063g(this.f932f, this.f933g, dVar);
        c0063g.f931e = obj;
        return c0063g;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0063g) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f930d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f931e;
        T2.E e4 = this.f932f.f10589a;
        J j4 = new J(this.f933g, interfaceC0178w, 1);
        this.f930d = 1;
        e4.getClass();
        T2.E.k(e4, j4, this);
        return aVar;
    }
}
