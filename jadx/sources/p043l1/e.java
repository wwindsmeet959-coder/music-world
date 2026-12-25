package p043l1;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8829a;

    public e(String str) {
        this.f8829a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return l.a(this.f8829a, ((e) obj).f8829a);
    }

    public final int hashCode() {
        return this.f8829a.hashCode();
    }

    public final String toString() {
        return this.f8829a;
    }
}
