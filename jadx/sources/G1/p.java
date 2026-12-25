package G1;

import T2.InterfaceC0193g;
import p028h1.C0593c;
import p028h1.C0613x;
import p028h1.Q;
import p028h1.T;
import p028h1.a0;
import p028h1.c0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f1360e;

    public /* synthetic */ p(InterfaceC0193g interfaceC0193g, int i4) {
        this.f1359d = i4;
        this.f1360e = interfaceC0193g;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) throws Throwable {
        o oVar;
        w wVar;
        C0613x c0613x;
        android.support.v4.media.session.b aVar = Q1.b.f2897i;
        Q1.g gVar = null;
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0193g interfaceC0193g = this.f1360e;
        p083v2.a aVar2 = p083v2.a.f12117d;
        switch (this.f1359d) {
            case 0:
                if (dVar instanceof o) {
                    oVar = (o) dVar;
                    int i4 = oVar.f1357e;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        oVar.f1357e = i4 - Integer.MIN_VALUE;
                    } else {
                        oVar = new o(this, dVar);
                    }
                } else {
                    oVar = new o(this, dVar);
                }
                Object obj2 = oVar.f1356d;
                int i5 = oVar.f1357e;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj2);
                    return yVar;
                }
                p064q2.a.e(obj2);
                long j4 = ((p005b0.f) obj).f7074a;
                if (j4 == 9205357640488583168L) {
                    gVar = Q1.g.f2907c;
                } else {
                    Q1.e eVar = D.f1316b;
                    if (p005b0.f.e(j4) >= 0.5d && p005b0.f.b(j4) >= 0.5d) {
                        float fE = p005b0.f.e(j4);
                        android.support.v4.media.session.b aVar3 = (Float.isInfinite(fE) || Float.isNaN(fE)) ? aVar : new Q1.a(G2.a.H(p005b0.f.e(j4)));
                        float fB = p005b0.f.b(j4);
                        if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                            aVar = new Q1.a(G2.a.H(p005b0.f.b(j4)));
                        }
                        gVar = new Q1.g(aVar3, aVar);
                    }
                }
                if (gVar == null) {
                    return yVar;
                }
                oVar.f1357e = 1;
                return interfaceC0193g.emit(gVar, oVar) == aVar2 ? aVar2 : yVar;
            case 1:
                if (dVar instanceof w) {
                    wVar = (w) dVar;
                    int i6 = wVar.f1387e;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        wVar.f1387e = i6 - Integer.MIN_VALUE;
                    } else {
                        wVar = new w(this, dVar);
                    }
                } else {
                    wVar = new w(this, dVar);
                }
                Object obj3 = wVar.f1386d;
                int i7 = wVar.f1387e;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj3);
                    return yVar;
                }
                p064q2.a.e(obj3);
                long j5 = ((P0.a) obj).f2755a;
                Q1.e eVar2 = D.f1316b;
                if (!P0.a.k(j5)) {
                    android.support.v4.media.session.b aVar4 = P0.a.d(j5) ? new Q1.a(P0.a.h(j5)) : aVar;
                    if (P0.a.c(j5)) {
                        aVar = new Q1.a(P0.a.g(j5));
                    }
                    gVar = new Q1.g(aVar4, aVar);
                }
                if (gVar == null) {
                    return yVar;
                }
                wVar.f1387e = 1;
                return interfaceC0193g.emit(gVar, wVar) == aVar2 ? aVar2 : yVar;
            default:
                if (dVar instanceof C0613x) {
                    c0613x = (C0613x) dVar;
                    int i8 = c0613x.f8159e;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c0613x.f8159e = i8 - Integer.MIN_VALUE;
                    } else {
                        c0613x = new C0613x(this, dVar);
                    }
                } else {
                    c0613x = new C0613x(this, dVar);
                }
                Object obj4 = c0613x.f8158d;
                int i9 = c0613x.f8159e;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj4);
                    return yVar;
                }
                p064q2.a.e(obj4);
                a0 a0Var = (a0) obj;
                if (a0Var instanceof T) {
                    throw ((T) a0Var).f8063b;
                }
                if (a0Var instanceof C0593c) {
                    Object obj5 = ((C0593c) a0Var).f8088b;
                    c0613x.f8159e = 1;
                    return interfaceC0193g.emit(obj5, c0613x) == aVar2 ? aVar2 : yVar;
                }
                if (a0Var instanceof Q ? true : a0Var instanceof c0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                throw new B1.c();
        }
    }
}
