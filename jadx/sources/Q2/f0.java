package Q2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements X, l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2958d = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2959e = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public f0(boolean z3) {
        this._state$volatile = z3 ? AbstractC0180y.f3010j : AbstractC0180y.f3009i;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:7:0x0014 */
    public static C0168l S(V2.j jVar) {
        while (jVar.h()) {
            V2.j jVarE = jVar.e();
            if (jVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V2.j.f5113e;
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                while (true) {
                    jVar = (V2.j) obj;
                    if (!jVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVar);
                }
            } else {
                jVar = jVarE;
            }
        }
        while (true) {
            jVar = jVar.g();
            if (!jVar.h()) {
                if (jVar instanceof C0168l) {
                    return (C0168l) jVar;
                }
                if (jVar instanceof h0) {
                    return null;
                }
            }
        }
    }

    public static String Z(Object obj) {
        if (!(obj instanceof e0)) {
            if (obj instanceof S) {
                return ((S) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C0172p ? "Cancelled" : "Completed";
        }
        e0 e0Var = (e0) obj;
        if (e0Var.d()) {
            return "Cancelling";
        }
        return e0.f2954e.get(e0Var) != 0 ? "Completing" : "Active";
    }

    @Override // p079u2.i
    public final Object A(Object obj, D2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // Q2.X
    public final Object B(w2.c cVar) {
        Object obj;
        p064q2.y yVar;
        do {
            obj = f2958d.get(this);
            boolean z3 = obj instanceof S;
            yVar = p064q2.y.f10150a;
            if (!z3) {
                AbstractC0180y.g(cVar.getContext());
                return yVar;
            }
        } while (Y(obj) < 0);
        C0164h c0164h = new C0164h(1, p013d1.S.m(cVar));
        c0164h.r();
        c0164h.u(new C0161e(2, AbstractC0180y.m(this, true, new C0166j(c0164h, 1))));
        Object objQ = c0164h.q();
        p083v2.a aVar = p083v2.a.f12117d;
        if (objQ != aVar) {
            objQ = yVar;
        }
        return objQ == aVar ? objQ : yVar;
    }

    @Override // Q2.X
    public final CancellationException C() {
        CancellationException cancellationException;
        Object obj = f2958d.get(this);
        if (!(obj instanceof e0)) {
            if (obj instanceof S) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0172p)) {
                return new Y(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0172p) obj).f2981a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new Y(w(), th, this) : cancellationException;
        }
        Throwable thB = ((e0) obj).b();
        if (thB == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = w();
        }
        return new Y(strConcat, thB, this);
    }

    public final Throwable D(Object obj) {
        Throwable thB;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        f0 f0Var = (f0) ((l0) obj);
        Object obj2 = f2958d.get(f0Var);
        if (obj2 instanceof e0) {
            thB = ((e0) obj2).b();
        } else if (obj2 instanceof C0172p) {
            thB = ((C0172p) obj2).f2981a;
        } else {
            if (obj2 instanceof S) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thB = null;
        }
        CancellationException y3 = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (y3 == null) {
            y3 = new Y("Parent job is ".concat(Z(obj2)), thB, f0Var);
        }
        return y3;
    }

    public final Object E(e0 e0Var, Object obj) {
        Throwable thF;
        C0172p c0172p = obj instanceof C0172p ? (C0172p) obj : null;
        Throwable th = c0172p != null ? c0172p.f2981a : null;
        synchronized (e0Var) {
            e0Var.d();
            ArrayList<Throwable> arrayListE = e0Var.e(th);
            thF = F(e0Var, arrayListE);
            if (thF != null && arrayListE.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                for (Throwable th2 : arrayListE) {
                    if (th2 != thF && th2 != thF && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p064q2.a.a(thF, th2);
                    }
                }
            }
        }
        if (thF != null && thF != th) {
            obj = new C0172p(thF, false);
        }
        if (thF != null && (t(thF) || L(thF))) {
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally", obj);
            C0172p.f2980b.compareAndSet((C0172p) obj, 0, 1);
        }
        U(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2958d;
        Object t4 = obj instanceof S ? new T((S) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, e0Var, t4) && atomicReferenceFieldUpdater.get(this) == e0Var) {
        }
        y(e0Var, obj);
        return obj;
    }

    public final Throwable F(e0 e0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (e0Var.d()) {
                return new Y(w(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof q0) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof q0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean H() {
        return true;
    }

    public boolean J() {
        return this instanceof C0170n;
    }

    public final h0 K(S s3) {
        h0 h0VarC = s3.c();
        if (h0VarC != null) {
            return h0VarC;
        }
        if (s3 instanceof H) {
            return new h0();
        }
        if (s3 instanceof b0) {
            X((b0) s3);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + s3).toString());
    }

    public boolean L(Throwable th) {
        return false;
    }

    public void M(B1.c cVar) {
        throw cVar;
    }

    public final void N(X x3) {
        j0 j0Var = j0.f2972d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2959e;
        if (x3 == null) {
            atomicReferenceFieldUpdater.set(this, j0Var);
            return;
        }
        x3.start();
        InterfaceC0167k interfaceC0167kJ = x3.j(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0167kJ);
        if (f2958d.get(this) instanceof S) {
            return;
        }
        interfaceC0167kJ.a();
        atomicReferenceFieldUpdater.set(this, j0Var);
    }

    public final G O(boolean z3, b0 b0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        j0 j0Var;
        boolean z4;
        boolean zD;
        b0Var.f2943g = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f2958d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z5 = obj instanceof H;
            j0Var = j0.f2972d;
            z4 = true;
            if (!z5) {
                if (!(obj instanceof S)) {
                    z4 = false;
                    break;
                }
                S s3 = (S) obj;
                h0 h0VarC = s3.c();
                if (h0VarC == null) {
                    E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.JobNode", obj);
                    X((b0) obj);
                } else {
                    if (b0Var.j()) {
                        e0 e0Var = s3 instanceof e0 ? (e0) s3 : null;
                        Throwable thB = e0Var != null ? e0Var.b() : null;
                        if (thB != null) {
                            if (z3) {
                                b0Var.k(thB);
                            }
                            return j0Var;
                        }
                        zD = h0VarC.d(b0Var, 5);
                    } else {
                        zD = h0VarC.d(b0Var, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                H h4 = (H) obj;
                if (h4.f2915d) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, b0Var)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    W(h4);
                }
            }
        }
        if (z4) {
            return b0Var;
        }
        if (z3) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0172p c0172p = obj2 instanceof C0172p ? (C0172p) obj2 : null;
            b0Var.k(c0172p != null ? c0172p.f2981a : null);
        }
        return j0Var;
    }

    public boolean P() {
        return this instanceof C0159c;
    }

    public final boolean Q(Object obj) {
        Object objA0;
        do {
            objA0 = a0(f2958d.get(this), obj);
            if (objA0 == AbstractC0180y.f3004d) {
                return false;
            }
            if (objA0 == AbstractC0180y.f3005e) {
                return true;
            }
        } while (objA0 == AbstractC0180y.f3006f);
        o(objA0);
        return true;
    }

    public final Object R(Object obj) {
        Object objA0;
        do {
            objA0 = a0(f2958d.get(this), obj);
            if (objA0 == AbstractC0180y.f3004d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0172p c0172p = obj instanceof C0172p ? (C0172p) obj : null;
                throw new IllegalStateException(str, c0172p != null ? c0172p.f2981a : null);
            }
        } while (objA0 == AbstractC0180y.f3006f);
        return objA0;
    }

    public final void T(h0 h0Var, Throwable th) {
        h0Var.d(new V2.h(4), 4);
        Object obj = V2.j.f5112d.get(h0Var);
        E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj);
        B1.c cVar = null;
        for (V2.j jVarG = (V2.j) obj; !jVarG.equals(h0Var); jVarG = jVarG.g()) {
            if ((jVarG instanceof b0) && ((b0) jVarG).j()) {
                try {
                    ((b0) jVarG).k(th);
                } catch (Throwable th2) {
                    if (cVar != null) {
                        p064q2.a.a(cVar, th2);
                    } else {
                        cVar = new B1.c("Exception in completion handler " + jVarG + " for " + this, th2);
                    }
                }
            }
        }
        if (cVar != null) {
            M(cVar);
        }
        t(th);
    }

    public void U(Object obj) {
    }

    public void V() {
    }

    public final void W(H h4) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h0 h0Var = new h0();
        Object q4 = h0Var;
        if (!h4.f2915d) {
            q4 = new Q(h0Var);
        }
        do {
            atomicReferenceFieldUpdater = f2958d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, h4, q4)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == h4);
    }

    public final void X(b0 b0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h0 h0Var = new h0();
        b0Var.getClass();
        V2.j.f5113e.set(h0Var, b0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = V2.j.f5112d;
        atomicReferenceFieldUpdater2.set(h0Var, b0Var);
        loop0: while (atomicReferenceFieldUpdater2.get(b0Var) == b0Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(b0Var, b0Var, h0Var)) {
                    h0Var.f(b0Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(b0Var) == b0Var);
        }
        V2.j jVarG = b0Var.g();
        do {
            atomicReferenceFieldUpdater = f2958d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, b0Var, jVarG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == b0Var);
    }

    public final int Y(Object obj) {
        boolean z3 = obj instanceof H;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2958d;
        if (z3) {
            if (((H) obj).f2915d) {
                return 0;
            }
            H h4 = AbstractC0180y.f3010j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, h4)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            V();
            return 1;
        }
        if (!(obj instanceof Q)) {
            return 0;
        }
        h0 h0Var = ((Q) obj).f2930d;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, h0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        V();
        return 1;
    }

    public final Object a0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof S)) {
            return AbstractC0180y.f3004d;
        }
        if (((obj instanceof H) || (obj instanceof b0)) && !(obj instanceof C0168l) && !(obj2 instanceof C0172p)) {
            S s3 = (S) obj;
            Object t4 = obj2 instanceof S ? new T((S) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f2958d;
                if (atomicReferenceFieldUpdater.compareAndSet(this, s3, t4)) {
                    U(obj2);
                    y(s3, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == s3);
            return AbstractC0180y.f3006f;
        }
        S s4 = (S) obj;
        h0 h0VarK = K(s4);
        if (h0VarK == null) {
            return AbstractC0180y.f3006f;
        }
        e0 e0Var = s4 instanceof e0 ? (e0) s4 : null;
        if (e0Var == null) {
            e0Var = new e0(h0VarK, null);
        }
        synchronized (e0Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e0.f2954e;
                if (atomicIntegerFieldUpdater.get(e0Var) != 0) {
                    return AbstractC0180y.f3004d;
                }
                atomicIntegerFieldUpdater.set(e0Var, 1);
                if (e0Var != s4) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2958d;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, s4, e0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != s4) {
                            return AbstractC0180y.f3006f;
                        }
                    }
                }
                boolean zD = e0Var.d();
                C0172p c0172p = obj2 instanceof C0172p ? (C0172p) obj2 : null;
                if (c0172p != null) {
                    e0Var.a(c0172p.f2981a);
                }
                Throwable thB = zD ? null : e0Var.b();
                if (thB != null) {
                    T(h0VarK, thB);
                }
                C0168l c0168lS = S(h0VarK);
                if (c0168lS != null && b0(e0Var, c0168lS, obj2)) {
                    return AbstractC0180y.f3005e;
                }
                h0VarK.d(new V2.h(2), 2);
                C0168l c0168lS2 = S(h0VarK);
                return (c0168lS2 == null || !b0(e0Var, c0168lS2, obj2)) ? E(e0Var, obj2) : AbstractC0180y.f3005e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Q2.X
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new Y(w(), null, this);
        }
        s(cancellationException);
    }

    public final boolean b0(e0 e0Var, C0168l c0168l, Object obj) {
        while (AbstractC0180y.m(c0168l.f2973h, false, new d0(this, e0Var, c0168l, obj)) == j0.f2972d) {
            c0168l = S(c0168l);
            if (c0168l == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p079u2.i
    public final p079u2.g f(p079u2.h hVar) {
        return p018f.b.i(this, hVar);
    }

    @Override // p079u2.g
    public final p079u2.h getKey() {
        return C0175t.f2992e;
    }

    @Override // Q2.X
    public final G i(D2.c cVar) {
        return O(true, new W(0, cVar));
    }

    @Override // Q2.X
    public boolean isActive() {
        Object obj = f2958d.get(this);
        return (obj instanceof S) && ((S) obj).isActive();
    }

    @Override // Q2.X
    public final InterfaceC0167k j(f0 f0Var) {
        C0168l c0168l = new C0168l(f0Var);
        c0168l.f2943g = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2958d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof H) {
                H h4 = (H) obj;
                if (h4.f2915d) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0168l)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                W(h4);
            } else {
                boolean z3 = obj instanceof S;
                j0 j0Var = j0.f2972d;
                Throwable thB = null;
                if (!z3) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0172p c0172p = obj2 instanceof C0172p ? (C0172p) obj2 : null;
                    c0168l.k(c0172p != null ? c0172p.f2981a : null);
                    return j0Var;
                }
                h0 h0VarC = ((S) obj).c();
                if (h0VarC != null) {
                    if (h0VarC.d(c0168l, 7)) {
                        break;
                    }
                    boolean zD = h0VarC.d(c0168l, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof e0) {
                        thB = ((e0) obj3).b();
                    } else {
                        C0172p c0172p2 = obj3 instanceof C0172p ? (C0172p) obj3 : null;
                        if (c0172p2 != null) {
                            thB = c0172p2.f2981a;
                        }
                    }
                    c0168l.k(thB);
                    if (zD) {
                        break;
                    }
                    return j0Var;
                }
                E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.JobNode", obj);
                X((b0) obj);
            }
        }
        return c0168l;
    }

    @Override // p079u2.i
    public final p079u2.i k(p079u2.h hVar) {
        return p018f.b.k(this, hVar);
    }

    public void o(Object obj) {
    }

    public void p(Object obj) {
        o(obj);
    }

    public final Object q(w2.c cVar) throws Throwable {
        Object obj;
        do {
            obj = f2958d.get(this);
            if (!(obj instanceof S)) {
                if (obj instanceof C0172p) {
                    throw ((C0172p) obj).f2981a;
                }
                return AbstractC0180y.w(obj);
            }
        } while (Y(obj) < 0);
        c0 c0Var = new c0(p013d1.S.m(cVar), this);
        c0Var.r();
        c0Var.u(new C0161e(2, AbstractC0180y.m(this, true, new W(1, c0Var))));
        return c0Var.q();
    }

    public final boolean r(Object obj) {
        V2.u uVar;
        Object objA0 = AbstractC0180y.f3004d;
        if (J()) {
            do {
                Object obj2 = f2958d.get(this);
                if (obj2 instanceof S) {
                    if (obj2 instanceof e0) {
                        e0 e0Var = (e0) obj2;
                        e0Var.getClass();
                        if (e0.f2954e.get(e0Var) != 0) {
                        }
                    }
                    objA0 = a0(obj2, new C0172p(D(obj), false));
                }
                objA0 = AbstractC0180y.f3004d;
                break;
            } while (objA0 == AbstractC0180y.f3006f);
            if (objA0 == AbstractC0180y.f3005e) {
                return true;
            }
        }
        if (objA0 == AbstractC0180y.f3004d) {
            Throwable thD = null;
            loop1: while (true) {
                Object obj3 = f2958d.get(this);
                if (obj3 instanceof e0) {
                    synchronized (obj3) {
                        try {
                            e0 e0Var2 = (e0) obj3;
                            e0Var2.getClass();
                            if (e0.f2956g.get(e0Var2) == AbstractC0180y.f3008h) {
                                uVar = AbstractC0180y.f3007g;
                            } else {
                                boolean zD = ((e0) obj3).d();
                                if (thD == null) {
                                    thD = D(obj);
                                }
                                ((e0) obj3).a(thD);
                                Throwable thB = zD ? null : ((e0) obj3).b();
                                if (thB != null) {
                                    T(((e0) obj3).f2957d, thB);
                                }
                                uVar = AbstractC0180y.f3004d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (obj3 instanceof S) {
                    if (thD == null) {
                        thD = D(obj);
                    }
                    S s3 = (S) obj3;
                    if (s3.isActive()) {
                        h0 h0VarK = K(s3);
                        if (h0VarK == null) {
                            continue;
                        } else {
                            e0 e0Var3 = new e0(h0VarK, thD);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2958d;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, s3, e0Var3)) {
                                    T(h0VarK, thD);
                                    uVar = AbstractC0180y.f3004d;
                                } else if (atomicReferenceFieldUpdater.get(this) != s3) {
                                }
                            }
                        }
                    } else {
                        Object objA1 = a0(obj3, new C0172p(thD, false));
                        if (objA1 == AbstractC0180y.f3004d) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objA1 != AbstractC0180y.f3006f) {
                            objA0 = objA1;
                            break;
                        }
                    }
                } else {
                    uVar = AbstractC0180y.f3007g;
                }
                objA0 = uVar;
                break;
            }
        }
        if (objA0 != AbstractC0180y.f3004d && objA0 != AbstractC0180y.f3005e) {
            if (objA0 == AbstractC0180y.f3007g) {
                return false;
            }
            o(objA0);
        }
        return true;
    }

    public void s(CancellationException cancellationException) {
        r(cancellationException);
    }

    @Override // Q2.X
    public final boolean start() {
        int iY;
        do {
            iY = Y(f2958d.get(this));
            if (iY == 0) {
                return false;
            }
        } while (iY != 1);
        return true;
    }

    public final boolean t(Throwable th) {
        if (P()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC0167k interfaceC0167k = (InterfaceC0167k) f2959e.get(this);
        if (interfaceC0167k == null || interfaceC0167k == j0.f2972d) {
            return z3;
        }
        return interfaceC0167k.b(th) || z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + Z(f2958d.get(this)) + '}');
        sb.append('@');
        sb.append(AbstractC0180y.i(this));
        return sb.toString();
    }

    @Override // Q2.X
    public final G u(boolean z3, boolean z4, a0 a0Var) {
        return O(z4, z3 ? new V(a0Var) : new W(0, a0Var));
    }

    public String w() {
        return "Job was cancelled";
    }

    public boolean x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return r(th) && H();
    }

    public final void y(S s3, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2959e;
        InterfaceC0167k interfaceC0167k = (InterfaceC0167k) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0167k != null) {
            interfaceC0167k.a();
            atomicReferenceFieldUpdater.set(this, j0.f2972d);
        }
        B1.c cVar = null;
        C0172p c0172p = obj instanceof C0172p ? (C0172p) obj : null;
        Throwable th = c0172p != null ? c0172p.f2981a : null;
        if (s3 instanceof b0) {
            try {
                ((b0) s3).k(th);
                return;
            } catch (Throwable th2) {
                M(new B1.c("Exception in completion handler " + s3 + " for " + this, th2));
                return;
            }
        }
        h0 h0VarC = s3.c();
        if (h0VarC != null) {
            h0VarC.d(new V2.h(1), 1);
            Object obj2 = V2.j.f5112d.get(h0VarC);
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
            for (V2.j jVarG = (V2.j) obj2; !jVarG.equals(h0VarC); jVarG = jVarG.g()) {
                if (jVarG instanceof b0) {
                    try {
                        ((b0) jVarG).k(th);
                    } catch (Throwable th3) {
                        if (cVar != null) {
                            p064q2.a.a(cVar, th3);
                        } else {
                            cVar = new B1.c("Exception in completion handler " + jVarG + " for " + this, th3);
                        }
                    }
                }
            }
            if (cVar != null) {
                M(cVar);
            }
        }
    }

    @Override // p079u2.i
    public final p079u2.i z(p079u2.i iVar) {
        return p018f.b.n(this, iVar);
    }
}
