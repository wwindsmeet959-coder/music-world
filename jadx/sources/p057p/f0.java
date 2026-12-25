package p057p;

import D2.a;
import E2.m;
import p005b0.c;
import p064q2.y;
import p069s0.r;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f9851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(h0 h0Var, int i4) {
        super(0);
        this.f9850e = i4;
        this.f9851f = h0Var;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f9850e) {
            case 0:
                r rVar = (r) this.f9851f.D.getValue();
                return new c(rVar != null ? rVar.a0(0L) : 9205357640488583168L);
            case 1:
                return new c(this.f9851f.f9859F);
            default:
                this.f9851f.K0();
                return y.f10150a;
        }
    }
}
