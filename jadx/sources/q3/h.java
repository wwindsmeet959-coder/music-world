package q3;

import I0.E;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class h implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f10164a = new g();

    @Override // q3.n
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // q3.n
    public final String b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : E2.l.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // q3.n
    public final boolean c() {
        boolean z3 = p3.e.f10022d;
        return p3.e.f10022d;
    }

    @Override // q3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        E2.l.e("protocols", list);
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            p3.n nVar = p3.n.f10053a;
            parameters.setApplicationProtocols((String[]) E.h(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
