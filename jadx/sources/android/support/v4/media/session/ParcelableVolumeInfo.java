package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5637h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5633d);
        parcel.writeInt(this.f5635f);
        parcel.writeInt(this.f5636g);
        parcel.writeInt(this.f5637h);
        parcel.writeInt(this.f5634e);
    }
}
