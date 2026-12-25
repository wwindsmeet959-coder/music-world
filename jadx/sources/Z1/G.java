package Z1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class G extends x0 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.trackselection.b f5418d;

    public G(androidx.media3.exoplayer.trackselection.b bVar) {
        this.f5418d = bVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f5418d.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G) {
            return this.f5418d.equals(((G) obj).f5418d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5418d.hashCode();
    }

    public final String toString() {
        return this.f5418d.toString();
    }
}
