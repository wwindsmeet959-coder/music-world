package p009c0;

import E2.l;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import p005b0.d;

/* JADX INFO: renamed from: c0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0507i implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f7273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f7274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f7275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f7276d;

    public C0507i(Path path) {
        this.f7273a = path;
    }

    public final void c() {
        this.f7273a.close();
    }

    public final void d(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f7273a.cubicTo(f4, f5, f6, f7, f8, f9);
    }

    public final d e() {
        if (this.f7274b == null) {
            this.f7274b = new RectF();
        }
        RectF rectF = this.f7274b;
        l.b(rectF);
        this.f7273a.computeBounds(rectF, true);
        return new d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void f(float f4, float f5) {
        this.f7273a.lineTo(f4, f5);
    }

    public final void g(float f4, float f5) {
        this.f7273a.moveTo(f4, f5);
    }

    public final boolean h(I i4, I i5, int i6) {
        Path.Op op;
        if (i6 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i6 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i6 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i6 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(i4 instanceof C0507i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0507i) i4).f7273a;
        if (i5 instanceof C0507i) {
            return this.f7273a.op(path, ((C0507i) i5).f7273a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void i() {
        this.f7273a.reset();
    }

    public final void j(int i4) {
        this.f7273a.setFillType(i4 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
