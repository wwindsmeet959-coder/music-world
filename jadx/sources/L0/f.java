package L0;

import J.C0103d;
import J.G;
import T2.I;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p009c0.AbstractC0514p;
import p009c0.N;
import p009c0.O;
import p009c0.S;

/* JADX INFO: loaded from: classes.dex */
public final class f extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f2508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O0.h f2509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O f2511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC0514p f2512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G f2513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p005b0.f f2514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p015e0.c f2515h;

    public final I a() {
        I i4 = this.f2508a;
        if (i4 != null) {
            return i4;
        }
        I i5 = new I(this);
        this.f2508a = i5;
        return i5;
    }

    public final void b(int i4) {
        if (AbstractC0514p.o(i4, this.f2510c)) {
            return;
        }
        a().d(i4);
        this.f2510c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(AbstractC0514p abstractC0514p, long j4, float f4) {
        if (abstractC0514p == null) {
            this.f2513f = null;
            this.f2512e = null;
            this.f2514g = null;
            setShader(null);
            return;
        }
        if (abstractC0514p instanceof S) {
            d(E1.b.X(f4, ((S) abstractC0514p).f7255e));
            return;
        }
        if (abstractC0514p instanceof N) {
            if (E2.l.a(this.f2512e, abstractC0514p)) {
                p005b0.f fVar = this.f2514g;
                if (!(fVar == null ? false : p005b0.f.a(fVar.f7074a, j4))) {
                    if (j4 != 9205357640488583168L) {
                        this.f2512e = abstractC0514p;
                        this.f2514g = new p005b0.f(j4);
                        this.f2513f = C0103d.F(new e(abstractC0514p, j4, 0));
                    }
                }
            } else {
                if (j4 != 9205357640488583168L) {
                    this.f2512e = abstractC0514p;
                    this.f2514g = new p005b0.f(j4);
                    this.f2513f = C0103d.F(new e(abstractC0514p, j4, 0));
                }
            }
            I iA = a();
            G g4 = this.f2513f;
            iA.h(g4 != null ? (Shader) g4.getValue() : null);
            k.b(this, f4);
        }
    }

    public final void d(long j4) {
        if (j4 != 16) {
            setColor(AbstractC0514p.F(j4));
            this.f2513f = null;
            this.f2512e = null;
            this.f2514g = null;
            setShader(null);
        }
    }

    public final void e(p015e0.c cVar) {
        if (cVar == null || E2.l.a(this.f2515h, cVar)) {
            return;
        }
        this.f2515h = cVar;
        if (cVar.equals(p015e0.f.f7684b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (cVar instanceof p015e0.g) {
            a().l(1);
            p015e0.g gVar = (p015e0.g) cVar;
            a().k(gVar.f7685b);
            ((Paint) a().f3430b).setStrokeMiter(gVar.f7686c);
            a().j(gVar.f7688e);
            a().i(gVar.f7687d);
            ((Paint) a().f3430b).setPathEffect(null);
        }
    }

    public final void f(O o4) {
        if (o4 == null || E2.l.a(this.f2511d, o4)) {
            return;
        }
        this.f2511d = o4;
        if (o4.equals(O.f7235d)) {
            clearShadowLayer();
            return;
        }
        O o5 = this.f2511d;
        float f4 = o5.f7238c;
        if (f4 == 0.0f) {
            f4 = Float.MIN_VALUE;
        }
        setShadowLayer(f4, p005b0.c.d(o5.f7237b), p005b0.c.e(this.f2511d.f7237b), AbstractC0514p.F(this.f2511d.f7236a));
    }

    public final void g(O0.h hVar) {
        if (hVar == null || E2.l.a(this.f2509b, hVar)) {
            return;
        }
        this.f2509b = hVar;
        int i4 = hVar.f2699a;
        setUnderlineText((i4 | 1) == i4);
        O0.h hVar2 = this.f2509b;
        hVar2.getClass();
        int i5 = hVar2.f2699a;
        setStrikeThruText((i5 | 2) == i5);
    }
}
