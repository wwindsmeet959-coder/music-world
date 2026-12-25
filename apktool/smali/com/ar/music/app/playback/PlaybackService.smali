.class public final Lcom/ar/music/app/playback/PlaybackService;
.super Lcom/ar/music/app/playback/Hilt_PlaybackService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/playback/PlaybackService$Companion;
    }
.end annotation


# static fields
.field public static final $stable:I

.field public static final CHANNEL_ID:Ljava/lang/String; = "ar_music_playback"

.field public static final Companion:Lcom/ar/music/app/playback/PlaybackService$Companion;

.field public static final NOTIFICATION_ID:I = 0x3e9


# instance fields
.field public effects:Lcom/ar/music/app/playback/AudioEffectsManager;

.field private mediaSession:Landroidx/media3/session/MediaSession;

.field private player:Landroidx/media3/exoplayer/ExoPlayer;

.field public streamDataSourceFactory:Lcom/ar/music/app/playback/ArStreamDataSourceFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/playback/PlaybackService$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/playback/PlaybackService$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/playback/PlaybackService;->Companion:Lcom/ar/music/app/playback/PlaybackService$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/playback/PlaybackService;->$stable:I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;-><init>()V

    return-void
.end method


# virtual methods
.method public final getEffects()Lcom/ar/music/app/playback/AudioEffectsManager;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->effects:Lcom/ar/music/app/playback/AudioEffectsManager;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "effects"

    invoke-static {v0}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getStreamDataSourceFactory()Lcom/ar/music/app/playback/ArStreamDataSourceFactory;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->streamDataSourceFactory:Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "streamDataSourceFactory"

    invoke-static {v0}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public onCreate()V
    .locals 7

    invoke-super {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->onCreate()V

    new-instance v0, Landroidx/media3/common/AudioAttributes$Builder;

    invoke-direct {v0}, Landroidx/media3/common/AudioAttributes$Builder;-><init>()V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/common/AudioAttributes$Builder;->setUsage(I)Landroidx/media3/common/AudioAttributes$Builder;

    move-result-object v0

    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Landroidx/media3/common/AudioAttributes$Builder;->setContentType(I)Landroidx/media3/common/AudioAttributes$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/AudioAttributes$Builder;->build()Landroidx/media3/common/AudioAttributes;

    move-result-object v0

    const-string v3, "build(...)"

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v4, Landroidx/media3/datasource/DefaultDataSource$Factory;

    invoke-virtual {p0}, Lcom/ar/music/app/playback/PlaybackService;->getStreamDataSourceFactory()Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    move-result-object v5

    invoke-direct {v4, p0, v5}, Landroidx/media3/datasource/DefaultDataSource$Factory;-><init>(Landroid/content/Context;Landroidx/media3/datasource/DataSource$Factory;)V

    new-instance v5, Landroidx/media3/exoplayer/ExoPlayer$Builder;

    invoke-direct {v5, p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;-><init>(Landroid/content/Context;)V

    new-instance v6, Landroidx/media3/exoplayer/source/DefaultMediaSourceFactory;

    invoke-direct {v6, v4}, Landroidx/media3/exoplayer/source/DefaultMediaSourceFactory;-><init>(Landroidx/media3/datasource/DataSource$Factory;)V

    invoke-virtual {v5, v6}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setMediaSourceFactory(Landroidx/media3/exoplayer/source/MediaSource$Factory;)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object v4

    invoke-virtual {v4, v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setAudioAttributes(Landroidx/media3/common/AudioAttributes;Z)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setHandleAudioBecomingNoisy(Z)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setWakeMode(I)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/DefaultLoadControl$Builder;

    invoke-direct {v1}, Landroidx/media3/exoplayer/DefaultLoadControl$Builder;-><init>()V

    const/16 v2, 0x5dc

    const/16 v4, 0xbb8

    const/16 v5, 0x3a98

    const v6, 0xea60

    invoke-virtual {v1, v5, v6, v2, v4}, Landroidx/media3/exoplayer/DefaultLoadControl$Builder;->setBufferDurationsMs(IIII)Landroidx/media3/exoplayer/DefaultLoadControl$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/exoplayer/DefaultLoadControl$Builder;->build()Landroidx/media3/exoplayer/DefaultLoadControl;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->setLoadControl(Landroidx/media3/exoplayer/LoadControl;)Landroidx/media3/exoplayer/ExoPlayer$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->build()Landroidx/media3/exoplayer/ExoPlayer;

    move-result-object v0

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lcom/ar/music/app/playback/PlaybackService$onCreate$1;

    invoke-direct {v1, p0}, Lcom/ar/music/app/playback/PlaybackService$onCreate$1;-><init>(Lcom/ar/music/app/playback/PlaybackService;)V

    invoke-interface {v0, v1}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    iput-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->player:Landroidx/media3/exoplayer/ExoPlayer;

    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/ar/music/app/MainActivity;

    invoke-direct {v1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v2, 0x24000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const/high16 v2, 0xc000000

    const/4 v4, 0x0

    invoke-static {p0, v4, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    new-instance v2, Landroidx/media3/session/MediaSession$Builder;

    invoke-direct {v2, p0, v0}, Landroidx/media3/session/MediaSession$Builder;-><init>(Landroid/content/Context;Landroidx/media3/common/Player;)V

    invoke-virtual {v2, v1}, Landroidx/media3/session/MediaSession$Builder;->setSessionActivity(Landroid/app/PendingIntent;)Landroidx/media3/session/MediaSession$Builder;

    move-result-object v0

    const-string v1, "ar-music"

    invoke-virtual {v0, v1}, Landroidx/media3/session/MediaSession$Builder;->setId(Ljava/lang/String;)Landroidx/media3/session/MediaSession$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/session/MediaSession$Builder;->build()Landroidx/media3/session/MediaSession;

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->mediaSession:Landroidx/media3/session/MediaSession;

    new-instance v0, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;

    invoke-direct {v0, p0}, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "ar_music_playback"

    invoke-virtual {v0, v1}, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;->setChannelId(Ljava/lang/String;)Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;

    move-result-object v0

    const/16 v1, 0x3e9

    invoke-virtual {v0, v1}, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;->setNotificationId(I)Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;->build()Landroidx/media3/session/DefaultMediaNotificationProvider;

    move-result-object v0

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x7f06000a

    invoke-virtual {v0, v1}, Landroidx/media3/session/DefaultMediaNotificationProvider;->setSmallIcon(I)V

    invoke-virtual {p0, v0}, Landroidx/media3/session/MediaSessionService;->setMediaNotificationProvider(Landroidx/media3/session/MediaNotification$Provider;)V

    return-void
.end method

.method public onDestroy()V
    .locals 2

    invoke-virtual {p0}, Lcom/ar/music/app/playback/PlaybackService;->getEffects()Lcom/ar/music/app/playback/AudioEffectsManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/playback/AudioEffectsManager;->detachSession()V

    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->mediaSession:Landroidx/media3/session/MediaSession;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/media3/session/MediaSession;->getPlayer()Landroidx/media3/common/Player;

    move-result-object v1

    invoke-interface {v1}, Landroidx/media3/common/Player;->release()V

    invoke-virtual {v0}, Landroidx/media3/session/MediaSession;->release()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->mediaSession:Landroidx/media3/session/MediaSession;

    iput-object v0, p0, Lcom/ar/music/app/playback/PlaybackService;->player:Landroidx/media3/exoplayer/ExoPlayer;

    invoke-super {p0}, Landroidx/media3/session/MediaSessionService;->onDestroy()V

    return-void
.end method

.method public onGetSession(Landroidx/media3/session/MediaSession$ControllerInfo;)Landroidx/media3/session/MediaSession;
    .locals 1

    const-string v0, "controllerInfo"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->mediaSession:Landroidx/media3/session/MediaSession;

    return-object p1
.end method

.method public onTaskRemoved(Landroid/content/Intent;)V
    .locals 1

    iget-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->player:Landroidx/media3/exoplayer/ExoPlayer;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Landroidx/media3/common/Player;->getPlayWhenReady()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Landroidx/media3/common/Player;->getMediaItemCount()I

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result p1

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    :cond_1
    return-void
.end method

.method public final setEffects(Lcom/ar/music/app/playback/AudioEffectsManager;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->effects:Lcom/ar/music/app/playback/AudioEffectsManager;

    return-void
.end method

.method public final setStreamDataSourceFactory(Lcom/ar/music/app/playback/ArStreamDataSourceFactory;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->streamDataSourceFactory:Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    return-void
.end method
