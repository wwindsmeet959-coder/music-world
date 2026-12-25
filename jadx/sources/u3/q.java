package u3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class q implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f11510d;

    public q(J j4) {
        E2.l.e("delegate", j4);
        this.f11510d = j4;
    }

    @Override // u3.J
    public final L a() {
        return this.f11510d.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11510d.close();
    }

    @Override // u3.J
    public long m(C0834h c0834h, long j4) {
        E2.l.e("sink", c0834h);
        return this.f11510d.m(c0834h, j4);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f11510d + ')';
    }
}
