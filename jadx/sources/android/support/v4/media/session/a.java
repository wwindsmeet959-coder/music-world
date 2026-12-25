package android.support.v4.media.session;

import B.j;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5653a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [android.support.v4.media.session.MediaSessionCompat$QueueItem.<clinit>():void] */
    public /* synthetic */ a(int i4) {
        this.f5653a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        switch (this.f5653a) {
            case 0:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f5630d = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 1:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new a(1);

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final MediaDescriptionCompat f5628d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final long f5629e;

                    {
                        this.f5628d = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f5629e = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.f5628d);
                        sb.append(", Id=");
                        return j.h(this.f5629e, " }", sb);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i4) {
                        this.f5628d.writeToParcel(parcel2, i4);
                        parcel2.writeLong(this.f5629e);
                    }
                };
            case 2:
                return new MediaSessionCompat$Token(parcel.readParcelable(null));
            case 3:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f5633d = parcel.readInt();
                parcelableVolumeInfo.f5635f = parcel.readInt();
                parcelableVolumeInfo.f5636g = parcel.readInt();
                parcelableVolumeInfo.f5637h = parcel.readInt();
                parcelableVolumeInfo.f5634e = parcel.readInt();
                return parcelableVolumeInfo;
            default:
                return new PlaybackStateCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f5653a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i4];
            case 1:
                return new MediaSessionCompat$QueueItem[i4];
            case 2:
                return new MediaSessionCompat$Token[i4];
            case 3:
                return new ParcelableVolumeInfo[i4];
            default:
                return new PlaybackStateCompat[i4];
        }
    }
}
