package H1;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitmapDrawable f1469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1470b;

    public g(BitmapDrawable bitmapDrawable, boolean z3) {
        this.f1469a = bitmapDrawable;
        this.f1470b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f1469a.equals(gVar.f1469a) && this.f1470b == gVar.f1470b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1470b) + (this.f1469a.hashCode() * 31);
    }
}
