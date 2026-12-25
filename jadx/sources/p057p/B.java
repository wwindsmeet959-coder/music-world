package p057p;

import D2.e;
import E2.u;
import Q2.InterfaceC0178w;
import T2.E;
import U2.m;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f9735e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c4, d dVar) {
        super(2, dVar);
        this.f9735e = c4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new B(this.f9735e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f9734d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return y.f10150a;
        }
        p064q2.a.e(obj);
        u uVar = new u();
        u uVar2 = new u();
        u uVar3 = new u();
        C c4 = this.f9735e;
        E e4 = c4.f9738q.f10589a;
        m mVar = new m(uVar, uVar2, uVar3, c4, 1);
        this.f9734d = 1;
        e4.getClass();
        E.k(e4, mVar, this);
        return aVar;
    }
}
