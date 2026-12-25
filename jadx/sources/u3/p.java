package u3;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f11509d;

    public p(H h4) {
        E2.l.e("delegate", h4);
        this.f11509d = h4;
    }

    @Override // u3.H
    public void O(C0834h c0834h, long j4) {
        E2.l.e("source", c0834h);
        this.f11509d.O(c0834h, j4);
    }

    @Override // u3.H
    public final L a() {
        return this.f11509d.a();
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11509d.close();
    }

    @Override // u3.H, java.io.Flushable
    public void flush() {
        this.f11509d.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f11509d + ')';
    }
}
