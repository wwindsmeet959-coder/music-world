package p008c;

import E2.l;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.T;
import androidx.lifecycle.r;
import com.ar.music.app.MainActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p088x1.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7127e;

    public /* synthetic */ d(int i4, Object obj) {
        this.f7126d = i4;
        this.f7127e = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        Window window;
        View viewPeekDecorView;
        switch (this.f7126d) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.f7127e;
                if (enumC0420n == EnumC0420n.ON_STOP && (window = mainActivity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) this.f7127e;
                if (enumC0420n == EnumC0420n.ON_DESTROY) {
                    mainActivity2.f7147e.f7674b = null;
                    if (!mainActivity2.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = mainActivity2.d().f2874a;
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((T) it.next()).c();
                        }
                        linkedHashMap.clear();
                    }
                    j jVar = mainActivity2.f7151i;
                    MainActivity mainActivity3 = jVar.f7136g;
                    mainActivity3.getWindow().getDecorView().removeCallbacks(jVar);
                    mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(jVar);
                }
                break;
            default:
                e eVar = (e) this.f7127e;
                l.e("this$0", eVar);
                if (enumC0420n == EnumC0420n.ON_START) {
                    eVar.f12246f = true;
                } else if (enumC0420n == EnumC0420n.ON_STOP) {
                    eVar.f12246f = false;
                }
                break;
        }
    }
}
