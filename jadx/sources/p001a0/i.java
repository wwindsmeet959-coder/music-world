package p001a0;

import D2.c;
import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f5566f = new i(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f5567g = new i(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f5568h = new i(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f5569i = new i(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f5570j = new i(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i4, int i5) {
        super(i4);
        this.f5571e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f5571e) {
            case 0:
                ((k) obj).b(false);
                return y.f10150a;
            case 1:
                int i4 = ((b) obj).f5554a;
                return p.f5586b;
            case 2:
                int i5 = ((b) obj).f5554a;
                return p.f5586b;
            case 3:
                return Boolean.valueOf(d.B((t) obj));
            default:
                return Boolean.valueOf(d.B((t) obj));
        }
    }
}
