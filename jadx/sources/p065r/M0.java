package p065r;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W f10276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(W w3, d dVar) {
        super(2, dVar);
        this.f10276d = w3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new M0(this.f10276d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        M0 m4 = (M0) create((InterfaceC0178w) obj, (d) obj2);
        y yVar = y.f10150a;
        m4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        W w3 = this.f10276d;
        w3.f10342e = true;
        w3.f10344g.e(null);
        return y.f10150a;
    }
}
