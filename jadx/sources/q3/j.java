package q3;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {
    @Override // q3.l
    public final boolean a(SSLSocket sSLSocket) {
        boolean z3 = p3.h.f10025d;
        return p3.f.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // q3.l
    public final n b(SSLSocket sSLSocket) {
        return new k();
    }
}
