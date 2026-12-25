package p009c0;

import p005b0.c;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O f7235d = new O(AbstractC0514p.d(4278190080L), 0, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7238c;

    public O(long j4, long j5, float f4) {
        this.f7236a = j4;
        this.f7237b = j5;
        this.f7238c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o4 = (O) obj;
        return C0518u.d(this.f7236a, o4.f7236a) && c.b(this.f7237b, o4.f7237b) && this.f7238c == o4.f7238c;
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Float.hashCode(this.f7238c) + a.c(Long.hashCode(this.f7236a) * 31, this.f7237b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        a.i(this.f7236a, ", offset=", sb);
        sb.append((Object) c.j(this.f7237b));
        sb.append(", blurRadius=");
        return a.f(sb, this.f7238c, ')');
    }
}
