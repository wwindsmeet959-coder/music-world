package p076u;

import D2.e;
import Q2.InterfaceC0178w;
import p053o.AbstractC0644e;
import p053o.C0652m;
import p053o.S;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class u extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f11084e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, d dVar) {
        super(2, dVar);
        this.f11084e = wVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new u(this.f11084e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f11083d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0652m c0652m = this.f11084e.f11110w;
            Float f4 = new Float(0.0f);
            S sL = AbstractC0644e.l(0.0f, 400.0f, new Float(0.5f), 1);
            this.f11083d = 1;
            if (AbstractC0644e.e(c0652m, f4, sL, true, null, this, 8) == aVar) {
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
