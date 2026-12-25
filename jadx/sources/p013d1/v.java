package p013d1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.ar.music.app.R;
import p059p1.a;
import p072t.S;
import p072t.m0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f7550d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7551e = new a(a.f10003c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f7552f = new DecelerateInterpolator();

    public static void d(View view, A a3) {
        S sI = i(view);
        if (sI != null) {
            sI.b(a3);
            if (sI.f10804e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                d(viewGroup.getChildAt(i4), a3);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z3) {
        S sI = i(view);
        if (sI != null) {
            sI.f10803d = windowInsets;
            if (!z3) {
                z3 = true;
                sI.f10806g = true;
                sI.f10807h = true;
                if (sI.f10804e != 0) {
                    z3 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                e(viewGroup.getChildAt(i4), windowInsets, z3);
            }
        }
    }

    public static void f(View view, N n4) {
        S sI = i(view);
        if (sI != null) {
            m0 m0Var = sI.f10805f;
            m0.a(m0Var, n4);
            if (m0Var.f10901r) {
                n4 = N.f7515b;
            }
            if (sI.f10804e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                f(viewGroup.getChildAt(i4), n4);
            }
        }
    }

    public static void g(View view) {
        S sI = i(view);
        if (sI != null) {
            sI.f10806g = false;
            if (sI.f10804e == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                g(viewGroup.getChildAt(i4));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static S i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof u) {
            return ((u) tag).f7548a;
        }
        return null;
    }
}
