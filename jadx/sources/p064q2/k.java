package p064q2;

import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f10130d;

    public k(Throwable th) {
        l.e("exception", th);
        this.f10130d = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (l.a(this.f10130d, ((k) obj).f10130d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10130d.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f10130d + ')';
    }
}
