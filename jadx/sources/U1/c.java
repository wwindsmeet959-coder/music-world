package U1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3558i;

    public c(long j4, long j5, long j6, float f4, float f5, float f6, float f7, float f8, b bVar) {
        E2.l.e("source", bVar);
        this.f3550a = j4;
        this.f3551b = j5;
        this.f3552c = j6;
        this.f3553d = f4;
        this.f3554e = f5;
        this.f3555f = f6;
        this.f3556g = f7;
        this.f3557h = f8;
        this.f3558i = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f3550a == cVar.f3550a && this.f3551b == cVar.f3551b && this.f3552c == cVar.f3552c && Float.compare(this.f3553d, cVar.f3553d) == 0 && Float.compare(this.f3554e, cVar.f3554e) == 0 && Float.compare(this.f3555f, cVar.f3555f) == 0 && Float.compare(this.f3556g, cVar.f3556g) == 0 && Float.compare(this.f3557h, cVar.f3557h) == 0 && this.f3558i == cVar.f3558i;
    }

    public final int hashCode() {
        return this.f3558i.hashCode() + p046m0.a.a(this.f3557h, p046m0.a.a(this.f3556g, p046m0.a.a(this.f3555f, p046m0.a.a(this.f3554e, p046m0.a.a(this.f3553d, p046m0.a.c(p046m0.a.c(Long.hashCode(this.f3550a) * 31, this.f3551b, 31), this.f3552c, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "FrameStats(frames=" + this.f3550a + ", jankyFrames=" + this.f3551b + ", severeFrames=" + this.f3552c + ", avgFps=" + this.f3553d + ", p95Ms=" + this.f3554e + ", worstMs=" + this.f3555f + ", refreshHz=" + this.f3556g + ", windowSeconds=" + this.f3557h + ", source=" + this.f3558i + ")";
    }
}
