package p005b0;

import E1.b;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f7061e = new d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7065d;

    public d(float f4, float f5, float f6, float f7) {
        this.f7062a = f4;
        this.f7063b = f5;
        this.f7064c = f6;
        this.f7065d = f7;
    }

    public final long a() {
        return a.P((c() / 2.0f) + this.f7062a, (b() / 2.0f) + this.f7063b);
    }

    public final float b() {
        return this.f7065d - this.f7063b;
    }

    public final float c() {
        return this.f7064c - this.f7062a;
    }

    public final d d(d dVar) {
        return new d(Math.max(this.f7062a, dVar.f7062a), Math.max(this.f7063b, dVar.f7063b), Math.min(this.f7064c, dVar.f7064c), Math.min(this.f7065d, dVar.f7065d));
    }

    public final boolean e() {
        return this.f7062a >= this.f7064c || this.f7063b >= this.f7065d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f7062a, dVar.f7062a) == 0 && Float.compare(this.f7063b, dVar.f7063b) == 0 && Float.compare(this.f7064c, dVar.f7064c) == 0 && Float.compare(this.f7065d, dVar.f7065d) == 0;
    }

    public final boolean f(d dVar) {
        return this.f7064c > dVar.f7062a && dVar.f7064c > this.f7062a && this.f7065d > dVar.f7063b && dVar.f7065d > this.f7063b;
    }

    public final d g(float f4, float f5) {
        return new d(this.f7062a + f4, this.f7063b + f5, this.f7064c + f4, this.f7065d + f5);
    }

    public final d h(long j4) {
        return new d(c.d(j4) + this.f7062a, c.e(j4) + this.f7063b, c.d(j4) + this.f7064c, c.e(j4) + this.f7065d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f7065d) + p046m0.a.a(this.f7064c, p046m0.a.a(this.f7063b, Float.hashCode(this.f7062a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + b.e0(this.f7062a) + ", " + b.e0(this.f7063b) + ", " + b.e0(this.f7064c) + ", " + b.e0(this.f7065d) + ')';
    }
}
