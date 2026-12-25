package p049n;

import A.G;
import D2.e;
import J.C0103d;
import J.C0126o0;
import J.InterfaceC0102c0;
import T2.C0190d;
import p053o.h0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f9045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9046g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h0 h0Var, InterfaceC0102c0 interfaceC0102c0, d dVar) {
        super(2, dVar);
        this.f9045f = h0Var;
        this.f9046g = interfaceC0102c0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        f fVar = new f(this.f9045f, this.f9046g, dVar);
        fVar.f9044e = obj;
        return fVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((C0126o0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9043d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0126o0 c0126o0 = (C0126o0) this.f9044e;
            h0 h0Var = this.f9045f;
            G gW = C0103d.W(new C0639e(h0Var, 0));
            C0190d c0190d = new C0190d(c0126o0, h0Var, this.f9046g, 3);
            this.f9043d = 1;
            if (gW.collect(c0190d, this) == aVar) {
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
