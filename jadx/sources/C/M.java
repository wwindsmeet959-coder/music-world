package C;

/* JADX INFO: loaded from: classes.dex */
public final class M extends E2.m implements D2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f391f = new M(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f392g = new M(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(int i4, int i5) {
        super(i4);
        this.f393e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f393e) {
            case 0:
                return null;
            default:
                return i0.f503b;
        }
    }
}
