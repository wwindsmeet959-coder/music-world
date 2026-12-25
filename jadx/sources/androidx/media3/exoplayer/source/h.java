package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f6590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f6591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f6592g;

    public /* synthetic */ h(MediaSourceEventListener.EventDispatcher eventDispatcher, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i4) {
        this.f6589d = i4;
        this.f6590e = eventDispatcher;
        this.f6591f = loadEventInfo;
        this.f6592g = mediaLoadData;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        MediaSourceEventListener mediaSourceEventListener = (MediaSourceEventListener) obj;
        switch (this.f6589d) {
            case 0:
                this.f6590e.lambda$loadStarted$0(this.f6591f, this.f6592g, mediaSourceEventListener);
                break;
            case 1:
                this.f6590e.lambda$loadCompleted$1(this.f6591f, this.f6592g, mediaSourceEventListener);
                break;
            default:
                this.f6590e.lambda$loadCanceled$2(this.f6591f, this.f6592g, mediaSourceEventListener);
                break;
        }
    }
}
