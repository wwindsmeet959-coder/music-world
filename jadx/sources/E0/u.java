package E0;

import A.AbstractC0014k;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i4, int i5) {
        builder.setLineBreakConfig(AbstractC0014k.a().setLineBreakStyle(i4).setLineBreakWordStyle(i5).build());
    }
}
