package C;

import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f498b;

    public h0(long j4, long j5) {
        this.f497a = j4;
        this.f498b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return C0518u.d(this.f497a, h0Var.f497a) && C0518u.d(this.f498b, h0Var.f498b);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f498b) + (Long.hashCode(this.f497a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        p046m0.a.i(this.f497a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C0518u.j(this.f498b));
        sb.append(')');
        return sb.toString();
    }
}
