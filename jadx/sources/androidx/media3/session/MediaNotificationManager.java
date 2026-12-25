package androidx.media3.session;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class MediaNotificationManager {
    private static final String TAG = "MediaNtfMng";
    private final MediaNotification.ActionFactory actionFactory;
    private MediaNotification mediaNotification;
    private final MediaNotification.Provider mediaNotificationProvider;
    private final MediaSessionService mediaSessionService;
    private final androidx.core.app.C notificationManagerCompat;
    private final Intent startSelfIntent;
    private int totalNotificationCount;
    private final Executor mainExecutor = new ExecutorC0467m(2, new Handler(Looper.getMainLooper()));
    private final Map<MediaSession, com.google.common.util.concurrent.A> controllerMap = new HashMap();
    private boolean startedInForeground = false;

    public static class Api24 {
        private Api24() {
        }

        public static void stopForeground(MediaSessionService mediaSessionService, boolean z3) {
            mediaSessionService.stopForeground(z3 ? 1 : 2);
        }
    }

    public static final class MediaControllerListener implements MediaController.Listener, Player.Listener {
        private final MediaSessionService mediaSessionService;
        private final MediaSession session;

        public MediaControllerListener(MediaSessionService mediaSessionService, MediaSession mediaSession) {
            this.mediaSessionService = mediaSessionService;
            this.session = mediaSession;
        }

        @Override // androidx.media3.session.MediaController.Listener
        public void onAvailableSessionCommandsChanged(MediaController mediaController, SessionCommands sessionCommands) {
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
        }

        public void onConnected(boolean z3) {
            if (z3) {
                this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            }
        }

        @Override // androidx.media3.session.MediaController.Listener
        public void onDisconnected(MediaController mediaController) {
            if (this.mediaSessionService.isSessionAdded(this.session)) {
                this.mediaSessionService.removeSession(this.session);
            }
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onEvents(Player player, Player.Events events) {
            if (events.containsAny(4, 5, 14, 0)) {
                this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            }
        }

        @Override // androidx.media3.session.MediaController.Listener
        public void onMediaButtonPreferencesChanged(MediaController mediaController, List<CommandButton> list) {
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
        }
    }

    public MediaNotificationManager(MediaSessionService mediaSessionService, MediaNotification.Provider provider, MediaNotification.ActionFactory actionFactory) {
        this.mediaSessionService = mediaSessionService;
        this.mediaNotificationProvider = provider;
        this.actionFactory = actionFactory;
        this.notificationManagerCompat = new androidx.core.app.C(mediaSessionService);
        this.startSelfIntent = new Intent(mediaSessionService, mediaSessionService.getClass());
    }

    private MediaController getConnectedControllerForSession(MediaSession mediaSession) {
        com.google.common.util.concurrent.A a3 = this.controllerMap.get(mediaSession);
        if (a3 == null || !a3.isDone()) {
            return null;
        }
        try {
            return (MediaController) android.support.v4.media.session.b.N(a3);
        } catch (ExecutionException e4) {
            throw new IllegalStateException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSession$1(com.google.common.util.concurrent.A a3, MediaControllerListener mediaControllerListener, MediaSession mediaSession) {
        try {
            MediaController mediaController = (MediaController) a3.get(0L, TimeUnit.MILLISECONDS);
            mediaControllerListener.onConnected(shouldShowNotification(mediaSession));
            mediaController.addListener(mediaControllerListener);
        } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
            this.mediaSessionService.removeSession(mediaSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCustomAction$3(MediaSession mediaSession, String str, Bundle bundle, MediaController mediaController) {
        if (this.mediaNotificationProvider.handleCustomCommand(mediaSession, str, bundle)) {
            return;
        }
        this.mainExecutor.execute(new RunnableC0447c(this, mediaController, str, bundle, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNotification$5(int i4, MediaSession mediaSession, MediaNotification mediaNotification) {
        this.mainExecutor.execute(new RunnableC0476q0(i4, 0, this, mediaSession, mediaNotification));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNotification$7(MediaSession mediaSession, Z1.Y y3, MediaNotification.Provider.Callback callback, boolean z3) {
        this.mainExecutor.execute(new RunnableC0478r0(this, mediaSession, this.mediaNotificationProvider.createNotification(mediaSession, y3, this.actionFactory, callback), z3));
    }

    private void maybeStopForegroundService(boolean z3) {
        MediaNotification mediaNotification;
        List<MediaSession> sessions = this.mediaSessionService.getSessions();
        for (int i4 = 0; i4 < sessions.size(); i4++) {
            if (shouldRunInForeground(sessions.get(i4), false)) {
                return;
            }
        }
        stopForeground(z3);
        if (!z3 || (mediaNotification = this.mediaNotification) == null) {
            return;
        }
        this.notificationManagerCompat.f5896b.cancel(null, mediaNotification.notificationId);
        this.totalNotificationCount++;
        this.mediaNotification = null;
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$updateNotification$4(ILandroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onNotificationUpdated, reason: merged with bridge method [inline-methods] */
    public void lambda$updateNotification$4(int i4, MediaSession mediaSession, MediaNotification mediaNotification) {
        if (i4 == this.totalNotificationCount) {
            lambda$updateNotification$6(mediaSession, mediaNotification, shouldRunInForeground(mediaSession, false));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$onCustomAction$2(Landroidx/media3/session/MediaController;Ljava/lang/String;Landroid/os/Bundle;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendCustomCommandIfCommandIsAvailable, reason: merged with bridge method [inline-methods] */
    public void lambda$onCustomAction$2(MediaController mediaController, final String str, Bundle bundle) {
        SessionCommand sessionCommand;
        Z1.O0 o0L = mediaController.getAvailableSessionCommands().commands.iterator();
        while (true) {
            if (!o0L.hasNext()) {
                sessionCommand = null;
                break;
            }
            sessionCommand = (SessionCommand) o0L.next();
            if (sessionCommand.commandCode == 0 && sessionCommand.customAction.equals(str)) {
                break;
            }
        }
        if (sessionCommand == null || !mediaController.getAvailableSessionCommands().contains(sessionCommand)) {
            return;
        }
        android.support.v4.media.session.b.t(mediaController.sendCustomCommand(new SessionCommand(str, bundle), Bundle.EMPTY), new com.google.common.util.concurrent.t() { // from class: androidx.media3.session.MediaNotificationManager.1
            @Override // com.google.common.util.concurrent.t
            public void onFailure(Throwable th) {
                Log.w(MediaNotificationManager.TAG, "custom command " + str + " produced an error: " + th.getMessage(), th);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: onSuccess(Ljava/lang/Object;)V */
            @Override // com.google.common.util.concurrent.t
            public void onSuccess(SessionResult sessionResult) {
            }
        }, com.google.common.util.concurrent.s.f7375d);
    }

    private boolean shouldShowNotification(MediaSession mediaSession) {
        MediaController connectedControllerForSession = getConnectedControllerForSession(mediaSession);
        return (connectedControllerForSession == null || connectedControllerForSession.getCurrentTimeline().isEmpty() || connectedControllerForSession.getPlaybackState() == 1) ? false : true;
    }

    @SuppressLint({"InlinedApi"})
    private void startForeground(MediaNotification mediaNotification) {
        this.mediaSessionService.startForegroundService(this.startSelfIntent);
        Util.setForegroundServiceNotification(this.mediaSessionService, mediaNotification.notificationId, mediaNotification.notification, 2, "mediaPlayback");
        this.startedInForeground = true;
    }

    private void stopForeground(boolean z3) {
        if (Util.SDK_INT >= 24) {
            Api24.stopForeground(this.mediaSessionService, z3);
        } else {
            this.mediaSessionService.stopForeground(z3);
        }
        this.startedInForeground = false;
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$updateNotification$6(Landroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;Z)V */
    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: updateNotificationInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$updateNotification$6(MediaSession mediaSession, MediaNotification mediaNotification, boolean z3) {
        mediaNotification.notification.extras.putParcelable("android.mediaSession", (android.media.session.MediaSession.Token) mediaSession.getSessionCompat().getSessionToken().getToken());
        this.mediaNotification = mediaNotification;
        if (z3) {
            startForeground(mediaNotification);
            return;
        }
        androidx.core.app.C c4 = this.notificationManagerCompat;
        int i4 = mediaNotification.notificationId;
        Notification notification = mediaNotification.notification;
        c4.getClass();
        Bundle bundle = notification.extras;
        NotificationManager notificationManager = c4.f5896b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i4, notification);
        } else {
            androidx.core.app.y yVar = new androidx.core.app.y(c4.f5895a.getPackageName(), i4, notification);
            synchronized (androidx.core.app.C.f5893f) {
                try {
                    if (androidx.core.app.C.f5894g == null) {
                        androidx.core.app.C.f5894g = new androidx.core.app.B(c4.f5895a.getApplicationContext());
                    }
                    androidx.core.app.C.f5894g.f5887e.obtainMessage(0, yVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            notificationManager.cancel(null, i4);
        }
        maybeStopForegroundService(false);
    }

    public void addSession(MediaSession mediaSession) {
        if (this.controllerMap.containsKey(mediaSession)) {
            return;
        }
        MediaControllerListener mediaControllerListener = new MediaControllerListener(this.mediaSessionService, mediaSession);
        Bundle bundle = new Bundle();
        bundle.putBoolean(MediaController.KEY_MEDIA_NOTIFICATION_CONTROLLER_FLAG, true);
        com.google.common.util.concurrent.A aBuildAsync = new MediaController.Builder(this.mediaSessionService, mediaSession.getToken()).setConnectionHints(bundle).setListener(mediaControllerListener).setApplicationLooper(Looper.getMainLooper()).buildAsync();
        this.controllerMap.put(mediaSession, aBuildAsync);
        aBuildAsync.addListener(new RunnableC0447c(this, aBuildAsync, mediaControllerListener, mediaSession, 5), this.mainExecutor);
    }

    public boolean isStartedInForeground() {
        return this.startedInForeground;
    }

    public void onCustomAction(MediaSession mediaSession, String str, Bundle bundle) {
        MediaController connectedControllerForSession = getConnectedControllerForSession(mediaSession);
        if (connectedControllerForSession == null) {
            return;
        }
        Util.postOrRun(new Handler(mediaSession.getPlayer().getApplicationLooper()), new RunnableC0443a(this, mediaSession, str, bundle, connectedControllerForSession, 3));
    }

    public void removeSession(MediaSession mediaSession) {
        com.google.common.util.concurrent.A aRemove = this.controllerMap.remove(mediaSession);
        if (aRemove != null) {
            MediaController.releaseFuture(aRemove);
        }
    }

    public boolean shouldRunInForeground(MediaSession mediaSession, boolean z3) {
        MediaController connectedControllerForSession = getConnectedControllerForSession(mediaSession);
        return connectedControllerForSession != null && (connectedControllerForSession.getPlayWhenReady() || z3) && (connectedControllerForSession.getPlaybackState() == 3 || connectedControllerForSession.getPlaybackState() == 2);
    }

    public void updateNotification(MediaSession mediaSession, boolean z3) {
        MediaController mediaController;
        Z1.Y mediaButtonPreferences;
        if (!this.mediaSessionService.isSessionAdded(mediaSession) || !shouldShowNotification(mediaSession)) {
            maybeStopForegroundService(true);
            return;
        }
        int i4 = this.totalNotificationCount + 1;
        this.totalNotificationCount = i4;
        com.google.common.util.concurrent.A a3 = this.controllerMap.get(mediaSession);
        if (a3 == null || !a3.isDone()) {
            mediaController = null;
        } else {
            try {
                mediaController = (MediaController) android.support.v4.media.session.b.N(a3);
            } catch (ExecutionException unused) {
                mediaController = null;
            }
        }
        if (mediaController != null) {
            mediaButtonPreferences = mediaController.getMediaButtonPreferences();
        } else {
            Z1.W w3 = Z1.Y.f5444e;
            mediaButtonPreferences = Z1.z0.f5540h;
        }
        Z1.Y y3 = mediaButtonPreferences;
        Util.postOrRun(new Handler(mediaSession.getPlayer().getApplicationLooper()), new RunnableC0480s0(this, mediaSession, y3, new P(this, i4, mediaSession), z3, 0));
    }
}
