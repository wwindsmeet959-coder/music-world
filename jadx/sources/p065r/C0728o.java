package p065r;

import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p057p.j0;
import p057p.l0;
import p057p.m0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0728o extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0732q f10466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f10467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f10468g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0728o(C0732q c0732q, j0 j0Var, e eVar, d dVar) {
        super(2, dVar);
        this.f10466e = c0732q;
        this.f10467f = j0Var;
        this.f10468g = eVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0728o(this.f10466e, this.f10467f, this.f10468g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0728o) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10465d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0732q c0732q = this.f10466e;
            m0 m0Var = c0732q.f10474c;
            C0730p c0730p = c0732q.f10473b;
            C0726n c0726n = new C0726n(c0732q, this.f10468g, null);
            this.f10465d = 1;
            m0Var.getClass();
            if (AbstractC0180y.e(new l0(this.f10467f, m0Var, c0726n, c0730p, null), this) == aVar) {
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
