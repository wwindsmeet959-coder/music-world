package S0;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D2.a f3116b;

    public /* synthetic */ l(D2.a aVar, int i4) {
        this.f3115a = i4;
        this.f3116b = aVar;
    }

    public final void onBackInvoked() {
        switch (this.f3115a) {
            case 0:
                D2.a aVar = this.f3116b;
                if (aVar != null) {
                    aVar.a();
                }
                break;
            default:
                D2.a aVar2 = this.f3116b;
                E2.l.e("$onBackInvoked", aVar2);
                aVar2.a();
                break;
        }
    }
}
