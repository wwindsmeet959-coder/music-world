package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements ListenerSet.Event, MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask, MediaSessionStub.MediaItemsWithStartPositionPlayerTask, Consumer, MediaSessionStub.MediaItemPlayerTask, Y1.d, DefaultMediaNotificationProvider.NotificationIdProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6788d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.session.ConnectionState.toBundleForRemoteProcess(int):android.os.Bundle, androidx.media3.session.DefaultMediaNotificationProvider.<init>(android.content.Context):void, androidx.media3.session.DefaultMediaNotificationProvider.Builder.<init>(android.content.Context):void, androidx.media3.session.LibraryResult.fromBundle(android.os.Bundle, java.lang.Integer):androidx.media3.session.LibraryResult<?>, androidx.media3.session.LibraryResult.toBundle():android.os.Bundle, androidx.media3.session.MediaControllerImplBase.lambda$addMediaItems$32(java.util.List, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.lambda$addMediaItems$33(int, java.util.List, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.lambda$replaceMediaItems$40(java.util.List, int, int, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.lambda$setMediaItems$25(java.util.List, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.lambda$setMediaItems$26(java.util.List, boolean, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.lambda$setMediaItems$27(java.util.List, int, long, androidx.media3.session.IMediaSession, int):void, androidx.media3.session.MediaControllerImplBase.stop():void, androidx.media3.session.MediaControllerStub.onDisconnected(int):void, androidx.media3.session.MediaControllerStub.onRenderedFirstFrame(int):void, androidx.media3.session.MediaSessionImpl.PlayerListener.onRenderedFirstFrame():void, androidx.media3.session.MediaSessionStub.addMediaItem(androidx.media3.session.IMediaController, int, android.os.Bundle):void, androidx.media3.session.MediaSessionStub.addMediaItems(androidx.media3.session.IMediaController, int, android.os.IBinder):void, androidx.media3.session.MediaSessionStub.addMediaItemsWithIndex(androidx.media3.session.IMediaController, int, int, android.os.IBinder):void, androidx.media3.session.MediaSessionStub.clearMediaItems(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.decreaseDeviceVolume(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.increaseDeviceVolume(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.pauseForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.prepare(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.replaceMediaItems(androidx.media3.session.IMediaController, int, int, int, android.os.IBinder):void, androidx.media3.session.MediaSessionStub.seekBackForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.seekForwardForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.seekToDefaultPosition(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.seekToNextForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.seekToNextMediaItem(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.seekToPreviousForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.seekToPreviousMediaItem(androidx.media3.session.IMediaController, int):void, androidx.media3.session.MediaSessionStub.setMediaItemWithResetPosition(androidx.media3.session.IMediaController, int, android.os.Bundle, boolean):void, androidx.media3.session.MediaSessionStub.setMediaItemWithStartPosition(androidx.media3.session.IMediaController, int, android.os.Bundle, long):void, androidx.media3.session.MediaSessionStub.setMediaItemsWithResetPosition(androidx.media3.session.IMediaController, int, android.os.IBinder, boolean):void, androidx.media3.session.MediaSessionStub.setMediaItemsWithStartIndex(androidx.media3.session.IMediaController, int, android.os.IBinder, int, long):void, androidx.media3.session.MediaSessionStub.stopForControllerInfo(androidx.media3.session.MediaSession$ControllerInfo, int):void, androidx.media3.session.MediaSessionStub.Controller2Cb.setCustomLayout(int, java.util.List<androidx.media3.session.CommandButton>):void, androidx.media3.session.MediaSessionStub.Controller2Cb.setMediaButtonPreferences(int, java.util.List<androidx.media3.session.CommandButton>):void] */
    public /* synthetic */ T(int i4) {
        this.f6788d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaSessionStub.b0(androidx.media3.session.PlayerWrapper):void */
    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        PlayerWrapper playerWrapper = (PlayerWrapper) obj;
        switch (this.f6788d) {
            case 5:
                playerWrapper.pause();
                break;
            case 6:
                playerWrapper.seekToNextMediaItem();
                break;
            case 7:
                playerWrapper.increaseDeviceVolume();
                break;
            case 8:
                playerWrapper.seekBack();
                break;
            case 9:
                playerWrapper.seekToPrevious();
                break;
            case 10:
                playerWrapper.seekToPreviousMediaItem();
                break;
            case 11:
                playerWrapper.seekForward();
                break;
            case 12:
                playerWrapper.seekToNext();
                break;
            case 13:
            case 15:
            default:
                playerWrapper.clearMediaItems();
                break;
            case 14:
                playerWrapper.decreaseDeviceVolume();
                break;
            case 16:
                playerWrapper.stop();
                break;
            case 17:
                playerWrapper.prepare();
                break;
            case 18:
                playerWrapper.seekToDefaultPosition();
                break;
        }
    }

    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f6788d) {
            case 20:
                return ((CommandButton) obj).toBundle();
            case 21:
            case 22:
            default:
                return ((MediaItem) obj).toBundleIncludeLocalConfiguration();
            case 23:
                return ((MediaItem) obj).toBundle();
            case 24:
                return MediaItem.fromBundle((Bundle) obj);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.DefaultMediaNotificationProvider.Builder.b(androidx.media3.session.MediaSession):int */
    @Override // androidx.media3.session.DefaultMediaNotificationProvider.NotificationIdProvider
    public int getNotificationId(MediaSession mediaSession) {
        switch (this.f6788d) {
            case 21:
                return DefaultMediaNotificationProvider.lambda$new$0(mediaSession);
            default:
                return DefaultMediaNotificationProvider.Builder.lambda$new$0(mediaSession);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onPlaybackStateChanged(1);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaControllerStub.m(androidx.media3.session.MediaControllerImplBase):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.f6788d) {
            case 1:
                mediaControllerImplBase.onRenderedFirstFrame();
                break;
            default:
                MediaControllerStub.lambda$onDisconnected$1(mediaControllerImplBase);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onRenderedFirstFrame(i4);
    }

    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        switch (this.f6788d) {
            case 13:
                playerWrapper.addMediaItems(list);
                break;
            default:
                playerWrapper.addMediaItems(list);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.MediaItemsWithStartPositionPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        MediaUtils.setMediaItemsWithStartIndexAndPosition(playerWrapper, mediaItemsWithStartPosition);
    }
}
