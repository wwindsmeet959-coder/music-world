package p057p;

import Q2.AbstractC0180y;
import V.p;
import p054o0.j;
import p054o0.q;
import p064q2.y;
import p068s.f;
import p068s.g;
import p068s.i;
import p077u0.k0;
import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class W extends p implements k0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f9810q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f9811r;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object I0(W w3, c cVar) {
        S s3;
        f fVar;
        w3.getClass();
        if (cVar instanceof S) {
            s3 = (S) cVar;
            int i4 = s3.f9801h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s3.f9801h = i4 - Integer.MIN_VALUE;
            } else {
                s3 = new S(w3, cVar);
            }
        } else {
            s3 = new S(w3, cVar);
        }
        Object obj = s3.f9799f;
        a aVar = a.f12117d;
        int i5 = s3.f9801h;
        if (i5 == 0) {
            p064q2.a.e(obj);
            if (w3.f9811r == null) {
                fVar = new f();
                i iVar = w3.f9810q;
                s3.f9797d = w3;
                s3.f9798e = fVar;
                s3.f9801h = 1;
                if (iVar.a(fVar, s3) == aVar) {
                    return aVar;
                }
            }
            return y.f10150a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f fVar2 = s3.f9798e;
        W w4 = s3.f9797d;
        p064q2.a.e(obj);
        fVar = fVar2;
        w3 = w4;
        w3.f9811r = fVar;
        return y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object J0(W w3, c cVar) {
        T t4;
        w3.getClass();
        if (cVar instanceof T) {
            t4 = (T) cVar;
            int i4 = t4.f9805g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t4.f9805g = i4 - Integer.MIN_VALUE;
            } else {
                t4 = new T(w3, cVar);
            }
        } else {
            t4 = new T(w3, cVar);
        }
        Object obj = t4.f9803e;
        a aVar = a.f12117d;
        int i5 = t4.f9805g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            f fVar = w3.f9811r;
            if (fVar != null) {
                g gVar = new g(fVar);
                i iVar = w3.f9810q;
                t4.f9802d = w3;
                t4.f9805g = 1;
                if (iVar.a(gVar, t4) == aVar) {
                    return aVar;
                }
            }
            return y.f10150a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        w3 = t4.f9802d;
        p064q2.a.e(obj);
        w3.f9811r = null;
        return y.f10150a;
    }

    @Override // V.p
    public final void B0() {
        K0();
    }

    public final void K0() {
        f fVar = this.f9811r;
        if (fVar != null) {
            this.f9810q.b(new g(fVar));
            this.f9811r = null;
        }
    }

    @Override // p077u0.k0
    public final void f0() {
        K0();
    }

    @Override // p077u0.k0
    public final void t0(p054o0.i iVar, j jVar, long j4) {
        if (jVar == j.f9474e) {
            int i4 = iVar.f9472c;
            if (q.d(i4, 4)) {
                AbstractC0180y.q(w0(), null, null, new U(this, null), 3);
            } else if (q.d(i4, 5)) {
                AbstractC0180y.q(w0(), null, null, new V(this, null), 3);
            }
        }
    }
}
