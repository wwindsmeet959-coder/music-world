package U2;

/* JADX INFO: loaded from: classes.dex */
public final class y implements p079u2.d, w2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p079u2.d f3654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p079u2.i f3655e;

    public y(p079u2.d dVar, p079u2.i iVar) {
        this.f3654d = dVar;
        this.f3655e = iVar;
    }

    @Override // w2.d
    public final w2.d getCallerFrame() {
        p079u2.d dVar = this.f3654d;
        if (dVar instanceof w2.d) {
            return (w2.d) dVar;
        }
        return null;
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return this.f3655e;
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        this.f3654d.resumeWith(obj);
    }
}
