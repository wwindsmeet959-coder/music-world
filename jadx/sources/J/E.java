package J;

/* JADX INFO: loaded from: classes.dex */
public final class E extends T.A {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f1841h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p041l.x f1844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1846g;

    public E() {
        p041l.x xVar = p041l.E.f8720a;
        E2.l.c("null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>", xVar);
        this.f1844e = xVar;
        this.f1845f = f1841h;
    }

    @Override // T.A
    public final void a(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>", a3);
        E e4 = (E) a3;
        this.f1844e = e4.f1844e;
        this.f1845f = e4.f1845f;
        this.f1846g = e4.f1846g;
    }

    @Override // T.A
    public final T.A b() {
        return new E();
    }

    public final boolean c(G g4, T.i iVar) {
        boolean z3;
        boolean z4;
        Object obj = T.p.f3300b;
        synchronized (obj) {
            z3 = true;
            z4 = (this.f1842c == iVar.d() && this.f1843d == iVar.h()) ? false : true;
        }
        if (this.f1845f == f1841h || (z4 && this.f1846g != d(g4, iVar))) {
            z3 = false;
        }
        if (z3 && z4) {
            synchronized (obj) {
                this.f1842c = iVar.d();
                this.f1843d = iVar.h();
            }
        }
        return z3;
    }

    public final int d(G g4, T.i iVar) throws Throwable {
        p041l.x xVar;
        int i4;
        int i5;
        int i6;
        int i7;
        T.A aJ;
        synchronized (T.p.f3300b) {
            xVar = this.f1844e;
        }
        char c4 = 7;
        if (xVar.f8810e == 0) {
            return 7;
        }
        L.d dVarE = C0103d.E();
        int i8 = dVarE.f2478f;
        int i9 = 1;
        if (i8 > 0) {
            Object[] objArr = dVarE.f2476d;
            int i10 = 0;
            do {
                ((C0125o) objArr[i10]).b();
                i10++;
            } while (i10 < i8);
        }
        try {
            Object[] objArr2 = xVar.f8807b;
            int[] iArr = xVar.f8808c;
            long[] jArr = xVar.f8806a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i11 = 0;
                while (true) {
                    long j4 = jArr[i11];
                    if ((((~j4) << c4) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8;
                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j4 & 255) < 128) {
                                int i15 = (i11 << 3) + i14;
                                T.y yVar = (T.y) objArr2[i15];
                                if (iArr[i15] == i9) {
                                    if (yVar instanceof G) {
                                        G g5 = (G) yVar;
                                        i4 = 0;
                                        try {
                                            aJ = g5.f((E) T.p.j(g5.f1878g, iVar), iVar, false, g5.f1876e);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i16 = dVarE.f2478f;
                                            if (i16 > 0) {
                                                Object[] objArr3 = dVarE.f2476d;
                                                int i17 = i4;
                                                do {
                                                    ((C0125o) objArr3[i17]).a();
                                                    i17++;
                                                } while (i17 < i16);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        aJ = T.p.j(yVar.a(), iVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(aJ)) * 31) + aJ.f3234a;
                                }
                                i7 = 8;
                            } else {
                                i7 = i12;
                            }
                            j4 >>= i7;
                            i14++;
                            i12 = i7;
                            i9 = 1;
                        }
                        i5 = 0;
                        if (i13 != i12) {
                            break;
                        }
                    } else {
                        i5 = 0;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    c4 = 7;
                    i9 = 1;
                }
                i6 = iIdentityHashCode;
            } else {
                i5 = 0;
                i6 = 7;
            }
            int i18 = dVarE.f2478f;
            if (i18 <= 0) {
                return i6;
            }
            Object[] objArr4 = dVarE.f2476d;
            int i19 = i5;
            do {
                ((C0125o) objArr4[i19]).a();
                i19++;
            } while (i19 < i18);
            return i6;
        } catch (Throwable th2) {
            th = th2;
            i4 = 0;
        }
    }
}
