package A;

import Q2.AbstractC0180y;
import p081v0.Q;

/* JADX INFO: renamed from: A.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0010g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f81e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0004a f82f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0011h f83g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C f84h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0010g(C0004a c0004a, C0011h c0011h, C c4, p079u2.d dVar) {
        super(2, dVar);
        this.f82f = c0004a;
        this.f83g = c0011h;
        this.f84h = c4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0010g c0010g = new C0010g(this.f82f, this.f83g, this.f84h, dVar);
        c0010g.f81e = obj;
        return c0010g;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0010g) create((Q) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f80d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0009f c0009f = new C0009f((Q) this.f81e, this.f82f, this.f83g, this.f84h, null);
            this.f80d = 1;
            if (AbstractC0180y.e(c0009f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        throw new B1.c();
    }
}
