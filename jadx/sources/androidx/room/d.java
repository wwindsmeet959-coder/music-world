package androidx.room;

import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import T2.F;
import T2.InterfaceC0193g;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f6994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f6995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f6996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Callable f6997i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v vVar, InterfaceC0193g interfaceC0193g, String[] strArr, Callable callable, p079u2.d dVar) {
        super(2, dVar);
        this.f6994f = vVar;
        this.f6995g = interfaceC0193g;
        this.f6996h = strArr;
        this.f6997i = callable;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        d dVar2 = new d(this.f6994f, this.f6995g, this.f6996h, this.f6997i, dVar);
        dVar2.f6993e = obj;
        return dVar2;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f6992d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f6993e;
            S2.e eVarA = S2.l.a(-1, 6, null);
            A.A a3 = new A.A(this.f6996h, eVarA);
            eVarA.l(yVar);
            if (interfaceC0178w.n().f(B.f6977d) != null) {
                throw new ClassCastException();
            }
            AbstractC0174s abstractC0174sC = h.c(this.f6994f);
            S2.e eVarA2 = S2.l.a(0, 7, null);
            AbstractC0180y.q(interfaceC0178w, abstractC0174sC, null, new C0495c(this.f6994f, a3, eVarA, this.f6997i, eVarA2, null), 2);
            this.f6992d = 1;
            Object objH = F.h(this.f6995g, eVarA2, true, this);
            if (objH != aVar) {
                objH = yVar;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
