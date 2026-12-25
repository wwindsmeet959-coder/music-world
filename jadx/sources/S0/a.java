package S0;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a extends E2.m implements D2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3083f = new a(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3084g = new a(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3085e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i5) {
        super(i4);
        this.f3085e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f3085e) {
            case 0:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
