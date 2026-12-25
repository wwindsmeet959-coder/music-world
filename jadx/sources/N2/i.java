package N2;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f2636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f2638c;

    public i(Matcher matcher, String str) {
        E2.l.e("input", str);
        this.f2636a = matcher;
        this.f2637b = str;
    }

    public final List a() {
        if (this.f2638c == null) {
            this.f2638c = new h(this);
        }
        h hVar = this.f2638c;
        E2.l.b(hVar);
        return hVar;
    }

    public final K2.d b() {
        Matcher matcher = this.f2636a;
        return E1.b.h0(matcher.start(), matcher.end());
    }

    public final i c() {
        Matcher matcher = this.f2636a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        String str = this.f2637b;
        if (iEnd > str.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(str);
        E2.l.d("matcher(...)", matcher2);
        if (matcher2.find(iEnd)) {
            return new i(matcher2, str);
        }
        return null;
    }
}
