package S0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import p081v0.P0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3119a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [S0.t.<init>(D2.a, S0.x, java.lang.String, android.view.View, P0.b, S0.w, java.util.UUID):void, v0.P0.<clinit>():void] */
    public /* synthetic */ p(int i4) {
        this.f3119a = i4;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f3119a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
            case 1:
                if ((view instanceof p019f0.o) && (outline2 = ((p019f0.o) view).f7898h) != null) {
                    outline.set(outline2);
                    break;
                }
                break;
            default:
                E2.l.c("null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer", view);
                Outline outlineB = ((P0) view).f11805h.b();
                E2.l.b(outlineB);
                outline.set(outlineB);
                break;
        }
    }
}
