package T2;

/* JADX INFO: renamed from: T2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0189c extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0190d f3461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3462f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0189c(C0190d c0190d, p079u2.d dVar) {
        super(dVar);
        this.f3461e = c0190d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3460d = obj;
        this.f3462f |= Integer.MIN_VALUE;
        return this.f3461e.emit(null, this);
    }
}
