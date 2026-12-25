package p009c0;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import p012d0.c;
import p012d0.d;

/* JADX INFO: renamed from: c0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0509k {
    public static final c a(Bitmap bitmap) {
        c cVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (cVarB = x.b(colorSpace)) == null) ? d.f7420c : cVarB;
    }

    public static final Bitmap b(int i4, int i5, int i6, boolean z3, c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i4, i5, AbstractC0514p.G(i6), z3, x.a(cVar));
    }
}
