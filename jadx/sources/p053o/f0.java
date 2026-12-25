package p053o;

import D2.e;
import J.C0103d;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f9337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var, d dVar) {
        super(2, dVar);
        this.f9337g = h0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        f0 f0Var = new f0(this.f9337g, dVar);
        f0Var.f9336f = obj;
        return f0Var;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        float fI;
        InterfaceC0178w interfaceC0178w;
        a aVar = a.f12117d;
        int i4 = this.f9335e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w2 = (InterfaceC0178w) this.f9336f;
            fI = AbstractC0644e.i(interfaceC0178w2.n());
            interfaceC0178w = interfaceC0178w2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fI = this.f9334d;
            interfaceC0178w = (InterfaceC0178w) this.f9336f;
            p064q2.a.e(obj);
        }
        while (AbstractC0180y.n(interfaceC0178w)) {
            e0 e0Var = new e0(this.f9337g, fI);
            this.f9336f = interfaceC0178w;
            this.f9334d = fI;
            this.f9335e = 1;
            if (C0103d.I(getContext()).c(e0Var, this) == aVar) {
                return aVar;
            }
        }
        return y.f10150a;
    }
}
