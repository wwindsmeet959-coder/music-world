package u3;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: u3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0828b extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                ReentrantLock reentrantLock = C0831e.f11478h;
                ReentrantLock reentrantLock2 = C0831e.f11478h;
                reentrantLock2.lock();
                try {
                    C0831e c0831eE = p078u1.c.e();
                    if (c0831eE == C0831e.f11482l) {
                        C0831e.f11482l = null;
                        reentrantLock2.unlock();
                        return;
                    } else {
                        reentrantLock2.unlock();
                        if (c0831eE != null) {
                            c0831eE.j();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
        }
    }
}
