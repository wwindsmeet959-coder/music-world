package p065r;

import A.J;
import D2.e;
import E2.t;
import G.u;
import p053o.AbstractC0644e;
import p053o.C0652m;
import p053o.C0653n;
import p053o.S;
import p053o.Z;
import p053o.n0;
import p053o.o0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0707d0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f10376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f10377h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0707d0(C0744w0 c0744w0, long j4, t tVar, d dVar) {
        super(2, dVar);
        this.f10375f = c0744w0;
        this.f10376g = j4;
        this.f10377h = tVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0707d0 c0707d0 = new C0707d0(this.f10375f, this.f10376g, this.f10377h, dVar);
        c0707d0.f10374e = obj;
        return c0707d0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0707d0) create((C0738t0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10373d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0738t0 c0738t0 = (C0738t0) this.f10374e;
            C0744w0 c0744w0 = this.f10375f;
            float f4 = c0744w0.f(this.f10376g);
            u uVar = new u(this.f10377h, c0744w0, c0738t0, 3);
            this.f10373d = 1;
            S sL = AbstractC0644e.l(0.0f, 0.0f, null, 7);
            n0 n0Var = o0.f9387a;
            Float f5 = new Float(0.0f);
            Float f6 = new Float(f4);
            C0653n c0653n = new C0653n(new Float(0.0f).floatValue());
            Object objC = AbstractC0644e.c(new C0652m(n0Var, f5, c0653n, 56), new Z(sL, n0Var, f5, f6, c0653n), Long.MIN_VALUE, new J(uVar), this);
            if (objC != aVar) {
                objC = yVar;
            }
            if (objC != aVar) {
                objC = yVar;
            }
            if (objC == aVar) {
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
