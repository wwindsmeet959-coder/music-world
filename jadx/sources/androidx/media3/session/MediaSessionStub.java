package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.MediaSessionManager;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class MediaSessionStub extends IMediaSession.Stub {
    private static final String TAG = "MediaSessionStub";
    public static final int UNKNOWN_SEQUENCE_NUMBER = Integer.MIN_VALUE;
    public static final int VERSION_INT = 4;
    private final ConnectedControllersManager<IBinder> connectedControllersManager;
    private int nextUniqueTrackGroupIdPrefix;
    private final WeakReference<MediaSessionImpl> sessionImpl;
    private final MediaSessionManager sessionManager;
    private final Set<MediaSession.ControllerInfo> pendingControllers = Collections.synchronizedSet(new HashSet());
    private Z1.Q trackGroupIdMap = Z1.y0.f5528l;

    public static final class Controller2Cb implements MediaSession.ControllerCb {
        private final int controllerInterfaceVersion;
        private final IMediaController iController;

        public Controller2Cb(IMediaController iMediaController, int i4) {
            this.iController = iMediaController;
            this.controllerInterfaceVersion = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != Controller2Cb.class) {
                return false;
            }
            return Util.areEqual(getCallbackBinder(), ((Controller2Cb) obj).getCallbackBinder());
        }

        public IBinder getCallbackBinder() {
            return this.iController.asBinder();
        }

        public int hashCode() {
            return Objects.hash(getCallbackBinder());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onAvailableCommandsChangedFromPlayer(int i4, Player.Commands commands) {
            this.iController.onAvailableCommandsChangedFromPlayer(i4, commands.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onAvailableCommandsChangedFromSession(int i4, SessionCommands sessionCommands, Player.Commands commands) {
            this.iController.onAvailableCommandsChangedFromSession(i4, sessionCommands.toBundle(), commands.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onChildrenChanged(int i4, String str, int i5, MediaLibraryService.LibraryParams libraryParams) {
            this.iController.onChildrenChanged(i4, str, i5, libraryParams == null ? null : libraryParams.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onDisconnected(int i4) {
            this.iController.onDisconnected(i4);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onError(int i4, SessionError sessionError) {
            this.iController.onError(i4, sessionError.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onLibraryResult(int i4, LibraryResult<?> libraryResult) {
            this.iController.onLibraryResult(i4, libraryResult.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onPeriodicSessionPositionInfoChanged(int i4, SessionPositionInfo sessionPositionInfo, boolean z3, boolean z4, int i5) {
            this.iController.onPeriodicSessionPositionInfoChanged(i4, sessionPositionInfo.filterByAvailableCommands(z3, z4).toBundle(i5));
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onPlayerInfoChanged(int i4, PlayerInfo playerInfo, Player.Commands commands, boolean z3, boolean z4) {
            Assertions.checkState(this.controllerInterfaceVersion != 0);
            boolean z5 = z3 || !commands.contains(17);
            boolean z6 = z4 || !commands.contains(30);
            if (this.controllerInterfaceVersion < 2) {
                this.iController.onPlayerInfoChanged(i4, playerInfo.filterByAvailableCommands(commands, z3, true).toBundleForRemoteProcess(this.controllerInterfaceVersion), z5);
            } else {
                PlayerInfo playerInfoFilterByAvailableCommands = playerInfo.filterByAvailableCommands(commands, z3, z4);
                this.iController.onPlayerInfoChangedWithExclusions(i4, this.iController instanceof MediaControllerStub ? playerInfoFilterByAvailableCommands.toBundleInProcess() : playerInfoFilterByAvailableCommands.toBundleForRemoteProcess(this.controllerInterfaceVersion), new PlayerInfo.BundlingExclusions(z5, z6).toBundle());
            }
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onRenderedFirstFrame(int i4) {
            this.iController.onRenderedFirstFrame(i4);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSearchResultChanged(int i4, String str, int i5, MediaLibraryService.LibraryParams libraryParams) {
            this.iController.onSearchResultChanged(i4, str, i5, libraryParams == null ? null : libraryParams.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSessionActivityChanged(int i4, PendingIntent pendingIntent) {
            this.iController.onSessionActivityChanged(i4, pendingIntent);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSessionExtrasChanged(int i4, Bundle bundle) {
            this.iController.onExtrasChanged(i4, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSessionResult(int i4, SessionResult sessionResult) {
            this.iController.onSessionResult(i4, sessionResult.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void sendCustomCommand(int i4, SessionCommand sessionCommand, Bundle bundle) {
            this.iController.onCustomCommand(i4, sessionCommand.toBundle(), bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void setCustomLayout(int i4, List<CommandButton> list) {
            this.iController.onSetCustomLayout(i4, BundleCollectionUtil.toBundleList(list, new T(20)));
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void setMediaButtonPreferences(int i4, List<CommandButton> list) {
            if (this.controllerInterfaceVersion >= 7) {
                this.iController.onSetMediaButtonPreferences(i4, BundleCollectionUtil.toBundleList(list, new T(20)));
            } else {
                this.iController.onSetCustomLayout(i4, BundleCollectionUtil.toBundleList(list, new T(20)));
            }
        }
    }

    public interface ControllerPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo);
    }

    public interface MediaItemPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List<MediaItem> list);
    }

    public interface MediaItemsWithStartPositionPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition);
    }

    public interface SessionTask<T, K extends MediaSessionImpl> {
        T run(K k4, MediaSession.ControllerInfo controllerInfo, int i4);
    }

    public MediaSessionStub(MediaSessionImpl mediaSessionImpl) {
        this.sessionImpl = new WeakReference<>(mediaSessionImpl);
        this.sessionManager = MediaSessionManager.getSessionManager(mediaSessionImpl.getContext());
        this.connectedControllersManager = new ConnectedControllersManager<>(mediaSessionImpl);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i4, int i5, SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, null, i5, sessionTask);
    }

    private String generateUniqueTrackGroupId(TrackGroup trackGroup) {
        StringBuilder sb = new StringBuilder();
        int i4 = this.nextUniqueTrackGroupIdPrefix;
        this.nextUniqueTrackGroupIdPrefix = i4 + 1;
        sb.append(Util.intToStringMaxRadix(i4));
        sb.append("-");
        sb.append(trackGroup.id);
        return sb.toString();
    }

    private static <K extends MediaSessionImpl> SessionTask<com.google.common.util.concurrent.A, K> handleMediaItemsWhenReady(SessionTask<com.google.common.util.concurrent.A, K> sessionTask, MediaItemPlayerTask mediaItemPlayerTask) {
        return new C0459i(sessionTask, mediaItemPlayerTask, 20);
    }

    private static <K extends MediaSessionImpl> SessionTask<com.google.common.util.concurrent.A, K> handleMediaItemsWithStartPositionWhenReady(SessionTask<com.google.common.util.concurrent.A, K> sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask) {
        return new C0459i(sessionTask, mediaItemsWithStartPositionPlayerTask, 19);
    }

    private static <T, K extends MediaSessionImpl> com.google.common.util.concurrent.A handleSessionTaskWhenReady(K k4, MediaSession.ControllerInfo controllerInfo, int i4, SessionTask<com.google.common.util.concurrent.A, K> sessionTask, Consumer<com.google.common.util.concurrent.A> consumer) {
        if (k4.isReleased()) {
            return com.google.common.util.concurrent.w.f7380e;
        }
        com.google.common.util.concurrent.A aRun = sessionTask.run(k4, controllerInfo, i4);
        com.google.common.util.concurrent.G g4 = new com.google.common.util.concurrent.G();
        aRun.addListener(new RunnableC0447c(k4, g4, consumer, aRun, 8), com.google.common.util.concurrent.s.f7375d);
        return g4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$addMediaItem$34(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, Z1.Y.t(mediaItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$addMediaItemWithIndex$36(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, Z1.Y.t(mediaItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMediaItemWithIndex$37(int i4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        playerWrapper.addMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$addMediaItems$38(List list, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$addMediaItemsWithIndex$40(List list, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMediaItemsWithIndex$41(int i4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        playerWrapper.addMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:91:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public /* synthetic */ void lambda$connect$17(MediaSession.ControllerInfo controllerInfo, MediaSessionImpl mediaSessionImpl, IMediaController iMediaController) throws Throwable {
        int i4;
        IMediaController iMediaController2;
        int i5 = 0;
        try {
            this.pendingControllers.remove(controllerInfo);
            if (mediaSessionImpl.isReleased()) {
                try {
                    iMediaController.onDisconnected(0);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            IBinder callbackBinder = ((Controller2Cb) Assertions.checkStateNotNull((Controller2Cb) controllerInfo.getControllerCb())).getCallbackBinder();
            MediaSession.ConnectionResult connectionResultOnConnectOnHandler = mediaSessionImpl.onConnectOnHandler(controllerInfo);
            if (!connectionResultOnConnectOnHandler.isAccepted && !controllerInfo.isTrusted()) {
                try {
                    iMediaController.onDisconnected(0);
                    return;
                } catch (RemoteException unused2) {
                    return;
                }
            }
            if (!connectionResultOnConnectOnHandler.isAccepted) {
                connectionResultOnConnectOnHandler = MediaSession.ConnectionResult.accept(SessionCommands.EMPTY, Player.Commands.EMPTY);
            }
            if (this.connectedControllersManager.isConnected(controllerInfo)) {
                Log.w(TAG, "Controller " + controllerInfo + " has sent connection request multiple times");
            }
            this.connectedControllersManager.addController(callbackBinder, controllerInfo, connectionResultOnConnectOnHandler.availableSessionCommands, connectionResultOnConnectOnHandler.availablePlayerCommands);
            SequencedFutureManager sequencedFutureManager = this.connectedControllersManager.getSequencedFutureManager(controllerInfo);
            if (sequencedFutureManager == null) {
                Log.w(TAG, "Ignoring connection request from unknown controller info");
                try {
                    iMediaController.onDisconnected(0);
                    return;
                } catch (RemoteException unused3) {
                    return;
                }
            }
            PlayerWrapper playerWrapper = mediaSessionImpl.getPlayerWrapper();
            PlayerInfo playerInfoGenerateAndCacheUniqueTrackGroupIds = generateAndCacheUniqueTrackGroupIds(playerWrapper.createPlayerInfoForBundling());
            android.media.session.MediaSession.Token token = (android.media.session.MediaSession.Token) mediaSessionImpl.getSessionCompat().getSessionToken().getToken();
            PendingIntent sessionActivity = connectionResultOnConnectOnHandler.sessionActivity;
            if (sessionActivity == null) {
                sessionActivity = mediaSessionImpl.getSessionActivity();
            }
            PendingIntent pendingIntent = sessionActivity;
            Z1.Y customLayout = connectionResultOnConnectOnHandler.customLayout;
            if (customLayout == null) {
                customLayout = mediaSessionImpl.getCustomLayout();
            }
            Z1.Y y3 = customLayout;
            Z1.Y mediaButtonPreferences = connectionResultOnConnectOnHandler.mediaButtonPreferences;
            if (mediaButtonPreferences == null) {
                mediaButtonPreferences = mediaSessionImpl.getMediaButtonPreferences();
            }
            Z1.Y y4 = mediaButtonPreferences;
            Z1.Y commandButtonsForMediaItems = mediaSessionImpl.getCommandButtonsForMediaItems();
            SessionCommands sessionCommands = connectionResultOnConnectOnHandler.availableSessionCommands;
            Player.Commands commands = connectionResultOnConnectOnHandler.availablePlayerCommands;
            Player.Commands availableCommands = playerWrapper.getAvailableCommands();
            Bundle extras = mediaSessionImpl.getToken().getExtras();
            Bundle sessionExtras = connectionResultOnConnectOnHandler.sessionExtras;
            if (sessionExtras == null) {
                sessionExtras = mediaSessionImpl.getSessionExtras();
            }
            try {
                ConnectionState connectionState = new ConnectionState(MediaLibraryInfo.VERSION_INT, 4, this, pendingIntent, y3, y4, commandButtonsForMediaItems, sessionCommands, commands, availableCommands, extras, sessionExtras, playerInfoGenerateAndCacheUniqueTrackGroupIds, token);
                if (mediaSessionImpl.isReleased()) {
                    try {
                        iMediaController.onDisconnected(0);
                        return;
                    } catch (RemoteException unused4) {
                        return;
                    }
                }
                iMediaController2 = iMediaController;
                i4 = 0;
                try {
                    iMediaController2.onConnected(sequencedFutureManager.obtainNextSequenceNumber(), iMediaController2 instanceof MediaControllerStub ? connectionState.toBundleInProcess() : connectionState.toBundleForRemoteProcess(controllerInfo.getInterfaceVersion()));
                    i5 = 1;
                } catch (RemoteException unused5) {
                    i5 = 0;
                } catch (Throwable th) {
                    th = th;
                    i5 = i4;
                    if (i5 == 0) {
                        try {
                            iMediaController2.onDisconnected(i4);
                        } catch (RemoteException unused6) {
                        }
                    }
                    throw th;
                }
                if (i5 != 0) {
                    try {
                        mediaSessionImpl.onPostConnectOnHandler(controllerInfo);
                    } catch (Throwable th2) {
                        th = th2;
                        if (i5 == 0) {
                            iMediaController2.onDisconnected(i4);
                        }
                        throw th;
                    }
                }
                if (i5 == 0) {
                    try {
                        iMediaController2.onDisconnected(0);
                    } catch (RemoteException unused7) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                iMediaController2 = iMediaController;
                i4 = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            i4 = 0;
            iMediaController2 = iMediaController;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSessionTaskWithSessionCommand$15(MediaSession.ControllerInfo controllerInfo, SessionCommand sessionCommand, int i4, int i5, SessionTask sessionTask, MediaSessionImpl mediaSessionImpl) {
        if (this.connectedControllersManager.isConnected(controllerInfo)) {
            if (sessionCommand != null) {
                if (!this.connectedControllersManager.isSessionCommandAvailable(controllerInfo, sessionCommand)) {
                    sendSessionResult(controllerInfo, i4, new SessionResult(-4));
                    return;
                }
            } else if (!this.connectedControllersManager.isSessionCommandAvailable(controllerInfo, i5)) {
                sendSessionResult(controllerInfo, i4, new SessionResult(-4));
                return;
            }
            sessionTask.run(mediaSessionImpl, controllerInfo, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flushCommandQueue$64(MediaSession.ControllerInfo controllerInfo) {
        this.connectedControllersManager.flushCommandQueue(controllerInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$getChildren$68(String str, int i4, int i5, MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i6) {
        return mediaLibrarySessionImpl.onGetChildrenOnHandler(controllerInfo, str, i4, i5, libraryParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$getItem$67(String str, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaLibrarySessionImpl.onGetItemOnHandler(controllerInfo, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$getLibraryRoot$66(MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaLibrarySessionImpl.onGetLibraryRootOnHandler(controllerInfo, libraryParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$getSearchResult$70(String str, int i4, int i5, MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i6) {
        return mediaLibrarySessionImpl.onGetSearchResultOnHandler(controllerInfo, str, i4, i5, libraryParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMediaItemsWhenReady$4(MediaSessionImpl mediaSessionImpl, MediaItemPlayerTask mediaItemPlayerTask, MediaSession.ControllerInfo controllerInfo, List list) {
        if (mediaSessionImpl.isReleased()) {
            return;
        }
        mediaItemPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), controllerInfo, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$handleMediaItemsWhenReady$5(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, MediaItemPlayerTask mediaItemPlayerTask, List list) {
        return Util.postOrRunWithCompletion(mediaSessionImpl.getApplicationHandler(), mediaSessionImpl.callWithControllerForCurrentRequestSet(controllerInfo, new RunnableC0447c(mediaSessionImpl, mediaItemPlayerTask, controllerInfo, list, 10)), new SessionResult(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$handleMediaItemsWhenReady$6(SessionTask sessionTask, MediaItemPlayerTask mediaItemPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.isReleased() ? android.support.v4.media.session.b.S(new SessionResult(-100)) : Util.transformFutureAsync((com.google.common.util.concurrent.A) sessionTask.run(mediaSessionImpl, controllerInfo, i4), new C0457h(mediaSessionImpl, controllerInfo, mediaItemPlayerTask, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMediaItemsWithStartPositionWhenReady$7(MediaSessionImpl mediaSessionImpl, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        if (mediaSessionImpl.isReleased()) {
            return;
        }
        mediaItemsWithStartPositionPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), mediaItemsWithStartPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$handleMediaItemsWithStartPositionWhenReady$8(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        return Util.postOrRunWithCompletion(mediaSessionImpl.getApplicationHandler(), mediaSessionImpl.callWithControllerForCurrentRequestSet(controllerInfo, new RunnableC0468m0(mediaSessionImpl, mediaItemsWithStartPositionPlayerTask, mediaItemsWithStartPosition, 5)), new SessionResult(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$handleMediaItemsWithStartPositionWhenReady$9(SessionTask sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.isReleased() ? android.support.v4.media.session.b.S(new SessionResult(-100)) : Util.transformFutureAsync((com.google.common.util.concurrent.A) sessionTask.run(mediaSessionImpl, controllerInfo, i4), new C0457h(mediaSessionImpl, controllerInfo, mediaItemsWithStartPositionPlayerTask, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSessionTaskWhenReady$16(MediaSessionImpl mediaSessionImpl, com.google.common.util.concurrent.G g4, Consumer consumer, com.google.common.util.concurrent.A a3) {
        if (mediaSessionImpl.isReleased()) {
            g4.set(null);
            return;
        }
        try {
            consumer.accept(a3);
            g4.set(null);
        } catch (Throwable th) {
            g4.setException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$onCustomCommand$24(SessionCommand sessionCommand, Bundle bundle, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onCustomCommandOnHandler(controllerInfo, sessionCommand, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playForControllerInfo$19(MediaSession.ControllerInfo controllerInfo, PlayerWrapper playerWrapper) {
        MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
        if (mediaSessionImpl == null || mediaSessionImpl.isReleased()) {
            return;
        }
        mediaSessionImpl.handleMediaControllerPlayRequest(controllerInfo, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$queueSessionTaskWithPlayerCommandForControllerInfo$13(SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return (com.google.common.util.concurrent.A) sessionTask.run(mediaSessionImpl, controllerInfo, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$queueSessionTaskWithPlayerCommandForControllerInfo$14(final MediaSession.ControllerInfo controllerInfo, int i4, final int i5, final MediaSessionImpl mediaSessionImpl, final SessionTask sessionTask) {
        if (!this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, i4)) {
            sendSessionResult(controllerInfo, i5, new SessionResult(-4));
            return;
        }
        int iOnPlayerCommandRequestOnHandler = mediaSessionImpl.onPlayerCommandRequestOnHandler(controllerInfo, i4);
        if (iOnPlayerCommandRequestOnHandler != 0) {
            sendSessionResult(controllerInfo, i5, new SessionResult(iOnPlayerCommandRequestOnHandler));
        } else if (i4 != 27) {
            this.connectedControllersManager.addToCommandQueue(controllerInfo, i4, new ConnectedControllersManager.AsyncCommand() { // from class: androidx.media3.session.P0
                @Override // androidx.media3.session.ConnectedControllersManager.AsyncCommand
                public final com.google.common.util.concurrent.A run() {
                    return MediaSessionStub.lambda$queueSessionTaskWithPlayerCommandForControllerInfo$13(sessionTask, mediaSessionImpl, controllerInfo, i5);
                }
            });
        } else {
            mediaSessionImpl.callWithControllerForCurrentRequestSet(controllerInfo, new RunnableC0476q0(sessionTask, mediaSessionImpl, controllerInfo, i5)).run();
            this.connectedControllersManager.addToCommandQueue(controllerInfo, i4, new O0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$18(IMediaController iMediaController) {
        this.connectedControllersManager.removeController(iMediaController.asBinder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeMediaItem$42(int i4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.removeMediaItem(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeMediaItems$43(int i4, int i5, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.removeMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$replaceMediaItem$46(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, Z1.Y.t(mediaItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$replaceMediaItem$47(int i4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        if (list.size() == 1) {
            playerWrapper.replaceMediaItem(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), (MediaItem) list.get(0));
        } else {
            playerWrapper.replaceMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4 + 1), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$replaceMediaItems$48(Z1.Y y3, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, y3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$replaceMediaItems$49(int i4, int i5, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        playerWrapper.replaceMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i5), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$search$69(String str, MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaLibrarySessionImpl.onSearchOnHandler(controllerInfo, str, libraryParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seekToDefaultPositionWithMediaItemIndex$21(int i4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.seekToDefaultPosition(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seekToWithMediaItemIndex$23(int i4, long j4, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.seekTo(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i4), j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendLibraryResultWhenReady$10(MediaSession.ControllerInfo controllerInfo, int i4, com.google.common.util.concurrent.A a3) {
        LibraryResult libraryResultOfError;
        try {
            libraryResultOfError = (LibraryResult) Assertions.checkNotNull((LibraryResult) a3.get(), "LibraryResult must not be null");
        } catch (InterruptedException e4) {
            e = e4;
            Log.w(TAG, "Library operation failed", e);
            libraryResultOfError = LibraryResult.ofError(-1);
        } catch (CancellationException e5) {
            Log.w(TAG, "Library operation cancelled", e5);
            libraryResultOfError = LibraryResult.ofError(1);
        } catch (ExecutionException e6) {
            e = e6;
            Log.w(TAG, "Library operation failed", e);
            libraryResultOfError = LibraryResult.ofError(-1);
        }
        sendLibraryResult(controllerInfo, i4, libraryResultOfError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$sendLibraryResultWhenReady$11(SessionTask sessionTask, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return handleSessionTaskWhenReady(mediaLibrarySessionImpl, controllerInfo, i4, sessionTask, new M0(controllerInfo, i4, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.common.util.concurrent.A lambda$sendSessionResultSuccess$1(ControllerPlayerTask controllerPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        if (mediaSessionImpl.isReleased()) {
            return com.google.common.util.concurrent.w.f7380e;
        }
        controllerPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), controllerInfo);
        sendSessionResult(controllerInfo, i4, new SessionResult(0));
        return com.google.common.util.concurrent.w.f7380e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public static /* synthetic */ void lambda$sendSessionResultWhenReady$2(MediaSession.ControllerInfo controllerInfo, int i4, com.google.common.util.concurrent.A a3) {
        SessionResult sessionResult;
        int i5;
        try {
            sessionResult = (SessionResult) Assertions.checkNotNull((SessionResult) a3.get(), "SessionResult must not be null");
        } catch (InterruptedException e4) {
            e = e4;
            Log.w(TAG, "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i5 = -6;
            } else {
                i5 = -1;
            }
            sessionResult = new SessionResult(i5);
        } catch (CancellationException e5) {
            Log.w(TAG, "Session operation cancelled", e5);
            sessionResult = new SessionResult(1);
        } catch (ExecutionException e6) {
            e = e6;
            Log.w(TAG, "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i5 = -6;
            } else {
                i5 = -1;
            }
            sessionResult = new SessionResult(i5);
        }
        sendSessionResult(controllerInfo, i4, sessionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$sendSessionResultWhenReady$3(SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return handleSessionTaskWhenReady(mediaSessionImpl, controllerInfo, i4, sessionTask, new M0(controllerInfo, i4, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setMediaItemWithResetPosition$30(MediaItem mediaItem, boolean z3, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, Z1.Y.t(mediaItem), z3 ? -1 : mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex(), z3 ? androidx.media3.common.C.TIME_UNSET : mediaSessionImpl.getPlayerWrapper().getCurrentPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setMediaItemWithStartPosition$29(MediaItem mediaItem, long j4, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, Z1.Y.t(mediaItem), 0, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setMediaItemsWithResetPosition$31(List list, boolean z3, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, list, z3 ? -1 : mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex(), z3 ? androidx.media3.common.C.TIME_UNSET : mediaSessionImpl.getPlayerWrapper().getCurrentPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setMediaItemsWithStartIndex$32(List list, int i4, long j4, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i5) {
        int currentMediaItemIndex = i4 == -1 ? mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex() : i4;
        if (i4 == -1) {
            j4 = mediaSessionImpl.getPlayerWrapper().getCurrentPosition();
        }
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, list, currentMediaItemIndex, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setRating$26(Rating rating, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onSetRatingOnHandler(controllerInfo, rating);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$setRatingWithMediaId$25(String str, Rating rating, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaSessionImpl.onSetRatingOnHandler(controllerInfo, str, rating);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTrackSelectionParameters$65(TrackSelectionParameters trackSelectionParameters, PlayerWrapper playerWrapper) {
        playerWrapper.setTrackSelectionParameters(updateOverridesUsingUniqueTrackGroupIds(trackSelectionParameters));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$subscribe$71(String str, MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaLibrarySessionImpl.onSubscribeOnHandler(controllerInfo, str, libraryParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.common.util.concurrent.A lambda$unsubscribe$72(String str, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return mediaLibrarySessionImpl.onUnsubscribeOnHandler(controllerInfo, str);
    }

    private int maybeCorrectMediaItemIndex(MediaSession.ControllerInfo controllerInfo, PlayerWrapper playerWrapper, int i4) {
        return (playerWrapper.isCommandAvailable(17) && !this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 17) && this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 16)) ? i4 + playerWrapper.getCurrentMediaItemIndex() : i4;
    }

    private <K extends MediaSessionImpl> void queueSessionTaskWithPlayerCommand(IMediaController iMediaController, int i4, int i5, SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
        if (controller != null) {
            queueSessionTaskWithPlayerCommandForControllerInfo(controller, i4, i5, sessionTask);
        }
    }

    private <K extends MediaSessionImpl> void queueSessionTaskWithPlayerCommandForControllerInfo(final MediaSession.ControllerInfo controllerInfo, final int i4, final int i5, final SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.S0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSessionImpl mediaSessionImpl2 = mediaSessionImpl;
                        this.f6782d.lambda$queueSessionTaskWithPlayerCommandForControllerInfo$14(controllerInfo, i5, i4, mediaSessionImpl2, sessionTask);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private static void sendLibraryResult(MediaSession.ControllerInfo controllerInfo, int i4, LibraryResult<?> libraryResult) {
        try {
            ((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).onLibraryResult(i4, libraryResult);
        } catch (RemoteException e4) {
            Log.w(TAG, "Failed to send result to browser " + controllerInfo, e4);
        }
    }

    private static <V, K extends MediaLibrarySessionImpl> SessionTask<com.google.common.util.concurrent.A, K> sendLibraryResultWhenReady(SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        return new T0(sessionTask, 0);
    }

    private static void sendSessionResult(MediaSession.ControllerInfo controllerInfo, int i4, SessionResult sessionResult) {
        try {
            ((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).onSessionResult(i4, sessionResult);
        } catch (RemoteException e4) {
            Log.w(TAG, "Failed to send result to controller " + controllerInfo, e4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static <K extends MediaSessionImpl> SessionTask<com.google.common.util.concurrent.A, K> sendSessionResultSuccess(Consumer<PlayerWrapper> consumer) {
        return sendSessionResultSuccess((ControllerPlayerTask) new C0450d0(9, consumer));
    }

    private static <K extends MediaSessionImpl> SessionTask<com.google.common.util.concurrent.A, K> sendSessionResultWhenReady(SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        return new T0(sessionTask, 1);
    }

    private TrackSelectionParameters updateOverridesUsingUniqueTrackGroupIds(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters.overrides.isEmpty()) {
            return trackSelectionParameters;
        }
        TrackSelectionParameters.Builder builderClearOverrides = trackSelectionParameters.buildUpon().clearOverrides();
        Z1.O0 it = trackSelectionParameters.overrides.values().iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            TrackGroup trackGroup = (TrackGroup) ((Z1.y0) this.trackGroupIdMap).f5533k.get(trackSelectionOverride.mediaTrackGroup.id);
            if (trackGroup == null || trackSelectionOverride.mediaTrackGroup.length != trackGroup.length) {
                builderClearOverrides.addOverride(trackSelectionOverride);
            } else {
                builderClearOverrides.addOverride(new TrackSelectionOverride(trackGroup, trackSelectionOverride.trackIndices));
            }
        }
        return builderClearOverrides.build();
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItem(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new N0(MediaItem.fromBundle(bundle), 2), new T(15))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemWithIndex(IMediaController iMediaController, int i4, int i5, Bundle bundle) {
        if (iMediaController == null || bundle == null || i5 < 0) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new N0(MediaItem.fromBundle(bundle), 0), new L0(this, i5, 1))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItems(IMediaController iMediaController, int i4, IBinder iBinder) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new C0484u0(6, BundleCollectionUtil.fromBundleList(new T(24), BundleListRetriever.getList(iBinder))), new T(13))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemsWithIndex(IMediaController iMediaController, int i4, int i5, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i5 < 0) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new C0484u0(5, BundleCollectionUtil.fromBundleList(new T(24), BundleListRetriever.getList(iBinder))), new L0(this, i5, 3))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void clearMediaItems(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultSuccess(new T(19)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void connect(IMediaController iMediaController, MediaSession.ControllerInfo controllerInfo) {
        if (iMediaController == null || controllerInfo == null) {
            return;
        }
        MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
        if (mediaSessionImpl == null || mediaSessionImpl.isReleased()) {
            try {
                iMediaController.onDisconnected(0);
            } catch (RemoteException unused) {
            }
        } else {
            this.pendingControllers.add(controllerInfo);
            Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new RunnableC0447c(this, controllerInfo, mediaSessionImpl, iMediaController, 9));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void decreaseDeviceVolume(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 26, sendSessionResultSuccess(new T(14)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void decreaseDeviceVolumeWithFlags(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 34, sendSessionResultSuccess(new C0451e(i5, 8)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void flushCommandQueue(IMediaController iMediaController) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller != null) {
                    Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new RunnableC0453f(this, controller, 13));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public PlayerInfo generateAndCacheUniqueTrackGroupIds(PlayerInfo playerInfo) {
        Z1.Y groups = playerInfo.currentTracks.getGroups();
        Z1.V vN = Z1.Y.n();
        Z1.P p4 = new Z1.P(4);
        for (int i4 = 0; i4 < groups.size(); i4++) {
            Tracks.Group group = (Tracks.Group) groups.get(i4);
            TrackGroup mediaTrackGroup = group.getMediaTrackGroup();
            String strGenerateUniqueTrackGroupId = (String) this.trackGroupIdMap.get(mediaTrackGroup);
            if (strGenerateUniqueTrackGroupId == null) {
                strGenerateUniqueTrackGroupId = generateUniqueTrackGroupId(mediaTrackGroup);
            }
            p4.g(mediaTrackGroup, strGenerateUniqueTrackGroupId);
            vN.c(group.copyWithId(strGenerateUniqueTrackGroupId));
        }
        this.trackGroupIdMap = p4.c();
        PlayerInfo playerInfoCopyWithCurrentTracks = playerInfo.copyWithCurrentTracks(new Tracks(vN.h()));
        if (playerInfoCopyWithCurrentTracks.trackSelectionParameters.overrides.isEmpty()) {
            return playerInfoCopyWithCurrentTracks;
        }
        TrackSelectionParameters.Builder builderClearOverrides = playerInfoCopyWithCurrentTracks.trackSelectionParameters.buildUpon().clearOverrides();
        Z1.O0 it = playerInfoCopyWithCurrentTracks.trackSelectionParameters.overrides.values().iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            TrackGroup trackGroup = trackSelectionOverride.mediaTrackGroup;
            String str = (String) this.trackGroupIdMap.get(trackGroup);
            if (str != null) {
                builderClearOverrides.addOverride(new TrackSelectionOverride(trackGroup.copyWithId(str), trackSelectionOverride.trackIndices));
            } else {
                builderClearOverrides.addOverride(trackSelectionOverride);
            }
        }
        return playerInfoCopyWithCurrentTracks.copyWithTrackSelectionParameters(builderClearOverrides.build());
    }

    @Override // androidx.media3.session.IMediaSession
    public void getChildren(IMediaController iMediaController, int i4, String str, int i5, int i6, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getChildren(): Ignoring empty parentId");
            return;
        }
        if (i5 < 0) {
            Log.w(TAG, "getChildren(): Ignoring negative page");
            return;
        }
        if (i6 < 1) {
            Log.w(TAG, "getChildren(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            libraryParamsFromBundle = null;
        } else {
            try {
                libraryParamsFromBundle = MediaLibraryService.LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e4);
                return;
            }
        }
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_GET_CHILDREN, sendLibraryResultWhenReady(new K0(str, i5, i6, libraryParamsFromBundle, 0)));
    }

    public ConnectedControllersManager<IBinder> getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    @Override // androidx.media3.session.IMediaSession
    public void getItem(IMediaController iMediaController, int i4, String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getItem(): Ignoring empty mediaId");
        } else {
            dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_GET_ITEM, sendLibraryResultWhenReady(new J0(str, 1)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void getLibraryRoot(IMediaController iMediaController, int i4, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (bundle == null) {
            libraryParamsFromBundle = null;
        } else {
            try {
                libraryParamsFromBundle = MediaLibraryService.LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e4);
                return;
            }
        }
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, 50000, sendLibraryResultWhenReady(new C0450d0(8, libraryParamsFromBundle)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void getSearchResult(IMediaController iMediaController, int i4, String str, int i5, int i6, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getSearchResult(): Ignoring empty query");
            return;
        }
        if (i5 < 0) {
            Log.w(TAG, "getSearchResult(): Ignoring negative page");
            return;
        }
        if (i6 < 1) {
            Log.w(TAG, "getSearchResult(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            libraryParamsFromBundle = null;
        } else {
            try {
                libraryParamsFromBundle = MediaLibraryService.LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e4);
                return;
            }
        }
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, sendLibraryResultWhenReady(new K0(str, i5, i6, libraryParamsFromBundle, 1)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void increaseDeviceVolume(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 26, sendSessionResultSuccess(new T(7)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void increaseDeviceVolumeWithFlags(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 34, sendSessionResultSuccess(new C0451e(i5, 9)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItem(IMediaController iMediaController, int i4, int i5, int i6) {
        if (iMediaController == null || i5 < 0 || i6 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultSuccess(new C0471o(i5, i6, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItems(IMediaController iMediaController, int i4, final int i5, final int i6, final int i7) {
        if (iMediaController == null || i5 < 0 || i6 < i5 || i7 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultSuccess((Consumer<PlayerWrapper>) new Consumer() { // from class: androidx.media3.session.Q0
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                ((PlayerWrapper) obj).moveMediaItems(i5, i6, i7);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public void onControllerResult(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            SessionResult sessionResultFromBundle = SessionResult.fromBundle(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                SequencedFutureManager sequencedFutureManager = this.connectedControllersManager.getSequencedFutureManager(iMediaController.asBinder());
                if (sequencedFutureManager == null) {
                    return;
                }
                sequencedFutureManager.setFutureResult(i4, sessionResultFromBundle);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void onCustomCommand(IMediaController iMediaController, int i4, Bundle bundle, Bundle bundle2) {
        if (iMediaController == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            SessionCommand sessionCommandFromBundle = SessionCommand.fromBundle(bundle);
            dispatchSessionTaskWithSessionCommand(iMediaController, i4, sessionCommandFromBundle, sendSessionResultWhenReady(new C0490x0(2, sessionCommandFromBundle, bundle2)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void pause(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        pauseForControllerInfo(controller, i4);
    }

    public void pauseForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 1, sendSessionResultSuccess(new T(5)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void play(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        playForControllerInfo(controller, i4);
    }

    public void playForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 1, sendSessionResultSuccess(new C0459i(this, controllerInfo, 17)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void prepare(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 2, sendSessionResultSuccess(new T(17)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void release() {
        Iterator it = this.connectedControllersManager.getConnectedControllers().iterator();
        while (it.hasNext()) {
            MediaSession.ControllerCb controllerCb = ((MediaSession.ControllerInfo) it.next()).getControllerCb();
            if (controllerCb != null) {
                try {
                    controllerCb.onDisconnected(0);
                } catch (RemoteException unused) {
                }
            }
        }
        Iterator<MediaSession.ControllerInfo> it2 = this.pendingControllers.iterator();
        while (it2.hasNext()) {
            MediaSession.ControllerCb controllerCb2 = it2.next().getControllerCb();
            if (controllerCb2 != null) {
                try {
                    controllerCb2.onDisconnected(0);
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItem(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null || i5 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultSuccess(new L0(this, i5, 4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItems(IMediaController iMediaController, int i4, int i5, int i6) {
        if (iMediaController == null || i5 < 0 || i6 < i5) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultSuccess(new I0(this, i5, i6)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void replaceMediaItem(IMediaController iMediaController, int i4, int i5, Bundle bundle) {
        if (iMediaController == null || bundle == null || i5 < 0) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new N0(MediaItem.fromBundle(bundle), 1), new L0(this, i5, 2))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void replaceMediaItems(IMediaController iMediaController, int i4, int i5, int i6, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i5 < 0 || i6 < i5) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new C0484u0(4, BundleCollectionUtil.fromBundleList(new T(24), BundleListRetriever.getList(iBinder))), new I0(this, i5, i6))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void search(IMediaController iMediaController, int i4, String str, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "search(): Ignoring empty query");
            return;
        }
        if (bundle == null) {
            libraryParamsFromBundle = null;
        } else {
            try {
                libraryParamsFromBundle = MediaLibraryService.LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e4);
                return;
            }
        }
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, sendLibraryResultWhenReady(new U0(str, 1, libraryParamsFromBundle)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekBack(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        seekBackForControllerInfo(controller, i4);
    }

    public void seekBackForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 11, sendSessionResultSuccess(new T(8)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekForward(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        seekForwardForControllerInfo(controller, i4);
    }

    public void seekForwardForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 12, sendSessionResultSuccess(new T(11)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekTo(IMediaController iMediaController, int i4, long j4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 5, sendSessionResultSuccess(new B0(j4, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPosition(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 4, sendSessionResultSuccess(new T(18)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null || i5 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 10, sendSessionResultSuccess(new L0(this, i5, 0)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNext(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        seekToNextForControllerInfo(controller, i4);
    }

    public void seekToNextForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 9, sendSessionResultSuccess(new T(12)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNextMediaItem(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 8, sendSessionResultSuccess(new T(6)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPrevious(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        seekToPreviousForControllerInfo(controller, i4);
    }

    public void seekToPreviousForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 7, sendSessionResultSuccess(new T(9)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPreviousMediaItem(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 6, sendSessionResultSuccess(new T(10)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToWithMediaItemIndex(IMediaController iMediaController, int i4, int i5, long j4) {
        if (iMediaController == null || i5 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 10, sendSessionResultSuccess(new S(i5, j4, this)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setAudioAttributes(IMediaController iMediaController, int i4, Bundle bundle, boolean z3) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 35, sendSessionResultSuccess(new C0448c0(2, AudioAttributes.fromBundle(bundle), z3)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for AudioAttributes", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceMuted(IMediaController iMediaController, int i4, boolean z3) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 26, sendSessionResultSuccess(new L(z3, 5)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceMutedWithFlags(IMediaController iMediaController, int i4, boolean z3, int i5) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 34, sendSessionResultSuccess(new C0(z3, i5, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceVolume(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null || i5 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 25, sendSessionResultSuccess(new C0451e(i5, 11)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceVolumeWithFlags(IMediaController iMediaController, int i4, int i5, int i6) {
        if (iMediaController == null || i5 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 33, sendSessionResultSuccess(new C0471o(i5, i6, 1)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItem(IMediaController iMediaController, int i4, Bundle bundle) {
        setMediaItemWithResetPosition(iMediaController, i4, bundle, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithResetPosition(IMediaController iMediaController, int i4, Bundle bundle, boolean z3) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new C0448c0(1, MediaItem.fromBundle(bundle), z3), new T(4))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithStartPosition(IMediaController iMediaController, int i4, Bundle bundle, long j4) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new A(MediaItem.fromBundle(bundle), j4), new T(4))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItems(IMediaController iMediaController, int i4, IBinder iBinder) {
        setMediaItemsWithResetPosition(iMediaController, i4, iBinder, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithResetPosition(IMediaController iMediaController, int i4, IBinder iBinder, boolean z3) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new C0448c0(3, BundleCollectionUtil.fromBundleList(new T(24), BundleListRetriever.getList(iBinder)), z3), new T(4))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithStartIndex(IMediaController iMediaController, int i4, IBinder iBinder, int i5, long j4) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        if (i5 == -1 || i5 >= 0) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i4, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new S(i5, j4, BundleCollectionUtil.fromBundleList(new T(24), BundleListRetriever.getList(iBinder))), new T(4))));
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e4);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlayWhenReady(IMediaController iMediaController, int i4, boolean z3) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 1, sendSessionResultSuccess(new L(z3, 4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackParameters(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 13, sendSessionResultSuccess(new C0492z(3, PlaybackParameters.fromBundle(bundle))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for PlaybackParameters", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackSpeed(IMediaController iMediaController, int i4, float f4) {
        if (iMediaController == null || f4 <= 0.0f) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 13, sendSessionResultSuccess(new U(f4, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaylistMetadata(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 19, sendSessionResultSuccess(new B(3, MediaMetadata.fromBundle(bundle))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaMetadata", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRating(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_SESSION_SET_RATING, sendSessionResultWhenReady(new C0450d0(6, Rating.fromBundle(bundle))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for Rating", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRatingWithMediaId(IMediaController iMediaController, int i4, String str, Bundle bundle) {
        if (iMediaController == null || str == null || bundle == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "setRatingWithMediaId(): Ignoring empty mediaId");
            return;
        }
        try {
            dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_SESSION_SET_RATING, sendSessionResultWhenReady(new C0459i(str, Rating.fromBundle(bundle))));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for Rating", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRepeatMode(IMediaController iMediaController, int i4, int i5) {
        if (iMediaController == null) {
            return;
        }
        if (i5 == 2 || i5 == 0 || i5 == 1) {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 15, sendSessionResultSuccess(new C0451e(i5, 10)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setShuffleModeEnabled(IMediaController iMediaController, int i4, boolean z3) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 14, sendSessionResultSuccess(new L(z3, 6)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setTrackSelectionParameters(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i4, 29, sendSessionResultSuccess(new C0459i(this, TrackSelectionParameters.fromBundle(bundle), 16)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for TrackSelectionParameters", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVideoSurface(IMediaController iMediaController, int i4, Surface surface) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 27, sendSessionResultSuccess((Consumer<PlayerWrapper>) new C0450d0(7, surface)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVolume(IMediaController iMediaController, int i4, float f4) {
        if (iMediaController == null || f4 < 0.0f || f4 > 1.0f) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i4, 24, sendSessionResultSuccess(new U(f4, 3)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void stop(IMediaController iMediaController, int i4) {
        MediaSession.ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        stopForControllerInfo(controller, i4);
    }

    public void stopForControllerInfo(MediaSession.ControllerInfo controllerInfo, int i4) {
        queueSessionTaskWithPlayerCommandForControllerInfo(controllerInfo, i4, 3, sendSessionResultSuccess(new T(16)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void subscribe(IMediaController iMediaController, int i4, String str, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "subscribe(): Ignoring empty parentId");
            return;
        }
        if (bundle == null) {
            libraryParamsFromBundle = null;
        } else {
            try {
                libraryParamsFromBundle = MediaLibraryService.LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e4);
                return;
            }
        }
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_SUBSCRIBE, sendLibraryResultWhenReady(new U0(str, 0, libraryParamsFromBundle)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void unsubscribe(IMediaController iMediaController, int i4, String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "unsubscribe(): Ignoring empty parentId");
        } else {
            dispatchSessionTaskWithSessionCommand(iMediaController, i4, SessionCommand.COMMAND_CODE_LIBRARY_UNSUBSCRIBE, sendLibraryResultWhenReady(new J0(str, 0)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i4, SessionCommand sessionCommand, SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i4, sessionCommand, 0, sessionTask);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static <K extends MediaSessionImpl> SessionTask<com.google.common.util.concurrent.A, K> sendSessionResultSuccess(ControllerPlayerTask controllerPlayerTask) {
        return new C0450d0(10, controllerPlayerTask);
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, final int i4, final SessionCommand sessionCommand, final int i5, final SessionTask<com.google.common.util.concurrent.A, K> sessionTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                final MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller == null) {
                    return;
                }
                Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new Runnable() { // from class: androidx.media3.session.R0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSessionImpl mediaSessionImpl2 = mediaSessionImpl;
                        this.f6772d.lambda$dispatchSessionTaskWithSessionCommand$15(controller, sessionCommand, i4, i5, sessionTask, mediaSessionImpl2);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void connect(IMediaController iMediaController, int i4, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            ConnectionRequest connectionRequestFromBundle = ConnectionRequest.fromBundle(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = connectionRequestFromBundle.pid;
            }
            try {
                MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(connectionRequestFromBundle.packageName, callingPid, callingUid);
                connect(iMediaController, new MediaSession.ControllerInfo(remoteUserInfo, connectionRequestFromBundle.libraryVersion, connectionRequestFromBundle.controllerInterfaceVersion, this.sessionManager.isTrustedForMediaControl(remoteUserInfo), new Controller2Cb(iMediaController, connectionRequestFromBundle.controllerInterfaceVersion), connectionRequestFromBundle.connectionHints, connectionRequestFromBundle.maxCommandsForMediaItems));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for ConnectionRequest", e4);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void release(IMediaController iMediaController, int i4) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new RunnableC0453f(this, iMediaController, 12));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
