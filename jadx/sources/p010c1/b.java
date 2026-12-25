package p010c1;

import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcelable f7308b;

    public b(Object obj, Parcelable parcelable) {
        this.f7307a = obj;
        this.f7308b = parcelable;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f7307a, this.f7307a) && Objects.equals(bVar.f7308b, this.f7308b);
    }

    public final int hashCode() {
        Object obj = this.f7307a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Parcelable parcelable = this.f7308b;
        return (parcelable != null ? parcelable.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.f7307a + " " + this.f7308b + "}";
    }
}
