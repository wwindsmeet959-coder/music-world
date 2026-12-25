package p013d1;

import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.ar.music.app.R;
import java.util.WeakHashMap;
import p072t.S;

/* JADX INFO: renamed from: d1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0563p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7539a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(View view, S s3) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(s3 != null ? new x(s3) : null);
            return;
        }
        PathInterpolator pathInterpolator = v.f7550d;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (s3 == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener uVar = new u(view, s3);
        view.setTag(R.id.tag_window_insets_animation_callback, uVar);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(uVar);
        }
    }
}
