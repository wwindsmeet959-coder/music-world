package I1;

import N2.l;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f1800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f1802f;

    public e(h hVar, d dVar) {
        this.f1802f = hVar;
        this.f1800d = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f1801e) {
            return;
        }
        this.f1801e = true;
        h hVar = this.f1802f;
        synchronized (hVar) {
            d dVar = this.f1800d;
            int i4 = dVar.f1798h - 1;
            dVar.f1798h = i4;
            if (i4 == 0 && dVar.f1796f) {
                l lVar = h.f1805t;
                hVar.A(dVar);
            }
        }
    }
}
