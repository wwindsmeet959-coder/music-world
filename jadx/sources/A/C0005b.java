package A;

/* JADX INFO: renamed from: A.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005b extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0005b f64f = new C0005b(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0005b f65g = new C0005b(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0005b f66h = new C0005b(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0005b(int i4, int i5) {
        super(i4);
        this.f67e = i5;
    }

    @Override // D2.c
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f67e) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            default:
                int i4 = ((J0.l) obj).f2245a;
                break;
        }
        return p064q2.y.f10150a;
    }
}
