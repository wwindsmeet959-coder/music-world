package I1;

import java.io.EOFException;
import java.io.IOException;
import u3.C0834h;
import u3.H;
import u3.p;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f1822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1823f;

    public i(H h4, b bVar) {
        super(h4);
        this.f1822e = bVar;
    }

    @Override // u3.p, u3.H
    public final void O(C0834h c0834h, long j4) throws EOFException {
        if (this.f1823f) {
            c0834h.S(j4);
            return;
        }
        try {
            super.O(c0834h, j4);
        } catch (IOException e4) {
            this.f1823f = true;
            this.f1822e.invoke(e4);
        }
    }

    @Override // u3.p, u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e4) {
            this.f1823f = true;
            this.f1822e.invoke(e4);
        }
    }

    @Override // u3.p, u3.H, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e4) {
            this.f1823f = true;
            this.f1822e.invoke(e4);
        }
    }
}
