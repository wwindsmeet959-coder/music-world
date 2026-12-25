package p080v;

import J.C0103d;
import J.C0110g0;
import J.C0116j0;
import J.W;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f11532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0110g0 f11533c = C0103d.M(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0110g0 f11534d = C0103d.M(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f11535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f11536f;

    public A(Object obj, B b4) {
        this.f11531a = obj;
        this.f11532b = b4;
        W w3 = W.f1975i;
        this.f11535e = C0103d.N(null, w3);
        this.f11536f = C0103d.N(null, w3);
    }

    public final A a() {
        C0110g0 c0110g0 = this.f11534d;
        if (c0110g0.f() == 0) {
            this.f11532b.f11537d.add(this);
            A a3 = (A) this.f11536f.getValue();
            if (a3 != null) {
                a3.a();
            } else {
                a3 = null;
            }
            this.f11535e.setValue(a3);
        }
        c0110g0.i(c0110g0.f() + 1);
        return this;
    }

    public final void b() {
        C0110g0 c0110g0 = this.f11534d;
        if (c0110g0.f() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        c0110g0.i(c0110g0.f() - 1);
        if (c0110g0.f() == 0) {
            this.f11532b.f11537d.remove(this);
            C0116j0 c0116j0 = this.f11535e;
            A a3 = (A) c0116j0.getValue();
            if (a3 != null) {
                a3.b();
            }
            c0116j0.setValue(null);
        }
    }
}
