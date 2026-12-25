package p081v0;

import B1.c;
import D2.e;
import J0.C;
import J0.r;
import J0.x;
import Q2.C0164h;
import p013d1.S;
import p064q2.y;
import p079u2.d;
import p080v.M;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class P extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f11795f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q4, d dVar) {
        super(2, dVar);
        this.f11795f = q4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        P p4 = new P(this.f11795f, dVar);
        p4.f11794e = obj;
        return p4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((P) create((C0893q0) obj, (d) obj2)).invokeSuspend(y.f10150a);
        return a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f11793d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0893q0 c0893q0 = (C0893q0) this.f11794e;
            this.f11794e = c0893q0;
            Q q4 = this.f11795f;
            this.f11793d = 1;
            C0164h c0164h = new C0164h(1, S.m(this));
            c0164h.r();
            x xVar = q4.f11817e;
            r rVar = xVar.f2274a;
            rVar.a();
            xVar.f2275b.set(new C(xVar, rVar));
            c0164h.t(new M(c0893q0, q4, 4));
            if (c0164h.q() == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        throw new c();
    }
}
