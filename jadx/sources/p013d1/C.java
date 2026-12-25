package p013d1;

import X0.c;
import android.view.WindowInsets;
import p006b1.a;
import p009c0.AbstractC0499a;

/* JADX INFO: loaded from: classes.dex */
public class C extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f7495c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C() {
        this.f7495c = a.c();
    }

    @Override // p013d1.E
    public N b() {
        a();
        N nB = N.b(null, this.f7495c.build());
        nB.f7516a.p(this.f7497b);
        return nB;
    }

    @Override // p013d1.E
    public void d(c cVar) {
        this.f7495c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // p013d1.E
    public void e(c cVar) {
        this.f7495c.setSystemGestureInsets(cVar.d());
    }

    @Override // p013d1.E
    public void f(c cVar) {
        this.f7495c.setSystemWindowInsets(cVar.d());
    }

    @Override // p013d1.E
    public void g(c cVar) {
        this.f7495c.setTappableElementInsets(cVar.d());
    }

    public C(N n4) {
        WindowInsets.Builder builderC;
        super(n4);
        WindowInsets windowInsetsA = n4.a();
        if (windowInsetsA != null) {
            builderC = AbstractC0499a.h(windowInsetsA);
        } else {
            builderC = a.c();
        }
        this.f7495c = builderC;
    }
}
