package X2;

import Q2.AbstractC0180y;
import V2.q;
import V2.u;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Executor, Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5270k = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5271l = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5272m = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final u f5273n = new u("NOT_IN_STACK", 0);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f5278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f5279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f5280j;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i4, int i5, long j4, String str) {
        this.f5274d = i4;
        this.f5275e = i5;
        this.f5276f = j4;
        this.f5277g = str;
        if (i4 < 1) {
            throw new IllegalArgumentException(B.j.j("Core pool size ", " should be at least 1", i4).toString());
        }
        if (i5 < i4) {
            throw new IllegalArgumentException(p046m0.a.d(i5, i4, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i5 > 2097150) {
            throw new IllegalArgumentException(B.j.j("Max pool size ", " should not exceed maximal supported number of threads 2097150", i5).toString());
        }
        if (j4 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j4 + " must be positive").toString());
        }
        this.f5278h = new f();
        this.f5279i = new f();
        this.f5280j = new q((i4 + 1) * 2);
        this.controlState$volatile = ((long) i4) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void f(c cVar, Runnable runnable, boolean z3, int i4) {
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        cVar.c(runnable, false, z3);
    }

    public final int b() {
        synchronized (this.f5280j) {
            try {
                if (f5272m.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f5271l;
                long j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 & 2097151);
                int i5 = i4 - ((int) ((j4 & 4398044413952L) >> 21));
                if (i5 < 0) {
                    i5 = 0;
                }
                if (i5 >= this.f5274d) {
                    return 0;
                }
                if (i4 >= this.f5275e) {
                    return 0;
                }
                int i6 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i6 <= 0 || this.f5280j.b(i6) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i6);
                this.f5280j.c(i6, aVar);
                if (i6 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i7 = i5 + 1;
                aVar.start();
                return i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, boolean z3, boolean z4) {
        i jVar;
        b bVar;
        k.f5294f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f5286d = jNanoTime;
            jVar.f5287e = z3;
        } else {
            jVar = new j(runnable, jNanoTime, z3);
        }
        boolean z5 = jVar.f5287e;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f5271l;
        long jAddAndGet = z5 ? atomicLongFieldUpdater.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !E2.l.a(aVar.f5263k, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f5258f) != b.f5268h && (jVar.f5287e || bVar != b.f5265e)) {
            aVar.f5262j = true;
            m mVar = aVar.f5256d;
            if (z4) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f5296b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f5287e ? this.f5279i.a(jVar) : this.f5278h.a(jVar))) {
                throw new RejectedExecutionException(B.j.n(new StringBuilder(), this.f5277g, " was terminated"));
            }
        }
        boolean z6 = z4 && aVar != null;
        if (z5) {
            if (z6 || k() || j(jAddAndGet)) {
                return;
            }
            k();
            return;
        }
        if (z6 || k() || j(atomicLongFieldUpdater.get(this))) {
            return;
        }
        k();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i4;
        i iVarA;
        if (f5272m.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !E2.l.a(aVar.f5263k, this)) {
                aVar = null;
            }
            synchronized (this.f5280j) {
                i4 = (int) (f5271l.get(this) & 2097151);
            }
            if (1 <= i4) {
                int i5 = 1;
                while (true) {
                    Object objB = this.f5280j.b(i5);
                    E2.l.b(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                        }
                        m mVar = aVar2.f5256d;
                        f fVar = this.f5279i;
                        mVar.getClass();
                        i iVar = (i) m.f5296b.getAndSet(mVar, null);
                        if (iVar != null) {
                            fVar.a(iVar);
                        }
                        while (true) {
                            i iVarB = mVar.b();
                            if (iVarB == null) {
                                break;
                            } else {
                                fVar.a(iVarB);
                            }
                        }
                    }
                    if (i5 == i4) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f5279i.b();
            this.f5278h.b();
            while (true) {
                if (aVar != null) {
                    iVarA = aVar.a(true);
                    if (iVarA == null) {
                        iVarA = (i) this.f5278h.d();
                        if (iVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    iVarA = (i) this.f5278h.d();
                    if (iVarA == null && (iVarA = (i) this.f5279i.d()) == null) {
                        break;
                    }
                }
                try {
                    iVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(b.f5268h);
            }
            f5270k.set(this, 0L);
            f5271l.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(this, runnable, false, 6);
    }

    public final void i(a aVar, int i4, int i5) {
        while (true) {
            long j4 = f5270k.get(this);
            int i6 = (int) (2097151 & j4);
            long j5 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j4) & (-2097152);
            if (i6 == i4) {
                if (i5 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == f5273n) {
                            i6 = -1;
                            break;
                        }
                        if (objC == null) {
                            i6 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i6 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i6 = i5;
                }
            }
            if (i6 >= 0) {
                if (f5270k.compareAndSet(this, j4, ((long) i6) | j5)) {
                    return;
                }
            }
        }
    }

    public final boolean j(long j4) {
        int i4 = ((int) (2097151 & j4)) - ((int) ((j4 & 4398044413952L) >> 21));
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = this.f5274d;
        if (i4 < i5) {
            int iB = b();
            if (iB == 1 && i5 > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        u uVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f5270k;
            long j4 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f5280j.b((int) (2097151 & j4));
            if (aVar == null) {
                aVar = null;
            } else {
                long j5 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j4) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    uVar = f5273n;
                    if (objC == uVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j4, j5 | ((long) iB))) {
                    aVar.g(uVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f5255l.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v5, 100 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v5, 98 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r12v5, 99 */
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        q qVar = this.f5280j;
        int iA = qVar.a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 1; i9 < iA; i9++) {
            a aVar = (a) qVar.b(i9);
            if (aVar != null) {
                m mVar = aVar.f5256d;
                mVar.getClass();
                int i10 = m.f5296b.get(mVar) != null ? (m.f5297c.get(mVar) - m.f5298d.get(mVar)) + 1 : m.f5297c.get(mVar) - m.f5298d.get(mVar);
                int iOrdinal = aVar.f5258f.ordinal();
                if (iOrdinal == 0) {
                    i4++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i10);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i5++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i6++;
                } else if (iOrdinal == 3) {
                    i7++;
                    if (i10 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i10);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new B1.c();
                    }
                    i8++;
                }
            }
        }
        long j4 = f5271l.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f5277g);
        sb4.append('@');
        sb4.append(AbstractC0180y.i(this));
        sb4.append("[Pool Size {core = ");
        int i11 = this.f5274d;
        sb4.append(i11);
        sb4.append(", max = ");
        sb4.append(this.f5275e);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i4);
        sb4.append(", blocking = ");
        sb4.append(i5);
        sb4.append(", parked = ");
        sb4.append(i6);
        sb4.append(", dormant = ");
        sb4.append(i7);
        sb4.append(", terminated = ");
        sb4.append(i8);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f5278h.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f5279i.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j4));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j4) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i11 - ((int) ((j4 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
