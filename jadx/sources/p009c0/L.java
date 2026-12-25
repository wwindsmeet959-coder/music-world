package p009c0;

import android.graphics.RenderEffect;
import p005b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f7210a = new L();

    public final RenderEffect a(K k4, float f4, float f5, int i4) {
        return k4 == null ? RenderEffect.createBlurEffect(f4, f5, AbstractC0514p.E(i4)) : RenderEffect.createBlurEffect(f4, f5, k4.a(), AbstractC0514p.E(i4));
    }

    public final RenderEffect b(K k4, long j4) {
        return k4 == null ? RenderEffect.createOffsetEffect(c.d(j4), c.e(j4)) : RenderEffect.createOffsetEffect(c.d(j4), c.e(j4), k4.a());
    }
}
