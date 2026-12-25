package p009c0;

import android.graphics.PathMeasure;

/* JADX INFO: renamed from: c0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0508j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f7277a;

    public C0508j(PathMeasure pathMeasure) {
        this.f7277a = pathMeasure;
    }

    public final void a(float f4, float f5, C0507i c0507i) {
        if (c0507i == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f7277a.getSegment(f4, f5, c0507i.f7273a, true);
    }
}
