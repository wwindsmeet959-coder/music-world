package G1;

import J.A0;
import J.C0103d;
import J.C0108f0;
import J.C0116j0;
import J.W;
import Q2.AbstractC0180y;
import Q2.m0;
import T2.F;
import T2.Q;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import p009c0.C0505g;
import p009c0.C0510l;
import p069s0.C0760i;
import p069s0.InterfaceC0761j;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p027h0.b implements A0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0082c f1363w = new C0082c(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V2.c f1364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Q f1365i = F.b(new p005b0.f(0));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0116j0 f1366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0108f0 f1367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0116j0 f1368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f1369m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p027h0.b f1370n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public D2.c f1371o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public D2.c f1372p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC0761j f1373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0116j0 f1376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0116j0 f1377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0116j0 f1378v;

    public r(P1.i iVar, F1.l lVar) {
        W w3 = W.f1975i;
        this.f1366j = C0103d.N(null, w3);
        this.f1367k = C0103d.L(1.0f);
        this.f1368l = C0103d.N(null, w3);
        e eVar = e.f1341a;
        this.f1369m = eVar;
        this.f1371o = f1363w;
        this.f1373q = C0760i.f10657b;
        this.f1374r = 1;
        this.f1376t = C0103d.N(eVar, w3);
        this.f1377u = C0103d.N(iVar, w3);
        this.f1378v = C0103d.N(lVar, w3);
    }

    @Override // J.A0
    public final void a() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            if (this.f1364h == null) {
                m0 m0VarB = AbstractC0180y.b();
                X2.e eVar = Q2.F.f2914a;
                V2.c cVarA = AbstractC0180y.a(p018f.b.n(m0VarB, V2.n.f5124a.f3039i));
                this.f1364h = cVarA;
                Object obj = this.f1370n;
                A0 a3 = obj instanceof A0 ? (A0) obj : null;
                if (a3 != null) {
                    a3.a();
                }
                if (this.f1375s) {
                    P1.h hVarA = P1.i.a((P1.i) this.f1377u.getValue());
                    hVarA.f2812b = ((F1.l) this.f1378v.getValue()).f1039b;
                    hVarA.f2829s = null;
                    Drawable drawable = hVarA.a().f2831B.f2796j;
                    P1.c cVar = S1.d.f3159a;
                    k(new g(drawable != null ? j(drawable) : null));
                } else {
                    AbstractC0180y.q(cVarA, null, null, new m(this, null), 3);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // p027h0.b
    public final void b(float f4) {
        this.f1367k.i(f4);
    }

    @Override // J.A0
    public final void c() {
        V2.c cVar = this.f1364h;
        if (cVar != null) {
            AbstractC0180y.c(cVar, null);
        }
        this.f1364h = null;
        Object obj = this.f1370n;
        A0 a3 = obj instanceof A0 ? (A0) obj : null;
        if (a3 != null) {
            a3.c();
        }
    }

    @Override // J.A0
    public final void d() {
        V2.c cVar = this.f1364h;
        if (cVar != null) {
            AbstractC0180y.c(cVar, null);
        }
        this.f1364h = null;
        Object obj = this.f1370n;
        A0 a3 = obj instanceof A0 ? (A0) obj : null;
        if (a3 != null) {
            a3.d();
        }
    }

    @Override // p027h0.b
    public final void e(C0510l c0510l) {
        this.f1368l.setValue(c0510l);
    }

    @Override // p027h0.b
    public final long h() {
        p027h0.b bVar = (p027h0.b) this.f1366j.getValue();
        if (bVar != null) {
            return bVar.h();
        }
        return 9205357640488583168L;
    }

    @Override // p027h0.b
    public final void i(p077u0.F f4) {
        p015e0.b bVar = f4.f11158d;
        p005b0.f fVar = new p005b0.f(bVar.b());
        Q q4 = this.f1365i;
        q4.getClass();
        q4.i(null, fVar);
        p027h0.b bVar2 = (p027h0.b) this.f1366j.getValue();
        if (bVar2 != null) {
            bVar2.g(f4, bVar.b(), this.f1367k.f(), (C0510l) this.f1368l.getValue());
        }
    }

    public final p027h0.b j(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return new X1.b(drawable.mutate());
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        C0505g c0505g = new C0505g(bitmap);
        int i4 = this.f1374r;
        p027h0.a aVar = new p027h0.a(c0505g, 0L, p3.d.f(bitmap.getWidth(), bitmap.getHeight()));
        aVar.f7975k = i4;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void k(i iVar) {
        P1.j jVar;
        p027h0.b bVarA;
        D2.c cVar;
        Object objA;
        A0 a3;
        A0 a4;
        i iVar2 = this.f1369m;
        i iVar3 = (i) this.f1371o.invoke(iVar);
        this.f1369m = iVar3;
        this.f1376t.setValue(iVar3);
        if (!(iVar3 instanceof h)) {
            if (iVar3 instanceof f) {
                jVar = ((f) iVar3).f1343b;
            } else {
                bVarA = null;
            }
            if (bVarA == null) {
                bVarA = iVar3.a();
            }
            this.f1370n = bVarA;
            this.f1366j.setValue(bVarA);
            if (this.f1364h != null && iVar2.a() != iVar3.a()) {
                objA = iVar2.a();
                if (objA instanceof A0) {
                    a3 = (A0) objA;
                } else {
                    a3 = null;
                }
                if (a3 != null) {
                    a3.d();
                }
                Object objA2 = iVar3.a();
                a4 = objA2 instanceof A0 ? (A0) objA2 : null;
                if (a4 != null) {
                    a4.a();
                }
            }
            cVar = this.f1372p;
            if (cVar != null) {
                cVar.invoke(iVar3);
            }
        }
        jVar = ((h) iVar3).f1346b;
        R1.d dVarA = jVar.a().f2840i.a(t.f1379a, jVar);
        if (dVarA instanceof R1.a) {
            p027h0.b bVarA2 = iVar2 instanceof g ? iVar2.a() : null;
            p027h0.b bVarA3 = iVar3.a();
            InterfaceC0761j interfaceC0761j = this.f1373q;
            R1.a aVar = (R1.a) dVarA;
            boolean z3 = ((jVar instanceof P1.p) && ((P1.p) jVar).f2883g) ? false : true;
            aVar.getClass();
            bVarA = new z(bVarA2, bVarA3, interfaceC0761j, 0, z3, false);
        } else {
            bVarA = null;
        }
        if (bVarA == null) {
            bVarA = iVar3.a();
        }
        this.f1370n = bVarA;
        this.f1366j.setValue(bVarA);
        if (this.f1364h != null) {
            objA = iVar2.a();
            if (objA instanceof A0) {
                a3 = (A0) objA;
            } else {
                a3 = null;
            }
            if (a3 != null) {
                a3.d();
            }
            Object objA3 = iVar3.a();
            if (objA3 instanceof A0) {
            }
            if (a4 != null) {
                a4.a();
            }
        }
        cVar = this.f1372p;
        if (cVar != null) {
            cVar.invoke(iVar3);
        }
    }
}
