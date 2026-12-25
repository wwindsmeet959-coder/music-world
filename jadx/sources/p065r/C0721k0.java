package p065r;

import D2.e;
import Q2.InterfaceC0178w;
import p057p.j0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0721k0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f10428f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0721k0(C0727n0 c0727n0, long j4, d dVar) {
        super(2, dVar);
        this.f10427e = c0727n0;
        this.f10428f = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0721k0(this.f10427e, this.f10428f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0721k0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10426d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0744w0 c0744w0 = this.f10427e.f10451F;
            j0 j0Var = j0.f9893e;
            C0719j0 c0719j0 = new C0719j0(this.f10428f, null);
            this.f10426d = 1;
            if (c0744w0.e(j0Var, c0719j0, this) == aVar) {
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
