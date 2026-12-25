package V1;

import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: renamed from: V1.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0289q1 implements J.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f4861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4862b;

    public C0289q1(Window window, int i4) {
        this.f4861a = window;
        this.f4862b = i4;
    }

    @Override // J.I
    public final void a() {
        Window window = this.f4861a;
        int i4 = window.getAttributes().preferredDisplayModeId;
        int i5 = this.f4862b;
        if (i4 != i5) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.preferredDisplayModeId = i5;
            window.setAttributes(attributes);
        }
    }
}
