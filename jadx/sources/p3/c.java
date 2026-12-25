package p3;

import I0.E;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p013d1.S;
import q3.o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f10010e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q3.i f10012d;

    static {
        boolean z3 = false;
        if (E.n() && Build.VERSION.SDK_INT < 30) {
            z3 = true;
        }
        f10010e = z3;
    }

    public c() throws NoSuchMethodException {
        o oVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            oVar = new o(cls);
        } catch (Exception e4) {
            n.f10053a.getClass();
            n.i("unable to load android socket classes", e4, 5);
            oVar = null;
        }
        q3.n[] nVarArr = {oVar, new q3.m(q3.f.f10158f), new q3.m(q3.k.f10168a), new q3.m(q3.h.f10164a)};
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
        this.f10011c = arrayList2;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f10012d = new q3.i(method3, method2, method);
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
    public final t3.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // p3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        E2.l.e("protocols", list);
        Iterator it = this.f10011c.iterator();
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i4) throws IOException {
        E2.l.e("address", inetSocketAddress);
        try {
            socket.connect(inetSocketAddress, i4);
        } catch (ClassCastException e4) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e4;
            }
            throw new IOException("Exception in connect", e4);
        }
    }

    @Override // p3.n
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f10011c.iterator();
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
    public final Object g() {
        q3.i iVar = this.f10012d;
        iVar.getClass();
        Method method = iVar.f10165a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, null);
            Method method2 = iVar.f10166b;
            E2.l.b(method2);
            method2.invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p3.n
    public final boolean h(String str) {
        E2.l.e("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // p3.n
    public final void j(String str, Object obj) {
        E2.l.e("message", str);
        q3.i iVar = this.f10012d;
        iVar.getClass();
        if (obj != null) {
            try {
                Method method = iVar.f10167c;
                E2.l.b(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        n.i(str, null, 5);
    }
}
