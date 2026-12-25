package androidx.core.graphics.drawable;

import E1.c;
import E1.d;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(c cVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f5976a = cVar.f(iconCompat.f5976a, 1);
        byte[] bArr = iconCompat.f5978c;
        if (cVar.e(2)) {
            Parcel parcel = ((d) cVar).f843e;
            int i4 = parcel.readInt();
            if (i4 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i4];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f5978c = bArr;
        iconCompat.f5979d = cVar.g(iconCompat.f5979d, 3);
        iconCompat.f5980e = cVar.f(iconCompat.f5980e, 4);
        iconCompat.f5981f = cVar.f(iconCompat.f5981f, 5);
        iconCompat.f5982g = (ColorStateList) cVar.g(iconCompat.f5982g, 6);
        String string = iconCompat.f5984i;
        if (cVar.e(7)) {
            string = ((d) cVar).f843e.readString();
        }
        iconCompat.f5984i = string;
        String string2 = iconCompat.f5985j;
        if (cVar.e(8)) {
            string2 = ((d) cVar).f843e.readString();
        }
        iconCompat.f5985j = string2;
        iconCompat.f5983h = PorterDuff.Mode.valueOf(iconCompat.f5984i);
        switch (iconCompat.f5976a) {
            case -1:
                Parcelable parcelable = iconCompat.f5979d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f5977b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f5979d;
                if (parcelable2 != null) {
                    iconCompat.f5977b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f5978c;
                    iconCompat.f5977b = bArr3;
                    iconCompat.f5976a = 3;
                    iconCompat.f5980e = 0;
                    iconCompat.f5981f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f5978c, Charset.forName("UTF-16"));
                iconCompat.f5977b = str;
                if (iconCompat.f5976a == 2 && iconCompat.f5985j == null) {
                    iconCompat.f5985j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f5977b = iconCompat.f5978c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, c cVar) {
        cVar.getClass();
        iconCompat.f5984i = iconCompat.f5983h.name();
        switch (iconCompat.f5976a) {
            case -1:
                iconCompat.f5979d = (Parcelable) iconCompat.f5977b;
                break;
            case 1:
            case 5:
                iconCompat.f5979d = (Parcelable) iconCompat.f5977b;
                break;
            case 2:
                iconCompat.f5978c = ((String) iconCompat.f5977b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f5978c = (byte[]) iconCompat.f5977b;
                break;
            case 4:
            case 6:
                iconCompat.f5978c = iconCompat.f5977b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f5976a;
        if (-1 != i4) {
            cVar.j(i4, 1);
        }
        byte[] bArr = iconCompat.f5978c;
        if (bArr != null) {
            cVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((d) cVar).f843e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f5979d;
        if (parcelable != null) {
            cVar.k(parcelable, 3);
        }
        int i5 = iconCompat.f5980e;
        if (i5 != 0) {
            cVar.j(i5, 4);
        }
        int i6 = iconCompat.f5981f;
        if (i6 != 0) {
            cVar.j(i6, 5);
        }
        ColorStateList colorStateList = iconCompat.f5982g;
        if (colorStateList != null) {
            cVar.k(colorStateList, 6);
        }
        String str = iconCompat.f5984i;
        if (str != null) {
            cVar.i(7);
            ((d) cVar).f843e.writeString(str);
        }
        String str2 = iconCompat.f5985j;
        if (str2 != null) {
            cVar.i(8);
            ((d) cVar).f843e.writeString(str2);
        }
    }
}
