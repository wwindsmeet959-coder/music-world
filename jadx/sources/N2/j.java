package N2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2641g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, String str, int i4) {
        super(0);
        this.f2639e = lVar;
        this.f2640f = str;
        this.f2641g = i4;
    }

    @Override // D2.a
    public final Object a() {
        return this.f2639e.b(this.f2641g, this.f2640f);
    }
}
