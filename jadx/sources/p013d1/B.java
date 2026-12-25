package p013d1;

import X0.c;
import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class B extends E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f7490d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f7491e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Constructor f7492f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f7493g = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f7494c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public B() {
        this.f7494c = h();
    }

    private static WindowInsets h() {
        if (!f7491e) {
            try {
                f7490d = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e4);
            }
            f7491e = true;
        }
        Field field = f7490d;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
            }
        }
        if (!f7493g) {
            try {
                f7492f = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e6);
            }
            f7493g = true;
        }
        Constructor constructor = f7492f;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e7);
            }
        }
        return null;
    }

    @Override // p013d1.E
    public N b() {
        a();
        N nB = N.b(null, this.f7494c);
        c[] cVarArr = this.f7497b;
        K k4 = nB.f7516a;
        k4.p(cVarArr);
        k4.r(null);
        return nB;
    }

    @Override // p013d1.E
    public void f(c cVar) {
        WindowInsets windowInsets = this.f7494c;
        if (windowInsets != null) {
            this.f7494c = windowInsets.replaceSystemWindowInsets(cVar.f5235a, cVar.f5236b, cVar.f5237c, cVar.f5238d);
        }
    }

    public B(N n4) {
        super(n4);
        this.f7494c = n4.a();
    }
}
