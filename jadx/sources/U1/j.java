package U1;

import T2.Q;
import android.hardware.display.DisplayManager;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f3578a;

    public j(l lVar) {
        this.f3578a = lVar;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        if (i4 == 0) {
            l lVar = this.f3578a;
            a aVarA = lVar.a();
            Q q4 = lVar.f3583d;
            q4.getClass();
            q4.i(null, aVarA);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
    }
}
