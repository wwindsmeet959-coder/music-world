package u3;

import java.util.concurrent.locks.ReentrantLock;
import p013d1.AbstractC0551d;

/* JADX INFO: renamed from: u3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0838l implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f11494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11496f;

    public C0838l(u uVar, long j4) {
        E2.l.e("fileHandle", uVar);
        this.f11494d = uVar;
        this.f11495e = j4;
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        E2.l.e("source", c0834h);
        if (this.f11496f) {
            throw new IllegalStateException("closed");
        }
        u uVar = this.f11494d;
        long j5 = this.f11495e;
        uVar.getClass();
        AbstractC0551d.f(c0834h.f11489e, 0L, j4);
        long j6 = j5 + j4;
        while (j5 < j6) {
            E e4 = c0834h.f11488d;
            E2.l.b(e4);
            int iMin = (int) Math.min(j6 - j5, e4.f11452c - e4.f11451b);
            byte[] bArr = e4.f11450a;
            int i4 = e4.f11451b;
            synchronized (uVar) {
                E2.l.e("array", bArr);
                uVar.f11525h.seek(j5);
                uVar.f11525h.write(bArr, i4, iMin);
            }
            int i5 = e4.f11451b + iMin;
            e4.f11451b = i5;
            long j7 = iMin;
            j5 += j7;
            c0834h.f11489e -= j7;
            if (i5 == e4.f11452c) {
                c0834h.f11488d = e4.a();
                F.a(e4);
            }
        }
        this.f11495e += j4;
    }

    @Override // u3.H
    public final L a() {
        return L.f11463d;
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11496f) {
            return;
        }
        this.f11496f = true;
        u uVar = this.f11494d;
        ReentrantLock reentrantLock = uVar.f11524g;
        reentrantLock.lock();
        try {
            int i4 = uVar.f11523f - 1;
            uVar.f11523f = i4;
            if (i4 == 0 && uVar.f11522e) {
                reentrantLock.unlock();
                synchronized (uVar) {
                    uVar.f11525h.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
        if (this.f11496f) {
            throw new IllegalStateException("closed");
        }
        u uVar = this.f11494d;
        synchronized (uVar) {
            uVar.f11525h.getFD().sync();
        }
    }
}
