package J;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends T.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1908c;

    public I0(float f4) {
        this.f1908c = f4;
    }

    @Override // T.A
    public final void a(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", a3);
        this.f1908c = ((I0) a3).f1908c;
    }

    @Override // T.A
    public final T.A b() {
        return new I0(this.f1908c);
    }
}
