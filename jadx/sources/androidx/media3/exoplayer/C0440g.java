package androidx.media3.exoplayer;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0440g implements Y1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsCollector f6522e;

    public /* synthetic */ C0440g(AnalyticsCollector analyticsCollector, int i4) {
        this.f6521d = i4;
        this.f6522e = analyticsCollector;
    }

    @Override // Y1.d
    public final Object apply(Object obj) {
        switch (this.f6521d) {
            case 0:
                return ExoPlayer.Builder.lambda$setAnalyticsCollector$21(this.f6522e, (Clock) obj);
            default:
                return ExoPlayer.Builder.lambda$new$13(this.f6522e, (Clock) obj);
        }
    }
}
