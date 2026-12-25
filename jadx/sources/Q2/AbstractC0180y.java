package Q2;

import I0.C0087d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Q2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0180y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2.u f3001a = new V2.u("RESUME_TOKEN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2.u f3002b = new V2.u("REMOVED_TASK", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2.u f3003c = new V2.u("CLOSED_EMPTY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2.u f3004d = new V2.u("COMPLETING_ALREADY", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2.u f3005e = new V2.u("COMPLETING_WAITING_CHILDREN", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2.u f3006f = new V2.u("COMPLETING_RETRY", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2.u f3007g = new V2.u("TOO_LATE_TO_CANCEL", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2.u f3008h = new V2.u("SEALED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final H f3009i = new H(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final H f3010j = new H(true);

    public static final V2.c a(p079u2.i iVar) {
        if (iVar.f(C0175t.f2992e) == null) {
            iVar = iVar.z(new Z(null));
        }
        return new V2.c(iVar);
    }

    public static m0 b() {
        return new m0(null);
    }

    public static final void c(InterfaceC0178w interfaceC0178w, CancellationException cancellationException) {
        X x3 = (X) interfaceC0178w.n().f(C0175t.f2992e);
        if (x3 != null) {
            x3.b(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC0178w).toString());
        }
    }

    public static final Object d(X x3, w2.i iVar) {
        x3.b(null);
        Object objB = x3.B(iVar);
        return objB == p083v2.a.f12117d ? objB : p064q2.y.f10150a;
    }

    public static final Object e(D2.e eVar, p079u2.d dVar) {
        V2.r rVar = new V2.r(dVar, dVar.getContext());
        return p000a.a.A0(rVar, rVar, eVar);
    }

    public static final Object f(long j4, w2.c cVar) {
        p064q2.y yVar = p064q2.y.f10150a;
        if (j4 <= 0) {
            return yVar;
        }
        C0164h c0164h = new C0164h(1, p013d1.S.m(cVar));
        c0164h.r();
        if (j4 < Long.MAX_VALUE) {
            p079u2.g gVarF = c0164h.f2967h.f(p079u2.e.f11433d);
            C c4 = gVarF instanceof C ? (C) gVarF : null;
            if (c4 == null) {
                c4 = A.f2910a;
            }
            c4.n(j4, c0164h);
        }
        Object objQ = c0164h.q();
        return objQ == p083v2.a.f12117d ? objQ : yVar;
    }

    public static final void g(p079u2.i iVar) {
        X x3 = (X) iVar.f(C0175t.f2992e);
        if (x3 != null && !x3.isActive()) {
            throw x3.C();
        }
    }

    public static final p079u2.i h(p079u2.i iVar, p079u2.i iVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) iVar.A(bool, new C0173q(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.A(bool, new C0173q(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.z(iVar2);
        }
        p079u2.j jVar = p079u2.j.f11434d;
        p079u2.i iVar3 = (p079u2.i) iVar.A(jVar, new C0173q(1));
        Object objA = iVar2;
        if (zBooleanValue2) {
            objA = iVar2.A(jVar, new C0173q(2));
        }
        return iVar3.z((p079u2.i) objA);
    }

    public static final String i(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final X j(p079u2.i iVar) {
        X x3 = (X) iVar.f(C0175t.f2992e);
        if (x3 != null) {
            return x3;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final C0164h k(p079u2.d dVar) {
        C0164h c0164h;
        C0164h c0164h2;
        if (!(dVar instanceof V2.f)) {
            return new C0164h(1, dVar);
        }
        V2.f fVar = (V2.f) dVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V2.f.f5098k;
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            V2.u uVar = V2.a.f5088c;
            c0164h = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(fVar, uVar);
                c0164h2 = null;
                break;
            }
            if (obj instanceof C0164h) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(fVar, obj, uVar)) {
                        c0164h2 = (C0164h) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(fVar) == obj);
            } else if (obj != uVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0164h2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0164h.f2964j;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0164h2);
            if (!(obj2 instanceof C0171o) || ((C0171o) obj2).f2977d == null) {
                C0164h.f2963i.set(c0164h2, 536870911);
                atomicReferenceFieldUpdater2.set(c0164h2, C0158b.f2942a);
                c0164h = c0164h2;
            } else {
                c0164h2.n();
            }
            if (c0164h != null) {
                return c0164h;
            }
        }
        return new C0164h(2, dVar);
    }

    public static final void l(Throwable th, p079u2.i iVar) {
        try {
            InterfaceC0176u interfaceC0176u = (InterfaceC0176u) iVar.f(C0175t.f2991d);
            if (interfaceC0176u != null) {
                interfaceC0176u.G(th, iVar);
            } else {
                V2.a.f(th, iVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p064q2.a.a(runtimeException, th);
                th = runtimeException;
            }
            V2.a.f(th, iVar);
        }
    }

    public static final G m(X x3, boolean z3, b0 b0Var) {
        if (x3 instanceof f0) {
            return ((f0) x3).O(z3, b0Var);
        }
        return x3.u(b0Var.j(), z3, new a0(1, b0Var, b0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0));
    }

    public static final boolean n(InterfaceC0178w interfaceC0178w) {
        X x3 = (X) interfaceC0178w.n().f(C0175t.f2992e);
        if (x3 != null) {
            return x3.isActive();
        }
        return true;
    }

    public static final boolean o(p079u2.i iVar) {
        X x3 = (X) iVar.f(C0175t.f2992e);
        if (x3 != null) {
            return x3.isActive();
        }
        return true;
    }

    public static final boolean p(int i4) {
        return i4 == 1 || i4 == 2;
    }

    public static B q(InterfaceC0178w interfaceC0178w, p079u2.a aVar, EnumC0179x enumC0179x, D2.e eVar, int i4) {
        p079u2.i iVar = aVar;
        if ((i4 & 1) != 0) {
            iVar = p079u2.j.f11434d;
        }
        if ((i4 & 2) != 0) {
            enumC0179x = EnumC0179x.f2996d;
        }
        p079u2.i iVarR = r(interfaceC0178w, iVar);
        enumC0179x.getClass();
        B g0Var = enumC0179x == EnumC0179x.f2997e ? new g0(iVarR, eVar) : new B(iVarR, true, 1);
        g0Var.e0(enumC0179x, g0Var, eVar);
        return g0Var;
    }

    public static final p079u2.i r(InterfaceC0178w interfaceC0178w, p079u2.i iVar) {
        p079u2.i iVarH = h(interfaceC0178w.n(), iVar, true);
        X2.e eVar = F.f2914a;
        return (iVarH == eVar || iVarH.f(p079u2.e.f11433d) != null) ? iVarH : iVarH.z(eVar);
    }

    public static final Object s(Object obj) {
        return obj instanceof C0172p ? p064q2.a.b(((C0172p) obj).f2981a) : obj;
    }

    public static final void t(C0164h c0164h, p079u2.d dVar, boolean z3) {
        Object obj = C0164h.f2964j.get(c0164h);
        Throwable thF = c0164h.f(obj);
        Object objB = thF != null ? p064q2.a.b(thF) : c0164h.g(obj);
        if (!z3) {
            dVar.resumeWith(objB);
            return;
        }
        E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", dVar);
        V2.f fVar = (V2.f) dVar;
        w2.c cVar = fVar.f5100h;
        p079u2.i context = cVar.getContext();
        Object objN = V2.a.n(context, fVar.f5102j);
        s0 s0VarX = objN != V2.a.f5089d ? x(cVar, context, objN) : null;
        try {
            cVar.resumeWith(objB);
        } finally {
            if (s0VarX == null || s0VarX.f0()) {
                V2.a.i(context, objN);
            }
        }
    }

    public static final Object u(R2.d dVar, D2.e eVar) throws Throwable {
        M mA;
        p079u2.i iVarH;
        Thread threadCurrentThread = Thread.currentThread();
        p079u2.e eVar2 = p079u2.e.f11433d;
        p079u2.f fVar = (p079u2.f) dVar.f(eVar2);
        p079u2.j jVar = p079u2.j.f11434d;
        if (fVar == null) {
            mA = o0.a();
            iVarH = h(jVar, p018f.b.n(dVar, mA), true);
            X2.e eVar3 = F.f2914a;
            if (iVarH != eVar3 && iVarH.f(eVar2) == null) {
                iVarH = iVarH.z(eVar3);
            }
        } else {
            if (fVar instanceof M) {
            }
            mA = (M) o0.f2979a.get();
            iVarH = h(jVar, dVar, true);
            X2.e eVar4 = F.f2914a;
            if (iVarH != eVar4 && iVarH.f(eVar2) == null) {
                iVarH = iVarH.z(eVar4);
            }
        }
        C0159c c0159c = new C0159c(iVarH, threadCurrentThread, mA);
        c0159c.e0(EnumC0179x.f2996d, c0159c, eVar);
        M m4 = c0159c.f2945h;
        if (m4 != null) {
            int i4 = M.f2924i;
            m4.Y(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jA0 = m4 != null ? m4.a0() : Long.MAX_VALUE;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f2958d;
                if (!(atomicReferenceFieldUpdater.get(c0159c) instanceof S)) {
                    if (m4 != null) {
                        int i5 = M.f2924i;
                        m4.V(false);
                    }
                    Object objW = w(atomicReferenceFieldUpdater.get(c0159c));
                    C0172p c0172p = objW instanceof C0172p ? (C0172p) objW : null;
                    if (c0172p == null) {
                        return objW;
                    }
                    throw c0172p.f2981a;
                }
                LockSupport.parkNanos(c0159c, jA0);
            } catch (Throwable th) {
                if (m4 != null) {
                    int i6 = M.f2924i;
                    m4.V(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0159c.r(interruptedException);
        throw interruptedException;
    }

    public static final String v(p079u2.d dVar) {
        Object objB;
        if (dVar instanceof V2.f) {
            return ((V2.f) dVar).toString();
        }
        try {
            objB = dVar + '@' + i(dVar);
        } catch (Throwable th) {
            objB = p064q2.a.b(th);
        }
        if (p064q2.l.a(objB) != null) {
            objB = dVar.getClass().getName() + '@' + i(dVar);
        }
        return (String) objB;
    }

    public static final Object w(Object obj) {
        S s3;
        T t4 = obj instanceof T ? (T) obj : null;
        return (t4 == null || (s3 = t4.f2931a) == null) ? obj : s3;
    }

    public static final s0 x(p079u2.d dVar, p079u2.i iVar, Object obj) {
        s0 s0Var = null;
        if (!(dVar instanceof w2.d)) {
            return null;
        }
        if (iVar.f(t0.f2993d) != null) {
            w2.d callerFrame = (w2.d) dVar;
            while (!(callerFrame instanceof D) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof s0) {
                    s0Var = (s0) callerFrame;
                    break;
                }
            }
            if (s0Var != null) {
                s0Var.g0(iVar, obj);
            }
        }
        return s0Var;
    }

    public static final Object y(p079u2.i iVar, D2.e eVar, p079u2.d dVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        p079u2.i context = dVar.getContext();
        p079u2.i iVarZ = !((Boolean) iVar.A(Boolean.FALSE, new C0173q(0))).booleanValue() ? context.z(iVar) : h(context, iVar, false);
        g(iVarZ);
        if (iVarZ == context) {
            V2.r rVar = new V2.r(dVar, iVarZ);
            return p000a.a.A0(rVar, rVar, eVar);
        }
        p079u2.e eVar2 = p079u2.e.f11433d;
        if (E2.l.a(iVarZ.f(eVar2), context.f(eVar2))) {
            s0 s0Var = new s0(dVar, iVarZ);
            p079u2.i iVar2 = s0Var.f2940f;
            Object objN = V2.a.n(iVar2, null);
            try {
                return p000a.a.A0(s0Var, s0Var, eVar);
            } finally {
                V2.a.i(iVar2, objN);
            }
        }
        D d4 = new D(dVar, iVarZ);
        try {
            V2.a.j(p064q2.y.f10150a, p013d1.S.m(p013d1.S.h(eVar, d4, d4)));
            do {
                atomicIntegerFieldUpdater = D.f2912h;
                int i4 = atomicIntegerFieldUpdater.get(d4);
                if (i4 != 0) {
                    if (i4 != 2) {
                        throw new IllegalStateException("Already suspended");
                    }
                    Object objW = w(f0.f2958d.get(d4));
                    if (objW instanceof C0172p) {
                        throw ((C0172p) objW).f2981a;
                    }
                    return objW;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(d4, 0, 1));
            return p083v2.a.f12117d;
        } catch (Throwable th) {
            d4.resumeWith(p064q2.a.b(th));
            throw th;
        }
    }

    public static final Object z(C0087d c0087d) {
        Object obj;
        p079u2.i context = c0087d.getContext();
        g(context);
        p079u2.d dVarM = p013d1.S.m(c0087d);
        V2.f fVar = dVarM instanceof V2.f ? (V2.f) dVarM : null;
        p064q2.y yVar = p064q2.y.f10150a;
        p083v2.a aVar = p083v2.a.f12117d;
        if (fVar == null) {
            obj = yVar;
        } else {
            AbstractC0174s abstractC0174s = fVar.f5099g;
            if (abstractC0174s.T(context)) {
                fVar.f5101i = yVar;
                fVar.f2913f = 1;
                abstractC0174s.S(context, fVar);
            } else {
                p079u2.i iVarZ = context.z(new v0(v0.f2995e));
                fVar.f5101i = yVar;
                fVar.f2913f = 1;
                abstractC0174s.S(iVarZ, fVar);
            }
            obj = aVar;
        }
        return obj == aVar ? obj : yVar;
    }
}
