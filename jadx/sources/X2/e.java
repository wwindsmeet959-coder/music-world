package X2;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f5283g;

    static {
        int i4 = k.f5291c;
        int i5 = k.f5292d;
        long j4 = k.f5293e;
        String str = k.f5289a;
        e eVar = new e();
        eVar.f5285f = new c(i4, i5, j4, str);
        f5283g = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return "Dispatchers.Default";
    }
}
