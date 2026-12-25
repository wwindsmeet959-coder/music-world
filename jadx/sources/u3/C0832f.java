package u3;

import java.io.EOFException;

/* JADX INFO: renamed from: u3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0832f implements H {
    @Override // u3.H
    public final void O(C0834h c0834h, long j4) throws EOFException {
        E2.l.e("source", c0834h);
        c0834h.S(j4);
    }

    @Override // u3.H
    public final L a() {
        return L.f11463d;
    }

    @Override // u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
    }
}
