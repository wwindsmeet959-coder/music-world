package H1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Y2.i f1456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f1458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1459h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, w2.c cVar) {
        super(cVar);
        this.f1458g = eVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f1457f = obj;
        this.f1459h |= Integer.MIN_VALUE;
        return this.f1458g.a(this);
    }
}
