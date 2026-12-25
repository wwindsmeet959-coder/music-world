package p031i0;

import A.J;
import D2.c;
import p015e0.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J f8386a;

    public abstract void a(d dVar);

    public c b() {
        return this.f8386a;
    }

    public final void c() {
        c cVarB = b();
        if (cVarB != null) {
            cVarB.invoke(this);
        }
    }

    public void d(J j4) {
        this.f8386a = j4;
    }
}
