package p092y1;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    boolean D();

    void F();

    void H();

    Cursor N(String str);

    void d();

    void e();

    void g(String str);

    boolean isOpen();

    e p(String str);

    Cursor q(d dVar);

    Cursor r(d dVar, CancellationSignal cancellationSignal);

    boolean y();
}
