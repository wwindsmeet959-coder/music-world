package p081v0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f11750a = new H();

    public final void a(View view) {
        view.clearViewTranslationCallback();
    }

    public final void b(View view) {
        G g4 = G.f11747a;
        G g5 = G.f11747a;
        view.setViewTranslationCallback(G.f11747a);
    }
}
