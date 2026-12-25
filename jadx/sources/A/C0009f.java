package A;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import android.view.View;
import p081v0.Q;

/* JADX INFO: renamed from: A.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0009f extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f75e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f76f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0004a f77g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0011h f78h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f79i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0009f(Q q4, C0004a c0004a, C0011h c0011h, C c4, p079u2.d dVar) {
        super(2, dVar);
        this.f76f = q4;
        this.f77g = c0004a;
        this.f78h = c0011h;
        this.f79i = c4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0009f c0009f = new C0009f(this.f76f, this.f77g, this.f78h, this.f79i, dVar);
        c0009f.f75e = obj;
        return c0009f;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0009f) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f74d;
        C0011h c0011h = this.f78h;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
                throw new B1.c();
            }
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f75e;
            E e4 = F.f28a;
            Q q4 = this.f76f;
            View view = q4.f11816d;
            e4.getClass();
            A a3 = new A(view);
            H h4 = new H(q4.f11816d, new C0008e(this.f79i), a3);
            if (p094z.d.f12715a) {
                AbstractC0180y.q(interfaceC0178w, null, null, new C0007d(c0011h, a3, null), 3);
            }
            C0004a c0004a = this.f77g;
            if (c0004a != null) {
                c0004a.invoke(h4);
            }
            c0011h.f87c = h4;
            this.f74d = 1;
            q4.a(h4, this);
            return aVar;
        } catch (Throwable th) {
            c0011h.f87c = null;
            throw th;
        }
    }
}
