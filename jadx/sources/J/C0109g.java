package J;

import Q2.C0164h;
import java.util.ArrayList;

/* JADX INFO: renamed from: J.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0109g implements X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A.z f2003d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f2005f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2004e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f2006g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f2007h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0105e f2008i = new C0105e(0);

    public C0109g(A.z zVar) {
        this.f2003d = zVar;
    }

    @Override // p079u2.i
    public final Object A(Object obj, D2.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final void a(long j4) {
        Object objB;
        synchronized (this.f2004e) {
            try {
                ArrayList arrayList = this.f2006g;
                this.f2006g = this.f2007h;
                this.f2007h = arrayList;
                this.f2008i.set(0);
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0107f c0107f = (C0107f) arrayList.get(i4);
                    c0107f.getClass();
                    try {
                        objB = c0107f.f2000a.invoke(Long.valueOf(j4));
                    } catch (Throwable th) {
                        objB = p064q2.a.b(th);
                    }
                    c0107f.f2001b.resumeWith(objB);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // J.X
    public final Object c(D2.c cVar, p079u2.d dVar) {
        C0164h c0164h = new C0164h(1, p013d1.S.m(dVar));
        c0164h.r();
        C0107f c0107f = new C0107f(cVar, c0164h);
        synchronized (this.f2004e) {
            Throwable th = this.f2005f;
            if (th != null) {
                c0164h.resumeWith(p064q2.a.b(th));
            } else {
                boolean zIsEmpty = this.f2006g.isEmpty();
                this.f2006g.add(c0107f);
                if (zIsEmpty) {
                    this.f2008i.set(1);
                }
                c0164h.t(new A.w(this, c0107f, 5));
                if (zIsEmpty) {
                    try {
                        this.f2003d.a();
                    } catch (Throwable th2) {
                        synchronized (this.f2004e) {
                            try {
                                if (this.f2005f == null) {
                                    this.f2005f = th2;
                                    ArrayList arrayList = this.f2006g;
                                    int size = arrayList.size();
                                    for (int i4 = 0; i4 < size; i4++) {
                                        ((C0107f) arrayList.get(i4)).f2001b.resumeWith(p064q2.a.b(th2));
                                    }
                                    this.f2006g.clear();
                                    this.f2008i.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c0164h.q();
    }

    @Override // p079u2.i
    public final p079u2.g f(p079u2.h hVar) {
        return p018f.b.i(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i k(p079u2.h hVar) {
        return p018f.b.k(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i z(p079u2.i iVar) {
        return p018f.b.n(this, iVar);
    }
}
