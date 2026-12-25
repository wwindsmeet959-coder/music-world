package Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class J implements Runnable, Comparable, G {
    private volatile Object _heap;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2919e;

    @Override // Q2.G
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                V2.u uVar = AbstractC0180y.f3002b;
                if (obj == uVar) {
                    return;
                }
                K k4 = obj instanceof K ? (K) obj : null;
                if (k4 != null) {
                    synchronized (k4) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof V2.w ? (V2.w) obj2 : null) != null) {
                            k4.b(this.f2919e);
                        }
                    }
                }
                this._heap = uVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j4, K k4, L l4) {
        synchronized (this) {
            if (this._heap == AbstractC0180y.f3002b) {
                return 2;
            }
            synchronized (k4) {
                try {
                    J[] jArr = k4.f5137a;
                    J j5 = jArr != null ? jArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L.f2921j;
                    l4.getClass();
                    if (L.f2923l.get(l4) != 0) {
                        return 1;
                    }
                    if (j5 == null) {
                        k4.f2920c = j4;
                    } else {
                        long j6 = j5.f2918d;
                        if (j6 - j4 < 0) {
                            j4 = j6;
                        }
                        if (j4 - k4.f2920c > 0) {
                            k4.f2920c = j4;
                        }
                    }
                    long j7 = this.f2918d;
                    long j8 = k4.f2920c;
                    if (j7 - j8 < 0) {
                        this.f2918d = j8;
                    }
                    k4.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = this.f2918d - ((J) obj).f2918d;
        if (j4 > 0) {
            return 1;
        }
        return j4 < 0 ? -1 : 0;
    }

    public final void d(K k4) {
        if (this._heap == AbstractC0180y.f3002b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = k4;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f2918d + ']';
    }
}
