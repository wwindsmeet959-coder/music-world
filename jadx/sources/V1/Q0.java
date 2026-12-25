package V1;

import java.util.List;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0621f f4141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f4143e;

    public Q0(String str, String str2, C0621f c0621f, List list, List list2) {
        E2.l.e("steps", list2);
        this.f4139a = str;
        this.f4140b = str2;
        this.f4141c = c0621f;
        this.f4142d = list;
        this.f4143e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q0)) {
            return false;
        }
        Q0 q4 = (Q0) obj;
        return E2.l.a(this.f4139a, q4.f4139a) && E2.l.a(this.f4140b, q4.f4140b) && E2.l.a(this.f4141c, q4.f4141c) && E2.l.a(this.f4142d, q4.f4142d) && E2.l.a(this.f4143e, q4.f4143e);
    }

    public final int hashCode() {
        return this.f4143e.hashCode() + B.j.c(this.f4142d, (this.f4141c.hashCode() + B.j.b(this.f4139a.hashCode() * 31, 31, this.f4140b)) * 31, 31);
    }

    public final String toString() {
        return "GuideSectionData(id=" + this.f4139a + ", title=" + this.f4140b + ", icon=" + this.f4141c + ", paragraphs=" + this.f4142d + ", steps=" + this.f4143e + ")";
    }
}
