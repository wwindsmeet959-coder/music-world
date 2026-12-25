package T2;

import Q2.C0164h;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends U2.b implements y, InterfaceC0192f, U2.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3451i = AtomicReferenceFieldUpdater.newUpdater(Q.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3452h;

    public Q(Object obj) {
        this._state$volatile = obj;
    }

    @Override // U2.b
    public final U2.d b() {
        return new S();
    }

    @Override // U2.b
    public final U2.d[] c() {
        return new S[2];
    }

    /* JADX DEBUG: Duplicate block (B:59:0x00f7) to fix multi-entry loop: BACK_EDGE: B:59:0x00f7 -> B:28:0x007d */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007d, B:30:0x0085, B:33:0x008c, B:34:0x0090, B:36:0x0093, B:46:0x00b4, B:49:0x00c4, B:50:0x00de, B:56:0x00f0, B:53:0x00e7, B:55:0x00ed, B:38:0x0099, B:42:0x00a0, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00de->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c3 -> B:28:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // T2.InterfaceC0192f
    public final java.lang.Object collect(T2.InterfaceC0193g r17, p079u2.d r18) {
        /*
            r16 = this;
            r0 = r18
            boolean r1 = r0 instanceof T2.P
            if (r1 == 0) goto L17
            r1 = r0
            T2.P r1 = (T2.P) r1
            int r2 = r1.f3450k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f3450k = r2
            r2 = r16
            goto L1e
        L17:
            T2.P r1 = new T2.P
            r2 = r16
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f3448i
            v2.a r3 = p083v2.a.f12117d
            int r4 = r1.f3450k
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L61
            if (r4 == r8) goto L57
            if (r4 == r7) goto L49
            if (r4 != r6) goto L41
            java.lang.Object r4 = r1.f3447h
            Q2.X r9 = r1.f3446g
            T2.S r10 = r1.f3445f
            T2.g r11 = r1.f3444e
            T2.Q r12 = r1.f3443d
            p064q2.a.e(r0)     // Catch: java.lang.Throwable -> L3e
            r0 = r4
            goto L7d
        L3e:
            r0 = move-exception
            goto Lfa
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            java.lang.Object r4 = r1.f3447h
            Q2.X r9 = r1.f3446g
            T2.S r10 = r1.f3445f
            T2.g r11 = r1.f3444e
            T2.Q r12 = r1.f3443d
            p064q2.a.e(r0)     // Catch: java.lang.Throwable -> L3e
            goto Lb3
        L57:
            T2.S r10 = r1.f3445f
            T2.g r4 = r1.f3444e
            T2.Q r12 = r1.f3443d
            p064q2.a.e(r0)     // Catch: java.lang.Throwable -> L3e
            goto L6e
        L61:
            p064q2.a.e(r0)
            U2.d r0 = r16.a()
            T2.S r0 = (T2.S) r0
            r4 = r17
            r10 = r0
            r12 = r2
        L6e:
            u2.i r0 = r1.getContext()     // Catch: java.lang.Throwable -> L3e
            Q2.t r9 = Q2.C0175t.f2992e     // Catch: java.lang.Throwable -> L3e
            u2.g r0 = r0.f(r9)     // Catch: java.lang.Throwable -> L3e
            Q2.X r0 = (Q2.X) r0     // Catch: java.lang.Throwable -> L3e
            r9 = r0
            r11 = r4
            r0 = 0
        L7d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = T2.Q.f3451i     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r4.get(r12)     // Catch: java.lang.Throwable -> L3e
            if (r9 == 0) goto L91
            boolean r13 = r9.isActive()     // Catch: java.lang.Throwable -> L3e
            if (r13 == 0) goto L8c
            goto L91
        L8c:
            java.util.concurrent.CancellationException r0 = r9.C()     // Catch: java.lang.Throwable -> L3e
            throw r0     // Catch: java.lang.Throwable -> L3e
        L91:
            if (r0 == 0) goto L99
            boolean r13 = r0.equals(r4)     // Catch: java.lang.Throwable -> L3e
            if (r13 != 0) goto Lb4
        L99:
            V2.u r0 = U2.c.f3607b     // Catch: java.lang.Throwable -> L3e
            if (r4 != r0) goto L9f
            r0 = 0
            goto La0
        L9f:
            r0 = r4
        La0:
            r1.f3443d = r12     // Catch: java.lang.Throwable -> L3e
            r1.f3444e = r11     // Catch: java.lang.Throwable -> L3e
            r1.f3445f = r10     // Catch: java.lang.Throwable -> L3e
            r1.f3446g = r9     // Catch: java.lang.Throwable -> L3e
            r1.f3447h = r4     // Catch: java.lang.Throwable -> L3e
            r1.f3450k = r7     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r0 = r11.emit(r0, r1)     // Catch: java.lang.Throwable -> L3e
            if (r0 != r3) goto Lb3
            return r3
        Lb3:
            r0 = r4
        Lb4:
            java.util.concurrent.atomic.AtomicReference r4 = r10.f3453a     // Catch: java.lang.Throwable -> L3e
            V2.u r13 = T2.F.f3421b     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r4.getAndSet(r13)     // Catch: java.lang.Throwable -> L3e
            E2.l.b(r4)     // Catch: java.lang.Throwable -> L3e
            V2.u r14 = T2.F.f3422c     // Catch: java.lang.Throwable -> L3e
            if (r4 != r14) goto Lc4
            goto L7d
        Lc4:
            r1.f3443d = r12     // Catch: java.lang.Throwable -> L3e
            r1.f3444e = r11     // Catch: java.lang.Throwable -> L3e
            r1.f3445f = r10     // Catch: java.lang.Throwable -> L3e
            r1.f3446g = r9     // Catch: java.lang.Throwable -> L3e
            r1.f3447h = r0     // Catch: java.lang.Throwable -> L3e
            r1.f3450k = r6     // Catch: java.lang.Throwable -> L3e
            Q2.h r4 = new Q2.h     // Catch: java.lang.Throwable -> L3e
            u2.d r14 = p013d1.S.m(r1)     // Catch: java.lang.Throwable -> L3e
            r4.<init>(r8, r14)     // Catch: java.lang.Throwable -> L3e
            r4.r()     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.atomic.AtomicReference r14 = r10.f3453a     // Catch: java.lang.Throwable -> L3e
        Lde:
            boolean r15 = r14.compareAndSet(r13, r4)     // Catch: java.lang.Throwable -> L3e
            q2.y r5 = p064q2.y.f10150a     // Catch: java.lang.Throwable -> L3e
            if (r15 == 0) goto Le7
            goto Lf0
        Le7:
            java.lang.Object r15 = r14.get()     // Catch: java.lang.Throwable -> L3e
            if (r15 == r13) goto Lde
            r4.resumeWith(r5)     // Catch: java.lang.Throwable -> L3e
        Lf0:
            java.lang.Object r4 = r4.q()     // Catch: java.lang.Throwable -> L3e
            if (r4 != r3) goto Lf7
            r5 = r4
        Lf7:
            if (r5 != r3) goto L7d
            return r3
        Lfa:
            r12.d(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.Q.collect(T2.g, u2.d):java.lang.Object");
    }

    @Override // U2.q
    public final InterfaceC0192f e(p079u2.i iVar, int i4, S2.a aVar) {
        return (((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != S2.a.f3184e) ? F.k(this, iVar, i4, aVar) : this;
    }

    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        if (obj == null) {
            obj = U2.c.f3607b;
        }
        i(null, obj);
        return p064q2.y.f10150a;
    }

    @Override // T2.x
    public final void g() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // T2.O
    public final Object getValue() {
        V2.u uVar = U2.c.f3607b;
        Object obj = f3451i.get(this);
        if (obj == uVar) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        V2.u uVar = U2.c.f3607b;
        if (obj == null) {
            obj = uVar;
        }
        if (obj2 == null) {
            obj2 = uVar;
        }
        return i(obj, obj2);
    }

    public final boolean i(Object obj, Object obj2) {
        int i4;
        U2.d[] dVarArr;
        V2.u uVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3451i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !E2.l.a(obj3, obj)) {
                return false;
            }
            if (E2.l.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i5 = this.f3452h;
            if ((i5 & 1) != 0) {
                this.f3452h = i5 + 2;
                return true;
            }
            int i6 = i5 + 1;
            this.f3452h = i6;
            U2.d[] dVarArr2 = this.f3602d;
            while (true) {
                S[] sArr = (S[]) dVarArr2;
                if (sArr != null) {
                    for (S s3 : sArr) {
                        if (s3 != null) {
                            AtomicReference atomicReference = s3.f3453a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (uVar = F.f3422c)) {
                                    break;
                                }
                                V2.u uVar2 = F.f3421b;
                                if (obj4 != uVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, uVar2)) {
                                            ((C0164h) obj4).resumeWith(p064q2.y.f10150a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, uVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i4 = this.f3452h;
                    if (i4 == i6) {
                        this.f3452h = i6 + 1;
                        return true;
                    }
                    dVarArr = this.f3602d;
                }
                dVarArr2 = dVarArr;
                i6 = i4;
            }
        }
    }

    @Override // T2.x
    public final boolean j(Object obj) {
        i(null, obj);
        return true;
    }
}
