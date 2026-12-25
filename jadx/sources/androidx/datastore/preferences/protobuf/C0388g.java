package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0388g implements Iterable, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0388g f6072f = new C0388g(AbstractC0403w.f6140b);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0386e f6073g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6074d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f6075e;

    static {
        f6073g = AbstractC0384c.a() ? new C0386e(1) : new C0386e(0);
    }

    public C0388g(byte[] bArr) {
        bArr.getClass();
        this.f6075e = bArr;
    }

    public static int g(int i4, int i5, int i6) {
        int i7 = i5 - i4;
        if ((i4 | i5 | i7 | (i6 - i5)) >= 0) {
            return i7;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(B.j.j("Beginning index: ", " < 0", i4));
        }
        if (i5 < i4) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(p046m0.a.d(i5, i6, "End index: ", " >= "));
    }

    public static C0388g h(byte[] bArr, int i4, int i5) {
        byte[] bArrCopyOfRange;
        g(i4, i4 + i5, bArr.length);
        switch (f6073g.f6062a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5 + i4);
                break;
            default:
                bArrCopyOfRange = new byte[i5];
                System.arraycopy(bArr, i4, bArrCopyOfRange, 0, i5);
                break;
        }
        return new C0388g(bArrCopyOfRange);
    }

    public byte a(int i4) {
        return this.f6075e[i4];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0388g) || size() != ((C0388g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0388g)) {
            return obj.equals(this);
        }
        C0388g c0388g = (C0388g) obj;
        int i4 = this.f6074d;
        int i5 = c0388g.f6074d;
        if (i4 != 0 && i5 != 0 && i4 != i5) {
            return false;
        }
        int size = size();
        if (size > c0388g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0388g.size()) {
            StringBuilder sbP = B.j.p("Ran off end of other: 0, ", ", ", size);
            sbP.append(c0388g.size());
            throw new IllegalArgumentException(sbP.toString());
        }
        int iJ = j() + size;
        int iJ2 = j();
        int iJ3 = c0388g.j();
        while (iJ2 < iJ) {
            if (this.f6075e[iJ2] != c0388g.f6075e[iJ3]) {
                return false;
            }
            iJ2++;
            iJ3++;
        }
        return true;
    }

    public final int hashCode() {
        int i4 = this.f6074d;
        if (i4 == 0) {
            int size = size();
            int iJ = j();
            int i5 = size;
            for (int i6 = iJ; i6 < iJ + size; i6++) {
                i5 = (i5 * 31) + this.f6075e[i6];
            }
            i4 = i5 == 0 ? 1 : i5;
            this.f6074d = i4;
        }
        return i4;
    }

    public void i(int i4, byte[] bArr) {
        System.arraycopy(this.f6075e, 0, bArr, 0, i4);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0385d(this);
    }

    public int j() {
        return 0;
    }

    public byte k(int i4) {
        return this.f6075e[i4];
    }

    public int size() {
        return this.f6075e.length;
    }

    public final String toString() {
        C0388g c0387f;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = d0.c(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iG = g(0, 47, size());
            if (iG == 0) {
                c0387f = f6072f;
            } else {
                c0387f = new C0387f(this.f6075e, j(), iG);
            }
            sb.append(d0.c(c0387f));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return B.j.n(sb2, string, "\">");
    }
}
