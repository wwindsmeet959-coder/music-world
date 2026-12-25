package O0;

import p009c0.AbstractC0514p;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2685a;

    public c(long j4) {
        this.f2685a = j4;
        if (j4 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // O0.l
    public final float a() {
        return C0518u.e(this.f2685a);
    }

    @Override // O0.l
    public final long b() {
        return this.f2685a;
    }

    @Override // O0.l
    public final AbstractC0514p c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C0518u.d(this.f2685a, ((c) obj).f2685a);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f2685a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0518u.j(this.f2685a)) + ')';
    }
}
