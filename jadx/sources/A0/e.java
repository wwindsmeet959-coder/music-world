package A0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public P0.i f121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f126k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, w2.c cVar) {
        super(cVar);
        this.f125j = hVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f124i = obj;
        this.f126k |= Integer.MIN_VALUE;
        return h.a(this.f125j, null, null, this);
    }
}
