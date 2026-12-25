package C;

import J.C0103d;
import J.X0;
import Q2.InterfaceC0178w;
import p053o.C0643d;

/* JADX INFO: loaded from: classes.dex */
public final class K extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X0 f385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0643d f386g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(X0 x3, C0643d c0643d, p079u2.d dVar) {
        super(2, dVar);
        this.f385f = x3;
        this.f386g = c0643d;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        K k4 = new K(this.f385f, this.f386g, dVar);
        k4.f384e = obj;
        return k4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f383d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f384e;
            A.G gW = C0103d.W(new A.z(4, this.f385f));
            J j4 = new J(this.f386g, interfaceC0178w, 0);
            this.f383d = 1;
            if (gW.collect(j4, this) == aVar) {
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
