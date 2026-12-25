package p006b1;

import E2.l;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import androidx.media3.common.util.Log;
import androidx.media3.session.AbstractC0463k;
import com.ar.music.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f7075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f7076b;

    public b(c cVar, MainActivity mainActivity) {
        this.f7075a = cVar;
        this.f7076b = mainActivity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        if (AbstractC0463k.o(view2)) {
            SplashScreenView splashScreenViewH = AbstractC0463k.h(view2);
            this.f7075a.getClass();
            l.e("child", splashScreenViewH);
            WindowInsets windowInsetsBuild = a.c().build();
            l.d("Builder().build()", windowInsetsBuild);
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);
            if (windowInsetsBuild == splashScreenViewH.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect)) {
                rect.isEmpty();
            }
            ((ViewGroup) this.f7076b.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
