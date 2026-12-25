package p015e0;

import E2.l;
import I0.C0091h;
import P0.c;
import P0.k;
import T2.I;
import android.graphics.Paint;
import android.graphics.Shader;
import p005b0.a;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0507i;
import p009c0.C0510l;
import p009c0.C0518u;
import p009c0.N;
import p009c0.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0091h f7680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I f7681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I f7682g;

    public b() {
        c cVar = c.f7683a;
        k kVar = k.f2771d;
        e eVar = new e();
        a aVar = new a();
        aVar.f7675a = cVar;
        aVar.f7676b = kVar;
        aVar.f7677c = eVar;
        aVar.f7678d = 0L;
        this.f7679d = aVar;
        this.f7680e = new C0091h(this);
    }

    public static I c(b bVar, long j4, c cVar, float f4, C0510l c0510l, int i4) {
        I iE = bVar.e(cVar);
        if (f4 != 1.0f) {
            j4 = C0518u.c(C0518u.e(j4) * f4, j4);
        }
        if (!C0518u.d(AbstractC0514p.c(((Paint) iE.f3430b).getColor()), j4)) {
            iE.e(j4);
        }
        if (((Shader) iE.f3431c) != null) {
            iE.h(null);
        }
        if (!l.a((C0510l) iE.f3432d, c0510l)) {
            iE.f(c0510l);
        }
        if (!AbstractC0514p.o(iE.f3429a, i4)) {
            iE.d(i4);
        }
        if (!AbstractC0514p.q(((Paint) iE.f3430b).isFilterBitmap() ? 1 : 0, 1)) {
            iE.g(1);
        }
        return iE;
    }

    @Override // p015e0.d
    public final void G(C0507i c0507i, long j4, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.s(c0507i, c(this, j4, cVar, f4, c0510l, i4));
    }

    @Override // p015e0.d
    public final C0091h I() {
        return this.f7680e;
    }

    @Override // p015e0.d
    public final void O(long j4, long j5, long j6, long j7, c cVar, float f4, C0510l c0510l, int i4) {
        this.f7679d.f7677c.o(p005b0.c.d(j5), p005b0.c.e(j5), f.e(j6) + p005b0.c.d(j5), f.b(j6) + p005b0.c.e(j5), a.b(j7), a.c(j7), c(this, j4, cVar, f4, c0510l, i4));
    }

    @Override // p015e0.d
    public final void P(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.b(p005b0.c.d(j5), p005b0.c.e(j5), f.e(j6) + p005b0.c.d(j5), f.b(j6) + p005b0.c.e(j5), c(this, j4, cVar, f4, c0510l, i4));
    }

    @Override // P0.b
    public final float a() {
        return this.f7679d.f7675a.a();
    }

    public final I d(AbstractC0514p abstractC0514p, c cVar, float f4, C0510l c0510l, int i4, int i5) {
        I iE = e(cVar);
        if (abstractC0514p != null) {
            abstractC0514p.l(f4, b(), iE);
        } else {
            if (((Shader) iE.f3431c) != null) {
                iE.h(null);
            }
            long jC = AbstractC0514p.c(((Paint) iE.f3430b).getColor());
            long j4 = C0518u.f7293b;
            if (!C0518u.d(jC, j4)) {
                iE.e(j4);
            }
            if (((Paint) iE.f3430b).getAlpha() / 255.0f != f4) {
                iE.c(f4);
            }
        }
        if (!l.a((C0510l) iE.f3432d, c0510l)) {
            iE.f(c0510l);
        }
        if (!AbstractC0514p.o(iE.f3429a, i4)) {
            iE.d(i4);
        }
        if (!AbstractC0514p.q(((Paint) iE.f3430b).isFilterBitmap() ? 1 : 0, i5)) {
            iE.g(i5);
        }
        return iE;
    }

    public final I e(c cVar) {
        if (l.a(cVar, f.f7684b)) {
            I i4 = this.f7681f;
            if (i4 != null) {
                return i4;
            }
            I iG = AbstractC0514p.g();
            iG.l(0);
            this.f7681f = iG;
            return iG;
        }
        if (!(cVar instanceof g)) {
            throw new B1.c();
        }
        I iG2 = this.f7682g;
        if (iG2 == null) {
            iG2 = AbstractC0514p.g();
            iG2.l(1);
            this.f7682g = iG2;
        }
        Paint paint = (Paint) iG2.f3430b;
        float strokeWidth = paint.getStrokeWidth();
        g gVar = (g) cVar;
        float f4 = gVar.f7685b;
        if (strokeWidth != f4) {
            iG2.k(f4);
        }
        int iA = iG2.a();
        int i5 = gVar.f7687d;
        if (!AbstractC0514p.r(iA, i5)) {
            iG2.i(i5);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f5 = gVar.f7686c;
        if (strokeMiter != f5) {
            ((Paint) iG2.f3430b).setStrokeMiter(f5);
        }
        int iB = iG2.b();
        int i6 = gVar.f7688e;
        if (!AbstractC0514p.s(iB, i6)) {
            iG2.j(i6);
        }
        if (!l.a(null, null)) {
            ((Paint) iG2.f3430b).setPathEffect(null);
        }
        return iG2;
    }

    @Override // p015e0.d
    public final void e0(AbstractC0514p abstractC0514p, long j4, long j5, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.k(p005b0.c.d(j4), p005b0.c.e(j4), f.e(j5) + p005b0.c.d(j4), f.b(j5) + p005b0.c.e(j4), d(abstractC0514p, cVar, f4, c0510l, i4, 1));
    }

    @Override // p015e0.d
    public final void f(C0505g c0505g, long j4, long j5, long j6, long j7, float f4, c cVar, C0510l c0510l, int i4, int i5) {
        this.f7679d.f7677c.q(c0505g, j4, j5, j6, j7, d(null, cVar, f4, c0510l, i4, i5));
    }

    @Override // p015e0.d
    public final void g(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.a(p005b0.c.d(j5), p005b0.c.e(j5), f.e(j6) + p005b0.c.d(j5), f.b(j6) + p005b0.c.e(j5), c(this, j4, cVar, f4, c0510l, i4));
    }

    @Override // p015e0.d
    public final k getLayoutDirection() {
        return this.f7679d.f7676b;
    }

    @Override // p015e0.d
    public final void h0(long j4, float f4, long j5, float f5, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.h(f4, j5, c(this, j4, cVar, f5, c0510l, i4));
    }

    @Override // p015e0.d
    public final void o0(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.k(p005b0.c.d(j5), p005b0.c.e(j5), f.e(j6) + p005b0.c.d(j5), f.b(j6) + p005b0.c.e(j5), c(this, j4, cVar, f4, c0510l, i4));
    }

    @Override // P0.b
    public final float p() {
        return this.f7679d.f7675a.p();
    }

    @Override // p015e0.d
    public final void r(long j4, long j5, long j6, float f4, int i4, float f5, C0510l c0510l, int i5) {
        r rVar = this.f7679d.f7677c;
        I iG = this.f7682g;
        if (iG == null) {
            iG = AbstractC0514p.g();
            iG.l(1);
            this.f7682g = iG;
        }
        I i6 = iG;
        long jC = f5 == 1.0f ? j4 : C0518u.c(C0518u.e(j4) * f5, j4);
        if (!C0518u.d(AbstractC0514p.c(((Paint) i6.f3430b).getColor()), jC)) {
            i6.e(jC);
        }
        if (((Shader) i6.f3431c) != null) {
            i6.h(null);
        }
        if (!l.a((C0510l) i6.f3432d, c0510l)) {
            i6.f(c0510l);
        }
        if (!AbstractC0514p.o(i6.f3429a, i5)) {
            i6.d(i5);
        }
        Paint paint = (Paint) i6.f3430b;
        if (paint.getStrokeWidth() != f4) {
            i6.k(f4);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) i6.f3430b).setStrokeMiter(4.0f);
        }
        if (!AbstractC0514p.r(i6.a(), i4)) {
            i6.i(i4);
        }
        if (!AbstractC0514p.s(i6.b(), 0)) {
            i6.j(0);
        }
        if (!l.a(null, null)) {
            ((Paint) i6.f3430b).setPathEffect(null);
        }
        if (!AbstractC0514p.q(paint.isFilterBitmap() ? 1 : 0, 1)) {
            i6.g(1);
        }
        rVar.v(j5, j6, i6);
    }

    @Override // p015e0.d
    public final void t(AbstractC0514p abstractC0514p, long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.o(p005b0.c.d(j4), p005b0.c.e(j4), f.e(j5) + p005b0.c.d(j4), f.b(j5) + p005b0.c.e(j4), a.b(j6), a.c(j6), d(abstractC0514p, cVar, f4, c0510l, i4, 1));
    }

    @Override // p015e0.d
    public final void v0(N n4, float f4, long j4, float f5, c cVar, C0510l c0510l, int i4) {
        this.f7679d.f7677c.h(f4, j4, d(n4, cVar, f5, c0510l, i4, 1));
    }

    @Override // p015e0.d
    public final void y(p009c0.I i4, AbstractC0514p abstractC0514p, float f4, c cVar, C0510l c0510l, int i5) {
        this.f7679d.f7677c.s(i4, d(abstractC0514p, cVar, f4, c0510l, i5, 1));
    }
}
