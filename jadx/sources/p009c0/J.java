package p009c0;

import E2.l;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.List;
import p000a.a;
import p005b0.c;
import p005b0.f;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class J extends N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f7205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7208j;

    public J(List list, long j4, float f4, int i4) {
        this.f7205g = list;
        this.f7206h = j4;
        this.f7207i = f4;
        this.f7208j = i4;
    }

    @Override // p009c0.N
    public final Shader M(long j4) {
        float fE;
        float fB;
        long j5 = this.f7206h;
        if (a.u0(j5)) {
            long jZ = d.z(j4);
            fE = c.d(jZ);
            fB = c.e(jZ);
        } else {
            fE = c.d(j5) == Float.POSITIVE_INFINITY ? f.e(j4) : c.d(j5);
            fB = c.e(j5) == Float.POSITIVE_INFINITY ? f.b(j4) : c.e(j5);
        }
        long jP = a.P(fE, fB);
        float fD = this.f7207i;
        if (fD == Float.POSITIVE_INFINITY) {
            fD = f.d(j4) / 2;
        }
        float f4 = fD;
        List list = this.f7205g;
        AbstractC0514p.K(list, null);
        float fD2 = c.d(jP);
        float fE2 = c.e(jP);
        int size = list.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = AbstractC0514p.F(((C0518u) list.get(i4)).f7301a);
        }
        return new RadialGradient(fD2, fE2, f4, iArr, (float[]) null, AbstractC0514p.E(this.f7208j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j4 = (J) obj;
        return this.f7205g.equals(j4.f7205g) && l.a(null, null) && c.b(this.f7206h, j4.f7206h) && this.f7207i == j4.f7207i && AbstractC0514p.t(this.f7208j, j4.f7208j);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7208j) + p046m0.a.a(this.f7207i, p046m0.a.c(this.f7205g.hashCode() * 961, this.f7206h, 31), 31);
    }

    public final String toString() {
        String str;
        long j4 = this.f7206h;
        String str2 = "";
        if (a.t0(j4)) {
            str = "center=" + ((Object) c.j(j4)) + ", ";
        } else {
            str = "";
        }
        float f4 = this.f7207i;
        if (!Float.isInfinite(f4) && !Float.isNaN(f4)) {
            str2 = "radius=" + f4 + ", ";
        }
        return "RadialGradient(colors=" + this.f7205g + ", stops=null, " + str + str2 + "tileMode=" + ((Object) AbstractC0514p.J(this.f7208j)) + ')';
    }
}
