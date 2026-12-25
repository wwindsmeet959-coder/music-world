package p081v0;

import android.graphics.Outline;
import android.os.Build;
import p005b0.a;
import p005b0.c;
import p005b0.e;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.E;
import p009c0.F;
import p009c0.G;
import p009c0.H;
import p009c0.I;
import p009c0.r;
import p046m0.d;
import p3.l;

/* JADX INFO: renamed from: v0.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0902v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12086a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Outline f12087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f12088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0507i f12089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f12090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I f12093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f12094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12098m;

    public C0902v0() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f12087b = outline;
        this.f12096k = 0L;
        this.f12097l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    public final void a(r rVar) {
        d();
        I i4 = this.f12090e;
        if (i4 != null) {
            rVar.m(i4, 1);
            return;
        }
        float f4 = this.f12095j;
        if (f4 <= 0.0f) {
            rVar.i(c.d(this.f12096k), c.e(this.f12096k), c.d(this.f12096k) + f.e(this.f12097l), c.e(this.f12096k) + f.b(this.f12097l), 1);
            return;
        }
        I iH = this.f12093h;
        e eVar = this.f12094i;
        if (iH != null) {
            long j4 = this.f12096k;
            long j5 = this.f12097l;
            if (eVar == null || !d.Z(eVar)) {
                float fD = c.d(this.f12096k);
                float fE = c.e(this.f12096k);
                float fE2 = f.e(this.f12097l) + c.d(this.f12096k);
                float fB = f.b(this.f12097l) + c.e(this.f12096k);
                float f5 = this.f12095j;
                long jF = l.f(f5, f5);
                long jF2 = l.f(a.b(jF), a.c(jF));
                e eVar2 = new e(fD, fE, fE2, fB, jF2, jF2, jF2, jF2);
                if (iH == null) {
                    iH = AbstractC0514p.h();
                } else {
                    ((C0507i) iH).i();
                }
                I.b(iH, eVar2);
                this.f12094i = eVar2;
                this.f12093h = iH;
            } else {
                if (eVar.f7066a == c.d(j4)) {
                    if (eVar.f7067b == c.e(j4)) {
                        if (eVar.f7068c == f.e(j5) + c.d(j4)) {
                            if (eVar.f7069d != f.b(j5) + c.e(j4) || a.b(eVar.f7070e) != f4) {
                                float fD2 = c.d(this.f12096k);
                                float fE3 = c.e(this.f12096k);
                                float fE4 = f.e(this.f12097l) + c.d(this.f12096k);
                                float fB2 = f.b(this.f12097l) + c.e(this.f12096k);
                                float f6 = this.f12095j;
                                long jF3 = l.f(f6, f6);
                                long jF4 = l.f(a.b(jF3), a.c(jF3));
                                e eVar3 = new e(fD2, fE3, fE4, fB2, jF4, jF4, jF4, jF4);
                                if (iH == null) {
                                    iH = AbstractC0514p.h();
                                } else {
                                    ((C0507i) iH).i();
                                }
                                I.b(iH, eVar3);
                                this.f12094i = eVar3;
                                this.f12093h = iH;
                            }
                        } else {
                            float fD3 = c.d(this.f12096k);
                            float fE5 = c.e(this.f12096k);
                            float fE6 = f.e(this.f12097l) + c.d(this.f12096k);
                            float fB3 = f.b(this.f12097l) + c.e(this.f12096k);
                            float f7 = this.f12095j;
                            long jF5 = l.f(f7, f7);
                            long jF6 = l.f(a.b(jF5), a.c(jF5));
                            e eVar4 = new e(fD3, fE5, fE6, fB3, jF6, jF6, jF6, jF6);
                            if (iH == null) {
                                iH = AbstractC0514p.h();
                            } else {
                                ((C0507i) iH).i();
                            }
                            I.b(iH, eVar4);
                            this.f12094i = eVar4;
                            this.f12093h = iH;
                        }
                    } else {
                        float fD4 = c.d(this.f12096k);
                        float fE7 = c.e(this.f12096k);
                        float fE8 = f.e(this.f12097l) + c.d(this.f12096k);
                        float fB4 = f.b(this.f12097l) + c.e(this.f12096k);
                        float f8 = this.f12095j;
                        long jF7 = l.f(f8, f8);
                        long jF8 = l.f(a.b(jF7), a.c(jF7));
                        e eVar5 = new e(fD4, fE7, fE8, fB4, jF8, jF8, jF8, jF8);
                        if (iH == null) {
                            iH = AbstractC0514p.h();
                        } else {
                            ((C0507i) iH).i();
                        }
                        I.b(iH, eVar5);
                        this.f12094i = eVar5;
                        this.f12093h = iH;
                    }
                } else {
                    float fD5 = c.d(this.f12096k);
                    float fE9 = c.e(this.f12096k);
                    float fE10 = f.e(this.f12097l) + c.d(this.f12096k);
                    float fB5 = f.b(this.f12097l) + c.e(this.f12096k);
                    float f9 = this.f12095j;
                    long jF9 = l.f(f9, f9);
                    long jF10 = l.f(a.b(jF9), a.c(jF9));
                    e eVar6 = new e(fD5, fE9, fE10, fB5, jF10, jF10, jF10, jF10);
                    if (iH == null) {
                        iH = AbstractC0514p.h();
                    } else {
                        ((C0507i) iH).i();
                    }
                    I.b(iH, eVar6);
                    this.f12094i = eVar6;
                    this.f12093h = iH;
                }
            }
        } else {
            float fD6 = c.d(this.f12096k);
            float fE11 = c.e(this.f12096k);
            float fE12 = f.e(this.f12097l) + c.d(this.f12096k);
            float fB6 = f.b(this.f12097l) + c.e(this.f12096k);
            float f10 = this.f12095j;
            long jF11 = l.f(f10, f10);
            long jF12 = l.f(a.b(jF11), a.c(jF11));
            e eVar7 = new e(fD6, fE11, fE12, fB6, jF12, jF12, jF12, jF12);
            if (iH == null) {
                iH = AbstractC0514p.h();
            } else {
                ((C0507i) iH).i();
            }
            I.b(iH, eVar7);
            this.f12094i = eVar7;
            this.f12093h = iH;
        }
        rVar.m(iH, 1);
    }

    public final Outline b() {
        d();
        if (this.f12098m && this.f12086a) {
            return this.f12087b;
        }
        return null;
    }

    public final boolean c(H h4, float f4, boolean z3, float f5, long j4) {
        this.f12087b.setAlpha(f4);
        boolean zA = E2.l.a(this.f12088c, h4);
        boolean z4 = !zA;
        if (!zA) {
            this.f12088c = h4;
            this.f12091f = true;
        }
        this.f12097l = j4;
        boolean z5 = h4 != null && (z3 || f5 > 0.0f);
        if (this.f12098m != z5) {
            this.f12098m = z5;
            this.f12091f = true;
        }
        return z4;
    }

    public final void d() {
        if (this.f12091f) {
            this.f12096k = 0L;
            this.f12095j = 0.0f;
            this.f12090e = null;
            this.f12091f = false;
            this.f12092g = false;
            H h4 = this.f12088c;
            Outline outline = this.f12087b;
            if (h4 == null || !this.f12098m || f.e(this.f12097l) <= 0.0f || f.b(this.f12097l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.f12086a = true;
            if (h4 instanceof F) {
                p005b0.d dVar = ((F) h4).f7202a;
                float f4 = dVar.f7062a;
                float f5 = dVar.f7063b;
                this.f12096k = p000a.a.P(f4, f5);
                this.f12097l = p3.d.m(dVar.c(), dVar.b());
                outline.setRect(Math.round(f4), Math.round(f5), Math.round(dVar.f7064c), Math.round(dVar.f7065d));
                return;
            }
            if (!(h4 instanceof G)) {
                if (h4 instanceof E) {
                    e(((E) h4).f7201a);
                    return;
                }
                return;
            }
            e eVar = ((G) h4).f7203a;
            float fB = a.b(eVar.f7070e);
            float f6 = eVar.f7066a;
            float f7 = eVar.f7067b;
            this.f12096k = p000a.a.P(f6, f7);
            this.f12097l = p3.d.m(eVar.b(), eVar.a());
            if (d.Z(eVar)) {
                this.f12087b.setRoundRect(Math.round(f6), Math.round(f7), Math.round(eVar.f7068c), Math.round(eVar.f7069d), fB);
                this.f12095j = fB;
                return;
            }
            C0507i c0507iH = this.f12089d;
            if (c0507iH == null) {
                c0507iH = AbstractC0514p.h();
                this.f12089d = c0507iH;
            }
            c0507iH.i();
            I.b(c0507iH, eVar);
            e(c0507iH);
        }
    }

    public final void e(I i4) {
        int i5 = Build.VERSION.SDK_INT;
        Outline outline = this.f12087b;
        if (i5 <= 28 && !((C0507i) i4).f7273a.isConvex()) {
            this.f12086a = false;
            outline.setEmpty();
            this.f12092g = true;
        } else {
            if (!(i4 instanceof C0507i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C0507i) i4).f7273a);
            this.f12092g = !outline.canClip();
        }
        this.f12090e = i4;
    }
}
