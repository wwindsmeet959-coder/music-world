package P1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f2860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorSpace f2861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q1.g f2862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q1.f f2863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h3.m f2868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f2869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o f2870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f2871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f2872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f2873o;

    public m(Context context, Bitmap.Config config, ColorSpace colorSpace, Q1.g gVar, Q1.f fVar, boolean z3, boolean z4, boolean z5, String str, h3.m mVar, q qVar, o oVar, b bVar, b bVar2, b bVar3) {
        this.f2859a = context;
        this.f2860b = config;
        this.f2861c = colorSpace;
        this.f2862d = gVar;
        this.f2863e = fVar;
        this.f2864f = z3;
        this.f2865g = z4;
        this.f2866h = z5;
        this.f2867i = str;
        this.f2868j = mVar;
        this.f2869k = qVar;
        this.f2870l = oVar;
        this.f2871m = bVar;
        this.f2872n = bVar2;
        this.f2873o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (E2.l.a(this.f2859a, mVar.f2859a) && this.f2860b == mVar.f2860b && E2.l.a(this.f2861c, mVar.f2861c) && E2.l.a(this.f2862d, mVar.f2862d) && this.f2863e == mVar.f2863e && this.f2864f == mVar.f2864f && this.f2865g == mVar.f2865g && this.f2866h == mVar.f2866h && E2.l.a(this.f2867i, mVar.f2867i) && E2.l.a(this.f2868j, mVar.f2868j) && E2.l.a(this.f2869k, mVar.f2869k) && E2.l.a(this.f2870l, mVar.f2870l) && this.f2871m == mVar.f2871m && this.f2872n == mVar.f2872n && this.f2873o == mVar.f2873o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2860b.hashCode() + (this.f2859a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f2861c;
        int iB = p046m0.a.b(p046m0.a.b(p046m0.a.b((this.f2863e.hashCode() + ((this.f2862d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f2864f), 31, this.f2865g), 31, this.f2866h);
        String str = this.f2867i;
        return this.f2873o.hashCode() + ((this.f2872n.hashCode() + ((this.f2871m.hashCode() + ((this.f2870l.f2876d.hashCode() + ((this.f2869k.f2885a.hashCode() + ((((iB + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f2868j.f8252d)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
