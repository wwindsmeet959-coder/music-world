package u3;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface H extends Closeable, Flushable {
    void O(C0834h c0834h, long j4);

    L a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
