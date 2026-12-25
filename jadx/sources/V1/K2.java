package V1;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class K2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f4000f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(S2 s3, long j4, p079u2.d dVar) {
        super(2, dVar);
        this.f3999e = s3;
        this.f4000f = j4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new K2(this.f3999e, this.f4000f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        j4 j4VarA;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3998d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f3998d = 1;
            if (AbstractC0180y.f(2600L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        T2.Q q4 = this.f3999e.f4227m;
        do {
            value = q4.getValue();
            j4VarA = (j4) value;
            h4 h4Var = j4VarA.f4677B;
            if (h4Var != null && h4Var.f4637a == this.f4000f) {
                j4VarA = j4.a(j4VarA, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -134217729, 65535);
            }
        } while (!q4.h(value, j4VarA));
        return p064q2.y.f10150a;
    }
}
