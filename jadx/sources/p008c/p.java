package p008c;

import E2.l;
import android.os.Build;
import android.view.View;
import android.view.Window;
import p013d1.C0555h;
import p013d1.O;
import p013d1.P;
import p013d1.Q;
import p013d1.S;
import p013d1.r;

/* JADX INFO: loaded from: classes.dex */
public class p extends o {
    @Override // p008c.n
    public void b(C c4, C c5, Window window, View view, boolean z3, boolean z4) {
        S p4;
        l.e("statusBarStyle", c4);
        l.e("navigationBarStyle", c5);
        l.e("window", window);
        l.e("view", view);
        r.m(window);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        if (Build.VERSION.SDK_INT >= 30) {
            new C0555h(23, view).f7531f = view;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            p4 = new Q(window);
        } else {
            p4 = i4 >= 30 ? new P(window) : new O(window);
        }
        p4.r(!z3);
        p4.q(!z4);
    }
}
