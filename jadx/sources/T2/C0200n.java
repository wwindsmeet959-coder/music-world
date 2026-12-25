package T2;

/* JADX INFO: renamed from: T2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0200n extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A.A f3497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C.J f3498g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0200n(A.A a3, p079u2.d dVar) {
        super(dVar);
        this.f3497f = a3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3495d = obj;
        this.f3496e |= Integer.MIN_VALUE;
        return this.f3497f.collect(null, this);
    }
}
