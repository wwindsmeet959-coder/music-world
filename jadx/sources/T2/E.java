package T2;

import Q2.C0161e;
import Q2.C0164h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class E extends U2.b implements x, InterfaceC0192f, U2.q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S2.a f3414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f3415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3418n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3419o;

    public E(int i4, int i5, S2.a aVar) {
        this.f3412h = i4;
        this.f3413i = i5;
        this.f3414j = aVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0038 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0020 */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x009f, B:43:0x00a0, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [T2.g] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [U2.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T2.E] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [T2.g] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [U2.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [T2.G] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [T2.G] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ae -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void k(T2.E r8, T2.InterfaceC0193g r9, p079u2.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof T2.D
            if (r0 == 0) goto L13
            r0 = r10
            T2.D r0 = (T2.D) r0
            int r1 = r0.f3411j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3411j = r1
            goto L18
        L13:
            T2.D r0 = new T2.D
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f3409h
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f3411j
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            Q2.X r8 = r0.f3408g
            T2.G r9 = r0.f3407f
            T2.g r2 = r0.f3406e
            T2.E r5 = r0.f3405d
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L76
        L38:
            r8 = move-exception
            goto Lb4
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            Q2.X r8 = r0.f3408g
            T2.G r9 = r0.f3407f
            T2.g r2 = r0.f3406e
            T2.E r5 = r0.f3405d
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            T2.G r9 = r0.f3407f
            T2.g r8 = r0.f3406e
            T2.E r2 = r0.f3405d
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb4
        L5e:
            p064q2.a.e(r10)
            U2.d r10 = r8.a()
            T2.G r10 = (T2.G) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            u2.i r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb1
            Q2.t r5 = Q2.C0175t.f2992e     // Catch: java.lang.Throwable -> Lb1
            u2.g r2 = r2.f(r5)     // Catch: java.lang.Throwable -> Lb1
            Q2.X r2 = (Q2.X) r2     // Catch: java.lang.Throwable -> Lb1
        L76:
            r5 = r8
            r8 = r2
            r2 = r10
        L79:
            java.lang.Object r10 = r5.s(r9)     // Catch: java.lang.Throwable -> L38
            V2.u r6 = T2.F.f3420a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L92
            r0.f3405d = r5     // Catch: java.lang.Throwable -> L38
            r0.f3406e = r2     // Catch: java.lang.Throwable -> L38
            r0.f3407f = r9     // Catch: java.lang.Throwable -> L38
            r0.f3408g = r8     // Catch: java.lang.Throwable -> L38
            r0.f3411j = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.h(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L79
            return
        L92:
            if (r8 == 0) goto La0
            boolean r6 = r8.isActive()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9b
            goto La0
        L9b:
            java.util.concurrent.CancellationException r8 = r8.C()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La0:
            r0.f3405d = r5     // Catch: java.lang.Throwable -> L38
            r0.f3406e = r2     // Catch: java.lang.Throwable -> L38
            r0.f3407f = r9     // Catch: java.lang.Throwable -> L38
            r0.f3408g = r8     // Catch: java.lang.Throwable -> L38
            r0.f3411j = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb4:
            r5.d(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.E.k(T2.E, T2.g, u2.d):void");
    }

    @Override // U2.b
    public final U2.d b() {
        G g4 = new G();
        g4.f3423a = -1L;
        return g4;
    }

    @Override // U2.b
    public final U2.d[] c() {
        return new G[2];
    }

    @Override // T2.InterfaceC0192f
    public final Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) throws Throwable {
        k(this, interfaceC0193g, dVar);
        return p083v2.a.f12117d;
    }

    @Override // U2.q
    public final InterfaceC0192f e(p079u2.i iVar, int i4, S2.a aVar) {
        return F.k(this, iVar, i4, aVar);
    }

    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        p079u2.d[] dVarArrN;
        C c4;
        if (j(obj)) {
            return p064q2.y.f10150a;
        }
        C0164h c0164h = new C0164h(1, p013d1.S.m(dVar));
        c0164h.r();
        p079u2.d[] dVarArrN2 = U2.c.f3606a;
        synchronized (this) {
            try {
                if (q(obj)) {
                    c0164h.resumeWith(p064q2.y.f10150a);
                    dVarArrN = n(dVarArrN2);
                    c4 = null;
                } else {
                    C c5 = new C(this, ((long) (this.f3418n + this.f3419o)) + o(), obj, c0164h);
                    m(c5);
                    this.f3419o++;
                    if (this.f3413i == 0) {
                        dVarArrN2 = n(dVarArrN2);
                    }
                    dVarArrN = dVarArrN2;
                    c4 = c5;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4 != null) {
            c0164h.u(new C0161e(2, c4));
        }
        for (p079u2.d dVar2 : dVarArrN) {
            if (dVar2 != null) {
                dVar2.resumeWith(p064q2.y.f10150a);
            }
        }
        Object objQ = c0164h.q();
        p083v2.a aVar = p083v2.a.f12117d;
        if (objQ != aVar) {
            objQ = p064q2.y.f10150a;
        }
        return objQ == aVar ? objQ : p064q2.y.f10150a;
    }

    @Override // T2.x
    public final void g() {
        synchronized (this) {
            t(o() + ((long) this.f3418n), this.f3417m, o() + ((long) this.f3418n), o() + ((long) this.f3418n) + ((long) this.f3419o));
        }
    }

    public final Object h(G g4, D d4) {
        C0164h c0164h = new C0164h(1, p013d1.S.m(d4));
        c0164h.r();
        synchronized (this) {
            if (r(g4) < 0) {
                g4.f3424b = c0164h;
            } else {
                c0164h.resumeWith(p064q2.y.f10150a);
            }
        }
        Object objQ = c0164h.q();
        return objQ == p083v2.a.f12117d ? objQ : p064q2.y.f10150a;
    }

    public final void i() {
        if (this.f3413i != 0 || this.f3419o > 1) {
            Object[] objArr = this.f3415k;
            E2.l.b(objArr);
            while (this.f3419o > 0) {
                long jO = o();
                int i4 = this.f3418n;
                int i5 = this.f3419o;
                if (objArr[((int) ((jO + ((long) (i4 + i5))) - 1)) & (objArr.length - 1)] != F.f3420a) {
                    return;
                }
                this.f3419o = i5 - 1;
                F.d(objArr, o() + ((long) (this.f3418n + this.f3419o)), null);
            }
        }
    }

    @Override // T2.x
    public final boolean j(Object obj) {
        int i4;
        boolean z3;
        p079u2.d[] dVarArrN = U2.c.f3606a;
        synchronized (this) {
            if (q(obj)) {
                dVarArrN = n(dVarArrN);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        for (p079u2.d dVar : dVarArrN) {
            if (dVar != null) {
                dVar.resumeWith(p064q2.y.f10150a);
            }
        }
        return z3;
    }

    public final void l() {
        U2.d[] dVarArr;
        Object[] objArr = this.f3415k;
        E2.l.b(objArr);
        F.d(objArr, o(), null);
        this.f3418n--;
        long jO = o() + 1;
        if (this.f3416l < jO) {
            this.f3416l = jO;
        }
        if (this.f3417m < jO) {
            if (this.f3603e != 0 && (dVarArr = this.f3602d) != null) {
                for (U2.d dVar : dVarArr) {
                    if (dVar != null) {
                        G g4 = (G) dVar;
                        long j4 = g4.f3423a;
                        if (j4 >= 0 && j4 < jO) {
                            g4.f3423a = jO;
                        }
                    }
                }
            }
            this.f3417m = jO;
        }
    }

    public final void m(Object obj) {
        int i4 = this.f3418n + this.f3419o;
        Object[] objArrP = this.f3415k;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i4 >= objArrP.length) {
            objArrP = p(objArrP, i4, objArrP.length * 2);
        }
        F.d(objArrP, o() + ((long) i4), obj);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0043 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0040 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [u2.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final p079u2.d[] n(p079u2.d[] dVarArr) {
        U2.d[] dVarArr2;
        G g4;
        C0164h c0164h;
        int length = dVarArr.length;
        if (this.f3603e != 0 && (dVarArr2 = this.f3602d) != null) {
            int length2 = dVarArr2.length;
            int i4 = 0;
            dVarArr = dVarArr;
            while (i4 < length2) {
                U2.d dVar = dVarArr2[i4];
                if (dVar != null && (c0164h = (g4 = (G) dVar).f3424b) != null && r(g4) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        E2.l.d("copyOf(...)", objArrCopyOf);
                        dVarArr = objArrCopyOf;
                    }
                    ((p079u2.d[]) dVarArr)[length] = c0164h;
                    g4.f3424b = null;
                    length++;
                }
                i4++;
                dVarArr = dVarArr;
            }
        }
        return (p079u2.d[]) dVarArr;
    }

    public final long o() {
        return Math.min(this.f3417m, this.f3416l);
    }

    public final Object[] p(Object[] objArr, int i4, int i5) {
        if (i5 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i5];
        this.f3415k = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jO = o();
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = ((long) i6) + jO;
            F.d(objArr2, j4, objArr[((int) j4) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        int i4 = this.f3603e;
        int i5 = this.f3412h;
        if (i4 == 0) {
            if (i5 != 0) {
                m(obj);
                int i6 = this.f3418n + 1;
                this.f3418n = i6;
                if (i6 > i5) {
                    l();
                }
                this.f3417m = o() + ((long) this.f3418n);
            }
            return true;
        }
        int i7 = this.f3418n;
        int i8 = this.f3413i;
        if (i7 >= i8 && this.f3417m <= this.f3416l) {
            int iOrdinal = this.f3414j.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return true;
                }
                throw new B1.c();
            }
        }
        m(obj);
        int i9 = this.f3418n + 1;
        this.f3418n = i9;
        if (i9 > i8) {
            l();
        }
        long jO = o() + ((long) this.f3418n);
        long j4 = this.f3416l;
        if (((int) (jO - j4)) > i5) {
            t(j4 + 1, this.f3417m, o() + ((long) this.f3418n), o() + ((long) this.f3418n) + ((long) this.f3419o));
        }
        return true;
    }

    public final long r(G g4) {
        long j4 = g4.f3423a;
        if (j4 < o() + ((long) this.f3418n)) {
            return j4;
        }
        if (this.f3413i <= 0 && j4 <= o() && this.f3419o != 0) {
            return j4;
        }
        return -1L;
    }

    public final Object s(G g4) {
        Object obj;
        p079u2.d[] dVarArrU = U2.c.f3606a;
        synchronized (this) {
            try {
                long jR = r(g4);
                if (jR < 0) {
                    obj = F.f3420a;
                } else {
                    long j4 = g4.f3423a;
                    Object[] objArr = this.f3415k;
                    E2.l.b(objArr);
                    Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                    if (obj2 instanceof C) {
                        obj2 = ((C) obj2).f3403f;
                    }
                    g4.f3423a = jR + 1;
                    Object obj3 = obj2;
                    dVarArrU = u(j4);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p079u2.d dVar : dVarArrU) {
            if (dVar != null) {
                dVar.resumeWith(p064q2.y.f10150a);
            }
        }
        return obj;
    }

    public final void t(long j4, long j5, long j6, long j7) {
        long jMin = Math.min(j5, j4);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f3415k;
            E2.l.b(objArr);
            F.d(objArr, jO, null);
        }
        this.f3416l = j4;
        this.f3417m = j5;
        this.f3418n = (int) (j6 - jMin);
        this.f3419o = (int) (j7 - j6);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final p079u2.d[] u(long j4) {
        long j5;
        long j6;
        p079u2.d[] dVarArr;
        long j7;
        long jMax;
        Object[] objArr;
        long j8;
        U2.d[] dVarArr2;
        long j9 = this.f3417m;
        p079u2.d[] dVarArr3 = U2.c.f3606a;
        if (j4 > j9) {
            return dVarArr3;
        }
        long jO = o();
        long j10 = ((long) this.f3418n) + jO;
        int i4 = this.f3413i;
        if (i4 == 0 && this.f3419o > 0) {
            j10++;
        }
        if (this.f3603e != 0 && (dVarArr2 = this.f3602d) != null) {
            for (U2.d dVar : dVarArr2) {
                if (dVar != null) {
                    long j11 = ((G) dVar).f3423a;
                    if (j11 >= 0 && j11 < j10) {
                        j10 = j11;
                    }
                }
            }
        }
        if (j10 <= this.f3417m) {
            return dVarArr3;
        }
        long jO2 = o() + ((long) this.f3418n);
        int iMin = this.f3603e > 0 ? Math.min(this.f3419o, i4 - ((int) (jO2 - j10))) : this.f3419o;
        long j12 = ((long) this.f3419o) + jO2;
        V2.u uVar = F.f3420a;
        if (iMin > 0) {
            dVarArr3 = new p079u2.d[iMin];
            Object[] objArr2 = this.f3415k;
            E2.l.b(objArr2);
            j5 = j10;
            long j13 = jO2;
            long j14 = j13;
            int i5 = 0;
            while (true) {
                if (j14 >= j12) {
                    j6 = j12;
                    dVarArr = dVarArr3;
                    jO2 = j13;
                    break;
                }
                j6 = j12;
                Object obj = objArr2[((int) j14) & (objArr2.length - 1)];
                if (obj != uVar) {
                    E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter", obj);
                    C c4 = (C) obj;
                    int i6 = i5 + 1;
                    dVarArr3[i5] = c4.f3404g;
                    F.d(objArr2, j14, uVar);
                    F.d(objArr2, j13, c4.f3403f);
                    j8 = 1;
                    jO2 = j13 + 1;
                    if (i6 < iMin) {
                        j13 = jO2;
                        i5 = i6;
                    }
                } else {
                    j8 = 1;
                }
                j14 += j8;
                j12 = j6;
            }
            int i7 = (int) (jO2 - jO);
            if (this.f3603e == 0) {
                j7 = jO2;
            } else {
                j7 = j5;
            }
            jMax = Math.max(this.f3416l, jO2 - ((long) Math.min(this.f3412h, i7)));
            if (i4 == 0 && jMax < j6) {
                objArr = this.f3415k;
                E2.l.b(objArr);
                if (E2.l.a(objArr[((int) jMax) & (objArr.length - 1)], uVar)) {
                    jO2++;
                    jMax++;
                }
            }
            t(jMax, j7, jO2, j6);
            i();
            if (dVarArr.length == 0) {
                return dVarArr;
            }
            return n(dVarArr);
        }
        j5 = j10;
        j6 = j12;
        dVarArr = dVarArr3;
        int i8 = (int) (jO2 - jO);
        if (this.f3603e == 0) {
            j7 = jO2;
        } else {
            j7 = j5;
        }
        jMax = Math.max(this.f3416l, jO2 - ((long) Math.min(this.f3412h, i8)));
        if (i4 == 0) {
            objArr = this.f3415k;
            E2.l.b(objArr);
            if (E2.l.a(objArr[((int) jMax) & (objArr.length - 1)], uVar)) {
                jO2++;
                jMax++;
            }
        }
        t(jMax, j7, jO2, j6);
        i();
        if (dVarArr.length == 0) {
            return dVarArr;
        }
        return n(dVarArr);
    }
}
