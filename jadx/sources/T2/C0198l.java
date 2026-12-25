package T2;

/* JADX INFO: renamed from: T2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0198l extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A.A f3486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A.A f3487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0193g f3488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public U2.t f3489i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0198l(A.A a3, p079u2.d dVar) {
        super(dVar);
        this.f3486f = a3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3484d = obj;
        this.f3485e |= Integer.MIN_VALUE;
        return this.f3486f.collect(null, this);
    }
}
