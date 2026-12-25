package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f6397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f6398g;

    public /* synthetic */ g(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i4) {
        this.f6395d = i4;
        this.f6396e = eventTime;
        this.f6397f = loadEventInfo;
        this.f6398g = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6395d) {
            case 0:
                analyticsListener.onLoadStarted(this.f6396e, this.f6397f, this.f6398g);
                break;
            case 1:
                analyticsListener.onLoadCanceled(this.f6396e, this.f6397f, this.f6398g);
                break;
            default:
                analyticsListener.onLoadCompleted(this.f6396e, this.f6397f, this.f6398g);
                break;
        }
    }
}
