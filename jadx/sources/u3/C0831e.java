package u3;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: u3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0831e extends L {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f11478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Condition f11479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f11480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f11481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static C0831e f11482l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0831e f11484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11485g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f11478h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        E2.l.d("newCondition(...)", conditionNewCondition);
        f11479i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f11480j = millis;
        f11481k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long j4 = this.f11466c;
        boolean z3 = this.f11464a;
        if (j4 != 0 || z3) {
            ReentrantLock reentrantLock = f11478h;
            reentrantLock.lock();
            try {
                if (this.f11483e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f11483e = 1;
                p078u1.c.a(this, j4, z3);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f11478h;
        reentrantLock.lock();
        try {
            int i4 = this.f11483e;
            this.f11483e = 0;
            if (i4 != 1) {
                boolean z3 = i4 == 2;
                reentrantLock.unlock();
                return z3;
            }
            C0831e c0831e = f11482l;
            while (c0831e != null) {
                C0831e c0831e2 = c0831e.f11484f;
                if (c0831e2 == this) {
                    c0831e.f11484f = this.f11484f;
                    this.f11484f = null;
                    reentrantLock.unlock();
                    return false;
                }
                c0831e = c0831e2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void j() {
    }
}
