package E0;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* JADX INFO: renamed from: E0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0055b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0055b f782a = new C0055b();

    /* JADX WARN: Type inference failed for: r0v2, types: [E0.a] */
    public final int[] a(A a3, RectF rectF, int i4, final D2.e eVar) {
        SegmentFinder segmentFinderM;
        if (i4 == 1) {
            segmentFinderM = F0.b.f997a.a(new A.A(a3.f767f.getText(), a3.j(), 2));
        } else {
            A.t.t();
            segmentFinderM = A.t.m(A.t.l(a3.f767f.getText(), a3.f762a));
        }
        return a3.f767f.getRangeForRect(rectF, segmentFinderM, new Layout.TextInclusionStrategy() { // from class: E0.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) eVar.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }
}
