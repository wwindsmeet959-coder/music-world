package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class LegacyParcelableUtil {
    private LegacyParcelableUtil() {
    }

    public static <T extends Parcelable, U extends Parcelable> T convert(U u4, Parcelable.Creator<T> creator) {
        if (u4 == null) {
            return null;
        }
        Parcelable parcelable = (Parcelable) maybeApplyMediaDescriptionParcelableBugWorkaround(u4);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (T) maybeApplyMediaDescriptionParcelableBugWorkaround(creator.createFromParcel(parcelObtain));
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.util.ArrayList<T extends android.os.Parcelable> */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Parcelable, U extends Parcelable> ArrayList<T> convertList(List<U> list, Parcelable.Creator<T> creator) {
        if (list == null) {
            return null;
        }
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            arrayList.add(convert(list.get(i4), creator));
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T maybeApplyMediaDescriptionParcelableBugWorkaround(T t4) {
        int i4 = Util.SDK_INT;
        if (i4 < 21 || i4 >= 23) {
            return t4;
        }
        if (!(t4 instanceof android.support.v4.media.MediaBrowserCompat$MediaItem)) {
            return t4 instanceof android.support.v4.media.MediaDescriptionCompat ? (T) rebuildMediaDescriptionCompat((android.support.v4.media.MediaDescriptionCompat) t4) : t4;
        }
        android.support.v4.media.MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (android.support.v4.media.MediaBrowserCompat$MediaItem) t4;
        return (T) new android.support.v4.media.MediaBrowserCompat$MediaItem(rebuildMediaDescriptionCompat(mediaBrowserCompat$MediaItem.f5615e), mediaBrowserCompat$MediaItem.f5614d);
    }

    private static android.support.v4.media.MediaDescriptionCompat rebuildMediaDescriptionCompat(android.support.v4.media.MediaDescriptionCompat mediaDescriptionCompat) {
        return new android.support.v4.media.MediaDescriptionCompat(mediaDescriptionCompat.f5616d, mediaDescriptionCompat.f5617e, mediaDescriptionCompat.f5618f, mediaDescriptionCompat.f5619g, mediaDescriptionCompat.f5620h, mediaDescriptionCompat.f5621i, mediaDescriptionCompat.f5622j, mediaDescriptionCompat.f5623k);
    }
}
