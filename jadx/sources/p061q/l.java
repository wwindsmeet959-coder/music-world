package p061q;

import p000a.a;
import p005b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10099a;

    public l(long j4) {
        this.f10099a = j4;
        if (!a.t0(j4)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return c.b(this.f10099a, ((l) obj).f10099a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f10099a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) c.j(this.f10099a)) + ')';
    }
}
