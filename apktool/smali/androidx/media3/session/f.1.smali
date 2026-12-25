.class public final synthetic Landroidx/media3/session/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/f;->d:I

    iput-object p1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Landroidx/media3/session/f;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/Consumer;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaBrowser$Listener;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaBrowser;->b(Landroidx/media3/common/util/Consumer;Landroidx/media3/session/MediaBrowser$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionStub;

    invoke-static {v1, v0}, Landroidx/media3/session/MediaSessionStub;->W(Landroidx/media3/session/MediaSessionStub;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionStub;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/IMediaController;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaSessionStub;->e(Landroidx/media3/session/MediaSessionStub;Landroidx/media3/session/IMediaController;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaNotificationManager;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSession;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaSessionService;->c(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionImpl;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroid/content/Intent;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaSessionService;->a(Landroidx/media3/session/MediaSessionImpl;Landroid/content/Intent;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/A;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroid/os/ResultReceiver;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaSessionLegacyStub;->A(Lcom/google/common/util/concurrent/A;Landroid/os/ResultReceiver;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;

    invoke-static {v1, v0}, Landroidx/media3/session/MediaSessionLegacyStub;->c(Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_6
    iget-object v0, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/PlayerWrapper;

    iget-object v1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl;

    invoke-static {v1, v0}, Landroidx/media3/session/MediaSessionImpl;->E(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl;

    invoke-static {v1, v0}, Landroidx/media3/session/MediaSessionImpl;->s(Landroidx/media3/session/MediaSessionImpl;Lcom/google/common/util/concurrent/G;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaLibraryServiceLegacyStub$BrowserLegacyCb;

    invoke-static {v1, v0}, Landroidx/media3/session/MediaLibraryServiceLegacyStub$BrowserLegacyCb;->a(Landroidx/media3/session/MediaLibraryServiceLegacyStub$BrowserLegacyCb;Ljava/util/ArrayList;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/A;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->j(Lcom/google/common/util/concurrent/G;Lcom/google/common/util/concurrent/A;)V

    return-void

    :pswitch_a
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->h(Lcom/google/common/util/concurrent/G;Ljava/util/ArrayList;)V

    return-void

    :pswitch_b
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerImplBase;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaControllerStub$ControllerTask;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaControllerStub;->c(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/MediaControllerStub$ControllerTask;)V

    return-void

    :pswitch_c
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerImplLegacy;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/legacy/MediaSessionCompat$Token;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaControllerImplLegacy;->d(Landroidx/media3/session/MediaControllerImplLegacy;Landroidx/media3/session/legacy/MediaSessionCompat$Token;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Landroidx/media3/session/f;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerHolder;

    iget-object v1, p0, Landroidx/media3/session/f;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaBrowser;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaBrowser$Builder;->a(Landroidx/media3/session/MediaControllerHolder;Landroidx/media3/session/MediaBrowser;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
