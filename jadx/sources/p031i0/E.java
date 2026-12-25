package p031i0;

import E2.l;
import E2.m;
import J.C0103d;
import J.C0116j0;
import J.W;
import P0.k;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.B;
import p009c0.C0501c;
import p009c0.C0505g;
import p009c0.C0510l;
import p009c0.C0511m;
import p009c0.C0518u;
import p009c0.r;
import p015e0.a;
import p015e0.b;
import p015e0.d;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0618c f8389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0616a f8392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f8393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0116j0 f8394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0510l f8395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0116j0 f8396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f8397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D f8400m;

    public E(C0618c c0618c) {
        this.f8389b = c0618c;
        c0618c.f8447i = new D(this, 0);
        this.f8390c = "";
        this.f8391d = true;
        this.f8392e = new C0616a();
        this.f8393f = C0622g.f8492g;
        W w3 = W.f1975i;
        this.f8394g = C0103d.N(null, w3);
        this.f8396i = C0103d.N(new f(0L), w3);
        this.f8397j = 9205357640488583168L;
        this.f8398k = 1.0f;
        this.f8399l = 1.0f;
        this.f8400m = new D(this, 1);
    }

    @Override // p031i0.C
    public final void a(d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    public final void e(d dVar, float f4, C0510l c0510l) {
        C0510l c0510l2;
        long jF;
        C0505g c0505gF;
        C0501c c0501cA;
        long j4;
        ColorFilter porterDuffColorFilter;
        C0510l c0510l3;
        C0618c c0618c = this.f8389b;
        boolean z3 = c0618c.f8442d;
        C0116j0 c0116j0 = this.f8394g;
        int i4 = (z3 && c0618c.f8443e != 16 && G.a((C0510l) c0116j0.getValue()) && G.a(c0510l)) ? 1 : 0;
        boolean z4 = this.f8391d;
        C0616a c0616a = this.f8392e;
        if (z4 || !f.a(this.f8397j, dVar.b())) {
            if (B.a(i4, 1)) {
                j4 = c0618c.f8443e;
                if (Build.VERSION.SDK_INT >= 29) {
                    porterDuffColorFilter = C0511m.f7281a.a(j4, 5);
                } else {
                    porterDuffColorFilter = new PorterDuffColorFilter(AbstractC0514p.F(j4), AbstractC0514p.I(5));
                }
                c0510l2 = new C0510l(j4, 5, porterDuffColorFilter);
            } else {
                c0510l2 = null;
            }
            this.f8395h = c0510l2;
            float fE = f.e(dVar.b());
            C0116j0 c0116j1 = this.f8396i;
            this.f8398k = fE / f.e(((f) c0116j1.getValue()).f7074a);
            this.f8399l = f.b(dVar.b()) / f.b(((f) c0116j1.getValue()).f7074a);
            jF = p3.d.f((int) Math.ceil(f.e(dVar.b())), (int) Math.ceil(f.b(dVar.b())));
            k layoutDirection = dVar.getLayoutDirection();
            c0505gF = c0616a.f8433a;
            C0501c c0501c = c0616a.f8434b;
            if (c0505gF != null || c0501c == null) {
                c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                c0501cA = AbstractC0514p.a(c0505gF);
                c0616a.f8433a = c0505gF;
                c0616a.f8434b = c0501cA;
                c0616a.f8436d = i4;
            } else {
                int i5 = (int) (jF >> 32);
                Bitmap bitmap = c0505gF.f7270a;
                if (i5 > bitmap.getWidth() || ((int) (jF & 4294967295L)) > bitmap.getHeight() || !B.a(c0616a.f8436d, i4)) {
                    c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                    c0501cA = AbstractC0514p.a(c0505gF);
                    c0616a.f8433a = c0505gF;
                    c0616a.f8434b = c0501cA;
                    c0616a.f8436d = i4;
                } else {
                    c0501cA = c0501c;
                }
            }
            c0616a.f8435c = jF;
            long jR = p3.d.R(jF);
            b bVar = c0616a.f8437e;
            a aVar = bVar.f7679d;
            P0.b bVar2 = aVar.f7675a;
            k kVar = aVar.f7676b;
            r rVar = aVar.f7677c;
            long j5 = aVar.f7678d;
            aVar.f7675a = dVar;
            aVar.f7676b = layoutDirection;
            aVar.f7677c = c0501cA;
            aVar.f7678d = jR;
            c0501cA.n();
            d.N(bVar, C0518u.f7293b, 0L, 0L, 62);
            this.f8400m.invoke(bVar);
            c0501cA.l();
            a aVar2 = bVar.f7679d;
            aVar2.f7675a = bVar2;
            aVar2.f7676b = kVar;
            aVar2.f7677c = rVar;
            aVar2.f7678d = j5;
            c0505gF.f7270a.prepareToDraw();
            this.f8391d = false;
            this.f8397j = dVar.b();
        } else {
            C0505g c0505g = c0616a.f8433a;
            if (!B.a(i4, c0505g != null ? c0505g.a() : 0)) {
                if (B.a(i4, 1)) {
                    j4 = c0618c.f8443e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0511m.f7281a.a(j4, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(AbstractC0514p.F(j4), AbstractC0514p.I(5));
                    }
                    c0510l2 = new C0510l(j4, 5, porterDuffColorFilter);
                } else {
                    c0510l2 = null;
                }
                this.f8395h = c0510l2;
                float fE2 = f.e(dVar.b());
                C0116j0 c0116j2 = this.f8396i;
                this.f8398k = fE2 / f.e(((f) c0116j2.getValue()).f7074a);
                this.f8399l = f.b(dVar.b()) / f.b(((f) c0116j2.getValue()).f7074a);
                jF = p3.d.f((int) Math.ceil(f.e(dVar.b())), (int) Math.ceil(f.b(dVar.b())));
                k layoutDirection2 = dVar.getLayoutDirection();
                c0505gF = c0616a.f8433a;
                C0501c c0501c2 = c0616a.f8434b;
                if (c0505gF != null) {
                    c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                    c0501cA = AbstractC0514p.a(c0505gF);
                    c0616a.f8433a = c0505gF;
                    c0616a.f8434b = c0501cA;
                    c0616a.f8436d = i4;
                } else {
                    c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                    c0501cA = AbstractC0514p.a(c0505gF);
                    c0616a.f8433a = c0505gF;
                    c0616a.f8434b = c0501cA;
                    c0616a.f8436d = i4;
                }
                c0616a.f8435c = jF;
                long jR2 = p3.d.R(jF);
                b bVar3 = c0616a.f8437e;
                a aVar3 = bVar3.f7679d;
                P0.b bVar4 = aVar3.f7675a;
                k kVar2 = aVar3.f7676b;
                r rVar2 = aVar3.f7677c;
                long j6 = aVar3.f7678d;
                aVar3.f7675a = dVar;
                aVar3.f7676b = layoutDirection2;
                aVar3.f7677c = c0501cA;
                aVar3.f7678d = jR2;
                c0501cA.n();
                d.N(bVar3, C0518u.f7293b, 0L, 0L, 62);
                this.f8400m.invoke(bVar3);
                c0501cA.l();
                a aVar4 = bVar3.f7679d;
                aVar4.f7675a = bVar4;
                aVar4.f7676b = kVar2;
                aVar4.f7677c = rVar2;
                aVar4.f7678d = j6;
                c0505gF.f7270a.prepareToDraw();
                this.f8391d = false;
                this.f8397j = dVar.b();
            }
        }
        if (c0510l != null) {
            c0510l3 = c0510l;
        } else {
            c0510l3 = ((C0510l) c0116j0.getValue()) != null ? (C0510l) c0116j0.getValue() : this.f8395h;
        }
        C0505g c0505g2 = c0616a.f8433a;
        if (c0505g2 != null) {
            d.q(dVar, c0505g2, 0L, c0616a.f8435c, 0L, f4, c0510l3, 0, 858);
        } else {
            p013d1.r.r("drawCachedImage must be invoked first before attempting to draw the result into another destination");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f8390c);
        sb.append("\n\tviewportWidth: ");
        C0116j0 c0116j0 = this.f8396i;
        sb.append(f.e(((f) c0116j0.getValue()).f7074a));
        sb.append("\n\tviewportHeight: ");
        sb.append(f.b(((f) c0116j0.getValue()).f7074a));
        sb.append("\n");
        String string = sb.toString();
        l.d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }
}
