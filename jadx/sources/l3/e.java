package l3;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p028h1.C0603m;
import p3.n;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S1.f f8876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile AtomicInteger f8877e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f8878f;

    public e(h hVar, S1.f fVar) {
        this.f8878f = hVar;
        this.f8876d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0603m c0603m;
        String strConcat = "OkHttp ".concat(this.f8878f.f8882e.f8330a.g());
        h hVar = this.f8878f;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            hVar.f8884g.h();
            boolean z3 = false;
            try {
                try {
                    try {
                        this.f8876d.f3163e.resumeWith(hVar.g());
                        c0603m = hVar.f8881d.f8299d;
                    } catch (IOException e4) {
                        e = e4;
                        z3 = true;
                        if (z3) {
                            n nVar = n.f10053a;
                            n nVar2 = n.f10053a;
                            String str = "Callback failure for " + h.a(hVar);
                            nVar2.getClass();
                            n.i(str, e, 4);
                        } else {
                            S1.f fVar = this.f8876d;
                            if (!hVar.f8893p) {
                                fVar.f3163e.resumeWith(p064q2.a.b(e));
                            }
                        }
                        c0603m = hVar.f8881d.f8299d;
                    } catch (Throwable th) {
                        th = th;
                        z3 = true;
                        hVar.d();
                        if (!z3) {
                            IOException iOException = new IOException("canceled due to " + th);
                            p064q2.a.a(iOException, th);
                            S1.f fVar2 = this.f8876d;
                            if (!hVar.f8893p) {
                                fVar2.f3163e.resumeWith(p064q2.a.b(iOException));
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    hVar.f8881d.f8299d.d(this);
                    throw th2;
                }
            } catch (IOException e5) {
                e = e5;
            } catch (Throwable th3) {
                th = th3;
            }
            c0603m.d(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
