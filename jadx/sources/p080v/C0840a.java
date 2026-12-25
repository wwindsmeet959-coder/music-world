package p080v;

/* JADX INFO: renamed from: v.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0840a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11589a;

    public C0840a(long j4) {
        this.f11589a = j4;
    }

    public final long a() {
        return Math.max(0L, this.f11589a - System.nanoTime());
    }
}
