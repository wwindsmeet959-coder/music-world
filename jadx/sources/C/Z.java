package C;

import Q2.AbstractC0180y;
import p090y.C0924g0;
import p090y.m0;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(m0 m0Var, p079u2.d dVar) {
        super(2, dVar);
        this.f446f = m0Var;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        Z z3 = new Z(this.f446f, dVar);
        z3.f445e = obj;
        return z3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Z) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f444d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f445e;
            this.f444d = 1;
            Object objE = AbstractC0180y.e(new C0924g0(c4, this.f446f, null), this);
            if (objE != aVar) {
                objE = yVar;
            }
            if (objE == aVar) {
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
