package J1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f2310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, w2.c cVar) {
        super(cVar);
        this.f2310e = lVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f2309d = obj;
        this.f2311f |= Integer.MIN_VALUE;
        return this.f2310e.b(null, this);
    }
}
