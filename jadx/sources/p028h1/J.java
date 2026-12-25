package p028h1;

import A.C0006c;
import D2.e;
import Q2.C0170n;
import T2.F;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P f8027e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(P p4, d dVar) {
        super(2, dVar);
        this.f8027e = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new J(this.f8027e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create((InterfaceC0193g) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f8026d;
        y yVar = y.f10150a;
        P p4 = this.f8027e;
        if (i4 != 0) {
            if (i4 == 1) {
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
        }
        p064q2.a.e(obj);
        C0603m c0603m = p4.f8054h;
        this.f8026d = 1;
        Object objQ = ((C0170n) c0603m.f8134e).q(this);
        if (objQ != aVar) {
            objQ = yVar;
        }
        if (objQ == aVar) {
            return aVar;
        }
        InterfaceC0192f interfaceC0192fE = F.e(p4.f().f8084c, -1);
        C0006c c0006c = new C0006c(3, p4);
        this.f8026d = 2;
        return interfaceC0192fE.collect(c0006c, this) == aVar ? aVar : yVar;
    }
}
