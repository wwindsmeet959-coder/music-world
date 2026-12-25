package p090y;

import D0.G;
import D0.I;
import D2.e;
import J0.w;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import p084w.c;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f12255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f12256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D0 f12258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J0 f12259i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(c cVar, w wVar, C0914b0 c0914b0, D0 d4, J0 j4, d dVar) {
        super(2, dVar);
        this.f12255e = cVar;
        this.f12256f = wVar;
        this.f12257g = c0914b0;
        this.f12258h = d4;
        this.f12259i = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new B(this.f12255e, this.f12256f, this.f12257g, this.f12258h, this.f12259i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p005b0.d dVar;
        a aVar = a.f12117d;
        int i4 = this.f12254d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            l0 l0Var = this.f12257g.f12394a;
            G g4 = this.f12258h.f12288a;
            this.f12254d = 1;
            int iD = I.d(this.f12256f.f2272b);
            this.f12259i.a(iD);
            if (iD < g4.f615a.f605a.f655a.length()) {
                dVar = g4.b(iD);
            } else if (iD != 0) {
                dVar = g4.b(iD - 1);
            } else {
                dVar = new p005b0.d(0.0f, 0.0f, 1.0f, (int) (q0.a(l0Var.f12520b, l0Var.f12525g, l0Var.f12526h, q0.f12569a, 1) & 4294967295L));
            }
            Object objA = this.f12255e.a(dVar, this);
            if (objA != aVar) {
                objA = yVar;
            }
            if (objA == aVar) {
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
