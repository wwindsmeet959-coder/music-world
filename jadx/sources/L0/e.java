package L0;

import E2.m;
import p009c0.AbstractC0514p;
import p009c0.N;
import p064q2.y;
import p077u0.K;
import p077u0.O;

/* JADX INFO: loaded from: classes.dex */
public final class e extends m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f2506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2507g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, long j4, int i4) {
        super(0);
        this.f2505e = i4;
        this.f2507g = obj;
        this.f2506f = j4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f2505e) {
            case 0:
                return ((N) ((AbstractC0514p) this.f2507g)).M(this.f2506f);
            default:
                O oT0 = ((K) this.f2507g).a().T0();
                E2.l.b(oT0);
                oT0.c(this.f2506f);
                return y.f10150a;
        }
    }
}
