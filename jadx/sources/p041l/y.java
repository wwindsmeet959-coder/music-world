package p041l;

import A.J;
import B.j;
import E1.b;
import E2.l;
import K2.d;
import java.util.Arrays;
import p067r2.k;
import p068s.h;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f8812a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8813b;

    public final void a(Object obj) {
        int i4 = this.f8813b + 1;
        Object[] objArr = this.f8812a;
        if (objArr.length < i4) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i4, (objArr.length * 3) / 2));
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f8812a = objArrCopyOf;
        }
        Object[] objArr2 = this.f8812a;
        int i5 = this.f8813b;
        objArr2[i5] = obj;
        this.f8813b = i5 + 1;
    }

    public final int b(Object obj) {
        int i4 = 0;
        if (obj == null) {
            Object[] objArr = this.f8812a;
            int i5 = this.f8813b;
            while (i4 < i5) {
                if (objArr[i4] == null) {
                    return i4;
                }
                i4++;
            }
            return -1;
        }
        Object[] objArr2 = this.f8812a;
        int i6 = this.f8813b;
        while (i4 < i6) {
            if (obj.equals(objArr2[i4])) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public final void c(h hVar) {
        int i4;
        int iB = b(hVar);
        if (iB >= 0) {
            if (iB < 0 || iB >= (i4 = this.f8813b)) {
                StringBuilder sbP = j.p("Index ", " must be in 0..", iB);
                sbP.append(this.f8813b - 1);
                throw new IndexOutOfBoundsException(sbP.toString());
            }
            Object[] objArr = this.f8812a;
            Object obj = objArr[iB];
            if (iB != i4 - 1) {
                k.y(iB, iB + 1, i4, objArr, objArr);
            }
            int i5 = this.f8813b - 1;
            this.f8813b = i5;
            objArr[i5] = null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            int i4 = yVar.f8813b;
            int i5 = this.f8813b;
            if (i4 == i5) {
                Object[] objArr = this.f8812a;
                Object[] objArr2 = yVar.f8812a;
                d dVarH0 = b.h0(0, i5);
                int i6 = dVarH0.f2462d;
                int i7 = dVarH0.f2463e;
                if (i6 > i7) {
                    return true;
                }
                while (l.a(objArr[i6], objArr2[i6])) {
                    if (i6 == i7) {
                        return true;
                    }
                    i6++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f8812a;
        int i4 = this.f8813b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        J j4 = new J(17, this);
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f8812a;
        int i4 = this.f8813b;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                l.d("StringBuilder().apply(builderAction).toString()", string);
                return string;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) j4.invoke(obj));
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        l.d("StringBuilder().apply(builderAction).toString()", string2);
        return string2;
    }
}
