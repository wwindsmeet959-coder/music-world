package p069s0;

import P0.k;
import p077u0.N;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class E extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10614c;

    public /* synthetic */ E(int i4, Object obj) {
        this.f10613b = i4;
        this.f10614c = obj;
    }

    @Override // p069s0.P
    public final k b() {
        switch (this.f10613b) {
            case 0:
                return ((N) this.f10614c).getLayoutDirection();
            default:
                return ((C0897t) this.f10614c).getLayoutDirection();
        }
    }

    @Override // p069s0.P
    public final int c() {
        switch (this.f10613b) {
            case 0:
                return ((N) this.f10614c).n0();
            default:
                return ((C0897t) this.f10614c).getRoot().f11149z.f11223r.f10624d;
        }
    }
}
