package n3;

import E2.l;
import l3.m;
import u3.C;
import u3.C0834h;
import u3.H;
import u3.L;
import u3.r;

/* JADX INFO: loaded from: classes.dex */
public final class f implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f9151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f9153f;

    public f(m mVar) {
        this.f9153f = mVar;
        this.f9151d = new r(((C) mVar.f8923e).f11444d.a());
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        l.e("source", c0834h);
        if (this.f9152e) {
            throw new IllegalStateException("closed");
        }
        i3.b.c(c0834h.f11489e, 0L, j4);
        ((C) this.f9153f.f8923e).O(c0834h, j4);
    }

    @Override // u3.H
    public final L a() {
        return this.f9151d;
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9152e) {
            return;
        }
        this.f9152e = true;
        m mVar = this.f9153f;
        mVar.getClass();
        r rVar = this.f9151d;
        L l4 = rVar.f11511e;
        rVar.f11511e = L.f11463d;
        l4.a();
        l4.b();
        mVar.f8919a = 3;
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
        if (this.f9152e) {
            return;
        }
        ((C) this.f9153f.f8923e).flush();
    }
}
