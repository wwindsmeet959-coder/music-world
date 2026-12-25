package p090y;

import C.X;
import D2.e;
import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import Q2.InterfaceC0178w;
import p054o0.C;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class L extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X f12344g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(C c4, m0 m0Var, X x3, d dVar) {
        super(2, dVar);
        this.f12342e = c4;
        this.f12343f = m0Var;
        this.f12344g = x3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        L l4 = new L(this.f12342e, this.f12343f, this.f12344g, dVar);
        l4.f12341d = obj;
        return l4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        L l4 = (L) create((InterfaceC0178w) obj, (d) obj2);
        y yVar = y.f10150a;
        l4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f12341d;
        EnumC0179x enumC0179x = EnumC0179x.f2999g;
        C c4 = this.f12342e;
        AbstractC0180y.q(interfaceC0178w, null, enumC0179x, new J(c4, this.f12343f, null), 1);
        AbstractC0180y.q(interfaceC0178w, null, enumC0179x, new K(c4, this.f12344g, null), 1);
        return y.f10150a;
    }
}
