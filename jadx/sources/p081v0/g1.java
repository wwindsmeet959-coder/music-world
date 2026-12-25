package p081v0;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f11924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(j1 j1Var, d dVar) {
        super(2, dVar);
        this.f11924e = j1Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new g1(this.f11924e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g1) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f11923d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0897t c0897t = this.f11924e.f11939d;
            this.f11923d = 1;
            Object objD = c0897t.f12062p.d(this);
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
