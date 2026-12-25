package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f6412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f6413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IOException f6414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f6415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6416h;

    public /* synthetic */ l(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z3) {
        this.f6416h = obj;
        this.f6412d = loadEventInfo;
        this.f6413e = mediaLoadData;
        this.f6414f = iOException;
        this.f6415g = z3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        MediaLoadData mediaLoadData = this.f6413e;
        IOException iOException = this.f6414f;
        ((MediaSourceEventListener.EventDispatcher) this.f6416h).lambda$loadError$3(this.f6412d, mediaLoadData, iOException, this.f6415g, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadError((AnalyticsListener.EventTime) this.f6416h, this.f6412d, this.f6413e, this.f6414f, this.f6415g);
    }
}
