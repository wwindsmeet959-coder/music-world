package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(E1.c cVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        E1.e eVarH = remoteActionCompat.f5903a;
        if (cVar.e(1)) {
            eVarH = cVar.h();
        }
        remoteActionCompat.f5903a = (IconCompat) eVarH;
        CharSequence charSequence = remoteActionCompat.f5904b;
        if (cVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((E1.d) cVar).f843e);
        }
        remoteActionCompat.f5904b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f5905c;
        if (cVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((E1.d) cVar).f843e);
        }
        remoteActionCompat.f5905c = charSequence2;
        remoteActionCompat.f5906d = (PendingIntent) cVar.g(remoteActionCompat.f5906d, 4);
        boolean z3 = remoteActionCompat.f5907e;
        if (cVar.e(5)) {
            z3 = ((E1.d) cVar).f843e.readInt() != 0;
        }
        remoteActionCompat.f5907e = z3;
        boolean z4 = remoteActionCompat.f5908f;
        if (cVar.e(6)) {
            z4 = ((E1.d) cVar).f843e.readInt() != 0;
        }
        remoteActionCompat.f5908f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, E1.c cVar) {
        cVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f5903a;
        cVar.i(1);
        cVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f5904b;
        cVar.i(2);
        Parcel parcel = ((E1.d) cVar).f843e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f5905c;
        cVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        cVar.k(remoteActionCompat.f5906d, 4);
        boolean z3 = remoteActionCompat.f5907e;
        cVar.i(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f5908f;
        cVar.i(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
