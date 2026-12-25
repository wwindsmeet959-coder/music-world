package androidx.media3.exoplayer.analytics;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ListenerSet.Event, ListenerSet.IterationFinishedEvent, DefaultTrackSelector.TrackInfo.Factory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6380f;

    public /* synthetic */ a(Object obj, Object obj2, int i4) {
        this.f6378d = i4;
        this.f6379e = obj;
        this.f6380f = obj2;
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i4, TrackGroup trackGroup, int[] iArr) {
        switch (this.f6378d) {
            case 11:
                return DefaultTrackSelector.lambda$selectVideoTrack$1((DefaultTrackSelector.Parameters) this.f6379e, (int[]) this.f6380f, i4, trackGroup, iArr);
            default:
                return DefaultTrackSelector.lambda$selectTextTrack$3((DefaultTrackSelector.Parameters) this.f6379e, (String) this.f6380f, i4, trackGroup, iArr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6378d) {
            case 0:
                analyticsListener.onPlaybackParametersChanged((AnalyticsListener.EventTime) this.f6379e, (PlaybackParameters) this.f6380f);
                break;
            case 1:
                analyticsListener.onAvailableCommandsChanged((AnalyticsListener.EventTime) this.f6379e, (Player.Commands) this.f6380f);
                break;
            case 2:
            default:
                analyticsListener.onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.f6379e, (TrackSelectionParameters) this.f6380f);
                break;
            case 3:
                analyticsListener.onAudioAttributesChanged((AnalyticsListener.EventTime) this.f6379e, (AudioAttributes) this.f6380f);
                break;
            case 4:
                analyticsListener.onMetadata((AnalyticsListener.EventTime) this.f6379e, (Metadata) this.f6380f);
                break;
            case 5:
                analyticsListener.onTracksChanged((AnalyticsListener.EventTime) this.f6379e, (Tracks) this.f6380f);
                break;
            case 6:
                analyticsListener.onCues((AnalyticsListener.EventTime) this.f6379e, (List<Cue>) this.f6380f);
                break;
            case 7:
                analyticsListener.onDeviceInfoChanged((AnalyticsListener.EventTime) this.f6379e, (DeviceInfo) this.f6380f);
                break;
            case 8:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$59((AnalyticsListener.EventTime) this.f6379e, (VideoSize) this.f6380f, analyticsListener);
                break;
            case 9:
                analyticsListener.onCues((AnalyticsListener.EventTime) this.f6379e, (CueGroup) this.f6380f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.f6379e).lambda$setPlayer$1((Player) this.f6380f, (AnalyticsListener) obj, flagSet);
    }
}
