package Y2;

import Q2.C0163g;
import Q2.InterfaceC0162f;
import Q2.u0;
import V2.s;
import V2.u;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5335c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5336d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5337e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5338f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5339g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0163g f5341b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i4, int i5) {
        this.f5340a = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException(B.j.g(i4, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i5 < 0 || i5 > i4) {
            throw new IllegalArgumentException(B.j.g(i4, "The number of acquired permits should be in 0..").toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i4 - i5;
        this.f5341b = new C0163g(1, this);
    }

    public final boolean a(u0 u0Var) {
        Object objD;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5337e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f5338f.getAndIncrement(this);
        f fVar = f.f5333l;
        long j4 = andIncrement / ((long) j.f5347f);
        loop0: while (true) {
            objD = V2.a.d(kVar, j4, fVar);
            if (!V2.a.g(objD)) {
                s sVarE = V2.a.e(objD);
                while (true) {
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f5131c >= sVarE.f5131c) {
                        break loop0;
                    }
                    if (!sVarE.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarE)) {
                            if (!sVar.e()) {
                                break loop0;
                            }
                            sVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == sVar);
                    if (sVarE.e()) {
                        sVarE.d();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) V2.a.e(objD);
        int i4 = (int) (andIncrement % ((long) j.f5347f));
        AtomicReferenceArray atomicReferenceArray = kVar2.f5348e;
        while (!atomicReferenceArray.compareAndSet(i4, null, u0Var)) {
            if (atomicReferenceArray.get(i4) != null) {
                u uVar = j.f5343b;
                u uVar2 = j.f5344c;
                while (!atomicReferenceArray.compareAndSet(i4, uVar, uVar2)) {
                    if (atomicReferenceArray.get(i4) != uVar) {
                        return false;
                    }
                }
                if (u0Var instanceof InterfaceC0162f) {
                    ((InterfaceC0162f) u0Var).e(y.f10150a, this.f5341b);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + u0Var).toString());
            }
        }
        u0Var.a(kVar2, i4);
        return true;
    }

    public final void b() {
        int i4;
        Object objD;
        boolean z3;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5339g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i5 = this.f5340a;
            if (andIncrement >= i5) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= i5) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, i5));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i5).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5335c;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f5336d.getAndIncrement(this);
            long j4 = andIncrement2 / ((long) j.f5347f);
            g gVar = g.f5334l;
            while (true) {
                objD = V2.a.d(kVar, j4, gVar);
                if (!V2.a.g(objD)) {
                    s sVarE = V2.a.e(objD);
                    while (true) {
                        s sVar = (s) atomicReferenceFieldUpdater.get(this);
                        if (sVar.f5131c >= sVarE.f5131c) {
                            break;
                        }
                        if (!sVarE.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarE)) {
                                if (!sVar.e()) {
                                    break;
                                }
                                sVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == sVar);
                        if (sVarE.e()) {
                            sVarE.d();
                        }
                    }
                } else {
                    break;
                }
            }
            k kVar2 = (k) V2.a.e(objD);
            kVar2.a();
            z3 = false;
            if (kVar2.f5131c <= j4) {
                int i6 = (int) (andIncrement2 % ((long) j.f5347f));
                u uVar = j.f5343b;
                AtomicReferenceArray atomicReferenceArray = kVar2.f5348e;
                Object andSet = atomicReferenceArray.getAndSet(i6, uVar);
                if (andSet == null) {
                    int i7 = j.f5342a;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i7) {
                            u uVar2 = j.f5343b;
                            u uVar3 = j.f5345d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i6, uVar2, uVar3)) {
                                    z3 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i6) == uVar2);
                            z3 = !z3;
                            break;
                        }
                        if (atomicReferenceArray.get(i6) == j.f5344c) {
                            z3 = true;
                            break;
                        }
                        i8++;
                    }
                } else if (andSet != j.f5346e) {
                    if (!(andSet instanceof InterfaceC0162f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0162f interfaceC0162f = (InterfaceC0162f) andSet;
                    u uVarD = interfaceC0162f.d(y.f10150a, this.f5341b);
                    if (uVarD != null) {
                        interfaceC0162f.v(uVarD);
                        z3 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z3);
    }
}
