package p065r;

import D2.c;
import D2.e;
import E2.w;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p054o0.A;
import p054o0.j;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f10297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f10298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f10299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f10300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ W f10301k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(InterfaceC0178w interfaceC0178w, c cVar, c cVar2, w wVar, W w3, d dVar) {
        super(2, dVar);
        this.f10297g = interfaceC0178w;
        this.f10298h = cVar;
        this.f10299i = cVar2;
        this.f10300j = wVar;
        this.f10301k = w3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        R0 r0 = new R0(this.f10297g, this.f10298h, this.f10299i, this.f10300j, this.f10301k, dVar);
        r0.f10296f = obj;
        return r0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((R0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10295e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            A a3 = (A) this.f10296f;
            this.f10295e = 1;
            obj = V0.e(a3, j.f9474e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        s sVar = (s) obj;
        y yVar = y.f10150a;
        W w3 = this.f10301k;
        InterfaceC0178w interfaceC0178w = this.f10297g;
        if (sVar != null) {
            sVar.a();
            AbstractC0180y.q(interfaceC0178w, null, null, new P0(w3, null), 3);
            this.f10298h.invoke(new p005b0.c(sVar.f9490c));
            return yVar;
        }
        AbstractC0180y.q(interfaceC0178w, null, null, new Q0(w3, null), 3);
        c cVar = this.f10299i;
        if (cVar == null) {
            return null;
        }
        cVar.invoke(new p005b0.c(((s) this.f10300j.f881d).f9490c));
        return yVar;
    }
}
