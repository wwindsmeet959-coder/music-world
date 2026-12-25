package T2;

/* JADX INFO: renamed from: T2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0187a extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U2.t f3455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A.G f3457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3458g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0187a(A.G g4, p079u2.d dVar) {
        super(dVar);
        this.f3457f = g4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3456e = obj;
        this.f3458g |= Integer.MIN_VALUE;
        return this.f3457f.collect(null, this);
    }
}
