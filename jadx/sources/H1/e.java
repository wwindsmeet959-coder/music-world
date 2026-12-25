package H1;

import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.U;
import p013d1.S;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.m f1461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y2.i f1462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f1463d;

    public e(n nVar, P1.m mVar, Y2.i iVar, j jVar) {
        this.f1460a = nVar;
        this.f1461b = mVar;
        this.f1462c = iVar;
        this.f1463d = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(w2.c cVar) throws Throwable {
        d dVar;
        Y2.i iVar;
        int andDecrement;
        int i4;
        e eVar;
        Object obj;
        Throwable th;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i5 = dVar.f1459h;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dVar.f1459h = i5 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj2 = dVar.f1457f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i6 = dVar.f1459h;
        try {
            if (i6 == 0) {
                p064q2.a.e(obj2);
                dVar.f1455d = this;
                iVar = this.f1462c;
                dVar.f1456e = iVar;
                dVar.f1459h = 1;
                iVar.getClass();
                do {
                    andDecrement = Y2.h.f5339g.getAndDecrement(iVar);
                    i4 = iVar.f5340a;
                } while (andDecrement > i4);
                Object obj3 = y.f10150a;
                if (andDecrement <= 0) {
                    C0164h c0164hK = AbstractC0180y.k(S.m(dVar));
                    try {
                        if (!iVar.a(c0164hK)) {
                            while (true) {
                                int andDecrement2 = Y2.h.f5339g.getAndDecrement(iVar);
                                if (andDecrement2 <= i4) {
                                    if (andDecrement2 > 0) {
                                        c0164hK.e(obj3, iVar.f5341b);
                                        break;
                                    }
                                    if (iVar.a(c0164hK)) {
                                        break;
                                    }
                                }
                            }
                        }
                        Object objQ = c0164hK.q();
                        if (objQ != aVar) {
                            objQ = obj3;
                        }
                        if (objQ == aVar) {
                            obj3 = objQ;
                        }
                    } catch (Throwable th2) {
                        c0164hK.z();
                        throw th2;
                    }
                }
                if (obj3 == aVar) {
                    return aVar;
                }
                eVar = this;
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = (Y2.e) dVar.f1455d;
                    try {
                        p064q2.a.e(obj2);
                        g gVar = (g) obj2;
                        ((Y2.h) obj).b();
                        return gVar;
                    } catch (Throwable th3) {
                        th = th3;
                        ((Y2.h) obj).b();
                        throw th;
                    }
                }
                Y2.i iVar2 = dVar.f1456e;
                eVar = (e) dVar.f1455d;
                p064q2.a.e(obj2);
                iVar = iVar2;
            }
            G1.j jVar = new G1.j(1, eVar);
            dVar.f1455d = iVar;
            dVar.f1456e = null;
            dVar.f1459h = 2;
            Object objY = AbstractC0180y.y(p079u2.j.f11434d, new U(jVar, null), dVar);
            if (objY == aVar) {
                return aVar;
            }
            obj = iVar;
            obj2 = objY;
            g gVar2 = (g) obj2;
            ((Y2.h) obj).b();
            return gVar2;
        } catch (Throwable th4) {
            obj = iVar;
            th = th4;
            ((Y2.h) obj).b();
            throw th;
        }
    }
}
