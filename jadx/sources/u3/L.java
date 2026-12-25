package u3;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f11463d = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11466c;

    public L a() {
        this.f11464a = false;
        return this;
    }

    public L b() {
        this.f11466c = 0L;
        return this;
    }

    public long c() {
        if (this.f11464a) {
            return this.f11465b;
        }
        throw new IllegalStateException("No deadline");
    }

    public L d(long j4) {
        this.f11464a = true;
        this.f11465b = j4;
        return this;
    }

    public boolean e() {
        return this.f11464a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f11464a && this.f11465b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public L g(long j4, TimeUnit timeUnit) {
        E2.l.e("unit", timeUnit);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("timeout < 0: ", j4).toString());
        }
        this.f11466c = timeUnit.toNanos(j4);
        return this;
    }
}
