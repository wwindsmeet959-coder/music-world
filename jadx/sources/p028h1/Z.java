package p028h1;

import A.G;
import D2.e;
import Y2.a;
import Y2.c;
import Y2.d;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8082a = d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f8083b = new G(27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f8084c = new G(new Y(2, null));

    public Z(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f8083b.f30e).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(D2.c cVar, w2.c cVar2) {
        W w3;
        c cVar3;
        Throwable th;
        a aVar;
        if (cVar2 instanceof W) {
            w3 = (W) cVar2;
            int i4 = w3.f8076h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w3.f8076h = i4 - Integer.MIN_VALUE;
            } else {
                w3 = new W(this, cVar2);
            }
        } else {
            w3 = new W(this, cVar2);
        }
        Object obj = w3.f8074f;
        p083v2.a aVar2 = p083v2.a.f12117d;
        int i5 = w3.f8076h;
        try {
            if (i5 == 0) {
                p064q2.a.e(obj);
                w3.f8072d = cVar;
                cVar3 = this.f8082a;
                w3.f8073e = cVar3;
                w3.f8076h = 1;
                if (cVar3.c(null, w3) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) w3.f8072d;
                    try {
                        p064q2.a.e(obj);
                        ((c) aVar).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        ((c) aVar).e(null);
                        throw th;
                    }
                }
                c cVar4 = w3.f8073e;
                D2.c cVar5 = (D2.c) w3.f8072d;
                p064q2.a.e(obj);
                cVar3 = cVar4;
                cVar = cVar5;
            }
            w3.f8072d = cVar3;
            w3.f8073e = null;
            w3.f8076h = 2;
            Object objInvoke = cVar.invoke(w3);
            if (objInvoke == aVar2) {
                return aVar2;
            }
            c cVar6 = cVar3;
            obj = objInvoke;
            aVar = cVar6;
            ((c) aVar).e(null);
            return obj;
        } catch (Throwable th3) {
            c cVar7 = cVar3;
            th = th3;
            aVar = cVar7;
            ((c) aVar).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(e eVar, w2.c cVar) {
        X x3;
        c cVar2;
        Throwable th;
        boolean z3;
        if (cVar instanceof X) {
            x3 = (X) cVar;
            int i4 = x3.f8081h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                x3.f8081h = i4 - Integer.MIN_VALUE;
            } else {
                x3 = new X(this, cVar);
            }
        } else {
            x3 = new X(this, cVar);
        }
        Object obj = x3.f8079f;
        Object obj2 = p083v2.a.f12117d;
        int i5 = x3.f8081h;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = x3.f8078e;
            cVar2 = x3.f8077d;
            try {
                p064q2.a.e(obj);
                if (z3) {
                    cVar2.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z3) {
                    cVar2.e(null);
                }
                throw th;
            }
        }
        p064q2.a.e(obj);
        c cVar3 = this.f8082a;
        boolean zD = cVar3.d(null);
        try {
            Object objValueOf = Boolean.valueOf(zD);
            x3.f8077d = cVar3;
            x3.f8078e = zD;
            x3.f8081h = 1;
            Object objInvoke = eVar.invoke(objValueOf, x3);
            if (objInvoke == obj2) {
                return obj2;
            }
            cVar2 = cVar3;
            obj = objInvoke;
            z3 = zD;
            if (z3) {
                cVar2.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            cVar2 = cVar3;
            th = th3;
            z3 = zD;
            if (z3) {
                cVar2.e(null);
            }
            throw th;
        }
    }
}
