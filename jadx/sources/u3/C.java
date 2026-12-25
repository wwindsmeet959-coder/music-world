package u3;

import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0835i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f11444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834h f11445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11446f;

    public C(H h4) {
        E2.l.e("sink", h4);
        this.f11444d = h4;
        this.f11445e = new C0834h();
    }

    @Override // u3.InterfaceC0835i
    public final InterfaceC0835i K(String str) {
        E2.l.e("string", str);
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        this.f11445e.c0(str);
        b();
        return this;
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        E2.l.e("source", c0834h);
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        this.f11445e.O(c0834h, j4);
        b();
    }

    @Override // u3.H
    public final L a() {
        return this.f11444d.a();
    }

    public final InterfaceC0835i b() {
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        C0834h c0834h = this.f11445e;
        long jB = c0834h.b();
        if (jB > 0) {
            this.f11444d.O(c0834h, jB);
        }
        return this;
    }

    public final InterfaceC0835i c(long j4) {
        boolean z3;
        byte[] bArr;
        long j5 = j4;
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        C0834h c0834h = this.f11445e;
        c0834h.getClass();
        long j6 = 0;
        if (j5 == 0) {
            c0834h.Y(48);
        } else {
            int i4 = 1;
            if (j5 < 0) {
                j5 = -j5;
                if (j5 < 0) {
                    c0834h.c0("-9223372036854775808");
                } else {
                    z3 = true;
                }
            } else {
                z3 = false;
            }
            if (j5 < 100000000) {
                if (j5 < Renderer.DEFAULT_DURATION_TO_PROGRESS_US) {
                    if (j5 >= 100) {
                        i4 = j5 < 1000 ? 3 : 4;
                    } else if (j5 >= 10) {
                        i4 = 2;
                    }
                } else if (j5 < 1000000) {
                    i4 = j5 < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US ? 5 : 6;
                } else {
                    i4 = j5 < 10000000 ? 7 : 8;
                }
            } else if (j5 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US) {
                if (j5 < 10000000000L) {
                    i4 = j5 < androidx.media3.common.C.NANOS_PER_SECOND ? 9 : 10;
                } else {
                    i4 = j5 < 100000000000L ? 11 : 12;
                }
            } else if (j5 < 1000000000000000L) {
                if (j5 < 10000000000000L) {
                    i4 = 13;
                } else {
                    i4 = j5 < 100000000000000L ? 14 : 15;
                }
            } else if (j5 < 100000000000000000L) {
                i4 = j5 < 10000000000000000L ? 16 : 17;
            } else {
                i4 = j5 < 1000000000000000000L ? 18 : 19;
            }
            if (z3) {
                i4++;
            }
            E eU = c0834h.U(i4);
            int i5 = eU.f11452c + i4;
            while (true) {
                bArr = eU.f11450a;
                if (j5 == j6) {
                    break;
                }
                long j7 = 10;
                i5--;
                bArr[i5] = v3.a.f12127a[(int) (j5 % j7)];
                j5 /= j7;
                j6 = 0;
            }
            if (z3) {
                bArr[i5 - 1] = 45;
            }
            eU.f11452c += i4;
            c0834h.f11489e += (long) i4;
        }
        b();
        return this;
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        H h4 = this.f11444d;
        if (this.f11446f) {
            return;
        }
        C0834h c0834h = this.f11445e;
        long j4 = c0834h.f11489e;
        if (j4 > 0) {
            h4.O(c0834h, j4);
        }
        th = null;
        try {
            h4.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f11446f = true;
        if (th != null) {
            throw th;
        }
    }

    public final InterfaceC0835i f(int i4) {
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        this.f11445e.a0(i4);
        b();
        return this;
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        C0834h c0834h = this.f11445e;
        long j4 = c0834h.f11489e;
        H h4 = this.f11444d;
        if (j4 > 0) {
            h4.O(c0834h, j4);
        }
        h4.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f11446f;
    }

    public final String toString() {
        return "buffer(" + this.f11444d + ')';
    }

    @Override // u3.InterfaceC0835i
    public final InterfaceC0835i w(int i4) {
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        this.f11445e.Y(i4);
        b();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        E2.l.e("source", byteBuffer);
        if (this.f11446f) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f11445e.write(byteBuffer);
        b();
        return iWrite;
    }
}
