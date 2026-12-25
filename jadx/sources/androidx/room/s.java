package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class s extends Binder implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f7037e;

    public s(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f7037e = multiInstanceInvalidationService;
        attachInterface(this, o.f7016c);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
        String str = o.f7016c;
        if (i4 >= 1 && i4 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i4 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        n nVar = null;
        n nVar2 = null;
        if (i4 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(n.f7015b);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) {
                    m mVar = new m();
                    mVar.f7014e = strongBinder;
                    nVar = mVar;
                } else {
                    nVar = (n) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            E2.l.e("callback", nVar);
            int i6 = 0;
            if (string != null) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f7037e;
                synchronized (multiInstanceInvalidationService.f6983f) {
                    try {
                        int i7 = multiInstanceInvalidationService.f6981d + 1;
                        multiInstanceInvalidationService.f6981d = i7;
                        if (multiInstanceInvalidationService.f6983f.register(nVar, Integer.valueOf(i7))) {
                            multiInstanceInvalidationService.f6982e.put(Integer.valueOf(i7), string);
                            i6 = i7;
                        } else {
                            multiInstanceInvalidationService.f6981d--;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i6);
        } else if (i4 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(n.f7015b);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof n)) {
                    m mVar2 = new m();
                    mVar2.f7014e = strongBinder2;
                    nVar2 = mVar2;
                } else {
                    nVar2 = (n) iInterfaceQueryLocalInterface2;
                }
            }
            int i8 = parcel.readInt();
            E2.l.e("callback", nVar2);
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f7037e;
            synchronized (multiInstanceInvalidationService2.f6983f) {
                multiInstanceInvalidationService2.f6983f.unregister(nVar2);
            }
            parcel2.writeNoException();
        } else {
            if (i4 != 3) {
                return super.onTransact(i4, parcel, parcel2, i5);
            }
            int i9 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            E2.l.e("tables", strArrCreateStringArray);
            MultiInstanceInvalidationService multiInstanceInvalidationService3 = this.f7037e;
            synchronized (multiInstanceInvalidationService3.f6983f) {
                try {
                    String str2 = (String) multiInstanceInvalidationService3.f6982e.get(Integer.valueOf(i9));
                    if (str2 == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                    } else {
                        int iBeginBroadcast = multiInstanceInvalidationService3.f6983f.beginBroadcast();
                        for (int i10 = 0; i10 < iBeginBroadcast; i10++) {
                            try {
                                Object broadcastCookie = multiInstanceInvalidationService3.f6983f.getBroadcastCookie(i10);
                                E2.l.c("null cannot be cast to non-null type kotlin.Int", broadcastCookie);
                                Integer num = (Integer) broadcastCookie;
                                int iIntValue = num.intValue();
                                String str3 = (String) multiInstanceInvalidationService3.f6982e.get(num);
                                if (i9 != iIntValue && str2.equals(str3)) {
                                    try {
                                        ((n) multiInstanceInvalidationService3.f6983f.getBroadcastItem(i10)).a(strArrCreateStringArray);
                                    } catch (RemoteException e4) {
                                        Log.w("ROOM", "Error invoking a remote callback", e4);
                                    }
                                }
                            } catch (Throwable th2) {
                                multiInstanceInvalidationService3.f6983f.finishBroadcast();
                                throw th2;
                            }
                        }
                        multiInstanceInvalidationService3.f6983f.finishBroadcast();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return true;
    }
}
