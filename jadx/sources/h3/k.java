package h3;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f8235j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f8236k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f8237l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f8238m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8247i;

    public k(String str, String str2, long j4, String str3, String str4, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f8239a = str;
        this.f8240b = str2;
        this.f8241c = j4;
        this.f8242d = str3;
        this.f8243e = str4;
        this.f8244f = z3;
        this.f8245g = z4;
        this.f8246h = z5;
        this.f8247i = z6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (E2.l.a(kVar.f8239a, this.f8239a) && E2.l.a(kVar.f8240b, this.f8240b) && kVar.f8241c == this.f8241c && E2.l.a(kVar.f8242d, this.f8242d) && E2.l.a(kVar.f8243e, this.f8243e) && kVar.f8244f == this.f8244f && kVar.f8245g == this.f8245g && kVar.f8246h == this.f8246h && kVar.f8247i == this.f8247i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8247i) + p046m0.a.b(p046m0.a.b(p046m0.a.b(B.j.b(B.j.b(p046m0.a.c(B.j.b(B.j.b(527, 31, this.f8239a), 31, this.f8240b), this.f8241c, 31), 31, this.f8242d), 31, this.f8243e), 31, this.f8244f), 31, this.f8245g), 31, this.f8246h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8239a);
        sb.append('=');
        sb.append(this.f8240b);
        if (this.f8246h) {
            long j4 = this.f8241c;
            if (j4 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = ((DateFormat) m3.c.f9008a.get()).format(new Date(j4));
                E2.l.d("STANDARD_DATE_FORMAT.get().format(this)", str);
                sb.append(str);
            }
        }
        if (!this.f8247i) {
            sb.append("; domain=");
            sb.append(this.f8242d);
        }
        sb.append("; path=");
        sb.append(this.f8243e);
        if (this.f8244f) {
            sb.append("; secure");
        }
        if (this.f8245g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        E2.l.d("toString()", string);
        return string;
    }
}
