package p057p;

import B1.c;
import E2.l;
import E2.w;
import P0.k;
import V.p;
import h3.e;
import p000a.a;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.C0518u;
import p009c0.E;
import p009c0.G;
import p009c0.H;
import p009c0.P;
import p015e0.b;
import p015e0.d;
import p077u0.AbstractC0807f;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.b0;

/* JADX INFO: renamed from: p.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0690p extends p implements InterfaceC0816o, b0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f9934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AbstractC0514p f9935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public P f9937t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f9938u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public k f9939v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public H f9940w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public P f9941x;

    @Override // p077u0.b0
    public final void M() {
        this.f9938u = 9205357640488583168L;
        this.f9939v = null;
        this.f9940w = null;
        this.f9941x = null;
        AbstractC0807f.n(this);
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        C0507i c0507i;
        C0507i c0507i2;
        if (this.f9937t == AbstractC0514p.f7286a) {
            if (!C0518u.d(this.f9934q, C0518u.f7299h)) {
                d.N(f4, this.f9934q, 0L, 0L, 126);
            }
            AbstractC0514p abstractC0514p = this.f9935r;
            if (abstractC0514p != null) {
                d.b0(f4, abstractC0514p, 0L, 0L, this.f9936s, null, 118);
            }
        } else {
            w wVar = new w();
            b bVar = f4.f11158d;
            if (f.a(bVar.b(), this.f9938u) && f4.getLayoutDirection() == this.f9939v && l.a(this.f9941x, this.f9937t)) {
                H h4 = this.f9940w;
                l.b(h4);
                wVar.f881d = h4;
            } else {
                AbstractC0807f.s(this, new e(wVar, this, f4, 2));
            }
            this.f9940w = (H) wVar.f881d;
            this.f9938u = bVar.b();
            this.f9939v = f4.getLayoutDirection();
            this.f9941x = this.f9937t;
            Object obj = wVar.f881d;
            l.b(obj);
            H h5 = (H) obj;
            boolean zD = C0518u.d(this.f9934q, C0518u.f7299h);
            p015e0.f fVar = p015e0.f.f7684b;
            if (!zD) {
                long j4 = this.f9934q;
                if (h5 instanceof p009c0.F) {
                    p005b0.d dVar = ((p009c0.F) h5).f7202a;
                    f4.o0(j4, a.P(dVar.f7062a, dVar.f7063b), p3.d.m(dVar.c(), dVar.b()), 1.0f, fVar, null, 3);
                } else {
                    if (h5 instanceof G) {
                        G g4 = (G) h5;
                        c0507i2 = g4.f7204b;
                        if (c0507i2 == null) {
                            p005b0.e eVar = g4.f7203a;
                            float fB = p005b0.a.b(eVar.f7073h);
                            f4.O(j4, a.P(eVar.f7066a, eVar.f7067b), p3.d.m(eVar.b(), eVar.a()), p3.l.f(fB, fB), fVar, 1.0f, null, 3);
                        }
                    } else {
                        if (!(h5 instanceof E)) {
                            throw new c();
                        }
                        c0507i2 = ((E) h5).f7201a;
                    }
                    f4.G(c0507i2, j4, 1.0f, fVar, null, 3);
                }
            }
            AbstractC0514p abstractC0514p2 = this.f9935r;
            if (abstractC0514p2 != null) {
                float f5 = this.f9936s;
                if (h5 instanceof p009c0.F) {
                    p005b0.d dVar2 = ((p009c0.F) h5).f7202a;
                    f4.e0(abstractC0514p2, a.P(dVar2.f7062a, dVar2.f7063b), p3.d.m(dVar2.c(), dVar2.b()), f5, fVar, null, 3);
                } else {
                    if (h5 instanceof G) {
                        G g5 = (G) h5;
                        c0507i = g5.f7204b;
                        if (c0507i == null) {
                            p005b0.e eVar2 = g5.f7203a;
                            float fB2 = p005b0.a.b(eVar2.f7073h);
                            f4.t(abstractC0514p2, a.P(eVar2.f7066a, eVar2.f7067b), p3.d.m(eVar2.b(), eVar2.a()), p3.l.f(fB2, fB2), f5, fVar, null, 3);
                        }
                    } else {
                        if (!(h5 instanceof E)) {
                            throw new c();
                        }
                        c0507i = ((E) h5).f7201a;
                    }
                    f4.y(c0507i, abstractC0514p2, f5, fVar, null, 3);
                }
            }
        }
        f4.c();
    }
}
