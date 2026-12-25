package p057p;

import E2.l;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p046m0.a;
import p072t.Z;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f9933b;

    public o0() {
        long jD = AbstractC0514p.d(4284900966L);
        float f4 = 0;
        Z z3 = new Z(f4, f4, f4, f4);
        this.f9932a = jD;
        this.f9933b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.c("null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration", obj);
        o0 o0Var = (o0) obj;
        return C0518u.d(this.f9932a, o0Var.f9932a) && l.a(this.f9933b, o0Var.f9933b);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return this.f9933b.hashCode() + (Long.hashCode(this.f9932a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        a.i(this.f9932a, ", drawPadding=", sb);
        sb.append(this.f9933b);
        sb.append(')');
        return sb.toString();
    }
}
