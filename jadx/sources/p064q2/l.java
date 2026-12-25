package p064q2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10131d;

    public static final Throwable a(Object obj) {
        if (obj instanceof k) {
            return ((k) obj).f10130d;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return E2.l.a(this.f10131d, ((l) obj).f10131d);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f10131d;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f10131d;
        if (obj instanceof k) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }
}
