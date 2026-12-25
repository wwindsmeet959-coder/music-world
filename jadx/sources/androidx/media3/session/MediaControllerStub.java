package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.common.Player;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class MediaControllerStub extends IMediaController.Stub {
    private static final String TAG = "MediaControllerStub";
    public static final int VERSION_INT = 7;
    private final WeakReference<MediaControllerImplBase> controller;

    public interface ControllerTask<T extends MediaControllerImplBase> {
        void run(T t4);
    }

    public MediaControllerStub(MediaControllerImplBase mediaControllerImplBase) {
        this.controller = new WeakReference<>(mediaControllerImplBase);
    }

    private <T extends MediaControllerImplBase> void dispatchControllerTaskOnHandler(ControllerTask<T> controllerTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            Util.postOrRun(mediaControllerImplBase.getInstance().applicationHandler, new RunnableC0453f(mediaControllerImplBase, controllerTask, 2));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private int getSessionInterfaceVersion() {
        SessionToken connectedToken;
        MediaControllerImplBase mediaControllerImplBase = this.controller.get();
        if (mediaControllerImplBase == null || (connectedToken = mediaControllerImplBase.getConnectedToken()) == null) {
            return -1;
        }
        return connectedToken.getInterfaceVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dispatchControllerTaskOnHandler$16(MediaControllerImplBase mediaControllerImplBase, ControllerTask controllerTask) {
        if (mediaControllerImplBase.isReleased()) {
            return;
        }
        controllerTask.run(mediaControllerImplBase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDisconnected$1(MediaControllerImplBase mediaControllerImplBase) {
        MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
        MediaController mediaControllerImplBase3 = mediaControllerImplBase.getInstance();
        Objects.requireNonNull(mediaControllerImplBase3);
        mediaControllerImplBase2.runOnApplicationLooper(new I(2, mediaControllerImplBase3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CommandButton lambda$onSetCustomLayout$2(int i4, Bundle bundle) {
        return CommandButton.fromBundle(bundle, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CommandButton lambda$onSetMediaButtonPreferences$4(int i4, Bundle bundle) {
        return CommandButton.fromBundle(bundle, i4);
    }

    private <T> void setControllerFutureResult(int i4, T t4) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            mediaControllerImplBase.setFutureResult(i4, t4);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public void destroy() {
        this.controller.clear();
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromPlayer(int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new C0456g0(Player.Commands.fromBundle(bundle)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for Commands", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromSession(int i4, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            try {
                dispatchControllerTaskOnHandler(new C0460i0(SessionCommands.fromBundle(bundle), Player.Commands.fromBundle(bundle2)));
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for Commands", e4);
            }
        } catch (RuntimeException e5) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommands", e5);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onChildrenChanged(int i4, String str, int i5, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i5 < 0) {
            B.j.v("onChildrenChanged(): Ignoring negative itemCount: ", TAG, i5);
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
        dispatchControllerTaskOnHandler(new C0454f0(i5, str, 1, libraryParamsFromBundle));
    }

    @Override // androidx.media3.session.IMediaController
    public void onConnected(int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new C0450d0(0, ConnectionState.fromBundle(bundle)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Malformed Bundle for ConnectionResult. Disconnected from the session.", e4);
            onDisconnected(i4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onCustomCommand(int i4, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            Log.w(TAG, "Ignoring custom command with null args.");
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new P(i4, SessionCommand.fromBundle(bundle), bundle2));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onDisconnected(int i4) {
        dispatchControllerTaskOnHandler(new T(2));
    }

    @Override // androidx.media3.session.IMediaController
    public void onError(int i4, Bundle bundle) {
        try {
            dispatchControllerTaskOnHandler(new C0458h0(i4, SessionError.fromBundle(bundle), 0));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionError", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onExtrasChanged(int i4, Bundle bundle) {
        if (bundle == null) {
            Log.w(TAG, "Ignoring null Bundle for extras");
        } else {
            dispatchControllerTaskOnHandler(new C0462j0(0, bundle));
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onLibraryResult(int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i4, LibraryResult.fromUnknownBundle(bundle));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for LibraryResult", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onPeriodicSessionPositionInfoChanged(int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new C0450d0(1, SessionPositionInfo.fromBundle(bundle)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionPositionInfo", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    @Deprecated
    public void onPlayerInfoChanged(int i4, Bundle bundle, boolean z3) {
        onPlayerInfoChangedWithExclusions(i4, bundle, new PlayerInfo.BundlingExclusions(z3, true).toBundle());
    }

    @Override // androidx.media3.session.IMediaController
    public void onPlayerInfoChangedWithExclusions(int i4, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            try {
                dispatchControllerTaskOnHandler(new C0459i(PlayerInfo.fromBundle(bundle, sessionInterfaceVersion), PlayerInfo.BundlingExclusions.fromBundle(bundle2), 12));
            } catch (RuntimeException e4) {
                Log.w(TAG, "Ignoring malformed Bundle for BundlingExclusions", e4);
            }
        } catch (RuntimeException e5) {
            Log.w(TAG, "Ignoring malformed Bundle for PlayerInfo", e5);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onRenderedFirstFrame(int i4) {
        dispatchControllerTaskOnHandler(new T(1));
    }

    @Override // androidx.media3.session.IMediaController
    public void onSearchResultChanged(int i4, String str, int i5, Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParamsFromBundle;
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i5 < 0) {
            B.j.v("onSearchResultChanged(): Ignoring negative itemCount: ", TAG, i5);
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
        dispatchControllerTaskOnHandler(new C0454f0(i5, str, 0, libraryParamsFromBundle));
    }

    @Override // androidx.media3.session.IMediaController
    public void onSessionActivityChanged(int i4, PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Log.w(TAG, "Ignoring null session activity intent");
        } else {
            dispatchControllerTaskOnHandler(new C0458h0(i4, pendingIntent, 1));
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSessionResult(int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i4, SessionResult.fromBundle(bundle));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSetCustomLayout(int i4, List<Bundle> list) {
        if (list == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            dispatchControllerTaskOnHandler(new C0452e0(i4, 0, BundleCollectionUtil.fromBundleList(new C0451e(sessionInterfaceVersion, 5), list)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for CommandButton", e4);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSetMediaButtonPreferences(int i4, List<Bundle> list) {
        if (list == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            dispatchControllerTaskOnHandler(new C0452e0(i4, 1, BundleCollectionUtil.fromBundleList(new C0451e(sessionInterfaceVersion, 4), list)));
        } catch (RuntimeException e4) {
            Log.w(TAG, "Ignoring malformed Bundle for CommandButton", e4);
        }
    }
}
