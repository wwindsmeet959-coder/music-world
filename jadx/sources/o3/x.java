package o3;

import androidx.media3.common.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import p053o.AbstractC0649j;
import u3.C;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f9713i = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f9714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834h f9715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f9718h;

    public x(C c4) {
        E2.l.e("sink", c4);
        this.f9714d = c4;
        C0834h c0834h = new C0834h();
        this.f9715e = c0834h;
        this.f9716f = 16384;
        this.f9718h = new d(c0834h);
    }

    public final synchronized void b(A a3) {
        try {
            E2.l.e("peerSettings", a3);
            if (this.f9717g) {
                throw new IOException("closed");
            }
            int i4 = this.f9716f;
            int i5 = a3.f9586a;
            if ((i5 & 32) != 0) {
                i4 = a3.f9587b[5];
            }
            this.f9716f = i4;
            if (((i5 & 2) != 0 ? a3.f9587b[1] : -1) != -1) {
                d dVar = this.f9718h;
                int i6 = (i5 & 2) != 0 ? a3.f9587b[1] : -1;
                dVar.getClass();
                int iMin = Math.min(i6, 16384);
                int i7 = dVar.f9609e;
                if (i7 != iMin) {
                    if (iMin < i7) {
                        dVar.f9607c = Math.min(dVar.f9607c, iMin);
                    }
                    dVar.f9608d = true;
                    dVar.f9609e = iMin;
                    int i8 = dVar.f9613i;
                    if (iMin < i8) {
                        if (iMin == 0) {
                            C0669b[] c0669bArr = dVar.f9610f;
                            p067r2.k.F(c0669bArr, 0, c0669bArr.length);
                            dVar.f9611g = dVar.f9610f.length - 1;
                            dVar.f9612h = 0;
                            dVar.f9613i = 0;
                        } else {
                            dVar.a(i8 - iMin);
                        }
                    }
                }
            }
            f(0, 0, 4, 1);
            this.f9714d.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z3, int i4, C0834h c0834h, int i5) {
        if (this.f9717g) {
            throw new IOException("closed");
        }
        f(i4, i5, 0, z3 ? 1 : 0);
        if (i5 > 0) {
            E2.l.b(c0834h);
            this.f9714d.O(c0834h, i5);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f9717g = true;
        this.f9714d.close();
    }

    public final void f(int i4, int i5, int i6, int i7) {
        Level level = Level.FINE;
        Logger logger = f9713i;
        if (logger.isLoggable(level)) {
            logger.fine(f.a(false, i4, i5, i6, i7));
        }
        if (i5 > this.f9716f) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f9716f + ": " + i5).toString());
        }
        if ((Integer.MIN_VALUE & i4) != 0) {
            throw new IllegalArgumentException(B.j.g(i4, "reserved bit set: ").toString());
        }
        byte[] bArr = i3.b.f8574a;
        C c4 = this.f9714d;
        E2.l.e("<this>", c4);
        c4.w((i5 >>> 16) & 255);
        c4.w((i5 >>> 8) & 255);
        c4.w(i5 & 255);
        c4.w(i6 & 255);
        c4.w(i7 & 255);
        c4.f(i4 & Log.LOG_LEVEL_OFF);
    }

    public final synchronized void flush() {
        if (this.f9717g) {
            throw new IOException("closed");
        }
        this.f9714d.flush();
    }

    public final synchronized void i(byte[] bArr, int i4, int i5) {
        B.j.s(i5, "errorCode");
        if (this.f9717g) {
            throw new IOException("closed");
        }
        if (AbstractC0649j.b(i5) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        f(0, bArr.length + 8, 7, 0);
        this.f9714d.f(i4);
        this.f9714d.f(AbstractC0649j.b(i5));
        if (bArr.length != 0) {
            C c4 = this.f9714d;
            if (c4.f11446f) {
                throw new IllegalStateException("closed");
            }
            c4.f11445e.W(bArr, 0, bArr.length);
            c4.b();
        }
        this.f9714d.flush();
    }

    public final synchronized void j(boolean z3, int i4, ArrayList arrayList) {
        if (this.f9717g) {
            throw new IOException("closed");
        }
        this.f9718h.d(arrayList);
        long j4 = this.f9715e.f11489e;
        long jMin = Math.min(this.f9716f, j4);
        int i5 = j4 == jMin ? 4 : 0;
        if (z3) {
            i5 |= 1;
        }
        f(i4, (int) jMin, 1, i5);
        this.f9714d.O(this.f9715e, jMin);
        if (j4 > jMin) {
            long j5 = j4 - jMin;
            while (j5 > 0) {
                long jMin2 = Math.min(this.f9716f, j5);
                j5 -= jMin2;
                f(i4, (int) jMin2, 9, j5 == 0 ? 4 : 0);
                this.f9714d.O(this.f9715e, jMin2);
            }
        }
    }

    public final synchronized void k(int i4, int i5, boolean z3) {
        if (this.f9717g) {
            throw new IOException("closed");
        }
        f(0, 8, 6, z3 ? 1 : 0);
        this.f9714d.f(i4);
        this.f9714d.f(i5);
        this.f9714d.flush();
    }

    public final synchronized void n(int i4, int i5) {
        B.j.s(i5, "errorCode");
        if (this.f9717g) {
            throw new IOException("closed");
        }
        if (AbstractC0649j.b(i5) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        f(i4, 4, 3, 0);
        this.f9714d.f(AbstractC0649j.b(i5));
        this.f9714d.flush();
    }

    public final synchronized void u(int i4, long j4) {
        if (this.f9717g) {
            throw new IOException("closed");
        }
        if (j4 == 0 || j4 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j4).toString());
        }
        f(i4, 4, 8, 0);
        this.f9714d.f((int) j4);
        this.f9714d.flush();
    }
}
