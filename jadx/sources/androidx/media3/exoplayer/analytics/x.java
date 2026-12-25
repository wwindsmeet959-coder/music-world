package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6459f;

    public /* synthetic */ x(Object obj, int i4, int i5) {
        this.f6459f = obj;
        this.f6457d = i4;
        this.f6458e = i5;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onSurfaceSizeChanged((AnalyticsListener.EventTime) this.f6459f, this.f6457d, this.f6458e);
    }
}
