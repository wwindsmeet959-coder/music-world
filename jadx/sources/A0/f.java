package A0;

import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class f extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f127f = new f(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f128g = new f(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f129h = new f(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f130e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i4, int i5) {
        super(i4);
        this.f130e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f130e) {
            case 0:
                ((Number) obj).longValue();
                return y.f10150a;
            case 1:
                return Integer.valueOf(((n) obj).f150b);
            default:
                return Integer.valueOf(((n) obj).f151c.a());
        }
    }
}
