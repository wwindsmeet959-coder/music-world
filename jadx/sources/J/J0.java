package J;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends T.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1909c;

    public J0(int i4) {
        this.f1909c = i4;
    }

    @Override // T.A
    public final void a(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord", a3);
        this.f1909c = ((J0) a3).f1909c;
    }

    @Override // T.A
    public final T.A b() {
        return new J0(this.f1909c);
    }
}
