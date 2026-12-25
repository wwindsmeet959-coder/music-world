package p053o;

import D2.c;
import E2.m;
import G2.a;
import J.C0112h0;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f9327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f9328f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, float f4) {
        super(1);
        this.f9327e = h0Var;
        this.f9328f = f4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        h0 h0Var = this.f9327e;
        if (!h0Var.g()) {
            C0112h0 c0112h0 = h0Var.f9352g;
            if (c0112h0.f() == Long.MIN_VALUE) {
                c0112h0.i(jLongValue);
                h0Var.f9346a.f9195a.setValue(Boolean.TRUE);
            }
            long jF = jLongValue - c0112h0.f();
            float f4 = this.f9328f;
            if (f4 != 0.0f) {
                jF = a.I(jF / ((double) f4));
            }
            if (h0Var.f9347b == null) {
                h0Var.f9351f.i(jF);
            }
            h0Var.h(jF, f4 == 0.0f);
        }
        return y.f10150a;
    }
}
