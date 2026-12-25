package T2;

/* JADX INFO: loaded from: classes.dex */
public final class r extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C.J f3509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C.J f3512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3513h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C.J j4, p079u2.d dVar) {
        super(dVar);
        this.f3512g = j4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3510e = obj;
        this.f3511f |= Integer.MIN_VALUE;
        return this.f3512g.emit(null, this);
    }
}
