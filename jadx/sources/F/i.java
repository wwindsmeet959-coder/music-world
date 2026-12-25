package F;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f941g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, w2.c cVar) {
        super(cVar);
        this.f940f = pVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f939e = obj;
        this.f941g |= Integer.MIN_VALUE;
        return this.f940f.a(this);
    }
}
