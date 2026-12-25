package androidx.media3.common;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f6293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6294f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(SimpleBasePlayer.State state, Object obj, int i4) {
        this.f6292d = i4;
        this.f6293e = state;
        this.f6294f = obj;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6292d) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoTextureView$20(this.f6293e, (Size) this.f6294f);
            case 1:
                return SimpleBasePlayer.lambda$setPlaylistMetadata$15(this.f6293e, (MediaMetadata) this.f6294f);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurfaceHolder$18(this.f6293e, (SurfaceHolder) this.f6294f);
            case 3:
                return SimpleBasePlayer.lambda$setVideoSurfaceView$19(this.f6293e, (SurfaceView) this.f6294f);
            case 4:
                return SimpleBasePlayer.lambda$setAudioAttributes$30(this.f6293e, (AudioAttributes) this.f6294f);
            case 5:
                return ((SimpleBasePlayer) this.f6294f).lambda$stop$12(this.f6293e);
            case 6:
                return SimpleBasePlayer.lambda$setPlaybackParameters$11(this.f6293e, (PlaybackParameters) this.f6294f);
            default:
                return SimpleBasePlayer.lambda$setTrackSelectionParameters$14(this.f6293e, (TrackSelectionParameters) this.f6294f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ h(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state) {
        this.f6292d = 5;
        this.f6294f = simpleBasePlayer;
        this.f6293e = state;
    }
}
