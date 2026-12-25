package J;

import I0.C0091h;

/* JADX INFO: loaded from: classes.dex */
public final class G extends T.z implements X0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.a f1876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final W f1877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E f1878g = new E();

    public G(D2.a aVar, W w3) {
        this.f1876e = aVar;
        this.f1877f = w3;
    }

    @Override // T.y
    public final T.A a() {
        return this.f1878g;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x00a4 A[EDGE_INSN: B:119:0x00a4->B:34:0x00a4 BREAK  A[LOOP:1: B:18:0x004b->B:33:0x009d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x009d, LOOP_END, TryCatch #2 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x005e, B:22:0x006a, B:24:0x0074, B:26:0x008a, B:29:0x0091, B:33:0x009d, B:34:0x00a4), top: B:113:0x0025 }] */
    public final E f(E e4, T.i iVar, boolean z3, D2.a aVar) {
        int i4;
        W w3;
        int i5;
        E e5 = e4;
        if (!e5.c(this, iVar)) {
            p041l.x xVar = new p041l.x();
            C0091h c0091h = N0.f1922a;
            R.b bVar = (R.b) c0091h.i();
            if (bVar == null) {
                i4 = 0;
                bVar = new R.b(0);
                c0091h.u(bVar);
            } else {
                i4 = 0;
            }
            R.b bVar2 = bVar;
            int i6 = bVar2.f3018a;
            L.d dVarE = C0103d.E();
            int i7 = dVarE.f2478f;
            if (i7 > 0) {
                Object[] objArr = dVarE.f2476d;
                int i8 = i4;
                do {
                    ((C0125o) objArr[i8]).b();
                    i8++;
                } while (i8 < i7);
            }
            try {
                bVar2.f3018a = i6 + 1;
                Object objE = T.u.e(aVar, new F(i6, 0, this, bVar2, xVar));
                bVar2.f3018a = i6;
                int i9 = dVarE.f2478f;
                if (i9 > 0) {
                    Object[] objArr2 = dVarE.f2476d;
                    do {
                        ((C0125o) objArr2[i4]).a();
                        i4++;
                    } while (i4 < i9);
                }
                Object obj = T.p.f3300b;
                synchronized (obj) {
                    try {
                        T.i iVarK = T.p.k();
                        Object obj2 = e5.f1845f;
                        if (obj2 == E.f1841h || (w3 = this.f1877f) == null || !w3.a(objE, obj2)) {
                            E e6 = this.f1878g;
                            synchronized (obj) {
                                T.A aM = T.p.m(e6, this);
                                aM.a(e6);
                                aM.f3234a = iVarK.d();
                                e5 = (E) aM;
                                e5.f1844e = xVar;
                                e5.f1846g = e5.d(this, iVarK);
                                e5.f1845f = objE;
                            }
                            return e5;
                        }
                        e5.f1844e = xVar;
                        e5.f1846g = e5.d(this, iVarK);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                R.b bVar3 = (R.b) N0.f1922a.i();
                if (bVar3 != null && bVar3.f3018a == 0) {
                    T.p.k().m();
                    synchronized (obj) {
                        T.i iVarK2 = T.p.k();
                        e5.f1842c = iVarK2.d();
                        e5.f1843d = iVarK2.h();
                    }
                }
                return e5;
            } catch (Throwable th2) {
                int i10 = dVarE.f2478f;
                if (i10 > 0) {
                    Object[] objArr3 = dVarE.f2476d;
                    do {
                        ((C0125o) objArr3[i4]).a();
                        i4++;
                    } while (i4 < i10);
                }
                throw th2;
            }
        }
        if (z3) {
            L.d dVarE2 = C0103d.E();
            int i11 = dVarE2.f2478f;
            if (i11 > 0) {
                Object[] objArr4 = dVarE2.f2476d;
                int i12 = 0;
                do {
                    ((C0125o) objArr4[i12]).b();
                    i12++;
                } while (i12 < i11);
            }
            try {
                p041l.x xVar2 = e5.f1844e;
                C0091h c0091h2 = N0.f1922a;
                R.b bVar4 = (R.b) c0091h2.i();
                if (bVar4 == null) {
                    bVar4 = new R.b(0);
                    c0091h2.u(bVar4);
                }
                int i13 = bVar4.f3018a;
                Object[] objArr5 = xVar2.f8807b;
                int[] iArr = xVar2.f8808c;
                long[] jArr = xVar2.f8806a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j4 = jArr[i14];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i14 != length) {
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j4 & 255) < 128) {
                                    int i18 = (i14 << 3) + i17;
                                    T.y yVar = (T.y) objArr5[i18];
                                    bVar4.f3018a = i13 + iArr[i18];
                                    D2.c cVarF = iVar.f();
                                    if (cVarF != null) {
                                        cVarF.invoke(yVar);
                                    }
                                    i5 = 8;
                                } else {
                                    i5 = i15;
                                }
                                j4 >>= i5;
                                i17++;
                                i15 = i5;
                            }
                            if (i16 != i15) {
                                break;
                            }
                            if (i14 != length) {
                                break;
                            }
                            i14++;
                        }
                    }
                }
                bVar4.f3018a = i13;
                int i19 = dVarE2.f2478f;
                if (i19 > 0) {
                    Object[] objArr6 = dVarE2.f2476d;
                    int i20 = 0;
                    do {
                        ((C0125o) objArr6[i20]).a();
                        i20++;
                    } while (i20 < i19);
                }
            } catch (Throwable th3) {
                int i21 = dVarE2.f2478f;
                if (i21 > 0) {
                    Object[] objArr7 = dVarE2.f2476d;
                    int i22 = 0;
                    do {
                        ((C0125o) objArr7[i22]).a();
                        i22++;
                    } while (i22 < i21);
                }
                throw th3;
            }
        }
        return e5;
    }

    @Override // T.y
    public final void g(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>", a3);
        this.f1878g = (E) a3;
    }

    @Override // J.X0
    public final Object getValue() {
        D2.c cVarF = T.p.k().f();
        if (cVarF != null) {
            cVarF.invoke(this);
        }
        T.i iVarK = T.p.k();
        return f((E) T.p.j(this.f1878g, iVarK), iVarK, true, this.f1876e).f1845f;
    }

    public final E i() {
        T.i iVarK = T.p.k();
        return f((E) T.p.j(this.f1878g, iVarK), iVarK, false, this.f1876e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        E e4 = (E) T.p.i(this.f1878g);
        sb.append(e4.c(this, T.p.k()) ? String.valueOf(e4.f1845f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
