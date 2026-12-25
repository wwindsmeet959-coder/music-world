package p065r;

import D2.e;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: r.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0719j0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10415e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0719j0(long j4, d dVar) {
        super(2, dVar);
        this.f10415e = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0719j0 c0719j0 = new C0719j0(this.f10415e, dVar);
        c0719j0.f10414d = obj;
        return c0719j0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0719j0 c0719j0 = (C0719j0) create((C0738t0) obj, (d) obj2);
        y yVar = y.f10150a;
        c0719j0.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        C0744w0 c0744w0 = ((C0738t0) this.f10414d).f10495a;
        C0744w0.a(c0744w0, c0744w0.f10516h, this.f10415e, 1);
        return y.f10150a;
    }
}
