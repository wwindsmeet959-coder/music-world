package K0;

import E2.l;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f2382a;

    public a(Locale locale) {
        this.f2382a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return l.a(this.f2382a.toLanguageTag(), ((a) obj).f2382a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f2382a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f2382a.toLanguageTag();
    }
}
