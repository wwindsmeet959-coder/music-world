package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new E1.a(6);
    final Handler mHandler;
    final boolean mLocal;
    b mReceiver;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(Handler handler) {
        this.mLocal = true;
        this.mHandler = handler;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void onReceiveResult(int i4, Bundle bundle) {
    }

    public void send(int i4, Bundle bundle) {
        if (this.mLocal) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new d(this, i4, bundle));
                return;
            } else {
                onReceiveResult(i4, bundle);
                return;
            }
        }
        b bVar = this.mReceiver;
        if (bVar != null) {
            try {
                bVar.b(i4, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        synchronized (this) {
            try {
                if (this.mReceiver == null) {
                    this.mReceiver = new c(this);
                }
                parcel.writeStrongBinder(this.mReceiver.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public e(Parcel parcel) {
        this.mLocal = false;
        b bVar = null;
        this.mHandler = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i4 = c.f5664f;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(b.f5663a);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof b)) {
                bVar = (b) iInterfaceQueryLocalInterface;
            } else {
                a aVar = new a();
                aVar.f5662e = strongBinder;
                bVar = aVar;
            }
        }
        this.mReceiver = bVar;
    }
}
