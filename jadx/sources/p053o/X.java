package p053o;

import D2.c;
import E2.l;
import E2.m;
import E2.w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class X extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f9237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f9238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0648i f9239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0652m f9240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f9241i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(w wVar, float f4, InterfaceC0648i interfaceC0648i, C0652m c0652m, c cVar) {
        super(1);
        this.f9237e = wVar;
        this.f9238f = f4;
        this.f9239g = interfaceC0648i;
        this.f9240h = c0652m;
        this.f9241i = cVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f9237e.f881d;
        l.b(obj2);
        AbstractC0644e.h((C0650k) obj2, jLongValue, this.f9238f, this.f9239g, this.f9240h, this.f9241i);
        return y.f10150a;
    }
}
