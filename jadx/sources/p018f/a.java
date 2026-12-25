package p018f;

import E2.l;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new E1.a(7);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f7770e;

    public a(Intent intent, int i4) {
        this.f7769d = i4;
        this.f7770e = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i4 = this.f7769d;
        if (i4 != -1) {
            strValueOf = i4 != 0 ? String.valueOf(i4) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb.append(strValueOf);
        sb.append(", data=");
        sb.append(this.f7770e);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        l.e("dest", parcel);
        parcel.writeInt(this.f7769d);
        Intent intent = this.f7770e;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i4);
        }
    }
}
