package q3;

import I0.E;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public class f implements n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f10158f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f10160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f10161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f10162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f10163e;

    public f(Class cls) throws NoSuchMethodException {
        this.f10159a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        E2.l.d("sslSocketClass.getDeclar…:class.javaPrimitiveType)", declaredMethod);
        this.f10160b = declaredMethod;
        this.f10161c = cls.getMethod("setHostname", String.class);
        this.f10162d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f10163e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // q3.n
    public final boolean a(SSLSocket sSLSocket) {
        return this.f10159a.isInstance(sSLSocket);
    }

    @Override // q3.n
    public final String b(SSLSocket sSLSocket) {
        if (!this.f10159a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f10162d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, N2.a.f2613a);
            }
            return null;
        } catch (IllegalAccessException e4) {
            throw new AssertionError(e4);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if ((cause instanceof NullPointerException) && E2.l.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e5);
        }
    }

    @Override // q3.n
    public final boolean c() {
        boolean z3 = p3.c.f10010e;
        return p3.c.f10010e;
    }

    @Override // q3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        E2.l.e("protocols", list);
        if (this.f10159a.isInstance(sSLSocket)) {
            try {
                this.f10160b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f10161c.invoke(sSLSocket, str);
                }
                Method method = this.f10163e;
                p3.n nVar = p3.n.f10053a;
                method.invoke(sSLSocket, E.i(list));
            } catch (IllegalAccessException e4) {
                throw new AssertionError(e4);
            } catch (InvocationTargetException e5) {
                throw new AssertionError(e5);
            }
        }
    }
}
