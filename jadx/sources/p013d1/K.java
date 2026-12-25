package p013d1;

import X0.c;
import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class K {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f7513b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f7514a;

    static {
        E c4;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            c4 = new D();
        } else {
            c4 = i4 >= 29 ? new C() : new B();
        }
        f7513b = c4.b().f7516a.a().f7516a.b().f7516a.c();
    }

    public K(N n4) {
        this.f7514a = n4;
    }

    public N a() {
        return this.f7514a;
    }

    public N b() {
        return this.f7514a;
    }

    public N c() {
        return this.f7514a;
    }

    public void d(View view) {
    }

    public C0550c e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k4 = (K) obj;
        return n() == k4.n() && m() == k4.m() && Objects.equals(k(), k4.k()) && Objects.equals(i(), k4.i()) && Objects.equals(e(), k4.e());
    }

    public c f(int i4) {
        return c.f5234e;
    }

    public c g(int i4) {
        if ((i4 & 8) == 0) {
            return c.f5234e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public c i() {
        return c.f5234e;
    }

    public c j() {
        return k();
    }

    public c k() {
        return c.f5234e;
    }

    public c l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i4) {
        return true;
    }

    public void p(c[] cVarArr) {
    }

    public void q(N n4) {
    }

    public void r(c cVar) {
    }
}
