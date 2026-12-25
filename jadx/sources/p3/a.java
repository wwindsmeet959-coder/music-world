package p3;

import I0.E;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class a extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f10006d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10007c;

    static {
        f10006d = E.n() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        q3.n[] nVarArr = {(!E.n() || Build.VERSION.SDK_INT < 29) ? null : new q3.a(), new q3.m(q3.f.f10158f), new q3.m(q3.k.f10168a), new q3.m(q3.h.f10164a)};
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 4; i4++) {
            q3.n nVar = nVarArr[i4];
            if (nVar != null) {
                arrayList.add(nVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((q3.n) obj).c()) {
                arrayList2.add(obj);
            }
        }
        this.f10007c = arrayList2;
    }

    @Override // p3.n
    public final S b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        q3.b bVar = x509TrustManagerExtensions != null ? new q3.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new t3.a(c(x509TrustManager));
    }

    @Override // p3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        E2.l.e("protocols", list);
        Iterator it = this.f10007c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((q3.n) next).a(sSLSocket));
        q3.n nVar = (q3.n) next;
        if (nVar != null) {
            nVar.d(sSLSocket, str, list);
        }
    }

    @Override // p3.n
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f10007c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((q3.n) next).a(sSLSocket));
        q3.n nVar = (q3.n) next;
        if (nVar != null) {
            return nVar.b(sSLSocket);
        }
        return null;
    }

    @Override // p3.n
    public final boolean h(String str) {
        E2.l.e("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
