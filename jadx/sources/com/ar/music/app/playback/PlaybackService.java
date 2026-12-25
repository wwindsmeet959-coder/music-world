package com.ar.music.app.playback;

import E2.g;
import E2.l;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Player;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaSession;
import com.ar.music.app.MainActivity;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackService extends Hilt_PlaybackService {
    public static final String CHANNEL_ID = "ar_music_playback";
    public static final int NOTIFICATION_ID = 1001;
    public AudioEffectsManager effects;
    private MediaSession mediaSession;
    private ExoPlayer player;
    public ArStreamDataSourceFactory streamDataSourceFactory;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.playback.PlaybackService.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public final AudioEffectsManager getEffects() {
        AudioEffectsManager audioEffectsManager = this.effects;
        if (audioEffectsManager != null) {
            return audioEffectsManager;
        }
        l.i("effects");
        throw null;
    }

    public final ArStreamDataSourceFactory getStreamDataSourceFactory() {
        ArStreamDataSourceFactory arStreamDataSourceFactory = this.streamDataSourceFactory;
        if (arStreamDataSourceFactory != null) {
            return arStreamDataSourceFactory;
        }
        l.i("streamDataSourceFactory");
        throw null;
    }

    @Override // com.ar.music.app.playback.Hilt_PlaybackService, androidx.media3.session.MediaSessionService, android.app.Service
    public void onCreate() {
        super.onCreate();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        l.d("build(...)", audioAttributesBuild);
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).setMediaSourceFactory(new DefaultMediaSourceFactory(new DefaultDataSource.Factory(this, getStreamDataSourceFactory()))).setAudioAttributes(audioAttributesBuild, true).setHandleAudioBecomingNoisy(true).setWakeMode(2).setLoadControl(new DefaultLoadControl.Builder().setBufferDurationsMs(15000, 60000, 1500, 3000).build()).build();
        l.d("build(...)", exoPlayerBuild);
        exoPlayerBuild.addListener(new Player.Listener() { // from class: com.ar.music.app.playback.PlaybackService.onCreate.1
            @Override // androidx.media3.common.Player.Listener
            public void onAudioSessionIdChanged(int i4) {
                PlaybackService.this.getEffects().attachSession(i4);
            }
        });
        this.player = exoPlayerBuild;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        this.mediaSession = new MediaSession.Builder(this, exoPlayerBuild).setSessionActivity(PendingIntent.getActivity(this, 0, intent, 201326592)).setId("ar-music").build();
        DefaultMediaNotificationProvider defaultMediaNotificationProviderBuild = new DefaultMediaNotificationProvider.Builder(this).setChannelId(CHANNEL_ID).setNotificationId(1001).build();
        l.d("build(...)", defaultMediaNotificationProviderBuild);
        defaultMediaNotificationProviderBuild.setSmallIcon(R.drawable.ic_stat_ar);
        setMediaNotificationProvider(defaultMediaNotificationProviderBuild);
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onDestroy() {
        getEffects().detachSession();
        MediaSession mediaSession = this.mediaSession;
        if (mediaSession != null) {
            mediaSession.getPlayer().release();
            mediaSession.release();
        }
        this.mediaSession = null;
        this.player = null;
        super.onDestroy();
    }

    @Override // androidx.media3.session.MediaSessionService
    public MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo) {
        l.e("controllerInfo", controllerInfo);
        return this.mediaSession;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onTaskRemoved(Intent intent) {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null || !exoPlayer.getPlayWhenReady() || exoPlayer.getMediaItemCount() == 0 || exoPlayer.getPlaybackState() == 4) {
            stopSelf();
        }
    }

    public final void setEffects(AudioEffectsManager audioEffectsManager) {
        l.e("<set-?>", audioEffectsManager);
        this.effects = audioEffectsManager;
    }

    public final void setStreamDataSourceFactory(ArStreamDataSourceFactory arStreamDataSourceFactory) {
        l.e("<set-?>", arStreamDataSourceFactory);
        this.streamDataSourceFactory = arStreamDataSourceFactory;
    }
}
