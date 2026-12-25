package p065r;

import D2.c;
import D2.e;
import D2.f;
import Q2.InterfaceC0178w;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class T0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C f10323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f10324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f10325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f10326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f10327j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(C c4, f fVar, c cVar, c cVar2, c cVar3, d dVar) {
        super(2, dVar);
        this.f10323f = c4;
        this.f10324g = fVar;
        this.f10325h = cVar;
        this.f10326i = cVar2;
        this.f10327j = cVar3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        T0 t4 = new T0(this.f10323f, this.f10324g, this.f10325h, this.f10326i, this.f10327j, dVar);
        t4.f10322e = obj;
        return t4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10321d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f10322e;
            C c4 = this.f10323f;
            W w3 = new W(c4);
            S0 s3 = new S0(interfaceC0178w, this.f10324g, this.f10325h, this.f10326i, this.f10327j, w3, null);
            this.f10321d = 1;
            if (b.d(c4, s3, this) == aVar) {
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
