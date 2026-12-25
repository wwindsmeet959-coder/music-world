package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114i0 implements Parcelable.ClassLoaderCreator {
    public static C0116j0 a(Parcel parcel, ClassLoader classLoader) {
        W w3;
        if (classLoader == null) {
            classLoader = C0114i0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i4 = parcel.readInt();
        if (i4 == 0) {
            w3 = W.f1972f;
        } else if (i4 == 1) {
            w3 = W.f1975i;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException(B.j.j("Unsupported MutableState policy ", " was restored", i4));
            }
            w3 = W.f1973g;
        }
        return new C0116j0(value, w3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new C0116j0[i4];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
