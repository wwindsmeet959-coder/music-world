package p090y;

import C.X;
import D2.e;
import Q2.InterfaceC0178w;
import p054o0.C;
import p064q2.y;
import p065r.V0;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class K extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f12335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f12336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(C c4, X x3, d dVar) {
        super(2, dVar);
        this.f12335e = c4;
        this.f12336f = x3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new K(this.f12335e, this.f12336f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12334d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0940t c0940t = new C0940t(this.f12336f, 1);
            this.f12334d = 1;
            if (V0.d(this.f12335e, c0940t, this) == aVar) {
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
