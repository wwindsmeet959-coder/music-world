package p041l;

import E2.l;
import F2.b;
import F2.e;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p045m.a;
import p067r2.k;

/* JADX INFO: renamed from: l.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0631f implements Collection, Set, b, e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8744d = a.f8926a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f8745e = a.f8928c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8746f;

    public C0631f(int i4) {
        if (i4 > 0) {
            o.a(this, i4);
        }
    }

    public final Object a(int i4) {
        int i5 = this.f8746f;
        Object[] objArr = this.f8745e;
        Object obj = objArr[i4];
        if (i5 <= 1) {
            clear();
        } else {
            int i6 = i5 - 1;
            int[] iArr = this.f8744d;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                if (i4 < i6) {
                    int i7 = i4 + 1;
                    k.x(i4, i7, i5, iArr, iArr);
                    Object[] objArr2 = this.f8745e;
                    k.y(i4, i7, i5, objArr2, objArr2);
                }
                this.f8745e[i6] = null;
            } else {
                o.a(this, i5 > 8 ? i5 + (i5 >> 1) : 8);
                if (i4 > 0) {
                    k.B(0, i4, 6, iArr, this.f8744d);
                    k.C(0, i4, 6, objArr, this.f8745e);
                }
                if (i4 < i6) {
                    int i8 = i4 + 1;
                    k.x(i4, i8, i5, iArr, this.f8744d);
                    k.y(i4, i8, i5, objArr, this.f8745e);
                }
            }
            if (i5 != this.f8746f) {
                throw new ConcurrentModificationException();
            }
            this.f8746f = i6;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i4;
        int iB;
        int i5 = this.f8746f;
        if (obj == null) {
            iB = o.b(this, null, 0);
            i4 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i4 = iHashCode;
            iB = o.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i6 = ~iB;
        int[] iArr = this.f8744d;
        if (i5 >= iArr.length) {
            int i7 = 8;
            if (i5 >= 8) {
                i7 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f8745e;
            o.a(this, i7);
            if (i5 != this.f8746f) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f8744d;
            if (iArr2.length != 0) {
                k.B(0, iArr.length, 6, iArr, iArr2);
                k.C(0, objArr.length, 6, objArr, this.f8745e);
            }
        }
        if (i6 < i5) {
            int[] iArr3 = this.f8744d;
            int i8 = i6 + 1;
            k.x(i8, i6, i5, iArr3, iArr3);
            Object[] objArr2 = this.f8745e;
            k.y(i8, i6, i5, objArr2, objArr2);
        }
        int i9 = this.f8746f;
        if (i5 == i9) {
            int[] iArr4 = this.f8744d;
            if (i6 < iArr4.length) {
                iArr4[i6] = i4;
                this.f8745e[i6] = obj;
                this.f8746f = i9 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        l.e("elements", collection);
        int size = collection.size() + this.f8746f;
        int i4 = this.f8746f;
        int[] iArr = this.f8744d;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f8745e;
            o.a(this, size);
            int i5 = this.f8746f;
            if (i5 > 0) {
                k.B(0, i5, 6, iArr, this.f8744d);
                k.C(0, this.f8746f, 6, objArr, this.f8745e);
            }
        }
        if (this.f8746f != i4) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f8746f != 0) {
            this.f8744d = a.f8926a;
            this.f8745e = a.f8928c;
            this.f8746f = 0;
        }
        if (this.f8746f != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? o.b(this, null, 0) : o.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        l.e("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f8746f == ((Set) obj).size()) {
            try {
                int i4 = this.f8746f;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (((Set) obj).contains(this.f8745e[i5])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f8744d;
        int i4 = this.f8746f;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f8746f <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0626a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? o.b(this, null, 0) : o.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        a(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        l.e("elements", collection);
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        l.e("elements", collection);
        boolean z3 = false;
        for (int i4 = this.f8746f - 1; -1 < i4; i4--) {
            if (!p067r2.l.D(collection, this.f8745e[i4])) {
                a(i4);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f8746f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return k.E(this.f8745e, 0, this.f8746f);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8746f * 14);
        sb.append('{');
        int i4 = this.f8746f;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            Object obj = this.f8745e[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        int i4 = this.f8746f;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        } else if (objArr.length > i4) {
            objArr[i4] = null;
        }
        k.y(0, 0, this.f8746f, this.f8745e, objArr);
        return objArr;
    }
}
