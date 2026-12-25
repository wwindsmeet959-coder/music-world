package q3;

import N2.v;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {
    @Override // q3.l
    public final boolean a(SSLSocket sSLSocket) {
        return v.s0(sSLSocket.getClass().getName(), false, "com.google.android.gms.org.conscrypt.");
    }

    @Override // q3.l
    public final n b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new f(superclass);
    }
}
