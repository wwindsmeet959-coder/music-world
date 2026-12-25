package F;

/* JADX INFO: renamed from: F.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0064h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f937d;

    public C0064h(float f4, float f5, float f6, float f7) {
        this.f934a = f4;
        this.f935b = f5;
        this.f936c = f6;
        this.f937d = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0064h)) {
            return false;
        }
        C0064h c0064h = (C0064h) obj;
        return this.f934a == c0064h.f934a && this.f935b == c0064h.f935b && this.f936c == c0064h.f936c && this.f937d == c0064h.f937d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f937d) + p046m0.a.a(this.f936c, p046m0.a.a(this.f935b, Float.hashCode(this.f934a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f934a);
        sb.append(", focusedAlpha=");
        sb.append(this.f935b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f936c);
        sb.append(", pressedAlpha=");
        return p046m0.a.f(sb, this.f937d, ')');
    }
}
