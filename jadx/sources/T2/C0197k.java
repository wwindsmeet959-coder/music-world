package T2;

import p028h1.C0606p;

/* JADX INFO: renamed from: T2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0197k implements InterfaceC0192f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A.A f3482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0606p f3483e;

    public C0197k(A.A a3, C0606p c0606p) {
        this.f3482d = a3;
        this.f3483e = c0606p;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // T2.InterfaceC0192f
    public final Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) throws Throwable {
        C0196j c0196j;
        C0197k c0197k;
        T t4;
        C0606p c0606p;
        U2.t tVar;
        Throwable th;
        U2.t tVar2;
        if (dVar instanceof C0196j) {
            c0196j = (C0196j) dVar;
            int i4 = c0196j.f3478e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0196j.f3478e = i4 - Integer.MIN_VALUE;
            } else {
                c0196j = new C0196j(this, dVar);
            }
        } else {
            c0196j = new C0196j(this, dVar);
        }
        Object obj = c0196j.f3477d;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0196j.f3478e;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i5 == 0) {
            p064q2.a.e(obj);
            try {
                A.A a3 = this.f3482d;
                c0196j.f3480g = this;
                c0196j.f3481h = interfaceC0193g;
                c0196j.f3478e = 1;
                if (a3.collect(interfaceC0193g, c0196j) == aVar) {
                    return aVar;
                }
                c0197k = this;
                tVar = new U2.t(interfaceC0193g, c0196j.getContext());
                C0606p c0606p2 = c0197k.f3483e;
                c0196j.f3480g = tVar;
                c0196j.f3481h = null;
                c0196j.f3478e = 3;
                c0606p2.b(tVar, null, c0196j);
                if (yVar == aVar) {
                    return aVar;
                }
                tVar2 = tVar;
                tVar2.releaseIntercepted();
                return yVar;
            } catch (Throwable th2) {
                th = th2;
                c0197k = this;
                t4 = new T(th);
                c0606p = c0197k.f3483e;
                c0196j.f3480g = th;
                c0196j.f3481h = null;
                c0196j.f3478e = 2;
                if (F.c(t4, c0606p, th, c0196j) == aVar) {
                    return aVar;
                }
                throw th;
            }
        }
        if (i5 != 1) {
            if (i5 == 2) {
                Throwable th3 = (Throwable) c0196j.f3480g;
                p064q2.a.e(obj);
                throw th3;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar2 = (U2.t) c0196j.f3480g;
            try {
                p064q2.a.e(obj);
                tVar2.releaseIntercepted();
                return yVar;
            } catch (Throwable th4) {
                th = th4;
                tVar2.releaseIntercepted();
                throw th;
            }
        }
        interfaceC0193g = c0196j.f3481h;
        c0197k = (C0197k) c0196j.f3480g;
        try {
            p064q2.a.e(obj);
            tVar = new U2.t(interfaceC0193g, c0196j.getContext());
            try {
                C0606p c0606p3 = c0197k.f3483e;
                c0196j.f3480g = tVar;
                c0196j.f3481h = null;
                c0196j.f3478e = 3;
                c0606p3.b(tVar, null, c0196j);
                if (yVar == aVar) {
                    return aVar;
                }
                tVar2 = tVar;
                tVar2.releaseIntercepted();
                return yVar;
            } catch (Throwable th5) {
                th = th5;
                tVar2 = tVar;
                tVar2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            t4 = new T(th);
            c0606p = c0197k.f3483e;
            c0196j.f3480g = th;
            c0196j.f3481h = null;
            c0196j.f3478e = 2;
            if (F.c(t4, c0606p, th, c0196j) == aVar) {
                return aVar;
            }
            throw th;
        }
    }
}
