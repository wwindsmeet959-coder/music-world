package G;

import F.C0064h;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1282a = C0518u.f7299h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0064h f1283b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return C0518u.d(this.f1282a, zVar.f1282a) && E2.l.a(this.f1283b, zVar.f1283b);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        int iHashCode = Long.hashCode(this.f1282a) * 31;
        C0064h c0064h = this.f1283b;
        return iHashCode + (c0064h != null ? c0064h.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        p046m0.a.i(this.f1282a, ", rippleAlpha=", sb);
        sb.append(this.f1283b);
        sb.append(')');
        return sb.toString();
    }
}
