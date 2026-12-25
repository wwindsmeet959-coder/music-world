package p3;

import h3.t;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f10030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f10031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f10032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f10033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f10034g;

    public j(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f10030c = method;
        this.f10031d = method2;
        this.f10032e = method3;
        this.f10033f = cls;
        this.f10034g = cls2;
    }

    @Override // p3.n
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f10032e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e4) {
            throw new AssertionError("failed to remove ALPN", e4);
        } catch (InvocationTargetException e5) {
            throw new AssertionError("failed to remove ALPN", e5);
        }
    }

    @Override // p3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        E2.l.e("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((t) obj) != t.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p067r2.n.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((t) it.next()).f8329d);
        }
        try {
            this.f10030c.invoke(null, sSLSocket, Proxy.newProxyInstance(n.class.getClassLoader(), new Class[]{this.f10033f, this.f10034g}, new i(arrayList2)));
        } catch (IllegalAccessException e4) {
            throw new AssertionError("failed to set ALPN", e4);
        } catch (InvocationTargetException e5) {
            throw new AssertionError("failed to set ALPN", e5);
        }
    }

    @Override // p3.n
    public final String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f10031d.invoke(null, sSLSocket));
            E2.l.c("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider", invocationHandler);
            i iVar = (i) invocationHandler;
            boolean z3 = iVar.f10028b;
            if (!z3 && iVar.f10029c == null) {
                n.i("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null, 4);
                return null;
            }
            if (z3) {
                return null;
            }
            return iVar.f10029c;
        } catch (IllegalAccessException e4) {
            throw new AssertionError("failed to get ALPN selected protocol", e4);
        } catch (InvocationTargetException e5) {
            throw new AssertionError("failed to get ALPN selected protocol", e5);
        }
    }
}
