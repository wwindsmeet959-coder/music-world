package T0;

import B.j;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.util.concurrent.A;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements A {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3360g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Logger f3361h = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f3362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f3363j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f3364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile c f3365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile f f3366f;

    static {
        l eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "f"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "e"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "d"));
            th = null;
        } catch (Throwable th) {
            th = th;
            eVar = new e();
        }
        f3362i = eVar;
        if (th != null) {
            f3361h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f3363j = new Object();
    }

    public static void b(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.f3366f;
        } while (!f3362i.u(gVar, fVar, f.f3357c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f3358a;
            if (thread != null) {
                fVar.f3358a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f3359b;
        }
        do {
            cVar2 = gVar.f3365e;
        } while (!f3362i.s(gVar, cVar2, c.f3348d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f3351c;
            cVar.f3351c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f3351c;
            c(cVar3.f3349a, cVar3.f3350b);
            cVar3 = cVar4;
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e4) {
            f3361h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e4);
        }
    }

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            CancellationException cancellationException = ((a) obj).f3347a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof b) {
            ((b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f3363j) {
            return null;
        }
        return obj;
    }

    public static Object e(g gVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = gVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objE = e(this);
            sb.append("SUCCESS, result=[");
            sb.append(objE == this ? "this future" : String.valueOf(objE));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e5) {
            sb.append("FAILURE, cause=[");
            sb.append(e5.getCause());
            sb.append("]");
        }
    }

    @Override // com.google.common.util.concurrent.A
    public final void addListener(Runnable runnable, Executor executor) {
        executor.getClass();
        c cVar = this.f3365e;
        c cVar2 = c.f3348d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.f3351c = cVar;
                if (f3362i.s(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f3365e;
                }
            } while (cVar != cVar2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        a aVar;
        Object obj = this.f3364d;
        if (obj != null) {
            return false;
        }
        if (f3360g) {
            aVar = new a(z3, new CancellationException("Future.cancel() was called."));
        } else {
            aVar = z3 ? a.f3345b : a.f3346c;
        }
        if (!f3362i.t(this, obj, aVar)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void f(f fVar) {
        fVar.f3358a = null;
        while (true) {
            f fVar2 = this.f3366f;
            if (fVar2 == f.f3357c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f3359b;
                if (fVar2.f3358a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f3359b = fVar4;
                    if (fVar3.f3358a == null) {
                    }
                } else if (!f3362i.u(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j4);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f3364d;
        if (obj != null) {
            return d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar = this.f3366f;
            f fVar2 = f.f3357c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                while (true) {
                    l lVar = f3362i;
                    lVar.X(fVar3, fVar);
                    if (lVar.u(this, fVar, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                f(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f3364d;
                            if (obj2 != null) {
                                return d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        f(fVar3);
                        break;
                    }
                    fVar = this.f3366f;
                    if (fVar == fVar2) {
                    }
                }
            }
            return d(this.f3364d);
        }
        while (nanos > 0) {
            Object obj3 = this.f3364d;
            if (obj3 != null) {
                return d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strI = "Waited " + j4 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strI2 = j.i(strI, " (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z3 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strI3 = strI2 + jConvert + " " + lowerCase;
                if (z3) {
                    strI3 = j.i(strI3, ",");
                }
                strI2 = j.i(strI3, " ");
            }
            if (z3) {
                strI2 = strI2 + nanos2 + " nanoseconds ";
            }
            strI = j.i(strI2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(j.i(strI, " but future completed as timeout expired"));
        }
        throw new TimeoutException(strI + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3364d instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3364d != null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T0.g */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3364d instanceof a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e4) {
                str = "Exception thrown from implementation: " + e4.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3364d;
            if (obj2 != null) {
                return d(obj2);
            }
            f fVar = this.f3366f;
            f fVar2 = f.f3357c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    l lVar = f3362i;
                    lVar.X(fVar3, fVar);
                    if (lVar.u(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3364d;
                            } else {
                                f(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    fVar = this.f3366f;
                } while (fVar != fVar2);
            }
            return d(this.f3364d);
        }
        throw new InterruptedException();
    }
}
