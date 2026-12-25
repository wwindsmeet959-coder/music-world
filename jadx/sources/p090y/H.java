package p090y;

import C.X;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class H extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f12318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12320g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(X x3, boolean z3, int i4) {
        super(2);
        this.f12318e = x3;
        this.f12319f = z3;
        this.f12320g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f12320g | 1);
        X.h(this.f12318e, this.f12319f, (C0127p) obj, iZ);
        return y.f10150a;
    }
}
