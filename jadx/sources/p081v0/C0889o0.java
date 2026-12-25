package p081v0;

import D0.C0042a;
import E2.l;
import I0.C0091h;
import P0.h;
import P0.j;
import P0.k;
import T2.I;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.media3.common.util.Log;
import p000a.a;
import p005b0.c;
import p005b0.e;
import p009c0.AbstractC0502d;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.C0518u;
import p009c0.D;
import p009c0.E;
import p009c0.F;
import p009c0.G;
import p009c0.H;
import p009c0.M;
import p009c0.U;
import p009c0.r;
import p009c0.z;
import p013d1.AbstractC0551d;
import p019f0.b;
import p057p.K;
import p069s0.A;
import p077u0.e0;
import p3.d;

/* JADX INFO: renamed from: v0.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0889o0 implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f11967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f11968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0897t f11969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0042a f11970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K f11971h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11973j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f11975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11976m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11980q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public H f11982s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0507i f11983t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public I f11984u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11985v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11972i = d.f(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f11974k = D.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public P0.b f11977n = E1.b.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f11978o = k.f2771d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p015e0.b f11979p = new p015e0.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f11981r = U.f7257b;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final A f11986w = new A(7, this);

    public C0889o0(b bVar, z zVar, C0897t c0897t, C0042a c0042a, K k4) {
        this.f11967d = bVar;
        this.f11968e = zVar;
        this.f11969f = c0897t;
        this.f11970g = c0042a;
        this.f11971h = k4;
    }

    @Override // p077u0.e0
    public final void a(M m4) {
        K k4;
        int i4;
        K k5;
        int i5 = m4.f7211d | this.f11980q;
        this.f11978o = m4.f7230w;
        this.f11977n = m4.f7229v;
        int i6 = i5 & 4096;
        if (i6 != 0) {
            this.f11981r = m4.f7224q;
        }
        if ((i5 & 1) != 0) {
            b bVar = this.f11967d;
            float f4 = m4.f7212e;
            p019f0.d dVar = bVar.f7785a;
            if (dVar.p() != f4) {
                dVar.g(f4);
            }
        }
        if ((i5 & 2) != 0) {
            b bVar2 = this.f11967d;
            float f5 = m4.f7213f;
            p019f0.d dVar2 = bVar2.f7785a;
            if (dVar2.J() != f5) {
                dVar2.j(f5);
            }
        }
        if ((i5 & 4) != 0) {
            b bVar3 = this.f11967d;
            float f6 = m4.f7214g;
            p019f0.d dVar3 = bVar3.f7785a;
            if (dVar3.a() != f6) {
                dVar3.c(f6);
            }
        }
        if ((i5 & 8) != 0) {
            b bVar4 = this.f11967d;
            float f7 = m4.f7215h;
            p019f0.d dVar4 = bVar4.f7785a;
            if (dVar4.y() != f7) {
                dVar4.i(f7);
            }
        }
        if ((i5 & 16) != 0) {
            b bVar5 = this.f11967d;
            float f8 = m4.f7216i;
            p019f0.d dVar5 = bVar5.f7785a;
            if (dVar5.r() != f8) {
                dVar5.f(f8);
            }
        }
        boolean z3 = true;
        if ((i5 & 32) != 0) {
            b bVar6 = this.f11967d;
            float f9 = m4.f7217j;
            p019f0.d dVar6 = bVar6.f7785a;
            if (dVar6.I() != f9) {
                dVar6.q(f9);
                bVar6.f7791g = true;
                bVar6.a();
            }
            if (m4.f7217j > 0.0f && !this.f11985v && (k5 = this.f11971h) != null) {
                k5.a();
            }
        }
        if ((i5 & 64) != 0) {
            b bVar7 = this.f11967d;
            long j4 = m4.f7218k;
            p019f0.d dVar7 = bVar7.f7785a;
            if (!C0518u.d(j4, dVar7.N())) {
                dVar7.u(j4);
            }
        }
        if ((i5 & 128) != 0) {
            b bVar8 = this.f11967d;
            long j5 = m4.f7219l;
            p019f0.d dVar8 = bVar8.f7785a;
            if (!C0518u.d(j5, dVar8.t())) {
                dVar8.E(j5);
            }
        }
        if ((i5 & 1024) != 0) {
            b bVar9 = this.f11967d;
            float f10 = m4.f7222o;
            p019f0.d dVar9 = bVar9.f7785a;
            if (dVar9.K() != f10) {
                dVar9.e(f10);
            }
        }
        if ((i5 & 256) != 0) {
            b bVar10 = this.f11967d;
            float f11 = m4.f7220m;
            p019f0.d dVar10 = bVar10.f7785a;
            if (dVar10.C() != f11) {
                dVar10.o(f11);
            }
        }
        if ((i5 & 512) != 0) {
            b bVar11 = this.f11967d;
            float f12 = m4.f7221n;
            p019f0.d dVar11 = bVar11.f7785a;
            if (dVar11.H() != f12) {
                dVar11.b(f12);
            }
        }
        if ((i5 & 2048) != 0) {
            b bVar12 = this.f11967d;
            float f13 = m4.f7223p;
            p019f0.d dVar12 = bVar12.f7785a;
            if (dVar12.w() != f13) {
                dVar12.m(f13);
            }
        }
        if (i6 != 0) {
            long j6 = this.f11981r;
            if (j6 == U.f7257b) {
                b bVar13 = this.f11967d;
                if (!c.b(bVar13.f7805u, 9205357640488583168L)) {
                    bVar13.f7805u = 9205357640488583168L;
                    bVar13.f7785a.M(9205357640488583168L);
                }
            } else {
                b bVar14 = this.f11967d;
                long jP = a.P(U.a(j6) * ((int) (this.f11972i >> 32)), U.b(this.f11981r) * ((int) (this.f11972i & 4294967295L)));
                if (!c.b(bVar14.f7805u, jP)) {
                    bVar14.f7805u = jP;
                    bVar14.f7785a.M(jP);
                }
            }
        }
        if ((i5 & 16384) != 0) {
            b bVar15 = this.f11967d;
            boolean z4 = m4.f7226s;
            if (bVar15.f7806v != z4) {
                bVar15.f7806v = z4;
                bVar15.f7791g = true;
                bVar15.a();
            }
        }
        if ((131072 & i5) != 0) {
            b bVar16 = this.f11967d;
            p009c0.K k6 = m4.f7231x;
            p019f0.d dVar13 = bVar16.f7785a;
            if (!l.a(dVar13.s(), k6)) {
                dVar13.l(k6);
            }
        }
        if ((32768 & i5) != 0) {
            b bVar17 = this.f11967d;
            int i7 = m4.f7227t;
            if (AbstractC0514p.p(i7, 0)) {
                i4 = 0;
            } else if (AbstractC0514p.p(i7, 1)) {
                i4 = 1;
            } else {
                i4 = 2;
                if (!AbstractC0514p.p(i7, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            p019f0.d dVar14 = bVar17.f7785a;
            if (!AbstractC0551d.i(dVar14.B(), i4)) {
                dVar14.D(i4);
            }
        }
        if (l.a(this.f11982s, m4.f7232y)) {
            z3 = false;
        } else {
            H h4 = m4.f7232y;
            this.f11982s = h4;
            if (h4 != null) {
                b bVar18 = this.f11967d;
                if (h4 instanceof F) {
                    p005b0.d dVar15 = ((F) h4).f7202a;
                    bVar18.f(a.P(dVar15.f7062a, dVar15.f7063b), d.m(dVar15.c(), dVar15.b()), 0.0f);
                } else if (h4 instanceof E) {
                    bVar18.f7795k = null;
                    bVar18.f7793i = 9205357640488583168L;
                    bVar18.f7792h = 0L;
                    bVar18.f7794j = 0.0f;
                    bVar18.f7791g = true;
                    bVar18.f7798n = false;
                    bVar18.f7796l = ((E) h4).f7201a;
                    bVar18.a();
                } else if (h4 instanceof G) {
                    G g4 = (G) h4;
                    C0507i c0507i = g4.f7204b;
                    if (c0507i != null) {
                        bVar18.f7795k = null;
                        bVar18.f7793i = 9205357640488583168L;
                        bVar18.f7792h = 0L;
                        bVar18.f7794j = 0.0f;
                        bVar18.f7791g = true;
                        bVar18.f7798n = false;
                        bVar18.f7796l = c0507i;
                        bVar18.a();
                    } else {
                        e eVar = g4.f7203a;
                        bVar18.f(a.P(eVar.f7066a, eVar.f7067b), d.m(eVar.b(), eVar.a()), p005b0.a.b(eVar.f7073h));
                    }
                }
                if ((h4 instanceof E) && Build.VERSION.SDK_INT < 33 && (k4 = this.f11971h) != null) {
                    k4.a();
                }
            }
        }
        this.f11980q = m4.f7211d;
        if (i5 != 0 || z3) {
            k1.f11948a.a(this.f11969f);
        }
    }

    @Override // p077u0.e0
    public final long b(long j4, boolean z3) {
        if (!z3) {
            return D.b(j4, n());
        }
        float[] fArrM = m();
        if (fArrM != null) {
            return D.b(j4, fArrM);
        }
        return 9187343241974906880L;
    }

    @Override // p077u0.e0
    public final void c(long j4) {
        if (j.a(j4, this.f11972i)) {
            return;
        }
        this.f11972i = j4;
        if (this.f11976m || this.f11973j) {
            return;
        }
        C0897t c0897t = this.f11969f;
        c0897t.invalidate();
        if (true != this.f11976m) {
            this.f11976m = true;
            c0897t.v(this, true);
        }
    }

    @Override // p077u0.e0
    public final void d(float[] fArr) {
        D.g(fArr, n());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p077u0.e0
    public final void e(r rVar, b bVar) {
        int i4;
        boolean z3;
        Canvas canvasA = AbstractC0502d.a(rVar);
        if (!canvasA.isHardwareAccelerated()) {
            b bVar2 = this.f11967d;
            long j4 = bVar2.f7803s;
            float f4 = (int) (j4 >> 32);
            float f5 = (int) (j4 & 4294967295L);
            long j5 = this.f11972i;
            float f6 = f4 + ((int) (j5 >> 32));
            float f7 = f5 + ((int) (4294967295L & j5));
            if (bVar2.f7785a.a() < 1.0f) {
                I iG = this.f11984u;
                if (iG == null) {
                    iG = AbstractC0514p.g();
                    this.f11984u = iG;
                }
                iG.c(this.f11967d.f7785a.a());
                canvasA.saveLayer(f4, f5, f6, f7, (Paint) iG.f3430b);
            } else {
                rVar.n();
            }
            rVar.j(f4, f5);
            rVar.t(n());
            b bVar3 = this.f11967d;
            boolean z4 = bVar3.f7806v;
            if (z4 && z4) {
                H hC = bVar3.c();
                if (hC instanceof F) {
                    r.c(rVar, ((F) hC).f7202a);
                } else if (hC instanceof G) {
                    C0507i c0507iH = this.f11983t;
                    if (c0507iH == null) {
                        c0507iH = AbstractC0514p.h();
                        this.f11983t = c0507iH;
                    }
                    c0507iH.i();
                    p009c0.I.b(c0507iH, ((G) hC).f7203a);
                    rVar.m(c0507iH, 1);
                } else if (hC instanceof E) {
                    rVar.m(((E) hC).f7201a, 1);
                }
            }
            C0042a c0042a = this.f11970g;
            if (c0042a != null) {
                c0042a.invoke(rVar, null);
            }
            rVar.l();
            return;
        }
        i();
        this.f11985v = this.f11967d.f7785a.I() > 0.0f;
        p015e0.b bVar4 = this.f11979p;
        C0091h c0091h = bVar4.f7680e;
        c0091h.v(rVar);
        c0091h.f1745f = bVar;
        b bVar5 = this.f11967d;
        r rVarJ = bVar4.I().j();
        b bVar6 = (b) bVar4.I().f1745f;
        if (bVar5.f7802r) {
            return;
        }
        bVar5.a();
        p019f0.d dVar = bVar5.f7785a;
        if (!dVar.n()) {
            try {
                bVar5.e();
            } catch (Throwable unused) {
            }
        }
        boolean z5 = dVar.I() > 0.0f;
        if (z5) {
            rVarJ.u();
        }
        Canvas canvasA2 = AbstractC0502d.a(rVarJ);
        boolean zIsHardwareAccelerated = canvasA2.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasA2.save();
            long j6 = bVar5.f7803s;
            float f8 = (int) (j6 >> 32);
            float f9 = (int) (j6 & 4294967295L);
            long j7 = bVar5.f7804t;
            float f10 = f8 + ((int) (j7 >> 32));
            float f11 = f9 + ((int) (4294967295L & j7));
            float fA = dVar.a();
            int iL = dVar.L();
            if (fA < 1.0f || !AbstractC0514p.o(iL, 3) || AbstractC0551d.i(dVar.B(), 1)) {
                I iG2 = bVar5.f7799o;
                if (iG2 == null) {
                    iG2 = AbstractC0514p.g();
                    bVar5.f7799o = iG2;
                }
                iG2.c(fA);
                iG2.d(iL);
                iG2.f(null);
                canvasA2.saveLayer(f8, f9, f10, f11, (Paint) iG2.f3430b);
            } else {
                canvasA2.save();
            }
            canvasA2.translate(f8, f9);
            canvasA2.concat(dVar.G());
        }
        boolean z6 = !zIsHardwareAccelerated && bVar5.f7806v;
        if (z6) {
            rVarJ.n();
            H hC2 = bVar5.c();
            if (hC2 instanceof F) {
                r.c(rVarJ, hC2.a());
            } else if (hC2 instanceof G) {
                C0507i c0507iH2 = bVar5.f7797m;
                if (c0507iH2 != null) {
                    c0507iH2.f7273a.rewind();
                } else {
                    c0507iH2 = AbstractC0514p.h();
                    bVar5.f7797m = c0507iH2;
                }
                p009c0.I.b(c0507iH2, ((G) hC2).f7203a);
                rVarJ.m(c0507iH2, 1);
            } else if (hC2 instanceof E) {
                rVarJ.m(((E) hC2).f7201a, 1);
            }
        }
        if (bVar6 != 0) {
            F.F f12 = bVar6.f7801q;
            if (!f12.f896a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            p041l.D d4 = (p041l.D) f12.f899d;
            if (d4 != null) {
                d4.a(bVar5);
            } else if (((b) f12.f897b) != null) {
                int i5 = p041l.H.f8723a;
                p041l.D d5 = new p041l.D();
                b bVar7 = (b) f12.f897b;
                l.b(bVar7);
                d5.a(bVar7);
                d5.a(bVar5);
                f12.f899d = d5;
                f12.f897b = null;
            } else {
                f12.f897b = bVar5;
            }
            p041l.D d6 = (p041l.D) f12.f900e;
            if (d6 != null) {
                boolean zJ = d6.j(bVar5);
                i4 = 1;
                z3 = !zJ;
            } else {
                i4 = 1;
                if (((b) f12.f898c) != bVar5) {
                    z3 = true;
                } else {
                    f12.f898c = null;
                    z3 = false;
                }
            }
            if (z3) {
                bVar5.f7800p += i4;
            }
        }
        dVar.F(rVarJ);
        if (z6) {
            rVarJ.l();
        }
        if (z5) {
            rVarJ.p();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA2.restore();
    }

    @Override // p077u0.e0
    public final void f(float[] fArr) {
        float[] fArrM = m();
        if (fArrM != null) {
            D.g(fArr, fArrM);
        }
    }

    @Override // p077u0.e0
    public final void g() {
        this.f11970g = null;
        this.f11971h = null;
        this.f11973j = true;
        boolean z3 = this.f11976m;
        C0897t c0897t = this.f11969f;
        if (z3) {
            this.f11976m = false;
            c0897t.v(this, false);
        }
        z zVar = this.f11968e;
        if (zVar != null) {
            zVar.a(this.f11967d);
            c0897t.D(this);
        }
    }

    @Override // p077u0.e0
    public final void h(long j4) {
        b bVar = this.f11967d;
        if (!h.a(bVar.f7803s, j4)) {
            bVar.f7803s = j4;
            p019f0.d dVar = bVar.f7785a;
            dVar.x((int) (j4 >> 32), bVar.f7804t, (int) (j4 & 4294967295L));
        }
        k1.f11948a.a(this.f11969f);
    }

    @Override // p077u0.e0
    public final void i() {
        if (this.f11976m) {
            if (this.f11981r != U.f7257b && !j.a(this.f11967d.f7804t, this.f11972i)) {
                b bVar = this.f11967d;
                long jP = a.P(U.a(this.f11981r) * ((int) (this.f11972i >> 32)), U.b(this.f11981r) * ((int) (this.f11972i & 4294967295L)));
                if (!c.b(bVar.f7805u, jP)) {
                    bVar.f7805u = jP;
                    bVar.f7785a.M(jP);
                }
            }
            b bVar2 = this.f11967d;
            P0.b bVar3 = this.f11977n;
            k kVar = this.f11978o;
            long j4 = this.f11972i;
            if (!j.a(bVar2.f7804t, j4)) {
                bVar2.f7804t = j4;
                long j5 = bVar2.f7803s;
                bVar2.f7785a.x((int) (j5 >> 32), j4, (int) (4294967295L & j5));
                if (bVar2.f7793i == 9205357640488583168L) {
                    bVar2.f7791g = true;
                    bVar2.a();
                }
            }
            bVar2.f7786b = bVar3;
            bVar2.f7787c = kVar;
            bVar2.f7788d = this.f11986w;
            bVar2.e();
            if (this.f11976m) {
                this.f11976m = false;
                this.f11969f.v(this, false);
            }
        }
    }

    @Override // p077u0.e0
    public final void invalidate() {
        if (this.f11976m || this.f11973j) {
            return;
        }
        C0897t c0897t = this.f11969f;
        c0897t.invalidate();
        if (true != this.f11976m) {
            this.f11976m = true;
            c0897t.v(this, true);
        }
    }

    @Override // p077u0.e0
    public final void j(C0042a c0042a, K k4) {
        z zVar = this.f11968e;
        if (zVar == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f11967d.f7802r) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.f11967d = zVar.b();
        this.f11973j = false;
        this.f11970g = c0042a;
        this.f11971h = k4;
        this.f11981r = U.f7257b;
        this.f11985v = false;
        this.f11972i = d.f(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);
        this.f11982s = null;
        this.f11980q = 0;
    }

    @Override // p077u0.e0
    public final void k(p005b0.b bVar, boolean z3) {
        if (!z3) {
            D.c(n(), bVar);
            return;
        }
        float[] fArrM = m();
        if (fArrM != null) {
            D.c(fArrM, bVar);
            return;
        }
        bVar.f7056a = 0.0f;
        bVar.f7057b = 0.0f;
        bVar.f7058c = 0.0f;
        bVar.f7059d = 0.0f;
    }

    @Override // p077u0.e0
    public final boolean l(long j4) {
        float fD = c.d(j4);
        float fE = c.e(j4);
        b bVar = this.f11967d;
        if (bVar.f7806v) {
            return K.o(bVar.c(), fD, fE, null, null);
        }
        return true;
    }

    public final float[] m() {
        float[] fArrN = n();
        float[] fArrA = this.f11975l;
        if (fArrA == null) {
            fArrA = D.a();
            this.f11975l = fArrA;
        }
        if (K.m(fArrN, fArrA)) {
            return fArrA;
        }
        return null;
    }

    public final float[] n() {
        b bVar = this.f11967d;
        long jZ = a.u0(bVar.f7805u) ? d.z(d.R(this.f11972i)) : bVar.f7805u;
        float[] fArr = this.f11974k;
        D.d(fArr);
        float[] fArrA = D.a();
        D.h(fArrA, -c.d(jZ), -c.e(jZ), 0.0f);
        D.g(fArr, fArrA);
        float[] fArrA2 = D.a();
        p019f0.d dVar = bVar.f7785a;
        D.h(fArrA2, dVar.y(), dVar.r(), 0.0f);
        double dC = (((double) dVar.C()) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(dC);
        float fSin = (float) Math.sin(dC);
        float f4 = fArrA2[1];
        float f5 = fArrA2[2];
        float f6 = fArrA2[5];
        float f7 = fArrA2[6];
        float f8 = fArrA2[9];
        float f9 = fArrA2[10];
        float f10 = fArrA2[13];
        float f11 = fArrA2[14];
        fArrA2[1] = (f4 * fCos) - (f5 * fSin);
        fArrA2[2] = (f5 * fCos) + (f4 * fSin);
        fArrA2[5] = (f6 * fCos) - (f7 * fSin);
        fArrA2[6] = (f7 * fCos) + (f6 * fSin);
        fArrA2[9] = (f8 * fCos) - (f9 * fSin);
        fArrA2[10] = (f9 * fCos) + (f8 * fSin);
        fArrA2[13] = (f10 * fCos) - (f11 * fSin);
        fArrA2[14] = (f11 * fCos) + (f10 * fSin);
        double dH = (((double) dVar.H()) * 3.141592653589793d) / 180.0d;
        float fCos2 = (float) Math.cos(dH);
        float fSin2 = (float) Math.sin(dH);
        float f12 = fArrA2[0];
        float f13 = fArrA2[2];
        float f14 = fArrA2[4];
        float f15 = fArrA2[6];
        float f16 = (f15 * fSin2) + (f14 * fCos2);
        float f17 = (f15 * fCos2) + ((-f14) * fSin2);
        float f18 = fArrA2[8];
        float f19 = fArrA2[10];
        float f20 = fArrA2[12];
        float f21 = fArrA2[14];
        fArrA2[0] = (f13 * fSin2) + (f12 * fCos2);
        fArrA2[2] = (f13 * fCos2) + ((-f12) * fSin2);
        fArrA2[4] = f16;
        fArrA2[6] = f17;
        fArrA2[8] = (f19 * fSin2) + (f18 * fCos2);
        fArrA2[10] = (f19 * fCos2) + ((-f18) * fSin2);
        fArrA2[12] = (f21 * fSin2) + (f20 * fCos2);
        fArrA2[14] = (f21 * fCos2) + ((-f20) * fSin2);
        D.e(fArrA2, dVar.K());
        D.f(fArrA2, dVar.p(), dVar.J(), 1.0f);
        D.g(fArr, fArrA2);
        float[] fArrA3 = D.a();
        D.h(fArrA3, c.d(jZ), c.e(jZ), 0.0f);
        D.g(fArr, fArrA3);
        return fArr;
    }
}
