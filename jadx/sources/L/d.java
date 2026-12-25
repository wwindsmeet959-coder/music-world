package L;

import E2.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p067r2.k;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class d implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f2476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2478f = 0;

    public d(Object[] objArr) {
        this.f2476d = objArr;
    }

    public final void a(int i4, Object obj) {
        j(this.f2478f + 1);
        Object[] objArr = this.f2476d;
        int i5 = this.f2478f;
        if (i4 != i5) {
            k.y(i4 + 1, i4, i5, objArr, objArr);
        }
        objArr[i4] = obj;
        this.f2478f++;
    }

    public final void c(Object obj) {
        j(this.f2478f + 1);
        Object[] objArr = this.f2476d;
        int i4 = this.f2478f;
        objArr[i4] = obj;
        this.f2478f = i4 + 1;
    }

    public final void d(int i4, d dVar) {
        if (dVar.l()) {
            return;
        }
        j(this.f2478f + dVar.f2478f);
        Object[] objArr = this.f2476d;
        int i5 = this.f2478f;
        if (i4 != i5) {
            k.y(dVar.f2478f + i4, i4, i5, objArr, objArr);
        }
        k.y(i4, 0, dVar.f2478f, dVar.f2476d, objArr);
        this.f2478f += dVar.f2478f;
    }

    public final void e(int i4, List list) {
        if (list.isEmpty()) {
            return;
        }
        j(list.size() + this.f2478f);
        Object[] objArr = this.f2476d;
        if (i4 != this.f2478f) {
            k.y(list.size() + i4, i4, this.f2478f, objArr, objArr);
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i4 + i5] = list.get(i5);
        }
        this.f2478f = list.size() + this.f2478f;
    }

    public final boolean f(int i4, Collection collection) {
        int i5 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + this.f2478f);
        Object[] objArr = this.f2476d;
        if (i4 != this.f2478f) {
            k.y(collection.size() + i4, i4, this.f2478f, objArr, objArr);
        }
        for (Object obj : collection) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                m.x();
                throw null;
            }
            objArr[i5 + i4] = obj;
            i5 = i6;
        }
        this.f2478f = collection.size() + this.f2478f;
        return true;
    }

    public final List g() {
        a aVar = this.f2477e;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f2477e = aVar2;
        return aVar2;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0006 */
    public final void h() {
        Object[] objArr = this.f2476d;
        int i4 = this.f2478f;
        while (true) {
            i4--;
            if (-1 >= i4) {
                this.f2478f = 0;
                return;
            }
            objArr[i4] = null;
        }
    }

    public final boolean i(Object obj) {
        int i4 = this.f2478f - 1;
        if (i4 >= 0) {
            for (int i5 = 0; !l.a(this.f2476d[i5], obj); i5++) {
                if (i5 != i4) {
                }
            }
            return true;
        }
        return false;
    }

    public final void j(int i4) {
        Object[] objArr = this.f2476d;
        if (objArr.length < i4) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i4, objArr.length * 2));
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f2476d = objArrCopyOf;
        }
    }

    public final int k(Object obj) {
        int i4 = this.f2478f;
        if (i4 <= 0) {
            return -1;
        }
        Object[] objArr = this.f2476d;
        int i5 = 0;
        while (!l.a(obj, objArr[i5])) {
            i5++;
            if (i5 >= i4) {
                return -1;
            }
        }
        return i5;
    }

    public final boolean l() {
        return this.f2478f == 0;
    }

    public final boolean m() {
        return this.f2478f != 0;
    }

    public final boolean n(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return false;
        }
        o(iK);
        return true;
    }

    public final Object o(int i4) {
        Object[] objArr = this.f2476d;
        Object obj = objArr[i4];
        int i5 = this.f2478f;
        if (i4 != i5 - 1) {
            k.y(i4, i4 + 1, i5, objArr, objArr);
        }
        int i6 = this.f2478f - 1;
        this.f2478f = i6;
        objArr[i6] = null;
        return obj;
    }

    public final void p(int i4, int i5) {
        if (i5 > i4) {
            int i6 = this.f2478f;
            if (i5 < i6) {
                Object[] objArr = this.f2476d;
                k.y(i4, i5, i6, objArr, objArr);
            }
            int i7 = this.f2478f;
            int i8 = i7 - (i5 - i4);
            int i9 = i7 - 1;
            if (i8 <= i9) {
                int i10 = i8;
                while (true) {
                    this.f2476d[i10] = null;
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f2478f = i8;
        }
    }

    public final void q(Comparator comparator) {
        Arrays.sort(this.f2476d, 0, this.f2478f, comparator);
    }
}
