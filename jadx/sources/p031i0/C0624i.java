package p031i0;

import p046m0.a;

/* JADX INFO: renamed from: i0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0624i extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8519i;

    public C0624i(float f4, float f5, float f6, boolean z3, boolean z4, float f7, float f8) {
        super(false, 3, false);
        this.f8513c = f4;
        this.f8514d = f5;
        this.f8515e = f6;
        this.f8516f = z3;
        this.f8517g = z4;
        this.f8518h = f7;
        this.f8519i = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0624i)) {
            return false;
        }
        C0624i c0624i = (C0624i) obj;
        return Float.compare(this.f8513c, c0624i.f8513c) == 0 && Float.compare(this.f8514d, c0624i.f8514d) == 0 && Float.compare(this.f8515e, c0624i.f8515e) == 0 && this.f8516f == c0624i.f8516f && this.f8517g == c0624i.f8517g && Float.compare(this.f8518h, c0624i.f8518h) == 0 && Float.compare(this.f8519i, c0624i.f8519i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8519i) + a.a(this.f8518h, a.b(a.b(a.a(this.f8515e, a.a(this.f8514d, Float.hashCode(this.f8513c) * 31, 31), 31), 31, this.f8516f), 31, this.f8517g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f8513c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f8514d);
        sb.append(", theta=");
        sb.append(this.f8515e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f8516f);
        sb.append(", isPositiveArc=");
        sb.append(this.f8517g);
        sb.append(", arcStartX=");
        sb.append(this.f8518h);
        sb.append(", arcStartY=");
        return a.f(sb, this.f8519i, ')');
    }
}
