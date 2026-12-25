package p061q;

import E2.l;
import J.C0103d;
import J.C0116j0;
import J.W;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0116j0 f10100a = C0103d.N(k.f10098a, W.f1975i);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return l.a((m) ((n) obj).f10100a.getValue(), (m) this.f10100a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((m) this.f10100a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((m) this.f10100a.getValue()) + ')';
    }
}
