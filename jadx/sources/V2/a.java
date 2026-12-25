package V2;

import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.C0172p;
import Q2.C0173q;
import Q2.C0175t;
import Q2.InterfaceC0176u;
import Q2.M;
import Q2.X;
import Q2.n0;
import Q2.o0;
import Q2.s0;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f5086a = new u("CLOSED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f5087b = new u("UNDEFINED", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f5088c = new u("REUSABLE_CLAIMED", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f5089d = new u("NO_THREAD_ELEMENTS", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0173q f5090e = new C0173q(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0173q f5091f = new C0173q(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0173q f5092g = new C0173q(7);

    public static final void a(D2.c cVar, Object obj, p079u2.i iVar) {
        B1.c cVarB = b(cVar, obj, null);
        if (cVarB != null) {
            AbstractC0180y.l(cVarB, iVar);
        }
    }

    public static final B1.c b(D2.c cVar, Object obj, B1.c cVar2) {
        try {
            cVar.invoke(obj);
        } catch (Throwable th) {
            if (cVar2 == null || cVar2.getCause() == th) {
                return new B1.c("Exception in undelivered element handler for " + obj, th);
            }
            p064q2.a.a(cVar2, th);
        }
        return cVar2;
    }

    public static final void c(int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException(B.j.g(i4, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object d(s sVar, long j4, D2.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (sVar.f5131c >= j4 && !sVar.c()) {
                return sVar;
            }
            Object obj = b.f5093a.get(sVar);
            u uVar = f5086a;
            if (obj == uVar) {
                return uVar;
            }
            s sVar2 = (s) ((b) obj);
            if (sVar2 == null) {
                sVar2 = (s) eVar.invoke(Long.valueOf(sVar.f5131c + 1), sVar);
                do {
                    atomicReferenceFieldUpdater = b.f5093a;
                    if (atomicReferenceFieldUpdater.compareAndSet(sVar, null, sVar2)) {
                        if (sVar.c()) {
                            sVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(sVar) == null);
            }
            sVar = sVar2;
        }
    }

    public static final s e(Object obj) {
        if (obj != f5086a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void f(Throwable th, p079u2.i iVar) {
        Throwable runtimeException;
        Iterator it = d.f5096a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0176u) it.next()).G(th, iVar);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p064q2.a.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            p064q2.a.a(th, new e(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean g(Object obj) {
        return obj == f5086a;
    }

    public static final Object h(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void i(p079u2.i iVar, Object obj) {
        if (obj == f5089d) {
            return;
        }
        if (!(obj instanceof x)) {
            Object objA = iVar.A(null, f5091f);
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>", objA);
            p046m0.a.k(objA);
            throw null;
        }
        x xVar = (x) obj;
        n0[] n0VarArr = xVar.f5139b;
        int length = n0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        n0 n0Var = n0VarArr[length];
        E2.l.b(null);
        Object obj2 = xVar.f5138a[length];
        throw null;
    }

    public static final void j(Object obj, p079u2.d dVar) {
        if (!(dVar instanceof f)) {
            dVar.resumeWith(obj);
            return;
        }
        f fVar = (f) dVar;
        Throwable thA = p064q2.l.a(obj);
        Object c0172p = thA == null ? obj : new C0172p(thA, false);
        AbstractC0174s abstractC0174s = fVar.f5099g;
        w2.c cVar = fVar.f5100h;
        if (abstractC0174s.T(cVar.getContext())) {
            fVar.f5101i = c0172p;
            fVar.f2913f = 1;
            abstractC0174s.R(cVar.getContext(), fVar);
            return;
        }
        M mA = o0.a();
        if (mA.Z()) {
            fVar.f5101i = c0172p;
            fVar.f2913f = 1;
            mA.W(fVar);
            return;
        }
        mA.Y(true);
        try {
            X x3 = (X) cVar.getContext().f(C0175t.f2992e);
            if (x3 == null || x3.isActive()) {
                Object obj2 = fVar.f5102j;
                p079u2.i context = cVar.getContext();
                Object objN = n(context, obj2);
                s0 s0VarX = objN != f5089d ? AbstractC0180y.x(cVar, context, objN) : null;
                try {
                    cVar.resumeWith(obj);
                    if (s0VarX == null || s0VarX.f0()) {
                        i(context, objN);
                    }
                } catch (Throwable th) {
                    if (s0VarX == null || s0VarX.f0()) {
                        i(context, objN);
                    }
                    throw th;
                }
            } else {
                fVar.resumeWith(p064q2.a.b(x3.C()));
            }
            while (mA.b0()) {
            }
        } catch (Throwable th2) {
            try {
                fVar.i(th2);
            } finally {
                mA.V(true);
            }
        }
    }

    public static final long k(String str, long j4, long j5, long j6) {
        String property;
        int i4 = v.f5135a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j4;
        }
        Long lU0 = N2.v.u0(property);
        if (lU0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lU0.longValue();
        if (j5 <= jLongValue && jLongValue <= j6) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int l(String str, int i4, int i5, int i6, int i7) {
        if ((i7 & 4) != 0) {
            i5 = 1;
        }
        if ((i7 & 8) != 0) {
            i6 = Log.LOG_LEVEL_OFF;
        }
        return (int) k(str, i4, i5, i6);
    }

    public static final Object m(p079u2.i iVar) {
        Object objA = iVar.A(0, f5090e);
        E2.l.b(objA);
        return objA;
    }

    public static final Object n(p079u2.i iVar, Object obj) {
        if (obj == null) {
            obj = m(iVar);
        }
        if (obj == 0) {
            return f5089d;
        }
        if (obj instanceof Integer) {
            return iVar.A(new x(((Number) obj).intValue(), iVar), f5092g);
        }
        p046m0.a.k(obj);
        throw null;
    }
}
