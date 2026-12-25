package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0451e implements Y1.d, ListenerSet.Event, MediaSessionImpl.RemoteControllerTask, Consumer, DefaultMediaNotificationProvider.NotificationIdProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6843e;

    public /* synthetic */ C0451e(int i4, int i5) {
        this.f6842d = i5;
        this.f6843e = i4;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6842d) {
            case 8:
                ((PlayerWrapper) obj).decreaseDeviceVolume(this.f6843e);
                break;
            case 9:
                ((PlayerWrapper) obj).increaseDeviceVolume(this.f6843e);
                break;
            case 10:
                ((PlayerWrapper) obj).setRepeatMode(this.f6843e);
                break;
            default:
                ((PlayerWrapper) obj).setDeviceVolume(this.f6843e);
                break;
        }
    }

    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f6842d) {
            case 0:
                return ConnectionState.lambda$fromBundle$0(this.f6843e, (Bundle) obj);
            case 1:
                return ConnectionState.lambda$fromBundle$1(this.f6843e, (Bundle) obj);
            case 2:
                return ConnectionState.lambda$fromBundle$2(this.f6843e, (Bundle) obj);
            case 3:
            default:
                return MediaControllerStub.lambda$onSetCustomLayout$2(this.f6843e, (Bundle) obj);
            case 4:
                return MediaControllerStub.lambda$onSetMediaButtonPreferences$4(this.f6843e, (Bundle) obj);
        }
    }

    @Override // androidx.media3.session.DefaultMediaNotificationProvider.NotificationIdProvider
    public int getNotificationId(MediaSession mediaSession) {
        return DefaultMediaNotificationProvider.Builder.lambda$setNotificationId$1(this.f6843e, mediaSession);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onRepeatModeChanged(this.f6843e);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6842d) {
            case 6:
                controllerCb.onRepeatModeChanged(i4, this.f6843e);
                break;
            default:
                controllerCb.onPlaybackSuppressionReasonChanged(i4, this.f6843e);
                break;
        }
    }
}
