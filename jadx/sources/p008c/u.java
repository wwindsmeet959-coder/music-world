package p008c;

import D2.a;
import E2.l;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f7174a = new u();

    public final OnBackInvokedCallback a(a aVar) {
        l.e("onBackInvoked", aVar);
        return new S0.l(aVar, 1);
    }

    public final void b(Object obj, int i4, Object obj2) {
        l.e("dispatcher", obj);
        l.e("callback", obj2);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i4, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        l.e("dispatcher", obj);
        l.e("callback", obj2);
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
