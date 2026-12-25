.class public final synthetic Landroidx/media3/common/util/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/G;Ljava/lang/Runnable;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/common/util/c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Landroidx/media3/common/util/c;->d:I

    iput-object p1, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/common/util/c;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v0, LI0/b;

    iget-object v1, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v1, Ld1/L;

    iget-object v2, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v0, v0, LI0/b;->a:Landroid/content/Context;

    invoke-static {v0}, Ld1/r;->g(Landroid/content/Context;)Lm1/o;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v3, v0, Lm1/o;->a:Lm1/g;

    check-cast v3, Lm1/n;

    iget-object v4, v3, Lm1/n;->d:Ljava/lang/Object;

    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iput-object v2, v3, Lm1/n;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, v0, Lm1/o;->a:Lm1/g;

    new-instance v3, Lm1/j;

    invoke-direct {v3, v1, v2}, Lm1/j;-><init>(Ld1/L;Ljava/util/concurrent/ThreadPoolExecutor;)V

    invoke-interface {v0, v3}, Lm1/g;->a(Ld1/L;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw v0

    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v3, "EmojiCompat font provider not available on this device."

    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_0
    invoke-virtual {v1, v0}, Ld1/L;->n(Ljava/lang/Throwable;)V

    invoke-virtual {v2}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/exoplayer/source/MediaSource;

    iget-object v1, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;

    iget-object v2, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/exoplayer/source/preload/PreloadException;

    invoke-static {v1, v2, v0}, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;->d(Landroidx/media3/exoplayer/source/preload/BasePreloadManager;Landroidx/media3/exoplayer/source/preload/PreloadException;Landroidx/media3/exoplayer/source/MediaSource;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Exception;

    iget-object v1, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;

    iget-object v2, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/exoplayer/drm/DrmSessionEventListener;

    invoke-static {v1, v2, v0}, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;->e(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;Ljava/lang/Exception;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/exoplayer/DecoderReuseEvaluation;

    iget-object v1, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;

    iget-object v2, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/Format;

    invoke-static {v1, v2, v0}, Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;->h(Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;Landroidx/media3/common/Format;Landroidx/media3/exoplayer/DecoderReuseEvaluation;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    iget-object v2, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->a(Lcom/google/common/util/concurrent/G;Ljava/lang/Runnable;Ljava/lang/Object;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/common/util/c;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/common/util/c;->g:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/r;

    iget-object v2, p0, Landroidx/media3/common/util/c;->f:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/A;

    invoke-static {v2, v0, v1}, Landroidx/media3/common/util/Util;->c(Lcom/google/common/util/concurrent/A;Lcom/google/common/util/concurrent/G;Lcom/google/common/util/concurrent/r;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
