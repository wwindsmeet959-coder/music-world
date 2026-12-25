package p031i0;

import A.G;
import A.J;
import D2.c;
import E2.m;
import I0.C0091h;
import java.util.ArrayList;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.C0518u;
import p009c0.D;
import p009c0.S;
import p015e0.d;
import p046m0.a;
import p067r2.t;

/* JADX INFO: renamed from: i0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0618c extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f8440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8441c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8442d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8443e = C0518u.f7299h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f8444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0507i f8446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f8447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J f8448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f8456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8457s;

    public C0618c() {
        int i4 = G.f8411a;
        this.f8444f = t.f10570d;
        this.f8445g = true;
        this.f8448j = new J(16, this);
        this.f8449k = "";
        this.f8453o = 1.0f;
        this.f8454p = 1.0f;
        this.f8457s = true;
    }

    @Override // p031i0.C
    public final void a(d dVar) {
        if (this.f8457s) {
            float[] fArrA = this.f8440b;
            if (fArrA == null) {
                fArrA = D.a();
                this.f8440b = fArrA;
            } else {
                D.d(fArrA);
            }
            D.h(fArrA, this.f8455q + this.f8451m, this.f8456r + this.f8452n, 0.0f);
            D.e(fArrA, this.f8450l);
            D.f(fArrA, this.f8453o, this.f8454p, 1.0f);
            D.h(fArrA, -this.f8451m, -this.f8452n, 0.0f);
            this.f8457s = false;
        }
        if (this.f8445g) {
            if (!this.f8444f.isEmpty()) {
                C0507i c0507iH = this.f8446h;
                if (c0507iH == null) {
                    c0507iH = AbstractC0514p.h();
                    this.f8446h = c0507iH;
                }
                AbstractC0617b.d(this.f8444f, c0507iH);
            }
            this.f8445g = false;
        }
        C0091h c0091hI = dVar.I();
        long jO = c0091hI.o();
        c0091hI.j().n();
        try {
            G g4 = (G) c0091hI.f1744e;
            float[] fArr = this.f8440b;
            C0091h c0091h = (C0091h) g4.f30e;
            if (fArr != null) {
                c0091h.j().t(fArr);
            }
            C0507i c0507i = this.f8446h;
            if (!this.f8444f.isEmpty() && c0507i != null) {
                c0091h.j().m(c0507i, 1);
            }
            ArrayList arrayList = this.f8441c;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((C) arrayList.get(i4)).a(dVar);
            }
        } finally {
            a.j(c0091hI, jO);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.c, E2.m] */
    @Override // p031i0.C
    public final c b() {
        return this.f8447i;
    }

    @Override // p031i0.C
    public final void d(J j4) {
        this.f8447i = j4;
    }

    public final void e(int i4, C c4) {
        ArrayList arrayList = this.f8441c;
        if (i4 < arrayList.size()) {
            arrayList.set(i4, c4);
        } else {
            arrayList.add(c4);
        }
        g(c4);
        c4.d(this.f8448j);
        c();
    }

    public final void f(long j4) {
        if (this.f8442d && j4 != 16) {
            long j5 = this.f8443e;
            if (j5 == 16) {
                this.f8443e = j4;
                return;
            }
            int i4 = G.f8411a;
            if (C0518u.i(j5) == C0518u.i(j4) && C0518u.h(j5) == C0518u.h(j4) && C0518u.f(j5) == C0518u.f(j4)) {
                return;
            }
            this.f8442d = false;
            this.f8443e = C0518u.f7299h;
        }
    }

    public final void g(C c4) {
        if (!(c4 instanceof C0623h)) {
            if (c4 instanceof C0618c) {
                C0618c c0618c = (C0618c) c4;
                if (c0618c.f8442d && this.f8442d) {
                    f(c0618c.f8443e);
                    return;
                } else {
                    this.f8442d = false;
                    this.f8443e = C0518u.f7299h;
                    return;
                }
            }
            return;
        }
        C0623h c0623h = (C0623h) c4;
        AbstractC0514p abstractC0514p = c0623h.f8494b;
        if (this.f8442d && abstractC0514p != null) {
            if (abstractC0514p instanceof S) {
                f(((S) abstractC0514p).f7255e);
            } else {
                this.f8442d = false;
                this.f8443e = C0518u.f7299h;
            }
        }
        AbstractC0514p abstractC0514p2 = c0623h.f8499g;
        if (this.f8442d && abstractC0514p2 != null) {
            if (abstractC0514p2 instanceof S) {
                f(((S) abstractC0514p2).f7255e);
            } else {
                this.f8442d = false;
                this.f8443e = C0518u.f7299h;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f8449k);
        ArrayList arrayList = this.f8441c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C c4 = (C) arrayList.get(i4);
            sb.append("\t");
            sb.append(c4.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
