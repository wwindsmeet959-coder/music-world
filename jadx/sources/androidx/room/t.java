package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;

/* JADX INFO: loaded from: classes.dex */
public final class t extends RemoteCallbackList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f7038a;

    public t(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f7038a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        E2.l.e("callback", (n) iInterface);
        E2.l.e("cookie", obj);
        this.f7038a.f6982e.remove((Integer) obj);
    }
}
