package o3;

import java.io.IOException;
import java.util.ArrayList;
import p053o.s0;
import u3.C0834h;
import u3.C0837k;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f9600c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9604g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9598a = 4096;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9599b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0669b[] f9601d = new C0669b[8];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9602e = 7;

    public c(r rVar) {
        this.f9600c = p013d1.r.d(rVar);
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:5:0x0008 */
    public final int a(int i4) {
        int i5;
        int i6 = 0;
        if (i4 > 0) {
            int length = this.f9601d.length;
            while (true) {
                length--;
                i5 = this.f9602e;
                if (length < i5 || i4 <= 0) {
                    break;
                }
                C0669b c0669b = this.f9601d[length];
                E2.l.b(c0669b);
                int i7 = c0669b.f9597c;
                i4 -= i7;
                this.f9604g -= i7;
                this.f9603f--;
                i6++;
            }
            C0669b[] c0669bArr = this.f9601d;
            System.arraycopy(c0669bArr, i5 + 1, c0669bArr, i5 + 1 + i6, this.f9603f);
            this.f9602e += i6;
        }
        return i6;
    }

    public final C0837k b(int i4) throws IOException {
        if (i4 >= 0) {
            C0669b[] c0669bArr = e.f9614a;
            if (i4 <= c0669bArr.length - 1) {
                return c0669bArr[i4].f9595a;
            }
        }
        int length = this.f9602e + 1 + (i4 - e.f9614a.length);
        if (length >= 0) {
            C0669b[] c0669bArr2 = this.f9601d;
            if (length < c0669bArr2.length) {
                C0669b c0669b = c0669bArr2[length];
                E2.l.b(c0669b);
                return c0669b.f9595a;
            }
        }
        throw new IOException("Header index too large " + (i4 + 1));
    }

    public final void c(C0669b c0669b) {
        this.f9599b.add(c0669b);
        int i4 = this.f9598a;
        int i5 = c0669b.f9597c;
        if (i5 > i4) {
            C0669b[] c0669bArr = this.f9601d;
            p067r2.k.F(c0669bArr, 0, c0669bArr.length);
            this.f9602e = this.f9601d.length - 1;
            this.f9603f = 0;
            this.f9604g = 0;
            return;
        }
        a((this.f9604g + i5) - i4);
        int i6 = this.f9603f + 1;
        C0669b[] c0669bArr2 = this.f9601d;
        if (i6 > c0669bArr2.length) {
            C0669b[] c0669bArr3 = new C0669b[c0669bArr2.length * 2];
            System.arraycopy(c0669bArr2, 0, c0669bArr3, c0669bArr2.length, c0669bArr2.length);
            this.f9602e = this.f9601d.length - 1;
            this.f9601d = c0669bArr3;
        }
        int i7 = this.f9602e;
        this.f9602e = i7 - 1;
        this.f9601d[i7] = c0669b;
        this.f9603f++;
        this.f9604g += i5;
    }

    public final C0837k d() {
        int i4;
        D d4 = this.f9600c;
        byte bF = d4.f();
        byte[] bArr = i3.b.f8574a;
        int i5 = bF & 255;
        int i6 = 0;
        boolean z3 = (bF & 128) == 128;
        long jE = e(i5, 127);
        if (!z3) {
            return d4.i(jE);
        }
        C0834h c0834h = new C0834h();
        int[] iArr = y.f9719a;
        E2.l.e("source", d4);
        s0 s0Var = y.f9721c;
        s0 s0Var2 = s0Var;
        int i7 = 0;
        for (long j4 = 0; j4 < jE; j4++) {
            byte bF2 = d4.f();
            byte[] bArr2 = i3.b.f8574a;
            i6 = (i6 << 8) | (bF2 & 255);
            i7 += 8;
            while (i7 >= 8) {
                s0[] s0VarArr = (s0[]) s0Var2.f9409f;
                E2.l.b(s0VarArr);
                s0Var2 = s0VarArr[(i6 >>> (i7 - 8)) & 255];
                E2.l.b(s0Var2);
                if (((s0[]) s0Var2.f9409f) == null) {
                    c0834h.Y(s0Var2.f9407d);
                    i7 -= s0Var2.f9408e;
                    s0Var2 = s0Var;
                } else {
                    i7 -= 8;
                }
            }
        }
        while (i7 > 0) {
            s0[] s0VarArr2 = (s0[]) s0Var2.f9409f;
            E2.l.b(s0VarArr2);
            s0 s0Var3 = s0VarArr2[(i6 << (8 - i7)) & 255];
            E2.l.b(s0Var3);
            if (((s0[]) s0Var3.f9409f) != null || (i4 = s0Var3.f9408e) > i7) {
                break;
            }
            c0834h.Y(s0Var3.f9407d);
            i7 -= i4;
            s0Var2 = s0Var;
        }
        return c0834h.A(c0834h.f11489e);
    }

    public final int e(int i4, int i5) {
        int i6 = i4 & i5;
        if (i6 < i5) {
            return i6;
        }
        int i7 = 0;
        while (true) {
            byte bF = this.f9600c.f();
            byte[] bArr = i3.b.f8574a;
            int i8 = bF & 255;
            if ((bF & 128) == 0) {
                return i5 + (i8 << i7);
            }
            i5 += (bF & 127) << i7;
            i7 += 7;
        }
    }
}
