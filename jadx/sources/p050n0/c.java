package p050n0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f9119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f9122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f9123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9124i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, w2.c cVar) {
        super(cVar);
        this.f9123h = eVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9122g = obj;
        this.f9124i |= Integer.MIN_VALUE;
        return this.f9123h.J0(0L, 0L, this);
    }
}
