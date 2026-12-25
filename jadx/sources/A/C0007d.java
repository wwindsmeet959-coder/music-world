package A;

import J.C0103d;
import J.Y;
import Q2.InterfaceC0178w;

/* JADX INFO: renamed from: A.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0007d extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f70d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0011h f71e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f72f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0007d(C0011h c0011h, A a3, p079u2.d dVar) {
        super(2, dVar);
        this.f71e = c0011h;
        this.f72f = a3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0007d(this.f71e, this.f72f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0007d) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f70d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0005b c0005b = C0005b.f64f;
            this.f70d = 1;
            if (C0103d.I(getContext()).c(new Y(0, c0005b), this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
                throw new B1.c();
            }
            p064q2.a.e(obj);
        }
        T2.x xVarI = this.f71e.i();
        if (xVarI == null) {
            return p064q2.y.f10150a;
        }
        C0006c c0006c = new C0006c(0, this.f72f);
        this.f70d = 2;
        T2.E.k((T2.E) xVarI, c0006c, this);
        return aVar;
    }
}
