package J0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f2246g = new m(false, 0, true, 1, 1, K0.b.f2383f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K0.b f2252f;

    public m(boolean z3, int i4, boolean z4, int i5, int i6, K0.b bVar) {
        this.f2247a = z3;
        this.f2248b = i4;
        this.f2249c = z4;
        this.f2250d = i5;
        this.f2251e = i6;
        this.f2252f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f2247a == mVar.f2247a && n.a(this.f2248b, mVar.f2248b) && this.f2249c == mVar.f2249c && o.a(this.f2250d, mVar.f2250d) && l.a(this.f2251e, mVar.f2251e) && E2.l.a(null, null) && E2.l.a(this.f2252f, mVar.f2252f);
    }

    public final int hashCode() {
        return this.f2252f.f2384d.hashCode() + AbstractC0649j.a(this.f2251e, AbstractC0649j.a(this.f2250d, p046m0.a.b(AbstractC0649j.a(this.f2248b, Boolean.hashCode(this.f2247a) * 31, 31), 31, this.f2249c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f2247a + ", capitalization=" + ((Object) n.b(this.f2248b)) + ", autoCorrect=" + this.f2249c + ", keyboardType=" + ((Object) o.b(this.f2250d)) + ", imeAction=" + ((Object) l.b(this.f2251e)) + ", platformImeOptions=null, hintLocales=" + this.f2252f + ')';
    }
}
