package p067r2;

import B.j;
import E2.l;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import p016e1.f;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class z extends d implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f10580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10583g;

    public z(Object[] objArr, int i4) {
        this.f10580d = objArr;
        if (i4 < 0) {
            throw new IllegalArgumentException(j.g(i4, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i4 <= objArr.length) {
            this.f10581e = objArr.length;
            this.f10583g = i4;
        } else {
            StringBuilder sbP = j.p("ring buffer filled size: ", " cannot be larger than the buffer size: ", i4);
            sbP.append(objArr.length);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f10583g;
    }

    public final void g(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(j.g(i4, "n shouldn't be negative but it is ").toString());
        }
        if (i4 > this.f10583g) {
            StringBuilder sbP = j.p("n shouldn't be greater than the buffer size: n = ", ", size = ", i4);
            sbP.append(this.f10583g);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        if (i4 > 0) {
            int i5 = this.f10582f;
            int i6 = this.f10581e;
            int i7 = (i5 + i4) % i6;
            Object[] objArr = this.f10580d;
            if (i5 > i7) {
                k.F(objArr, i5, i6);
                k.F(objArr, 0, i7);
            } else {
                k.F(objArr, i5, i7);
            }
            this.f10582f = i7;
            this.f10583g -= i4;
        }
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(a.d(i4, iA, "index: ", ", size: "));
        }
        return this.f10580d[(this.f10582f + i4) % this.f10581e];
    }

    @Override // p067r2.d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new y(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // p067r2.AbstractC0750a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        l.e("array", objArr);
        int length = objArr.length;
        int i4 = this.f10583g;
        if (length < i4) {
            objArr = Arrays.copyOf(objArr, i4);
            l.d("copyOf(...)", objArr);
        }
        int i5 = this.f10583g;
        int i6 = this.f10582f;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            objArr2 = this.f10580d;
            if (i8 >= i5 || i6 >= this.f10581e) {
                break;
            }
            objArr[i8] = objArr2[i6];
            i8++;
            i6++;
        }
        while (i8 < i5) {
            objArr[i8] = objArr2[i7];
            i8++;
            i7++;
        }
        f.q(objArr, i5);
        return objArr;
    }
}
