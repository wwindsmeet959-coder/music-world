package androidx.media3.exoplayer.analytics;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlaybackException f6432f;

    public /* synthetic */ p(AnalyticsListener.EventTime eventTime, PlaybackException playbackException, int i4) {
        this.f6430d = i4;
        this.f6431e = eventTime;
        this.f6432f = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6430d) {
            case 0:
                analyticsListener.onPlayerErrorChanged(this.f6431e, this.f6432f);
                break;
            default:
                analyticsListener.onPlayerError(this.f6431e, this.f6432f);
                break;
        }
    }
}
