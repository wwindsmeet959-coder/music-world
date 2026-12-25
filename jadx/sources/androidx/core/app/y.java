package androidx.core.app;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f5972c;

    public y(String str, int i4, Notification notification) {
        this.f5970a = str;
        this.f5971b = i4;
        this.f5972c = notification;
    }

    public final void a(p004b.c cVar) {
        String str = this.f5970a;
        int i4 = this.f5971b;
        p004b.a aVar = (p004b.a) cVar;
        aVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(p004b.c.f7053d);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i4);
            parcelObtain.writeString(null);
            Notification notification = this.f5972c;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            aVar.f7051e.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        return "NotifyTask[packageName:" + this.f5970a + ", id:" + this.f5971b + ", tag:null]";
    }
}
