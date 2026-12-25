package p008c;

import E2.l;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class o extends n {
    @Override // p008c.n
    public void a(Window window) {
        l.e("window", window);
        window.getAttributes().layoutInDisplayCutoutMode = 1;
    }
}
