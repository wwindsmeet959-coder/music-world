package androidx.media3.common;

import Z1.W;
import Z1.Y;
import Z1.z0;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        W w3 = Y.f5444e;
        return z0.f5540h;
    }

    ViewGroup getAdViewGroup();
}
