package P1;

import Q2.AbstractC0174s;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.N;
import java.util.Arrays;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final d f2830A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final c f2831B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G1.n f2834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N1.b f2835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bitmap.Config f2837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q1.d f2838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f2839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final R1.b f2840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h3.m f2841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f2842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f2847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f2848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f2849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AbstractC0174s f2850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AbstractC0174s f2851t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AbstractC0174s f2852u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AbstractC0174s f2853v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final N f2854w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Q1.h f2855x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Q1.f f2856y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final o f2857z;

    public i(Context context, Object obj, G1.n nVar, N1.b bVar, String str, Bitmap.Config config, Q1.d dVar, t tVar, R1.b bVar2, h3.m mVar, q qVar, boolean z3, boolean z4, boolean z5, boolean z6, b bVar3, b bVar4, b bVar5, AbstractC0174s abstractC0174s, AbstractC0174s abstractC0174s2, AbstractC0174s abstractC0174s3, AbstractC0174s abstractC0174s4, N n4, Q1.h hVar, Q1.f fVar, o oVar, d dVar2, c cVar) {
        this.f2832a = context;
        this.f2833b = obj;
        this.f2834c = nVar;
        this.f2835d = bVar;
        this.f2836e = str;
        this.f2837f = config;
        this.f2838g = dVar;
        this.f2839h = tVar;
        this.f2840i = bVar2;
        this.f2841j = mVar;
        this.f2842k = qVar;
        this.f2843l = z3;
        this.f2844m = z4;
        this.f2845n = z5;
        this.f2846o = z6;
        this.f2847p = bVar3;
        this.f2848q = bVar4;
        this.f2849r = bVar5;
        this.f2850s = abstractC0174s;
        this.f2851t = abstractC0174s2;
        this.f2852u = abstractC0174s3;
        this.f2853v = abstractC0174s4;
        this.f2854w = n4;
        this.f2855x = hVar;
        this.f2856y = fVar;
        this.f2857z = oVar;
        this.f2830A = dVar2;
        this.f2831B = cVar;
    }

    public static h a(i iVar) {
        Context context = iVar.f2832a;
        iVar.getClass();
        return new h(iVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (E2.l.a(this.f2832a, iVar.f2832a) && this.f2833b.equals(iVar.f2833b) && E2.l.a(this.f2834c, iVar.f2834c) && E2.l.a(null, null) && E2.l.a(this.f2835d, iVar.f2835d) && E2.l.a(this.f2836e, iVar.f2836e) && this.f2837f == iVar.f2837f && E2.l.a(null, null) && this.f2838g == iVar.f2838g && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(this.f2839h, iVar.f2839h) && E2.l.a(this.f2840i, iVar.f2840i) && E2.l.a(this.f2841j, iVar.f2841j) && this.f2842k.equals(iVar.f2842k) && this.f2843l == iVar.f2843l && this.f2844m == iVar.f2844m && this.f2845n == iVar.f2845n && this.f2846o == iVar.f2846o && this.f2847p == iVar.f2847p && this.f2848q == iVar.f2848q && this.f2849r == iVar.f2849r && E2.l.a(this.f2850s, iVar.f2850s) && E2.l.a(this.f2851t, iVar.f2851t) && E2.l.a(this.f2852u, iVar.f2852u) && E2.l.a(this.f2853v, iVar.f2853v) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(this.f2854w, iVar.f2854w) && this.f2855x.equals(iVar.f2855x) && this.f2856y == iVar.f2856y && this.f2857z.equals(iVar.f2857z) && this.f2830A.equals(iVar.f2830A) && E2.l.a(this.f2831B, iVar.f2831B)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2833b.hashCode() + (this.f2832a.hashCode() * 31)) * 31;
        G1.n nVar = this.f2834c;
        int iHashCode2 = (iHashCode + (nVar != null ? nVar.hashCode() : 0)) * 961;
        N1.b bVar = this.f2835d;
        int iHashCode3 = (iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f2836e;
        int iHashCode4 = (this.f2838g.hashCode() + ((this.f2837f.hashCode() + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31)) * 961)) * 29791;
        this.f2839h.getClass();
        return this.f2831B.hashCode() + ((this.f2830A.hashCode() + ((this.f2857z.f2876d.hashCode() + ((this.f2856y.hashCode() + ((this.f2855x.hashCode() + ((this.f2854w.hashCode() + ((this.f2853v.hashCode() + ((this.f2852u.hashCode() + ((this.f2851t.hashCode() + ((this.f2850s.hashCode() + ((this.f2849r.hashCode() + ((this.f2848q.hashCode() + ((this.f2847p.hashCode() + p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b((this.f2842k.f2885a.hashCode() + ((((this.f2840i.hashCode() + ((1 + iHashCode4) * 31)) * 31) + Arrays.hashCode(this.f2841j.f8252d)) * 31)) * 31, 31, this.f2843l), 31, this.f2844m), 31, this.f2845n), 31, this.f2846o)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * (-1807454463))) * 31);
    }
}
