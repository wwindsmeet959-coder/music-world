package p028h1;

import D2.e;
import Q2.B;
import T2.InterfaceC0193g;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0605o extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f8139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0605o(B b4, d dVar) {
        super(2, dVar);
        this.f8139d = b4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0605o(this.f8139d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0605o c0605o = (C0605o) create((InterfaceC0193g) obj, (d) obj2);
        y yVar = y.f10150a;
        c0605o.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        this.f8139d.start();
        return y.f10150a;
    }
}
