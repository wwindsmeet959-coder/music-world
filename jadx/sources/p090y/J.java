package p090y;

import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12331f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C c4, m0 m0Var, d dVar) {
        super(2, dVar);
        this.f12330e = c4;
        this.f12331f = m0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new J(this.f12330e, this.f12331f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12329d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f12329d = 1;
            Object objE = AbstractC0180y.e(new C0924g0(this.f12330e, this.f12331f, null), this);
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
