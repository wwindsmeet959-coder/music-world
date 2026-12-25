package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392k extends d0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Logger f6101h = Logger.getLogger(C0392k.class.getName());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f6102i = r0.f6132e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f6103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f6104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OutputStream f6107g;

    public C0392k(OutputStream outputStream, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f6104d = new byte[iMax];
        this.f6105e = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f6107g = outputStream;
    }

    public static int A(int i4, long j4) {
        return H((j4 >> 63) ^ (j4 << 1)) + D(i4);
    }

    public static int B(int i4, String str) {
        return C(str) + D(i4);
    }

    public static int C(String str) {
        int length;
        try {
            length = u0.b(str);
        } catch (t0 unused) {
            length = str.getBytes(AbstractC0403w.f6139a).length;
        }
        return F(length) + length;
    }

    public static int D(int i4) {
        return F(i4 << 3);
    }

    public static int E(int i4, int i5) {
        return F(i5) + D(i4);
    }

    public static int F(int i4) {
        if ((i4 & (-128)) == 0) {
            return 1;
        }
        if ((i4 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i4) == 0) {
            return 3;
        }
        return (i4 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int G(int i4, long j4) {
        return H(j4) + D(i4);
    }

    public static int H(long j4) {
        int i4;
        if (((-128) & j4) == 0) {
            return 1;
        }
        if (j4 < 0) {
            return 10;
        }
        if (((-34359738368L) & j4) != 0) {
            j4 >>>= 28;
            i4 = 6;
        } else {
            i4 = 2;
        }
        if (((-2097152) & j4) != 0) {
            i4 += 2;
            j4 >>>= 14;
        }
        return (j4 & (-16384)) != 0 ? i4 + 1 : i4;
    }

    public static int l(int i4) {
        return D(i4) + 1;
    }

    public static int m(int i4, C0388g c0388g) {
        return n(c0388g) + D(i4);
    }

    public static int n(C0388g c0388g) {
        int size = c0388g.size();
        return F(size) + size;
    }

    public static int o(int i4) {
        return D(i4) + 8;
    }

    public static int p(int i4, int i5) {
        return v(i5) + D(i4);
    }

    public static int q(int i4) {
        return D(i4) + 4;
    }

    public static int r(int i4) {
        return D(i4) + 8;
    }

    public static int s(int i4) {
        return D(i4) + 4;
    }

    public static int t(int i4, AbstractC0381a abstractC0381a, Y y3) {
        return abstractC0381a.a(y3) + (D(i4) * 2);
    }

    public static int u(int i4, int i5) {
        return v(i5) + D(i4);
    }

    public static int v(int i4) {
        if (i4 >= 0) {
            return F(i4);
        }
        return 10;
    }

    public static int w(int i4, long j4) {
        return H(j4) + D(i4);
    }

    public static int x(int i4) {
        return D(i4) + 4;
    }

    public static int y(int i4) {
        return D(i4) + 8;
    }

    public static int z(int i4, int i5) {
        return F((i5 >> 31) ^ (i5 << 1)) + D(i4);
    }

    public final void I() throws IOException {
        this.f6107g.write(this.f6104d, 0, this.f6106f);
        this.f6106f = 0;
    }

    public final void J(int i4) throws IOException {
        if (this.f6105e - this.f6106f < i4) {
            I();
        }
    }

    public final void K(byte b4) throws IOException {
        if (this.f6106f == this.f6105e) {
            I();
        }
        int i4 = this.f6106f;
        this.f6106f = i4 + 1;
        this.f6104d[i4] = b4;
    }

    public final void L(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f6106f;
        int i7 = this.f6105e;
        int i8 = i7 - i6;
        byte[] bArr2 = this.f6104d;
        if (i8 >= i5) {
            System.arraycopy(bArr, i4, bArr2, i6, i5);
            this.f6106f += i5;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i6, i8);
        int i9 = i4 + i8;
        int i10 = i5 - i8;
        this.f6106f = i7;
        I();
        if (i10 > i7) {
            this.f6107g.write(bArr, i9, i10);
        } else {
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            this.f6106f = i10;
        }
    }

    public final void M(int i4, boolean z3) throws IOException {
        J(11);
        i(i4, 0);
        byte b4 = z3 ? (byte) 1 : (byte) 0;
        int i5 = this.f6106f;
        this.f6106f = i5 + 1;
        this.f6104d[i5] = b4;
    }

    public final void N(int i4, C0388g c0388g) throws IOException {
        X(i4, 2);
        O(c0388g);
    }

    public final void O(C0388g c0388g) throws IOException {
        Z(c0388g.size());
        f(c0388g.f6075e, c0388g.j(), c0388g.size());
    }

    public final void P(int i4, int i5) throws IOException {
        J(14);
        i(i4, 5);
        g(i5);
    }

    public final void Q(int i4) throws IOException {
        J(4);
        g(i4);
    }

    public final void R(int i4, long j4) throws IOException {
        J(18);
        i(i4, 1);
        h(j4);
    }

    public final void S(long j4) throws IOException {
        J(8);
        h(j4);
    }

    public final void T(int i4, int i5) throws IOException {
        J(20);
        i(i4, 0);
        if (i5 >= 0) {
            j(i5);
        } else {
            k(i5);
        }
    }

    public final void U(int i4) throws IOException {
        if (i4 >= 0) {
            Z(i4);
        } else {
            b0(i4);
        }
    }

    public final void V(int i4, String str) throws IOException {
        X(i4, 2);
        W(str);
    }

    public final void W(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iF = F(length);
            int i4 = iF + length;
            int i5 = this.f6105e;
            if (i4 > i5) {
                byte[] bArr = new byte[length];
                int iB = u0.f6138a.b(str, bArr, 0, length);
                Z(iB);
                L(bArr, 0, iB);
                return;
            }
            if (i4 > i5 - this.f6106f) {
                I();
            }
            int iF2 = F(str.length());
            int i6 = this.f6106f;
            byte[] bArr2 = this.f6104d;
            try {
                try {
                    if (iF2 == iF) {
                        int i7 = i6 + iF2;
                        this.f6106f = i7;
                        int iB2 = u0.f6138a.b(str, bArr2, i7, i5 - i7);
                        this.f6106f = i6;
                        j((iB2 - i6) - iF2);
                        this.f6106f = iB2;
                    } else {
                        int iB3 = u0.b(str);
                        j(iB3);
                        this.f6106f = u0.f6138a.b(str, bArr2, this.f6106f, iB3);
                    }
                } catch (t0 e4) {
                    this.f6106f = i6;
                    throw e4;
                }
            } catch (ArrayIndexOutOfBoundsException e5) {
                throw new B2.b(e5);
            }
        } catch (t0 e6) {
            f6101h.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
            byte[] bytes = str.getBytes(AbstractC0403w.f6139a);
            try {
                Z(bytes.length);
                f(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e7) {
                throw new B2.b(e7);
            }
        }
    }

    public final void X(int i4, int i5) throws IOException {
        Z((i4 << 3) | i5);
    }

    public final void Y(int i4, int i5) throws IOException {
        J(20);
        i(i4, 0);
        j(i5);
    }

    public final void Z(int i4) throws IOException {
        J(5);
        j(i4);
    }

    public final void a0(int i4, long j4) throws IOException {
        J(20);
        i(i4, 0);
        k(j4);
    }

    public final void b0(long j4) throws IOException {
        J(10);
        k(j4);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final void f(byte[] bArr, int i4, int i5) throws IOException {
        L(bArr, i4, i5);
    }

    public final void g(int i4) {
        int i5 = this.f6106f;
        int i6 = i5 + 1;
        this.f6106f = i6;
        byte[] bArr = this.f6104d;
        bArr[i5] = (byte) (i4 & 255);
        int i7 = i5 + 2;
        this.f6106f = i7;
        bArr[i6] = (byte) ((i4 >> 8) & 255);
        int i8 = i5 + 3;
        this.f6106f = i8;
        bArr[i7] = (byte) ((i4 >> 16) & 255);
        this.f6106f = i5 + 4;
        bArr[i8] = (byte) ((i4 >> 24) & 255);
    }

    public final void h(long j4) {
        int i4 = this.f6106f;
        int i5 = i4 + 1;
        this.f6106f = i5;
        byte[] bArr = this.f6104d;
        bArr[i4] = (byte) (j4 & 255);
        int i6 = i4 + 2;
        this.f6106f = i6;
        bArr[i5] = (byte) ((j4 >> 8) & 255);
        int i7 = i4 + 3;
        this.f6106f = i7;
        bArr[i6] = (byte) ((j4 >> 16) & 255);
        int i8 = i4 + 4;
        this.f6106f = i8;
        bArr[i7] = (byte) (255 & (j4 >> 24));
        int i9 = i4 + 5;
        this.f6106f = i9;
        bArr[i8] = (byte) (((int) (j4 >> 32)) & 255);
        int i10 = i4 + 6;
        this.f6106f = i10;
        bArr[i9] = (byte) (((int) (j4 >> 40)) & 255);
        int i11 = i4 + 7;
        this.f6106f = i11;
        bArr[i10] = (byte) (((int) (j4 >> 48)) & 255);
        this.f6106f = i4 + 8;
        bArr[i11] = (byte) (((int) (j4 >> 56)) & 255);
    }

    public final void i(int i4, int i5) {
        j((i4 << 3) | i5);
    }

    public final void j(int i4) {
        boolean z3 = f6102i;
        byte[] bArr = this.f6104d;
        if (z3) {
            while ((i4 & (-128)) != 0) {
                int i5 = this.f6106f;
                this.f6106f = i5 + 1;
                r0.n(bArr, i5, (byte) ((i4 & 127) | 128));
                i4 >>>= 7;
            }
            int i6 = this.f6106f;
            this.f6106f = i6 + 1;
            r0.n(bArr, i6, (byte) i4);
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i7 = this.f6106f;
            this.f6106f = i7 + 1;
            bArr[i7] = (byte) ((i4 & 127) | 128);
            i4 >>>= 7;
        }
        int i8 = this.f6106f;
        this.f6106f = i8 + 1;
        bArr[i8] = (byte) i4;
    }

    public final void k(long j4) {
        boolean z3 = f6102i;
        byte[] bArr = this.f6104d;
        if (z3) {
            while ((j4 & (-128)) != 0) {
                int i4 = this.f6106f;
                this.f6106f = i4 + 1;
                r0.n(bArr, i4, (byte) ((((int) j4) & 127) | 128));
                j4 >>>= 7;
            }
            int i5 = this.f6106f;
            this.f6106f = i5 + 1;
            r0.n(bArr, i5, (byte) j4);
            return;
        }
        while ((j4 & (-128)) != 0) {
            int i6 = this.f6106f;
            this.f6106f = i6 + 1;
            bArr[i6] = (byte) ((((int) j4) & 127) | 128);
            j4 >>>= 7;
        }
        int i7 = this.f6106f;
        this.f6106f = i7 + 1;
        bArr[i7] = (byte) j4;
    }
}
