package p077u0;

import D2.a;
import E2.l;
import E2.m;
import p064q2.y;
import p069s0.P;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class H extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K f11161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f11162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f11163g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k4, f0 f0Var, long j4) {
        super(0);
        this.f11161e = k4;
        this.f11162f = f0Var;
        this.f11163g = j4;
    }

    @Override // D2.a
    public final Object a() {
        O oT0;
        K k4 = this.f11161e;
        P placementScope = null;
        if (AbstractC0807f.r(k4.f11206a)) {
            Z z3 = k4.a().f11292q;
            if (z3 != null) {
                placementScope = z3.f11236l;
            }
        } else {
            Z z4 = k4.a().f11292q;
            if (z4 != null && (oT0 = z4.T0()) != null) {
                placementScope = oT0.f11236l;
            }
        }
        if (placementScope == null) {
            placementScope = ((C0897t) this.f11162f).getPlacementScope();
        }
        O oT1 = k4.a().T0();
        l.b(oT1);
        P.e(placementScope, oT1, this.f11163g);
        return y.f10150a;
    }
}
