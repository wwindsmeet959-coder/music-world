package p085w1;

import B.j;
import E2.l;
import N2.o;
import java.util.Locale;
import p013d1.L;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12208g;

    public a(int i4, String str, String str2, String str3, boolean z3, int i5) {
        this.f12202a = str;
        this.f12203b = str2;
        this.f12204c = z3;
        this.f12205d = i4;
        this.f12206e = str3;
        this.f12207f = i5;
        Locale locale = Locale.US;
        l.d("US", locale);
        String upperCase = str2.toUpperCase(locale);
        l.d("this as java.lang.String).toUpperCase(locale)", upperCase);
        this.f12208g = o.v0(upperCase, "INT", false) ? 3 : (o.v0(upperCase, "CHAR", false) || o.v0(upperCase, "CLOB", false) || o.v0(upperCase, "TEXT", false)) ? 2 : o.v0(upperCase, "BLOB", false) ? 5 : (o.v0(upperCase, "REAL", false) || o.v0(upperCase, "FLOA", false) || o.v0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f12205d != aVar.f12205d) {
            return false;
        }
        if (!this.f12202a.equals(aVar.f12202a) || this.f12204c != aVar.f12204c) {
            return false;
        }
        int i4 = aVar.f12207f;
        String str = aVar.f12206e;
        String str2 = this.f12206e;
        int i5 = this.f12207f;
        if (i5 == 1 && i4 == 2 && str2 != null && !L.k(str2, str)) {
            return false;
        }
        if (i5 != 2 || i4 != 1 || str == null || L.k(str, str2)) {
            return (i5 == 0 || i5 != i4 || (str2 == null ? str == null : L.k(str2, str))) && this.f12208g == aVar.f12208g;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f12202a.hashCode() * 31) + this.f12208g) * 31) + (this.f12204c ? 1231 : 1237)) * 31) + this.f12205d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f12202a);
        sb.append("', type='");
        sb.append(this.f12203b);
        sb.append("', affinity='");
        sb.append(this.f12208g);
        sb.append("', notNull=");
        sb.append(this.f12204c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f12205d);
        sb.append(", defaultValue='");
        String str = this.f12206e;
        if (str == null) {
            str = "undefined";
        }
        return j.n(sb, str, "'}");
    }
}
