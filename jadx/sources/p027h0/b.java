package p027h0;

import A.G;
import E2.l;
import P0.k;
import T2.I;
import p005b0.f;
import p009c0.C0510l;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I f7979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0510l f7980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7981f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f7982g = k.f2771d;

    public abstract void b(float f4);

    public abstract void e(C0510l c0510l);

    public void f(k kVar) {
    }

    public final void g(F f4, long j4, float f5, C0510l c0510l) {
        if (this.f7981f != f5) {
            b(f5);
            this.f7981f = f5;
        }
        if (!l.a(this.f7980e, c0510l)) {
            e(c0510l);
            this.f7980e = c0510l;
        }
        k layoutDirection = f4.getLayoutDirection();
        if (this.f7982g != layoutDirection) {
            f(layoutDirection);
            this.f7982g = layoutDirection;
        }
        p015e0.b bVar = f4.f11158d;
        float fE = f.e(bVar.b()) - f.e(j4);
        float fB = f.b(bVar.b()) - f.b(j4);
        ((G) bVar.f7680e.f1744e).n(0.0f, 0.0f, fE, fB);
        if (f5 > 0.0f) {
            try {
                if (f.e(j4) > 0.0f && f.b(j4) > 0.0f) {
                    i(f4);
                }
            } finally {
                ((G) bVar.f7680e.f1744e).n(-0.0f, -0.0f, -fE, -fB);
            }
        }
    }

    public abstract long h();

    public abstract void i(F f4);
}
