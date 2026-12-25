package p081v0;

import A.C0006c;
import B1.c;
import D2.e;
import Q2.InterfaceC0178w;
import T2.O;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O f11862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0898t0 f11863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(O o4, C0898t0 c0898t0, d dVar) {
        super(2, dVar);
        this.f11862e = o4;
        this.f11863f = c0898t0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new a1(this.f11862e, this.f11863f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((a1) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
        return a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f11861d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0006c c0006c = new C0006c(4, this.f11863f);
            this.f11861d = 1;
            if (this.f11862e.collect(c0006c, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        throw new c();
    }
}
