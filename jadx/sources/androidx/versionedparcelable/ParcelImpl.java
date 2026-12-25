package androidx.versionedparcelable;

import E1.a;
import E1.d;
import E1.e;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f7050d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ParcelImpl(e eVar) {
        this.f7050d = eVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        new d(parcel).l(this.f7050d);
    }

    public ParcelImpl(Parcel parcel) {
        this.f7050d = new d(parcel).h();
    }
}
