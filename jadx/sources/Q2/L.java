package Q2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends M implements C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2921j = AtomicReferenceFieldUpdater.newUpdater(L.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2922k = AtomicReferenceFieldUpdater.newUpdater(L.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2923l = AtomicIntegerFieldUpdater.newUpdater(L.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        d0(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #0 {, blocks: (B:51:0x009a, B:53:0x009e), top: B:68:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // Q2.M
    public final long a0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        V2.u uVar;
        Runnable runnable;
        K k4;
        J j4;
        long jNanoTime;
        if (b0()) {
            return 0L;
        }
        e0();
        loop0: while (true) {
            atomicReferenceFieldUpdater = f2921j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            uVar = AbstractC0180y.f3003c;
            if (obj != null) {
                if (obj instanceof V2.m) {
                    V2.m mVar = (V2.m) obj;
                    Object objD = mVar.d();
                    if (objD != V2.m.f5119g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    V2.m mVarC = mVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != uVar) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        p067r2.j jVar = this.f2927h;
        if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        if (obj2 == null) {
            k4 = (K) f2922k.get(this);
            if (k4 != null) {
                synchronized (k4) {
                    J[] jArr = k4.f5137a;
                    j4 = jArr != null ? jArr[0] : null;
                }
                if (j4 != null) {
                    jNanoTime = j4.f2918d - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof V2.m) {
            long j5 = V2.m.f5118f.get((V2.m) obj2);
            if (((int) (1073741823 & j5)) != ((int) ((j5 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            k4 = (K) f2922k.get(this);
            if (k4 != null) {
                synchronized (k4) {
                    J[] jArr2 = k4.f5137a;
                    if (jArr2 != null) {
                    }
                    if (j4 != null) {
                        jNanoTime = j4.f2918d - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != uVar) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    public void d0(Runnable runnable) {
        e0();
        if (!f0(runnable)) {
            RunnableC0181z.f3011m.d0(runnable);
            return;
        }
        Thread threadX = X();
        if (Thread.currentThread() != threadX) {
            LockSupport.unpark(threadX);
        }
    }

    public final void e0() {
        J jB;
        K k4 = (K) f2922k.get(this);
        if (k4 == null || V2.w.f5136b.get(k4) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (k4) {
                try {
                    J[] jArr = k4.f5137a;
                    jB = null;
                    J j4 = jArr != null ? jArr[0] : null;
                    if (j4 != null) {
                        jB = ((jNanoTime - j4.f2918d) > 0L ? 1 : ((jNanoTime - j4.f2918d) == 0L ? 0 : -1)) >= 0 ? f0(j4) : false ? k4.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (jB != null);
    }

    public final boolean f0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2921j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f2923l.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof V2.m)) {
                if (obj == AbstractC0180y.f3003c) {
                    return false;
                }
                V2.m mVar = new V2.m(8, true);
                mVar.a((Runnable) obj);
                mVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            V2.m mVar2 = (V2.m) obj;
            int iA = mVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                V2.m mVarC = mVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean g0() {
        p067r2.j jVar = this.f2927h;
        if (!(jVar != null ? jVar.isEmpty() : true)) {
            return false;
        }
        K k4 = (K) f2922k.get(this);
        if (k4 != null && V2.w.f5136b.get(k4) != 0) {
            return false;
        }
        Object obj = f2921j.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof V2.m) {
            long j4 = V2.m.f5118f.get((V2.m) obj);
            if (((int) (1073741823 & j4)) == ((int) ((j4 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0180y.f3003c) {
            return true;
        }
        return false;
    }

    public final void h0(long j4, J j5) {
        int iC;
        Thread threadX;
        boolean z3 = f2923l.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2922k;
        J j6 = null;
        if (z3) {
            iC = 1;
        } else {
            K k4 = (K) atomicReferenceFieldUpdater.get(this);
            if (k4 == null) {
                K k5 = new K();
                k5.f2920c = j4;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, k5) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                E2.l.b(obj);
                k4 = (K) obj;
            }
            iC = j5.c(j4, k4, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                c0(j4, j5);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        K k6 = (K) atomicReferenceFieldUpdater.get(this);
        if (k6 != null) {
            synchronized (k6) {
                J[] jArr = k6.f5137a;
                j6 = jArr != null ? jArr[0] : null;
            }
        }
        if (j6 != j5 || Thread.currentThread() == (threadX = X())) {
            return;
        }
        LockSupport.unpark(threadX);
    }

    @Override // Q2.C
    public final void n(long j4, C0164h c0164h) {
        long j5 = 0;
        if (j4 > 0) {
            j5 = j4 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j4;
        }
        if (j5 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            I i4 = new I(this, j5 + jNanoTime, c0164h);
            h0(jNanoTime, i4);
            c0164h.u(new C0161e(2, i4));
        }
    }

    @Override // Q2.M
    public void shutdown() {
        J jB;
        o0.f2979a.set(null);
        f2923l.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2921j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            V2.u uVar = AbstractC0180y.f3003c;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, uVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof V2.m) {
                ((V2.m) obj).b();
                break;
            } else {
                if (obj == uVar) {
                    break;
                }
                V2.m mVar = new V2.m(8, true);
                mVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (a0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            K k4 = (K) f2922k.get(this);
            if (k4 == null) {
                return;
            }
            synchronized (k4) {
                jB = V2.w.f5136b.get(k4) > 0 ? k4.b(0) : null;
            }
            if (jB == null) {
                return;
            } else {
                c0(jNanoTime, jB);
            }
        }
    }
}
