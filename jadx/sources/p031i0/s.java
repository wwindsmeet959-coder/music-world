package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class s extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8554h;

    public s(float f4, float f5, float f6, float f7, float f8, float f9) {
        super(true, 2, false);
        this.f8549c = f4;
        this.f8550d = f5;
        this.f8551e = f6;
        this.f8552f = f7;
        this.f8553g = f8;
        this.f8554h = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f8549c, sVar.f8549c) == 0 && Float.compare(this.f8550d, sVar.f8550d) == 0 && Float.compare(this.f8551e, sVar.f8551e) == 0 && Float.compare(this.f8552f, sVar.f8552f) == 0 && Float.compare(this.f8553g, sVar.f8553g) == 0 && Float.compare(this.f8554h, sVar.f8554h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8554h) + a.a(this.f8553g, a.a(this.f8552f, a.a(this.f8551e, a.a(this.f8550d, Float.hashCode(this.f8549c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f8549c);
        sb.append(", dy1=");
        sb.append(this.f8550d);
        sb.append(", dx2=");
        sb.append(this.f8551e);
        sb.append(", dy2=");
        sb.append(this.f8552f);
        sb.append(", dx3=");
        sb.append(this.f8553g);
        sb.append(", dy3=");
        return a.f(sb, this.f8554h, ')');
    }
}
