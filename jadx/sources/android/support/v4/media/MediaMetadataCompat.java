package android.support.v4.media;

import B.j;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p041l.C0630e;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f5625d;

    static {
        C0630e c0630e = new C0630e(0);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_TITLE, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ARTIST);
        j.u(0, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DURATION, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ALBUM);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_AUTHOR, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_WRITER);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_COMPOSER, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_COMPILATION);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DATE, 0, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_YEAR);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_GENRE, 0, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_TRACK_NUMBER);
        j.u(0, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_NUM_TRACKS, 0, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISC_NUMBER);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST, 2, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ART);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ART_URI, 2, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, 3, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_USER_RATING);
        j.u(3, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_RATING, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISPLAY_TITLE);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISPLAY_SUBTITLE, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISPLAY_DESCRIPTION);
        j.u(2, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON, 1, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON_URI);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_MEDIA_ID, 0, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_BT_FOLDER_TYPE);
        j.u(1, c0630e, androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_MEDIA_URI, 0, "android.media.metadata.ADVERTISEMENT");
        c0630e.put(androidx.media3.session.legacy.MediaMetadataCompat.METADATA_KEY_DOWNLOAD_STATUS, 0);
        CREATOR = new E1.a(4);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.f5625d = parcel.readBundle(android.support.v4.media.session.b.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeBundle(this.f5625d);
    }
}
