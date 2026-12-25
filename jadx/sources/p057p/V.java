package p057p;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W f9809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(W w3, d dVar) {
        super(2, dVar);
        this.f9809e = w3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new V(this.f9809e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9808d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f9808d = 1;
            if (W.J0(this.f9809e, this) == aVar) {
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
