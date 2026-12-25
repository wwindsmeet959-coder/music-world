package p090y;

import C.X;
import D0.I;
import D2.c;
import E2.l;
import E2.m;
import J.C0116j0;
import J0.C;
import J0.w;
import android.support.v4.media.session.b;
import p064q2.y;
import p069s0.A;
import p069s0.r;
import p081v0.T0;
import p081v0.U0;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class D extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ T0 f12284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f12285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f12286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J0 f12287j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C0914b0 c0914b0, boolean z3, T0 t4, X x3, w wVar, J0 j4) {
        super(1);
        this.f12282e = c0914b0;
        this.f12283f = z3;
        this.f12284g = t4;
        this.f12285h = x3;
        this.f12286i = wVar;
        this.f12287j = j4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        C c4;
        r rVar;
        r rVar2;
        r rVar3 = (r) obj;
        C0914b0 c0914b0 = this.f12282e;
        c0914b0.f12401h = rVar3;
        D0 d0D = c0914b0.d();
        if (d0D != null) {
            d0D.f12289b = rVar3;
        }
        if (this.f12283f) {
            P pA = c0914b0.a();
            P p4 = P.f12355e;
            w wVar = this.f12286i;
            X x3 = this.f12285h;
            C0116j0 c0116j0 = c0914b0.f12408o;
            if (pA == p4) {
                if (((Boolean) c0914b0.f12405l.getValue()).booleanValue() && ((U0) this.f12284g).a()) {
                    x3.o();
                } else {
                    x3.k();
                }
                c0914b0.f12406m.setValue(Boolean.valueOf(d.I(x3, true)));
                c0914b0.f12407n.setValue(Boolean.valueOf(d.I(x3, false)));
                c0116j0.setValue(Boolean.valueOf(I.b(wVar.f2272b)));
            } else if (c0914b0.a() == P.f12356f) {
                c0116j0.setValue(Boolean.valueOf(d.I(x3, true)));
            }
            J0 j4 = this.f12287j;
            X.t(c0914b0, wVar, j4);
            D0 d0D2 = c0914b0.d();
            if (d0D2 != null && (c4 = c0914b0.f12398e) != null && c0914b0.b() && (rVar = d0D2.f12289b) != null && rVar.U() && (rVar2 = d0D2.f12290c) != null) {
                A a3 = new A(11, rVar);
                p005b0.d dVarC0 = b.c0(rVar);
                p005b0.d dVarU = rVar.u(rVar2, false);
                if (l.a((C) c4.f2204a.f2275b.get(), c4)) {
                    c4.f2205b.e(wVar, j4, d0D2.f12288a, a3, dVarC0, dVarU);
                }
            }
        }
        return y.f10150a;
    }
}
