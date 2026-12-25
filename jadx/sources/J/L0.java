package J;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends T.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1915c;

    public L0(Object obj) {
        this.f1915c = obj;
    }

    @Override // T.A
    public final void a(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>", a3);
        this.f1915c = ((L0) a3).f1915c;
    }

    @Override // T.A
    public final T.A b() {
        return new L0(this.f1915c);
    }
}
