package com.google.common.util.concurrent;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class q extends p014d2.a implements A {
    private static final AbstractC0539a ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final z log;
    private volatile C0543e listeners;
    private volatile Object value;
    private volatile p waiters;

    static {
        boolean z3;
        AbstractC0539a c0546h;
        try {
            z3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z3 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z3;
        log = new z(q.class);
        Throwable th = null;
        try {
            c0546h = new o();
            e = null;
        } catch (Error | Exception e4) {
            e = e4;
            try {
                c0546h = new C0544f(AtomicReferenceFieldUpdater.newUpdater(p.class, Thread.class, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(p.class, p.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q.class, p.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(q.class, C0543e.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "value"));
            } catch (Error | Exception e5) {
                th = e5;
                c0546h = new C0546h();
            }
        }
        ATOMIC_HELPER = c0546h;
        if (th != null) {
            z zVar = log;
            Logger loggerA = zVar.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", e);
            zVar.a().log(level, "SafeAtomicHelper is broken!", th);
        }
        NULL = new Object();
    }

    public static void c(q qVar, boolean z3) {
        C0543e c0543e = null;
        while (true) {
            qVar.getClass();
            for (p pVarE = ATOMIC_HELPER.e(qVar); pVarE != null; pVarE = pVarE.f7374b) {
                Thread thread = pVarE.f7373a;
                if (thread != null) {
                    pVarE.f7373a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z3) {
                qVar.interruptTask();
                z3 = false;
            }
            qVar.afterDone();
            C0543e c0543e2 = c0543e;
            C0543e c0543eD = ATOMIC_HELPER.d(qVar);
            C0543e c0543e3 = c0543e2;
            while (c0543eD != null) {
                C0543e c0543e4 = c0543eD.f7358c;
                c0543eD.f7358c = c0543e3;
                c0543e3 = c0543eD;
                c0543eD = c0543e4;
            }
            while (c0543e3 != null) {
                c0543e = c0543e3.f7358c;
                Runnable runnable = c0543e3.f7356a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC0545g) {
                    RunnableC0545g runnableC0545g = (RunnableC0545g) runnable;
                    qVar = runnableC0545g.f7364d;
                    if (qVar.value == runnableC0545g) {
                        if (ATOMIC_HELPER.b(qVar, runnableC0545g, f(runnableC0545g.f7365e))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0543e3.f7357b;
                    Objects.requireNonNull(executor);
                    d(runnable, executor);
                }
                c0543e3 = c0543e;
            }
            return;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e4) {
            log.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e4);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof C0540b) {
            RuntimeException runtimeException = ((C0540b) obj).f7352b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C0542d) {
            throw new ExecutionException(((C0542d) obj).f7354a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.google.common.util.concurrent.A */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object f(A a3) {
        Throwable thTryInternalFastPathGetFailure;
        if (a3 instanceof InterfaceC0547i) {
            Object c0540b = ((q) a3).value;
            if (c0540b instanceof C0540b) {
                C0540b c0540b2 = (C0540b) c0540b;
                if (c0540b2.f7351a) {
                    c0540b = c0540b2.f7352b != null ? new C0540b(false, c0540b2.f7352b) : C0540b.f7350d;
                }
            }
            Objects.requireNonNull(c0540b);
            return c0540b;
        }
        if ((a3 instanceof p014d2.a) && (thTryInternalFastPathGetFailure = ((p014d2.a) a3).tryInternalFastPathGetFailure()) != null) {
            return new C0542d(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = a3.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            C0540b c0540b3 = C0540b.f7350d;
            Objects.requireNonNull(c0540b3);
            return c0540b3;
        }
        try {
            Object objG = g(a3);
            if (!zIsCancelled) {
                return objG == null ? NULL : objG;
            }
            return new C0540b(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + a3));
        } catch (Error e4) {
            e = e4;
            return new C0542d(e);
        } catch (CancellationException e5) {
            if (zIsCancelled) {
                return new C0540b(false, e5);
            }
            return new C0542d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + a3, e5));
        } catch (ExecutionException e6) {
            if (!zIsCancelled) {
                return new C0542d(e6.getCause());
            }
            return new C0540b(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + a3, e6));
        } catch (Exception e7) {
            e = e7;
            return new C0542d(e);
        }
    }

    public static Object g(A a3) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = a3.get();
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
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            b(sb, objG);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        } catch (Exception e5) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e5.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // com.google.common.util.concurrent.A
    public void addListener(Runnable runnable, Executor executor) {
        C0543e c0543e;
        C0543e c0543e2;
        android.support.v4.media.session.b.y("Runnable was null.", runnable);
        android.support.v4.media.session.b.y("Executor was null.", executor);
        if (!isDone() && (c0543e = this.listeners) != (c0543e2 = C0543e.f7355d)) {
            C0543e c0543e3 = new C0543e(runnable, executor);
            do {
                c0543e3.f7358c = c0543e;
                if (ATOMIC_HELPER.a(this, c0543e, c0543e3)) {
                    return;
                } else {
                    c0543e = this.listeners;
                }
            } while (c0543e != c0543e2);
        }
        d(runnable, executor);
    }

    @ForOverride
    public void afterDone() {
    }

    public final void b(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public boolean cancel(boolean z3) {
        C0540b c0540b;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof RunnableC0545g)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            c0540b = new C0540b(z3, new CancellationException("Future.cancel() was called."));
        } else {
            c0540b = z3 ? C0540b.f7349c : C0540b.f7350d;
            Objects.requireNonNull(c0540b);
        }
        q qVar = this;
        boolean z4 = false;
        while (true) {
            if (ATOMIC_HELPER.b(qVar, obj, c0540b)) {
                c(qVar, z3);
                if (!(obj instanceof RunnableC0545g)) {
                    return true;
                }
                A a3 = ((RunnableC0545g) obj).f7365e;
                if (!(a3 instanceof InterfaceC0547i)) {
                    a3.cancel(z3);
                    return true;
                }
                qVar = (q) a3;
                obj = qVar.value;
                if (!(obj == null) && !(obj instanceof RunnableC0545g)) {
                    return true;
                }
                z4 = true;
            } else {
                obj = qVar.value;
                if (!(obj instanceof RunnableC0545g)) {
                    return z4;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[EDGE_INSN: B:56:0x00b8->B:36:0x0081 BREAK  A[LOOP:0: B:21:0x0041->B:86:?]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x016b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00b8 -> B:36:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.concurrent.Future
    @com.google.errorprone.annotations.CanIgnoreReturnValue
    public java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L185
            java.lang.Object r6 = r0.value
            r8 = 1
            if (r6 == 0) goto L17
            r9 = r8
            goto L18
        L17:
            r9 = 0
        L18:
            boolean r10 = r6 instanceof com.google.common.util.concurrent.RunnableC0545g
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L23
            java.lang.Object r1 = e(r6)
            return r1
        L23:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L2f
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L30
        L2f:
            r11 = r9
        L30:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L9b
            com.google.common.util.concurrent.p r6 = r0.waiters
            com.google.common.util.concurrent.p r15 = com.google.common.util.concurrent.p.f7372c
            if (r6 == r15) goto L91
            com.google.common.util.concurrent.p r7 = new com.google.common.util.concurrent.p
            r7.<init>()
        L41:
            com.google.common.util.concurrent.a r9 = access$200()
            r9.f(r7, r6)
            com.google.common.util.concurrent.a r9 = com.google.common.util.concurrent.q.ATOMIC_HELPER
            boolean r6 = r9.c(r0, r6, r7)
            if (r6 == 0) goto L8d
        L50:
            r9 = 2147483647999999999(0x1dcd64ffffffffff, double:3.98785104510193E-165)
            long r4 = java.lang.Math.min(r4, r9)
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L84
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto L68
            r5 = r8
            goto L69
        L68:
            r5 = 0
        L69:
            boolean r6 = r4 instanceof com.google.common.util.concurrent.RunnableC0545g
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L74
            java.lang.Object r1 = e(r4)
            return r1
        L74:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L50
            r0.h(r7)
        L81:
            r6 = 0
            goto L9c
        L84:
            r0.h(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L8d:
            com.google.common.util.concurrent.p r6 = r0.waiters
            if (r6 != r15) goto L41
        L91:
            java.lang.Object r1 = r0.value
            java.util.Objects.requireNonNull(r1)
            java.lang.Object r1 = e(r1)
            return r1
        L9b:
            r6 = r9
        L9c:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto Lc5
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto La6
            r5 = r8
            goto La7
        La6:
            r5 = 0
        La7:
            boolean r6 = r4 instanceof com.google.common.util.concurrent.RunnableC0545g
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto Lb2
            java.lang.Object r1 = e(r4)
            return r1
        Lb2:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto Lbf
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L81
        Lbf:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        Lc5:
            java.lang.String r6 = r19.toString()
            java.lang.String r7 = r22.toString()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Waited "
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r1 = " "
            r10.append(r1)
            java.lang.String r2 = r22.toString()
            java.lang.String r2 = r2.toLowerCase(r9)
            r10.append(r2)
            java.lang.String r2 = r10.toString()
            long r9 = r4 + r13
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L159
            java.lang.String r9 = " (plus "
            java.lang.String r2 = B.j.i(r2, r9)
            long r4 = -r4
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r9)
            long r17 = r3.toNanos(r9)
            long r4 = r4 - r17
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L118
            int r11 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r11 <= 0) goto L115
            goto L118
        L115:
            r16 = 0
            goto L11a
        L118:
            r16 = r8
        L11a:
            if (r3 <= 0) goto L13d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            r3.append(r1)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            if (r16 == 0) goto L139
            java.lang.String r3 = ","
            java.lang.String r2 = B.j.i(r2, r3)
        L139:
            java.lang.String r2 = B.j.i(r2, r1)
        L13d:
            if (r16 == 0) goto L153
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = " nanoseconds "
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L153:
            java.lang.String r1 = "delay)"
            java.lang.String r2 = B.j.i(r2, r1)
        L159:
            boolean r1 = r19.isDone()
            if (r1 == 0) goto L16b
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " but future completed as timeout expired"
            java.lang.String r2 = B.j.i(r2, r3)
            r1.<init>(r2)
            throw r1
        L16b:
            java.util.concurrent.TimeoutException r1 = new java.util.concurrent.TimeoutException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " for "
            r3.append(r2)
            r3.append(r6)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L185:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.q.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void h(p pVar) {
        pVar.f7373a = null;
        while (true) {
            p pVar2 = this.waiters;
            if (pVar2 == p.f7372c) {
                return;
            }
            p pVar3 = null;
            while (pVar2 != null) {
                p pVar4 = pVar2.f7374b;
                if (pVar2.f7373a != null) {
                    pVar3 = pVar2;
                } else if (pVar3 != null) {
                    pVar3.f7374b = pVar4;
                    if (pVar3.f7373a == null) {
                    }
                } else if (!ATOMIC_HELPER.c(this, pVar2, pVar4)) {
                }
                pVar2 = pVar4;
            }
            return;
        }
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof C0540b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof RunnableC0545g)) & (obj != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.google.common.util.concurrent.q */
    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @CanIgnoreReturnValue
    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.b(this, null, obj)) {
            return false;
        }
        c(this, false);
        return true;
    }

    @CanIgnoreReturnValue
    public boolean setException(Throwable th) {
        th.getClass();
        if (!ATOMIC_HELPER.b(this, null, new C0542d(th))) {
            return false;
        }
        c(this, false);
        return true;
    }

    @CanIgnoreReturnValue
    public boolean setFuture(A a3) {
        C0542d c0542d;
        a3.getClass();
        Object obj = this.value;
        if (obj == null) {
            if (a3.isDone()) {
                if (!ATOMIC_HELPER.b(this, null, f(a3))) {
                    return false;
                }
                c(this, false);
                return true;
            }
            RunnableC0545g runnableC0545g = new RunnableC0545g(this, a3);
            if (ATOMIC_HELPER.b(this, null, runnableC0545g)) {
                try {
                    a3.addListener(runnableC0545g, s.f7375d);
                } catch (Throwable th) {
                    try {
                        c0542d = new C0542d(th);
                    } catch (Error | Exception unused) {
                        c0542d = C0542d.f7353b;
                    }
                    ATOMIC_HELPER.b(this, runnableC0545g, c0542d);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof C0540b) {
            a3.cancel(((C0540b) obj).f7351a);
        }
        return false;
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.value;
            if (obj instanceof RunnableC0545g) {
                sb.append(", setFuture=[");
                A a3 = ((RunnableC0545g) obj).f7365e;
                try {
                    if (a3 == this) {
                        sb.append("this future");
                    } else {
                        sb.append(a3);
                    }
                } catch (Exception e4) {
                    e = e4;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e5) {
                    e = e5;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strPendingToString = pendingToString();
                    if (strPendingToString == null || strPendingToString.isEmpty()) {
                        strPendingToString = null;
                    }
                } catch (Exception | StackOverflowError e6) {
                    strPendingToString = "Exception thrown from implementation: " + e6.getClass();
                }
                if (strPendingToString != null) {
                    sb.append(", info=[");
                    sb.append(strPendingToString);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                a(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // p014d2.a
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof InterfaceC0547i)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof C0542d) {
            return ((C0542d) obj).f7354a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof C0540b) && ((C0540b) obj).f7351a;
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0545g))) {
                return e(obj2);
            }
            p pVar = this.waiters;
            p pVar2 = p.f7372c;
            if (pVar != pVar2) {
                p pVar3 = new p();
                do {
                    ATOMIC_HELPER.f(pVar3, pVar);
                    if (ATOMIC_HELPER.c(this, pVar, pVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                h(pVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0545g))));
                        return e(obj);
                    }
                    pVar = this.waiters;
                } while (pVar != pVar2);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
