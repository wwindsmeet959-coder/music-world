package p065r;

import D2.e;
import P0.o;
import Q2.InterfaceC0178w;
import p057p.q0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0713g0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f10395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0713g0(C0727n0 c0727n0, long j4, d dVar) {
        super(2, dVar);
        this.f10394e = c0727n0;
        this.f10395f = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0713g0(this.f10394e, this.f10395f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0713g0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objInvokeSuspend;
        a aVar = a.f12117d;
        int i4 = this.f10393d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0744w0 c0744w0 = this.f10394e.f10451F;
            this.f10393d = 1;
            T t4 = c0744w0.f10512d;
            T t5 = T.f10319e;
            long j4 = this.f10395f;
            long jA = t4 == t5 ? o.a(j4, 0.0f, 0.0f, 1) : o.a(j4, 0.0f, 0.0f, 2);
            C0740u0 c0740u0 = new C0740u0(c0744w0, null);
            q0 q0Var = c0744w0.f10510b;
            if (q0Var == null || !(c0744w0.f10509a.d() || c0744w0.f10509a.a())) {
                C0740u0 c0740u1 = new C0740u0(c0744w0, this);
                c0740u1.f10499f = jA;
                objInvokeSuspend = c0740u1.invokeSuspend(yVar);
                if (objInvokeSuspend != aVar) {
                    objInvokeSuspend = yVar;
                }
            } else {
                objInvokeSuspend = q0Var.f(jA, c0740u0, this);
                if (objInvokeSuspend != aVar) {
                    objInvokeSuspend = yVar;
                }
            }
            if (objInvokeSuspend == aVar) {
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
