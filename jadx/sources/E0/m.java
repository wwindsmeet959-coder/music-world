package E0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f794c;

    public m(int i4, int i5, boolean z3) {
        this.f792a = i4;
        this.f793b = i5;
        this.f794c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f792a == mVar.f792a && this.f793b == mVar.f793b && this.f794c == mVar.f794c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f794c) + AbstractC0649j.a(this.f793b, Integer.hashCode(this.f792a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f792a + ", end=" + this.f793b + ", isRtl=" + this.f794c + ')';
    }
}
