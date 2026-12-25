package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6394f;

    public /* synthetic */ f(AnalyticsListener.EventTime eventTime, String str, int i4) {
        this.f6392d = i4;
        this.f6393e = eventTime;
        this.f6394f = str;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6392d) {
            case 0:
                analyticsListener.onAudioDecoderReleased(this.f6393e, this.f6394f);
                break;
            default:
                analyticsListener.onVideoDecoderReleased(this.f6393e, this.f6394f);
                break;
        }
    }
}
