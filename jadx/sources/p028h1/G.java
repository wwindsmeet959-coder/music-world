package p028h1;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class G extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P f8017e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(P p4, d dVar) {
        super(2, dVar);
        this.f8017e = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new G(this.f8017e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8016d;
        P p4 = this.f8017e;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    p064q2.a.e(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return (a0) obj;
            }
            p064q2.a.e(obj);
            if (p4.f8053g.a() instanceof Q) {
                return p4.f8053g.a();
            }
            this.f8016d = 1;
            if (p4.g(this) == aVar) {
                return aVar;
            }
            this.f8016d = 2;
            obj = P.d(p4, false, this);
            if (obj == aVar) {
                return aVar;
            }
            return (a0) obj;
        } catch (Throwable th) {
            return new T(th, -1);
        }
    }
}
