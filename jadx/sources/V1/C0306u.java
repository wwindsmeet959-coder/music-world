package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0306u implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4932g;

    public /* synthetic */ C0306u(boolean z3, Object obj, int i4, int i5) {
        this.f4929d = i5;
        this.f4930e = z3;
        this.f4932g = obj;
        this.f4931f = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4929d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                android.support.v4.media.session.b.c(this.f4930e, (D2.a) this.f4932g, c0127p, C0103d.Z(this.f4931f | 1));
                break;
            default:
                p000a.a.L(this.f4930e, (V.q) this.f4932g, c0127p, C0103d.Z(this.f4931f | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
