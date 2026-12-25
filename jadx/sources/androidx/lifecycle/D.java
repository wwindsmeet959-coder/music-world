package androidx.lifecycle;

import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class D implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC0420n f6176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E2.w f6177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f6178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EnumC0420n f6179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0164h f6180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Y2.c f6181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p063q1.b f6182j;

    public D(EnumC0420n enumC0420n, E2.w wVar, InterfaceC0178w interfaceC0178w, EnumC0420n enumC0420n2, C0164h c0164h, Y2.c cVar, p063q1.b bVar) {
        this.f6176d = enumC0420n;
        this.f6177e = wVar;
        this.f6178f = interfaceC0178w;
        this.f6179g = enumC0420n2;
        this.f6180h = c0164h;
        this.f6181i = cVar;
        this.f6182j = bVar;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        E2.w wVar = this.f6177e;
        if (enumC0420n == this.f6176d) {
            wVar.f881d = AbstractC0180y.q(this.f6178f, null, null, new C(this.f6181i, this.f6182j, null), 3);
            return;
        }
        if (enumC0420n == this.f6179g) {
            Q2.X x3 = (Q2.X) wVar.f881d;
            if (x3 != null) {
                x3.b(null);
            }
            wVar.f881d = null;
        }
        if (enumC0420n == EnumC0420n.ON_DESTROY) {
            this.f6180h.resumeWith(p064q2.y.f10150a);
        }
    }
}
