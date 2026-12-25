package n3;

import E2.l;
import l3.m;
import u3.C;
import u3.C0834h;
import u3.H;
import u3.L;
import u3.r;

/* JADX INFO: loaded from: classes.dex */
public final class c implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f9142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f9144f;

    public c(m mVar) {
        this.f9144f = mVar;
        this.f9142d = new r(((C) mVar.f8923e).f11444d.a());
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        l.e("source", c0834h);
        if (this.f9143e) {
            throw new IllegalStateException("closed");
        }
        if (j4 == 0) {
            return;
        }
        m mVar = this.f9144f;
        C c4 = (C) mVar.f8923e;
        if (c4.f11446f) {
            throw new IllegalStateException("closed");
        }
        c4.f11445e.Z(j4);
        c4.b();
        C c5 = (C) mVar.f8923e;
        c5.K("\r\n");
        c5.O(c0834h, j4);
        c5.K("\r\n");
    }

    @Override // u3.H
    public final L a() {
        return this.f9142d;
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f9143e) {
            return;
        }
        this.f9143e = true;
        ((C) this.f9144f.f8923e).K("0\r\n\r\n");
        m mVar = this.f9144f;
        r rVar = this.f9142d;
        mVar.getClass();
        L l4 = rVar.f11511e;
        rVar.f11511e = L.f11463d;
        l4.a();
        l4.b();
        this.f9144f.f8919a = 3;
    }

    @Override // u3.H, java.io.Flushable
    public final synchronized void flush() {
        if (this.f9143e) {
            return;
        }
        ((C) this.f9144f.f8923e).flush();
    }
}
