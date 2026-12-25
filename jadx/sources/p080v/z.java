package p080v;

import E1.b;
import J.C0103d;
import J.C0116j0;
import J.W;
import J.X0;
import K2.d;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes.dex */
public final class z implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f11672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11673e;

    public z(int i4) {
        int i5 = (i4 / 30) * 30;
        this.f11672d = C0103d.N(b.h0(Math.max(i5 - 100, 0), i5 + TsExtractor.TS_STREAM_TYPE_HDMV_DTS), W.f1975i);
        this.f11673e = i4;
    }

    @Override // J.X0
    public final Object getValue() {
        return (d) this.f11672d.getValue();
    }
}
