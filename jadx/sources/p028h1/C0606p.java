package p028h1;

import D2.f;
import Q2.B;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0606p extends i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f8140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606p(B b4, d dVar) {
        super(3, dVar);
        this.f8140d = b4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0606p c0606p = new C0606p(this.f8140d, (d) obj3);
        y yVar = y.f10150a;
        c0606p.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        this.f8140d.b(null);
        return y.f10150a;
    }
}
