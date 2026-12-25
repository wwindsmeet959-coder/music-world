package I0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0095l f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1715e;

    public J(AbstractC0095l abstractC0095l, y yVar, int i4, int i5, Object obj) {
        this.f1711a = abstractC0095l;
        this.f1712b = yVar;
        this.f1713c = i4;
        this.f1714d = i5;
        this.f1715e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j4 = (J) obj;
        return E2.l.a(this.f1711a, j4.f1711a) && E2.l.a(this.f1712b, j4.f1712b) && s.a(this.f1713c, j4.f1713c) && t.a(this.f1714d, j4.f1714d) && E2.l.a(this.f1715e, j4.f1715e);
    }

    public final int hashCode() {
        AbstractC0095l abstractC0095l = this.f1711a;
        int iA = AbstractC0649j.a(this.f1714d, AbstractC0649j.a(this.f1713c, (((abstractC0095l == null ? 0 : abstractC0095l.hashCode()) * 31) + this.f1712b.f1776d) * 31, 31), 31);
        Object obj = this.f1715e;
        return iA + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "TypefaceRequest(fontFamily=" + this.f1711a + ", fontWeight=" + this.f1712b + ", fontStyle=" + ((Object) s.b(this.f1713c)) + ", fontSynthesis=" + ((Object) t.b(this.f1714d)) + ", resourceLoaderCacheKey=" + this.f1715e + ')';
    }
}
