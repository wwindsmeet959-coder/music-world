package p081v0;

import E2.l;
import android.view.PointerIcon;
import android.view.View;
import p054o0.C0665a;
import p054o0.o;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f11753a = new I();

    public final void a(View view, o oVar) {
        PointerIcon systemIcon = oVar instanceof C0665a ? PointerIcon.getSystemIcon(view.getContext(), ((C0665a) oVar).f9447b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (l.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
