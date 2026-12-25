package T2;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import p009c0.AbstractC0506h;
import p009c0.AbstractC0514p;
import p009c0.C0510l;
import p009c0.V;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3432d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public I(Paint paint) {
        this.f3430b = paint;
        this.f3429a = 3;
    }

    public int a() {
        Paint.Cap strokeCap = ((Paint) this.f3430b).getStrokeCap();
        int i4 = strokeCap == null ? -1 : AbstractC0506h.f7271a[strokeCap.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 2;
        }
        return 1;
    }

    public int b() {
        Paint.Join strokeJoin = ((Paint) this.f3430b).getStrokeJoin();
        int i4 = strokeJoin == null ? -1 : AbstractC0506h.f7272b[strokeJoin.ordinal()];
        if (i4 == 1) {
            return 0;
        }
        if (i4 != 2) {
            return i4 != 3 ? 0 : 1;
        }
        return 2;
    }

    public void c(float f4) {
        ((Paint) this.f3430b).setAlpha((int) Math.rint(f4 * 255.0f));
    }

    public void d(int i4) {
        if (AbstractC0514p.o(this.f3429a, i4)) {
            return;
        }
        this.f3429a = i4;
        int i5 = Build.VERSION.SDK_INT;
        Paint paint = (Paint) this.f3430b;
        if (i5 >= 29) {
            V.f7260a.a(paint, i4);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC0514p.I(i4)));
        }
    }

    public void e(long j4) {
        ((Paint) this.f3430b).setColor(AbstractC0514p.F(j4));
    }

    public void f(C0510l c0510l) {
        this.f3432d = c0510l;
        ((Paint) this.f3430b).setColorFilter(c0510l != null ? c0510l.f7278a : null);
    }

    public void g(int i4) {
        ((Paint) this.f3430b).setFilterBitmap(!AbstractC0514p.q(i4, 0));
    }

    public void h(Shader shader) {
        this.f3431c = shader;
        ((Paint) this.f3430b).setShader(shader);
    }

    public void i(int i4) {
        Paint.Cap cap;
        if (AbstractC0514p.r(i4, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (AbstractC0514p.r(i4, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = AbstractC0514p.r(i4, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        ((Paint) this.f3430b).setStrokeCap(cap);
    }

    public void j(int i4) {
        Paint.Join join;
        if (AbstractC0514p.s(i4, 0)) {
            join = Paint.Join.MITER;
        } else if (AbstractC0514p.s(i4, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = AbstractC0514p.s(i4, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        ((Paint) this.f3430b).setStrokeJoin(join);
    }

    public void k(float f4) {
        ((Paint) this.f3430b).setStrokeWidth(f4);
    }

    public void l(int i4) {
        ((Paint) this.f3430b).setStyle(i4 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public I(int i4, S2.a aVar, InterfaceC0192f interfaceC0192f, p079u2.i iVar) {
        this.f3430b = interfaceC0192f;
        this.f3429a = i4;
        this.f3431c = aVar;
        this.f3432d = iVar;
    }
}
