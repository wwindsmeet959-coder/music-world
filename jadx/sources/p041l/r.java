package p041l;

import B.j;
import E1.b;
import E2.l;
import K2.d;
import java.util.Arrays;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8777b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(int i4) {
        this.f8776a = i4 == 0 ? l.f8755a : new int[i4];
    }

    public final void a(int i4) {
        b(this.f8777b + 1);
        int[] iArr = this.f8776a;
        int i5 = this.f8777b;
        iArr[i5] = i4;
        this.f8777b = i5 + 1;
    }

    public final void b(int i4) {
        int[] iArr = this.f8776a;
        if (iArr.length < i4) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i4, (iArr.length * 3) / 2));
            l.d("copyOf(this, newSize)", iArrCopyOf);
            this.f8776a = iArrCopyOf;
        }
    }

    public final int c(int i4) {
        if (i4 >= 0 && i4 < this.f8777b) {
            return this.f8776a[i4];
        }
        StringBuilder sbP = j.p("Index ", " must be in 0..", i4);
        sbP.append(this.f8777b - 1);
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public final int d(int i4) {
        int i5;
        if (i4 < 0 || i4 >= (i5 = this.f8777b)) {
            StringBuilder sbP = j.p("Index ", " must be in 0..", i4);
            sbP.append(this.f8777b - 1);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        int[] iArr = this.f8776a;
        int i6 = iArr[i4];
        if (i4 != i5 - 1) {
            k.x(i4, i4 + 1, i5, iArr, iArr);
        }
        this.f8777b--;
        return i6;
    }

    public final void e(int i4, int i5) {
        if (i4 < 0 || i4 >= this.f8777b) {
            StringBuilder sbP = j.p("set index ", " must be between 0 .. ", i4);
            sbP.append(this.f8777b - 1);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        int[] iArr = this.f8776a;
        int i6 = iArr[i4];
        iArr[i4] = i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            int i4 = rVar.f8777b;
            int i5 = this.f8777b;
            if (i4 == i5) {
                int[] iArr = this.f8776a;
                int[] iArr2 = rVar.f8776a;
                d dVarH0 = b.h0(0, i5);
                int i6 = dVarH0.f2462d;
                int i7 = dVarH0.f2463e;
                if (i6 > i7) {
                    return true;
                }
                while (iArr[i6] == iArr2[i6]) {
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
        int[] iArr = this.f8776a;
        int i4 = this.f8777b;
        int iHashCode = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            iHashCode += Integer.hashCode(iArr[i5]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f8776a;
        int i4 = this.f8777b;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = iArr[i5];
            if (i5 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                l.d("StringBuilder().apply(builderAction).toString()", string);
                return string;
            }
            if (i5 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i6);
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        l.d("StringBuilder().apply(builderAction).toString()", string2);
        return string2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (16 int) A[MD:(int):void (m)] (LINE:5) call: l.r.<init>(int):void type: THIS */
    public /* synthetic */ r() {
        this(16);
    }
}
