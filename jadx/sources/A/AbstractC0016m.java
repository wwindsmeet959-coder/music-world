package A;

import android.view.inputmethod.CursorAnchorInfo;
import p009c0.AbstractC0514p;

/* JADX INFO: renamed from: A.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0016m {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, p005b0.d dVar) {
        return builder.setEditorBoundsInfo(AbstractC0014k.h().setEditorBounds(AbstractC0514p.D(dVar)).setHandwritingBounds(AbstractC0514p.D(dVar)).build());
    }
}
