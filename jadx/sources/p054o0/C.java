package p054o0;

import A.J;
import D2.e;
import J.V;
import L.d;
import P0.b;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.C0164h;
import Q2.EnumC0179x;
import V.p;
import java.util.ArrayList;
import p013d1.S;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.k0;
import p079u2.k;
import p083v2.a;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p implements b, k0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f9437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f9438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f9439s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f9440t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B f9441u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i f9445y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f9442v = w.f9516a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f9443w = new d(new A[16]);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f9444x = new d(new A[16]);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f9446z = 0;

    public C(Object obj, Object obj2, Object[] objArr, e eVar) {
        this.f9437q = obj;
        this.f9438r = obj2;
        this.f9439s = objArr;
        this.f9440t = eVar;
    }

    @Override // V.p
    public final void B0() {
        K0();
    }

    public final Object I0(e eVar, p079u2.d dVar) {
        C0164h c0164h = new C0164h(1, S.m(dVar));
        c0164h.r();
        A a3 = new A(this, c0164h);
        synchronized (this.f9443w) {
            this.f9443w.c(a3);
            new k(S.m(S.h(eVar, a3, a3)), a.f12117d).resumeWith(y.f10150a);
        }
        c0164h.t(new J(20, a3));
        return c0164h.q();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void J0(i iVar, j jVar) {
        d dVar;
        int i4;
        Object[] objArr;
        int i5;
        A a3;
        C0164h c0164h;
        C0164h c0164h2;
        synchronized (this.f9443w) {
            d dVar2 = this.f9444x;
            dVar2.d(dVar2.f2478f, this.f9443w);
        }
        try {
            int iOrdinal = jVar.ordinal();
            if (iOrdinal == 0) {
                dVar = this.f9444x;
                i4 = dVar.f2478f;
                if (i4 > 0) {
                    objArr = dVar.f2476d;
                    i5 = 0;
                    do {
                        a3 = (A) objArr[i5];
                        if (jVar == a3.f9433g && (c0164h = a3.f9432f) != null) {
                            a3.f9432f = null;
                            c0164h.resumeWith(iVar);
                        }
                        i5++;
                    } while (i5 < i4);
                }
            } else if (iOrdinal == 1) {
                d dVar3 = this.f9444x;
                int i6 = dVar3.f2478f;
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    Object[] objArr2 = dVar3.f2476d;
                    do {
                        A a4 = (A) objArr2[i7];
                        if (jVar == a4.f9433g && (c0164h2 = a4.f9432f) != null) {
                            a4.f9432f = null;
                            c0164h2.resumeWith(iVar);
                        }
                        i7--;
                    } while (i7 >= 0);
                }
            } else if (iOrdinal == 2) {
                dVar = this.f9444x;
                i4 = dVar.f2478f;
                if (i4 > 0) {
                    objArr = dVar.f2476d;
                    i5 = 0;
                    do {
                        a3 = (A) objArr[i5];
                        if (jVar == a3.f9433g) {
                            a3.f9432f = null;
                            c0164h.resumeWith(iVar);
                        }
                        i5++;
                    } while (i5 < i4);
                }
            }
        } finally {
            this.f9444x.h();
        }
    }

    public final void K0() {
        B b4 = this.f9441u;
        if (b4 != null) {
            b4.s(new V("Pointer input was reset", 4));
            this.f9441u = null;
        }
    }

    @Override // P0.b
    public final float a() {
        return AbstractC0807f.v(this).f11143t.a();
    }

    @Override // p077u0.k0
    public final void a0() {
        K0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p077u0.k0
    public final void f0() {
        i iVar = this.f9445y;
        if (iVar == null) {
            return;
        }
        ?? r4 = iVar.f9470a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((s) r4.get(i4)).f9491d) {
                ArrayList arrayList = new ArrayList(r4.size());
                int size2 = r4.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    s sVar = (s) r4.get(i5);
                    long j4 = sVar.f9488a;
                    boolean z3 = sVar.f9491d;
                    long j5 = sVar.f9489b;
                    long j6 = sVar.f9490c;
                    arrayList.add(new s(j4, j5, j6, false, sVar.f9492e, j5, j6, z3, z3, 1, 0L));
                }
                i iVar2 = new i(arrayList, null);
                this.f9442v = iVar2;
                J0(iVar2, j.f9473d);
                J0(iVar2, j.f9474e);
                J0(iVar2, j.f9475f);
                this.f9445y = null;
                return;
            }
        }
    }

    @Override // p077u0.k0
    public final void j() {
        K0();
    }

    @Override // P0.b
    public final float p() {
        return AbstractC0807f.v(this).f11143t.p();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p077u0.k0
    public final void t0(i iVar, j jVar, long j4) {
        this.f9446z = j4;
        if (jVar == j.f9473d) {
            this.f9442v = iVar;
        }
        if (this.f9441u == null) {
            this.f9441u = AbstractC0180y.q(w0(), null, EnumC0179x.f2999g, new B(this, null), 1);
        }
        J0(iVar, jVar);
        ?? r5 = iVar.f9470a;
        int size = r5.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!q.c((s) r5.get(i4))) {
                this.f9445y = iVar;
            }
        }
        iVar = null;
        this.f9445y = iVar;
    }
}
