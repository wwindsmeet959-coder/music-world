package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f6385f;

    public /* synthetic */ c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, int i4) {
        this.f6383d = i4;
        this.f6384e = eventTime;
        this.f6385f = decoderCounters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6383d) {
            case 0:
                analyticsListener.onAudioEnabled(this.f6384e, this.f6385f);
                break;
            case 1:
                analyticsListener.onAudioDisabled(this.f6384e, this.f6385f);
                break;
            case 2:
                analyticsListener.onVideoDisabled(this.f6384e, this.f6385f);
                break;
            default:
                analyticsListener.onVideoEnabled(this.f6384e, this.f6385f);
                break;
        }
    }
}
