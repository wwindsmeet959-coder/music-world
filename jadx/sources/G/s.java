package G;

import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1249f;

    public s(long j4, long j5, long j6, long j7, long j8, long j9) {
        this.f1244a = j4;
        this.f1245b = j5;
        this.f1246c = j6;
        this.f1247d = j7;
        this.f1248e = j8;
        this.f1249f = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return C0518u.d(this.f1244a, sVar.f1244a) && C0518u.d(this.f1245b, sVar.f1245b) && C0518u.d(this.f1246c, sVar.f1246c) && C0518u.d(this.f1247d, sVar.f1247d) && C0518u.d(this.f1248e, sVar.f1248e) && C0518u.d(this.f1249f, sVar.f1249f);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f1249f) + p046m0.a.c(p046m0.a.c(p046m0.a.c(p046m0.a.c(Long.hashCode(this.f1244a) * 31, this.f1245b, 31), this.f1246c, 31), this.f1247d, 31), this.f1248e, 31);
    }
}
