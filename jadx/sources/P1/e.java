package P1;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f2806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f2807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f2808c;

    public e(Drawable drawable, i iVar, Throwable th) {
        this.f2806a = drawable;
        this.f2807b = iVar;
        this.f2808c = th;
    }

    @Override // P1.j
    public final i a() {
        return this.f2807b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (E2.l.a(this.f2806a, eVar.f2806a)) {
                if (E2.l.a(this.f2807b, eVar.f2807b) && E2.l.a(this.f2808c, eVar.f2808c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f2806a;
        return this.f2808c.hashCode() + ((this.f2807b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
