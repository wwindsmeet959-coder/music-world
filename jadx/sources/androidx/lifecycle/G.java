package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, EnumC0420n enumC0420n) {
        E2.l.e("activity", activity);
        E2.l.e("event", enumC0420n);
        if (activity instanceof InterfaceC0425t) {
            N nA = ((InterfaceC0425t) activity).a();
            if (nA instanceof C0427v) {
                ((C0427v) nA).l(enumC0420n);
            }
        }
    }

    public static void b(Activity activity) {
        E2.l.e("activity", activity);
        if (Build.VERSION.SDK_INT >= 29) {
            I.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new I.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new I(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
