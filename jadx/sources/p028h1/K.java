package p028h1;

import A.G;
import D2.e;
import Q2.AbstractC0180y;
import Q2.C0170n;
import Q2.InterfaceC0178w;
import S2.j;
import S2.k;
import S2.o;
import java.util.concurrent.atomic.AtomicInteger;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class K extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f8031g;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K(P p4, e eVar, d dVar) {
        super(2, dVar);
        this.f8030f = p4;
        this.f8031g = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        K k4 = new K(this.f8030f, this.f8031g, dVar);
        k4.f8029e = obj;
        return k4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f8028d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f8029e;
            C0170n c0170n = new C0170n(true);
            c0170n.N(null);
            P p4 = this.f8030f;
            S s3 = new S(this.f8031g, c0170n, p4.f8053g.a(), interfaceC0178w.n());
            C0603m c0603m = p4.f8057k;
            Object objL = ((S2.e) c0603m.f8135f).l(s3);
            if (objL instanceof j) {
                j jVar = objL instanceof j ? (j) objL : null;
                Throwable th = jVar != null ? jVar.f3227a : null;
                if (th == null) {
                    throw new o("Channel was closed normally");
                }
                throw th;
            }
            if (objL instanceof k) {
                throw new IllegalStateException("Check failed.");
            }
            if (((AtomicInteger) ((G) c0603m.f8136g).f30e).getAndIncrement() == 0) {
                AbstractC0180y.q((InterfaceC0178w) c0603m.f8133d, null, null, new V(c0603m, null), 3);
            }
            this.f8028d = 1;
            obj = c0170n.q(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return obj;
    }
}
