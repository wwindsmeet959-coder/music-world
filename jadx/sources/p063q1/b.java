package p063q1;

import D2.e;
import E2.l;
import J.C0126o0;
import J.R0;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import T2.A;
import p064q2.y;
import p079u2.d;
import p079u2.j;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p079u2.i f10108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f10109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0126o0 f10110g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p079u2.i iVar, A a3, C0126o0 c0126o0, d dVar) {
        super(2, dVar);
        this.f10108e = iVar;
        this.f10109f = a3;
        this.f10110g = c0126o0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new b(this.f10108e, this.f10109f, this.f10110g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10107d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            j jVar = j.f11434d;
            p079u2.i iVar = this.f10108e;
            boolean zA = l.a(iVar, jVar);
            C0126o0 c0126o0 = this.f10110g;
            A a3 = this.f10109f;
            if (zA) {
                R0 r0 = new R0(c0126o0, 2);
                this.f10107d = 1;
                a3.collect(r0, this);
                return aVar;
            }
            a aVar2 = new a(a3, c0126o0, null);
            this.f10107d = 2;
            if (AbstractC0180y.y(iVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
