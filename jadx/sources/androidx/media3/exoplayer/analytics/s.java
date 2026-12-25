package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6443g;

    public /* synthetic */ s(Object obj, Object obj2, Object obj3, int i4) {
        this.f6440d = i4;
        this.f6441e = obj;
        this.f6442f = obj2;
        this.f6443g = obj3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f6441e).lambda$upstreamDiscarded$4((MediaSource.MediaPeriodId) this.f6442f, (MediaLoadData) this.f6443g, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6440d) {
            case 0:
                analyticsListener.onVideoInputFormatChanged((AnalyticsListener.EventTime) this.f6441e, (Format) this.f6442f, (DecoderReuseEvaluation) this.f6443g);
                break;
            default:
                analyticsListener.onAudioInputFormatChanged((AnalyticsListener.EventTime) this.f6441e, (Format) this.f6442f, (DecoderReuseEvaluation) this.f6443g);
                break;
        }
    }
}
