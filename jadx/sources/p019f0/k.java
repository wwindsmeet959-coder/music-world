package p019f0;

import android.graphics.Outline;
import p009c0.C0507i;
import p009c0.I;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f7889a = new k();

    public final void a(Outline outline, I i4) {
        if (!(i4 instanceof C0507i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C0507i) i4).f7273a);
    }
}
