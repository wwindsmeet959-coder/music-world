package p009c0;

import E2.l;
import T2.I;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import p005b0.c;
import p005b0.d;

/* JADX INFO: renamed from: c0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0501c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f7262a = AbstractC0502d.f7265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f7263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f7264c;

    @Override // p009c0.r
    public final void a(float f4, float f5, float f6, float f7, I i4) {
        this.f7262a.drawOval(f4, f5, f6, f7, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void b(float f4, float f5, float f6, float f7, I i4) {
        this.f7262a.drawArc(f4, f5, f6, f7, 0.0f, 180.0f, false, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void d(float f4, float f5) {
        this.f7262a.scale(f4, f5);
    }

    @Override // p009c0.r
    public final void e(C0505g c0505g, long j4, I i4) {
        this.f7262a.drawBitmap(AbstractC0514p.m(c0505g), c.d(j4), c.e(j4), (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void f(float f4) {
        this.f7262a.rotate(f4);
    }

    @Override // p009c0.r
    public final void h(float f4, long j4, I i4) {
        this.f7262a.drawCircle(c.d(j4), c.e(j4), f4, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void i(float f4, float f5, float f6, float f7, int i4) {
        this.f7262a.clipRect(f4, f5, f6, f7, i4 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p009c0.r
    public final void j(float f4, float f5) {
        this.f7262a.translate(f4, f5);
    }

    @Override // p009c0.r
    public final void k(float f4, float f5, float f6, float f7, I i4) {
        this.f7262a.drawRect(f4, f5, f6, f7, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void l() {
        this.f7262a.restore();
    }

    @Override // p009c0.r
    public final void m(I i4, int i5) {
        Canvas canvas = this.f7262a;
        if (!(i4 instanceof C0507i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0507i) i4).f7273a, i5 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p009c0.r
    public final void n() {
        this.f7262a.save();
    }

    @Override // p009c0.r
    public final void o(float f4, float f5, float f6, float f7, float f8, float f9, I i4) {
        this.f7262a.drawRoundRect(f4, f5, f6, f7, f8, f9, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void p() {
        AbstractC0514p.n(this.f7262a, false);
    }

    @Override // p009c0.r
    public final void q(C0505g c0505g, long j4, long j5, long j6, long j7, I i4) {
        if (this.f7263b == null) {
            this.f7263b = new Rect();
            this.f7264c = new Rect();
        }
        Canvas canvas = this.f7262a;
        Bitmap bitmapM = AbstractC0514p.m(c0505g);
        Rect rect = this.f7263b;
        l.b(rect);
        int i5 = (int) (j4 >> 32);
        rect.left = i5;
        int i6 = (int) (j4 & 4294967295L);
        rect.top = i6;
        rect.right = i5 + ((int) (j5 >> 32));
        rect.bottom = i6 + ((int) (j5 & 4294967295L));
        Rect rect2 = this.f7264c;
        l.b(rect2);
        int i7 = (int) (j6 >> 32);
        rect2.left = i7;
        int i8 = (int) (j6 & 4294967295L);
        rect2.top = i8;
        rect2.right = i7 + ((int) (j7 >> 32));
        rect2.bottom = i8 + ((int) (j7 & 4294967295L));
        canvas.drawBitmap(bitmapM, rect, rect2, (Paint) i4.f3430b);
    }

    @Override // p009c0.r
    public final void r(d dVar, I i4) {
        Canvas canvas = this.f7262a;
        Paint paint = (Paint) i4.f3430b;
        canvas.saveLayer(dVar.f7062a, dVar.f7063b, dVar.f7064c, dVar.f7065d, paint, 31);
    }

    @Override // p009c0.r
    public final void s(I i4, I i5) {
        Canvas canvas = this.f7262a;
        if (!(i4 instanceof C0507i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0507i) i4).f7273a, (Paint) i5.f3430b);
    }

    @Override // p009c0.r
    public final void t(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i5 = 0;
            while (i5 < 4) {
                if (fArr[(i4 * 4) + i5] != (i4 == i5 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    AbstractC0514p.y(matrix, fArr);
                    this.f7262a.concat(matrix);
                    return;
                }
                i5++;
            }
            i4++;
        }
    }

    @Override // p009c0.r
    public final void u() {
        AbstractC0514p.n(this.f7262a, true);
    }

    @Override // p009c0.r
    public final void v(long j4, long j5, I i4) {
        this.f7262a.drawLine(c.d(j4), c.e(j4), c.d(j5), c.e(j5), (Paint) i4.f3430b);
    }

    public final Canvas w() {
        return this.f7262a;
    }

    public final void x(Canvas canvas) {
        this.f7262a = canvas;
    }
}
