package androidx.media3.common;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.util.UnstableApi;
import com.google.common.util.concurrent.A;
import com.google.common.util.concurrent.w;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ForwardingSimpleBasePlayer extends SimpleBasePlayer {
    private ForwardingPositionSupplier currentPositionSupplier;
    private Metadata lastTimedMetadata;
    private int pendingDiscontinuityReason;
    private boolean pendingFirstFrameRendered;
    private long pendingPositionDiscontinuityNewPositionMs;
    private int playWhenReadyChangeReason;
    private final Player player;

    public static final class ForwardingPositionSupplier {
        private final Player player;
        private long positionsMs = C.TIME_UNSET;
        private long contentPositionMs = C.TIME_UNSET;

        public ForwardingPositionSupplier(Player player) {
            this.player = player;
        }

        public long getBufferedPositionMs() {
            long j4 = this.positionsMs;
            return j4 == C.TIME_UNSET ? this.player.getBufferedPosition() : j4;
        }

        public long getContentBufferedPositionMs() {
            long j4 = this.contentPositionMs;
            return j4 == C.TIME_UNSET ? this.player.getContentBufferedPosition() : j4;
        }

        public long getContentPositionMs() {
            long j4 = this.contentPositionMs;
            return j4 == C.TIME_UNSET ? this.player.getContentPosition() : j4;
        }

        public long getCurrentPositionMs() {
            long j4 = this.positionsMs;
            return j4 == C.TIME_UNSET ? this.player.getCurrentPosition() : j4;
        }

        public long getTotalBufferedDurationMs() {
            if (this.positionsMs == C.TIME_UNSET) {
                return this.player.getTotalBufferedDuration();
            }
            return 0L;
        }

        public void setConstant(long j4, long j5) {
            this.positionsMs = j4;
            this.contentPositionMs = j5;
        }
    }

    public ForwardingSimpleBasePlayer(final Player player) {
        super(player.getApplicationLooper());
        this.player = player;
        this.lastTimedMetadata = new Metadata(C.TIME_UNSET, new Metadata.Entry[0]);
        this.playWhenReadyChangeReason = 1;
        this.pendingDiscontinuityReason = 5;
        this.currentPositionSupplier = new ForwardingPositionSupplier(player);
        player.addListener(new Player.Listener() { // from class: androidx.media3.common.ForwardingSimpleBasePlayer.1
            @Override // androidx.media3.common.Player.Listener
            public void onEvents(Player player2, Player.Events events) {
                ForwardingSimpleBasePlayer.this.invalidateState();
            }

            @Override // androidx.media3.common.Player.Listener
            public void onMetadata(Metadata metadata) {
                ForwardingSimpleBasePlayer.this.lastTimedMetadata = metadata;
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlayWhenReadyChanged(boolean z3, int i4) {
                ForwardingSimpleBasePlayer.this.playWhenReadyChangeReason = i4;
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i4) {
                ForwardingSimpleBasePlayer.this.pendingDiscontinuityReason = i4;
                ForwardingSimpleBasePlayer.this.pendingPositionDiscontinuityNewPositionMs = positionInfo2.positionMs;
                ForwardingSimpleBasePlayer.this.currentPositionSupplier.setConstant(positionInfo.positionMs, positionInfo.contentPositionMs);
                ForwardingSimpleBasePlayer.this.currentPositionSupplier = new ForwardingPositionSupplier(player);
            }

            @Override // androidx.media3.common.Player.Listener
            public void onRenderedFirstFrame() {
                ForwardingSimpleBasePlayer.this.pendingFirstFrameRendered = true;
            }
        });
    }

    public final Player getPlayer() {
        return this.player;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public SimpleBasePlayer.State getState() {
        SimpleBasePlayer.State.Builder builder = new SimpleBasePlayer.State.Builder();
        final ForwardingPositionSupplier forwardingPositionSupplier = this.currentPositionSupplier;
        if (this.player.isCommandAvailable(16)) {
            Objects.requireNonNull(forwardingPositionSupplier);
            final int i4 = 0;
            builder.setAdBufferedPositionMs(new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.b
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    switch (i4) {
                        case 0:
                            return forwardingPositionSupplier.getBufferedPositionMs();
                        case 1:
                            return forwardingPositionSupplier.getCurrentPositionMs();
                        case 2:
                            return forwardingPositionSupplier.getContentBufferedPositionMs();
                        case 3:
                            return forwardingPositionSupplier.getContentPositionMs();
                        default:
                            return forwardingPositionSupplier.getTotalBufferedDurationMs();
                    }
                }
            });
            final int i5 = 1;
            builder.setAdPositionMs(new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.b
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    switch (i5) {
                        case 0:
                            return forwardingPositionSupplier.getBufferedPositionMs();
                        case 1:
                            return forwardingPositionSupplier.getCurrentPositionMs();
                        case 2:
                            return forwardingPositionSupplier.getContentBufferedPositionMs();
                        case 3:
                            return forwardingPositionSupplier.getContentPositionMs();
                        default:
                            return forwardingPositionSupplier.getTotalBufferedDurationMs();
                    }
                }
            });
        }
        if (this.player.isCommandAvailable(21)) {
            builder.setAudioAttributes(this.player.getAudioAttributes());
        }
        builder.setAvailableCommands(this.player.getAvailableCommands());
        if (this.player.isCommandAvailable(16)) {
            Objects.requireNonNull(forwardingPositionSupplier);
            final int i6 = 2;
            builder.setContentBufferedPositionMs(new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.b
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    switch (i6) {
                        case 0:
                            return forwardingPositionSupplier.getBufferedPositionMs();
                        case 1:
                            return forwardingPositionSupplier.getCurrentPositionMs();
                        case 2:
                            return forwardingPositionSupplier.getContentBufferedPositionMs();
                        case 3:
                            return forwardingPositionSupplier.getContentPositionMs();
                        default:
                            return forwardingPositionSupplier.getTotalBufferedDurationMs();
                    }
                }
            });
            final int i7 = 3;
            builder.setContentPositionMs(new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.b
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    switch (i7) {
                        case 0:
                            return forwardingPositionSupplier.getBufferedPositionMs();
                        case 1:
                            return forwardingPositionSupplier.getCurrentPositionMs();
                        case 2:
                            return forwardingPositionSupplier.getContentBufferedPositionMs();
                        case 3:
                            return forwardingPositionSupplier.getContentPositionMs();
                        default:
                            return forwardingPositionSupplier.getTotalBufferedDurationMs();
                    }
                }
            });
            if (this.player.isCommandAvailable(17)) {
                builder.setCurrentAd(this.player.getCurrentAdGroupIndex(), this.player.getCurrentAdIndexInAdGroup());
            }
        }
        if (this.player.isCommandAvailable(28)) {
            builder.setCurrentCues(this.player.getCurrentCues());
        }
        if (this.player.isCommandAvailable(17)) {
            builder.setCurrentMediaItemIndex(this.player.getCurrentMediaItemIndex());
        }
        builder.setDeviceInfo(this.player.getDeviceInfo());
        if (this.player.isCommandAvailable(23)) {
            builder.setDeviceVolume(this.player.getDeviceVolume());
            builder.setIsDeviceMuted(this.player.isDeviceMuted());
        }
        builder.setIsLoading(this.player.isLoading());
        builder.setMaxSeekToPreviousPositionMs(this.player.getMaxSeekToPreviousPosition());
        if (this.pendingFirstFrameRendered) {
            builder.setNewlyRenderedFirstFrame(true);
            this.pendingFirstFrameRendered = false;
        }
        builder.setPlaybackParameters(this.player.getPlaybackParameters());
        builder.setPlaybackState(this.player.getPlaybackState());
        builder.setPlaybackSuppressionReason(this.player.getPlaybackSuppressionReason());
        builder.setPlayerError(this.player.getPlayerError());
        if (this.player.isCommandAvailable(17)) {
            builder.setPlaylist(this.player.getCurrentTimeline(), this.player.isCommandAvailable(30) ? this.player.getCurrentTracks() : Tracks.EMPTY, this.player.isCommandAvailable(18) ? this.player.getMediaMetadata() : null);
        }
        if (this.player.isCommandAvailable(18)) {
            builder.setPlaylistMetadata(this.player.getPlaylistMetadata());
        }
        builder.setPlayWhenReady(this.player.getPlayWhenReady(), this.playWhenReadyChangeReason);
        long j4 = this.pendingPositionDiscontinuityNewPositionMs;
        if (j4 != C.TIME_UNSET) {
            builder.setPositionDiscontinuity(this.pendingDiscontinuityReason, j4);
            this.pendingPositionDiscontinuityNewPositionMs = C.TIME_UNSET;
        }
        builder.setRepeatMode(this.player.getRepeatMode());
        builder.setSeekBackIncrementMs(this.player.getSeekBackIncrement());
        builder.setSeekForwardIncrementMs(this.player.getSeekForwardIncrement());
        builder.setShuffleModeEnabled(this.player.getShuffleModeEnabled());
        builder.setSurfaceSize(this.player.getSurfaceSize());
        builder.setTimedMetadata(this.lastTimedMetadata);
        if (this.player.isCommandAvailable(16)) {
            Objects.requireNonNull(forwardingPositionSupplier);
            final int i8 = 4;
            builder.setTotalBufferedDurationMs(new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.b
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    switch (i8) {
                        case 0:
                            return forwardingPositionSupplier.getBufferedPositionMs();
                        case 1:
                            return forwardingPositionSupplier.getCurrentPositionMs();
                        case 2:
                            return forwardingPositionSupplier.getContentBufferedPositionMs();
                        case 3:
                            return forwardingPositionSupplier.getContentPositionMs();
                        default:
                            return forwardingPositionSupplier.getTotalBufferedDurationMs();
                    }
                }
            });
        }
        builder.setTrackSelectionParameters(this.player.getTrackSelectionParameters());
        builder.setVideoSize(this.player.getVideoSize());
        if (this.player.isCommandAvailable(22)) {
            builder.setVolume(this.player.getVolume());
        }
        return builder.build();
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleAddMediaItems(int i4, List<MediaItem> list) {
        if (list.size() == 1) {
            this.player.addMediaItem(i4, list.get(0));
        } else {
            this.player.addMediaItems(i4, list);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleClearVideoOutput(Object obj) {
        if (obj instanceof SurfaceView) {
            this.player.clearVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.player.clearVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.player.clearVideoSurfaceHolder((SurfaceHolder) obj);
        } else if (obj instanceof Surface) {
            this.player.clearVideoSurface((Surface) obj);
        } else {
            if (obj != null) {
                throw new IllegalStateException();
            }
            this.player.clearVideoSurface();
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleDecreaseDeviceVolume(int i4) {
        if (this.player.isCommandAvailable(34)) {
            this.player.decreaseDeviceVolume(i4);
        } else {
            this.player.decreaseDeviceVolume();
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleIncreaseDeviceVolume(int i4) {
        if (this.player.isCommandAvailable(34)) {
            this.player.increaseDeviceVolume(i4);
        } else {
            this.player.increaseDeviceVolume();
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleMoveMediaItems(int i4, int i5, int i6) {
        if (i5 == i4 + 1) {
            this.player.moveMediaItem(i4, i6);
        } else {
            this.player.moveMediaItems(i4, i5, i6);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handlePrepare() {
        this.player.prepare();
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleRelease() {
        this.player.release();
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleRemoveMediaItems(int i4, int i5) {
        if (i5 == i4 + 1) {
            this.player.removeMediaItem(i4);
        } else {
            this.player.removeMediaItems(i4, i5);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleReplaceMediaItems(int i4, int i5, List<MediaItem> list) {
        if (i5 == i4 + 1 && list.size() == 1) {
            this.player.replaceMediaItem(i4, list.get(0));
        } else {
            this.player.replaceMediaItems(i4, i5, list);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSeek(int i4, long j4, int i5) {
        switch (i5) {
            case 4:
                this.player.seekToDefaultPosition();
                break;
            case 5:
                this.player.seekTo(j4);
                break;
            case 6:
                this.player.seekToPreviousMediaItem();
                break;
            case 7:
                this.player.seekToPrevious();
                break;
            case 8:
                this.player.seekToNextMediaItem();
                break;
            case 9:
                this.player.seekToNext();
                break;
            case 10:
                if (i4 != -1) {
                    this.player.seekTo(i4, j4);
                }
                break;
            case 11:
                this.player.seekBack();
                break;
            case 12:
                this.player.seekForward();
                break;
            default:
                throw new IllegalStateException();
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetAudioAttributes(AudioAttributes audioAttributes, boolean z3) {
        this.player.setAudioAttributes(audioAttributes, z3);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetDeviceMuted(boolean z3, int i4) {
        if (this.player.isCommandAvailable(34)) {
            this.player.setDeviceMuted(z3, i4);
        } else {
            this.player.setDeviceMuted(z3);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetDeviceVolume(int i4, int i5) {
        if (this.player.isCommandAvailable(33)) {
            this.player.setDeviceVolume(i4, i5);
        } else {
            this.player.setDeviceVolume(i4);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetMediaItems(List<MediaItem> list, int i4, long j4) {
        boolean z3 = list.size() == 1 && this.player.isCommandAvailable(31);
        if (i4 == -1) {
            if (z3) {
                this.player.setMediaItem(list.get(0));
            } else {
                this.player.setMediaItems(list);
            }
        } else if (z3) {
            this.player.setMediaItem(list.get(0), j4);
        } else {
            this.player.setMediaItems(list, i4, j4);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetPlayWhenReady(boolean z3) {
        this.player.setPlayWhenReady(z3);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetPlaybackParameters(PlaybackParameters playbackParameters) {
        this.player.setPlaybackParameters(playbackParameters);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetPlaylistMetadata(MediaMetadata mediaMetadata) {
        this.player.setPlaylistMetadata(mediaMetadata);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetRepeatMode(int i4) {
        this.player.setRepeatMode(i4);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetShuffleModeEnabled(boolean z3) {
        this.player.setShuffleModeEnabled(z3);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        this.player.setTrackSelectionParameters(trackSelectionParameters);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetVideoOutput(Object obj) {
        if (obj instanceof SurfaceView) {
            this.player.setVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.player.setVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.player.setVideoSurfaceHolder((SurfaceHolder) obj);
        } else {
            if (!(obj instanceof Surface)) {
                throw new IllegalStateException();
            }
            this.player.setVideoSurface((Surface) obj);
        }
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleSetVolume(float f4) {
        this.player.setVolume(f4);
        return w.f7380e;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public A handleStop() {
        this.player.stop();
        return w.f7380e;
    }
}
