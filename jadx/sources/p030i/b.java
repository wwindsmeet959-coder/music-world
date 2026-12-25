package p030i;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import com.ar.music.app.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import p041l.n;
import p041l.o;
import p045m.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f8379d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f8380a = new WeakHashMap(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f8381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8382c;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        new LinkedHashMap(0, 0.75f, true);
    }

    public static synchronized b a() {
        try {
            if (f8379d == null) {
                f8379d = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8379d;
    }

    public final synchronized Drawable b(Context context, long j4) {
        Object obj;
        n nVar = (n) this.f8380a.get(context);
        if (nVar == null) {
            return null;
        }
        int iB = a.b(nVar.f8758e, nVar.f8760g, j4);
        if (iB < 0 || (obj = nVar.f8759f[iB]) == o.f8761a) {
            obj = null;
        }
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            nVar.c(j4);
        }
        return null;
    }

    public final synchronized Drawable c(Context context, int i4) {
        return d(context, i4);
    }

    public final synchronized Drawable d(Context context, int i4) {
        Drawable drawableB;
        if (!this.f8382c) {
            this.f8382c = true;
            Drawable drawableC = c(context, R.drawable.abc_vector_test);
            if (drawableC == null || (!(drawableC instanceof D1.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                this.f8382c = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        if (this.f8381b == null) {
            this.f8381b = new TypedValue();
        }
        TypedValue typedValue = this.f8381b;
        context.getResources().getValue(i4, typedValue, true);
        drawableB = b(context, (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data));
        if (drawableB == null) {
            drawableB = null;
        }
        if (drawableB == null) {
            drawableB = context.getDrawable(i4);
        }
        if (drawableB != null) {
            synchronized (this) {
            }
        }
        if (drawableB != null) {
            int[] iArr = a.f8377a;
            String name = drawableB.getClass().getName();
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29 && i5 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                int[] state = drawableB.getState();
                if (state == null || state.length == 0) {
                    drawableB.setState(a.f8377a);
                } else {
                    drawableB.setState(a.f8378b);
                }
                drawableB.setState(state);
            }
        }
        return drawableB;
    }
}
