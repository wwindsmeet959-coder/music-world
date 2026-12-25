package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0106e0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1999a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1999a) {
            case 0:
                return new C0108f0(parcel.readFloat());
            case 1:
                return new C0110g0(parcel.readInt());
            default:
                return new C0112h0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f1999a) {
            case 0:
                return new C0108f0[i4];
            case 1:
                return new C0110g0[i4];
            default:
                return new C0112h0[i4];
        }
    }
}
