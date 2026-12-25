package p067r2;

import E2.l;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p013d1.L;
import p016e1.f;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f10565g = new Object[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f10567e = f10565g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10568f;

    @Override // p067r2.f
    public final int a() {
        return this.f10568f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int length;
        int i5 = this.f10568f;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        if (i4 == i5) {
            addLast(obj);
            return;
        }
        if (i4 == 0) {
            addFirst(obj);
            return;
        }
        n();
        i(this.f10568f + 1);
        int iM = m(this.f10566d + i4);
        int i6 = this.f10568f;
        if (i4 < ((i6 + 1) >> 1)) {
            if (iM == 0) {
                Object[] objArr = this.f10567e;
                l.e("<this>", objArr);
                iM = objArr.length;
            }
            int i7 = iM - 1;
            int i8 = this.f10566d;
            if (i8 == 0) {
                Object[] objArr2 = this.f10567e;
                l.e("<this>", objArr2);
                length = objArr2.length - 1;
            } else {
                length = i8 - 1;
            }
            int i9 = this.f10566d;
            if (i7 >= i9) {
                Object[] objArr3 = this.f10567e;
                objArr3[length] = objArr3[i9];
                k.y(i9, i9 + 1, i7 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f10567e;
                k.y(i9 - 1, i9, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f10567e;
                objArr5[objArr5.length - 1] = objArr5[0];
                k.y(0, 1, i7 + 1, objArr5, objArr5);
            }
            this.f10567e[i7] = obj;
            this.f10566d = length;
        } else {
            int iM2 = m(i6 + this.f10566d);
            if (iM < iM2) {
                Object[] objArr6 = this.f10567e;
                k.y(iM + 1, iM, iM2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f10567e;
                k.y(1, 0, iM2, objArr7, objArr7);
                Object[] objArr8 = this.f10567e;
                objArr8[0] = objArr8[objArr8.length - 1];
                k.y(iM + 1, iM, objArr8.length - 1, objArr8, objArr8);
            }
            this.f10567e[iM] = obj;
        }
        this.f10568f++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        l.e("elements", collection);
        int i5 = this.f10568f;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i4 == this.f10568f) {
            return addAll(collection);
        }
        n();
        i(collection.size() + this.f10568f);
        int iM = m(this.f10568f + this.f10566d);
        int iM2 = m(this.f10566d + i4);
        int size = collection.size();
        if (i4 < ((this.f10568f + 1) >> 1)) {
            int i6 = this.f10566d;
            int length = i6 - size;
            if (iM2 < i6) {
                Object[] objArr = this.f10567e;
                k.y(length, i6, objArr.length, objArr, objArr);
                if (size >= iM2) {
                    Object[] objArr2 = this.f10567e;
                    k.y(objArr2.length - size, 0, iM2, objArr2, objArr2);
                } else {
                    Object[] objArr3 = this.f10567e;
                    k.y(objArr3.length - size, 0, size, objArr3, objArr3);
                    Object[] objArr4 = this.f10567e;
                    k.y(0, size, iM2, objArr4, objArr4);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f10567e;
                k.y(length, i6, iM2, objArr5, objArr5);
            } else {
                Object[] objArr6 = this.f10567e;
                length += objArr6.length;
                int i7 = iM2 - i6;
                int length2 = objArr6.length - length;
                if (length2 >= i7) {
                    k.y(length, i6, iM2, objArr6, objArr6);
                } else {
                    k.y(length, i6, i6 + length2, objArr6, objArr6);
                    Object[] objArr7 = this.f10567e;
                    k.y(0, this.f10566d + length2, iM2, objArr7, objArr7);
                }
            }
            this.f10566d = length;
            h(k(iM2 - size), collection);
        } else {
            int i8 = iM2 + size;
            if (iM2 < iM) {
                int i9 = size + iM;
                Object[] objArr8 = this.f10567e;
                if (i9 <= objArr8.length) {
                    k.y(i8, iM2, iM, objArr8, objArr8);
                } else if (i8 >= objArr8.length) {
                    k.y(i8 - objArr8.length, iM2, iM, objArr8, objArr8);
                } else {
                    int length3 = iM - (i9 - objArr8.length);
                    k.y(0, length3, iM, objArr8, objArr8);
                    Object[] objArr9 = this.f10567e;
                    k.y(i8, iM2, length3, objArr9, objArr9);
                }
            } else {
                Object[] objArr10 = this.f10567e;
                k.y(size, 0, iM, objArr10, objArr10);
                Object[] objArr11 = this.f10567e;
                if (i8 >= objArr11.length) {
                    k.y(i8 - objArr11.length, iM2, objArr11.length, objArr11, objArr11);
                } else {
                    k.y(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                    Object[] objArr12 = this.f10567e;
                    k.y(i8, iM2, objArr12.length - size, objArr12, objArr12);
                }
            }
            h(iM2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        n();
        i(this.f10568f + 1);
        int length = this.f10566d;
        if (length == 0) {
            Object[] objArr = this.f10567e;
            l.e("<this>", objArr);
            length = objArr.length;
        }
        int i4 = length - 1;
        this.f10566d = i4;
        this.f10567e[i4] = obj;
        this.f10568f++;
    }

    public final void addLast(Object obj) {
        n();
        i(a() + 1);
        this.f10567e[m(a() + this.f10566d)] = obj;
        this.f10568f = a() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            n();
            l(this.f10566d, m(a() + this.f10566d));
        }
        this.f10566d = 0;
        this.f10568f = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f10567e[this.f10566d];
    }

    @Override // p067r2.f
    public final Object g(int i4) {
        int i5 = this.f10568f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        if (i4 == m.t(this)) {
            return removeLast();
        }
        if (i4 == 0) {
            return removeFirst();
        }
        n();
        int iM = m(this.f10566d + i4);
        Object[] objArr = this.f10567e;
        Object obj = objArr[iM];
        if (i4 < (this.f10568f >> 1)) {
            int i6 = this.f10566d;
            if (iM >= i6) {
                k.y(i6 + 1, i6, iM, objArr, objArr);
            } else {
                k.y(1, 0, iM, objArr, objArr);
                Object[] objArr2 = this.f10567e;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i7 = this.f10566d;
                k.y(i7 + 1, i7, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f10567e;
            int i8 = this.f10566d;
            objArr3[i8] = null;
            this.f10566d = j(i8);
        } else {
            int iM2 = m(m.t(this) + this.f10566d);
            if (iM <= iM2) {
                Object[] objArr4 = this.f10567e;
                k.y(iM, iM + 1, iM2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f10567e;
                k.y(iM, iM + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f10567e;
                objArr6[objArr6.length - 1] = objArr6[0];
                k.y(0, 1, iM2 + 1, objArr6, objArr6);
            }
            this.f10567e[iM2] = null;
        }
        this.f10568f--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(a.d(i4, iA, "index: ", ", size: "));
        }
        return this.f10567e[m(this.f10566d + i4)];
    }

    public final void h(int i4, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f10567e.length;
        while (i4 < length && it.hasNext()) {
            this.f10567e[i4] = it.next();
            i4++;
        }
        int i5 = this.f10566d;
        for (int i6 = 0; i6 < i5 && it.hasNext(); i6++) {
            this.f10567e[i6] = it.next();
        }
        this.f10568f = collection.size() + a();
    }

    public final void i(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f10567e;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == f10565g) {
            if (i4 < 10) {
                i4 = 10;
            }
            this.f10567e = new Object[i4];
            return;
        }
        int length = objArr.length;
        int i5 = length + (length >> 1);
        if (i5 - i4 < 0) {
            i5 = i4;
        }
        if (i5 - 2147483639 > 0) {
            i5 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i5];
        k.y(0, this.f10566d, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f10567e;
        int length2 = objArr3.length;
        int i6 = this.f10566d;
        k.y(length2 - i6, 0, i6, objArr3, objArr2);
        this.f10566d = 0;
        this.f10567e = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i4;
        int iM = m(a() + this.f10566d);
        int length = this.f10566d;
        if (length < iM) {
            while (length < iM) {
                if (l.a(obj, this.f10567e[length])) {
                    i4 = this.f10566d;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM) {
            return -1;
        }
        int length2 = this.f10567e.length;
        while (length < length2) {
            if (l.a(obj, this.f10567e[length])) {
                i4 = this.f10566d;
            } else {
                length++;
            }
        }
        for (int i5 = 0; i5 < iM; i5++) {
            if (l.a(obj, this.f10567e[i5])) {
                length = i5 + this.f10567e.length;
                i4 = this.f10566d;
            }
        }
        return -1;
        return length - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final int j(int i4) {
        Object[] objArr = this.f10567e;
        l.e("<this>", objArr);
        if (i4 == objArr.length - 1) {
            return 0;
        }
        return i4 + 1;
    }

    public final int k(int i4) {
        return i4 < 0 ? i4 + this.f10567e.length : i4;
    }

    public final void l(int i4, int i5) {
        if (i4 < i5) {
            k.F(this.f10567e, i4, i5);
            return;
        }
        Object[] objArr = this.f10567e;
        k.F(objArr, i4, objArr.length);
        k.F(this.f10567e, 0, i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i4;
        int iM = m(this.f10568f + this.f10566d);
        int i5 = this.f10566d;
        if (i5 < iM) {
            length = iM - 1;
            if (i5 <= length) {
                while (!l.a(obj, this.f10567e[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i4 = this.f10566d;
                return length - i4;
            }
            return -1;
        }
        if (i5 > iM) {
            for (int i6 = iM - 1; -1 < i6; i6--) {
                if (l.a(obj, this.f10567e[i6])) {
                    length = i6 + this.f10567e.length;
                    i4 = this.f10566d;
                    return length - i4;
                }
            }
            Object[] objArr = this.f10567e;
            l.e("<this>", objArr);
            length = objArr.length - 1;
            int i7 = this.f10566d;
            if (i7 <= length) {
                while (!l.a(obj, this.f10567e[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i4 = this.f10566d;
                return length - i4;
            }
        }
        return -1;
    }

    public final int m(int i4) {
        Object[] objArr = this.f10567e;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    public final void n() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        g(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM;
        l.e("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f10567e.length != 0) {
            int iM2 = m(this.f10568f + this.f10566d);
            int i4 = this.f10566d;
            if (i4 < iM2) {
                iM = i4;
                while (i4 < iM2) {
                    Object obj = this.f10567e[i4];
                    if (collection.contains(obj)) {
                        z3 = true;
                    } else {
                        this.f10567e[iM] = obj;
                        iM++;
                    }
                    i4++;
                }
                k.F(this.f10567e, iM, iM2);
            } else {
                int length = this.f10567e.length;
                boolean z4 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f10567e;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        z4 = true;
                    } else {
                        this.f10567e[i5] = obj2;
                        i5++;
                    }
                    i4++;
                }
                iM = m(i5);
                for (int i6 = 0; i6 < iM2; i6++) {
                    Object[] objArr2 = this.f10567e;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        z4 = true;
                    } else {
                        this.f10567e[iM] = obj3;
                        iM = j(iM);
                    }
                }
                z3 = z4;
            }
            if (z3) {
                n();
                this.f10568f = k(iM - this.f10566d);
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        n();
        Object[] objArr = this.f10567e;
        int i4 = this.f10566d;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f10566d = j(i4);
        this.f10568f = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        n();
        int iM = m(m.t(this) + this.f10566d);
        Object[] objArr = this.f10567e;
        Object obj = objArr[iM];
        objArr[iM] = null;
        this.f10568f = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        L.g(i4, i5, this.f10568f);
        int i6 = i5 - i4;
        if (i6 == 0) {
            return;
        }
        if (i6 == this.f10568f) {
            clear();
            return;
        }
        if (i6 == 1) {
            g(i4);
            return;
        }
        n();
        if (i4 < this.f10568f - i5) {
            int iM = m((i4 - 1) + this.f10566d);
            int iM2 = m((i5 - 1) + this.f10566d);
            while (i4 > 0) {
                int i7 = iM + 1;
                int iMin = Math.min(i4, Math.min(i7, iM2 + 1));
                Object[] objArr = this.f10567e;
                int i8 = iM2 - iMin;
                int i9 = iM - iMin;
                k.y(i8 + 1, i9 + 1, i7, objArr, objArr);
                iM = k(i9);
                iM2 = k(i8);
                i4 -= iMin;
            }
            int iM3 = m(this.f10566d + i6);
            l(this.f10566d, iM3);
            this.f10566d = iM3;
        } else {
            int iM4 = m(this.f10566d + i5);
            int iM5 = m(this.f10566d + i4);
            int i10 = this.f10568f;
            while (true) {
                i10 -= i5;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f10567e;
                i5 = Math.min(i10, Math.min(objArr2.length - iM4, objArr2.length - iM5));
                Object[] objArr3 = this.f10567e;
                int i11 = iM4 + i5;
                k.y(iM5, iM4, i11, objArr3, objArr3);
                iM4 = m(i11);
                iM5 = m(iM5 + i5);
            }
            int iM6 = m(this.f10568f + this.f10566d);
            l(k(iM6 - i6), iM6);
        }
        this.f10568f -= i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM;
        l.e("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f10567e.length != 0) {
            int iM2 = m(this.f10568f + this.f10566d);
            int i4 = this.f10566d;
            if (i4 < iM2) {
                iM = i4;
                while (i4 < iM2) {
                    Object obj = this.f10567e[i4];
                    if (collection.contains(obj)) {
                        this.f10567e[iM] = obj;
                        iM++;
                    } else {
                        z3 = true;
                    }
                    i4++;
                }
                k.F(this.f10567e, iM, iM2);
            } else {
                int length = this.f10567e.length;
                boolean z4 = false;
                int i5 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f10567e;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (collection.contains(obj2)) {
                        this.f10567e[i5] = obj2;
                        i5++;
                    } else {
                        z4 = true;
                    }
                    i4++;
                }
                iM = m(i5);
                for (int i6 = 0; i6 < iM2; i6++) {
                    Object[] objArr2 = this.f10567e;
                    Object obj3 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj3)) {
                        this.f10567e[iM] = obj3;
                        iM = j(iM);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                n();
                this.f10568f = k(iM - this.f10566d);
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(a.d(i4, iA, "index: ", ", size: "));
        }
        int iM = m(this.f10566d + i4);
        Object[] objArr = this.f10567e;
        Object obj2 = objArr[iM];
        objArr[iM] = obj;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        int length = objArr.length;
        int i4 = this.f10568f;
        if (length < i4) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i4);
            l.c("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>", objNewInstance);
            objArr = (Object[]) objNewInstance;
        }
        int iM = m(this.f10568f + this.f10566d);
        int i5 = this.f10566d;
        if (i5 < iM) {
            k.C(i5, iM, 2, this.f10567e, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f10567e;
            k.y(0, this.f10566d, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f10567e;
            k.y(objArr3.length - this.f10566d, 0, iM, objArr3, objArr);
        }
        f.q(objArr, this.f10568f);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        l.e("elements", collection);
        if (collection.isEmpty()) {
            return false;
        }
        n();
        i(collection.size() + a());
        h(m(a() + this.f10566d), collection);
        return true;
    }
}
