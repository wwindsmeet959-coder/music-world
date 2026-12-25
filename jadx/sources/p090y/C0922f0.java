package p090y;

import C.A;
import C.d0;
import C.f0;
import D0.C0042a;
import D2.e;
import E2.v;
import Q2.InterfaceC0178w;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p065r.B;
import p065r.F;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: y.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0922f0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12436f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0922f0(C c4, m0 m0Var, d dVar) {
        super(2, dVar);
        this.f12435e = c4;
        this.f12436f = m0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0922f0(this.f12435e, this.f12436f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0922f0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12434d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f12434d = 1;
            m0 m0Var = this.f12436f;
            A a3 = new A(m0Var, 1);
            C0926h0 c0926h0 = new C0926h0(m0Var, 0);
            C0926h0 c0926h1 = new C0926h0(m0Var, 1);
            C0042a c0042a = new C0042a(13, m0Var);
            float f4 = F.f10224a;
            Object objD = b.d(this.f12435e, new B(p065r.A.f10171f, new v(), null, new f0(2, a3), c0042a, c0926h1, new d0(c0926h0, 1), null), this);
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD == aVar) {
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
