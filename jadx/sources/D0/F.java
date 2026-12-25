package D0;

import I0.InterfaceC0094k;
import java.util.List;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final P0.b f611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P0.k f612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0094k f613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f614j;

    public F(C0048g c0048g, J j4, List list, int i4, boolean z3, int i5, P0.b bVar, P0.k kVar, InterfaceC0094k interfaceC0094k, long j5) {
        this.f605a = c0048g;
        this.f606b = j4;
        this.f607c = list;
        this.f608d = i4;
        this.f609e = z3;
        this.f610f = i5;
        this.f611g = bVar;
        this.f612h = kVar;
        this.f613i = interfaceC0094k;
        this.f614j = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f4 = (F) obj;
        return E2.l.a(this.f605a, f4.f605a) && E2.l.a(this.f606b, f4.f606b) && E2.l.a(this.f607c, f4.f607c) && this.f608d == f4.f608d && this.f609e == f4.f609e && G2.a.r(this.f610f, f4.f610f) && E2.l.a(this.f611g, f4.f611g) && this.f612h == f4.f612h && E2.l.a(this.f613i, f4.f613i) && P0.a.b(this.f614j, f4.f614j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f614j) + ((this.f613i.hashCode() + ((this.f612h.hashCode() + ((this.f611g.hashCode() + AbstractC0649j.a(this.f610f, p046m0.a.b((B.j.c(this.f607c, (this.f606b.hashCode() + (this.f605a.hashCode() * 31)) * 31, 31) + this.f608d) * 31, 31, this.f609e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f605a);
        sb.append(", style=");
        sb.append(this.f606b);
        sb.append(", placeholders=");
        sb.append(this.f607c);
        sb.append(", maxLines=");
        sb.append(this.f608d);
        sb.append(", softWrap=");
        sb.append(this.f609e);
        sb.append(", overflow=");
        int i4 = this.f610f;
        if (G2.a.r(i4, 1)) {
            str = "Clip";
        } else if (G2.a.r(i4, 2)) {
            str = "Ellipsis";
        } else {
            str = G2.a.r(i4, 3) ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f611g);
        sb.append(", layoutDirection=");
        sb.append(this.f612h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f613i);
        sb.append(", constraints=");
        sb.append((Object) P0.a.l(this.f614j));
        sb.append(')');
        return sb.toString();
    }
}
