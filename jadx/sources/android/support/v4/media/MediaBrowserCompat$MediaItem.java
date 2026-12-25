package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new E1.a(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaDescriptionCompat f5615e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaBrowserCompat$MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i4) {
        if (mediaDescriptionCompat == null) {
            throw new IllegalArgumentException("description cannot be null");
        }
        if (TextUtils.isEmpty(mediaDescriptionCompat.f5616d)) {
            throw new IllegalArgumentException("description must have a non-empty media id");
        }
        this.f5614d = i4;
        this.f5615e = mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f5614d + ", mDescription=" + this.f5615e + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5614d);
        this.f5615e.writeToParcel(parcel, i4);
    }

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f5614d = parcel.readInt();
        this.f5615e = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }
}
