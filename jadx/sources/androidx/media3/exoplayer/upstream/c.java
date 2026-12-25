package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements NetworkTypeObserver.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6631b;

    public /* synthetic */ c(int i4, Object obj) {
        this.f6630a = i4;
        this.f6631b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.upstream.DefaultBandwidthMeter.a(androidx.media3.exoplayer.upstream.DefaultBandwidthMeter, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter.a(androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter, int):void */
    @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
    public final void onNetworkTypeChanged(int i4) {
        switch (this.f6630a) {
            case 0:
                ((DefaultBandwidthMeter) this.f6631b).onNetworkTypeChanged(i4);
                break;
            default:
                ((ExperimentalBandwidthMeter) this.f6631b).onNetworkTypeChanged(i4);
                break;
        }
    }
}
