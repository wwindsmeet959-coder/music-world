package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f6001b = new r(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6002a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public G(C0392k c0392k) {
        AbstractC0403w.a("output", c0392k);
        this.f6002a = c0392k;
        c0392k.f6103c = this;
    }

    public void a(int i4, boolean z3) throws IOException {
        ((C0392k) this.f6002a).M(i4, z3);
    }

    public void b(int i4, C0388g c0388g) throws IOException {
        ((C0392k) this.f6002a).N(i4, c0388g);
    }

    public void c(int i4, double d4) throws IOException {
        C0392k c0392k = (C0392k) this.f6002a;
        c0392k.getClass();
        c0392k.R(i4, Double.doubleToRawLongBits(d4));
    }

    public void d(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).T(i4, i5);
    }

    public void e(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).P(i4, i5);
    }

    public void f(int i4, long j4) throws IOException {
        ((C0392k) this.f6002a).R(i4, j4);
    }

    public void g(float f4, int i4) throws IOException {
        C0392k c0392k = (C0392k) this.f6002a;
        c0392k.getClass();
        c0392k.P(i4, Float.floatToRawIntBits(f4));
    }

    public void h(int i4, Object obj, Y y3) throws IOException {
        C0392k c0392k = (C0392k) this.f6002a;
        c0392k.X(i4, 3);
        y3.b((AbstractC0381a) obj, c0392k.f6103c);
        c0392k.X(i4, 4);
    }

    public void i(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).T(i4, i5);
    }

    public void j(int i4, long j4) throws IOException {
        ((C0392k) this.f6002a).a0(i4, j4);
    }

    public void k(int i4, Object obj, Y y3) throws IOException {
        C0392k c0392k = (C0392k) this.f6002a;
        AbstractC0381a abstractC0381a = (AbstractC0381a) obj;
        c0392k.X(i4, 2);
        c0392k.Z(abstractC0381a.a(y3));
        y3.b(abstractC0381a, c0392k.f6103c);
    }

    public void l(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).P(i4, i5);
    }

    public void m(int i4, long j4) throws IOException {
        ((C0392k) this.f6002a).R(i4, j4);
    }

    public void n(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).Y(i4, (i5 >> 31) ^ (i5 << 1));
    }

    public void o(int i4, long j4) throws IOException {
        ((C0392k) this.f6002a).a0(i4, (j4 >> 63) ^ (j4 << 1));
    }

    public void p(int i4, int i5) throws IOException {
        ((C0392k) this.f6002a).Y(i4, i5);
    }

    public void q(int i4, long j4) throws IOException {
        ((C0392k) this.f6002a).a0(i4, j4);
    }

    public G() {
        M m4;
        try {
            m4 = (M) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            m4 = f6001b;
        }
        M[] mArr = {r.f6126b, m4};
        F f4 = new F();
        f4.f6000a = mArr;
        Charset charset = AbstractC0403w.f6139a;
        this.f6002a = f4;
    }
}
