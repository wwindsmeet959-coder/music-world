package p006b1;

import A.G;
import E2.l;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.ar.music.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class c extends G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f7077f;

    public c(MainActivity mainActivity) {
        super(21, mainActivity);
        this.f7077f = new b(this, mainActivity);
    }

    @Override // A.G
    public final void o() {
        MainActivity mainActivity = (MainActivity) this.f30e;
        Resources.Theme theme = mainActivity.getTheme();
        l.d("activity.theme", theme);
        y(theme, new TypedValue());
        ((ViewGroup) mainActivity.getWindow().getDecorView()).setOnHierarchyChangeListener(this.f7077f);
    }
}
