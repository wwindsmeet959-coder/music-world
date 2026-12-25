package K1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f2431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f2432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f2434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2435h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, w2.c cVar) {
        super(cVar);
        this.f2434g = hVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f2433f = obj;
        this.f2435h |= Integer.MIN_VALUE;
        return this.f2434g.d(null, this);
    }
}
