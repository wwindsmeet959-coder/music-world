package T0;

import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {
    @Override // p3.l
    public final void X(f fVar, f fVar2) {
        fVar.f3359b = fVar2;
    }

    @Override // p3.l
    public final void Y(f fVar, Thread thread) {
        fVar.f3358a = thread;
    }

    @Override // p3.l
    public final boolean s(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f3365e != cVar) {
                    return false;
                }
                gVar.f3365e = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p3.l
    public final boolean t(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f3364d != obj) {
                    return false;
                }
                gVar.f3364d = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p3.l
    public final boolean u(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f3366f != fVar) {
                    return false;
                }
                gVar.f3366f = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
