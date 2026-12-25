package p057p;

import D2.c;
import E2.m;
import p064q2.y;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class r extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f9947f = new r(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f9948g = new r(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f9949h = new r(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f9950i = new r(1, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9951e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i4, int i5) {
        super(i4);
        this.f9951e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9951e) {
            case 0:
                ((F) obj).c();
                return y.f10150a;
            case 1:
                return y.f10150a;
            case 2:
                ((Number) obj).longValue();
                return y.f10150a;
            default:
                return new C0(((Number) obj).intValue());
        }
    }
}
