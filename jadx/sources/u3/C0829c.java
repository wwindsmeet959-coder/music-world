package u3;

import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.IOException;
import java.io.OutputStream;
import p013d1.AbstractC0551d;

/* JADX INFO: renamed from: u3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0829c implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f11473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11474f;

    public /* synthetic */ C0829c(Object obj, Object obj2, int i4) {
        this.f11472d = i4;
        this.f11473e = obj;
        this.f11474f = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009b A[LOOP:1: B:12:0x0062->B:25:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[SYNTHETIC] */
    @Override // u3.H
    public final void O(C0834h c0834h, long j4) throws IOException {
        I i4;
        switch (this.f11472d) {
            case 0:
                E2.l.e("source", c0834h);
                AbstractC0551d.f(c0834h.f11489e, 0L, j4);
                while (true) {
                    long j5 = 0;
                    if (j4 <= 0) {
                        return;
                    }
                    E e4 = c0834h.f11488d;
                    E2.l.b(e4);
                    try {
                        try {
                            while (j5 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                j5 += (long) (e4.f11452c - e4.f11451b);
                                if (j5 >= j4) {
                                    j5 = j4;
                                    C0829c c0829c = (C0829c) this.f11474f;
                                    i4 = (I) this.f11473e;
                                    i4.h();
                                    c0829c.O(c0834h, j5);
                                    if (!i4.i()) {
                                        throw i4.k(null);
                                    }
                                    j4 -= j5;
                                } else {
                                    e4 = e4.f11455f;
                                    E2.l.b(e4);
                                }
                            }
                            c0829c.O(c0834h, j5);
                            if (!i4.i()) {
                                throw i4.k(null);
                            }
                            j4 -= j5;
                        } catch (IOException e5) {
                            if (!i4.i()) {
                                throw e5;
                            }
                            throw i4.k(e5);
                        }
                    } catch (Throwable th) {
                        i4.i();
                        throw th;
                    }
                    C0829c c0829c2 = (C0829c) this.f11474f;
                    i4 = (I) this.f11473e;
                    i4.h();
                }
                break;
            default:
                E2.l.e("source", c0834h);
                AbstractC0551d.f(c0834h.f11489e, 0L, j4);
                while (j4 > 0) {
                    ((L) this.f11474f).f();
                    E e6 = c0834h.f11488d;
                    E2.l.b(e6);
                    int iMin = (int) Math.min(j4, e6.f11452c - e6.f11451b);
                    ((OutputStream) this.f11473e).write(e6.f11450a, e6.f11451b, iMin);
                    int i5 = e6.f11451b + iMin;
                    e6.f11451b = i5;
                    long j6 = iMin;
                    j4 -= j6;
                    c0834h.f11489e -= j6;
                    if (i5 == e6.f11452c) {
                        c0834h.f11488d = e6.a();
                        F.a(e6);
                    }
                }
                return;
        }
    }

    @Override // u3.H
    public final L a() {
        switch (this.f11472d) {
            case 0:
                return (I) this.f11473e;
            default:
                return (L) this.f11474f;
        }
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f11472d) {
            case 0:
                C0829c c0829c = (C0829c) this.f11474f;
                I i4 = (I) this.f11473e;
                i4.h();
                try {
                    try {
                        c0829c.close();
                        if (i4.i()) {
                            throw i4.k(null);
                        }
                        return;
                    } catch (IOException e4) {
                        if (!i4.i()) {
                            throw e4;
                        }
                        throw i4.k(e4);
                    }
                } catch (Throwable th) {
                    i4.i();
                    throw th;
                }
            default:
                ((OutputStream) this.f11473e).close();
                return;
        }
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f11472d) {
            case 0:
                C0829c c0829c = (C0829c) this.f11474f;
                I i4 = (I) this.f11473e;
                i4.h();
                try {
                    try {
                        c0829c.flush();
                        if (i4.i()) {
                            throw i4.k(null);
                        }
                        return;
                    } catch (IOException e4) {
                        if (!i4.i()) {
                            throw e4;
                        }
                        throw i4.k(e4);
                    }
                } catch (Throwable th) {
                    i4.i();
                    throw th;
                }
            default:
                ((OutputStream) this.f11473e).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f11472d) {
            case 0:
                return "AsyncTimeout.sink(" + ((C0829c) this.f11474f) + ')';
            default:
                return "sink(" + ((OutputStream) this.f11473e) + ')';
        }
    }
}
