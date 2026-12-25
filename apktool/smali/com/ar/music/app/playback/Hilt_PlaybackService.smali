.class public abstract Lcom/ar/music/app/playback/Hilt_PlaybackService;
.super Landroidx/media3/session/MediaSessionService;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# instance fields
.field private volatile componentManager:Ll2/g;

.field private final componentManagerLock:Ljava/lang/Object;

.field private injected:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/media3/session/MediaSessionService;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManagerLock:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->injected:Z

    return-void
.end method


# virtual methods
.method public final componentManager()Ll2/g;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager:Ll2/g;

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManagerLock:Ljava/lang/Object;

    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager:Ll2/g;

    if-nez v1, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->createComponentManager()Ll2/g;

    move-result-object v1

    iput-object v1, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager:Ll2/g;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 6
    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    .line 7
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager:Ll2/g;

    return-object v0
.end method

.method public bridge synthetic componentManager()Ln2/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager()Ll2/g;

    move-result-object v0

    return-object v0
.end method

.method public createComponentManager()Ll2/g;
    .locals 1

    new-instance v0, Ll2/g;

    invoke-direct {v0, p0}, Ll2/g;-><init>(Landroid/app/Service;)V

    return-object v0
.end method

.method public final generatedComponent()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->componentManager()Ll2/g;

    move-result-object v0

    invoke-virtual {v0}, Ll2/g;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public inject()V
    .locals 2

    iget-boolean v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->injected:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ar/music/app/playback/Hilt_PlaybackService;->injected:Z

    invoke-virtual {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/playback/PlaybackService_GeneratedInjector;

    invoke-static {p0}, Ln2/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/playback/PlaybackService;

    invoke-interface {v0, v1}, Lcom/ar/music/app/playback/PlaybackService_GeneratedInjector;->injectPlaybackService(Lcom/ar/music/app/playback/PlaybackService;)V

    :cond_0
    return-void
.end method

.method public onCreate()V
    .locals 0

    invoke-virtual {p0}, Lcom/ar/music/app/playback/Hilt_PlaybackService;->inject()V

    invoke-super {p0}, Landroidx/media3/session/MediaSessionService;->onCreate()V

    return-void
.end method
