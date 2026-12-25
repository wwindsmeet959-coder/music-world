package q3;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f10169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f10170b;

    public m(l lVar) {
        this.f10169a = lVar;
    }

    @Override // q3.n
    public final boolean a(SSLSocket sSLSocket) {
        return this.f10169a.a(sSLSocket);
    }

    @Override // q3.n
    public final String b(SSLSocket sSLSocket) {
        n nVarE = e(sSLSocket);
        if (nVarE != null) {
            return nVarE.b(sSLSocket);
        }
        return null;
    }

    @Override // q3.n
    public final boolean c() {
        return true;
    }

    @Override // q3.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        E2.l.e("protocols", list);
        n nVarE = e(sSLSocket);
        if (nVarE != null) {
            nVarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized n e(SSLSocket sSLSocket) {
        try {
            if (this.f10170b == null && this.f10169a.a(sSLSocket)) {
                this.f10170b = this.f10169a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10170b;
    }
}
