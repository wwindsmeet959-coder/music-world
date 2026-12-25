package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioSink.AudioTrackConfig f6446f;

    public /* synthetic */ t(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig, int i4) {
        this.f6444d = i4;
        this.f6445e = eventTime;
        this.f6446f = audioTrackConfig;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6444d) {
            case 0:
                analyticsListener.onAudioTrackInitialized(this.f6445e, this.f6446f);
                break;
            default:
                analyticsListener.onAudioTrackReleased(this.f6445e, this.f6446f);
                break;
        }
    }
}
