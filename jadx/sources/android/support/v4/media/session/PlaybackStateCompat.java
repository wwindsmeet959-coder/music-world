package android.support.v4.media.session;

import B.j;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f5644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f5646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f5647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Bundle f5648n;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CharSequence f5650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f5651f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Bundle f5652g;

        public CustomAction(Parcel parcel) {
            this.f5649d = parcel.readString();
            this.f5650e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5651f = parcel.readInt();
            this.f5652g = parcel.readBundle(b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f5650e) + ", mIcon=" + this.f5651f + ", mExtras=" + this.f5652g;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i4) {
            parcel.writeString(this.f5649d);
            TextUtils.writeToParcel(this.f5650e, parcel, i4);
            parcel.writeInt(this.f5651f);
            parcel.writeBundle(this.f5652g);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f5638d = parcel.readInt();
        this.f5639e = parcel.readLong();
        this.f5641g = parcel.readFloat();
        this.f5645k = parcel.readLong();
        this.f5640f = parcel.readLong();
        this.f5642h = parcel.readLong();
        this.f5644j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5646l = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f5647m = parcel.readLong();
        this.f5648n = parcel.readBundle(b.class.getClassLoader());
        this.f5643i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f5638d);
        sb.append(", position=");
        sb.append(this.f5639e);
        sb.append(", buffered position=");
        sb.append(this.f5640f);
        sb.append(", speed=");
        sb.append(this.f5641g);
        sb.append(", updated=");
        sb.append(this.f5645k);
        sb.append(", actions=");
        sb.append(this.f5642h);
        sb.append(", error code=");
        sb.append(this.f5643i);
        sb.append(", error message=");
        sb.append(this.f5644j);
        sb.append(", custom actions=");
        sb.append(this.f5646l);
        sb.append(", active item id=");
        return j.h(this.f5647m, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5638d);
        parcel.writeLong(this.f5639e);
        parcel.writeFloat(this.f5641g);
        parcel.writeLong(this.f5645k);
        parcel.writeLong(this.f5640f);
        parcel.writeLong(this.f5642h);
        TextUtils.writeToParcel(this.f5644j, parcel, i4);
        parcel.writeTypedList(this.f5646l);
        parcel.writeLong(this.f5647m);
        parcel.writeBundle(this.f5648n);
        parcel.writeInt(this.f5643i);
    }
}
