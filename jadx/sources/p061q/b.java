package p061q;

import p009c0.C0518u;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10065e;

    public b(long j4, long j5, long j6, long j7, long j8) {
        this.f10061a = j4;
        this.f10062b = j5;
        this.f10063c = j6;
        this.f10064d = j7;
        this.f10065e = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C0518u.d(this.f10061a, bVar.f10061a) && C0518u.d(this.f10062b, bVar.f10062b) && C0518u.d(this.f10063c, bVar.f10063c) && C0518u.d(this.f10064d, bVar.f10064d) && C0518u.d(this.f10065e, bVar.f10065e);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f10065e) + a.c(a.c(a.c(Long.hashCode(this.f10061a) * 31, this.f10062b, 31), this.f10063c, 31), this.f10064d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        a.i(this.f10061a, ", textColor=", sb);
        a.i(this.f10062b, ", iconColor=", sb);
        a.i(this.f10063c, ", disabledTextColor=", sb);
        a.i(this.f10064d, ", disabledIconColor=", sb);
        sb.append((Object) C0518u.j(this.f10065e));
        sb.append(')');
        return sb.toString();
    }
}
