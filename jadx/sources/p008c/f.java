package p008c;

import E2.l;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.r;
import com.ar.music.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f7129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainActivity f7130e;

    public /* synthetic */ f(z zVar, MainActivity mainActivity) {
        this.f7129d = zVar;
        this.f7130e = mainActivity;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        z zVar = this.f7129d;
        MainActivity mainActivity = this.f7130e;
        if (enumC0420n == EnumC0420n.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = g.f7131a.a(mainActivity);
            l.e("invoker", onBackInvokedDispatcherA);
            zVar.f7190e = onBackInvokedDispatcherA;
            zVar.c(zVar.f7192g);
        }
    }
}
