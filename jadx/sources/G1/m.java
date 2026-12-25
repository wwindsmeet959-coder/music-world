package G1;

import A.G;
import J.C0103d;
import Q2.InterfaceC0178w;
import T2.AbstractC0203q;
import T2.C0202p;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f1354e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1354e = rVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new m(this.f1354e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1353d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            r rVar = this.f1354e;
            G gW = C0103d.W(new j(0, rVar));
            k kVar = new k(rVar, null);
            int i5 = AbstractC0203q.f3508a;
            U2.o oVar = new U2.o(new C0202p(kVar, null), gW, p079u2.j.f11434d, -2, S2.a.f3183d);
            l lVar = new l(rVar);
            this.f1353d = 1;
            if (oVar.collect(lVar, this) == aVar) {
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
