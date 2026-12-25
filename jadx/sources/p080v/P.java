package p080v;

import E2.w;
import I0.C0091h;
import P0.a;
import T.l;
import T.s;
import android.os.Trace;
import java.util.List;
import p041l.z;
import p069s0.X;
import p069s0.Z;
import p076u.i;

/* JADX INFO: loaded from: classes.dex */
public final class P implements D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f11575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X f11576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f11580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0091h f11582m;

    public P(C0091h c0091h, int i4, long j4, Q q4) {
        this.f11582m = c0091h;
        this.f11573d = i4;
        this.f11574e = j4;
        this.f11575f = q4;
    }

    @Override // p080v.D
    public final void a() {
        this.f11581l = true;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0153 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:70:0x0111, B:72:0x0119, B:74:0x011f, B:78:0x012b, B:81:0x0144, B:82:0x014b, B:84:0x0153, B:88:0x0163, B:89:0x0169), top: B:125:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0163 A[Catch: all -> 0x0142, LOOP:1: B:82:0x014b->B:88:0x0163, LOOP_END, TryCatch #0 {all -> 0x0142, blocks: (B:70:0x0111, B:72:0x0119, B:74:0x011f, B:78:0x012b, B:81:0x0144, B:82:0x014b, B:84:0x0153, B:88:0x0163, B:89:0x0169), top: B:125:0x0111 }] */
    public final boolean b(C0840a c0840a) {
        List list;
        l lVar;
        if (!c()) {
            return false;
        }
        Object objB = ((i) ((v) this.f11582m.f1744e).f11660b.a()).b(this.f11573d);
        boolean z3 = this.f11576g != null;
        Q q4 = this.f11575f;
        if (!z3) {
            long jC = (objB == null || q4.f11583a.b(objB) < 0) ? q4.f11585c : q4.f11583a.c(objB);
            long jA = c0840a.a();
            if ((!this.f11581l || jA <= 0) && jC >= jA) {
                return true;
            }
            long jNanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (objB != null) {
                    z zVar = q4.f11583a;
                    int iB = zVar.b(objB);
                    q4.f11583a.e(Q.a(q4, jNanoTime2, iB >= 0 ? zVar.f8816c[iB] : 0L), objB);
                }
                q4.f11585c = Q.a(q4, jNanoTime2, q4.f11585c);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.f11581l) {
            if (!this.f11579j) {
                if (c0840a.a() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    X x3 = this.f11576g;
                    if (x3 == null) {
                        throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                    }
                    w wVar = new w();
                    x3.b(new p054o0.l(wVar, 5));
                    List list2 = (List) wVar.f881d;
                    if (list2 != null) {
                        lVar = new l();
                        lVar.f3284e = this;
                        lVar.f3282c = list2;
                        lVar.f3283d = new List[list2.size()];
                        if (list2.isEmpty()) {
                            throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                        }
                    } else {
                        lVar = null;
                    }
                    this.f11580k = lVar;
                    this.f11579j = true;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            l lVar2 = this.f11580k;
            if (lVar2 != null) {
                List[] listArr = (List[]) lVar2.f3283d;
                int i4 = lVar2.f3280a;
                List list3 = (List) lVar2.f3282c;
                if (i4 < list3.size()) {
                    if (((P) lVar2.f3284e).f11578i) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (lVar2.f3280a < list3.size()) {
                        try {
                            if (listArr[lVar2.f3280a] != null) {
                                list = listArr[lVar2.f3280a];
                                E2.l.b(list);
                                while (lVar2.f3281b < list.size()) {
                                    if (((P) list.get(lVar2.f3281b)).b(c0840a)) {
                                        lVar2.f3281b++;
                                    }
                                }
                                lVar2.f3281b = 0;
                                lVar2.f3280a++;
                            } else if (c0840a.a() > 0) {
                                int i5 = lVar2.f3280a;
                                E e4 = (E) list3.get(i5);
                                s sVar = e4.f11540a;
                                C c4 = new C(e4);
                                sVar.invoke(c4);
                                listArr[i5] = c4.f11538a;
                                list = listArr[lVar2.f3280a];
                                E2.l.b(list);
                                while (lVar2.f3281b < list.size()) {
                                    if (((P) list.get(lVar2.f3281b)).b(c0840a)) {
                                        lVar2.f3281b++;
                                    }
                                }
                                lVar2.f3281b = 0;
                                lVar2.f3280a++;
                            }
                            Trace.endSection();
                            return true;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Trace.endSection();
                }
            }
        }
        if (!this.f11577h) {
            long j4 = this.f11574e;
            if (!a.k(j4)) {
                long jC2 = (objB == null || q4.f11584b.b(objB) < 0) ? q4.f11586d : q4.f11584b.c(objB);
                long jA2 = c0840a.a();
                if ((!this.f11581l || jA2 <= 0) && jC2 >= jA2) {
                    return true;
                }
                long jNanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    e(j4);
                    Trace.endSection();
                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                    if (objB != null) {
                        z zVar2 = q4.f11584b;
                        int iB2 = zVar2.b(objB);
                        q4.f11584b.e(Q.a(q4, jNanoTime4, iB2 >= 0 ? zVar2.f8816c[iB2] : 0L), objB);
                    }
                    q4.f11586d = Q.a(q4, jNanoTime4, q4.f11586d);
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f11578i) {
            int iC = ((i) ((v) this.f11582m.f1744e).f11660b.a()).c();
            int i4 = this.f11573d;
            if (i4 >= 0 && i4 < iC) {
                return true;
            }
        }
        return false;
    }

    @Override // p080v.D
    public final void cancel() {
        if (this.f11578i) {
            return;
        }
        this.f11578i = true;
        X x3 = this.f11576g;
        if (x3 != null) {
            x3.a();
        }
        this.f11576g = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.f11576g != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        C0091h c0091h = this.f11582m;
        i iVar = (i) ((v) c0091h.f1744e).f11660b.a();
        int i4 = this.f11573d;
        Object objD = iVar.d(i4);
        this.f11576g = ((Z) c0091h.f1745f).a().g(objD, ((v) c0091h.f1744e).a(objD, i4, iVar.b(i4)));
    }

    public final void e(long j4) {
        if (this.f11578i) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f11577h) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.f11577h = true;
        X x3 = this.f11576g;
        if (x3 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int iC = x3.c();
        for (int i4 = 0; i4 < iC; i4++) {
            x3.d(i4, j4);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f11573d);
        sb.append(", constraints = ");
        sb.append((Object) a.l(this.f11574e));
        sb.append(", isComposed = ");
        sb.append(this.f11576g != null);
        sb.append(", isMeasured = ");
        sb.append(this.f11577h);
        sb.append(", isCanceled = ");
        sb.append(this.f11578i);
        sb.append(" }");
        return sb.toString();
    }
}
