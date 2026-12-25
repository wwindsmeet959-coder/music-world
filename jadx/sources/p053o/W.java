package p053o;

import C.G;
import D2.c;
import E2.m;
import E2.w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class W extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f9230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0648i f9232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f9233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0652m f9234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f9235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f9236k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(w wVar, Object obj, InterfaceC0648i interfaceC0648i, r rVar, C0652m c0652m, float f4, c cVar) {
        super(1);
        this.f9230e = wVar;
        this.f9231f = obj;
        this.f9232g = interfaceC0648i;
        this.f9233h = rVar;
        this.f9234i = c0652m;
        this.f9235j = f4;
        this.f9236k = cVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC0648i interfaceC0648i = this.f9232g;
        n0 n0VarD = interfaceC0648i.d();
        Object objE = interfaceC0648i.e();
        G g4 = new G(1, this.f9234i);
        C0650k c0650k = new C0650k(this.f9231f, n0VarD, this.f9233h, jLongValue, objE, jLongValue, g4);
        AbstractC0644e.h(c0650k, jLongValue, this.f9235j, this.f9232g, this.f9234i, this.f9236k);
        this.f9230e.f881d = c0650k;
        return y.f10150a;
    }
}
