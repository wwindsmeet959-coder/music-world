package p013d1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p072t.S;

/* JADX INFO: renamed from: d1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0557j implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N f7532a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f7533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0552e f7534c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public ViewOnApplyWindowInsetsListenerC0557j(View view, InterfaceC0552e interfaceC0552e) {
        this.f7533b = view;
        this.f7534c = interfaceC0552e;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        N nB = N.b(view, windowInsets);
        int i4 = Build.VERSION.SDK_INT;
        InterfaceC0552e interfaceC0552e = this.f7534c;
        if (i4 < 30) {
            AbstractC0558k.a(windowInsets, this.f7533b);
            if (nB.equals(this.f7532a)) {
                return ((S) interfaceC0552e).a(view, nB).a();
            }
        }
        this.f7532a = nB;
        N nA = ((S) interfaceC0552e).a(view, nB);
        if (i4 >= 30) {
            return nA.a();
        }
        int i5 = AbstractC0563p.f7539a;
        AbstractC0556i.a(view);
        return nA.a();
    }
}
