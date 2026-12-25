package androidx.media3.exoplayer;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements ListenerSet.Event, MediaPeriodHolder.Factory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6543e;

    public /* synthetic */ n(int i4, Object obj) {
        this.f6542d = i4;
        this.f6543e = obj;
    }

    @Override // androidx.media3.exoplayer.MediaPeriodHolder.Factory
    public MediaPeriodHolder create(MediaPeriodInfo mediaPeriodInfo, long j4) {
        return ((ExoPlayerImplInternal) this.f6543e).createMediaPeriodHolder(mediaPeriodInfo, j4);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f6542d) {
            case 0:
                ((Player.Listener) obj).onMediaMetadataChanged((MediaMetadata) this.f6543e);
                break;
            case 1:
                ((Player.Listener) obj).onAudioAttributesChanged((AudioAttributes) this.f6543e);
                break;
            case 2:
                ((Player.Listener) obj).onTrackSelectionParametersChanged((TrackSelectionParameters) this.f6543e);
                break;
            case 3:
                ((Player.Listener) obj).onCues((CueGroup) this.f6543e);
                break;
            case 4:
                ((ExoPlayerImpl.ComponentListener) this.f6543e).lambda$onMetadata$4((Player.Listener) obj);
                break;
            case 5:
                ((Player.Listener) obj).onMetadata((Metadata) this.f6543e);
                break;
            case 6:
                ((Player.Listener) obj).onCues((List<Cue>) this.f6543e);
                break;
            case 7:
                ((Player.Listener) obj).onVideoSizeChanged((VideoSize) this.f6543e);
                break;
            default:
                ((Player.Listener) obj).onDeviceInfoChanged((DeviceInfo) this.f6543e);
                break;
        }
    }
}
