package C;

import p053o.AbstractC0649j;

/* JADX INFO: renamed from: C.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0032p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.f f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f520c;

    public C0032p(O0.f fVar, int i4, long j4) {
        this.f518a = fVar;
        this.f519b = i4;
        this.f520c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0032p)) {
            return false;
        }
        C0032p c0032p = (C0032p) obj;
        return this.f518a == c0032p.f518a && this.f519b == c0032p.f519b && this.f520c == c0032p.f520c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f520c) + AbstractC0649j.a(this.f519b, this.f518a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f518a + ", offset=" + this.f519b + ", selectableId=" + this.f520c + ')';
    }
}
