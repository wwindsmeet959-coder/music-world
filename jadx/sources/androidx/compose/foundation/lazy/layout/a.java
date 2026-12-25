package androidx.compose.foundation.lazy.layout;

import C.C0028l;
import E2.l;
import V.p;
import V.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p041l.A;
import p041l.D;
import p041l.G;
import p041l.H;
import p069s0.Q;
import p077u0.S;
import p080v.C0846g;
import p080v.C0856q;
import p080v.C0857s;
import p080v.C0858t;
import p080v.x;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f5773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f5774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f5775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f5777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f5781i;

    public a() {
        long[] jArr = G.f8722a;
        this.f5773a = new A();
        int i4 = H.f8723a;
        this.f5775c = new D();
        this.f5776d = new ArrayList();
        this.f5777e = new ArrayList();
        this.f5778f = new ArrayList();
        this.f5779g = new ArrayList();
        this.f5780h = new ArrayList();
        this.f5781i = new S(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a f5766a;

            {
                this.f5766a = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && l.a(this.f5766a, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f5766a);
            }

            @Override // p077u0.S
            public final p f() {
                C0856q c0856q = new C0856q();
                c0856q.f11649q = this.f5766a;
                return c0856q;
            }

            @Override // p077u0.S
            public final void g(p pVar) {
                C0856q c0856q = (C0856q) pVar;
                a aVar = c0856q.f11649q;
                a aVar2 = this.f5766a;
                if (l.a(aVar, aVar2) || !c0856q.f3689d.f3701p) {
                    return;
                }
                c0856q.f11649q.c();
                aVar2.getClass();
                c0856q.f11649q = aVar2;
            }

            public final int hashCode() {
                return this.f5766a.hashCode();
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f5766a + ')';
            }
        };
    }

    public static int e(int[] iArr, p076u.p pVar) {
        pVar.getClass();
        int i4 = iArr[0] + pVar.f11068o;
        iArr[0] = i4;
        return Math.max(0, i4);
    }

    public final long a() {
        ArrayList arrayList = this.f5780h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        p046m0.a.k(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x00a3 A[EDGE_INSN: B:128:0x00a3->B:33:0x00a3 BREAK  A[LOOP:2: B:21:0x0063->B:32:0x009a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009a A[LOOP:2: B:21:0x0063->B:32:0x009a, LOOP_END] */
    public final void b(int i4, int i5, ArrayList arrayList, C0028l c0028l, p076u.l lVar, boolean z3, boolean z4, int i6, int i7) {
        ArrayList arrayList2;
        boolean z5;
        int i8;
        x xVar = this.f5774b;
        this.f5774b = c0028l;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            p076u.p pVar = (p076u.p) arrayList.get(i9);
            int size2 = pVar.f11055b.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((Q) pVar.f11055b.get(i10)).j();
            }
        }
        A a3 = this.f5773a;
        if (a3.f8699e == 0) {
            c();
            return;
        }
        boolean z6 = z3 || !z4;
        Object[] objArr = a3.f8696b;
        long[] jArr = a3.f8695a;
        int length = jArr.length - 2;
        long j4 = 255;
        D d4 = this.f5775c;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j5 = jArr[i11];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j5 & j4) < 128) {
                            d4.a(objArr[(i11 << 3) + i13]);
                        }
                        j5 >>= 8;
                        i13++;
                        j4 = 255;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                    j4 = 255;
                } else if (i11 != length) {
                    break;
                    break;
                } else {
                    i11++;
                    j4 = 255;
                }
            }
        }
        int size3 = arrayList.size();
        for (int i14 = 0; i14 < size3; i14++) {
            p076u.p pVar2 = (p076u.p) arrayList.get(i14);
            d4.j(pVar2.f11063j);
            int size4 = pVar2.f11055b.size();
            for (int i15 = 0; i15 < size4; i15++) {
                ((Q) pVar2.f11055b.get(i15)).j();
            }
        }
        int[] iArr = {0};
        ArrayList arrayList3 = this.f5777e;
        ArrayList arrayList4 = this.f5776d;
        if (z6 && xVar != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    p067r2.q.A(arrayList4, new C0857s(xVar, 1));
                }
                if (arrayList4.size() > 0) {
                    p076u.p pVar3 = (p076u.p) arrayList4.get(0);
                    e(iArr, pVar3);
                    Object objE = a3.e(pVar3.f11063j);
                    l.b(objE);
                    p046m0.a.k(objE);
                    pVar3.a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    p067r2.q.A(arrayList3, new C0857s(xVar, 0));
                }
                if (arrayList3.size() > 0) {
                    p076u.p pVar4 = (p076u.p) arrayList3.get(0);
                    e(iArr, pVar4);
                    Object objE2 = a3.e(pVar4.f11063j);
                    l.b(objE2);
                    p046m0.a.k(objE2);
                    pVar4.a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
        }
        Object[] objArr2 = d4.f8716b;
        long[] jArr2 = d4.f8715a;
        int length2 = jArr2.length - 2;
        ArrayList arrayList5 = this.f5779g;
        ArrayList arrayList6 = this.f5778f;
        if (length2 >= 0) {
            z5 = z6;
            int i16 = 0;
            while (true) {
                long j6 = jArr2[i16];
                arrayList2 = arrayList3;
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8;
                    int i18 = 8 - ((~(i16 - length2)) >>> 31);
                    long j7 = j6;
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j7 & 255) < 128) {
                            Object obj = objArr2[(i16 << 3) + i19];
                            Object objE3 = a3.e(obj);
                            l.b(objE3);
                            p046m0.a.k(objE3);
                            c0028l.b(obj);
                            throw null;
                        }
                        j7 >>= i17;
                        i19++;
                        i17 = 8;
                    }
                    if (i18 != i17) {
                        break;
                    }
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
                arrayList3 = arrayList2;
            }
        } else {
            arrayList2 = arrayList3;
            z5 = z6;
        }
        long j8 = 4294967295L;
        if (arrayList6.isEmpty()) {
            i8 = 1;
        } else {
            if (arrayList6.size() > 1) {
                p067r2.q.A(arrayList6, new C0858t(c0028l, 1));
            }
            int size5 = arrayList6.size();
            int i20 = 0;
            while (i20 < size5) {
                p076u.p pVar5 = (p076u.p) arrayList6.get(i20);
                Object objE4 = a3.e(pVar5.f11063j);
                l.b(objE4);
                p046m0.a.k(objE4);
                int iE = e(iArr, pVar5);
                if (!z3) {
                    throw null;
                }
                p076u.p pVar6 = (p076u.p) p067r2.l.H(arrayList);
                long jA = pVar6.a(0);
                pVar5.c((pVar6.f11056c ? (int) (jA & j8) : (int) (jA >> 32)) - iE, i4, i5);
                if (z5) {
                    d(pVar5, true);
                    throw null;
                }
                i20++;
                size5 = size5;
                j8 = 4294967295L;
            }
            i8 = 1;
            Arrays.fill(iArr, 0, 1, 0);
        }
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > i8) {
                p067r2.q.A(arrayList5, new C0858t(c0028l, 0));
            }
            int size6 = arrayList5.size();
            int i21 = 0;
            while (i21 < size6) {
                p076u.p pVar7 = (p076u.p) arrayList5.get(i21);
                Object objE5 = a3.e(pVar7.f11063j);
                l.b(objE5);
                p046m0.a.k(objE5);
                int iE2 = e(iArr, pVar7);
                if (!z3) {
                    throw null;
                }
                p076u.p pVar8 = (p076u.p) p067r2.l.N(arrayList);
                long jA2 = pVar8.a(0);
                pVar7.c((pVar8.f11056c ? (int) (jA2 & 4294967295L) : (int) (jA2 >> 32)) + iE2, i4, i5);
                if (z5) {
                    d(pVar7, true);
                    throw null;
                }
                i21++;
                size6 = size6;
                iArr = iArr;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        d4.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    public final void c() {
        A a3 = this.f5773a;
        if (a3.f8699e != 0) {
            Object[] objArr = a3.f8697c;
            long[] jArr = a3.f8695a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j4 = jArr[i4];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j4) < 128) {
                                p046m0.a.k(objArr[(i4 << 3) + i6]);
                                throw null;
                            }
                            j4 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            a3.a();
        }
        this.f5774b = C0846g.f11605e;
    }

    public final void d(p076u.p pVar, boolean z3) {
        Object objE = this.f5773a.e(pVar.f11063j);
        l.b(objE);
        p046m0.a.k(objE);
        throw null;
    }
}
