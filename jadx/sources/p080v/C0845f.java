package p080v;

import B.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: v.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0845f implements Parcelable {
    public static final Parcelable.Creator<C0845f> CREATOR = new C0844e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11603d;

    public C0845f(int i4) {
        this.f11603d = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0845f) && this.f11603d == ((C0845f) obj).f11603d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11603d);
    }

    public final String toString() {
        return j.l(new StringBuilder("DefaultLazyKey(index="), this.f11603d, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f11603d);
    }
}
