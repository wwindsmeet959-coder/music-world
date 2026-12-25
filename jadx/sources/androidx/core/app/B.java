package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f5887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f5888f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashSet f5889g = new HashSet();

    public B(Context context) {
        this.f5886d = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f5887e = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(A a3) {
        boolean z3;
        ArrayDeque arrayDeque;
        boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = a3.f5881a;
        if (zIsLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + a3.f5884d.size() + " queued tasks");
        }
        if (a3.f5884d.isEmpty()) {
            return;
        }
        if (a3.f5882b) {
            z3 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f5886d;
            boolean zBindService = context.bindService(component, this, 33);
            a3.f5882b = zBindService;
            if (zBindService) {
                a3.f5885e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z3 = a3.f5882b;
        }
        if (!z3 || a3.f5883c == null) {
            b(a3);
            return;
        }
        while (true) {
            arrayDeque = a3.f5884d;
            y yVar = (y) arrayDeque.peek();
            if (yVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + yVar);
                }
                yVar.a(a3.f5883c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e4) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e4);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(a3);
    }

    public final void b(A a3) {
        Handler handler = this.f5887e;
        ComponentName componentName = a3.f5881a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i4 = a3.f5885e;
        int i5 = i4 + 1;
        a3.f5885e = i5;
        if (i5 <= 6) {
            int i6 = (1 << i4) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i6 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i6);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = a3.f5884d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(a3.f5885e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i4 = message.what;
        p004b.c cVar = null;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        return false;
                    }
                    A a3 = (A) this.f5888f.get((ComponentName) message.obj);
                    if (a3 != null) {
                        a(a3);
                    }
                    return true;
                }
                A a4 = (A) this.f5888f.get((ComponentName) message.obj);
                if (a4 != null) {
                    if (a4.f5882b) {
                        this.f5886d.unbindService(this);
                        a4.f5882b = false;
                    }
                    a4.f5883c = null;
                }
                return true;
            }
            z zVar = (z) message.obj;
            ComponentName componentName = zVar.f5973a;
            IBinder iBinder = zVar.f5974b;
            A a5 = (A) this.f5888f.get(componentName);
            if (a5 != null) {
                int i5 = p004b.b.f7052e;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(p004b.c.f7053d);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p004b.c)) {
                        p004b.a aVar = new p004b.a();
                        aVar.f7051e = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (p004b.c) iInterfaceQueryLocalInterface;
                    }
                }
                a5.f5883c = cVar;
                a5.f5885e = 0;
                a(a5);
            }
            return true;
        }
        y yVar = (y) message.obj;
        String string = Settings.Secure.getString(this.f5886d.getContentResolver(), "enabled_notification_listeners");
        synchronized (C.f5890c) {
            if (string != null) {
                try {
                    if (!string.equals(C.f5891d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        C.f5892e = hashSet2;
                        C.f5891d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = C.f5892e;
        }
        if (!hashSet.equals(this.f5889g)) {
            this.f5889g = hashSet;
            List<ResolveInfo> listQueryIntentServices = this.f5886d.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            for (ComponentName componentName3 : hashSet3) {
                if (!this.f5888f.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                    }
                    this.f5888f.put(componentName3, new A(componentName3));
                }
            }
            Iterator it = this.f5888f.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    A a6 = (A) entry.getValue();
                    if (a6.f5882b) {
                        this.f5886d.unbindService(this);
                        a6.f5882b = false;
                    }
                    a6.f5883c = null;
                    it.remove();
                }
            }
        }
        for (A a7 : this.f5888f.values()) {
            a7.f5884d.add(yVar);
            a(a7);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f5887e.obtainMessage(1, new z(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f5887e.obtainMessage(2, componentName).sendToTarget();
    }
}
