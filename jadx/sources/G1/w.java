package G1;

/* JADX INFO: loaded from: classes.dex */
public final class w extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p pVar, p079u2.d dVar) {
        super(dVar);
        this.f1388f = pVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f1386d = obj;
        this.f1387e |= Integer.MIN_VALUE;
        return this.f1388f.emit(null, this);
    }
}
