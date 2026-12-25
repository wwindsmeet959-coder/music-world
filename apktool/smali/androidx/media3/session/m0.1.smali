.class public final synthetic Landroidx/media3/session/m0;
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
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/m0;->d:I

    iput-object p1, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroidx/media3/session/m0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;

    iget-object v1, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl;

    iget-object v2, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionStub$MediaItemsWithStartPositionPlayerTask;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaSessionStub;->o(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSessionStub$MediaItemsWithStartPositionPlayerTask;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession;

    iget-object v1, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionService;

    iget-object v2, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaNotificationManager;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaSessionService;->b(Landroidx/media3/session/MediaSessionService;Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v0, Landroid/view/KeyEvent;

    iget-object v1, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl$MediaPlayPauseKeyHandler;

    iget-object v2, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaSessionImpl$MediaPlayPauseKeyHandler;->a(Landroidx/media3/session/MediaSessionImpl$MediaPlayPauseKeyHandler;Landroidx/media3/session/MediaSession$ControllerInfo;Landroid/view/KeyEvent;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaLibrarySessionImpl;

    iget-object v2, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaLibrarySessionImpl;->P(Landroidx/media3/session/MediaLibrarySessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/lang/String;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/MediaItem;

    iget-object v2, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/A;

    invoke-static {v2, v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->o(Lcom/google/common/util/concurrent/A;Lcom/google/common/util/concurrent/G;Landroidx/media3/common/MediaItem;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/m0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/m0;->g:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Landroidx/media3/session/m0;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    invoke-static {v2, v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->c(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/lang/String;)V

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
