package p041l;

import E2.l;
import java.util.Arrays;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f8757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ long[] f8758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object[] f8759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ int f8760g;

    public n(int i4) {
        if (i4 == 0) {
            this.f8758e = a.f8927b;
            this.f8759f = a.f8928c;
            return;
        }
        int i5 = i4 * 8;
        for (int i6 = 4; i6 < 32; i6++) {
            int i7 = (1 << i6) - 12;
            if (i5 <= i7) {
                i5 = i7;
                break;
            }
        }
        int i8 = i5 / 8;
        this.f8758e = new long[i8];
        this.f8759f = new Object[i8];
    }

    public final long a(int i4) {
        if (!(i4 >= 0 && i4 < this.f8760g)) {
            a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f8757d) {
            int i5 = this.f8760g;
            long[] jArr = this.f8758e;
            Object[] objArr = this.f8759f;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != o.f8761a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f8757d = false;
            this.f8760g = i6;
        }
        return this.f8758e[i4];
    }

    public final void b(long j4, Object obj) {
        int iB = a.b(this.f8758e, this.f8760g, j4);
        if (iB >= 0) {
            this.f8759f[iB] = obj;
            return;
        }
        int i4 = ~iB;
        int i5 = this.f8760g;
        Object obj2 = o.f8761a;
        if (i4 < i5) {
            Object[] objArr = this.f8759f;
            if (objArr[i4] == obj2) {
                this.f8758e[i4] = j4;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f8757d) {
            long[] jArr = this.f8758e;
            if (i5 >= jArr.length) {
                Object[] objArr2 = this.f8759f;
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    Object obj3 = objArr2[i7];
                    if (obj3 != obj2) {
                        if (i7 != i6) {
                            jArr[i6] = jArr[i7];
                            objArr2[i6] = obj3;
                            objArr2[i7] = null;
                        }
                        i6++;
                    }
                }
                this.f8757d = false;
                this.f8760g = i6;
                i4 = ~a.b(this.f8758e, i6, j4);
            }
        }
        int i8 = this.f8760g;
        if (i8 >= this.f8758e.length) {
            int i9 = (i8 + 1) * 8;
            for (int i10 = 4; i10 < 32; i10++) {
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
            }
            int i12 = i9 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f8758e, i12);
            l.d("copyOf(this, newSize)", jArrCopyOf);
            this.f8758e = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8759f, i12);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f8759f = objArrCopyOf;
        }
        int i13 = this.f8760g - i4;
        if (i13 != 0) {
            long[] jArr2 = this.f8758e;
            int i14 = i4 + 1;
            l.e("<this>", jArr2);
            System.arraycopy(jArr2, i4, jArr2, i14, i13);
            Object[] objArr3 = this.f8759f;
            k.y(i14, i4, this.f8760g, objArr3, objArr3);
        }
        this.f8758e[i4] = j4;
        this.f8759f[i4] = obj;
        this.f8760g++;
    }

    public final void c(long j4) {
        int iB = a.b(this.f8758e, this.f8760g, j4);
        if (iB >= 0) {
            Object[] objArr = this.f8759f;
            Object obj = objArr[iB];
            Object obj2 = o.f8761a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f8757d = true;
            }
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        l.c("null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>", objClone);
        n nVar = (n) objClone;
        nVar.f8758e = (long[]) this.f8758e.clone();
        nVar.f8759f = (Object[]) this.f8759f.clone();
        return nVar;
    }

    public final int d() {
        if (this.f8757d) {
            int i4 = this.f8760g;
            long[] jArr = this.f8758e;
            Object[] objArr = this.f8759f;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                Object obj = objArr[i6];
                if (obj != o.f8761a) {
                    if (i6 != i5) {
                        jArr[i5] = jArr[i6];
                        objArr[i5] = obj;
                        objArr[i6] = null;
                    }
                    i5++;
                }
            }
            this.f8757d = false;
            this.f8760g = i5;
        }
        return this.f8760g;
    }

    public final Object e(int i4) {
        if (!(i4 >= 0 && i4 < this.f8760g)) {
            a.c("Expected index to be within 0..size()-1, but was " + i4);
            throw null;
        }
        if (this.f8757d) {
            int i5 = this.f8760g;
            long[] jArr = this.f8758e;
            Object[] objArr = this.f8759f;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != o.f8761a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f8757d = false;
            this.f8760g = i6;
        }
        return this.f8759f[i4];
    }

    public final String toString() {
        if (d() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8760g * 28);
        sb.append('{');
        int i4 = this.f8760g;
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 > 0) {
                sb.append(", ");
            }
            sb.append(a(i5));
            sb.append('=');
            Object objE = e(i5);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }
}
