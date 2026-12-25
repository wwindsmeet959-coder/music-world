package O0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f2703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(l lVar, int i4) {
        super(0);
        this.f2702e = i4;
        this.f2703f = lVar;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f2702e) {
            case 0:
                return Float.valueOf(this.f2703f.a());
            default:
                return this.f2703f;
        }
    }
}
