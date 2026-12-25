package w2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p079u2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f12226d = new b();

    @Override // p079u2.d
    public final p079u2.i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
