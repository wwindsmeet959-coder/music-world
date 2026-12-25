package p090y;

import A.G;
import C.X;
import D2.e;
import F.v;
import J.C0103d;
import J.InterfaceC0102c0;
import J0.m;
import J0.x;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: y.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0939s extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f12586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f12587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f12588i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0939s(C0914b0 c0914b0, InterfaceC0102c0 interfaceC0102c0, x xVar, X x3, m mVar, d dVar) {
        super(2, dVar);
        this.f12584e = c0914b0;
        this.f12585f = interfaceC0102c0;
        this.f12586g = xVar;
        this.f12587h = x3;
        this.f12588i = mVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0939s(this.f12584e, this.f12585f, this.f12586g, this.f12587h, this.f12588i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0939s) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12583d;
        C0914b0 c0914b0 = this.f12584e;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                G gW = C0103d.W(new v(this.f12585f, 4));
                U2.m mVar = new U2.m(c0914b0, this.f12586g, this.f12587h, this.f12588i, 2);
                this.f12583d = 1;
                if (gW.collect(mVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            X.i(c0914b0);
            return y.f10150a;
        } catch (Throwable th) {
            X.i(c0914b0);
            throw th;
        }
    }
}
