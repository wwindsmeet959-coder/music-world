package N;

import A.G;
import E2.l;
import J.C0103d;
import java.util.Arrays;
import java.util.ListIterator;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f2564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object[] f2565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2567g;

    public e(Object[] objArr, Object[] objArr2, int i4, int i5) {
        this.f2564d = objArr;
        this.f2565e = objArr2;
        this.f2566f = i4;
        this.f2567g = i5;
        if (a() > 32) {
            int length = objArr2.length;
            return;
        }
        C0103d.X("Trie-based persistent vector should have at least 33 elements, got " + a());
        throw null;
    }

    public static Object[] n(Object[] objArr, int i4, int i5, Object obj, G g4) {
        Object[] objArrCopyOf;
        int iY = p046m0.d.Y(i5, i4);
        if (i4 == 0) {
            if (iY == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                l.d("copyOf(this, newSize)", objArrCopyOf);
            }
            k.y(iY + 1, iY, 31, objArr, objArrCopyOf);
            g4.f30e = objArr[31];
            objArrCopyOf[iY] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf2);
        int i6 = i4 - 5;
        Object obj2 = objArr[iY];
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        objArrCopyOf2[iY] = n((Object[]) obj2, i6, i5, obj, g4);
        while (true) {
            iY++;
            if (iY >= 32 || objArrCopyOf2[iY] == null) {
                break;
            }
            Object obj3 = objArr[iY];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
            objArrCopyOf2[iY] = n((Object[]) obj3, i6, 0, g4.f30e, g4);
        }
        return objArrCopyOf2;
    }

    public static Object[] p(Object[] objArr, int i4, int i5, G g4) {
        Object[] objArrP;
        int iY = p046m0.d.Y(i5, i4);
        if (i4 == 5) {
            g4.f30e = objArr[iY];
            objArrP = null;
        } else {
            Object obj = objArr[iY];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            objArrP = p((Object[]) obj, i4 - 5, i5, g4);
        }
        if (objArrP == null && iY == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        objArrCopyOf[iY] = objArrP;
        return objArrCopyOf;
    }

    public static Object[] v(Object[] objArr, int i4, int i5, Object obj) {
        int iY = p046m0.d.Y(i5, i4);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        if (i4 == 0) {
            objArrCopyOf[iY] = obj;
        } else {
            Object obj2 = objArrCopyOf[iY];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
            objArrCopyOf[iY] = v((Object[]) obj2, i4 - 5, i5, obj);
        }
        return objArrCopyOf;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f2566f;
    }

    @Override // N.c
    public final c g(int i4, Object obj) {
        int i5 = this.f2566f;
        p000a.a.Y(i4, i5);
        if (i4 == i5) {
            return h(obj);
        }
        int iU = u();
        Object[] objArr = this.f2564d;
        if (i4 >= iU) {
            return o(i4 - iU, obj, objArr);
        }
        G g4 = new G(12, (Object) null);
        return o(0, g4.f30e, n(objArr, this.f2567g, i4, obj, g4));
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        p000a.a.W(i4, a());
        if (u() <= i4) {
            objArr = this.f2565e;
        } else {
            objArr = this.f2564d;
            for (int i5 = this.f2567g; i5 > 0; i5 -= 5) {
                Object obj = objArr[p046m0.d.Y(i4, i5)];
                l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    @Override // N.c
    public final c h(Object obj) {
        int iU = u();
        int i4 = this.f2566f;
        int i5 = i4 - iU;
        Object[] objArr = this.f2564d;
        Object[] objArr2 = this.f2565e;
        if (i5 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return q(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        objArrCopyOf[i5] = obj;
        return new e(objArr, objArrCopyOf, i4 + 1, this.f2567g);
    }

    @Override // N.c
    public final f j() {
        return new f(this, this.f2564d, this.f2565e, this.f2567g);
    }

    @Override // N.c
    public final c k(b bVar) {
        f fVar = new f(this, this.f2564d, this.f2565e, this.f2567g);
        fVar.D(bVar);
        return fVar.h();
    }

    @Override // N.c
    public final c l(int i4) {
        p000a.a.W(i4, this.f2566f);
        int iU = u();
        Object[] objArr = this.f2564d;
        int i5 = this.f2567g;
        if (i4 >= iU) {
            return t(objArr, iU, i5, i4 - iU);
        }
        return t(s(objArr, i5, i4, new G(12, this.f2565e[0])), iU, i5, 0);
    }

    @Override // p067r2.d, java.util.List
    public final ListIterator listIterator(int i4) {
        p000a.a.Y(i4, this.f2566f);
        return new g(i4, this.f2566f, (this.f2567g / 5) + 1, this.f2564d, this.f2565e);
    }

    @Override // N.c
    public final c m(int i4, Object obj) {
        int i5 = this.f2566f;
        p000a.a.W(i4, i5);
        int iU = u();
        Object[] objArr = this.f2564d;
        Object[] objArr2 = this.f2565e;
        int i6 = this.f2567g;
        if (iU > i4) {
            return new e(v(objArr, i6, i4, obj), objArr2, i5, i6);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        objArrCopyOf[i4 & 31] = obj;
        return new e(objArr, objArrCopyOf, i5, i6);
    }

    public final e o(int i4, Object obj, Object[] objArr) {
        int iU = u();
        int i5 = this.f2566f;
        int i6 = i5 - iU;
        Object[] objArr2 = this.f2565e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf);
        if (i6 < 32) {
            k.y(i4 + 1, i4, i6, objArr2, objArrCopyOf);
            objArrCopyOf[i4] = obj;
            return new e(objArr, objArrCopyOf, i5 + 1, this.f2567g);
        }
        Object obj2 = objArr2[31];
        k.y(i4 + 1, i4, i6 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return q(objArr, objArrCopyOf, objArr3);
    }

    public final e q(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f2566f;
        int i5 = i4 >> 5;
        int i6 = this.f2567g;
        if (i5 <= (1 << i6)) {
            return new e(r(i6, objArr, objArr2), objArr3, i4 + 1, i6);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i7 = i6 + 5;
        return new e(r(i7, objArr4, objArr2), objArr3, i4 + 1, i7);
    }

    public final Object[] r(int i4, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iY = p046m0.d.Y(a() - 1, i4);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            l.d("copyOf(this, newSize)", objArrCopyOf);
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i4 == 5) {
            objArrCopyOf[iY] = objArr2;
        } else {
            objArrCopyOf[iY] = r(i4 - 5, (Object[]) objArrCopyOf[iY], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] s(Object[] objArr, int i4, int i5, G g4) {
        Object[] objArrCopyOf;
        int iY = p046m0.d.Y(i5, i4);
        if (i4 == 0) {
            if (iY == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                l.d("copyOf(this, newSize)", objArrCopyOf);
            }
            k.y(iY, iY + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = g4.f30e;
            g4.f30e = objArr[iY];
            return objArrCopyOf;
        }
        int iY2 = objArr[31] == null ? p046m0.d.Y(u() - 1, i4) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        l.d("copyOf(this, newSize)", objArrCopyOf2);
        int i6 = i4 - 5;
        int i7 = iY + 1;
        if (i7 <= iY2) {
            while (true) {
                Object obj = objArrCopyOf2[iY2];
                l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
                objArrCopyOf2[iY2] = s((Object[]) obj, i6, 0, g4);
                if (iY2 == i7) {
                    break;
                }
                iY2--;
            }
        }
        Object obj2 = objArrCopyOf2[iY];
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        objArrCopyOf2[iY] = s((Object[]) obj2, i6, i5, g4);
        return objArrCopyOf2;
    }

    public final c t(Object[] objArr, int i4, int i5, int i6) {
        e eVar;
        int i7 = this.f2566f - i4;
        Object obj = null;
        if (i7 != 1) {
            Object[] objArr2 = this.f2565e;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            int i8 = i7 - 1;
            if (i6 < i8) {
                k.y(i6, i6 + 1, i7, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i8] = null;
            return new e(objArr, objArrCopyOf, (i4 + i7) - 1, i5);
        }
        if (i5 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                l.d("copyOf(this, newSize)", objArr);
            }
            return new i(objArr);
        }
        G g4 = new G(12, obj);
        Object[] objArrP = p(objArr, i5, i4 - 1, g4);
        l.b(objArrP);
        Object obj2 = g4.f30e;
        l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        Object[] objArr3 = (Object[]) obj2;
        if (objArrP[1] == null) {
            Object obj3 = objArrP[0];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
            eVar = new e((Object[]) obj3, objArr3, i4, i5 - 5);
        } else {
            eVar = new e(objArrP, objArr3, i4, i5);
        }
        return eVar;
    }

    public final int u() {
        return (this.f2566f - 1) & (-32);
    }
}
