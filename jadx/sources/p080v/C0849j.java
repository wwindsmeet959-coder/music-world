package p080v;

import D2.c;
import E1.b;
import E2.m;
import E2.s;
import E2.t;
import E2.u;
import E2.w;
import G2.a;
import p053o.C0650k;
import p053o.C0652m;
import p064q2.y;
import p065r.X;
import p067r2.l;
import p076u.e;
import p076u.p;

/* JADX INFO: renamed from: v.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0849j extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f11611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f11613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f11614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f11615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s f11616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f11617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f11618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u f11619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11620n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w f11621o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0849j(e eVar, int i4, float f4, t tVar, X x3, s sVar, boolean z3, float f5, u uVar, int i5, w wVar) {
        super(1);
        this.f11611e = eVar;
        this.f11612f = i4;
        this.f11613g = f4;
        this.f11614h = tVar;
        this.f11615i = x3;
        this.f11616j = sVar;
        this.f11617k = z3;
        this.f11618l = f5;
        this.f11619m = uVar;
        this.f11620n = i5;
        this.f11621o = wVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.util.List] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        C0650k c0650k = (C0650k) obj;
        e eVar = this.f11611e;
        int i4 = this.f11612f;
        boolean zA = AbstractC0851l.a(eVar, i4);
        s sVar = this.f11616j;
        int i5 = this.f11620n;
        boolean z3 = this.f11617k;
        if (!zA) {
            float f4 = this.f11613g;
            float fZ = f4 > 0.0f ? b.z(((Number) c0650k.f9365e.getValue()).floatValue(), f4) : b.y(((Number) c0650k.f9365e.getValue()).floatValue(), f4);
            t tVar = this.f11614h;
            float f5 = fZ - tVar.f878d;
            float fA = this.f11615i.a(f5);
            if (AbstractC0851l.a(eVar, i4) || C0850k.i(z3, eVar, i4, i5)) {
                if (C0850k.i(z3, eVar, i4, i5)) {
                    eVar.f10975a.i(i4, i5);
                    sVar.f877d = false;
                    c0650k.a();
                } else if (AbstractC0851l.a(eVar, i4)) {
                    throw new C0848i(a.H(eVar.a(i4)), (C0652m) this.f11621o.f881d);
                }
            } else if (f5 == fA) {
                tVar.f878d += f5;
                float f6 = this.f11618l;
                if (z3) {
                    if (((Number) c0650k.f9365e.getValue()).floatValue() > f6) {
                        c0650k.a();
                    }
                } else if (((Number) c0650k.f9365e.getValue()).floatValue() < (-f6)) {
                    c0650k.a();
                }
                u uVar = this.f11619m;
                if (z3) {
                    if (uVar.f879d >= 2) {
                        p pVar = (p) l.O(eVar.f10975a.g().f11046j);
                        if (i4 - (pVar != null ? pVar.f11054a : 0) > 100) {
                            eVar.f10975a.i(i4 - 100, 0);
                        }
                    }
                } else if (uVar.f879d >= 2 && eVar.b() - i4 > 100) {
                    eVar.f10975a.i(i4 + 100, 0);
                }
                if (C0850k.i(z3, eVar, i4, i5)) {
                    eVar.f10975a.i(i4, i5);
                    sVar.f877d = false;
                    c0650k.a();
                } else if (AbstractC0851l.a(eVar, i4)) {
                    throw new C0848i(a.H(eVar.a(i4)), (C0652m) this.f11621o.f881d);
                }
            } else {
                c0650k.a();
                sVar.f877d = false;
            }
        } else if (C0850k.i(z3, eVar, i4, i5)) {
            eVar.f10975a.i(i4, i5);
            sVar.f877d = false;
            c0650k.a();
        } else if (AbstractC0851l.a(eVar, i4)) {
            throw new C0848i(a.H(eVar.a(i4)), (C0652m) this.f11621o.f881d);
        }
        return y.f10150a;
    }
}
