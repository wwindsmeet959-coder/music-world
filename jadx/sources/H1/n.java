package H1;

import h3.q;
import java.io.Closeable;
import java.nio.charset.Charset;
import u3.InterfaceC0836j;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Closeable {
    public abstract long b();

    public abstract q c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        i3.b.d(i());
    }

    public abstract p3.l f();

    public abstract InterfaceC0836j i();

    public String j() {
        Charset charsetA;
        InterfaceC0836j interfaceC0836jI = i();
        try {
            q qVarC = c();
            if (qVarC == null || (charsetA = qVarC.a(N2.a.f2613a)) == null) {
                charsetA = N2.a.f2613a;
            }
            String strP = interfaceC0836jI.P(i3.b.s(interfaceC0836jI, charsetA));
            android.support.v4.media.session.b.C(interfaceC0836jI, null);
            return strP;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                android.support.v4.media.session.b.C(interfaceC0836jI, th);
                throw th2;
            }
        }
    }
}
