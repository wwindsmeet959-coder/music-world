package K1;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f2448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f2449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f2451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2452h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, w2.c cVar) {
        super(cVar);
        this.f2451g = jVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f2450f = obj;
        this.f2452h |= Integer.MIN_VALUE;
        return this.f2451g.b(null, this);
    }
}
