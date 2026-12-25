package p027h0;

import E2.l;
import P0.h;
import P0.j;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0510l;
import p015e0.b;
import p077u0.F;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0505g f7972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7975k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0510l f7978n;

    public a(C0505g c0505g, long j4, long j5) {
        int i4;
        int i5;
        this.f7972h = c0505g;
        this.f7973i = j4;
        this.f7974j = j5;
        if (((int) (j4 >> 32)) < 0 || ((int) (j4 & 4294967295L)) < 0 || (i4 = (int) (j5 >> 32)) < 0 || (i5 = (int) (j5 & 4294967295L)) < 0 || i4 > c0505g.f7270a.getWidth() || i5 > c0505g.f7270a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f7976l = j5;
        this.f7977m = 1.0f;
    }

    @Override // p027h0.b
    public final void b(float f4) {
        this.f7977m = f4;
    }

    @Override // p027h0.b
    public final void e(C0510l c0510l) {
        this.f7978n = c0510l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f7972h, aVar.f7972h) && h.a(this.f7973i, aVar.f7973i) && j.a(this.f7974j, aVar.f7974j) && AbstractC0514p.q(this.f7975k, aVar.f7975k);
    }

    @Override // p027h0.b
    public final long h() {
        return d.R(this.f7976l);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7975k) + p046m0.a.c(p046m0.a.c(this.f7972h.hashCode() * 31, this.f7973i, 31), this.f7974j, 31);
    }

    @Override // p027h0.b
    public final void i(F f4) {
        b bVar = f4.f11158d;
        long jF = d.f(Math.round(f.e(bVar.b())), Math.round(f.b(bVar.b())));
        float f5 = this.f7977m;
        C0510l c0510l = this.f7978n;
        int i4 = this.f7975k;
        p015e0.d.q(f4, this.f7972h, this.f7973i, this.f7974j, jF, f5, c0510l, i4, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f7972h);
        sb.append(", srcOffset=");
        sb.append((Object) h.d(this.f7973i));
        sb.append(", srcSize=");
        sb.append((Object) j.d(this.f7974j));
        sb.append(", filterQuality=");
        int i4 = this.f7975k;
        if (AbstractC0514p.q(i4, 0)) {
            str = "None";
        } else if (AbstractC0514p.q(i4, 1)) {
            str = "Low";
        } else if (AbstractC0514p.q(i4, 2)) {
            str = "Medium";
        } else {
            str = AbstractC0514p.q(i4, 3) ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
