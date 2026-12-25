package p090y;

import D2.e;
import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import Q2.InterfaceC0178w;
import p054o0.C;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: y.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0924g0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12442f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0924g0(C c4, m0 m0Var, d dVar) {
        super(2, dVar);
        this.f12441e = c4;
        this.f12442f = m0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0924g0 c0924g0 = new C0924g0(this.f12441e, this.f12442f, dVar);
        c0924g0.f12440d = obj;
        return c0924g0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0924g0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f12440d;
        EnumC0179x enumC0179x = EnumC0179x.f2999g;
        C c4 = this.f12441e;
        m0 m0Var = this.f12442f;
        AbstractC0180y.q(interfaceC0178w, null, enumC0179x, new C0920e0(c4, m0Var, null), 1);
        return AbstractC0180y.q(interfaceC0178w, null, enumC0179x, new C0922f0(c4, m0Var, null), 1);
    }
}
