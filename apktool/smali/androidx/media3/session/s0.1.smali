.class public final synthetic Landroidx/media3/session/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionImpl$1;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;ZLandroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/common/Player$Commands;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/session/s0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/s0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/s0;->g:Ljava/lang/Object;

    iput-boolean p3, p0, Landroidx/media3/session/s0;->e:Z

    iput-object p4, p0, Landroidx/media3/session/s0;->h:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/media3/session/s0;->i:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 2
    iput p6, p0, Landroidx/media3/session/s0;->d:I

    iput-object p1, p0, Landroidx/media3/session/s0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/s0;->g:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/s0;->h:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/s0;->i:Ljava/lang/Object;

    iput-boolean p5, p0, Landroidx/media3/session/s0;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/session/s0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/s0;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/ConnectionRequest;

    iget-object v1, p0, Landroidx/media3/session/s0;->h:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;

    iget-object v2, p0, Landroidx/media3/session/s0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionService$MediaSessionServiceStub;

    iget-object v3, p0, Landroidx/media3/session/s0;->g:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/IMediaController;

    iget-boolean v4, p0, Landroidx/media3/session/s0;->e:Z

    invoke-static {v2, v3, v1, v0, v4}, Landroidx/media3/session/MediaSessionService$MediaSessionServiceStub;->c(Landroidx/media3/session/MediaSessionService$MediaSessionServiceStub;Landroidx/media3/session/IMediaController;Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;Landroidx/media3/session/ConnectionRequest;Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/s0;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;

    iget-boolean v1, p0, Landroidx/media3/session/s0;->e:Z

    iget-object v2, p0, Landroidx/media3/session/s0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionImpl$1;

    iget-object v3, p0, Landroidx/media3/session/s0;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v4, p0, Landroidx/media3/session/s0;->i:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/common/Player$Commands;

    invoke-static {v2, v0, v1, v3, v4}, Landroidx/media3/session/MediaSessionImpl$1;->a(Landroidx/media3/session/MediaSessionImpl$1;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;ZLandroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/common/Player$Commands;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/s0;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/P;

    iget-object v1, p0, Landroidx/media3/session/s0;->g:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSession;

    iget-object v2, p0, Landroidx/media3/session/s0;->h:Ljava/lang/Object;

    check-cast v2, LZ1/Y;

    iget-object v3, p0, Landroidx/media3/session/s0;->f:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaNotificationManager;

    iget-boolean v4, p0, Landroidx/media3/session/s0;->e:Z

    invoke-static {v3, v1, v2, v0, v4}, Landroidx/media3/session/MediaNotificationManager;->e(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;LZ1/Y;Landroidx/media3/session/P;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
