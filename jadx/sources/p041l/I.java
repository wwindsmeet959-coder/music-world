package p041l;

import E2.l;
import java.util.Arrays;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int[] f8724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object[] f8725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ int f8726f;

    public I(int i4) {
        int i5;
        int i6 = 4;
        while (true) {
            i5 = 40;
            if (i6 >= 32) {
                break;
            }
            int i7 = (1 << i6) - 12;
            if (40 <= i7) {
                i5 = i7;
                break;
            }
            i6++;
        }
        int i8 = i5 / 4;
        this.f8724d = new int[i8];
        this.f8725e = new Object[i8];
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final I clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        l.c("null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>", objClone);
        I i4 = (I) objClone;
        i4.f8724d = (int[]) this.f8724d.clone();
        i4.f8725e = (Object[]) this.f8725e.clone();
        return i4;
    }

    public final Object b(int i4) {
        Object obj;
        int iA = a.a(this.f8726f, i4, this.f8724d);
        if (iA < 0 || (obj = this.f8725e[iA]) == o.f8763c) {
            return null;
        }
        return obj;
    }

    public final void c(int i4, Object obj) {
        int iA = a.a(this.f8726f, i4, this.f8724d);
        if (iA >= 0) {
            this.f8725e[iA] = obj;
            return;
        }
        int i5 = ~iA;
        int i6 = this.f8726f;
        if (i5 < i6) {
            Object[] objArr = this.f8725e;
            if (objArr[i5] == o.f8763c) {
                this.f8724d[i5] = i4;
                objArr[i5] = obj;
                return;
            }
        }
        if (i6 >= this.f8724d.length) {
            int i7 = (i6 + 1) * 4;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f8724d, i10);
            l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f8724d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8725e, i10);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f8725e = objArrCopyOf;
        }
        int i11 = this.f8726f;
        if (i11 - i5 != 0) {
            int[] iArr = this.f8724d;
            int i12 = i5 + 1;
            k.x(i12, i5, i11, iArr, iArr);
            Object[] objArr2 = this.f8725e;
            k.y(i12, i5, this.f8726f, objArr2, objArr2);
        }
        this.f8724d[i5] = i4;
        this.f8725e[i5] = obj;
        this.f8726f++;
    }

    public final String toString() {
        int i4 = this.f8726f;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f8726f;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(this.f8724d[i6]);
            sb.append('=');
            Object obj = this.f8725e[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("buffer.toString()", string);
        return string;
    }
}
