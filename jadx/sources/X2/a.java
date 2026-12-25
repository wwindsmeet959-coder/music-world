package X2;

import E2.w;
import V2.u;
import androidx.media3.common.util.Log;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5255l = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f5256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f5257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f5258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5261i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f5263k;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i4) {
        this.f5263k = cVar;
        setDaemon(true);
        setContextClassLoader(cVar.getClass().getClassLoader());
        this.f5256d = new m();
        this.f5257e = new w();
        this.f5258f = b.f5267g;
        this.nextParkedWorker = c.f5273n;
        int iNanoTime = (int) System.nanoTime();
        this.f5261i = iNanoTime == 0 ? 42 : iNanoTime;
        f(i4);
    }

    public final i a(boolean z3) {
        i iVarE;
        i iVarE2;
        c cVar;
        long j4;
        b bVar = this.f5258f;
        b bVar2 = b.f5264d;
        i iVar = null;
        m mVar = this.f5256d;
        c cVar2 = this.f5263k;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f5271l;
            do {
                cVar = this.f5263k;
                j4 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j4) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f5296b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f5287e) {
                            int i4 = m.f5298d.get(mVar);
                            int i5 = m.f5297c.get(mVar);
                            while (i4 != i5 && m.f5299e.get(mVar) != 0) {
                                i5--;
                                i iVarC = mVar.c(i5, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar2.f5279i.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f5271l.compareAndSet(cVar, j4, j4 - 4398046511104L));
            this.f5258f = bVar2;
        }
        if (z3) {
            boolean z4 = d(cVar2.f5274d * 2) == 0;
            if (z4 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            mVar.getClass();
            i iVarB = (i) m.f5296b.getAndSet(mVar, null);
            if (iVarB == null) {
                iVarB = mVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z4 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i4) {
        int i5 = this.f5261i;
        int i6 = i5 ^ (i5 << 13);
        int i7 = i6 ^ (i6 >> 17);
        int i8 = i7 ^ (i7 << 5);
        this.f5261i = i8;
        int i9 = i4 - 1;
        return (i9 & i4) == 0 ? i8 & i9 : (i8 & Log.LOG_LEVEL_OFF) % i4;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.f5263k;
        if (iD == 0) {
            i iVar = (i) cVar.f5278h.d();
            return iVar != null ? iVar : (i) cVar.f5279i.d();
        }
        i iVar2 = (i) cVar.f5279i.d();
        return iVar2 != null ? iVar2 : (i) cVar.f5278h.d();
    }

    public final void f(int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5263k.f5277g);
        sb.append("-worker-");
        sb.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
        setName(sb.toString());
        this.indexInArray = i4;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f5258f;
        boolean z3 = bVar2 == b.f5264d;
        if (z3) {
            c.f5271l.addAndGet(this.f5263k, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f5258f = bVar;
        }
        return z3;
    }

    public final i i(int i4) {
        i iVarC;
        long j4;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f5271l;
        c cVar = this.f5263k;
        int i5 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        if (i5 < 2) {
            return null;
        }
        int iD = d(i5);
        long jMin = Long.MAX_VALUE;
        for (int i6 = 0; i6 < i5; i6++) {
            iD++;
            if (iD > i5) {
                iD = 1;
            }
            a aVar = (a) cVar.f5280j.b(iD);
            if (aVar != null && aVar != this) {
                m mVar = aVar.f5256d;
                if (i4 != 3) {
                    mVar.getClass();
                    int i7 = m.f5298d.get(mVar);
                    int i8 = m.f5297c.get(mVar);
                    boolean z3 = i4 == 1;
                    while (true) {
                        if (i7 == i8 || (z3 && m.f5299e.get(mVar) == 0)) {
                            iVarC = null;
                            break;
                        }
                        int i9 = i7 + 1;
                        iVarC = mVar.c(i7, z3);
                        if (iVarC != null) {
                            break;
                        }
                        i7 = i9;
                    }
                } else {
                    iVarC = mVar.b();
                }
                w wVar = this.f5257e;
                if (iVarC != null) {
                    wVar.f881d = iVarC;
                    j5 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f5296b;
                        i iVar = (i) atomicReferenceFieldUpdater.get(mVar);
                        j4 = -2;
                        if (iVar == null) {
                            break;
                        }
                        if (((iVar.f5287e ? 1 : 2) & i4) == 0) {
                            break;
                        }
                        k.f5294f.getClass();
                        long jNanoTime = System.nanoTime() - iVar.f5286d;
                        long j6 = k.f5290b;
                        if (jNanoTime < j6) {
                            j4 = j6 - jNanoTime;
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar, null)) {
                                wVar.f881d = iVar;
                                j4 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar);
                    }
                    j5 = j4;
                }
                if (j5 == -1) {
                    i iVar2 = (i) wVar.f881d;
                    wVar.f881d = null;
                    return iVar2;
                }
                if (j5 > 0) {
                    jMin = Math.min(jMin, j5);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f5260h = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z3;
        boolean z4 = false;
        loop0: while (true) {
            boolean z5 = z4;
            while (true) {
                c cVar = this.f5263k;
                cVar.getClass();
                if (c.f5272m.get(cVar) == 0) {
                    b bVar = this.f5258f;
                    b bVar2 = b.f5268h;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i iVarA = a(this.f5262j);
                    long j4 = -2097152;
                    if (iVarA != null) {
                        this.f5260h = 0L;
                        this.f5259g = 0L;
                        if (this.f5258f == b.f5266f) {
                            this.f5258f = b.f5265e;
                        }
                        boolean z6 = iVarA.f5287e;
                        c cVar2 = this.f5263k;
                        if (!z6) {
                            cVar2.getClass();
                            try {
                                iVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(b.f5265e) && !cVar2.k() && !cVar2.j(c.f5271l.get(cVar2))) {
                            cVar2.k();
                        }
                        cVar2.getClass();
                        try {
                            iVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        c.f5271l.addAndGet(cVar2, -2097152L);
                        if (this.f5258f == bVar2) {
                            break;
                        }
                        this.f5258f = b.f5267g;
                        break;
                    }
                    this.f5262j = z4;
                    if (this.f5260h == 0) {
                        Object obj = this.nextParkedWorker;
                        u uVar = c.f5273n;
                        if (obj != uVar ? true : z4) {
                            f5255l.set(this, -1);
                            while (this.nextParkedWorker != c.f5273n) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5255l;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar3 = this.f5263k;
                                cVar3.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f5272m;
                                if (atomicIntegerFieldUpdater2.get(cVar3) != 0) {
                                    break;
                                }
                                b bVar3 = this.f5258f;
                                b bVar4 = b.f5268h;
                                if (bVar3 == bVar4) {
                                    break;
                                }
                                h(b.f5266f);
                                Thread.interrupted();
                                if (this.f5259g == 0) {
                                    this.f5259g = System.nanoTime() + this.f5263k.f5276f;
                                }
                                LockSupport.parkNanos(this.f5263k.f5276f);
                                if (System.nanoTime() - this.f5259g >= 0) {
                                    this.f5259g = 0L;
                                    c cVar4 = this.f5263k;
                                    synchronized (cVar4.f5280j) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar4) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f5271l;
                                                if (((int) (atomicLongFieldUpdater.get(cVar4) & 2097151)) > cVar4.f5274d && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i4 = this.indexInArray;
                                                    z3 = false;
                                                    f(0);
                                                    cVar4.i(this, i4, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar4) & 2097151);
                                                    if (andDecrement != i4) {
                                                        Object objB = cVar4.f5280j.b(andDecrement);
                                                        E2.l.b(objB);
                                                        a aVar = (a) objB;
                                                        cVar4.f5280j.c(i4, aVar);
                                                        aVar.f(i4);
                                                        cVar4.i(aVar, andDecrement, i4);
                                                    }
                                                    cVar4.f5280j.c(andDecrement, null);
                                                    this.f5258f = bVar4;
                                                }
                                            }
                                            z3 = false;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                            }
                        } else {
                            c cVar5 = this.f5263k;
                            cVar5.getClass();
                            if (this.nextParkedWorker == uVar) {
                                while (true) {
                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f5270k;
                                    long j5 = atomicLongFieldUpdater2.get(cVar5);
                                    long j6 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j5) & j4;
                                    int i5 = this.indexInArray;
                                    this.nextParkedWorker = cVar5.f5280j.b((int) (j5 & 2097151));
                                    if (atomicLongFieldUpdater2.compareAndSet(cVar5, j5, j6 | ((long) i5))) {
                                        break;
                                    } else {
                                        j4 = -2097152;
                                    }
                                }
                            }
                        }
                        z4 = z4;
                    } else {
                        if (z5) {
                            h(b.f5266f);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f5260h);
                            this.f5260h = 0L;
                            break;
                        }
                        z5 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f5268h);
    }
}
