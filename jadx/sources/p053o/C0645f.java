package p053o;

import D2.c;
import D2.e;
import E2.l;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: o.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0645f extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0643d f9331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9333h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0645f(Object obj, C0643d c0643d, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, d dVar) {
        super(2, dVar);
        this.f9330e = obj;
        this.f9331f = c0643d;
        this.f9332g = interfaceC0102c0;
        this.f9333h = interfaceC0102c1;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0645f(this.f9330e, this.f9331f, this.f9332g, this.f9333h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0645f) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9329d;
        C0643d c0643d = this.f9331f;
        if (i4 == 0) {
            p064q2.a.e(obj);
            if (!l.a(this.f9330e, c0643d.f9300e.getValue())) {
                S s3 = AbstractC0647h.f9345a;
                InterfaceC0651l interfaceC0651l = (InterfaceC0651l) this.f9332g.getValue();
                this.f9329d = 1;
                if (C0643d.c(this.f9331f, this.f9330e, interfaceC0651l, null, this, 12) == aVar) {
                    return aVar;
                }
            }
            return y.f10150a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p064q2.a.e(obj);
        S s4 = AbstractC0647h.f9345a;
        c cVar = (c) this.f9333h.getValue();
        if (cVar != null) {
            cVar.invoke(c0643d.d());
        }
        return y.f10150a;
    }
}
