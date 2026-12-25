package E1;

import E2.l;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.versionedparcelable.ParcelImpl;
import java.util.LinkedHashMap;
import p018f.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f828a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [f.a.<clinit>():void] */
    public /* synthetic */ a(int i4) {
        this.f828a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle;
        switch (this.f828a) {
            case 0:
                return new ParcelImpl(parcel);
            case 1:
                String string = parcel.readString();
                l.b(string);
                int i4 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    String string2 = parcel.readString();
                    l.b(string2);
                    String string3 = parcel.readString();
                    l.b(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new N1.b(string, linkedHashMap);
            case 2:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 3:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = android.support.v4.media.a.g(mediaDescription);
                CharSequence charSequenceI = android.support.v4.media.a.i(mediaDescription);
                CharSequence charSequenceH = android.support.v4.media.a.h(mediaDescription);
                CharSequence charSequenceC = android.support.v4.media.a.c(mediaDescription);
                Bitmap bitmapE = android.support.v4.media.a.e(mediaDescription);
                Uri uriF = android.support.v4.media.a.f(mediaDescription);
                Bundle bundleD = android.support.v4.media.a.d(mediaDescription);
                if (bundleD != null) {
                    bundleD = android.support.v4.media.session.b.b0(bundleD);
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable(MediaDescriptionCompat.DESCRIPTION_KEY_MEDIA_URI) : null;
                if (uriA == null) {
                    bundle = bundleD;
                } else if (bundleD.containsKey(MediaDescriptionCompat.DESCRIPTION_KEY_NULL_BUNDLE_FLAG) && bundleD.size() == 2) {
                    bundle = null;
                } else {
                    bundleD.remove(MediaDescriptionCompat.DESCRIPTION_KEY_MEDIA_URI);
                    bundleD.remove(MediaDescriptionCompat.DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
                    bundle = bundleD;
                }
                if (uriA == null) {
                    uriA = android.support.v4.media.b.a(mediaDescription);
                }
                android.support.v4.media.MediaDescriptionCompat mediaDescriptionCompat = new android.support.v4.media.MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
                mediaDescriptionCompat.f5624l = mediaDescription;
                return mediaDescriptionCompat;
            case 4:
                return new MediaMetadataCompat(parcel);
            case 5:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 6:
                return new android.support.v4.os.e(parcel);
            case 7:
                l.e("parcel", parcel);
                return new p018f.a(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            default:
                l.e("inParcel", parcel);
                return new g(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f828a) {
            case 0:
                return new ParcelImpl[i4];
            case 1:
                return new N1.b[i4];
            case 2:
                return new MediaBrowserCompat$MediaItem[i4];
            case 3:
                return new android.support.v4.media.MediaDescriptionCompat[i4];
            case 4:
                return new MediaMetadataCompat[i4];
            case 5:
                return new RatingCompat[i4];
            case 6:
                return new android.support.v4.os.e[i4];
            case 7:
                return new p018f.a[i4];
            default:
                return new g[i4];
        }
    }
}
