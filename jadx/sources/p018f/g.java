package p018f;

import E1.a;
import E2.l;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IntentSender f7777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f7778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7780g;

    public g(Parcel parcel) {
        l.e("parcel", parcel);
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        l.b(parcelable);
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        int i4 = parcel.readInt();
        int i5 = parcel.readInt();
        this.f7777d = (IntentSender) parcelable;
        this.f7778e = intent;
        this.f7779f = i4;
        this.f7780g = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        l.e("dest", parcel);
        parcel.writeParcelable(this.f7777d, i4);
        parcel.writeParcelable(this.f7778e, i4);
        parcel.writeInt(this.f7779f);
        parcel.writeInt(this.f7780g);
    }
}
