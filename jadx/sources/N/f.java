package N;

import A.G;
import E2.l;
import J.C0103d;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p067r2.f implements Collection, F2.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f2569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f2570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q.b f2572h = new Q.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f2573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f2574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2575k;

    public f(c cVar, Object[] objArr, Object[] objArr2, int i4) {
        this.f2568d = cVar;
        this.f2569e = objArr;
        this.f2570f = objArr2;
        this.f2571g = i4;
        this.f2573i = objArr;
        this.f2574j = objArr2;
        this.f2575k = cVar.a();
    }

    public static void i(Object[] objArr, int i4, Iterator it) {
        while (i4 < 32 && it.hasNext()) {
            objArr[i4] = it.next();
            i4++;
        }
    }

    public final int A(D2.c cVar, Object[] objArr, int i4, int i5, G g4, ArrayList arrayList, ArrayList arrayList2) {
        if (n(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = g4.f30e;
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrR = objArr2;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj2 = objArr[i6];
            if (!((Boolean) cVar.invoke(obj2)).booleanValue()) {
                if (i5 == 32) {
                    objArrR = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : r();
                    i5 = 0;
                }
                objArrR[i5] = obj2;
                i5++;
            }
        }
        g4.f30e = objArrR;
        if (objArr2 != objArrR) {
            arrayList2.add(objArr2);
        }
        return i5;
    }

    public final int B(D2.c cVar, Object[] objArr, int i4, G g4) {
        Object[] objArrP = objArr;
        int i5 = i4;
        boolean z3 = false;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                if (!z3) {
                    objArrP = p(objArr);
                    z3 = true;
                    i5 = i6;
                }
            } else if (z3) {
                objArrP[i5] = obj;
                i5++;
            }
        }
        g4.f30e = objArrP;
        return i5;
    }

    public final int C(D2.c cVar, int i4, G g4) {
        int iB = B(cVar, this.f2574j, i4, g4);
        if (iB == i4) {
            return i4;
        }
        Object obj = g4.f30e;
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iB, i4, (Object) null);
        this.f2574j = objArr;
        this.f2575k -= i4 - iB;
        return iB;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    public final boolean D(D2.c cVar) {
        Object[] objArrW;
        int i4;
        int iJ = J();
        Object[] objArrT = null;
        G g4 = new G(12, objArrT);
        boolean z3 = false;
        if (this.f2573i != null) {
            a aVarO = o(0);
            int i5 = 32;
            int iB = 32;
            while (iB == 32 && aVarO.hasNext()) {
                iB = B(cVar, (Object[]) aVarO.next(), 32, g4);
            }
            if (iB == 32) {
                int iC = C(cVar, iJ, g4);
                if (iC == 0) {
                    v(this.f2573i, this.f2575k, this.f2571g);
                }
                if (iC != iJ) {
                    z3 = true;
                }
            } else {
                int i6 = (aVarO.f2558d - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iA = iB;
                while (aVarO.hasNext()) {
                    iA = A(cVar, (Object[]) aVarO.next(), 32, iA, g4, arrayList2, arrayList);
                    i6 = i6;
                    i5 = i5;
                }
                int i7 = i6;
                int iA2 = A(cVar, this.f2574j, iJ, iA, g4, arrayList2, arrayList);
                Object obj = g4.f30e;
                l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iA2, i5, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrW = this.f2573i;
                    l.b(objArrW);
                } else {
                    objArrW = w(this.f2573i, i7, this.f2571g, arrayList.iterator());
                }
                int size = i7 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C0103d.X("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f2571g = 0;
                } else {
                    int i8 = size - 1;
                    while (true) {
                        i4 = this.f2571g;
                        if ((i8 >> i4) != 0) {
                            break;
                        }
                        this.f2571g = i4 - 5;
                        Object[] objArr2 = objArrW[0];
                        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", objArr2);
                        objArrW = objArr2;
                    }
                    objArrT = t(objArrW, i8, i4);
                }
                this.f2573i = objArrT;
                this.f2574j = objArr;
                this.f2575k = size + iA2;
                z3 = true;
            }
        } else if (C(cVar, iJ, g4) != iJ) {
            z3 = true;
        }
        if (z3) {
            ((AbstractList) this).modCount++;
        }
        return z3;
    }

    public final Object[] E(Object[] objArr, int i4, int i5, G g4) {
        int iY = p046m0.d.Y(i5, i4);
        if (i4 == 0) {
            Object obj = objArr[iY];
            Object[] objArrP = p(objArr);
            k.y(iY, iY + 1, 32, objArr, objArrP);
            objArrP[31] = g4.f30e;
            g4.f30e = obj;
            return objArrP;
        }
        int iY2 = objArr[31] == null ? p046m0.d.Y(G() - 1, i4) : 31;
        Object[] objArrP2 = p(objArr);
        int i6 = i4 - 5;
        int i7 = iY + 1;
        if (i7 <= iY2) {
            while (true) {
                Object obj2 = objArrP2[iY2];
                l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
                objArrP2[iY2] = E((Object[]) obj2, i6, 0, g4);
                if (iY2 == i7) {
                    break;
                }
                iY2--;
            }
        }
        Object obj3 = objArrP2[iY];
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
        objArrP2[iY] = E((Object[]) obj3, i6, i5, g4);
        return objArrP2;
    }

    public final Object F(Object[] objArr, int i4, int i5, int i6) {
        int i7 = this.f2575k - i4;
        if (i7 == 1) {
            Object obj = this.f2574j[0];
            v(objArr, i4, i5);
            return obj;
        }
        Object[] objArr2 = this.f2574j;
        Object obj2 = objArr2[i6];
        Object[] objArrP = p(objArr2);
        k.y(i6, i6 + 1, i7, objArr2, objArrP);
        objArrP[i7 - 1] = null;
        this.f2573i = objArr;
        this.f2574j = objArrP;
        this.f2575k = (i4 + i7) - 1;
        this.f2571g = i5;
        return obj2;
    }

    public final int G() {
        int i4 = this.f2575k;
        if (i4 <= 32) {
            return 0;
        }
        return (i4 - 1) & (-32);
    }

    public final Object[] H(Object[] objArr, int i4, int i5, Object obj, G g4) {
        int iY = p046m0.d.Y(i5, i4);
        Object[] objArrP = p(objArr);
        if (i4 != 0) {
            Object obj2 = objArrP[iY];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
            objArrP[iY] = H((Object[]) obj2, i4 - 5, i5, obj, g4);
            return objArrP;
        }
        if (objArrP != objArr) {
            ((AbstractList) this).modCount++;
        }
        g4.f30e = objArrP[iY];
        objArrP[iY] = obj;
        return objArrP;
    }

    public final void I(Collection collection, int i4, Object[] objArr, int i5, Object[][] objArr2, int i6, Object[] objArr3) {
        Object[] objArrR;
        if (i6 < 1) {
            C0103d.X("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrP = p(objArr);
        objArr2[0] = objArrP;
        int i7 = i4 & 31;
        int size = ((collection.size() + i4) - 1) & 31;
        int i8 = (i5 - i7) + size;
        if (i8 < 32) {
            k.y(size + 1, i7, i5, objArrP, objArr3);
        } else {
            int i9 = i8 - 31;
            if (i6 == 1) {
                objArrR = objArrP;
            } else {
                objArrR = r();
                i6--;
                objArr2[i6] = objArrR;
            }
            int i10 = i5 - i9;
            k.y(0, i10, i5, objArrP, objArr3);
            k.y(size + 1, i7, i10, objArrP, objArrR);
            objArr3 = objArrR;
        }
        Iterator it = collection.iterator();
        i(objArrP, i7, it);
        for (int i11 = 1; i11 < i6; i11++) {
            Object[] objArrR2 = r();
            i(objArrR2, 0, it);
            objArr2[i11] = objArrR2;
        }
        i(objArr3, 0, it);
    }

    public final int J() {
        int i4 = this.f2575k;
        return i4 <= 32 ? i4 : i4 - ((i4 - 1) & (-32));
    }

    @Override // p067r2.f
    public final int a() {
        return this.f2575k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        p000a.a.Y(i4, a());
        if (i4 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i4 >= iG) {
            m(i4 - iG, obj, this.f2573i);
            return;
        }
        G g4 = new G(12, (Object) null);
        Object[] objArr = this.f2573i;
        l.b(objArr);
        m(0, g4.f30e, l(objArr, this.f2571g, i4, obj, g4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        Object[] objArrR;
        p000a.a.Y(i4, this.f2575k);
        if (i4 == this.f2575k) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i5 = (i4 >> 5) << 5;
        int size = ((collection.size() + (this.f2575k - i5)) - 1) / 32;
        if (size == 0) {
            int i6 = i4 & 31;
            int size2 = ((collection.size() + i4) - 1) & 31;
            Object[] objArr = this.f2574j;
            Object[] objArrP = p(objArr);
            k.y(size2 + 1, i6, J(), objArr, objArrP);
            i(objArrP, i6, collection.iterator());
            this.f2574j = objArrP;
            this.f2575k = collection.size() + this.f2575k;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iJ = J();
        int size3 = collection.size() + this.f2575k;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i4 >= G()) {
            objArrR = r();
            I(collection, i4, this.f2574j, iJ, objArr2, size, objArrR);
        } else if (size3 > iJ) {
            int i7 = size3 - iJ;
            objArrR = q(this.f2574j, i7);
            k(collection, i4, i7, objArr2, size, objArrR);
        } else {
            Object[] objArr3 = this.f2574j;
            objArrR = r();
            int i8 = iJ - size3;
            k.y(0, i8, iJ, objArr3, objArrR);
            int i9 = 32 - i8;
            Object[] objArrQ = q(this.f2574j, i9);
            int i10 = size - 1;
            objArr2[i10] = objArrQ;
            k(collection, i4, i9, objArr2, i10, objArrQ);
        }
        this.f2573i = x(this.f2573i, i5, objArr2);
        this.f2574j = objArrR;
        this.f2575k = collection.size() + this.f2575k;
        return true;
    }

    @Override // p067r2.f
    public final Object g(int i4) {
        p000a.a.W(i4, a());
        ((AbstractList) this).modCount++;
        int iG = G();
        if (i4 >= iG) {
            return F(this.f2573i, iG, this.f2571g, i4 - iG);
        }
        G g4 = new G(12, this.f2574j[0]);
        Object[] objArr = this.f2573i;
        l.b(objArr);
        F(E(objArr, this.f2571g, i4, g4), iG, this.f2571g, 0);
        return g4.f30e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        p000a.a.W(i4, a());
        if (G() <= i4) {
            objArr = this.f2574j;
        } else {
            objArr = this.f2573i;
            l.b(objArr);
            for (int i5 = this.f2571g; i5 > 0; i5 -= 5) {
                Object obj = objArr[p046m0.d.Y(i4, i5)];
                l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    public final c h() {
        c eVar;
        Object[] objArr = this.f2573i;
        if (objArr == this.f2569e && this.f2574j == this.f2570f) {
            eVar = this.f2568d;
        } else {
            this.f2572h = new Q.b();
            this.f2569e = objArr;
            Object[] objArr2 = this.f2574j;
            this.f2570f = objArr2;
            if (objArr != null) {
                eVar = new e(objArr, objArr2, this.f2575k, this.f2571g);
            } else if (objArr2.length == 0) {
                eVar = i.f2582e;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f2574j, this.f2575k);
                l.d("copyOf(this, newSize)", objArrCopyOf);
                eVar = new i(objArrCopyOf);
            }
        }
        this.f2568d = eVar;
        return eVar;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j() {
        return ((AbstractList) this).modCount;
    }

    public final void k(Collection collection, int i4, int i5, Object[][] objArr, int i6, Object[] objArr2) {
        if (this.f2573i == null) {
            throw new IllegalStateException("root is null");
        }
        int i7 = i4 >> 5;
        a aVarO = o(G() >> 5);
        int i8 = i6;
        Object[] objArrQ = objArr2;
        while (aVarO.f2558d - 1 != i7) {
            Object[] objArr3 = (Object[]) aVarO.previous();
            k.y(0, 32 - i5, 32, objArr3, objArrQ);
            objArrQ = q(objArr3, i5);
            i8--;
            objArr[i8] = objArrQ;
        }
        Object[] objArr4 = (Object[]) aVarO.previous();
        int iG = i6 - (((G() >> 5) - 1) - i7);
        if (iG < i6) {
            objArr2 = objArr[iG];
            l.b(objArr2);
        }
        I(collection, i4, objArr4, 32, objArr, iG, objArr2);
    }

    public final Object[] l(Object[] objArr, int i4, int i5, Object obj, G g4) {
        Object obj2;
        int iY = p046m0.d.Y(i5, i4);
        if (i4 == 0) {
            g4.f30e = objArr[31];
            Object[] objArrP = p(objArr);
            k.y(iY + 1, iY, 31, objArr, objArrP);
            objArrP[iY] = obj;
            return objArrP;
        }
        Object[] objArrP2 = p(objArr);
        int i6 = i4 - 5;
        Object obj3 = objArrP2[iY];
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
        objArrP2[iY] = l((Object[]) obj3, i6, i5, obj, g4);
        while (true) {
            iY++;
            if (iY >= 32 || (obj2 = objArrP2[iY]) == null) {
                break;
            }
            objArrP2[iY] = l((Object[]) obj2, i6, 0, g4.f30e, g4);
        }
        return objArrP2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        p000a.a.Y(i4, this.f2575k);
        return new h(this, i4);
    }

    public final void m(int i4, Object obj, Object[] objArr) {
        int iJ = J();
        Object[] objArrP = p(this.f2574j);
        if (iJ >= 32) {
            Object[] objArr2 = this.f2574j;
            Object obj2 = objArr2[31];
            k.y(i4 + 1, i4, 31, objArr2, objArrP);
            objArrP[i4] = obj;
            y(objArr, objArrP, s(obj2));
            return;
        }
        k.y(i4 + 1, i4, iJ, this.f2574j, objArrP);
        objArrP[i4] = obj;
        this.f2573i = objArr;
        this.f2574j = objArrP;
        this.f2575k++;
    }

    public final boolean n(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f2572h;
    }

    public final a o(int i4) {
        Object[] objArr = this.f2573i;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iG = G() >> 5;
        p000a.a.Y(i4, iG);
        int i5 = this.f2571g;
        return i5 == 0 ? new d(i4, objArr) : new j(objArr, i4, iG, i5 / 5);
    }

    public final Object[] p(Object[] objArr) {
        if (objArr == null) {
            return r();
        }
        if (n(objArr)) {
            return objArr;
        }
        Object[] objArrR = r();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        k.C(0, length, 6, objArr, objArrR);
        return objArrR;
    }

    public final Object[] q(Object[] objArr, int i4) {
        if (n(objArr)) {
            k.y(i4, 0, 32 - i4, objArr, objArr);
            return objArr;
        }
        Object[] objArrR = r();
        k.y(i4, 0, 32 - i4, objArr, objArrR);
        return objArrR;
    }

    public final Object[] r() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f2572h;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return D(new b(1, collection));
    }

    public final Object[] s(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f2572h;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        p000a.a.W(i4, a());
        if (G() > i4) {
            G g4 = new G(12, (Object) null);
            Object[] objArr = this.f2573i;
            l.b(objArr);
            this.f2573i = H(objArr, this.f2571g, i4, obj, g4);
            return g4.f30e;
        }
        Object[] objArrP = p(this.f2574j);
        if (objArrP != this.f2574j) {
            ((AbstractList) this).modCount++;
        }
        int i5 = i4 & 31;
        Object obj2 = objArrP[i5];
        objArrP[i5] = obj;
        this.f2574j = objArrP;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i4, int i5) {
        if (!(i5 >= 0)) {
            C0103d.X("shift should be positive");
            throw null;
        }
        if (i5 == 0) {
            return objArr;
        }
        int iY = p046m0.d.Y(i4, i5);
        Object obj = objArr[iY];
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object objT = t((Object[]) obj, i4, i5 - 5);
        if (iY < 31) {
            int i6 = iY + 1;
            if (objArr[i6] != null) {
                if (n(objArr)) {
                    Arrays.fill(objArr, i6, 32, (Object) null);
                }
                Object[] objArrR = r();
                k.y(0, 0, i6, objArr, objArrR);
                objArr = objArrR;
            }
        }
        if (objT == objArr[iY]) {
            return objArr;
        }
        Object[] objArrP = p(objArr);
        objArrP[iY] = objT;
        return objArrP;
    }

    public final Object[] u(Object[] objArr, int i4, int i5, G g4) {
        Object[] objArrU;
        int iY = p046m0.d.Y(i5 - 1, i4);
        if (i4 == 5) {
            g4.f30e = objArr[iY];
            objArrU = null;
        } else {
            Object obj = objArr[iY];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            objArrU = u((Object[]) obj, i4 - 5, i5, g4);
        }
        if (objArrU == null && iY == 0) {
            return null;
        }
        Object[] objArrP = p(objArr);
        objArrP[iY] = objArrU;
        return objArrP;
    }

    public final void v(Object[] objArr, int i4, int i5) {
        Object obj = null;
        if (i5 == 0) {
            this.f2573i = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f2574j = objArr;
            this.f2575k = i4;
            this.f2571g = i5;
            return;
        }
        G g4 = new G(12, obj);
        l.b(objArr);
        Object[] objArrU = u(objArr, i5, i4, g4);
        l.b(objArrU);
        Object obj2 = g4.f30e;
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        this.f2574j = (Object[]) obj2;
        this.f2575k = i4;
        if (objArrU[1] == null) {
            this.f2573i = (Object[]) objArrU[0];
            this.f2571g = i5 - 5;
        } else {
            this.f2573i = objArrU;
            this.f2571g = i5;
        }
    }

    public final Object[] w(Object[] objArr, int i4, int i5, Iterator it) {
        if (!it.hasNext()) {
            C0103d.X("invalid buffersIterator");
            throw null;
        }
        if (!(i5 >= 0)) {
            C0103d.X("negative shift");
            throw null;
        }
        if (i5 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrP = p(objArr);
        int iY = p046m0.d.Y(i4, i5);
        int i6 = i5 - 5;
        objArrP[iY] = w((Object[]) objArrP[iY], i4, i6, it);
        while (true) {
            iY++;
            if (iY >= 32 || !it.hasNext()) {
                break;
            }
            objArrP[iY] = w((Object[]) objArrP[iY], 0, i6, it);
        }
        return objArrP;
    }

    public final Object[] x(Object[] objArr, int i4, Object[][] objArr2) {
        E2.b bVarG = l.g(objArr2);
        int i5 = i4 >> 5;
        int i6 = this.f2571g;
        Object[] objArrW = i5 < (1 << i6) ? w(objArr, i4, i6, bVarG) : p(objArr);
        while (bVarG.hasNext()) {
            this.f2571g += 5;
            objArrW = s(objArrW);
            int i7 = this.f2571g;
            w(objArrW, 1 << i7, i7, bVarG);
        }
        return objArrW;
    }

    public final void y(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f2575k;
        int i5 = i4 >> 5;
        int i6 = this.f2571g;
        if (i5 > (1 << i6)) {
            this.f2573i = z(this.f2571g + 5, s(objArr), objArr2);
            this.f2574j = objArr3;
            this.f2571g += 5;
            this.f2575k++;
            return;
        }
        if (objArr == null) {
            this.f2573i = objArr2;
            this.f2574j = objArr3;
            this.f2575k = i4 + 1;
        } else {
            this.f2573i = z(i6, objArr, objArr2);
            this.f2574j = objArr3;
            this.f2575k++;
        }
    }

    public final Object[] z(int i4, Object[] objArr, Object[] objArr2) {
        int iY = p046m0.d.Y(a() - 1, i4);
        Object[] objArrP = p(objArr);
        if (i4 == 5) {
            objArrP[iY] = objArr2;
        } else {
            objArrP[iY] = z(i4 - 5, (Object[]) objArrP[iY], objArr2);
        }
        return objArrP;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iJ = J();
        if (iJ < 32) {
            Object[] objArrP = p(this.f2574j);
            objArrP[iJ] = obj;
            this.f2574j = objArrP;
            this.f2575k = a() + 1;
        } else {
            y(this.f2573i, this.f2574j, s(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iJ = J();
        Iterator it = collection.iterator();
        if (32 - iJ >= collection.size()) {
            Object[] objArrP = p(this.f2574j);
            i(objArrP, iJ, it);
            this.f2574j = objArrP;
            this.f2575k = collection.size() + this.f2575k;
        } else {
            int size = ((collection.size() + iJ) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrP2 = p(this.f2574j);
            i(objArrP2, iJ, it);
            objArr[0] = objArrP2;
            for (int i4 = 1; i4 < size; i4++) {
                Object[] objArrR = r();
                i(objArrR, 0, it);
                objArr[i4] = objArrR;
            }
            this.f2573i = x(this.f2573i, G(), objArr);
            Object[] objArrR2 = r();
            i(objArrR2, 0, it);
            this.f2574j = objArrR2;
            this.f2575k = collection.size() + this.f2575k;
        }
        return true;
    }
}
