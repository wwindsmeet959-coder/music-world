package X;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f5212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S2.c f5213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f5215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5216h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, w2.c cVar2) {
        super(cVar2);
        this.f5215g = cVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f5214f = obj;
        this.f5216h |= Integer.MIN_VALUE;
        return this.f5215g.a(this);
    }
}
