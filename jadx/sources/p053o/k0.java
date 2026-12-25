package p053o;

import D2.c;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f9371f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(h0 h0Var, int i4) {
        super(1);
        this.f9370e = i4;
        this.f9371f = h0Var;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9370e) {
            case 0:
                return new j0(this.f9371f, 0);
            default:
                return new j0(this.f9371f, 1);
        }
    }
}
