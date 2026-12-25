package h3;

import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f8271c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f8272d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f8274b;

    public q(String str, String[] strArr) {
        this.f8273a = str;
        this.f8274b = strArr;
    }

    public final Charset a(Charset charset) {
        String str;
        String[] strArr = this.f8274b;
        int i4 = 0;
        int iK = p067r2.x.k(0, strArr.length - 1, 2);
        if (iK < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!N2.v.m0(strArr[i4], "charset")) {
                if (i4 == iK) {
                    str = null;
                    break;
                }
                i4 += 2;
            } else {
                str = strArr[i4 + 1];
                break;
            }
        }
        if (str == null) {
            return charset;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q) && E2.l.a(((q) obj).f8273a, this.f8273a);
    }

    public final int hashCode() {
        return this.f8273a.hashCode();
    }

    public final String toString() {
        return this.f8273a;
    }
}
