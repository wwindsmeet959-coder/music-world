package p055o1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9543b;

    public e(long j4, long j5) {
        if (j5 == 0) {
            this.f9542a = 0L;
            this.f9543b = 1L;
        } else {
            this.f9542a = j4;
            this.f9543b = j5;
        }
    }

    public final String toString() {
        return this.f9542a + "/" + this.f9543b;
    }
}
