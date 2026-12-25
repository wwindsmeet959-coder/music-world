package p005b0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7059d;

    public final void a(float f4, float f5, float f6, float f7) {
        this.f7056a = Math.max(f4, this.f7056a);
        this.f7057b = Math.max(f5, this.f7057b);
        this.f7058c = Math.min(f6, this.f7058c);
        this.f7059d = Math.min(f7, this.f7059d);
    }

    public final boolean b() {
        return this.f7056a >= this.f7058c || this.f7057b >= this.f7059d;
    }

    public final String toString() {
        return "MutableRect(" + E1.b.e0(this.f7056a) + ", " + E1.b.e0(this.f7057b) + ", " + E1.b.e0(this.f7058c) + ", " + E1.b.e0(this.f7059d) + ')';
    }
}
