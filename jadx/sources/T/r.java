package T;

/* JADX INFO: loaded from: classes.dex */
public final class r extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N.c f3310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3312e;

    public r(N.c cVar) {
        this.f3310c = cVar;
    }

    @Override // T.A
    public final void a(A a3) {
        synchronized (u.f3317a) {
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>", a3);
            this.f3310c = ((r) a3).f3310c;
            this.f3311d = ((r) a3).f3311d;
            this.f3312e = ((r) a3).f3312e;
        }
    }

    @Override // T.A
    public final A b() {
        return new r(this.f3310c);
    }
}
