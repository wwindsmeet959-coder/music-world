package G1;

/* JADX INFO: loaded from: classes.dex */
public final class o extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, p079u2.d dVar) {
        super(dVar);
        this.f1358f = pVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f1356d = obj;
        this.f1357e |= Integer.MIN_VALUE;
        return this.f1358f.emit(null, this);
    }
}
