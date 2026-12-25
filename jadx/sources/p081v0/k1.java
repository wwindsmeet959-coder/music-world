package p081v0;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k1 f11948a = new k1();

    public final void a(C0897t c0897t) {
        ViewParent parent = c0897t.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c0897t, c0897t);
        }
    }
}
