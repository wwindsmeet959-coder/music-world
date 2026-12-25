package G1;

import Q2.AbstractC0180y;
import Q2.F;
import android.graphics.drawable.Drawable;
import p069s0.C0760i;
import p069s0.InterfaceC0761j;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f1351f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1351f = rVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        k kVar = new k(this.f1351f, dVar);
        kVar.f1350e = obj;
        return kVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((P1.i) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        r rVar;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1349d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            P1.i iVar = (P1.i) this.f1350e;
            r rVar2 = this.f1351f;
            F1.l lVar = (F1.l) rVar2.f1378v.getValue();
            P1.h hVarA = P1.i.a(iVar);
            hVarA.f2814d = new n(rVar2);
            hVarA.f2827q = null;
            hVarA.f2828r = null;
            hVarA.f2829s = null;
            P1.d dVar = iVar.f2830A;
            if (dVar.f2802a == null) {
                hVarA.f2825o = new n(rVar2);
                hVarA.f2827q = null;
                hVarA.f2828r = null;
                hVarA.f2829s = null;
            }
            if (dVar.f2803b == null) {
                InterfaceC0761j interfaceC0761j = rVar2.f1373q;
                Q1.e eVar = D.f1316b;
                hVarA.f2826p = (E2.l.a(interfaceC0761j, C0760i.f10657b) || E2.l.a(interfaceC0761j, C0760i.f10658c)) ? Q1.f.f2905e : Q1.f.f2904d;
            }
            if (dVar.f2805d != Q1.d.f2899d) {
                hVarA.f2817g = Q1.d.f2900e;
            }
            P1.i iVarA = hVarA.a();
            this.f1350e = rVar2;
            this.f1349d = 1;
            lVar.getClass();
            X2.e eVar2 = F.f2914a;
            obj = AbstractC0180y.y(V2.n.f5124a.f3039i, new F1.h(lVar, iVarA, null), this);
            if (obj == aVar) {
                return aVar;
            }
            rVar = rVar2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (r) this.f1350e;
            p064q2.a.e(obj);
        }
        P1.j jVar = (P1.j) obj;
        rVar.getClass();
        if (jVar instanceof P1.p) {
            P1.p pVar = (P1.p) jVar;
            return new h(rVar.j(pVar.f2877a), pVar);
        }
        if (!(jVar instanceof P1.e)) {
            throw new B1.c();
        }
        P1.e eVar3 = (P1.e) jVar;
        Drawable drawable = eVar3.f2806a;
        return new f(drawable != null ? rVar.j(drawable) : null, eVar3);
    }
}
