package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Exception f6411f;

    public /* synthetic */ k(AnalyticsListener.EventTime eventTime, Exception exc, int i4) {
        this.f6409d = i4;
        this.f6410e = eventTime;
        this.f6411f = exc;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6409d) {
            case 0:
                analyticsListener.onVideoCodecError(this.f6410e, this.f6411f);
                break;
            case 1:
                analyticsListener.onDrmSessionManagerError(this.f6410e, this.f6411f);
                break;
            case 2:
                analyticsListener.onAudioCodecError(this.f6410e, this.f6411f);
                break;
            default:
                analyticsListener.onAudioSinkError(this.f6410e, this.f6411f);
                break;
        }
    }
}
