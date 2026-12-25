package u3;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: u3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0839m implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f11497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11499f;

    public C0839m(u uVar, long j4) {
        E2.l.e("fileHandle", uVar);
        this.f11497d = uVar;
        this.f11498e = j4;
    }

    @Override // u3.J
    public final L a() {
        return L.f11463d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11499f) {
            return;
        }
        this.f11499f = true;
        u uVar = this.f11497d;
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

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) {
        long j5;
        long j6;
        int i4;
        int i5;
        E2.l.e("sink", c0834h);
        if (this.f11499f) {
            throw new IllegalStateException("closed");
        }
        u uVar = this.f11497d;
        long j7 = this.f11498e;
        uVar.getClass();
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        long j8 = j4 + j7;
        long j9 = j7;
        while (true) {
            if (j9 < j8) {
                E eU = c0834h.U(1);
                byte[] bArr = eU.f11450a;
                int i6 = eU.f11452c;
                int iMin = (int) Math.min(j8 - j9, 8192 - i6);
                synchronized (uVar) {
                    E2.l.e("array", bArr);
                    uVar.f11525h.seek(j9);
                    i4 = 0;
                    while (true) {
                        if (i4 < iMin) {
                            int i7 = uVar.f11525h.read(bArr, i6, iMin - i4);
                            if (i7 != -1) {
                                i4 += i7;
                            } else if (i4 == 0) {
                                i5 = -1;
                                i4 = -1;
                            }
                        }
                        i5 = -1;
                    }
                }
                if (i4 == i5) {
                    if (eU.f11451b == eU.f11452c) {
                        c0834h.f11488d = eU.a();
                        F.a(eU);
                    }
                    if (j7 == j9) {
                        j6 = -1;
                        j5 = -1;
                        break;
                    }
                } else {
                    eU.f11452c += i4;
                    long j10 = i4;
                    j9 += j10;
                    c0834h.f11489e += j10;
                }
            }
            j5 = j9 - j7;
            j6 = -1;
            break;
        }
        if (j5 != j6) {
            this.f11498e += j5;
        }
        return j5;
    }
}
