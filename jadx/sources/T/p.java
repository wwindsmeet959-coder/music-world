package T;

import C.C0028l;
import I0.C0091h;
import J.C0105e;
import J.b1;
import androidx.media3.common.util.Log;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0091h f3299a = new C0091h(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3300b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n f3301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f3302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f3303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0028l f3304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f3305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f3306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference f3307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f3308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0105e f3309k;

    static {
        n nVar = n.f3291h;
        f3301c = nVar;
        f3302d = 2;
        l lVar = new l();
        lVar.f3282c = new int[16];
        lVar.f3283d = new int[16];
        int[] iArr = new int[16];
        int i4 = 0;
        while (i4 < 16) {
            int i5 = i4 + 1;
            iArr[i4] = i5;
            i4 = i5;
        }
        lVar.f3284e = iArr;
        f3303e = lVar;
        C0028l c0028l = new C0028l(1, (byte) 0);
        c0028l.f508f = new int[16];
        c0028l.f509g = new b1[16];
        f3304f = c0028l;
        p067r2.t tVar = p067r2.t.f10570d;
        f3305g = tVar;
        f3306h = tVar;
        int i6 = f3302d;
        f3302d = i6 + 1;
        C0184c c0184c = new C0184c(i6, nVar);
        f3301c = f3301c.j(c0184c.f3276b);
        AtomicReference atomicReference = new AtomicReference(c0184c);
        f3307i = atomicReference;
        f3308j = (i) atomicReference.get();
        f3309k = new C0105e(0);
    }

    public static final void a() {
        f(o.f3296f);
    }

    public static final D2.c b(D2.c cVar, D2.c cVar2) {
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0182a(cVar, cVar2, 2);
    }

    public static final HashMap c(C0185d c0185d, C0185d c0185d2, n nVar) {
        long[] jArr;
        int i4;
        n nVar2;
        long[] jArr2;
        p041l.D dW = c0185d2.w();
        int iD = c0185d.d();
        if (dW != null) {
            n nVarI = c0185d2.e().j(c0185d2.d()).i(c0185d2.f3263j);
            Object[] objArr = dW.f8716b;
            long[] jArr3 = dW.f8715a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i5 = 0;
            HashMap map = null;
            while (true) {
                long j4 = jArr3[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((255 & j4) < 128) {
                            y yVar = (y) objArr[(i5 << 3) + i8];
                            A a3 = yVar.a();
                            A aS = s(a3, iD, nVar);
                            if (aS == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                A aS2 = s(a3, iD, nVarI);
                                if (aS2 != null && !aS.equals(aS2)) {
                                    A aS3 = s(a3, c0185d2.d(), c0185d2.e());
                                    if (aS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    A aH = yVar.h(aS2, aS, aS3);
                                    if (aH != null) {
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(aS, aH);
                                        map = map;
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j4 >>= 8;
                        i8++;
                        i6 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        nVarI = nVarI;
                    }
                    jArr = jArr3;
                    i4 = iD;
                    nVar2 = nVarI;
                    if (i7 == i6) {
                    }
                    return map;
                }
                jArr = jArr3;
                i4 = iD;
                nVar2 = nVarI;
                if (i5 == length) {
                    return map;
                }
                i5++;
                jArr3 = jArr;
                iD = i4;
                nVarI = nVar2;
            }
        }
        return null;
    }

    public static final void d(i iVar) {
        int i4;
        if (f3301c.h(iVar.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(iVar.d());
        sb.append(", disposed=");
        sb.append(iVar.f3277c);
        sb.append(", applied=");
        C0185d c0185d = iVar instanceof C0185d ? (C0185d) iVar : null;
        sb.append(c0185d != null ? Boolean.valueOf(c0185d.f3266m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f3300b) {
            l lVar = f3303e;
            i4 = lVar.f3280a > 0 ? ((int[]) lVar.f3282c)[0] : -1;
        }
        sb.append(i4);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final n e(n nVar, int i4, int i5) {
        while (i4 < i5) {
            nVar = nVar.j(i4);
            i4++;
        }
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public static final Object f(D2.c cVar) {
        Object obj;
        p041l.D d4;
        Object objV;
        i iVar = f3308j;
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot", iVar);
        synchronized (f3300b) {
            try {
                obj = f3307i.get();
                d4 = ((C0184c) obj).f3261h;
                if (d4 != null) {
                    f3309k.addAndGet(1);
                }
                objV = v((i) obj, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d4 != null) {
            try {
                ?? r4 = f3305g;
                int size = r4.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((D2.e) r4.get(i4)).invoke(new L.f(d4), obj);
                }
                f3309k.addAndGet(-1);
            } catch (Throwable th2) {
                f3309k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f3300b) {
            g();
            if (d4 != null) {
                Object[] objArr = d4.f8716b;
                long[] jArr = d4.f8715a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j4) < 128) {
                                    q((y) objArr[(i5 << 3) + i7]);
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        C0028l c0028l = f3304f;
        int i4 = c0028l.f507e;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            b1 b1Var = ((b1[]) c0028l.f509g)[i5];
            Object obj = b1Var != null ? b1Var.get() : null;
            if (obj != null && p((y) obj)) {
                if (i6 != i5) {
                    ((b1[]) c0028l.f509g)[i6] = b1Var;
                    int[] iArr = (int[]) c0028l.f508f;
                    iArr[i6] = iArr[i5];
                }
                i6++;
            }
            i5++;
        }
        for (int i7 = i6; i7 < i4; i7++) {
            ((b1[]) c0028l.f509g)[i7] = null;
            ((int[]) c0028l.f508f)[i7] = 0;
        }
        if (i6 != i4) {
            c0028l.f507e = i6;
        }
    }

    public static final i h(i iVar, D2.c cVar, boolean z3) {
        boolean z4 = iVar instanceof C0185d;
        if (z4 || iVar == null) {
            return new D(z4 ? (C0185d) iVar : null, cVar, null, false, z3);
        }
        return new E(iVar, cVar, z3);
    }

    public static final A i(A a3) {
        A aS;
        i iVarK = k();
        A aS2 = s(a3, iVarK.d(), iVarK.e());
        if (aS2 != null) {
            return aS2;
        }
        synchronized (f3300b) {
            i iVarK2 = k();
            aS = s(a3, iVarK2.d(), iVarK2.e());
        }
        if (aS != null) {
            return aS;
        }
        r();
        throw null;
    }

    public static final A j(A a3, i iVar) {
        A aS = s(a3, iVar.d(), iVar.e());
        if (aS != null) {
            return aS;
        }
        r();
        throw null;
    }

    public static final i k() {
        i iVar = (i) f3299a.i();
        return iVar == null ? (i) f3307i.get() : iVar;
    }

    public static final D2.c l(D2.c cVar, D2.c cVar2, boolean z3) {
        if (!z3) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0182a(cVar, cVar2, 1);
    }

    public static final A m(A a3, y yVar) {
        int i4 = f3302d;
        l lVar = f3303e;
        if (lVar.f3280a > 0) {
            i4 = ((int[]) lVar.f3282c)[0];
        }
        int i5 = i4 - 1;
        n nVar = n.f3291h;
        A a4 = null;
        A a5 = null;
        for (A a6 = yVar.a(); a6 != null; a6 = a6.f3235b) {
            int i6 = a6.f3234a;
            if (i6 != 0) {
                if (i6 != 0 && i6 <= i5 && !nVar.h(i6)) {
                    if (a5 != null) {
                        if (a6.f3234a >= a5.f3234a) {
                            a4 = a5;
                            break;
                        }
                        break;
                    }
                    a5 = a6;
                }
            }
            a4 = a6;
            break;
        }
        if (a4 != null) {
            a4.f3234a = Log.LOG_LEVEL_OFF;
            return a4;
        }
        A aB = a3.b();
        aB.f3234a = Log.LOG_LEVEL_OFF;
        aB.f3235b = yVar.a();
        yVar.g(aB);
        return aB;
    }

    public static final void n(i iVar, y yVar) {
        iVar.s(iVar.h() + 1);
        D2.c cVarI = iVar.i();
        if (cVarI != null) {
            cVarI.invoke(yVar);
        }
    }

    public static final A o(A a3, z zVar, i iVar, A a4) {
        A aM;
        if (iVar.g()) {
            iVar.n(zVar);
        }
        int iD = iVar.d();
        if (a4.f3234a == iD) {
            return a4;
        }
        synchronized (f3300b) {
            aM = m(a3, zVar);
        }
        aM.f3234a = iD;
        if (a4.f3234a != 1) {
            iVar.n(zVar);
        }
        return aM;
    }

    public static final boolean p(y yVar) {
        A a3;
        int i4 = f3302d;
        l lVar = f3303e;
        if (lVar.f3280a > 0) {
            i4 = ((int[]) lVar.f3282c)[0];
        }
        A a4 = null;
        A a5 = null;
        int i5 = 0;
        for (A a6 = yVar.a(); a6 != null; a6 = a6.f3235b) {
            int i6 = a6.f3234a;
            if (i6 != 0) {
                if (i6 >= i4) {
                    i5++;
                } else if (a4 == null) {
                    i5++;
                    a4 = a6;
                } else {
                    if (i6 < a4.f3234a) {
                        a3 = a4;
                        a4 = a6;
                    } else {
                        a3 = a6;
                    }
                    if (a5 == null) {
                        a5 = yVar.a();
                        A a7 = a5;
                        while (true) {
                            if (a5 == null) {
                                a5 = a7;
                                break;
                            }
                            int i7 = a5.f3234a;
                            if (i7 >= i4) {
                                break;
                            }
                            if (a7.f3234a < i7) {
                                a7 = a5;
                            }
                            a5 = a5.f3235b;
                        }
                    }
                    a4.f3234a = 0;
                    a4.a(a5);
                    a4 = a3;
                }
            }
        }
        return i5 > 1;
    }

    public static final void q(y yVar) {
        if (p(yVar)) {
            C0028l c0028l = f3304f;
            int i4 = c0028l.f507e;
            int iIdentityHashCode = System.identityHashCode(yVar);
            int i5 = -1;
            if (i4 > 0) {
                int i6 = c0028l.f507e - 1;
                int i7 = 0;
                while (true) {
                    if (i7 <= i6) {
                        int i8 = (i7 + i6) >>> 1;
                        int i9 = ((int[]) c0028l.f508f)[i8];
                        if (i9 >= iIdentityHashCode) {
                            if (i9 <= iIdentityHashCode) {
                                b1 b1Var = ((b1[]) c0028l.f509g)[i8];
                                if (yVar != (b1Var != null ? b1Var.get() : null)) {
                                    int i10 = i8 - 1;
                                    while (true) {
                                        if (-1 >= i10 || ((int[]) c0028l.f508f)[i10] != iIdentityHashCode) {
                                            int i11 = c0028l.f507e;
                                            i10 = i8 + 1;
                                            while (true) {
                                                if (i10 >= i11) {
                                                    i10 = -(c0028l.f507e + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) c0028l.f508f)[i10] != iIdentityHashCode) {
                                                        i10 = -(i10 + 1);
                                                        break;
                                                    }
                                                    b1 b1Var2 = ((b1[]) c0028l.f509g)[i10];
                                                    if ((b1Var2 != null ? b1Var2.get() : null) == yVar) {
                                                        break;
                                                    } else {
                                                        i10++;
                                                    }
                                                }
                                            }
                                        } else {
                                            b1 b1Var3 = ((b1[]) c0028l.f509g)[i10];
                                            if ((b1Var3 != null ? b1Var3.get() : null) == yVar) {
                                                break;
                                            } else {
                                                i10--;
                                            }
                                        }
                                    }
                                    i5 = i10;
                                    break;
                                }
                                i5 = i8;
                                break;
                            }
                            i6 = i8 - 1;
                        } else {
                            i7 = i8 + 1;
                        }
                    } else {
                        i5 = -(i7 + 1);
                        break;
                    }
                }
                if (i5 >= 0) {
                    return;
                }
            }
            int i12 = -(i5 + 1);
            b1[] b1VarArr = (b1[]) c0028l.f509g;
            int length = b1VarArr.length;
            if (i4 == length) {
                int i13 = length * 2;
                b1[] b1VarArr2 = new b1[i13];
                int[] iArr = new int[i13];
                int i14 = i12 + 1;
                p067r2.k.y(i14, i12, i4, b1VarArr, b1VarArr2);
                p067r2.k.C(0, i12, 6, (b1[]) c0028l.f509g, b1VarArr2);
                p067r2.k.x(i14, i12, i4, (int[]) c0028l.f508f, iArr);
                p067r2.k.B(0, i12, 6, (int[]) c0028l.f508f, iArr);
                c0028l.f509g = b1VarArr2;
                c0028l.f508f = iArr;
            } else {
                int i15 = i12 + 1;
                p067r2.k.y(i15, i12, i4, b1VarArr, b1VarArr);
                int[] iArr2 = (int[]) c0028l.f508f;
                p067r2.k.x(i15, i12, i4, iArr2, iArr2);
            }
            ((b1[]) c0028l.f509g)[i12] = new b1(yVar);
            ((int[]) c0028l.f508f)[i12] = iIdentityHashCode;
            c0028l.f507e++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final A s(A a3, int i4, n nVar) {
        A a4 = null;
        while (a3 != null) {
            int i5 = a3.f3234a;
            if (i5 != 0 && i5 <= i4 && !nVar.h(i5) && (a4 == null || a4.f3234a < a3.f3234a)) {
                a4 = a3;
            }
            a3 = a3.f3235b;
        }
        if (a4 != null) {
            return a4;
        }
        return null;
    }

    public static final A t(A a3, y yVar) {
        A aS;
        i iVarK = k();
        D2.c cVarF = iVarK.f();
        if (cVarF != null) {
            cVarF.invoke(yVar);
        }
        A aS2 = s(a3, iVarK.d(), iVarK.e());
        if (aS2 != null) {
            return aS2;
        }
        synchronized (f3300b) {
            i iVarK2 = k();
            A a4 = yVar.a();
            E2.l.c("null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9", a4);
            aS = s(a4, iVarK2.d(), iVarK2.e());
            if (aS == null) {
                r();
                throw null;
            }
        }
        return aS;
    }

    public static final void u(int i4) {
        int i5;
        l lVar = f3303e;
        int i6 = ((int[]) lVar.f3284e)[i4];
        lVar.b(i6, lVar.f3280a - 1);
        lVar.f3280a--;
        int[] iArr = (int[]) lVar.f3282c;
        int i7 = iArr[i6];
        int i8 = i6;
        while (i8 > 0) {
            int i9 = ((i8 + 1) >> 1) - 1;
            if (iArr[i9] <= i7) {
                break;
            }
            lVar.b(i9, i8);
            i8 = i9;
        }
        int[] iArr2 = (int[]) lVar.f3282c;
        int i10 = lVar.f3280a >> 1;
        while (i6 < i10) {
            int i11 = (i6 + 1) << 1;
            int i12 = i11 - 1;
            if (i11 < lVar.f3280a && (i5 = iArr2[i11]) < iArr2[i12]) {
                if (i5 >= iArr2[i6]) {
                    break;
                }
                lVar.b(i11, i6);
                i6 = i11;
            } else {
                if (iArr2[i12] >= iArr2[i6]) {
                    break;
                }
                lVar.b(i12, i6);
                i6 = i12;
            }
        }
        ((int[]) lVar.f3284e)[i4] = lVar.f3281b;
        lVar.f3281b = i4;
    }

    public static final Object v(i iVar, D2.c cVar) {
        Object objInvoke = cVar.invoke(f3301c.g(iVar.d()));
        synchronized (f3300b) {
            int i4 = f3302d;
            f3302d = i4 + 1;
            n nVarG = f3301c.g(iVar.d());
            f3301c = nVarG;
            f3307i.set(new C0184c(i4, nVarG));
            iVar.c();
            f3301c = f3301c.j(i4);
        }
        return objInvoke;
    }

    public static final A w(A a3, y yVar, i iVar) {
        A aS;
        if (iVar.g()) {
            iVar.n(yVar);
        }
        int iD = iVar.d();
        A aS2 = s(a3, iD, iVar.e());
        if (aS2 == null) {
            r();
            throw null;
        }
        if (aS2.f3234a == iVar.d()) {
            return aS2;
        }
        synchronized (f3300b) {
            aS = s(yVar.a(), iD, iVar.e());
            if (aS == null) {
                r();
                throw null;
            }
            if (aS.f3234a != iD) {
                A aM = m(aS, yVar);
                aM.a(aS);
                aM.f3234a = iVar.d();
                aS = aM;
            }
        }
        if (aS2.f3234a != 1) {
            iVar.n(yVar);
        }
        return aS;
    }
}
