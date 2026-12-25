package T2;

/* JADX INFO: renamed from: T2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0201o extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C.J f3499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C.J f3502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3503h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0201o(C.J j4, p079u2.d dVar) {
        super(dVar);
        this.f3502g = j4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3500e = obj;
        this.f3501f |= Integer.MIN_VALUE;
        return this.f3502g.emit(null, this);
    }
}
