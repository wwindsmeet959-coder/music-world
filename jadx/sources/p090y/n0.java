package p090y;

import A.q;
import A.r;
import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f12545e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r rVar, d dVar) {
        super(2, dVar);
        this.f12545e = rVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new n0(this.f12545e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12544d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f12544d = 1;
            r rVar = this.f12545e;
            rVar.getClass();
            Object objE = AbstractC0180y.e(new q(rVar, null), this);
            if (objE != aVar) {
                objE = yVar;
            }
            if (objE == aVar) {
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
