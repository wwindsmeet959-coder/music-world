package p019f0;

import A.J;
import E2.m;
import F.F;
import P0.k;
import T2.I;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import p005b0.a;
import p005b0.e;
import p005b0.f;
import p009c0.C0507i;
import p009c0.E;
import p009c0.G;
import p009c0.H;
import p015e0.c;
import p041l.D;
import p3.d;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7785a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Outline f7790f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public H f7795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0507i f7796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0507i f7797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public I f7799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7800p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7802r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7803s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7804t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7805u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7806v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RectF f7807w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P0.b f7786b = c.f7683a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f7787c = k.f2771d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f7788d = a.f7782f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f7789e = new J(14, this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7791g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7792h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7793i = 9205357640488583168L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f7801q = new F();

    static {
        int i4 = j.f7888a;
        int i5 = j.f7888a;
    }

    public b(d dVar) {
        this.f7785a = dVar;
        dVar.A(false);
        this.f7803s = 0L;
        this.f7804t = 0L;
        this.f7805u = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f7791g) {
            boolean z3 = this.f7806v;
            d dVar = this.f7785a;
            Outline outline2 = null;
            if (z3 || dVar.I() > 0.0f) {
                C0507i c0507i = this.f7796l;
                if (c0507i != null) {
                    RectF rectF = this.f7807w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f7807w = rectF;
                    }
                    Path path = c0507i.f7273a;
                    path.computeBounds(rectF, false);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 > 28 || path.isConvex()) {
                        outline = this.f7790f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f7790f = outline;
                        }
                        if (i4 >= 30) {
                            k.f7889a.a(outline, c0507i);
                        } else {
                            outline.setConvexPath(path);
                        }
                        this.f7798n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f7790f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f7798n = true;
                        outline = null;
                    }
                    this.f7796l = c0507i;
                    if (outline != null) {
                        outline.setAlpha(dVar.a());
                        outline2 = outline;
                    }
                    dVar.v(outline2, d.f(Math.round(rectF.width()), Math.round(rectF.height())));
                    if (this.f7798n && this.f7806v) {
                        dVar.A(false);
                        dVar.h();
                    } else {
                        dVar.A(this.f7806v);
                    }
                } else {
                    dVar.A(this.f7806v);
                    Outline outline4 = this.f7790f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f7790f = outline4;
                    }
                    long jR = d.R(this.f7804t);
                    long j4 = this.f7792h;
                    long j5 = this.f7793i;
                    long j6 = j5 == 9205357640488583168L ? jR : j5;
                    outline4.setRoundRect(Math.round(p005b0.c.d(j4)), Math.round(p005b0.c.e(j4)), Math.round(f.e(j6) + p005b0.c.d(j4)), Math.round(f.b(j6) + p005b0.c.e(j4)), this.f7794j);
                    outline4.setAlpha(dVar.a());
                    dVar.v(outline4, (((long) Math.round(f.b(j6))) & 4294967295L) | (((long) Math.round(f.e(j6))) << 32));
                }
            } else {
                dVar.A(false);
                dVar.v(null, 0L);
            }
        }
        this.f7791g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    public final void b() {
        if (this.f7802r && this.f7800p == 0) {
            F f4 = this.f7801q;
            b bVar = (b) f4.f897b;
            if (bVar != null) {
                bVar.d();
                f4.f897b = null;
            }
            D d4 = (D) f4.f899d;
            if (d4 != null) {
                Object[] objArr = d4.f8716b;
                long[] jArr = d4.f8715a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j4 = jArr[i4];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((255 & j4) < 128) {
                                    ((b) objArr[(i4 << 3) + i6]).d();
                                }
                                j4 >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                d4.b();
            }
            this.f7785a.h();
        }
    }

    public final H c() {
        H f4;
        H h4 = this.f7795k;
        C0507i c0507i = this.f7796l;
        if (h4 != null) {
            return h4;
        }
        if (c0507i != null) {
            E e4 = new E(c0507i);
            this.f7795k = e4;
            return e4;
        }
        long jR = d.R(this.f7804t);
        long j4 = this.f7792h;
        long j5 = this.f7793i;
        if (j5 != 9205357640488583168L) {
            jR = j5;
        }
        float fD = p005b0.c.d(j4);
        float fE = p005b0.c.e(j4);
        float fE2 = f.e(jR) + fD;
        float fB = f.b(jR) + fE;
        float f5 = this.f7794j;
        if (f5 > 0.0f) {
            long jF = l.f(f5, f5);
            long jF2 = l.f(a.b(jF), a.c(jF));
            f4 = new G(new e(fD, fE, fE2, fB, jF2, jF2, jF2, jF2));
        } else {
            f4 = new p009c0.F(new p005b0.d(fD, fE, fE2, fB));
        }
        this.f7795k = f4;
        return f4;
    }

    public final void d() {
        this.f7800p--;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005b->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EDGE_INSN: B:34:0x0093->B:31:0x0093 BREAK  A[LOOP:0: B:20:0x005b->B:30:0x0091], SYNTHETIC] */
    public final void e() {
        F f4 = this.f7801q;
        f4.f898c = (b) f4.f897b;
        D d4 = (D) f4.f899d;
        if (d4 != null && d4.h()) {
            D d5 = (D) f4.f900e;
            if (d5 == null) {
                int i4 = p041l.H.f8723a;
                d5 = new D();
                f4.f900e = d5;
            }
            d5.i(d4);
            d4.b();
        }
        f4.f896a = true;
        this.f7785a.z(this.f7786b, this.f7787c, this, this.f7789e);
        f4.f896a = false;
        b bVar = (b) f4.f898c;
        if (bVar != null) {
            bVar.d();
        }
        D d6 = (D) f4.f900e;
        if (d6 == null || !d6.h()) {
            return;
        }
        Object[] objArr = d6.f8716b;
        long[] jArr = d6.f8715a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            ((b) objArr[(i5 << 3) + i7]).d();
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        d6.b();
    }

    public final void f(long j4, long j5, float f4) {
        if (p005b0.c.b(this.f7792h, j4) && f.a(this.f7793i, j5) && this.f7794j == f4 && this.f7796l == null) {
            return;
        }
        this.f7795k = null;
        this.f7796l = null;
        this.f7791g = true;
        this.f7798n = false;
        this.f7792h = j4;
        this.f7793i = j5;
        this.f7794j = f4;
        a();
    }
}
