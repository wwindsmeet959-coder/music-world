package F0;

import android.text.SegmentFinder;

/* JADX INFO: loaded from: classes.dex */
public final class a extends SegmentFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f996a;

    public a(e eVar) {
        this.f996a = eVar;
    }

    public final int nextEndBoundary(int i4) {
        return this.f996a.p(i4);
    }

    public final int nextStartBoundary(int i4) {
        return this.f996a.D(i4);
    }

    public final int previousEndBoundary(int i4) {
        return this.f996a.F(i4);
    }

    public final int previousStartBoundary(int i4) {
        return this.f996a.n(i4);
    }
}
