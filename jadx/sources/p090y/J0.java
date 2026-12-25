package p090y;

/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12333b;

    public J0(int i4, int i5) {
        this.f12332a = i4;
        this.f12333b = i5;
    }

    public final int a(int i4) {
        if (i4 >= 0 && i4 <= this.f12332a) {
            X.x(i4, this.f12333b, i4);
        }
        return i4;
    }

    public final int b(int i4) {
        if (i4 >= 0 && i4 <= this.f12333b) {
            X.y(i4, this.f12332a, i4);
        }
        return i4;
    }
}
