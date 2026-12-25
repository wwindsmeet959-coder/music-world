package p028h1;

import D2.e;
import T2.InterfaceC0193g;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends i implements e {
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new Y(2, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        Y y3 = (Y) create((InterfaceC0193g) obj, (d) obj2);
        y yVar = y.f10150a;
        y3.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        return y.f10150a;
    }
}
