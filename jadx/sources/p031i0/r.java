package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class r extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8548i;

    public r(float f4, float f5, float f6, boolean z3, boolean z4, float f7, float f8) {
        super(false, 3, false);
        this.f8542c = f4;
        this.f8543d = f5;
        this.f8544e = f6;
        this.f8545f = z3;
        this.f8546g = z4;
        this.f8547h = f7;
        this.f8548i = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f8542c, rVar.f8542c) == 0 && Float.compare(this.f8543d, rVar.f8543d) == 0 && Float.compare(this.f8544e, rVar.f8544e) == 0 && this.f8545f == rVar.f8545f && this.f8546g == rVar.f8546g && Float.compare(this.f8547h, rVar.f8547h) == 0 && Float.compare(this.f8548i, rVar.f8548i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8548i) + a.a(this.f8547h, a.b(a.b(a.a(this.f8544e, a.a(this.f8543d, Float.hashCode(this.f8542c) * 31, 31), 31), 31, this.f8545f), 31, this.f8546g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f8542c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f8543d);
        sb.append(", theta=");
        sb.append(this.f8544e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f8545f);
        sb.append(", isPositiveArc=");
        sb.append(this.f8546g);
        sb.append(", arcStartDx=");
        sb.append(this.f8547h);
        sb.append(", arcStartDy=");
        return a.f(sb, this.f8548i, ')');
    }
}
