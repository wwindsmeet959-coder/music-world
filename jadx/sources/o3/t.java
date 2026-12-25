package o3;

import androidx.media3.session.legacy.PlaybackStateCompat;
import u3.C0834h;
import u3.H;
import u3.L;

/* JADX INFO: loaded from: classes.dex */
public final class t implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834h f9689e = new C0834h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f9691g;

    public t(w wVar, boolean z3) {
        this.f9691g = wVar;
        this.f9688d = z3;
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        E2.l.e("source", c0834h);
        byte[] bArr = i3.b.f8574a;
        C0834h c0834h2 = this.f9689e;
        c0834h2.O(c0834h, j4);
        while (c0834h2.f11489e >= PlaybackStateCompat.ACTION_PREPARE) {
            b(false);
        }
    }

    @Override // u3.H
    public final L a() {
        return this.f9691g.f9710l;
    }

    public final void b(boolean z3) {
        long jMin;
        boolean z4;
        w wVar = this.f9691g;
        synchronized (wVar) {
            wVar.f9710l.h();
            while (wVar.f9703e >= wVar.f9704f && !this.f9688d && !this.f9690f) {
                try {
                    synchronized (wVar) {
                        int i4 = wVar.f9711m;
                        if (i4 != 0) {
                            break;
                        } else {
                            wVar.k();
                        }
                    }
                } catch (Throwable th) {
                    wVar.f9710l.k();
                    throw th;
                }
            }
            wVar.f9710l.k();
            wVar.b();
            jMin = Math.min(wVar.f9704f - wVar.f9703e, this.f9689e.f11489e);
            wVar.f9703e += jMin;
            z4 = z3 && jMin == this.f9689e.f11489e;
        }
        this.f9691g.f9710l.h();
        try {
            w wVar2 = this.f9691g;
            wVar2.f9700b.k(wVar2.f9699a, z4, this.f9689e, jMin);
        } finally {
            this.f9691g.f9710l.k();
        }
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        w wVar = this.f9691g;
        byte[] bArr = i3.b.f8574a;
        synchronized (wVar) {
            if (this.f9690f) {
                return;
            }
            synchronized (wVar) {
                z3 = wVar.f9711m == 0;
            }
            w wVar2 = this.f9691g;
            if (!wVar2.f9708j.f9688d) {
                if (this.f9689e.f11489e > 0) {
                    while (this.f9689e.f11489e > 0) {
                        b(true);
                    }
                } else if (z3) {
                    wVar2.f9700b.k(wVar2.f9699a, true, null, 0L);
                }
            }
            synchronized (this.f9691g) {
                this.f9690f = true;
            }
            this.f9691g.f9700b.flush();
            this.f9691g.a();
        }
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
        w wVar = this.f9691g;
        byte[] bArr = i3.b.f8574a;
        synchronized (wVar) {
            wVar.b();
        }
        while (this.f9689e.f11489e > 0) {
            b(false);
            this.f9691g.f9700b.flush();
        }
    }
}
