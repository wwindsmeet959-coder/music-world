package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.MediaBrowserCompat;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class MediaControllerImplLegacy implements MediaController.MediaControllerImpl {
    private static final long AGGREGATES_CALLBACKS_WITHIN_TIMEOUT_MS = 500;
    private static final String TAG = "MCImplLegacy";
    private final androidx.media3.common.util.BitmapLoader bitmapLoader;
    private MediaBrowserCompat browserCompat;
    private final Z1.Y commandButtonsForMediaItems;
    private boolean connected;
    private final Bundle connectionHints;
    final Context context;
    private MediaControllerCompat controllerCompat;
    private final ControllerCompatCallback controllerCompatCallback;
    private final MediaController instance;
    private final ListenerSet<Player.Listener> listeners;
    private boolean released;
    private final SessionToken token;
    private LegacyPlayerInfo legacyPlayerInfo = new LegacyPlayerInfo();
    private LegacyPlayerInfo pendingLegacyPlayerInfo = new LegacyPlayerInfo();
    private ControllerInfo controllerInfo = new ControllerInfo();
    private long currentPositionMs = androidx.media3.common.C.TIME_UNSET;
    private long lastSetPlayWhenReadyCalledTimeMs = androidx.media3.common.C.TIME_UNSET;

    public class ConnectionCallback extends MediaBrowserCompat.ConnectionCallback {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ConnectionCallback() {
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.ConnectionCallback
        public void onConnected() {
            MediaBrowserCompat browserCompat = MediaControllerImplLegacy.this.getBrowserCompat();
            if (browserCompat != null) {
                MediaControllerImplLegacy.this.connectToSession(browserCompat.getSessionToken());
            }
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.ConnectionCallback
        public void onConnectionFailed() {
            MediaControllerImplLegacy.this.getInstance().release();
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.ConnectionCallback
        public void onConnectionSuspended() {
            MediaControllerImplLegacy.this.getInstance().release();
        }
    }

    public final class ControllerCompatCallback extends MediaControllerCompat.Callback {
        private static final int MSG_HANDLE_PENDING_UPDATES = 1;
        private final Handler pendingChangesHandler;

        public ControllerCompatCallback(Looper looper) {
            this.pendingChangesHandler = new Handler(looper, new V(1, this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$new$0(Message message) {
            if (message.what == 1) {
                MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
                mediaControllerImplLegacy.handleNewLegacyParameters(false, mediaControllerImplLegacy.pendingLegacyPlayerInfo);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCaptioningEnabledChanged$3(boolean z3, MediaController.Listener listener) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z3);
            MediaControllerImplLegacy.ignoreFuture(listener.onCustomCommand(MediaControllerImplLegacy.this.getInstance(), new SessionCommand("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY), bundle));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onExtrasChanged$2(Bundle bundle, MediaController.Listener listener) {
            listener.onExtrasChanged(MediaControllerImplLegacy.this.getInstance(), bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSessionEvent$1(String str, Bundle bundle, MediaController.Listener listener) {
            MediaController mediaControllerImplLegacy = MediaControllerImplLegacy.this.getInstance();
            Bundle bundle2 = Bundle.EMPTY;
            SessionCommand sessionCommand = new SessionCommand(str, bundle2);
            if (bundle == null) {
                bundle = bundle2;
            }
            MediaControllerImplLegacy.ignoreFuture(listener.onCustomCommand(mediaControllerImplLegacy, sessionCommand, bundle));
        }

        private void startWaitingForPendingChanges() {
            if (this.pendingChangesHandler.hasMessages(1)) {
                return;
            }
            this.pendingChangesHandler.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onAudioInfoChanged(MediaControllerCompat.PlaybackInfo playbackInfo) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithPlaybackInfoCompat(playbackInfo);
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onCaptioningEnabledChanged(boolean z3) {
            MediaControllerImplLegacy.this.getInstance().notifyControllerListener(new C0448c0(0, this, z3));
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.controllerInfo = new ControllerInfo(mediaControllerImplLegacy.controllerInfo.playerInfo, MediaControllerImplLegacy.this.controllerInfo.availableSessionCommands, MediaControllerImplLegacy.this.controllerInfo.availablePlayerCommands, MediaControllerImplLegacy.this.controllerInfo.mediaButtonPreferences, bundle, null);
            MediaControllerImplLegacy.this.getInstance().notifyControllerListener(new C0459i(this, bundle, 11));
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithMediaMetadataCompat(mediaMetadataCompat);
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithPlaybackStateCompat(MediaControllerImplLegacy.convertToSafePlaybackStateCompat(playbackStateCompat));
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithQueue(MediaControllerImplLegacy.convertToNonNullQueueItemList(list));
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithQueueTitle(charSequence);
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onRepeatModeChanged(int i4) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithRepeatMode(i4);
            startWaitingForPendingChanges();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onSessionDestroyed() {
            MediaControllerImplLegacy.this.getInstance().release();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            if (str == null) {
                return;
            }
            MediaControllerImplLegacy.this.getInstance().notifyControllerListener(new C0457h(this, str, bundle, 5));
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onSessionReady() {
            if (!MediaControllerImplLegacy.this.connected) {
                MediaControllerImplLegacy.this.onConnected();
                return;
            }
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithExtraBinderGetters(MediaControllerImplLegacy.convertToSafePlaybackStateCompat(MediaControllerImplLegacy.this.controllerCompat.getPlaybackState()), MediaControllerImplLegacy.this.controllerCompat.getRepeatMode(), MediaControllerImplLegacy.this.controllerCompat.getShuffleMode());
            onCaptioningEnabledChanged(MediaControllerImplLegacy.this.controllerCompat.isCaptioningEnabled());
            this.pendingChangesHandler.removeMessages(1);
            MediaControllerImplLegacy mediaControllerImplLegacy2 = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy2.handleNewLegacyParameters(false, mediaControllerImplLegacy2.pendingLegacyPlayerInfo);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback
        public void onShuffleModeChanged(int i4) {
            MediaControllerImplLegacy mediaControllerImplLegacy = MediaControllerImplLegacy.this;
            mediaControllerImplLegacy.pendingLegacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo.copyWithShuffleMode(i4);
            startWaitingForPendingChanges();
        }

        public void release() {
            this.pendingChangesHandler.removeCallbacksAndMessages(null);
        }
    }

    public MediaControllerImplLegacy(Context context, MediaController mediaController, SessionToken sessionToken, Bundle bundle, Looper looper, androidx.media3.common.util.BitmapLoader bitmapLoader) {
        this.listeners = new ListenerSet<>(looper, Clock.DEFAULT, new Z(this));
        this.context = context;
        this.instance = mediaController;
        this.controllerCompatCallback = new ControllerCompatCallback(looper);
        this.token = sessionToken;
        this.connectionHints = bundle;
        this.bitmapLoader = bitmapLoader;
        Z1.W w3 = Z1.Y.f5444e;
        this.commandButtonsForMediaItems = Z1.z0.f5540h;
    }

    private void addQueueItems(List<MediaItem> list, int i4) {
        ArrayList arrayList = new ArrayList();
        RunnableC0446b0 runnableC0446b0 = new RunnableC0446b0(this, new AtomicInteger(0), list, arrayList, i4);
        for (int i5 = 0; i5 < list.size(); i5++) {
            byte[] bArr = list.get(i5).mediaMetadata.artworkData;
            if (bArr == null) {
                arrayList.add(null);
                runnableC0446b0.run();
            } else {
                com.google.common.util.concurrent.A aDecodeBitmap = this.bitmapLoader.decodeBitmap(bArr);
                arrayList.add(aDecodeBitmap);
                Handler handler = getInstance().applicationHandler;
                Objects.requireNonNull(handler);
                aDecodeBitmap.addListener(runnableC0446b0, new androidx.media3.exoplayer.audio.l(handler));
            }
        }
    }

    private static ControllerInfo buildNewControllerInfo(boolean z3, LegacyPlayerInfo legacyPlayerInfo, ControllerInfo controllerInfo, LegacyPlayerInfo legacyPlayerInfo2, String str, long j4, boolean z4, int i4, long j5, String str2, Context context) {
        int iFindQueueItemIndex;
        MediaMetadata mediaMetadataConvertToMediaMetadata;
        MediaMetadata mediaMetadata;
        SessionCommands sessionCommandsConvertToSessionCommands;
        Z1.Y yConvertToMediaButtonPreferences;
        int iConvertToPlaybackState;
        List<MediaSessionCompat.QueueItem> list = legacyPlayerInfo.queue;
        List<MediaSessionCompat.QueueItem> list2 = legacyPlayerInfo2.queue;
        boolean z5 = list != list2;
        QueueTimeline queueTimelineCreate = z5 ? QueueTimeline.create(list2) : ((QueueTimeline) controllerInfo.playerInfo.timeline).copy();
        boolean z6 = legacyPlayerInfo.mediaMetadataCompat != legacyPlayerInfo2.mediaMetadataCompat || z3;
        long activeQueueId = getActiveQueueId(legacyPlayerInfo.playbackStateCompat);
        long activeQueueId2 = getActiveQueueId(legacyPlayerInfo2.playbackStateCompat);
        boolean z7 = activeQueueId != activeQueueId2 || z3;
        long jConvertToDurationMs = LegacyConversions.convertToDurationMs(legacyPlayerInfo2.mediaMetadataCompat);
        if (z6 || z7 || z5) {
            iFindQueueItemIndex = findQueueItemIndex(legacyPlayerInfo2.queue, activeQueueId2);
            MediaMetadataCompat mediaMetadataCompat = legacyPlayerInfo2.mediaMetadataCompat;
            boolean z8 = mediaMetadataCompat != null;
            if (z8 && z6) {
                mediaMetadataConvertToMediaMetadata = LegacyConversions.convertToMediaMetadata(mediaMetadataCompat, i4);
            } else if (z8 || !z7) {
                mediaMetadataConvertToMediaMetadata = controllerInfo.playerInfo.mediaMetadata;
            } else {
                mediaMetadataConvertToMediaMetadata = iFindQueueItemIndex == -1 ? MediaMetadata.EMPTY : LegacyConversions.convertToMediaMetadata(legacyPlayerInfo2.queue.get(iFindQueueItemIndex).getDescription(), i4);
            }
            if (iFindQueueItemIndex == -1 && z6) {
                if (z8) {
                    Log.w(TAG, "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    queueTimelineCreate = queueTimelineCreate.copyWithFakeMediaItem(LegacyConversions.convertToMediaItem(legacyPlayerInfo2.mediaMetadataCompat, i4), jConvertToDurationMs);
                    iFindQueueItemIndex = queueTimelineCreate.getWindowCount() - 1;
                } else {
                    queueTimelineCreate = queueTimelineCreate.copyWithClearedFakeMediaItem();
                    iFindQueueItemIndex = 0;
                }
            } else if (iFindQueueItemIndex != -1) {
                queueTimelineCreate = queueTimelineCreate.copyWithClearedFakeMediaItem();
                if (z8) {
                    queueTimelineCreate = queueTimelineCreate.copyWithNewMediaItem(iFindQueueItemIndex, LegacyConversions.convertToMediaItem(((MediaItem) Assertions.checkNotNull(queueTimelineCreate.getMediaItemAt(iFindQueueItemIndex))).mediaId, legacyPlayerInfo2.mediaMetadataCompat, i4), jConvertToDurationMs);
                }
            } else {
                iFindQueueItemIndex = 0;
            }
            mediaMetadata = mediaMetadataConvertToMediaMetadata;
        } else {
            PlayerInfo playerInfo = controllerInfo.playerInfo;
            iFindQueueItemIndex = playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
            mediaMetadata = playerInfo.mediaMetadata;
        }
        int i5 = iFindQueueItemIndex;
        QueueTimeline queueTimeline = queueTimelineCreate;
        CharSequence charSequence = legacyPlayerInfo.queueTitle;
        CharSequence charSequence2 = legacyPlayerInfo2.queueTitle;
        MediaMetadata mediaMetadataConvertToMediaMetadata2 = charSequence == charSequence2 ? controllerInfo.playerInfo.playlistMetadata : LegacyConversions.convertToMediaMetadata(charSequence2);
        int iConvertToRepeatMode = LegacyConversions.convertToRepeatMode(legacyPlayerInfo2.repeatMode);
        boolean zConvertToShuffleModeEnabled = LegacyConversions.convertToShuffleModeEnabled(legacyPlayerInfo2.shuffleMode);
        PlaybackStateCompat playbackStateCompat = legacyPlayerInfo.playbackStateCompat;
        PlaybackStateCompat playbackStateCompat2 = legacyPlayerInfo2.playbackStateCompat;
        if (playbackStateCompat != playbackStateCompat2) {
            sessionCommandsConvertToSessionCommands = LegacyConversions.convertToSessionCommands(playbackStateCompat2, z4);
            yConvertToMediaButtonPreferences = LegacyConversions.convertToMediaButtonPreferences(legacyPlayerInfo2.playbackStateCompat);
        } else {
            sessionCommandsConvertToSessionCommands = controllerInfo.availableSessionCommands;
            yConvertToMediaButtonPreferences = controllerInfo.mediaButtonPreferences;
        }
        SessionCommands sessionCommands = sessionCommandsConvertToSessionCommands;
        Z1.Y y3 = yConvertToMediaButtonPreferences;
        MediaControllerCompat.PlaybackInfo playbackInfo = legacyPlayerInfo2.playbackInfoCompat;
        Player.Commands commandsConvertToPlayerCommands = LegacyConversions.convertToPlayerCommands(legacyPlayerInfo2.playbackStateCompat, playbackInfo != null ? playbackInfo.getVolumeControl() : 0, j4, z4);
        PlaybackException playbackExceptionConvertToPlaybackException = LegacyConversions.convertToPlaybackException(legacyPlayerInfo2.playbackStateCompat);
        SessionError sessionErrorConvertToSessionError = LegacyConversions.convertToSessionError(legacyPlayerInfo2.playbackStateCompat, context);
        long jConvertToCurrentPositionMs = LegacyConversions.convertToCurrentPositionMs(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j5);
        long jConvertToBufferedPositionMs = LegacyConversions.convertToBufferedPositionMs(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j5);
        int iConvertToBufferedPercentage = LegacyConversions.convertToBufferedPercentage(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j5);
        long jConvertToTotalBufferedDurationMs = LegacyConversions.convertToTotalBufferedDurationMs(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j5);
        boolean zConvertToIsPlayingAd = LegacyConversions.convertToIsPlayingAd(legacyPlayerInfo2.mediaMetadataCompat);
        PlaybackParameters playbackParametersConvertToPlaybackParameters = LegacyConversions.convertToPlaybackParameters(legacyPlayerInfo2.playbackStateCompat);
        AudioAttributes audioAttributesConvertToAudioAttributes = LegacyConversions.convertToAudioAttributes(legacyPlayerInfo2.playbackInfoCompat);
        boolean zConvertToPlayWhenReady = LegacyConversions.convertToPlayWhenReady(legacyPlayerInfo2.playbackStateCompat);
        try {
            iConvertToPlaybackState = LegacyConversions.convertToPlaybackState(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j5);
        } catch (LegacyConversions.ConversionException unused) {
            Log.e(TAG, "Received invalid playback state " + legacyPlayerInfo2.playbackStateCompat.getState() + " from package " + str + ". Keeping the previous state.");
            iConvertToPlaybackState = controllerInfo.playerInfo.playbackState;
        }
        int i6 = iConvertToPlaybackState;
        boolean zConvertToIsPlaying = LegacyConversions.convertToIsPlaying(legacyPlayerInfo2.playbackStateCompat);
        DeviceInfo deviceInfoConvertToDeviceInfo = LegacyConversions.convertToDeviceInfo(legacyPlayerInfo2.playbackInfoCompat, str2);
        int iConvertToDeviceVolume = LegacyConversions.convertToDeviceVolume(legacyPlayerInfo2.playbackInfoCompat);
        boolean zConvertToIsDeviceMuted = LegacyConversions.convertToIsDeviceMuted(legacyPlayerInfo2.playbackInfoCompat);
        PlayerInfo playerInfo2 = controllerInfo.playerInfo;
        return createControllerInfo(queueTimeline, mediaMetadata, i5, mediaMetadataConvertToMediaMetadata2, iConvertToRepeatMode, zConvertToShuffleModeEnabled, sessionCommands, commandsConvertToPlayerCommands, y3, legacyPlayerInfo2.sessionExtras, playbackExceptionConvertToPlaybackException, sessionErrorConvertToSessionError, jConvertToDurationMs, jConvertToCurrentPositionMs, jConvertToBufferedPositionMs, iConvertToBufferedPercentage, jConvertToTotalBufferedDurationMs, zConvertToIsPlayingAd, playbackParametersConvertToPlaybackParameters, audioAttributesConvertToAudioAttributes, zConvertToPlayWhenReady, i6, zConvertToIsPlaying, deviceInfoConvertToDeviceInfo, iConvertToDeviceVolume, zConvertToIsDeviceMuted, playerInfo2.seekBackIncrementMs, playerInfo2.seekForwardIncrementMs, playerInfo2.maxSeekToPreviousPositionMs);
    }

    private static int calculateCurrentItemIndexAfterAddItems(int i4, int i5, int i6) {
        return i4 < i5 ? i4 : i4 + i6;
    }

    private static int calculateCurrentItemIndexAfterRemoveItems(int i4, int i5, int i6) {
        int i7 = i6 - i5;
        if (i4 < i5) {
            return i4;
        }
        if (i4 < i6) {
            return -1;
        }
        return i4 - i7;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0015  */
    private static Pair<Integer, Integer> calculateDiscontinuityAndTransitionReason(LegacyPlayerInfo legacyPlayerInfo, ControllerInfo controllerInfo, LegacyPlayerInfo legacyPlayerInfo2, ControllerInfo controllerInfo2, long j4) {
        Integer num;
        boolean zIsEmpty = controllerInfo.playerInfo.timeline.isEmpty();
        boolean zIsEmpty2 = controllerInfo2.playerInfo.timeline.isEmpty();
        Integer num2 = null;
        if (zIsEmpty && zIsEmpty2) {
            num = null;
        } else if (!zIsEmpty || zIsEmpty2) {
            MediaItem mediaItem = (MediaItem) Assertions.checkStateNotNull(controllerInfo.playerInfo.getCurrentMediaItem());
            if (!((QueueTimeline) controllerInfo2.playerInfo.timeline).contains(mediaItem)) {
                num2 = 4;
                num = 3;
            } else if (mediaItem.equals(controllerInfo2.playerInfo.getCurrentMediaItem())) {
                long jConvertToCurrentPositionMs = LegacyConversions.convertToCurrentPositionMs(legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, j4);
                long jConvertToCurrentPositionMs2 = LegacyConversions.convertToCurrentPositionMs(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, j4);
                if (jConvertToCurrentPositionMs2 == 0 && controllerInfo2.playerInfo.repeatMode == 1) {
                    num2 = 0;
                    num = 0;
                } else if (Math.abs(jConvertToCurrentPositionMs - jConvertToCurrentPositionMs2) > 100) {
                    num2 = 5;
                    num = null;
                } else {
                    num = null;
                }
            } else {
                num2 = 0;
                num = 1;
            }
        } else {
            num2 = 0;
            num = 3;
        }
        return Pair.create(num2, num);
    }

    private void connectToService() {
        getInstance().runOnApplicationLooper(new RunnableC0444a0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectToSession(MediaSessionCompat.Token token) {
        getInstance().runOnApplicationLooper(new RunnableC0453f(this, token, 1));
        getInstance().applicationHandler.post(new RunnableC0444a0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<MediaSessionCompat.QueueItem> convertToNonNullQueueItemList(List<MediaSessionCompat.QueueItem> list) {
        return list == null ? Collections.emptyList() : MediaUtils.removeNullElements(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PlaybackStateCompat convertToSafePlaybackStateCompat(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null) {
            return null;
        }
        if (playbackStateCompat.getPlaybackSpeed() > 0.0f) {
            return playbackStateCompat;
        }
        Log.w(TAG, "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        return new PlaybackStateCompat.Builder(playbackStateCompat).setState(playbackStateCompat.getState(), playbackStateCompat.getPosition(), 1.0f, playbackStateCompat.getLastPositionUpdateTime()).build();
    }

    private static ControllerInfo createControllerInfo(QueueTimeline queueTimeline, MediaMetadata mediaMetadata, int i4, MediaMetadata mediaMetadata2, int i5, boolean z3, SessionCommands sessionCommands, Player.Commands commands, Z1.Y y3, Bundle bundle, PlaybackException playbackException, SessionError sessionError, long j4, long j5, long j6, int i6, long j7, boolean z4, PlaybackParameters playbackParameters, AudioAttributes audioAttributes, boolean z5, int i7, boolean z6, DeviceInfo deviceInfo, int i8, boolean z7, long j8, long j9, long j10) {
        SessionPositionInfo sessionPositionInfo = new SessionPositionInfo(createPositionInfo(i4, queueTimeline.getMediaItemAt(i4), j5, z4), z4, SystemClock.elapsedRealtime(), j4, j6, i6, j7, androidx.media3.common.C.TIME_UNSET, j4, j6);
        Player.PositionInfo positionInfo = SessionPositionInfo.DEFAULT_POSITION_INFO;
        return new ControllerInfo(new PlayerInfo(playbackException, 0, sessionPositionInfo, positionInfo, positionInfo, 0, playbackParameters, i5, z3, VideoSize.UNKNOWN, queueTimeline, 0, mediaMetadata2, 1.0f, audioAttributes, CueGroup.EMPTY_TIME_ZERO, deviceInfo, i8, z7, z5, 1, 0, i7, z6, false, mediaMetadata, j8, j9, j10, Tracks.EMPTY, TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT), sessionCommands, commands, y3, bundle, sessionError);
    }

    private static Player.PositionInfo createPositionInfo(int i4, MediaItem mediaItem, long j4, boolean z3) {
        return new Player.PositionInfo(null, i4, mediaItem, null, i4, j4, j4, z3 ? 0 : -1, z3 ? 0 : -1);
    }

    private static SessionPositionInfo createSessionPositionInfo(Player.PositionInfo positionInfo, boolean z3, long j4, long j5, int i4, long j6) {
        return new SessionPositionInfo(positionInfo, z3, SystemClock.elapsedRealtime(), j4, j5, i4, j6, androidx.media3.common.C.TIME_UNSET, j4, j5);
    }

    private static int findQueueItemIndex(List<MediaSessionCompat.QueueItem> list, long j4) {
        if (list != null && j4 != -1) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                if (list.get(i4).getQueueId() == j4) {
                    return i4;
                }
            }
        }
        return -1;
    }

    private static long getActiveQueueId(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null) {
            return -1L;
        }
        return playbackStateCompat.getActiveQueueItemId();
    }

    private static Bundle getOrEmptyBundle(Bundle bundle) {
        return bundle == null ? Bundle.EMPTY : bundle;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.chunk.a.q(android.media.session.MediaController$PlaybackInfo):java.lang.String */
    private static String getRoutingControllerId(MediaControllerCompat mediaControllerCompat) {
        android.media.session.MediaController.PlaybackInfo playbackInfo;
        if (Util.SDK_INT >= 30 && (playbackInfo = ((android.media.session.MediaController) mediaControllerCompat.getMediaController()).getPlaybackInfo()) != null) {
            return playbackInfo.getVolumeControlId();
        }
        return null;
    }

    private void handleBitmapFuturesAllCompletedAndAddQueueItems(List<com.google.common.util.concurrent.A> list, List<MediaItem> list2, int i4) {
        Bitmap bitmap;
        for (int i5 = 0; i5 < list.size(); i5++) {
            com.google.common.util.concurrent.A a3 = list.get(i5);
            if (a3 != null) {
                try {
                    bitmap = (Bitmap) android.support.v4.media.session.b.N(a3);
                } catch (CancellationException | ExecutionException e4) {
                    Log.d(TAG, "Failed to get bitmap", e4);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            this.controllerCompat.addQueueItem(LegacyConversions.convertToMediaDescriptionCompat(list2.get(i5), bitmap), i4 + i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNewLegacyParameters(boolean z3, LegacyPlayerInfo legacyPlayerInfo) {
        if (this.released || !this.connected) {
            return;
        }
        ControllerInfo controllerInfoBuildNewControllerInfo = buildNewControllerInfo(z3, this.legacyPlayerInfo, this.controllerInfo, legacyPlayerInfo, this.controllerCompat.getPackageName(), this.controllerCompat.getFlags(), this.controllerCompat.isSessionReady(), this.controllerCompat.getRatingType(), getInstance().getTimeDiffMs(), getRoutingControllerId(this.controllerCompat), this.context);
        Pair<Integer, Integer> pairCalculateDiscontinuityAndTransitionReason = calculateDiscontinuityAndTransitionReason(this.legacyPlayerInfo, this.controllerInfo, legacyPlayerInfo, controllerInfoBuildNewControllerInfo, getInstance().getTimeDiffMs());
        updateControllerInfo(z3, legacyPlayerInfo, controllerInfoBuildNewControllerInfo, (Integer) pairCalculateDiscontinuityAndTransitionReason.first, (Integer) pairCalculateDiscontinuityAndTransitionReason.second);
    }

    private boolean hasMedia() {
        return !this.controllerInfo.playerInfo.timeline.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void ignoreFuture(Future<T> future) {
    }

    private void initializeLegacyPlaylist() {
        Timeline.Window window = new Timeline.Window();
        Assertions.checkState(isPrepared() && hasMedia());
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        QueueTimeline queueTimeline = (QueueTimeline) playerInfo.timeline;
        int i4 = playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        MediaItem mediaItem = queueTimeline.getWindow(i4, window).mediaItem;
        if (queueTimeline.getQueueId(i4) == -1) {
            MediaItem.RequestMetadata requestMetadata = mediaItem.requestMetadata;
            if (requestMetadata.mediaUri != null) {
                if (this.controllerInfo.playerInfo.playWhenReady) {
                    MediaControllerCompat.TransportControls transportControls = this.controllerCompat.getTransportControls();
                    MediaItem.RequestMetadata requestMetadata2 = mediaItem.requestMetadata;
                    transportControls.playFromUri(requestMetadata2.mediaUri, getOrEmptyBundle(requestMetadata2.extras));
                } else {
                    MediaControllerCompat.TransportControls transportControls2 = this.controllerCompat.getTransportControls();
                    MediaItem.RequestMetadata requestMetadata3 = mediaItem.requestMetadata;
                    transportControls2.prepareFromUri(requestMetadata3.mediaUri, getOrEmptyBundle(requestMetadata3.extras));
                }
            } else if (requestMetadata.searchQuery != null) {
                if (this.controllerInfo.playerInfo.playWhenReady) {
                    MediaControllerCompat.TransportControls transportControls3 = this.controllerCompat.getTransportControls();
                    MediaItem.RequestMetadata requestMetadata4 = mediaItem.requestMetadata;
                    transportControls3.playFromSearch(requestMetadata4.searchQuery, getOrEmptyBundle(requestMetadata4.extras));
                } else {
                    MediaControllerCompat.TransportControls transportControls4 = this.controllerCompat.getTransportControls();
                    MediaItem.RequestMetadata requestMetadata5 = mediaItem.requestMetadata;
                    transportControls4.prepareFromSearch(requestMetadata5.searchQuery, getOrEmptyBundle(requestMetadata5.extras));
                }
            } else if (this.controllerInfo.playerInfo.playWhenReady) {
                this.controllerCompat.getTransportControls().playFromMediaId(mediaItem.mediaId, getOrEmptyBundle(mediaItem.requestMetadata.extras));
            } else {
                this.controllerCompat.getTransportControls().prepareFromMediaId(mediaItem.mediaId, getOrEmptyBundle(mediaItem.requestMetadata.extras));
            }
        } else if (this.controllerInfo.playerInfo.playWhenReady) {
            this.controllerCompat.getTransportControls().play();
        } else {
            this.controllerCompat.getTransportControls().prepare();
        }
        if (this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.positionMs != 0) {
            this.controllerCompat.getTransportControls().seekTo(this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.positionMs);
        }
        if (getAvailableCommands().contains(20)) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < queueTimeline.getWindowCount(); i5++) {
                if (i5 != i4 && queueTimeline.getQueueId(i5) == -1) {
                    arrayList.add(queueTimeline.getWindow(i5, window).mediaItem);
                }
            }
            addQueueItems(arrayList, 0);
        }
    }

    private boolean isPrepared() {
        return this.controllerInfo.playerInfo.playbackState != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addQueueItems$4(AtomicInteger atomicInteger, List list, List list2, int i4) {
        if (atomicInteger.incrementAndGet() == list.size()) {
            handleBitmapFuturesAllCompletedAndAddQueueItems(list2, list, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connectToService$3() {
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(this.context, this.token.getComponentName(), new ConnectionCallback(), this.instance.getConnectionHints());
        this.browserCompat = mediaBrowserCompat;
        mediaBrowserCompat.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connectToSession$1(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = new MediaControllerCompat(this.context, token);
        this.controllerCompat = mediaControllerCompat;
        mediaControllerCompat.registerCallback(this.controllerCompatCallback, getInstance().applicationHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connectToSession$2() {
        if (this.controllerCompat.isSessionReady()) {
            return;
        }
        onConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Player.Listener listener, FlagSet flagSet) {
        listener.onEvents(getInstance(), new Player.Events(flagSet));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateControllerInfo$12(Player.Listener listener) {
        listener.onMediaMetadataChanged(this.controllerInfo.playerInfo.mediaMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$13(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onPlaybackStateChanged(controllerInfo.playerInfo.playbackState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$14(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(controllerInfo.playerInfo.playWhenReady, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$15(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onIsPlayingChanged(controllerInfo.playerInfo.isPlaying);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$16(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onPlaybackParametersChanged(controllerInfo.playerInfo.playbackParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$17(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onRepeatModeChanged(controllerInfo.playerInfo.repeatMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$18(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onShuffleModeEnabledChanged(controllerInfo.playerInfo.shuffleModeEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$19(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onAudioAttributesChanged(controllerInfo.playerInfo.audioAttributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$20(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onDeviceInfoChanged(controllerInfo.playerInfo.deviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$21(ControllerInfo controllerInfo, Player.Listener listener) {
        PlayerInfo playerInfo = controllerInfo.playerInfo;
        listener.onDeviceVolumeChanged(playerInfo.deviceVolume, playerInfo.deviceMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$22(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onAvailableCommandsChanged(controllerInfo.availablePlayerCommands);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateControllerInfo$23(ControllerInfo controllerInfo, MediaController.Listener listener) {
        listener.onAvailableSessionCommandsChanged(getInstance(), controllerInfo.availableSessionCommands);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateControllerInfo$24(ControllerInfo controllerInfo, MediaController.Listener listener) {
        ignoreFuture(listener.onSetCustomLayout(getInstance(), controllerInfo.mediaButtonPreferences));
        listener.onCustomLayoutChanged(getInstance(), controllerInfo.mediaButtonPreferences);
        listener.onMediaButtonPreferencesChanged(getInstance(), controllerInfo.mediaButtonPreferences);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateControllerInfo$25(ControllerInfo controllerInfo, MediaController.Listener listener) {
        listener.onError(getInstance(), controllerInfo.sessionError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateControllerInfo$5(ControllerInfo controllerInfo, MediaController.Listener listener) {
        ignoreFuture(listener.onSetCustomLayout(getInstance(), controllerInfo.mediaButtonPreferences));
        listener.onCustomLayoutChanged(getInstance(), controllerInfo.mediaButtonPreferences);
        listener.onMediaButtonPreferencesChanged(getInstance(), controllerInfo.mediaButtonPreferences);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$6(ControllerInfo controllerInfo, Player.Listener listener) {
        PlayerInfo playerInfo = controllerInfo.playerInfo;
        listener.onTimelineChanged(playerInfo.timeline, playerInfo.timelineChangeReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$7(ControllerInfo controllerInfo, Player.Listener listener) {
        listener.onPlaylistMetadataChanged(controllerInfo.playerInfo.playlistMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$8(ControllerInfo controllerInfo, ControllerInfo controllerInfo2, Integer num, Player.Listener listener) {
        listener.onPositionDiscontinuity(controllerInfo.playerInfo.sessionPositionInfo.positionInfo, controllerInfo2.playerInfo.sessionPositionInfo.positionInfo, num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateControllerInfo$9(ControllerInfo controllerInfo, Integer num, Player.Listener listener) {
        listener.onMediaItemTransition(controllerInfo.playerInfo.getCurrentMediaItem(), num.intValue());
    }

    private void seekToInternal(int i4, long j4) {
        Integer num;
        Integer num2;
        int i5;
        long j5;
        long j6;
        long j7;
        int i6 = i4;
        long j8 = j4;
        Assertions.checkArgument(i6 >= 0);
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        Timeline timeline = this.controllerInfo.playerInfo.timeline;
        if ((timeline.isEmpty() || i6 < timeline.getWindowCount()) && !isPlayingAd()) {
            if (i6 != currentMediaItemIndex) {
                long queueId = ((QueueTimeline) this.controllerInfo.playerInfo.timeline).getQueueId(i6);
                if (queueId != -1) {
                    this.controllerCompat.getTransportControls().skipToQueueItem(queueId);
                    num = 2;
                } else {
                    B.j.v("Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex=", TAG, i6);
                    i6 = currentMediaItemIndex;
                    num = null;
                }
            } else {
                i6 = currentMediaItemIndex;
                num = null;
            }
            long currentPosition = getCurrentPosition();
            if (j8 == androidx.media3.common.C.TIME_UNSET) {
                j8 = currentPosition;
                num2 = null;
            } else {
                this.controllerCompat.getTransportControls().seekTo(j8);
                num2 = 1;
            }
            if (num == null) {
                long bufferedPosition = getBufferedPosition();
                long duration = getDuration();
                long jMax = j8 < currentPosition ? j8 : Math.max(j8, bufferedPosition);
                j5 = jMax;
                i5 = duration == androidx.media3.common.C.TIME_UNSET ? 0 : (int) ((100 * jMax) / duration);
                j6 = jMax - j8;
                j7 = duration;
            } else {
                i5 = 0;
                j5 = 0;
                j6 = 0;
                j7 = -9223372036854775807L;
            }
            PlayerInfo playerInfoCopyWithSessionPositionInfo = this.controllerInfo.playerInfo.copyWithSessionPositionInfo(createSessionPositionInfo(createPositionInfo(i6, !timeline.isEmpty() ? timeline.getWindow(i6, new Timeline.Window()).mediaItem : null, j8, false), false, j7, j5, i5, j6));
            if (playerInfoCopyWithSessionPositionInfo.playbackState != 1) {
                playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(2, null);
            }
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithSessionPositionInfo, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), num2, num);
        }
    }

    private void updateControllerInfo(boolean z3, LegacyPlayerInfo legacyPlayerInfo, final ControllerInfo controllerInfo, Integer num, Integer num2) {
        LegacyPlayerInfo legacyPlayerInfo2 = this.legacyPlayerInfo;
        ControllerInfo controllerInfo2 = this.controllerInfo;
        if (legacyPlayerInfo2 != legacyPlayerInfo) {
            this.legacyPlayerInfo = new LegacyPlayerInfo(legacyPlayerInfo);
        }
        this.pendingLegacyPlayerInfo = this.legacyPlayerInfo;
        this.controllerInfo = controllerInfo;
        if (z3) {
            getInstance().notifyAccepted();
            if (controllerInfo2.mediaButtonPreferences.equals(controllerInfo.mediaButtonPreferences)) {
                return;
            }
            final int i4 = 3;
            getInstance().notifyControllerListener(new Consumer(this) { // from class: androidx.media3.session.Y

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplLegacy f6809e;

                {
                    this.f6809e = this;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    MediaController.Listener listener = (MediaController.Listener) obj;
                    switch (i4) {
                        case 0:
                            this.f6809e.lambda$updateControllerInfo$23(controllerInfo, listener);
                            break;
                        case 1:
                            this.f6809e.lambda$updateControllerInfo$24(controllerInfo, listener);
                            break;
                        case 2:
                            this.f6809e.lambda$updateControllerInfo$25(controllerInfo, listener);
                            break;
                        default:
                            this.f6809e.lambda$updateControllerInfo$5(controllerInfo, listener);
                            break;
                    }
                }
            });
            return;
        }
        if (!controllerInfo2.playerInfo.timeline.equals(controllerInfo.playerInfo.timeline)) {
            final int i5 = 5;
            this.listeners.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i5) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!Util.areEqual(legacyPlayerInfo2.queueTitle, legacyPlayerInfo.queueTitle)) {
            final int i6 = 6;
            this.listeners.queueEvent(15, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i6) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (num != null) {
            this.listeners.queueEvent(11, new C0457h(controllerInfo2, controllerInfo, num, 4));
        }
        if (num2 != null) {
            this.listeners.queueEvent(1, new C0459i(controllerInfo, num2, 10));
        }
        if (!MediaUtils.areEqualError(legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo.playbackStateCompat)) {
            PlaybackException playbackExceptionConvertToPlaybackException = LegacyConversions.convertToPlaybackException(legacyPlayerInfo.playbackStateCompat);
            this.listeners.queueEvent(10, new F(2, playbackExceptionConvertToPlaybackException));
            if (playbackExceptionConvertToPlaybackException != null) {
                this.listeners.queueEvent(10, new F(3, playbackExceptionConvertToPlaybackException));
            }
        }
        if (legacyPlayerInfo2.mediaMetadataCompat != legacyPlayerInfo.mediaMetadataCompat) {
            this.listeners.queueEvent(14, new Z(this));
        }
        if (controllerInfo2.playerInfo.playbackState != controllerInfo.playerInfo.playbackState) {
            final int i7 = 7;
            this.listeners.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i7) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (controllerInfo2.playerInfo.playWhenReady != controllerInfo.playerInfo.playWhenReady) {
            final int i8 = 8;
            this.listeners.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i8) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (controllerInfo2.playerInfo.isPlaying != controllerInfo.playerInfo.isPlaying) {
            final int i9 = 9;
            this.listeners.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i9) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.playerInfo.playbackParameters.equals(controllerInfo.playerInfo.playbackParameters)) {
            final int i10 = 10;
            this.listeners.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i10) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (controllerInfo2.playerInfo.repeatMode != controllerInfo.playerInfo.repeatMode) {
            final int i11 = 11;
            this.listeners.queueEvent(8, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i11) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (controllerInfo2.playerInfo.shuffleModeEnabled != controllerInfo.playerInfo.shuffleModeEnabled) {
            final int i12 = 0;
            this.listeners.queueEvent(9, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i12) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.playerInfo.audioAttributes.equals(controllerInfo.playerInfo.audioAttributes)) {
            final int i13 = 1;
            this.listeners.queueEvent(20, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i13) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.playerInfo.deviceInfo.equals(controllerInfo.playerInfo.deviceInfo)) {
            final int i14 = 2;
            this.listeners.queueEvent(29, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i14) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        PlayerInfo playerInfo = controllerInfo2.playerInfo;
        int i15 = playerInfo.deviceVolume;
        PlayerInfo playerInfo2 = controllerInfo.playerInfo;
        if (i15 != playerInfo2.deviceVolume || playerInfo.deviceMuted != playerInfo2.deviceMuted) {
            final int i16 = 3;
            this.listeners.queueEvent(30, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i16) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.availablePlayerCommands.equals(controllerInfo.availablePlayerCommands)) {
            final int i17 = 4;
            this.listeners.queueEvent(13, new ListenerSet.Event() { // from class: androidx.media3.session.X
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i17) {
                        case 0:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$18(controllerInfo, (Player.Listener) obj);
                            break;
                        case 1:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$19(controllerInfo, (Player.Listener) obj);
                            break;
                        case 2:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$20(controllerInfo, (Player.Listener) obj);
                            break;
                        case 3:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$21(controllerInfo, (Player.Listener) obj);
                            break;
                        case 4:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$22(controllerInfo, (Player.Listener) obj);
                            break;
                        case 5:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$6(controllerInfo, (Player.Listener) obj);
                            break;
                        case 6:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$7(controllerInfo, (Player.Listener) obj);
                            break;
                        case 7:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$13(controllerInfo, (Player.Listener) obj);
                            break;
                        case 8:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$14(controllerInfo, (Player.Listener) obj);
                            break;
                        case 9:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$15(controllerInfo, (Player.Listener) obj);
                            break;
                        case 10:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$16(controllerInfo, (Player.Listener) obj);
                            break;
                        default:
                            MediaControllerImplLegacy.lambda$updateControllerInfo$17(controllerInfo, (Player.Listener) obj);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.availableSessionCommands.equals(controllerInfo.availableSessionCommands)) {
            final int i18 = 0;
            getInstance().notifyControllerListener(new Consumer(this) { // from class: androidx.media3.session.Y

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplLegacy f6809e;

                {
                    this.f6809e = this;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    MediaController.Listener listener = (MediaController.Listener) obj;
                    switch (i18) {
                        case 0:
                            this.f6809e.lambda$updateControllerInfo$23(controllerInfo, listener);
                            break;
                        case 1:
                            this.f6809e.lambda$updateControllerInfo$24(controllerInfo, listener);
                            break;
                        case 2:
                            this.f6809e.lambda$updateControllerInfo$25(controllerInfo, listener);
                            break;
                        default:
                            this.f6809e.lambda$updateControllerInfo$5(controllerInfo, listener);
                            break;
                    }
                }
            });
        }
        if (!controllerInfo2.mediaButtonPreferences.equals(controllerInfo.mediaButtonPreferences)) {
            final int i19 = 1;
            getInstance().notifyControllerListener(new Consumer(this) { // from class: androidx.media3.session.Y

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplLegacy f6809e;

                {
                    this.f6809e = this;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    MediaController.Listener listener = (MediaController.Listener) obj;
                    switch (i19) {
                        case 0:
                            this.f6809e.lambda$updateControllerInfo$23(controllerInfo, listener);
                            break;
                        case 1:
                            this.f6809e.lambda$updateControllerInfo$24(controllerInfo, listener);
                            break;
                        case 2:
                            this.f6809e.lambda$updateControllerInfo$25(controllerInfo, listener);
                            break;
                        default:
                            this.f6809e.lambda$updateControllerInfo$5(controllerInfo, listener);
                            break;
                    }
                }
            });
        }
        if (controllerInfo.sessionError != null) {
            final int i20 = 2;
            getInstance().notifyControllerListener(new Consumer(this) { // from class: androidx.media3.session.Y

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplLegacy f6809e;

                {
                    this.f6809e = this;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    MediaController.Listener listener = (MediaController.Listener) obj;
                    switch (i20) {
                        case 0:
                            this.f6809e.lambda$updateControllerInfo$23(controllerInfo, listener);
                            break;
                        case 1:
                            this.f6809e.lambda$updateControllerInfo$24(controllerInfo, listener);
                            break;
                        case 2:
                            this.f6809e.lambda$updateControllerInfo$25(controllerInfo, listener);
                            break;
                        default:
                            this.f6809e.lambda$updateControllerInfo$5(controllerInfo, listener);
                            break;
                    }
                }
            });
        }
        this.listeners.flushEvents();
    }

    private void updateStateMaskedControllerInfo(ControllerInfo controllerInfo, Integer num, Integer num2) {
        updateControllerInfo(false, this.legacyPlayerInfo, controllerInfo, num, num2);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addListener(Player.Listener listener) {
        this.listeners.add(listener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItem(MediaItem mediaItem) {
        addMediaItems(Log.LOG_LEVEL_OFF, Collections.singletonList(mediaItem));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItems(List<MediaItem> list) {
        addMediaItems(Log.LOG_LEVEL_OFF, list);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearMediaItems() {
        removeMediaItems(0, Log.LOG_LEVEL_OFF);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurface() {
        Log.w(TAG, "Session doesn't support clearing Surface");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        Log.w(TAG, "Session doesn't support clearing SurfaceHolder");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        Log.w(TAG, "Session doesn't support clearing SurfaceView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoTextureView(TextureView textureView) {
        Log.w(TAG, "Session doesn't support clearing TextureView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void connect() {
        if (this.token.getType() == 0) {
            connectToSession((MediaSessionCompat.Token) Assertions.checkStateNotNull(this.token.getBinder()));
        } else {
            connectToService();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void decreaseDeviceVolume() {
        decreaseDeviceVolume(1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public AudioAttributes getAudioAttributes() {
        return this.controllerInfo.playerInfo.audioAttributes;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Player.Commands getAvailableCommands() {
        return this.controllerInfo.availablePlayerCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionCommands getAvailableSessionCommands() {
        return this.controllerInfo.availableSessionCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public IMediaController getBinder() {
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaBrowserCompat getBrowserCompat() {
        return this.browserCompat;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getBufferedPercentage() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.bufferedPercentage;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getBufferedPosition() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.bufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Z1.Y getCommandButtonsForMediaItem(MediaItem mediaItem) {
        return this.commandButtonsForMediaItems;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionToken getConnectedToken() {
        if (this.connected) {
            return this.token;
        }
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getConnectionHints() {
        return this.connectionHints;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentBufferedPosition() {
        return getBufferedPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentDuration() {
        return getDuration();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentPosition() {
        return getCurrentPosition();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Context getContext() {
        return this.context;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdGroupIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdIndexInAdGroup() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public CueGroup getCurrentCues() {
        Log.w(TAG, "Session doesn't support getting Cue");
        return CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentLiveOffset() {
        return androidx.media3.common.C.TIME_UNSET;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentMediaItemIndex() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentPeriodIndex() {
        return getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentPosition() {
        long updatedCurrentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(this.controllerInfo.playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.currentPositionMs = updatedCurrentPositionMs;
        return updatedCurrentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Timeline getCurrentTimeline() {
        return this.controllerInfo.playerInfo.timeline;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Tracks getCurrentTracks() {
        return Tracks.EMPTY;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public DeviceInfo getDeviceInfo() {
        return this.controllerInfo.playerInfo.deviceInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getDeviceVolume() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceVolume;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (mediaControllerCompat != null) {
            return LegacyConversions.convertToDeviceVolume(mediaControllerCompat.getPlaybackInfo());
        }
        return 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getDuration() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.durationMs;
    }

    public MediaController getInstance() {
        return this.instance;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getMaxSeekToPreviousPosition() {
        return this.controllerInfo.playerInfo.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Z1.Y getMediaButtonPreferences() {
        return this.controllerInfo.mediaButtonPreferences;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getMediaMetadata() {
        MediaItem currentMediaItem = this.controllerInfo.playerInfo.getCurrentMediaItem();
        return currentMediaItem == null ? MediaMetadata.EMPTY : currentMediaItem.mediaMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getNextMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getPlayWhenReady() {
        return this.controllerInfo.playerInfo.playWhenReady;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackParameters getPlaybackParameters() {
        return this.controllerInfo.playerInfo.playbackParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackState() {
        return this.controllerInfo.playerInfo.playbackState;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackSuppressionReason() {
        return 0;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackException getPlayerError() {
        return this.controllerInfo.playerInfo.playerError;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getPlaylistMetadata() {
        return this.controllerInfo.playerInfo.playlistMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPreviousMediaItemIndex() {
        return -1;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getRepeatMode() {
        return this.controllerInfo.playerInfo.repeatMode;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekBackIncrement() {
        return this.controllerInfo.playerInfo.seekBackIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekForwardIncrement() {
        return this.controllerInfo.playerInfo.seekForwardIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PendingIntent getSessionActivity() {
        return this.controllerCompat.getSessionActivity();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getSessionExtras() {
        return this.controllerInfo.sessionExtras;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getShuffleModeEnabled() {
        return this.controllerInfo.playerInfo.shuffleModeEnabled;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Size getSurfaceSize() {
        Log.w(TAG, "Session doesn't support getting VideoSurfaceSize");
        return Size.UNKNOWN;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getTotalBufferedDuration() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.totalBufferedDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public TrackSelectionParameters getTrackSelectionParameters() {
        return TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public VideoSize getVideoSize() {
        Log.w(TAG, "Session doesn't support getting VideoSize");
        return VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public float getVolume() {
        return 1.0f;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean hasNextMediaItem() {
        return this.connected;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean hasPreviousMediaItem() {
        return this.connected;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void increaseDeviceVolume() {
        increaseDeviceVolume(1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isConnected() {
        return this.connected;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isDeviceMuted() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.deviceInfo.playbackType == 1) {
            return playerInfo.deviceMuted;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        return mediaControllerCompat != null && LegacyConversions.convertToIsDeviceMuted(mediaControllerCompat.getPlaybackInfo());
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isLoading() {
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isPlaying() {
        return this.controllerInfo.playerInfo.isPlaying;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isPlayingAd() {
        return this.controllerInfo.playerInfo.sessionPositionInfo.isPlayingAd;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void moveMediaItem(int i4, int i5) {
        moveMediaItems(i4, i4 + 1, i5);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void moveMediaItems(int i4, int i5, int i6) {
        Assertions.checkArgument(i4 >= 0 && i4 <= i5 && i6 >= 0);
        QueueTimeline queueTimeline = (QueueTimeline) this.controllerInfo.playerInfo.timeline;
        int windowCount = queueTimeline.getWindowCount();
        int iMin = Math.min(i5, windowCount);
        int i7 = iMin - i4;
        int i8 = windowCount - i7;
        int i9 = i8 - 1;
        int iMin2 = Math.min(i6, i8);
        if (i4 >= windowCount || i4 == iMin || i4 == iMin2) {
            return;
        }
        int iCalculateCurrentItemIndexAfterRemoveItems = calculateCurrentItemIndexAfterRemoveItems(getCurrentMediaItemIndex(), i4, iMin);
        if (iCalculateCurrentItemIndexAfterRemoveItems == -1) {
            iCalculateCurrentItemIndexAfterRemoveItems = Util.constrainValue(i4, 0, i9);
            Log.w(TAG, "Currently playing item will be removed and added back to mimic move. Assumes item at " + iCalculateCurrentItemIndexAfterRemoveItems + " would be the new current item");
        }
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = this.controllerInfo.playerInfo.copyWithTimelineAndMediaItemIndex(queueTimeline.copyWithMovedMediaItems(i4, iMin, iMin2), calculateCurrentItemIndexAfterAddItems(iCalculateCurrentItemIndexAfterRemoveItems, iMin2, i7), 0);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithTimelineAndMediaItemIndex, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (isPrepared()) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < i7; i10++) {
                arrayList.add(this.legacyPlayerInfo.queue.get(i4));
                this.controllerCompat.removeQueueItem(this.legacyPlayerInfo.queue.get(i4).getDescription());
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.controllerCompat.addQueueItem(((MediaSessionCompat.QueueItem) arrayList.get(i11)).getDescription(), i11 + iMin2);
            }
        }
    }

    public void onConnected() {
        if (this.released || this.connected) {
            return;
        }
        this.connected = true;
        handleNewLegacyParameters(true, new LegacyPlayerInfo(this.controllerCompat.getPlaybackInfo(), convertToSafePlaybackStateCompat(this.controllerCompat.getPlaybackState()), this.controllerCompat.getMetadata(), convertToNonNullQueueItemList(this.controllerCompat.getQueue()), this.controllerCompat.getQueueTitle(), this.controllerCompat.getRepeatMode(), this.controllerCompat.getShuffleMode(), this.controllerCompat.getExtras()));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void pause() {
        setPlayWhenReady(false);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void play() {
        setPlayWhenReady(true);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void prepare() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playbackState != 1) {
            return;
        }
        PlayerInfo playerInfoCopyWithPlaybackState = playerInfo.copyWithPlaybackState(playerInfo.timeline.isEmpty() ? 4 : 2, null);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithPlaybackState, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (hasMedia()) {
            initializeLegacyPlaylist();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        MediaBrowserCompat mediaBrowserCompat = this.browserCompat;
        if (mediaBrowserCompat != null) {
            mediaBrowserCompat.disconnect();
            this.browserCompat = null;
        }
        MediaControllerCompat mediaControllerCompat = this.controllerCompat;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(this.controllerCompatCallback);
            this.controllerCompatCallback.release();
            this.controllerCompat = null;
        }
        this.connected = false;
        this.listeners.release();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeListener(Player.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeMediaItem(int i4) {
        removeMediaItems(i4, i4 + 1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeMediaItems(int i4, int i5) {
        Assertions.checkArgument(i4 >= 0 && i5 >= i4);
        int windowCount = getCurrentTimeline().getWindowCount();
        int iMin = Math.min(i5, windowCount);
        if (i4 >= windowCount || i4 == iMin) {
            return;
        }
        QueueTimeline queueTimelineCopyWithRemovedMediaItems = ((QueueTimeline) this.controllerInfo.playerInfo.timeline).copyWithRemovedMediaItems(i4, iMin);
        int iCalculateCurrentItemIndexAfterRemoveItems = calculateCurrentItemIndexAfterRemoveItems(getCurrentMediaItemIndex(), i4, iMin);
        if (iCalculateCurrentItemIndexAfterRemoveItems == -1) {
            iCalculateCurrentItemIndexAfterRemoveItems = Util.constrainValue(i4, 0, queueTimelineCopyWithRemovedMediaItems.getWindowCount() - 1);
            Log.w(TAG, "Currently playing item is removed. Assumes item at " + iCalculateCurrentItemIndexAfterRemoveItems + " is the new current item");
        }
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = this.controllerInfo.playerInfo.copyWithTimelineAndMediaItemIndex(queueTimelineCopyWithRemovedMediaItems, iCalculateCurrentItemIndexAfterRemoveItems, 0);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithTimelineAndMediaItemIndex, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (isPrepared()) {
            while (i4 < iMin && i4 < this.legacyPlayerInfo.queue.size()) {
                this.controllerCompat.removeQueueItem(this.legacyPlayerInfo.queue.get(i4).getDescription());
                i4++;
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void replaceMediaItem(int i4, MediaItem mediaItem) {
        replaceMediaItems(i4, i4 + 1, Z1.Y.t(mediaItem));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void replaceMediaItems(int i4, int i5, List<MediaItem> list) {
        Assertions.checkArgument(i4 >= 0 && i4 <= i5);
        int windowCount = ((QueueTimeline) this.controllerInfo.playerInfo.timeline).getWindowCount();
        if (i4 > windowCount) {
            return;
        }
        int iMin = Math.min(i5, windowCount);
        addMediaItems(iMin, list);
        removeMediaItems(i4, iMin);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekBack() {
        this.controllerCompat.getTransportControls().rewind();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekForward() {
        this.controllerCompat.getTransportControls().fastForward();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekTo(long j4) {
        seekToInternal(getCurrentMediaItemIndex(), j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToDefaultPosition() {
        seekToInternal(getCurrentMediaItemIndex(), 0L);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToNext() {
        this.controllerCompat.getTransportControls().skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToNextMediaItem() {
        this.controllerCompat.getTransportControls().skipToNext();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToPrevious() {
        this.controllerCompat.getTransportControls().skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToPreviousMediaItem() {
        this.controllerCompat.getTransportControls().skipToPrevious();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public com.google.common.util.concurrent.A sendCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        if (this.controllerInfo.availableSessionCommands.contains(sessionCommand)) {
            this.controllerCompat.getTransportControls().sendCustomAction(sessionCommand.customAction, bundle);
            return android.support.v4.media.session.b.S(new SessionResult(0));
        }
        final com.google.common.util.concurrent.G g4 = new com.google.common.util.concurrent.G();
        this.controllerCompat.sendCommand(sessionCommand.customAction, bundle, new ResultReceiver(getInstance().applicationHandler) { // from class: androidx.media3.session.MediaControllerImplLegacy.1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i4, Bundle bundle2) {
                com.google.common.util.concurrent.G g5 = g4;
                if (bundle2 == null) {
                    bundle2 = Bundle.EMPTY;
                }
                g5.set(new SessionResult(i4, bundle2));
            }
        });
        return g4;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z3) {
        Log.w(TAG, "Legacy session doesn't support setting audio attributes remotely");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceMuted(boolean z3) {
        setDeviceMuted(z3, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceVolume(int i4) {
        setDeviceVolume(i4, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem) {
        setMediaItem(mediaItem, androidx.media3.common.C.TIME_UNSET);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list) {
        setMediaItems(list, 0, androidx.media3.common.C.TIME_UNSET);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlayWhenReady(boolean z3) {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playWhenReady == z3) {
            return;
        }
        this.currentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.lastSetPlayWhenReadyCalledTimeMs = SystemClock.elapsedRealtime();
        PlayerInfo playerInfoCopyWithPlayWhenReady = this.controllerInfo.playerInfo.copyWithPlayWhenReady(z3, 1, 0);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithPlayWhenReady, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (isPrepared() && hasMedia()) {
            if (z3) {
                this.controllerCompat.getTransportControls().play();
            } else {
                this.controllerCompat.getTransportControls().pause();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (!playbackParameters.equals(getPlaybackParameters())) {
            PlayerInfo playerInfoCopyWithPlaybackParameters = this.controllerInfo.playerInfo.copyWithPlaybackParameters(playbackParameters);
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithPlaybackParameters, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(playbackParameters.speed);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackSpeed(float f4) {
        if (f4 != getPlaybackParameters().speed) {
            PlayerInfo playerInfoCopyWithPlaybackParameters = this.controllerInfo.playerInfo.copyWithPlaybackParameters(new PlaybackParameters(f4));
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithPlaybackParameters, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setPlaybackSpeed(f4);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        Log.w(TAG, "Session doesn't support setting playlist metadata");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public com.google.common.util.concurrent.A setRating(String str, Rating rating) {
        if (str.equals(this.legacyPlayerInfo.mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_MEDIA_ID))) {
            this.controllerCompat.getTransportControls().setRating(LegacyConversions.convertToRatingCompat(rating));
        }
        return android.support.v4.media.session.b.S(new SessionResult(0));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setRepeatMode(int i4) {
        if (i4 != getRepeatMode()) {
            PlayerInfo playerInfoCopyWithRepeatMode = this.controllerInfo.playerInfo.copyWithRepeatMode(i4);
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithRepeatMode, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setRepeatMode(LegacyConversions.convertToPlaybackStateCompatRepeatMode(i4));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setShuffleModeEnabled(boolean z3) {
        if (z3 != getShuffleModeEnabled()) {
            PlayerInfo playerInfoCopyWithShuffleModeEnabled = this.controllerInfo.playerInfo.copyWithShuffleModeEnabled(z3);
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithShuffleModeEnabled, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.getTransportControls().setShuffleMode(LegacyConversions.convertToPlaybackStateCompatShuffleMode(z3));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurface(Surface surface) {
        Log.w(TAG, "Session doesn't support setting Surface");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        Log.w(TAG, "Session doesn't support setting SurfaceHolder");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        Log.w(TAG, "Session doesn't support setting SurfaceView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoTextureView(TextureView textureView) {
        Log.w(TAG, "Session doesn't support setting TextureView");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVolume(float f4) {
        Log.w(TAG, "Session doesn't support setting player volume");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void stop() {
        PlayerInfo playerInfo = this.controllerInfo.playerInfo;
        if (playerInfo.playbackState == 1) {
            return;
        }
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
        long j4 = sessionPositionInfo.durationMs;
        long j5 = positionInfo.positionMs;
        PlayerInfo playerInfoCopyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(createSessionPositionInfo(positionInfo, false, j4, j5, MediaUtils.calculateBufferedPercentage(j5, j4), 0L));
        PlayerInfo playerInfo2 = this.controllerInfo.playerInfo;
        if (playerInfo2.playbackState != 1) {
            playerInfoCopyWithSessionPositionInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(1, playerInfo2.playerError);
        }
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithSessionPositionInfo, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        this.controllerCompat.getTransportControls().stop();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItem(int i4, MediaItem mediaItem) {
        addMediaItems(i4, Collections.singletonList(mediaItem));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItems(int i4, List<MediaItem> list) {
        Assertions.checkArgument(i4 >= 0);
        if (list.isEmpty()) {
            return;
        }
        QueueTimeline queueTimeline = (QueueTimeline) this.controllerInfo.playerInfo.timeline;
        if (queueTimeline.isEmpty()) {
            setMediaItems(list);
            return;
        }
        int iMin = Math.min(i4, getCurrentTimeline().getWindowCount());
        PlayerInfo playerInfoCopyWithTimelineAndMediaItemIndex = this.controllerInfo.playerInfo.copyWithTimelineAndMediaItemIndex(queueTimeline.copyWithNewMediaItems(iMin, list), calculateCurrentItemIndexAfterAddItems(getCurrentMediaItemIndex(), iMin, list.size()), 0);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithTimelineAndMediaItemIndex, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (isPrepared()) {
            addQueueItems(list, iMin);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurface(Surface surface) {
        Log.w(TAG, "Session doesn't support clearing Surface");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void decreaseDeviceVolume(int i4) {
        int deviceVolume = getDeviceVolume() - 1;
        if (deviceVolume >= getDeviceInfo().minVolume) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(deviceVolume, isDeviceMuted());
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.adjustVolume(-1, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void increaseDeviceVolume(int i4) {
        int deviceVolume = getDeviceVolume();
        int i5 = getDeviceInfo().maxVolume;
        if (i5 == 0 || deviceVolume + 1 <= i5) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(deviceVolume + 1, isDeviceMuted());
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.adjustVolume(1, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekTo(int i4, long j4) {
        seekToInternal(i4, j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToDefaultPosition(int i4) {
        seekToInternal(i4, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setDeviceMuted(boolean z3, int i4) {
        if (Util.SDK_INT < 23) {
            Log.w(TAG, "Session doesn't support setting mute state at API level less than 23");
            return;
        }
        if (z3 != isDeviceMuted()) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(getDeviceVolume(), z3);
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.adjustVolume(z3 ? -100 : 100, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setDeviceVolume(int i4, int i5) {
        DeviceInfo deviceInfo = getDeviceInfo();
        int i6 = deviceInfo.minVolume;
        int i7 = deviceInfo.maxVolume;
        if (i6 <= i4 && (i7 == 0 || i4 <= i7)) {
            PlayerInfo playerInfoCopyWithDeviceVolume = this.controllerInfo.playerInfo.copyWithDeviceVolume(i4, isDeviceMuted());
            ControllerInfo controllerInfo = this.controllerInfo;
            updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithDeviceVolume, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        }
        this.controllerCompat.setVolumeTo(i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem, long j4) {
        setMediaItems(Z1.Y.t(mediaItem), 0, j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list, boolean z3) {
        setMediaItems(list);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem, boolean z3) {
        setMediaItem(mediaItem);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list, int i4, long j4) {
        if (list.isEmpty()) {
            clearMediaItems();
            return;
        }
        PlayerInfo playerInfoCopyWithTimelineAndSessionPositionInfo = this.controllerInfo.playerInfo.copyWithTimelineAndSessionPositionInfo(QueueTimeline.DEFAULT.copyWithNewMediaItems(0, list), createSessionPositionInfo(createPositionInfo(i4, list.get(i4), j4 == androidx.media3.common.C.TIME_UNSET ? 0L : j4, false), false, androidx.media3.common.C.TIME_UNSET, 0L, 0, 0L), 0);
        ControllerInfo controllerInfo = this.controllerInfo;
        updateStateMaskedControllerInfo(new ControllerInfo(playerInfoCopyWithTimelineAndSessionPositionInfo, controllerInfo.availableSessionCommands, controllerInfo.availablePlayerCommands, controllerInfo.mediaButtonPreferences, controllerInfo.sessionExtras, null), null, null);
        if (isPrepared()) {
            initializeLegacyPlaylist();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public com.google.common.util.concurrent.A setRating(Rating rating) {
        this.controllerCompat.getTransportControls().setRating(LegacyConversions.convertToRatingCompat(rating));
        return android.support.v4.media.session.b.S(new SessionResult(0));
    }

    public static class ControllerInfo {
        public final Player.Commands availablePlayerCommands;
        public final SessionCommands availableSessionCommands;
        public final Z1.Y mediaButtonPreferences;
        public final PlayerInfo playerInfo;
        public final SessionError sessionError;
        public final Bundle sessionExtras;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ControllerInfo() {
            this.playerInfo = PlayerInfo.DEFAULT.copyWithTimeline(QueueTimeline.DEFAULT);
            this.availableSessionCommands = SessionCommands.EMPTY;
            this.availablePlayerCommands = Player.Commands.EMPTY;
            Z1.W w3 = Z1.Y.f5444e;
            this.mediaButtonPreferences = Z1.z0.f5540h;
            this.sessionExtras = Bundle.EMPTY;
            this.sessionError = null;
        }

        public ControllerInfo(PlayerInfo playerInfo, SessionCommands sessionCommands, Player.Commands commands, Z1.Y y3, Bundle bundle, SessionError sessionError) {
            this.playerInfo = playerInfo;
            this.availableSessionCommands = sessionCommands;
            this.availablePlayerCommands = commands;
            this.mediaButtonPreferences = y3;
            this.sessionExtras = bundle == null ? Bundle.EMPTY : bundle;
            this.sessionError = sessionError;
        }
    }

    public static final class LegacyPlayerInfo {
        public final MediaMetadataCompat mediaMetadataCompat;
        public final MediaControllerCompat.PlaybackInfo playbackInfoCompat;
        public final PlaybackStateCompat playbackStateCompat;
        public final List<MediaSessionCompat.QueueItem> queue;
        public final CharSequence queueTitle;
        public final int repeatMode;
        public final Bundle sessionExtras;
        public final int shuffleMode;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LegacyPlayerInfo() {
            this.playbackInfoCompat = null;
            this.playbackStateCompat = null;
            this.mediaMetadataCompat = null;
            this.queue = Collections.emptyList();
            this.queueTitle = null;
            this.repeatMode = 0;
            this.shuffleMode = 0;
            this.sessionExtras = Bundle.EMPTY;
        }

        public LegacyPlayerInfo copyWithExtraBinderGetters(PlaybackStateCompat playbackStateCompat, int i4, int i5) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, playbackStateCompat, this.mediaMetadataCompat, this.queue, this.queueTitle, i4, i5, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithMediaMetadataCompat(MediaMetadataCompat mediaMetadataCompat) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, this.playbackStateCompat, mediaMetadataCompat, this.queue, this.queueTitle, this.repeatMode, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithPlaybackInfoCompat(MediaControllerCompat.PlaybackInfo playbackInfo) {
            return new LegacyPlayerInfo(playbackInfo, this.playbackStateCompat, this.mediaMetadataCompat, this.queue, this.queueTitle, this.repeatMode, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithPlaybackStateCompat(PlaybackStateCompat playbackStateCompat) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, playbackStateCompat, this.mediaMetadataCompat, this.queue, this.queueTitle, this.repeatMode, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithQueue(List<MediaSessionCompat.QueueItem> list) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, this.playbackStateCompat, this.mediaMetadataCompat, list, this.queueTitle, this.repeatMode, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithQueueTitle(CharSequence charSequence) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, this.playbackStateCompat, this.mediaMetadataCompat, this.queue, charSequence, this.repeatMode, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithRepeatMode(int i4) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, this.playbackStateCompat, this.mediaMetadataCompat, this.queue, this.queueTitle, i4, this.shuffleMode, this.sessionExtras);
        }

        public LegacyPlayerInfo copyWithShuffleMode(int i4) {
            return new LegacyPlayerInfo(this.playbackInfoCompat, this.playbackStateCompat, this.mediaMetadataCompat, this.queue, this.queueTitle, this.repeatMode, i4, this.sessionExtras);
        }

        public LegacyPlayerInfo(MediaControllerCompat.PlaybackInfo playbackInfo, PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, List<MediaSessionCompat.QueueItem> list, CharSequence charSequence, int i4, int i5, Bundle bundle) {
            this.playbackInfoCompat = playbackInfo;
            this.playbackStateCompat = playbackStateCompat;
            this.mediaMetadataCompat = mediaMetadataCompat;
            this.queue = (List) Assertions.checkNotNull(list);
            this.queueTitle = charSequence;
            this.repeatMode = i4;
            this.shuffleMode = i5;
            this.sessionExtras = bundle == null ? Bundle.EMPTY : bundle;
        }

        public LegacyPlayerInfo(LegacyPlayerInfo legacyPlayerInfo) {
            this.playbackInfoCompat = legacyPlayerInfo.playbackInfoCompat;
            this.playbackStateCompat = legacyPlayerInfo.playbackStateCompat;
            this.mediaMetadataCompat = legacyPlayerInfo.mediaMetadataCompat;
            this.queue = legacyPlayerInfo.queue;
            this.queueTitle = legacyPlayerInfo.queueTitle;
            this.repeatMode = legacyPlayerInfo.repeatMode;
            this.shuffleMode = legacyPlayerInfo.shuffleMode;
            this.sessionExtras = legacyPlayerInfo.sessionExtras;
        }
    }
}
