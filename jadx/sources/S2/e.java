package S2;

import E2.A;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.InterfaceC0162f;
import Q2.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p013d1.S;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public class e implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3193f = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3194g = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3195h = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3196i = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3197j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3198k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3199l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3200m = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3201n = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.c f3203e;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public e(int i4, D2.c cVar) {
        this.f3202d = i4;
        this.f3203e = cVar;
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.j("Invalid channel capacity: ", ", should be >=0", i4).toString());
        }
        m mVar = g.f3205a;
        this.bufferEnd$volatile = i4 != 0 ? i4 != Integer.MAX_VALUE ? i4 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f3195h.get(this);
        m mVar2 = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar2;
        this.receiveSegment$volatile = mVar2;
        if (x()) {
            mVar2 = g.f3205a;
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>", mVar2);
        }
        this.bufferEndSegment$volatile = mVar2;
        this._closeCause$volatile = g.f3223s;
    }

    public static boolean C(Object obj) {
        if (obj instanceof InterfaceC0162f) {
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>", obj);
            return g.a((InterfaceC0162f) obj, y.f10150a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final m c(e eVar, long j4, m mVar) {
        Object objD;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        long j6;
        eVar.getClass();
        m mVar2 = g.f3205a;
        f fVar = f.f3204l;
        loop0: while (true) {
            objD = V2.a.d(mVar, j4, fVar);
            if (!V2.a.g(objD)) {
                V2.s sVarE = V2.a.e(objD);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3197j;
                    V2.s sVar = (V2.s) atomicReferenceFieldUpdater.get(eVar);
                    if (sVar.f5131c >= sVarE.f5131c) {
                        break loop0;
                    }
                    if (!sVarE.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(eVar, sVar, sVarE)) {
                            if (!sVar.e()) {
                                break loop0;
                            }
                            sVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(eVar) == sVar);
                    if (sVarE.e()) {
                        sVarE.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zG = V2.a.g(objD);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3194g;
        if (zG) {
            eVar.k();
            if (mVar.f5131c * ((long) g.f3206b) >= atomicLongFieldUpdater2.get(eVar)) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) V2.a.e(objD);
        long j7 = mVar3.f5131c;
        if (j7 <= j4) {
            return mVar3;
        }
        long j8 = ((long) g.f3206b) * j7;
        do {
            atomicLongFieldUpdater = f3193f;
            j5 = atomicLongFieldUpdater.get(eVar);
            j6 = 1152921504606846975L & j5;
            if (j6 >= j8) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(eVar, j5, j6 + (((long) ((int) (j5 >> 60))) << 60)));
        if (j7 * ((long) g.f3206b) >= atomicLongFieldUpdater2.get(eVar)) {
            return null;
        }
        mVar3.a();
        return null;
    }

    public static final void d(e eVar, Object obj, C0164h c0164h) {
        D2.c cVar = eVar.f3203e;
        if (cVar != null) {
            V2.a.a(cVar, obj, c0164h.f2967h);
        }
        c0164h.resumeWith(p064q2.a.b(eVar.s()));
    }

    public static final int e(e eVar, m mVar, int i4, Object obj, long j4, Object obj2, boolean z3) {
        eVar.getClass();
        mVar.m(i4, obj);
        if (z3) {
            return eVar.E(mVar, i4, obj, j4, obj2, z3);
        }
        Object objK = mVar.k(i4);
        if (objK == null) {
            if (eVar.h(j4)) {
                if (mVar.j(null, i4, g.f3208d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.j(null, i4, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof u0) {
            mVar.m(i4, null);
            if (eVar.B(objK, obj)) {
                mVar.n(i4, g.f3213i);
                return 0;
            }
            V2.u uVar = g.f3215k;
            if (mVar.f3230f.getAndSet((i4 * 2) + 1, uVar) != uVar) {
                mVar.l(i4, true);
            }
            return 5;
        }
        return eVar.E(mVar, i4, obj, j4, obj2, z3);
    }

    public static void u(e eVar) {
        eVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3196i;
        if ((atomicLongFieldUpdater.addAndGet(eVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(eVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(u0 u0Var, boolean z3) {
        if (u0Var instanceof InterfaceC0162f) {
            ((p079u2.d) u0Var).resumeWith(p064q2.a.b(z3 ? r() : s()));
            return;
        }
        if (!(u0Var instanceof c)) {
            throw new IllegalStateException(("Unexpected waiter: " + u0Var).toString());
        }
        c cVar = (c) u0Var;
        C0164h c0164h = cVar.f3191e;
        E2.l.b(c0164h);
        cVar.f3191e = null;
        cVar.f3190d = g.f3216l;
        Throwable thQ = cVar.f3192f.q();
        if (thQ == null) {
            c0164h.resumeWith(Boolean.FALSE);
        } else {
            c0164h.resumeWith(p064q2.a.b(thQ));
        }
    }

    public final boolean B(Object obj, Object obj2) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC0162f) {
                E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>", obj);
                return g.a((InterfaceC0162f) obj, obj2, this.f3203e != null ? f() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>", obj);
        c cVar = (c) obj;
        C0164h c0164h = cVar.f3191e;
        E2.l.b(c0164h);
        cVar.f3191e = null;
        cVar.f3190d = obj2;
        Boolean bool = Boolean.TRUE;
        D2.c cVar2 = cVar.f3192f.f3203e;
        return g.a(c0164h, bool, cVar2 != null ? new b(cVar2, obj2, 0) : null);
    }

    public final Object D(m mVar, int i4, long j4, Object obj) {
        Object objK = mVar.k(i4);
        AtomicReferenceArray atomicReferenceArray = mVar.f3230f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3193f;
        if (objK == null) {
            if (j4 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return g.f3218n;
                }
                if (mVar.j(objK, i4, obj)) {
                    o();
                    return g.f3217m;
                }
            }
        } else if (objK == g.f3208d && mVar.j(objK, i4, g.f3213i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i4 * 2);
            mVar.m(i4, null);
            return obj2;
        }
        while (true) {
            Object objK2 = mVar.k(i4);
            if (objK2 == null || objK2 == g.f3209e) {
                if (j4 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.j(objK2, i4, g.f3212h)) {
                        o();
                        return g.f3219o;
                    }
                } else {
                    if (obj == null) {
                        return g.f3218n;
                    }
                    if (mVar.j(objK2, i4, obj)) {
                        o();
                        return g.f3217m;
                    }
                }
            } else {
                if (objK2 != g.f3208d) {
                    V2.u uVar = g.f3214j;
                    if (objK2 != uVar && objK2 != g.f3212h) {
                        if (objK2 == g.f3216l) {
                            o();
                            return g.f3219o;
                        }
                        if (objK2 != g.f3211g && mVar.j(objK2, i4, g.f3210f)) {
                            boolean z3 = objK2 instanceof u;
                            if (z3) {
                                objK2 = ((u) objK2).f3233a;
                            }
                            if (C(objK2)) {
                                mVar.n(i4, g.f3213i);
                                o();
                                Object obj3 = atomicReferenceArray.get(i4 * 2);
                                mVar.m(i4, null);
                                return obj3;
                            }
                            mVar.n(i4, uVar);
                            mVar.h();
                            if (z3) {
                                o();
                            }
                            return g.f3219o;
                        }
                    }
                    return g.f3219o;
                }
                if (mVar.j(objK2, i4, g.f3213i)) {
                    o();
                    Object obj4 = atomicReferenceArray.get(i4 * 2);
                    mVar.m(i4, null);
                    return obj4;
                }
            }
        }
    }

    public final int E(m mVar, int i4, Object obj, long j4, Object obj2, boolean z3) {
        while (true) {
            Object objK = mVar.k(i4);
            if (objK == null) {
                if (!h(j4) || z3) {
                    if (z3) {
                        if (mVar.j(null, i4, g.f3214j)) {
                            mVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.j(null, i4, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.j(null, i4, g.f3208d)) {
                    return 1;
                }
            } else {
                if (objK != g.f3209e) {
                    V2.u uVar = g.f3215k;
                    if (objK == uVar) {
                        mVar.m(i4, null);
                        return 5;
                    }
                    if (objK == g.f3212h) {
                        mVar.m(i4, null);
                        return 5;
                    }
                    if (objK == g.f3216l) {
                        mVar.m(i4, null);
                        k();
                        return 4;
                    }
                    mVar.m(i4, null);
                    if (objK instanceof u) {
                        objK = ((u) objK).f3233a;
                    }
                    if (B(objK, obj)) {
                        mVar.n(i4, g.f3213i);
                        return 0;
                    }
                    if (mVar.f3230f.getAndSet((i4 * 2) + 1, uVar) == uVar) {
                        return 5;
                    }
                    mVar.l(i4, true);
                    return 5;
                }
                if (mVar.j(objK, i4, g.f3208d)) {
                    return 1;
                }
            }
        }
    }

    public final void F(long j4) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        long j6;
        if (x()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f3195h;
        } while (atomicLongFieldUpdater.get(this) <= j4);
        int i4 = g.f3207c;
        int i5 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3196i;
            if (i5 >= i4) {
                do {
                    j5 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j5, 4611686018427387904L + (j5 & 4611686018427387903L)));
                while (true) {
                    long j7 = atomicLongFieldUpdater.get(this);
                    long j8 = atomicLongFieldUpdater2.get(this);
                    long j9 = j8 & 4611686018427387903L;
                    boolean z3 = (j8 & 4611686018427387904L) != 0;
                    if (j7 == j9 && j7 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z3) {
                        atomicLongFieldUpdater2.compareAndSet(this, j8, j9 + 4611686018427387904L);
                    }
                }
                do {
                    j6 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j6, j6 & 4611686018427387903L));
                return;
            }
            long j10 = atomicLongFieldUpdater.get(this);
            if (j10 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j10 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [Q2.h] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [S2.e, java.lang.Object] */
    @Override // S2.s
    public final Object a(w2.i iVar) throws Throwable {
        m mVar;
        ?? r15;
        C0164h c0164h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3198k;
        m mVar2 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3193f;
            if (v(atomicLongFieldUpdater.get(this), true)) {
                Throwable thR = r();
                int i4 = V2.t.f5132a;
                throw thR;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3194g;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j4 = g.f3206b;
            long j5 = andIncrement / j4;
            int i5 = (int) (andIncrement % j4);
            if (mVar2.f5131c != j5) {
                m mVarP = p(j5, mVar2);
                if (mVarP == null) {
                    continue;
                } else {
                    mVar = mVarP;
                }
            } else {
                mVar = mVar2;
            }
            Object objD = D(mVar, i5, andIncrement, null);
            V2.u uVar = g.f3217m;
            if (objD == uVar) {
                throw new IllegalStateException("unexpected");
            }
            V2.u uVar2 = g.f3219o;
            if (objD == uVar2) {
                if (andIncrement < t()) {
                    mVar.a();
                }
                mVar2 = mVar;
            } else {
                if (objD != g.f3218n) {
                    mVar.a();
                    return objD;
                }
                C0164h c0164hK = AbstractC0180y.k(S.m(iVar));
                try {
                    Object objD2 = D(mVar, i5, andIncrement, c0164hK);
                    try {
                        if (objD2 != uVar) {
                            c0164h = c0164hK;
                            d dVarF = null;
                            D2.c cVar = this.f3203e;
                            if (objD2 == uVar2) {
                                if (andIncrement < t()) {
                                    mVar.a();
                                }
                                m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (v(atomicLongFieldUpdater.get(this), true)) {
                                        c0164h.resumeWith(p064q2.a.b(r()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j6 = g.f3206b;
                                    long j7 = andIncrement2 / j6;
                                    int i6 = (int) (andIncrement2 % j6);
                                    if (mVar3.f5131c != j7) {
                                        m mVarP2 = p(j7, mVar3);
                                        if (mVarP2 != null) {
                                            mVar3 = mVarP2;
                                        }
                                    }
                                    D2.c cVar2 = cVar;
                                    objD2 = D(mVar3, i6, andIncrement2, c0164h);
                                    if (objD2 == g.f3217m) {
                                        c0164h.a(mVar3, i6);
                                        break;
                                    }
                                    if (objD2 == g.f3219o) {
                                        if (andIncrement2 < t()) {
                                            mVar3.a();
                                        }
                                        cVar = cVar2;
                                    } else {
                                        if (objD2 == g.f3218n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar3.a();
                                        if (cVar2 != null) {
                                            dVarF = f();
                                        }
                                    }
                                }
                            } else {
                                mVar.a();
                                if (cVar != null) {
                                    dVarF = f();
                                }
                            }
                            c0164h.e(objD2, dVarF);
                            break;
                        }
                        c0164h = c0164hK;
                        c0164h.a(mVar, i5);
                        return c0164h.q();
                    } catch (Throwable th) {
                        th = th;
                        r15 = uVar;
                        r15.z();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = c0164hK;
                }
            }
        }
    }

    @Override // S2.s
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    public final d f() {
        return new d(3, 0, e.class, this, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V");
    }

    @Override // S2.s
    public final Object g() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3194g;
        long j4 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3193f;
        long j5 = atomicLongFieldUpdater2.get(this);
        if (v(j5, true)) {
            return new j(q());
        }
        long j6 = j5 & 1152921504606846975L;
        Object obj = l.f3228a;
        if (j4 >= j6) {
            return obj;
        }
        Object obj2 = g.f3215k;
        m mVar = (m) f3198k.get(this);
        while (!v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j7 = g.f3206b;
            long j8 = andIncrement / j7;
            int i4 = (int) (andIncrement % j7);
            if (mVar.f5131c != j8) {
                m mVarP = p(j8, mVar);
                if (mVarP == null) {
                    continue;
                } else {
                    mVar = mVarP;
                }
            }
            Object objD = D(mVar, i4, andIncrement, obj2);
            if (objD == g.f3217m) {
                u0 u0Var = obj2 instanceof u0 ? (u0) obj2 : null;
                if (u0Var != null) {
                    u0Var.a(mVar, i4);
                }
                F(andIncrement);
                mVar.h();
            } else if (objD == g.f3219o) {
                if (andIncrement < t()) {
                    mVar.a();
                }
            } else {
                if (objD == g.f3218n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.a();
                obj = objD;
            }
            return obj;
        }
        return new j(q());
    }

    public final boolean h(long j4) {
        return j4 < f3195h.get(this) || j4 < f3194g.get(this) + ((long) this.f3202d);
    }

    public final boolean i(Throwable th, boolean z3) {
        boolean z4;
        long j4;
        long j5;
        long j6;
        Object obj;
        long j7;
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3193f;
        if (z3) {
            do {
                j8 = atomicLongFieldUpdater.get(this);
                if (((int) (j8 >> 60)) != 0) {
                    break;
                }
                m mVar = g.f3205a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j8, (((long) 1) << 60) + (j8 & 1152921504606846975L)));
        }
        V2.u uVar = g.f3223s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3200m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, uVar, th)) {
                z4 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                z4 = false;
                break;
            }
        }
        if (z3) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j7, (((long) 3) << 60) + (j7 & 1152921504606846975L)));
        } else {
            do {
                j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 >> 60);
                if (i4 == 0) {
                    j5 = j4 & 1152921504606846975L;
                    j6 = 2;
                } else {
                    if (i4 != 1) {
                        break;
                    }
                    j5 = j4 & 1152921504606846975L;
                    j6 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, (j6 << 60) + j5));
        }
        k();
        if (z4) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3201n;
                obj = atomicReferenceFieldUpdater2.get(this);
                V2.u uVar2 = obj == null ? g.f3221q : g.f3222r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, uVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                A.d(1, obj);
                ((D2.c) obj).invoke(q());
            }
        }
        return z4;
    }

    @Override // S2.s
    public final c iterator() {
        return new c(this);
    }

    public final m j(long j4) {
        Object objH;
        long j5;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f3199l.get(this);
        m mVar = (m) f3197j.get(this);
        if (mVar.f5131c > ((m) obj).f5131c) {
            obj = mVar;
        }
        m mVar2 = (m) f3198k.get(this);
        if (mVar2.f5131c > ((m) obj).f5131c) {
            obj = mVar2;
        }
        V2.b bVar = (V2.b) obj;
        loop0: while (true) {
            bVar.getClass();
            Object obj2 = V2.b.f5093a.get(bVar);
            V2.u uVar = V2.a.f5086a;
            objH = null;
            if (obj2 == uVar) {
                break;
            }
            V2.b bVar2 = (V2.b) obj2;
            if (bVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = V2.b.f5093a;
                    if (atomicReferenceFieldUpdater.compareAndSet(bVar, null, uVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(bVar) == null);
            } else {
                bVar = bVar2;
            }
        }
        m mVar3 = (m) bVar;
        if (w()) {
            m mVar4 = mVar3;
            loop2: while (true) {
                int i4 = g.f3206b - 1;
                while (true) {
                    if (-1 < i4) {
                        j5 = (mVar4.f5131c * ((long) g.f3206b)) + ((long) i4);
                        if (j5 >= f3194g.get(this)) {
                            while (true) {
                                Object objK = mVar4.k(i4);
                                if (objK != null && objK != g.f3209e) {
                                    if (objK != g.f3208d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (mVar4.j(objK, i4, g.f3216l)) {
                                    mVar4.h();
                                    break;
                                }
                            }
                            i4--;
                        }
                    } else {
                        mVar4 = (m) ((V2.b) V2.b.f5094b.get(mVar4));
                        if (mVar4 == null) {
                        }
                    }
                    j5 = -1;
                    break;
                }
            }
            if (j5 != -1) {
                n(j5);
            }
        }
        loop5: for (m mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((V2.b) V2.b.f5094b.get(mVar5))) {
            for (int i5 = g.f3206b - 1; -1 < i5; i5--) {
                if ((mVar5.f5131c * ((long) g.f3206b)) + ((long) i5) < j4) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = mVar5.k(i5);
                    if (objK2 != null && objK2 != g.f3209e) {
                        if (!(objK2 instanceof u)) {
                            if (!(objK2 instanceof u0)) {
                                break;
                            }
                            if (mVar5.j(objK2, i5, g.f3216l)) {
                                objH = V2.a.h(objH, objK2);
                                mVar5.l(i5, true);
                                break;
                            }
                        } else {
                            if (mVar5.j(objK2, i5, g.f3216l)) {
                                objH = V2.a.h(objH, ((u) objK2).f3233a);
                                mVar5.l(i5, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.j(objK2, i5, g.f3216l)) {
                            mVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objH != null) {
            if (objH instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objH;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    A((u0) arrayList.get(size), true);
                }
            } else {
                A((u0) objH, true);
            }
        }
        return mVar3;
    }

    public final void k() {
        v(f3193f.get(this), false);
    }

    @Override // S2.t
    public Object l(Object obj) {
        m mVar;
        m mVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3193f;
        long j4 = atomicLongFieldUpdater.get(this);
        boolean z3 = v(j4, false) ? false : !h(j4 & 1152921504606846975L);
        k kVar = l.f3228a;
        if (z3) {
            return kVar;
        }
        p047m1.l lVar = g.f3214j;
        m mVar3 = (m) f3197j.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i4 = g.f3206b;
            long j6 = i4;
            long j7 = j5 / j6;
            int i5 = (int) (j5 % j6);
            if (mVar3.f5131c != j7) {
                m mVarC = c(this, j7, mVar3);
                if (mVarC != null) {
                    mVar = mVarC;
                } else if (zV) {
                    return new j(s());
                }
            } else {
                mVar = mVar3;
            }
            m mVar4 = mVar;
            int iE = e(this, mVar, i5, obj, j5, lVar, zV);
            y yVar = y.f10150a;
            if (iE == 0) {
                mVar4.a();
            } else if (iE != 1) {
                if (iE == 2) {
                    if (zV) {
                        mVar4.h();
                        return new j(s());
                    }
                    u0 u0Var = lVar instanceof u0 ? (u0) lVar : null;
                    if (u0Var != null) {
                        mVar2 = mVar4;
                        u0Var.a(mVar2, i5 + i4);
                    } else {
                        mVar2 = mVar4;
                    }
                    mVar2.h();
                    return kVar;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iE == 4) {
                    if (j5 < f3194g.get(this)) {
                        mVar4.a();
                    }
                    return new j(s());
                }
                if (iE == 5) {
                    mVar4.a();
                }
                mVar3 = mVar4;
            }
            return yVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [Q2.h] */
    @Override // S2.t
    public Object m(Object obj, p079u2.d dVar) throws Throwable {
        m mVar;
        Object objZ;
        ?? r4;
        C0164h c0164h;
        m mVar2;
        C0164h c0164h2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3197j;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3193f;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i4 = g.f3206b;
            long j5 = i4;
            long j6 = j4 / j5;
            int i5 = (int) (j4 % j5);
            long j7 = mVar3.f5131c;
            y yVar = y.f10150a;
            p083v2.a aVar = p083v2.a.f12117d;
            if (j7 != j6) {
                m mVarC = c(this, j6, mVar3);
                if (mVarC != null) {
                    mVar = mVarC;
                } else if (zV) {
                    objZ = z(obj, dVar);
                    if (objZ == aVar) {
                        break;
                    }
                    return yVar;
                }
            } else {
                mVar = mVar3;
            }
            y yVar2 = yVar;
            int iE = e(this, mVar, i5, obj, j4, null, zV);
            if (iE == 0) {
                mVar.a();
                return yVar2;
            }
            if (iE != 1) {
                if (iE == 2) {
                    if (!zV) {
                        return yVar2;
                    }
                    mVar.h();
                    objZ = z(obj, dVar);
                    if (objZ == aVar) {
                        break;
                    }
                    return yVar2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3194g;
                if (iE == 3) {
                    C0164h c0164hK = AbstractC0180y.k(S.m(dVar));
                    m mVar4 = mVar;
                    try {
                        int iE2 = e(this, mVar4, i5, obj, j4, c0164hK, false);
                        try {
                            if (iE2 != 0) {
                                if (iE2 == 1) {
                                    c0164h = c0164hK;
                                    yVar2 = yVar2;
                                    c0164h.resumeWith(yVar2);
                                } else if (iE2 == 2) {
                                    c0164h = c0164hK;
                                    yVar2 = yVar2;
                                    c0164h.a(mVar, i5 + i4);
                                } else {
                                    if (iE2 != 4) {
                                        if (iE2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar.a();
                                        m mVar5 = (m) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j8 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = v(andIncrement2, false);
                                            int i6 = g.f3206b;
                                            long j9 = i6;
                                            long j10 = j8 / j9;
                                            int i7 = (int) (j8 % j9);
                                            if (mVar5.f5131c != j10) {
                                                try {
                                                    m mVarC2 = c(this, j10, mVar5);
                                                    if (mVarC2 != null) {
                                                        mVar2 = mVarC2;
                                                    } else if (zV2) {
                                                        c0164h2 = c0164hK;
                                                        try {
                                                            d(this, obj, c0164h2);
                                                            c0164h = c0164h2;
                                                            yVar2 = yVar2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r4 = c0164h2;
                                                            r4.z();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c0164h2 = c0164hK;
                                                }
                                            } else {
                                                mVar2 = mVar5;
                                            }
                                            c0164hK = c0164hK;
                                            m mVar6 = mVar2;
                                            int iE3 = e(this, mVar2, i7, obj, j8, c0164hK, zV2);
                                            if (iE3 == 0) {
                                                c0164h = c0164hK;
                                                mVar6.a();
                                            } else if (iE3 != 1) {
                                                if (iE3 == 2) {
                                                    c0164h = c0164hK;
                                                    if (zV2) {
                                                        mVar6.h();
                                                    } else {
                                                        c0164h.a(mVar6, i7 + i6);
                                                    }
                                                    yVar2 = yVar2;
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            mVar6.a();
                                                        }
                                                        mVar5 = mVar6;
                                                    } else {
                                                        if (j8 < atomicLongFieldUpdater2.get(this)) {
                                                            mVar6.a();
                                                        }
                                                        c0164h = c0164hK;
                                                    }
                                                }
                                                d(this, obj, c0164h);
                                                yVar2 = yVar2;
                                            } else {
                                                c0164h = c0164hK;
                                                yVar2 = yVar2;
                                                c0164h.resumeWith(yVar2);
                                            }
                                        }
                                        r4.z();
                                        throw th;
                                    }
                                    c0164h = c0164hK;
                                    yVar2 = yVar2;
                                    if (j4 < atomicLongFieldUpdater2.get(this)) {
                                        mVar.a();
                                    }
                                    d(this, obj, c0164h);
                                }
                                objZ = c0164h.q();
                                if (objZ != aVar) {
                                    objZ = yVar2;
                                }
                                if (objZ != aVar) {
                                    break;
                                }
                                return yVar2;
                            }
                            c0164h = c0164hK;
                            mVar.a();
                            c0164h.resumeWith(yVar2);
                            objZ = c0164h.q();
                            if (objZ != aVar) {
                                objZ = yVar2;
                            }
                            if (objZ != aVar) {
                                break;
                            }
                            return yVar2;
                        } catch (Throwable th3) {
                            th = th3;
                            r4 = mVar4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = c0164hK;
                    }
                } else if (iE != 4) {
                    if (iE == 5) {
                        mVar.a();
                    }
                    mVar3 = mVar;
                } else {
                    if (j4 < atomicLongFieldUpdater2.get(this)) {
                        mVar.a();
                    }
                    Object objZ2 = z(obj, dVar);
                    if (objZ2 == aVar) {
                        return objZ2;
                    }
                }
            }
            return yVar2;
        }
        return objZ;
    }

    public final void n(long j4) {
        B1.c cVarB;
        m mVar = (m) f3198k.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3194g;
            long j5 = atomicLongFieldUpdater.get(this);
            if (j4 < Math.max(((long) this.f3202d) + j5, f3195h.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j5, j5 + 1)) {
                long j6 = g.f3206b;
                long j7 = j5 / j6;
                int i4 = (int) (j5 % j6);
                if (mVar.f5131c != j7) {
                    m mVarP = p(j7, mVar);
                    if (mVarP == null) {
                        continue;
                    } else {
                        mVar = mVarP;
                    }
                }
                Object objD = D(mVar, i4, j5, null);
                if (objD != g.f3219o) {
                    mVar.a();
                    D2.c cVar = this.f3203e;
                    if (cVar != null && (cVarB = V2.a.b(cVar, objD, null)) != null) {
                        throw cVarB;
                    }
                } else if (j5 < t()) {
                    mVar.a();
                }
            }
        }
    }

    public final void o() {
        Object objD;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3199l;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f3195h.getAndIncrement(this);
            long j4 = andIncrement / ((long) g.f3206b);
            if (t() <= andIncrement) {
                if (mVar.f5131c < j4 && mVar.b() != null) {
                    y(j4, mVar);
                }
                u(this);
                return;
            }
            if (mVar.f5131c != j4) {
                f fVar = f.f3204l;
                while (true) {
                    objD = V2.a.d(mVar, j4, fVar);
                    if (!V2.a.g(objD)) {
                        V2.s sVarE = V2.a.e(objD);
                        while (true) {
                            V2.s sVar = (V2.s) atomicReferenceFieldUpdater.get(this);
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
                m mVar2 = null;
                if (V2.a.g(objD)) {
                    k();
                    y(j4, mVar);
                    u(this);
                } else {
                    m mVar3 = (m) V2.a.e(objD);
                    long j5 = mVar3.f5131c;
                    if (j5 > j4) {
                        long j6 = j5 * ((long) g.f3206b);
                        if (f3195h.compareAndSet(this, andIncrement + 1, j6)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f3196i;
                            if ((atomicLongFieldUpdater.addAndGet(this, j6 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i4 = (int) (andIncrement % ((long) g.f3206b));
            Object objK = mVar.k(i4);
            boolean z3 = objK instanceof u0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3194g;
            if (!z3 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.j(objK, i4, g.f3211g)) {
                while (true) {
                    Object objK2 = mVar.k(i4);
                    if (objK2 instanceof u0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (mVar.j(objK2, i4, new u((u0) objK2))) {
                                u(this);
                                return;
                            }
                        } else if (mVar.j(objK2, i4, g.f3211g)) {
                            if (!C(objK2)) {
                                mVar.n(i4, g.f3214j);
                                mVar.h();
                                break;
                            } else {
                                mVar.n(i4, g.f3208d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == g.f3214j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (mVar.j(objK2, i4, g.f3209e)) {
                                u(this);
                                return;
                            }
                        } else if (objK2 == g.f3208d || objK2 == g.f3212h || objK2 == g.f3213i || objK2 == g.f3215k || objK2 == g.f3216l) {
                            u(this);
                            return;
                        } else if (objK2 != g.f3210f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                u(this);
            } else if (C(objK)) {
                mVar.n(i4, g.f3208d);
                u(this);
                return;
            } else {
                mVar.n(i4, g.f3214j);
                mVar.h();
                u(this);
            }
        }
    }

    public final m p(long j4, m mVar) {
        Object objD;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        m mVar2 = g.f3205a;
        f fVar = f.f3204l;
        loop0: while (true) {
            objD = V2.a.d(mVar, j4, fVar);
            if (!V2.a.g(objD)) {
                V2.s sVarE = V2.a.e(objD);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3198k;
                    V2.s sVar = (V2.s) atomicReferenceFieldUpdater.get(this);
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
        if (V2.a.g(objD)) {
            k();
            if (mVar.f5131c * ((long) g.f3206b) >= t()) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) V2.a.e(objD);
        boolean zX = x();
        long j6 = mVar3.f5131c;
        if (!zX && j4 <= f3195h.get(this) / ((long) g.f3206b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3199l;
                V2.s sVar2 = (V2.s) atomicReferenceFieldUpdater2.get(this);
                if (sVar2.f5131c >= j6 || !mVar3.i()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, mVar3)) {
                        if (!sVar2.e()) {
                            break loop3;
                        }
                        sVar2.d();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == sVar2);
                if (mVar3.e()) {
                    mVar3.d();
                }
            }
        }
        if (j6 <= j4) {
            return mVar3;
        }
        long j7 = ((long) g.f3206b) * j6;
        do {
            atomicLongFieldUpdater = f3194g;
            j5 = atomicLongFieldUpdater.get(this);
            if (j5 >= j7) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, j7));
        if (j6 * ((long) g.f3206b) >= t()) {
            return null;
        }
        mVar3.a();
        return null;
    }

    public final Throwable q() {
        return (Throwable) f3200m.get(this);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new n("Channel was closed") : thQ;
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new o("Channel was closed") : thQ;
    }

    public final long t() {
        return f3193f.get(this) & 1152921504606846975L;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: S2.m[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i4 = (int) (f3193f.get(this) >> 60);
        if (i4 == 2) {
            sb.append("closed,");
        } else if (i4 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f3202d + ',');
        sb.append("data=[");
        int i5 = 0;
        List listU = p067r2.m.u(f3198k.get(this), f3197j.get(this), f3199l.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listU) {
            if (((m) obj) != g.f3205a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j4 = ((m) next).f5131c;
            do {
                Object next2 = it.next();
                long j5 = ((m) next2).f5131c;
                if (j4 > j5) {
                    next = next2;
                    j4 = j5;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j6 = f3194g.get(this);
        long jT = t();
        loop2: while (true) {
            int i6 = g.f3206b;
            for (int i7 = i5; i7 < i6; i7++) {
                long j7 = (mVar.f5131c * ((long) g.f3206b)) + ((long) i7);
                if (j7 >= jT && j7 >= j6) {
                    break loop2;
                }
                Object objK = mVar.k(i7);
                Object obj2 = mVar.f3230f.get(i7 * 2);
                if (objK instanceof InterfaceC0162f) {
                    string = (j7 >= j6 || j7 < jT) ? (j7 >= jT || j7 < j6) ? "cont" : "send" : "receive";
                } else if (objK instanceof u) {
                    string = "EB(" + objK + ')';
                } else if (E2.l.a(objK, g.f3210f) || E2.l.a(objK, g.f3211g)) {
                    string = "resuming_sender";
                } else {
                    if (objK != null && !objK.equals(g.f3209e) && !objK.equals(g.f3213i) && !objK.equals(g.f3212h) && !objK.equals(g.f3215k) && !objK.equals(g.f3214j) && !objK.equals(g.f3216l)) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            mVar = (m) mVar.b();
            if (mVar == null) {
                break;
            }
            i5 = 0;
        }
        if (N2.o.H0(sb) == ',') {
            E2.l.d("deleteCharAt(...)", sb.deleteCharAt(sb.length() - 1));
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean v(long j4, boolean z3) {
        int i4 = (int) (j4 >> 60);
        if (i4 == 0 || i4 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3194g;
        if (i4 == 2) {
            j(j4 & 1152921504606846975L);
            if (z3) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3198k;
                    m mVarP = (m) atomicReferenceFieldUpdater.get(this);
                    long j5 = atomicLongFieldUpdater.get(this);
                    if (t() <= j5) {
                        break;
                    }
                    long j6 = g.f3206b;
                    long j7 = j5 / j6;
                    if (mVarP.f5131c != j7 && (mVarP = p(j7, mVarP)) == null) {
                        if (((m) atomicReferenceFieldUpdater.get(this)).f5131c < j7) {
                            break;
                        }
                    } else {
                        mVarP.a();
                        int i5 = (int) (j5 % j6);
                        while (true) {
                            Object objK = mVarP.k(i5);
                            if (objK != null && objK != g.f3209e) {
                                if (objK != g.f3208d) {
                                    if (objK != g.f3214j && objK != g.f3216l && objK != g.f3213i && objK != g.f3212h) {
                                        if (objK != g.f3211g) {
                                            if (objK == g.f3210f || j5 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (mVarP.j(objK, i5, g.f3212h)) {
                                o();
                                break;
                            }
                        }
                        f3194g.compareAndSet(this, j5, j5 + 1);
                    }
                }
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException(B.j.g(i4, "unexpected close status: ").toString());
            }
            m mVarJ = j(j4 & 1152921504606846975L);
            B1.c cVarB = null;
            Object objH = null;
            loop0: do {
                for (int i6 = g.f3206b - 1; -1 < i6; i6--) {
                    long j8 = (mVarJ.f5131c * ((long) g.f3206b)) + ((long) i6);
                    while (true) {
                        Object objK2 = mVarJ.k(i6);
                        if (objK2 == g.f3213i) {
                            break loop0;
                        }
                        V2.u uVar = g.f3208d;
                        AtomicReferenceArray atomicReferenceArray = mVarJ.f3230f;
                        D2.c cVar = this.f3203e;
                        if (objK2 != uVar) {
                            if (objK2 != g.f3209e && objK2 != null) {
                                if (!(objK2 instanceof u0) && !(objK2 instanceof u)) {
                                    V2.u uVar2 = g.f3211g;
                                    if (objK2 == uVar2 || objK2 == g.f3210f) {
                                        break loop0;
                                    }
                                    if (objK2 != uVar2) {
                                        break;
                                    }
                                } else {
                                    if (j8 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    u0 u0Var = objK2 instanceof u ? ((u) objK2).f3233a : (u0) objK2;
                                    if (mVarJ.j(objK2, i6, g.f3216l)) {
                                        if (cVar != null) {
                                            cVarB = V2.a.b(cVar, atomicReferenceArray.get(i6 * 2), cVarB);
                                        }
                                        objH = V2.a.h(objH, u0Var);
                                        mVarJ.m(i6, null);
                                        mVarJ.h();
                                        break;
                                    }
                                }
                            } else if (mVarJ.j(objK2, i6, g.f3216l)) {
                                mVarJ.h();
                                break;
                            }
                        } else {
                            if (j8 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mVarJ.j(objK2, i6, g.f3216l)) {
                                if (cVar != null) {
                                    cVarB = V2.a.b(cVar, atomicReferenceArray.get(i6 * 2), cVarB);
                                }
                                mVarJ.m(i6, null);
                                mVarJ.h();
                                break;
                            }
                        }
                    }
                }
                mVarJ = (m) ((V2.b) V2.b.f5094b.get(mVarJ));
            } while (mVarJ != null);
            if (objH != null) {
                if (objH instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objH;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        A((u0) arrayList.get(size), false);
                    }
                } else {
                    A((u0) objH, false);
                }
            }
            if (cVarB != null) {
                throw cVarB;
            }
        }
        return true;
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j4 = f3195h.get(this);
        return j4 == 0 || j4 == Long.MAX_VALUE;
    }

    public final void y(long j4, m mVar) {
        m mVar2;
        m mVar3;
        while (mVar.f5131c < j4 && (mVar3 = (m) mVar.b()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.c() || (mVar2 = (m) mVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3199l;
                    V2.s sVar = (V2.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f5131c >= mVar.f5131c) {
                        return;
                    }
                    if (!mVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, mVar)) {
                            if (sVar.e()) {
                                sVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == sVar);
                    if (mVar.e()) {
                        mVar.d();
                    }
                }
            } else {
                mVar = mVar2;
            }
        }
    }

    public final Object z(Object obj, p079u2.d dVar) {
        B1.c cVarB;
        C0164h c0164h = new C0164h(1, S.m(dVar));
        c0164h.r();
        D2.c cVar = this.f3203e;
        if (cVar == null || (cVarB = V2.a.b(cVar, obj, null)) == null) {
            c0164h.resumeWith(p064q2.a.b(s()));
        } else {
            p064q2.a.a(cVarB, s());
            c0164h.resumeWith(p064q2.a.b(cVarB));
        }
        Object objQ = c0164h.q();
        return objQ == p083v2.a.f12117d ? objQ : y.f10150a;
    }
}
