package A0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f144g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, w2.c cVar) {
        super(cVar);
        this.f143f = kVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f142e = obj;
        this.f144g |= Integer.MIN_VALUE;
        return this.f143f.b(0.0f, this);
    }
}
