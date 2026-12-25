package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6382e;

    public /* synthetic */ b(AnalyticsListener.EventTime eventTime, int i4) {
        this.f6381d = i4;
        this.f6382e = eventTime;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6381d) {
            case 0:
                ((AnalyticsListener) obj).onPlayerReleased(this.f6382e);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmKeysRemoved(this.f6382e);
                break;
            case 2:
                ((AnalyticsListener) obj).onDrmKeysRestored(this.f6382e);
                break;
            case 3:
                ((AnalyticsListener) obj).onSeekStarted(this.f6382e);
                break;
            case 4:
                ((AnalyticsListener) obj).onDrmKeysLoaded(this.f6382e);
                break;
            default:
                ((AnalyticsListener) obj).onDrmSessionReleased(this.f6382e);
                break;
        }
    }
}
