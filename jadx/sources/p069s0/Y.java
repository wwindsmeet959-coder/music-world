package p069s0;

import D2.e;
import E2.m;
import J.r;
import p064q2.y;
import p077u0.D;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f10639f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Z z3, int i4) {
        super(2);
        this.f10638e = i4;
        this.f10639f = z3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10638e) {
            case 0:
                this.f10639f.a().f10598e = (r) obj2;
                break;
            case 1:
                D dA = this.f10639f.a();
                ((D) obj).W(new C0776z(dA, (e) obj2, dA.f10612s));
                break;
            default:
                D d4 = (D) obj;
                D d5 = d4.f11120A;
                Z z3 = this.f10639f;
                if (d5 == null) {
                    d5 = new D(d4, z3.f10640a);
                    d4.f11120A = d5;
                }
                z3.f10641b = d5;
                z3.a().e();
                D dA2 = z3.a();
                c0 c0Var = dA2.f10599f;
                c0 c0Var2 = z3.f10640a;
                if (c0Var != c0Var2) {
                    dA2.f10599f = c0Var2;
                    dA2.f(false);
                    D.R(dA2.f10597d, false, 7);
                }
                break;
        }
        return y.f10150a;
    }
}
