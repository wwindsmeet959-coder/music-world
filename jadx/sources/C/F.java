package C;

import p053o.C0654o;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F f368f = new F(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F f369g = new F(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f370h = new F(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(int i4, int i5) {
        super(i4);
        this.f371e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f371e) {
            case 0:
                long j4 = ((p005b0.c) obj).f7060a;
                return p000a.a.t0(j4) ? new C0654o(p005b0.c.d(j4), p005b0.c.e(j4)) : L.f387a;
            case 1:
                C0654o c0654o = (C0654o) obj;
                return new p005b0.c(p000a.a.P(c0654o.f9385a, c0654o.f9386b));
            default:
                return p064q2.y.f10150a;
        }
    }
}
