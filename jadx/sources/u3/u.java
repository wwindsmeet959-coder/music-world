package u3;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f11524g = new ReentrantLock();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RandomAccessFile f11525h;

    public u(boolean z3, RandomAccessFile randomAccessFile) {
        this.f11521d = z3;
        this.f11525h = randomAccessFile;
    }

    public static C0838l b(u uVar) {
        if (!uVar.f11521d) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = uVar.f11524g;
        reentrantLock.lock();
        try {
            if (uVar.f11522e) {
                throw new IllegalStateException("closed");
            }
            uVar.f11523f++;
            reentrantLock.unlock();
            return new C0838l(uVar, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long c() {
        long length;
        ReentrantLock reentrantLock = this.f11524g;
        reentrantLock.lock();
        try {
            if (this.f11522e) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f11525h.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f11524g;
        reentrantLock.lock();
        try {
            if (this.f11522e) {
                reentrantLock.unlock();
                return;
            }
            this.f11522e = true;
            if (this.f11523f != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f11525h.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final C0839m f(long j4) {
        ReentrantLock reentrantLock = this.f11524g;
        reentrantLock.lock();
        try {
            if (this.f11522e) {
                throw new IllegalStateException("closed");
            }
            this.f11523f++;
            reentrantLock.unlock();
            return new C0839m(this, j4);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.f11521d) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f11524g;
        reentrantLock.lock();
        try {
            if (this.f11522e) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f11525h.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
