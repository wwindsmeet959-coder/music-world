package q3;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class b extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f10153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f10154b;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f10153a = x509TrustManager;
        this.f10154b = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f10153a == this.f10153a;
    }

    @Override // p013d1.S
    public final List f(String str, List list) throws SSLPeerUnverifiedException {
        E2.l.e("chain", list);
        E2.l.e("hostname", str);
        try {
            List<X509Certificate> listCheckServerTrusted = this.f10154b.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            E2.l.d("x509TrustManagerExtensio…ficates, \"RSA\", hostname)", listCheckServerTrusted);
            return listCheckServerTrusted;
        } catch (CertificateException e4) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e4.getMessage());
            sSLPeerUnverifiedException.initCause(e4);
            throw sSLPeerUnverifiedException;
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f10153a);
    }
}
