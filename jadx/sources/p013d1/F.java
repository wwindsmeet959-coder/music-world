package p013d1;

import V0.a;
import X0.c;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class F extends K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7498h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f7499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f7500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f7501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f7502l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f7503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c[] f7504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f7505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N f7506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f7507g;

    public F(N n4, WindowInsets windowInsets) {
        super(n4);
        this.f7505e = null;
        this.f7503c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private c s(int i4, boolean z3) {
        c cVarA = c.f5234e;
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                cVarA = c.a(cVarA, t(i5, z3));
            }
        }
        return cVarA;
    }

    private c u() {
        N n4 = this.f7506f;
        return n4 != null ? n4.f7516a.i() : c.f5234e;
    }

    private c v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f7498h) {
            x();
        }
        Method method = f7499i;
        if (method != null && f7500j != null && f7501k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f7501k.get(f7502l.get(objInvoke));
                if (rect != null) {
                    return c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void x() {
        try {
            f7499i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f7500j = cls;
            f7501k = cls.getDeclaredField("mVisibleInsets");
            f7502l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f7501k.setAccessible(true);
            f7502l.setAccessible(true);
        } catch (ReflectiveOperationException e4) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
        }
        f7498h = true;
    }

    @Override // p013d1.K
    public void d(View view) {
        c cVarV = v(view);
        if (cVarV == null) {
            cVarV = c.f5234e;
        }
        y(cVarV);
    }

    @Override // p013d1.K
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f7507g, ((F) obj).f7507g);
        }
        return false;
    }

    @Override // p013d1.K
    public c f(int i4) {
        return s(i4, false);
    }

    @Override // p013d1.K
    public c g(int i4) {
        return s(i4, true);
    }

    @Override // p013d1.K
    public final c k() {
        if (this.f7505e == null) {
            WindowInsets windowInsets = this.f7503c;
            this.f7505e = c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f7505e;
    }

    @Override // p013d1.K
    public boolean n() {
        return this.f7503c.isRound();
    }

    @Override // p013d1.K
    @SuppressLint({"WrongConstant"})
    public boolean o(int i4) {
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0 && !w(i5)) {
                return false;
            }
        }
        return true;
    }

    @Override // p013d1.K
    public void p(c[] cVarArr) {
        this.f7504d = cVarArr;
    }

    @Override // p013d1.K
    public void q(N n4) {
        this.f7506f = n4;
    }

    public c t(int i4, boolean z3) {
        c cVarI;
        int i5;
        if (i4 == 1) {
            return z3 ? c.b(0, Math.max(u().f5236b, k().f5236b), 0, 0) : c.b(0, k().f5236b, 0, 0);
        }
        if (i4 == 2) {
            if (z3) {
                c cVarU = u();
                c cVarI2 = i();
                return c.b(Math.max(cVarU.f5235a, cVarI2.f5235a), 0, Math.max(cVarU.f5237c, cVarI2.f5237c), Math.max(cVarU.f5238d, cVarI2.f5238d));
            }
            c cVarK = k();
            N n4 = this.f7506f;
            cVarI = n4 != null ? n4.f7516a.i() : null;
            int iMin = cVarK.f5238d;
            if (cVarI != null) {
                iMin = Math.min(iMin, cVarI.f5238d);
            }
            return c.b(cVarK.f5235a, 0, cVarK.f5237c, iMin);
        }
        c cVar = c.f5234e;
        if (i4 == 8) {
            c[] cVarArr = this.f7504d;
            cVarI = cVarArr != null ? cVarArr[L.m(8)] : null;
            if (cVarI != null) {
                return cVarI;
            }
            c cVarK2 = k();
            c cVarU2 = u();
            int i6 = cVarK2.f5238d;
            if (i6 > cVarU2.f5238d) {
                return c.b(0, 0, 0, i6);
            }
            c cVar2 = this.f7507g;
            return (cVar2 == null || cVar2.equals(cVar) || (i5 = this.f7507g.f5238d) <= cVarU2.f5238d) ? cVar : c.b(0, 0, 0, i5);
        }
        if (i4 == 16) {
            return j();
        }
        if (i4 == 32) {
            return h();
        }
        if (i4 == 64) {
            return l();
        }
        if (i4 != 128) {
            return cVar;
        }
        N n5 = this.f7506f;
        C0550c c0550cE = n5 != null ? n5.f7516a.e() : e();
        if (c0550cE == null) {
            return cVar;
        }
        int i7 = Build.VERSION.SDK_INT;
        return c.b(i7 >= 28 ? a.h(c0550cE.f7524a) : 0, i7 >= 28 ? a.j(c0550cE.f7524a) : 0, i7 >= 28 ? a.i(c0550cE.f7524a) : 0, i7 >= 28 ? a.g(c0550cE.f7524a) : 0);
    }

    public boolean w(int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 8 && i4 != 128) {
                return true;
            }
        }
        return !t(i4, false).equals(c.f5234e);
    }

    public void y(c cVar) {
        this.f7507g = cVar;
    }
}
