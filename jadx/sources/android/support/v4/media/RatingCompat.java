package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new E1.a(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5627e;

    public RatingCompat(int i4, float f4) {
        this.f5626d = i4;
        this.f5627e = f4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f5626d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f5626d);
        sb.append(" rating=");
        float f4 = this.f5627e;
        sb.append(f4 < 0.0f ? "unrated" : String.valueOf(f4));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5626d);
        parcel.writeFloat(this.f5627e);
    }
}
