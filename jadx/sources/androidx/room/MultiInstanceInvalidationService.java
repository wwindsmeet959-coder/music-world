package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f6982e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f6983f = new t(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f6984g = new s(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        E2.l.e("intent", intent);
        return this.f6984g;
    }
}
