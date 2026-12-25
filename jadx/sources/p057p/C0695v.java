package p057p;

import D2.f;
import Q2.AbstractC0180y;
import p005b0.c;
import p064q2.y;
import p065r.W;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0695v extends i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ W f9973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ long f9974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9975h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0695v(AbstractC0684j abstractC0684j, d dVar, int i4) {
        super(3, dVar);
        this.f9971d = i4;
        this.f9975h = abstractC0684j;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        W w3 = (W) obj;
        c cVar = (c) obj2;
        switch (this.f9971d) {
            case 0:
                long j4 = cVar.f7060a;
                C0695v c0695v = new C0695v((C0696w) this.f9975h, (d) obj3, 0);
                c0695v.f9973f = w3;
                c0695v.f9974g = j4;
                return c0695v.invokeSuspend(y.f10150a);
            default:
                long j5 = cVar.f7060a;
                C0695v c0695v2 = new C0695v((A) this.f9975h, (d) obj3, 1);
                c0695v2.f9973f = w3;
                c0695v2.f9974g = j5;
                return c0695v2.invokeSuspend(y.f10150a);
        }
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        Object objE2;
        switch (this.f9971d) {
            case 0:
                a aVar = a.f12117d;
                int i4 = this.f9972e;
                y yVar = y.f10150a;
                if (i4 == 0) {
                    p064q2.a.e(obj);
                    W w3 = this.f9973f;
                    long j4 = this.f9974g;
                    C0696w c0696w = (C0696w) this.f9975h;
                    if (c0696w.f9888w) {
                        this.f9972e = 1;
                        p068s.i iVar = c0696w.f9884s;
                        if (iVar == null || (objE = AbstractC0180y.e(new C0676d(w3, j4, iVar, c0696w, null), this)) != aVar) {
                            objE = yVar;
                        }
                        if (objE == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return yVar;
            default:
                a aVar2 = a.f12117d;
                int i5 = this.f9972e;
                y yVar2 = y.f10150a;
                if (i5 == 0) {
                    p064q2.a.e(obj);
                    W w4 = this.f9973f;
                    long j5 = this.f9974g;
                    A a3 = (A) this.f9975h;
                    if (a3.f9888w) {
                        this.f9972e = 1;
                        p068s.i iVar2 = a3.f9884s;
                        if (iVar2 == null || (objE2 = AbstractC0180y.e(new C0676d(w4, j5, iVar2, a3, null), this)) != aVar2) {
                            objE2 = yVar2;
                        }
                        if (objE2 == aVar2) {
                            return aVar2;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return yVar2;
        }
    }
}
