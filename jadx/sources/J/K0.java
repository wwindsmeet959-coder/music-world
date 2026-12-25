package J;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends T.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1911c;

    public K0(long j4) {
        this.f1911c = j4;
    }

    @Override // T.A
    public final void a(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord", a3);
        this.f1911c = ((K0) a3).f1911c;
    }

    @Override // T.A
    public final T.A b() {
        return new K0(this.f1911c);
    }
}
