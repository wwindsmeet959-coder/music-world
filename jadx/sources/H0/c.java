package H0;

import E2.l;
import I0.C0089f;
import I0.C0090g;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f1450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1451c;

    public final Object a(Object obj) {
        int iC = obj == null ? c() : b(obj.hashCode(), obj);
        if (iC >= 0) {
            return this.f1450b[(iC << 1) + 1];
        }
        return null;
    }

    public final int b(int i4, Object obj) {
        int i5 = this.f1451c;
        if (i5 == 0) {
            return -1;
        }
        int iA = a.a(i5, i4, this.f1449a);
        if (iA < 0 || l.a(obj, this.f1450b[iA << 1])) {
            return iA;
        }
        int i6 = iA + 1;
        while (i6 < i5 && this.f1449a[i6] == i4) {
            if (l.a(obj, this.f1450b[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = iA - 1; i7 >= 0 && this.f1449a[i7] == i4; i7--) {
            if (l.a(obj, this.f1450b[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    public final int c() {
        int i4 = this.f1451c;
        if (i4 == 0) {
            return -1;
        }
        int iA = a.a(i4, 0, this.f1449a);
        if (iA < 0 || this.f1450b[iA << 1] == null) {
            return iA;
        }
        int i5 = iA + 1;
        while (i5 < i4 && this.f1449a[i5] == 0) {
            if (this.f1450b[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = iA - 1; i6 >= 0 && this.f1449a[i6] == 0; i6--) {
            if (this.f1450b[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    public final Object d(C0090g c0090g, C0089f c0089f) {
        int iHashCode;
        int iB;
        int i4 = this.f1451c;
        if (c0090g == null) {
            iB = c();
            iHashCode = 0;
        } else {
            iHashCode = c0090g.hashCode();
            iB = b(iHashCode, c0090g);
        }
        if (iB >= 0) {
            int i5 = (iB << 1) + 1;
            Object[] objArr = this.f1450b;
            Object obj = objArr[i5];
            objArr[i5] = c0089f;
            return obj;
        }
        int i6 = ~iB;
        int[] iArr = this.f1449a;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f1449a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1450b, i7 << 1);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f1450b = objArrCopyOf;
            if (i4 != this.f1451c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr2 = this.f1449a;
            int i8 = i6 + 1;
            k.x(i8, i6, i4, iArr2, iArr2);
            Object[] objArr2 = this.f1450b;
            k.y(i8 << 1, i6 << 1, this.f1451c << 1, objArr2, objArr2);
        }
        int i9 = this.f1451c;
        if (i4 == i9) {
            int[] iArr3 = this.f1449a;
            if (i6 < iArr3.length) {
                iArr3[i6] = iHashCode;
                Object[] objArr3 = this.f1450b;
                int i10 = i6 << 1;
                objArr3[i10] = c0090g;
                objArr3[i10 + 1] = c0089f;
                this.f1451c = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c) {
                c cVar = (c) obj;
                int i4 = this.f1451c;
                if (i4 != cVar.f1451c) {
                    return false;
                }
                for (int i5 = 0; i5 < i4; i5++) {
                    Object[] objArr = this.f1450b;
                    int i6 = i5 << 1;
                    Object obj2 = objArr[i6];
                    Object obj3 = objArr[i6 + 1];
                    Object objA = cVar.a(obj2);
                    if (obj3 == null) {
                        if (objA == null) {
                            if ((obj2 == null ? cVar.c() : cVar.b(obj2.hashCode(), obj2)) >= 0) {
                            }
                        }
                        return false;
                    }
                    if (!obj3.equals(objA)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f1451c != ((Map) obj).size()) {
                return false;
            }
            int i7 = this.f1451c;
            for (int i8 = 0; i8 < i7; i8++) {
                Object[] objArr2 = this.f1450b;
                int i9 = i8 << 1;
                Object obj4 = objArr2[i9];
                Object obj5 = objArr2[i9 + 1];
                Object obj6 = ((Map) obj).get(obj4);
                if (obj5 == null) {
                    if (obj6 != null || !((Map) obj).containsKey(obj4)) {
                        return false;
                    }
                } else if (!obj5.equals(obj6)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f1449a;
        Object[] objArr = this.f1450b;
        int i4 = this.f1451c;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i4 = this.f1451c;
        if (i4 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i4 * 28);
        sb.append('{');
        int i5 = this.f1451c;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i7 = i6 << 1;
            Object obj = this.f1450b[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f1450b[i7 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
