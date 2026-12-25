package N1;

import E2.l;
import android.graphics.Bitmap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2599b;

    public c(Bitmap bitmap, Map map) {
        this.f2598a = bitmap;
        this.f2599b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (l.a(this.f2598a, cVar.f2598a) && l.a(this.f2599b, cVar.f2599b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2599b.hashCode() + (this.f2598a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f2598a + ", extras=" + this.f2599b + ')';
    }
}
