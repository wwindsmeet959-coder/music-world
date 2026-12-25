package I1;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f1824d;

    public j(e eVar) {
        this.f1824d = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1824d.close();
    }
}
