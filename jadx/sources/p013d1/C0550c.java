package p013d1;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: d1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0550c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f7524a;

    public C0550c(DisplayCutout displayCutout) {
        this.f7524a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0550c.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f7524a, ((C0550c) obj).f7524a);
    }

    public final int hashCode() {
        return this.f7524a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f7524a + "}";
    }
}
