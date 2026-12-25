package androidx.media3.common;

import android.view.SurfaceView;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new C.r(7);

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ SurfaceView lambda$static$0(int i4, int i5) {
        return null;
    }

    SurfaceView getDebugPreviewSurfaceView(int i4, int i5);
}
