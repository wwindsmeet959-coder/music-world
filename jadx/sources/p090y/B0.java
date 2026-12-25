package p090y;

import A.A;
import D0.C0042a;
import D0.I;
import E1.b;
import J.C0103d;
import J.C0108f0;
import J.C0116j0;
import J.W;
import S.o;
import p005b0.d;
import p065r.T;

/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final A f12260f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0108f0 f12261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0108f0 f12262b = C0103d.L(0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f12263c = d.f7061e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12264d = I.f625b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f12265e;

    static {
        A0 a3 = A0.f12253e;
        C0927i c0927i = C0927i.f12457q;
        C0042a c0042a = new C0042a(a3);
        E2.A.d(1, c0927i);
        A a4 = o.f3082a;
        f12260f = new A(c0042a, c0927i, 7);
    }

    public B0(T t4, float f4) {
        this.f12261a = C0103d.L(f4);
        this.f12265e = C0103d.N(t4, W.f1975i);
    }

    public final void a(T t4, d dVar, int i4, int i5) {
        float f4;
        float f5 = i5 - i4;
        this.f12262b.i(f5);
        d dVar2 = this.f12263c;
        float f6 = dVar2.f7062a;
        float f7 = dVar.f7062a;
        C0108f0 c0108f0 = this.f12261a;
        float f8 = dVar.f7063b;
        if (f7 != f6 || f8 != dVar2.f7063b) {
            boolean z3 = t4 == T.f10318d;
            if (z3) {
                f7 = f8;
            }
            float f9 = z3 ? dVar.f7065d : dVar.f7064c;
            float f10 = c0108f0.f();
            float f11 = i4;
            float f12 = f10 + f11;
            if (f9 <= f12 && (f7 >= f10 || f9 - f7 <= f11)) {
                f4 = (f7 >= f10 || f9 - f7 > f11) ? 0.0f : f7 - f10;
            } else {
                f4 = f9 - f12;
            }
            c0108f0.i(c0108f0.f() + f4);
            this.f12263c = dVar;
        }
        c0108f0.i(b.B(c0108f0.f(), 0.0f, f5));
    }
}
