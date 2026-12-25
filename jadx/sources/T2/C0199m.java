package T2;

/* JADX INFO: renamed from: T2.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0199m extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0190d f3490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0190d f3493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3494h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0199m(C0190d c0190d, p079u2.d dVar) {
        super(dVar);
        this.f3493g = c0190d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3492f = obj;
        this.f3494h |= Integer.MIN_VALUE;
        return this.f3493g.emit(null, this);
    }
}
