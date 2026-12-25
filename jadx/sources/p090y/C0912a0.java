package p090y;

import E2.l;
import J0.n;
import J0.o;
import K0.b;
import p053o.AbstractC0649j;

/* JADX INFO: renamed from: y.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0912a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0912a0 f12383g = new C0912a0(0, 127);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f12385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f12388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12389f;

    public C0912a0(int i4, int i5) {
        i4 = (i5 & 8) != 0 ? -1 : i4;
        this.f12384a = -1;
        this.f12385b = null;
        this.f12386c = 0;
        this.f12387d = i4;
        this.f12388e = null;
        this.f12389f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0912a0)) {
            return false;
        }
        C0912a0 c0912a0 = (C0912a0) obj;
        return n.a(this.f12384a, c0912a0.f12384a) && l.a(this.f12385b, c0912a0.f12385b) && o.a(this.f12386c, c0912a0.f12386c) && J0.l.a(this.f12387d, c0912a0.f12387d) && l.a(null, null) && l.a(this.f12388e, c0912a0.f12388e) && l.a(this.f12389f, c0912a0.f12389f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f12384a) * 31;
        Boolean bool = this.f12385b;
        int iA = AbstractC0649j.a(this.f12387d, AbstractC0649j.a(this.f12386c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f12388e;
        int iHashCode2 = (iA + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        b bVar = this.f12389f;
        return iHashCode2 + (bVar != null ? bVar.f2384d.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) n.b(this.f12384a)) + ", autoCorrectEnabled=" + this.f12385b + ", keyboardType=" + ((Object) o.b(this.f12386c)) + ", imeAction=" + ((Object) J0.l.b(this.f12387d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f12388e + ", hintLocales=" + this.f12389f + ')';
    }
}
