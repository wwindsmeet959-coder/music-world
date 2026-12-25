package V1;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3830b;

    public F0(String str, String str2) {
        E2.l.e(TtmlNode.ATTR_ID, str2);
        this.f3829a = str;
        this.f3830b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f4 = (F0) obj;
        return E2.l.a(this.f3829a, f4.f3829a) && E2.l.a(this.f3830b, f4.f3830b);
    }

    public final int hashCode() {
        return this.f3830b.hashCode() + (this.f3829a.hashCode() * 31);
    }

    public final String toString() {
        return "DetailRoute(kind=" + this.f3829a + ", id=" + this.f3830b + ")";
    }
}
