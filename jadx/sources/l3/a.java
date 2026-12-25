package l3;

import F.F;
import h3.p;
import h3.s;
import h3.w;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8855a = new a();

    @Override // h3.p
    public final w a(m3.f fVar) throws IOException {
        h hVar = fVar.f9011a;
        hVar.getClass();
        synchronized (hVar) {
            try {
                if (!hVar.f8892o) {
                    throw new IllegalStateException("released");
                }
                if (hVar.f8891n) {
                    throw new IllegalStateException("Check failed.");
                }
                if (hVar.f8890m) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        d dVar = hVar.f8887j;
        E2.l.b(dVar);
        s sVar = hVar.f8881d;
        E2.l.e("client", sVar);
        try {
            m3.d dVarJ = dVar.a(fVar.f9016f, fVar.f9017g, fVar.f9018h, sVar.f8304i, !E2.l.a(fVar.f9015e.f8331b, "GET")).j(sVar, fVar);
            E2.l.e("call", hVar);
            E2.l.e("finder", dVar);
            F f4 = new F();
            f4.f897b = hVar;
            f4.f898c = dVar;
            f4.f899d = dVarJ;
            f4.f900e = dVarJ.h();
            hVar.f8889l = f4;
            hVar.f8894q = f4;
            synchronized (hVar) {
                hVar.f8890m = true;
                hVar.f8891n = true;
            }
            if (hVar.f8893p) {
                throw new IOException("Canceled");
            }
            return m3.f.a(fVar, 0, f4, null, 61).b(fVar.f9015e);
        } catch (IOException e4) {
            dVar.c(e4);
            throw new l(e4);
        } catch (l e5) {
            dVar.c(e5.f8918e);
            throw e5;
        }
    }
}
