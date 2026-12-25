package U1;

import T2.Q;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f3579a;

    public k(l lVar) {
        this.f3579a = lVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l lVar = this.f3579a;
        a aVarA = lVar.a();
        Q q4 = lVar.f3583d;
        q4.getClass();
        q4.i(null, aVarA);
    }
}
