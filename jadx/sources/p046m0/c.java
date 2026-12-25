package p046m0;

import E2.l;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f8943a;

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return l.a(this.f8943a, ((c) obj).f8943a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8943a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f8943a + ')';
    }
}
