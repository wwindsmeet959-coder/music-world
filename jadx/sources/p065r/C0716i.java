package p065r;

import D2.e;
import Q2.X;
import S.h;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0716i extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y0 f10402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0720k f10403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0706d f10404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f10405i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0716i(Y0 y3, C0720k c0720k, InterfaceC0706d interfaceC0706d, X x3, d dVar) {
        super(2, dVar);
        this.f10402f = y3;
        this.f10403g = c0720k;
        this.f10404h = interfaceC0706d;
        this.f10405i = x3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0716i c0716i = new C0716i(this.f10402f, this.f10403g, this.f10404h, this.f10405i, dVar);
        c0716i.f10401e = obj;
        return c0716i;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0716i) create((C0738t0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10400d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0738t0 c0738t0 = (C0738t0) this.f10401e;
            InterfaceC0706d interfaceC0706d = this.f10404h;
            C0720k c0720k = this.f10403g;
            float fI0 = C0720k.I0(c0720k, interfaceC0706d);
            Y0 y3 = this.f10402f;
            y3.f10363e = fI0;
            h hVar = new h(c0720k, this.f10405i, c0738t0, 5);
            h3.e eVar = new h3.e(c0720k, y3, interfaceC0706d, 3);
            this.f10400d = 1;
            if (y3.a(hVar, eVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
