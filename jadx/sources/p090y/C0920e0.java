package p090y;

import D2.e;
import Q2.InterfaceC0178w;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: y.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0920e0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12431f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920e0(C c4, m0 m0Var, d dVar) {
        super(2, dVar);
        this.f12430e = c4;
        this.f12431f = m0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0920e0(this.f12430e, this.f12431f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0920e0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12429d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f12429d = 1;
            Object objD = b.d(this.f12430e, new C0928i0(this.f12431f, null), this);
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
