package p001a0;

import Q2.a0;
import p041l.D;
import p041l.H;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f5557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f5559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f5560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D f5561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f5562f;

    public f(a0 a0Var, e eVar) {
        this.f5557a = a0Var;
        this.f5558b = eVar;
        int i4 = H.f8723a;
        this.f5559c = new D();
        this.f5560d = new D();
        this.f5561e = new D();
        this.f5562f = new D();
    }

    public final boolean a() {
        return this.f5559c.h() || this.f5561e.h() || this.f5560d.h();
    }

    public final void b(D d4, Object obj) {
        if (d4.a(obj) && this.f5559c.f8718d + this.f5560d.f8718d + this.f5561e.f8718d == 1) {
            this.f5557a.invoke(new e(0, this, f.class, "invalidateNodes", "invalidateNodes()V", 0, 0));
        }
    }
}
