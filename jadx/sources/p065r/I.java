package p065r;

import A.w;
import C.H;
import D2.e;
import G.C0079o;
import Q2.AbstractC0180y;
import p054o0.C;
import p058p0.c;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C0727n0 c0727n0, d dVar) {
        super(2, dVar);
        this.f10247f = c0727n0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        I i4 = new I(this.f10247f, dVar);
        i4.f10246e = obj;
        return i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10245d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f10246e;
            c cVar = new c();
            C0727n0 c0727n0 = this.f10247f;
            G g4 = new G(c0727n0, c4, new H(c0727n0, cVar, 4), new w(cVar, c0727n0, 26), new H(c0727n0, 0), new H(c0727n0, 1), new C0079o(cVar, c0727n0, 2), null);
            this.f10245d = 1;
            if (AbstractC0180y.e(g4, this) == aVar) {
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
