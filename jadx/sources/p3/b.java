package p3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class b implements t3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f10009b;

    public b(X509TrustManager x509TrustManager, Method method) {
        this.f10008a = x509TrustManager;
        this.f10009b = method;
    }

    @Override // t3.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object objInvoke = this.f10009b.invoke(this.f10008a, x509Certificate);
            E2.l.c("null cannot be cast to non-null type java.security.cert.TrustAnchor", objInvoke);
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e4) {
            throw new AssertionError("unable to get issues and signature", e4);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return E2.l.a(this.f10008a, bVar.f10008a) && E2.l.a(this.f10009b, bVar.f10009b);
    }

    public final int hashCode() {
        return this.f10009b.hashCode() + (this.f10008a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f10008a + ", findByIssuerAndSignatureMethod=" + this.f10009b + ')';
    }
}
