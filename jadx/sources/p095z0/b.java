package p095z0;

import E2.l;
import android.content.res.Resources;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f12718a;

    public b(Resources.Theme theme) {
        this.f12718a = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return l.a(this.f12718a, ((b) obj).f12718a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.ar_icon) + (this.f12718a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(theme=" + this.f12718a + ", id=2131099649)";
    }
}
