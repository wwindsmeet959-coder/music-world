package J1;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f2312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I1.j f2313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f2315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f2316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2317i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, w2.c cVar) {
        super(cVar);
        this.f2316h = lVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f2315g = obj;
        this.f2317i |= Integer.MIN_VALUE;
        return this.f2316h.a(this);
    }
}
