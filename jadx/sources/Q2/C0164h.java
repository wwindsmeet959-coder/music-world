package Q2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Q2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0164h extends E implements InterfaceC0162f, w2.d, u0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2963i = AtomicIntegerFieldUpdater.newUpdater(C0164h.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2964j = AtomicReferenceFieldUpdater.newUpdater(C0164h.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2965k = AtomicReferenceFieldUpdater.newUpdater(C0164h.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p079u2.d f2966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p079u2.i f2967h;

    public C0164h(int i4, p079u2.d dVar) {
        super(i4);
        this.f2966g = dVar;
        this.f2967h = dVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0158b.f2942a;
    }

    public static Object C(k0 k0Var, Object obj, int i4, D2.f fVar) {
        if ((obj instanceof C0172p) || !AbstractC0180y.p(i4)) {
            return obj;
        }
        if (fVar != null || (k0Var instanceof C0161e)) {
            return new C0171o(obj, k0Var instanceof C0161e ? (C0161e) k0Var : null, fVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(k0 k0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + k0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i4, D2.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2964j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof k0)) {
                if (obj2 instanceof C0165i) {
                    C0165i c0165i = (C0165i) obj2;
                    c0165i.getClass();
                    if (C0165i.f2968c.compareAndSet(c0165i, 0, 1)) {
                        if (fVar != null) {
                            l(fVar, c0165i.f2981a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objC = C((k0) obj2, obj, i4, fVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (!w()) {
                        n();
                    }
                    o(i4);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void B(AbstractC0174s abstractC0174s) {
        p064q2.y yVar = p064q2.y.f10150a;
        p079u2.d dVar = this.f2966g;
        V2.f fVar = dVar instanceof V2.f ? (V2.f) dVar : null;
        A(yVar, (fVar != null ? fVar.f5099g : null) == abstractC0174s ? 4 : this.f2913f, null);
    }

    @Override // Q2.u0
    public final void a(V2.s sVar, int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2963i;
            i5 = atomicIntegerFieldUpdater.get(this);
            if ((i5 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, ((i5 >> 29) << 29) + i4));
        u(sVar);
    }

    @Override // Q2.E
    public final void b(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2964j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof k0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0172p) {
                return;
            }
            if (!(obj instanceof C0171o)) {
                C0171o c0171o = new C0171o(obj, (C0161e) null, (D2.f) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0171o)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0171o c0171o2 = (C0171o) obj;
            if (c0171o2.f2978e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0171o c0171oA = C0171o.a(c0171o2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0171oA)) {
                    C0161e c0161e = c0171o2.f2975b;
                    if (c0161e != null) {
                        k(c0161e, cancellationException);
                    }
                    D2.f fVar = c0171o2.f2976c;
                    if (fVar != null) {
                        l(fVar, cancellationException, c0171o2.f2974a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // Q2.E
    public final p079u2.d c() {
        return this.f2966g;
    }

    @Override // Q2.InterfaceC0162f
    public final V2.u d(Object obj, D2.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2964j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof k0;
            V2.u uVar = AbstractC0180y.f3001a;
            if (!z3) {
                boolean z4 = obj2 instanceof C0171o;
                return null;
            }
            Object objC = C((k0) obj2, obj, this.f2913f, fVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                    if (w()) {
                        return uVar;
                    }
                    n();
                    return uVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // Q2.InterfaceC0162f
    public final void e(Object obj, D2.f fVar) {
        A(obj, this.f2913f, fVar);
    }

    @Override // Q2.E
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // Q2.E
    public final Object g(Object obj) {
        return obj instanceof C0171o ? ((C0171o) obj).f2974a : obj;
    }

    @Override // w2.d
    public final w2.d getCallerFrame() {
        p079u2.d dVar = this.f2966g;
        if (dVar instanceof w2.d) {
            return (w2.d) dVar;
        }
        return null;
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return this.f2967h;
    }

    @Override // Q2.InterfaceC0162f
    public final boolean h(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2964j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof k0)) {
                return false;
            }
            C0165i c0165i = new C0165i(this, th, (obj instanceof C0161e) || (obj instanceof V2.s));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0165i)) {
                    k0 k0Var = (k0) obj;
                    if (k0Var instanceof C0161e) {
                        k((C0161e) obj, th);
                    } else if (k0Var instanceof V2.s) {
                        m((V2.s) obj, th);
                    }
                    if (!w()) {
                        n();
                    }
                    o(this.f2913f);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // Q2.E
    public final Object j() {
        return f2964j.get(this);
    }

    public final void k(C0161e c0161e, Throwable th) {
        try {
            switch (c0161e.f2952a) {
                case 0:
                    ((ScheduledFuture) c0161e.f2953b).cancel(false);
                    break;
                case 1:
                    ((D2.c) c0161e.f2953b).invoke(th);
                    break;
                default:
                    ((G) c0161e.f2953b).a();
                    break;
            }
        } catch (Throwable th2) {
            AbstractC0180y.l(new B1.c("Exception in invokeOnCancellation handler for " + this, th2), this.f2967h);
        }
    }

    public final void l(D2.f fVar, Throwable th, Object obj) {
        p079u2.i iVar = this.f2967h;
        try {
            fVar.b(th, obj, iVar);
        } catch (Throwable th2) {
            AbstractC0180y.l(new B1.c("Exception in resume onCancellation handler for " + this, th2), iVar);
        }
    }

    public final void m(V2.s sVar, Throwable th) {
        p079u2.i iVar = this.f2967h;
        int i4 = f2963i.get(this) & 536870911;
        if (i4 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sVar.g(i4, iVar);
        } catch (Throwable th2) {
            AbstractC0180y.l(new B1.c("Exception in invokeOnCancellation handler for " + this, th2), iVar);
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2965k;
        G g4 = (G) atomicReferenceFieldUpdater.get(this);
        if (g4 == null) {
            return;
        }
        g4.a();
        atomicReferenceFieldUpdater.set(this, j0.f2972d);
    }

    public final void o(int i4) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        do {
            atomicIntegerFieldUpdater = f2963i;
            i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = i5 >> 29;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                p079u2.d dVar = this.f2966g;
                boolean z3 = i4 == 4;
                if (z3 || !(dVar instanceof V2.f) || AbstractC0180y.p(i4) != AbstractC0180y.p(this.f2913f)) {
                    AbstractC0180y.t(this, dVar, z3);
                    return;
                }
                V2.f fVar = (V2.f) dVar;
                AbstractC0174s abstractC0174s = fVar.f5099g;
                p079u2.i context = fVar.f5100h.getContext();
                if (abstractC0174s.T(context)) {
                    abstractC0174s.R(context, this);
                    return;
                }
                M mA = o0.a();
                if (mA.Z()) {
                    mA.W(this);
                    return;
                }
                mA.Y(true);
                try {
                    AbstractC0180y.t(this, dVar, true);
                    do {
                    } while (mA.b0());
                } catch (Throwable th) {
                    try {
                        i(th);
                    } finally {
                        mA.V(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 1073741824 + (536870911 & i5)));
    }

    public Throwable p(f0 f0Var) {
        return f0Var.C();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        boolean zW = w();
        do {
            atomicIntegerFieldUpdater = f2963i;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zW) {
                    z();
                }
                Object obj = f2964j.get(this);
                if (obj instanceof C0172p) {
                    throw ((C0172p) obj).f2981a;
                }
                if (AbstractC0180y.p(this.f2913f)) {
                    X x3 = (X) this.f2967h.f(C0175t.f2992e);
                    if (x3 != null && !x3.isActive()) {
                        CancellationException cancellationExceptionC = x3.C();
                        b(cancellationExceptionC);
                        throw cancellationExceptionC;
                    }
                }
                return g(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE + (536870911 & i4)));
        if (((G) f2965k.get(this)) == null) {
            s();
        }
        if (zW) {
            z();
        }
        return p083v2.a.f12117d;
    }

    public final void r() {
        G gS = s();
        if (gS == null || (f2964j.get(this) instanceof k0)) {
            return;
        }
        gS.a();
        f2965k.set(this, j0.f2972d);
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        Throwable thA = p064q2.l.a(obj);
        if (thA != null) {
            obj = new C0172p(thA, false);
        }
        A(obj, this.f2913f, null);
    }

    public final G s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        X x3 = (X) this.f2967h.f(C0175t.f2992e);
        if (x3 == null) {
            return null;
        }
        G gM = AbstractC0180y.m(x3, true, new C0166j(this, 0));
        do {
            atomicReferenceFieldUpdater = f2965k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, gM)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return gM;
    }

    public final void t(D2.c cVar) {
        u(new C0161e(1, cVar));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(y());
        sb.append('(');
        sb.append(AbstractC0180y.v(this.f2966g));
        sb.append("){");
        Object obj = f2964j.get(this);
        if (obj instanceof k0) {
            str = "Active";
        } else {
            str = obj instanceof C0165i ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0180y.i(this));
        return sb.toString();
    }

    public final void u(k0 k0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2964j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0158b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, k0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof C0161e) || (obj instanceof V2.s)) {
                x(k0Var, obj);
                throw null;
            }
            if (obj instanceof C0172p) {
                C0172p c0172p = (C0172p) obj;
                c0172p.getClass();
                if (!C0172p.f2980b.compareAndSet(c0172p, 0, 1)) {
                    x(k0Var, obj);
                    throw null;
                }
                if (obj instanceof C0165i) {
                    if (!(obj instanceof C0172p)) {
                        c0172p = null;
                    }
                    Throwable th = c0172p != null ? c0172p.f2981a : null;
                    if (k0Var instanceof C0161e) {
                        k((C0161e) k0Var, th);
                        return;
                    } else {
                        m((V2.s) k0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0171o)) {
                if (k0Var instanceof V2.s) {
                    return;
                }
                C0171o c0171o = new C0171o(obj, (C0161e) k0Var, (D2.f) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0171o)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0171o c0171o2 = (C0171o) obj;
            if (c0171o2.f2975b != null) {
                x(k0Var, obj);
                throw null;
            }
            if (k0Var instanceof V2.s) {
                return;
            }
            C0161e c0161e = (C0161e) k0Var;
            Throwable th2 = c0171o2.f2978e;
            if (th2 != null) {
                k(c0161e, th2);
                return;
            }
            C0171o c0171oA = C0171o.a(c0171o2, c0161e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0171oA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    @Override // Q2.InterfaceC0162f
    public final void v(Object obj) {
        o(this.f2913f);
    }

    public final boolean w() {
        if (this.f2913f == 2) {
            p079u2.d dVar = this.f2966g;
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", dVar);
            if (V2.f.f5098k.get((V2.f) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        p079u2.d dVar = this.f2966g;
        Throwable th = null;
        V2.f fVar = dVar instanceof V2.f ? (V2.f) dVar : null;
        if (fVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V2.f.f5098k;
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                V2.u uVar = V2.a.f5088c;
                if (obj != uVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(fVar, uVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(fVar) == uVar);
            }
            if (th == null) {
                return;
            }
            n();
            h(th);
        }
    }
}
