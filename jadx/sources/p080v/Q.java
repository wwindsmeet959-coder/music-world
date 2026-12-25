package p080v;

import p041l.F;
import p041l.z;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f11583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f11584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11586d;

    public Q() {
        int i4 = F.f8721a;
        this.f11583a = new z(6);
        this.f11584b = new z(6);
    }

    public static final long a(Q q4, long j4, long j5) {
        q4.getClass();
        if (j5 == 0) {
            return j4;
        }
        long j6 = 4;
        return (j4 / j6) + ((j5 / j6) * ((long) 3));
    }
}
