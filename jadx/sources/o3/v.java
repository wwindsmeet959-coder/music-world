package o3;

import java.net.SocketTimeoutException;
import u3.C0831e;

/* JADX INFO: loaded from: classes.dex */
public final class v extends C0831e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w f9698m;

    public v(w wVar) {
        this.f9698m = wVar;
    }

    @Override // u3.C0831e
    public final void j() {
        this.f9698m.e(9);
        o oVar = this.f9698m.f9700b;
        synchronized (oVar) {
            long j4 = oVar.f9660q;
            long j5 = oVar.f9659p;
            if (j4 < j5) {
                return;
            }
            oVar.f9659p = j5 + 1;
            oVar.f9661r = System.nanoTime() + ((long) 1000000000);
            oVar.f9654k.c(new k3.b(B.j.n(new StringBuilder(), oVar.f9649f, " ping"), oVar, 2), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
