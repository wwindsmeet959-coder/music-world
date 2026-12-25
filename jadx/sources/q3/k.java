package q3;

import I0.E;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f10168a = new j();

    @Override // q3.n
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // q3.n
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // q3.n
    public final boolean c() {
        boolean z3 = p3.h.f10025d;
        return p3.h.f10025d;
    }

    @Override // q3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        E2.l.e("protocols", list);
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            p3.n nVar = p3.n.f10053a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) E.h(list).toArray(new String[0]));
        }
    }
}
