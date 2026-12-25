package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0383b implements RandomAccess {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final W f6036g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f6037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6038f;

    static {
        W w3 = new W(new Object[0], 0);
        f6036g = w3;
        w3.f6054d = false;
    }

    public W(Object[] objArr, int i4) {
        this.f6037e = objArr;
        this.f6038f = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i4 = this.f6038f;
        Object[] objArr = this.f6037e;
        if (i4 == objArr.length) {
            this.f6037e = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f6037e;
        int i5 = this.f6038f;
        this.f6038f = i5 + 1;
        objArr2[i5] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0402v
    public final InterfaceC0402v b(int i4) {
        if (i4 >= this.f6038f) {
            return new W(Arrays.copyOf(this.f6037e, i4), this.f6038f);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i4) {
        if (i4 < 0 || i4 >= this.f6038f) {
            StringBuilder sbP = B.j.p("Index:", ", Size:", i4);
            sbP.append(this.f6038f);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        g(i4);
        return this.f6037e[i4];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        g(i4);
        Object[] objArr = this.f6037e;
        Object obj = objArr[i4];
        int i5 = this.f6038f;
        if (i4 < i5 - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (i5 - i4) - 1);
        }
        this.f6038f--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        g(i4);
        Object[] objArr = this.f6037e;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6038f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        a();
        if (i4 >= 0 && i4 <= (i5 = this.f6038f)) {
            Object[] objArr = this.f6037e;
            if (i5 < objArr.length) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i5 - i4);
            } else {
                Object[] objArr2 = new Object[((i5 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(this.f6037e, i4, objArr2, i4 + 1, this.f6038f - i4);
                this.f6037e = objArr2;
            }
            this.f6037e[i4] = obj;
            this.f6038f++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbP = B.j.p("Index:", ", Size:", i4);
        sbP.append(this.f6038f);
        throw new IndexOutOfBoundsException(sbP.toString());
    }
}
