package T;

import J.C0103d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p041l.H;

/* JADX INFO: renamed from: T.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0185d extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f3257n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.c f3258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D2.c f3259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p041l.D f3261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f3262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f3263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f3264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3266m;

    public C0185d(int i4, n nVar, D2.c cVar, D2.c cVar2) {
        super(i4, nVar);
        this.f3258e = cVar;
        this.f3259f = cVar2;
        this.f3263j = n.f3291h;
        this.f3264k = f3257n;
        this.f3265l = 1;
    }

    public void A(p041l.D d4) {
        this.f3261h = d4;
    }

    public C0185d B(D2.c cVar, D2.c cVar2) {
        C0186e c0186e;
        if (this.f3277c) {
            C0103d.X("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f3266m && this.f3278d < 0) {
            C0103d.Y("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = p.f3300b;
        synchronized (obj) {
            int i4 = p.f3302d;
            p.f3302d = i4 + 1;
            p.f3301c = p.f3301c.j(i4);
            n nVarE = e();
            r(nVarE.j(i4));
            c0186e = new C0186e(i4, p.e(nVarE, d() + 1, i4), p.l(cVar, f(), true), p.b(cVar2, i()), this);
        }
        if (!this.f3266m && !this.f3277c) {
            int iD = d();
            synchronized (obj) {
                int i5 = p.f3302d;
                p.f3302d = i5 + 1;
                q(i5);
                p.f3301c = p.f3301c.j(d());
            }
            r(p.e(e(), iD + 1, d()));
        }
        return c0186e;
    }

    @Override // T.i
    public final void b() {
        p.f3301c = p.f3301c.g(d()).a(this.f3263j);
    }

    @Override // T.i
    public void c() {
        if (this.f3277c) {
            return;
        }
        this.f3277c = true;
        synchronized (p.f3300b) {
            int i4 = this.f3278d;
            if (i4 >= 0) {
                p.u(i4);
                this.f3278d = -1;
            }
        }
        l();
    }

    @Override // T.i
    public boolean g() {
        return false;
    }

    @Override // T.i
    public int h() {
        return this.f3260g;
    }

    @Override // T.i
    public D2.c i() {
        return this.f3259f;
    }

    @Override // T.i
    public void k() {
        this.f3265l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[LOOP:0: B:19:0x0030->B:36:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[EDGE_INSN: B:44:0x0088->B:39:0x0088 BREAK  A[LOOP:0: B:19:0x0030->B:36:0x007f], SYNTHETIC] */
    @Override // T.i
    public void l() {
        int i4 = this.f3265l;
        if (!(i4 > 0)) {
            C0103d.X("no pending nested snapshots");
            throw null;
        }
        int i5 = i4 - 1;
        this.f3265l = i5;
        if (i5 != 0 || this.f3266m) {
            return;
        }
        p041l.D dW = w();
        if (dW != null) {
            if (this.f3266m) {
                C0103d.Y("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = dW.f8716b;
            long[] jArr = dW.f8715a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j4 = jArr[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j4) < 128) {
                                for (A a3 = ((y) objArr[(i6 << 3) + i8]).a(); a3 != null; a3 = a3.f3235b) {
                                    int i9 = a3.f3234a;
                                    if (i9 == iD || p067r2.l.D(this.f3263j, Integer.valueOf(i9))) {
                                        a3.f3234a = 0;
                                    }
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // T.i
    public void m() {
        if (this.f3266m || this.f3277c) {
            return;
        }
        u();
    }

    @Override // T.i
    public void n(y yVar) {
        p041l.D dW = w();
        if (dW == null) {
            int i4 = H.f8723a;
            dW = new p041l.D();
            A(dW);
        }
        dW.a(yVar);
    }

    @Override // T.i
    public final void o() {
        int length = this.f3264k.length;
        for (int i4 = 0; i4 < length; i4++) {
            p.u(this.f3264k[i4]);
        }
        int i5 = this.f3278d;
        if (i5 >= 0) {
            p.u(i5);
            this.f3278d = -1;
        }
    }

    @Override // T.i
    public void s(int i4) {
        this.f3260g = i4;
    }

    @Override // T.i
    public i t(D2.c cVar) {
        f fVar;
        if (this.f3277c) {
            C0103d.X("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f3266m && this.f3278d < 0) {
            C0103d.Y("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = p.f3300b;
        synchronized (obj) {
            int i4 = p.f3302d;
            p.f3302d = i4 + 1;
            p.f3301c = p.f3301c.j(i4);
            fVar = new f(i4, p.e(e(), iD + 1, i4), p.l(cVar, f(), true), this);
        }
        if (!this.f3266m && !this.f3277c) {
            int iD2 = d();
            synchronized (obj) {
                int i5 = p.f3302d;
                p.f3302d = i5 + 1;
                q(i5);
                p.f3301c = p.f3301c.j(d());
            }
            r(p.e(e(), iD2 + 1, d()));
        }
        return fVar;
    }

    public final void u() {
        z(d());
        if (this.f3266m || this.f3277c) {
            return;
        }
        int iD = d();
        synchronized (p.f3300b) {
            int i4 = p.f3302d;
            p.f3302d = i4 + 1;
            q(i4);
            p.f3301c = p.f3301c.j(d());
        }
        r(p.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[Catch: all -> 0x0114, LOOP:2: B:48:0x00ea->B:60:0x011f, LOOP_END, TryCatch #0 {all -> 0x0114, blocks: (B:43:0x00ce, B:45:0x00e0, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0108, B:57:0x0117, B:60:0x011f, B:62:0x0127, B:65:0x0131, B:67:0x013b, B:69:0x0145, B:71:0x014d, B:72:0x0158, B:78:0x0165, B:79:0x0168, B:81:0x016c, B:83:0x0173, B:84:0x017f), top: B:92:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0125 A[EDGE_INSN: B:98:0x0125->B:61:0x0125 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public u v() {
        HashMap mapC;
        p041l.D d4;
        ?? r4;
        p041l.D dW = w();
        if (dW != null) {
            AtomicReference atomicReference = p.f3307i;
            mapC = p.c((C0185d) atomicReference.get(), this, p.f3301c.g(((C0184c) atomicReference.get()).f3276b));
        } else {
            mapC = null;
        }
        p067r2.t tVar = p067r2.t.f10570d;
        synchronized (p.f3300b) {
            try {
                p.d(this);
                if (dW == null || dW.f8718d == 0) {
                    b();
                    C0184c c0184c = (C0184c) p.f3307i.get();
                    p.v(c0184c, o.f3297g);
                    d4 = c0184c.f3261h;
                    if (d4 == null || !d4.h()) {
                        d4 = null;
                        r4 = tVar;
                    } else {
                        r4 = p.f3305g;
                    }
                } else {
                    C0184c c0184c2 = (C0184c) p.f3307i.get();
                    u uVarY = y(p.f3302d, mapC, p.f3301c.g(c0184c2.f3276b));
                    if (!uVarY.equals(k.f3279b)) {
                        return uVarY;
                    }
                    b();
                    p.v(c0184c2, o.f3297g);
                    d4 = c0184c2.f3261h;
                    A(null);
                    c0184c2.f3261h = null;
                    r4 = p.f3305g;
                }
                this.f3266m = true;
                if (d4 != null) {
                    L.f fVar = new L.f(d4);
                    if (!d4.g()) {
                        int size = r4.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((D2.e) r4.get(i4)).invoke(fVar, this);
                        }
                    }
                }
                if (dW != null && dW.h()) {
                    L.f fVar2 = new L.f(dW);
                    int size2 = r4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        ((D2.e) r4.get(i5)).invoke(fVar2, this);
                    }
                }
                synchronized (p.f3300b) {
                    try {
                        o();
                        p.g();
                        if (d4 != null) {
                            Object[] objArr = d4.f8716b;
                            long[] jArr = d4.f8715a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j4 = jArr[i6];
                                    long[] jArr2 = jArr;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                        jArr = jArr2;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j4 & 255) < 128) {
                                                p.q((y) objArr[(i6 << 3) + i8]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length) {
                                            break;
                                        }
                                        i6++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                        }
                        if (dW != null) {
                            Object[] objArr2 = dW.f8716b;
                            long[] jArr3 = dW.f8715a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j5 = jArr3[i9];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j5 & 255) < 128) {
                                                p.q((y) objArr2[(i9 << 3) + i11]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i10 != 8) {
                                            break;
                                        }
                                    }
                                    if (i9 == length2) {
                                        break;
                                    }
                                    i9++;
                                }
                            }
                        }
                        ArrayList arrayList = this.f3262i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                p.q((y) arrayList.get(i12));
                            }
                        }
                        this.f3262i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k.f3279b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p041l.D w() {
        return this.f3261h;
    }

    /* JADX DEBUG: Method merged with bridge method: f()LD2/c; */
    @Override // T.i
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public D2.c f() {
        return this.f3258e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[LOOP:3: B:75:0x017a->B:76:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final u y(int i4, HashMap map, n nVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListQ;
        ArrayList arrayList3;
        int size;
        int i5;
        ArrayList arrayList4;
        int size2;
        int i6;
        y yVar;
        A a3;
        n nVar2;
        Object[] objArr;
        long[] jArr;
        n nVar3;
        int i7;
        A aS;
        A aH;
        n nVarI = e().j(d()).i(this.f3263j);
        p041l.D dW = w();
        E2.l.b(dW);
        Object[] objArr2 = dW.f8716b;
        long[] jArr2 = dW.f8715a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i8 = 0;
            arrayList3 = null;
            arrayListQ = null;
            while (true) {
                long j4 = jArr2[i8];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8;
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j4 & 255) < 128) {
                            y yVar2 = (y) objArr2[(i8 << 3) + i11];
                            A a4 = yVar2.a();
                            A aS2 = p.s(a4, i4, nVar);
                            if (aS2 == null || (aS = p.s(a4, d(), nVarI)) == null) {
                                nVar3 = nVarI;
                            } else {
                                nVar3 = nVarI;
                                if (aS.f3234a != 1 && !aS2.equals(aS)) {
                                    A aS3 = p.s(a4, d(), e());
                                    if (aS3 == null) {
                                        p.r();
                                        throw null;
                                    }
                                    if (map == null || (aH = (A) map.get(aS2)) == null) {
                                        aH = yVar2.h(aS, aS2, aS3);
                                    }
                                    if (aH == null) {
                                        return new j();
                                    }
                                    if (!aH.equals(aS3)) {
                                        if (aH.equals(aS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new p064q2.i(yVar2, aS2.b()));
                                            if (arrayListQ == null) {
                                                arrayListQ = new ArrayList();
                                            }
                                            arrayListQ.add(yVar2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!aH.equals(aS) ? new p064q2.i(yVar2, aH) : new p064q2.i(yVar2, aS.b()));
                                        }
                                    }
                                }
                            }
                            i7 = 8;
                        } else {
                            nVar3 = nVarI;
                            i7 = i9;
                        }
                        j4 >>= i7;
                        i11++;
                        i9 = i7;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        nVarI = nVar3;
                    }
                    nVar2 = nVarI;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i10 != i9) {
                        break;
                    }
                } else {
                    nVar2 = nVarI;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i8 != length) {
                    i8++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    nVarI = nVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListQ;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i6 = 0; i6 < size2; i6++) {
                    p064q2.i iVar = (p064q2.i) arrayList3.get(i6);
                    yVar = (y) iVar.f10128d;
                    a3 = (A) iVar.f10129e;
                    a3.f3234a = d();
                    synchronized (p.f3300b) {
                        a3.f3235b = yVar.a();
                        yVar.g(a3);
                    }
                }
            }
            if (arrayListQ != null) {
                size = arrayListQ.size();
                for (i5 = 0; i5 < size; i5++) {
                    dW.j((y) arrayListQ.get(i5));
                }
                arrayList4 = this.f3262i;
                if (arrayList4 != null) {
                    arrayListQ = p067r2.l.Q(arrayList4, arrayListQ);
                }
                this.f3262i = arrayListQ;
            }
            return k.f3279b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListQ = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i6 < size2) {
                p064q2.i iVar2 = (p064q2.i) arrayList3.get(i6);
                yVar = (y) iVar2.f10128d;
                a3 = (A) iVar2.f10129e;
                a3.f3234a = d();
                synchronized (p.f3300b) {
                    a3.f3235b = yVar.a();
                    yVar.g(a3);
                }
            }
        }
        if (arrayListQ != null) {
            size = arrayListQ.size();
            while (i5 < size) {
                dW.j((y) arrayListQ.get(i5));
            }
            arrayList4 = this.f3262i;
            if (arrayList4 != null) {
                arrayListQ = p067r2.l.Q(arrayList4, arrayListQ);
            }
            this.f3262i = arrayListQ;
        }
        return k.f3279b;
    }

    public final void z(int i4) {
        synchronized (p.f3300b) {
            this.f3263j = this.f3263j.j(i4);
        }
    }
}
