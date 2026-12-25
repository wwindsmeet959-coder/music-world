package P1;

import Q2.AbstractC0174s;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0174s f2787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0174s f2788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0174s f2789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0174s f2790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final R1.b f2791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q1.d f2792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f2793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f2796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f2797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f2798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f2799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f2800n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f2801o;

    public c(AbstractC0174s abstractC0174s, AbstractC0174s abstractC0174s2, AbstractC0174s abstractC0174s3, AbstractC0174s abstractC0174s4, R1.b bVar, Q1.d dVar, Bitmap.Config config, boolean z3, boolean z4, Drawable drawable, Drawable drawable2, Drawable drawable3, b bVar2, b bVar3, b bVar4) {
        this.f2787a = abstractC0174s;
        this.f2788b = abstractC0174s2;
        this.f2789c = abstractC0174s3;
        this.f2790d = abstractC0174s4;
        this.f2791e = bVar;
        this.f2792f = dVar;
        this.f2793g = config;
        this.f2794h = z3;
        this.f2795i = z4;
        this.f2796j = drawable;
        this.f2797k = drawable2;
        this.f2798l = drawable3;
        this.f2799m = bVar2;
        this.f2800n = bVar3;
        this.f2801o = bVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (E2.l.a(this.f2787a, cVar.f2787a) && E2.l.a(this.f2788b, cVar.f2788b) && E2.l.a(this.f2789c, cVar.f2789c) && E2.l.a(this.f2790d, cVar.f2790d) && E2.l.a(this.f2791e, cVar.f2791e) && this.f2792f == cVar.f2792f && this.f2793g == cVar.f2793g && this.f2794h == cVar.f2794h && this.f2795i == cVar.f2795i && E2.l.a(this.f2796j, cVar.f2796j) && E2.l.a(this.f2797k, cVar.f2797k) && E2.l.a(this.f2798l, cVar.f2798l) && this.f2799m == cVar.f2799m && this.f2800n == cVar.f2800n && this.f2801o == cVar.f2801o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = p046m0.a.b(p046m0.a.b((this.f2793g.hashCode() + ((this.f2792f.hashCode() + ((this.f2791e.hashCode() + ((this.f2790d.hashCode() + ((this.f2789c.hashCode() + ((this.f2788b.hashCode() + (this.f2787a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f2794h), 31, this.f2795i);
        Drawable drawable = this.f2796j;
        int iHashCode = (iB + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f2797k;
        int iHashCode2 = (iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f2798l;
        return this.f2801o.hashCode() + ((this.f2800n.hashCode() + ((this.f2799m.hashCode() + ((iHashCode2 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
