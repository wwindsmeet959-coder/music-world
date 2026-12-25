.class public final synthetic Landroidx/media3/session/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/media3/session/h0;->d:I

    iput p1, p0, Landroidx/media3/session/h0;->e:I

    iput-object p2, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    .line 2
    iput p3, p0, Landroidx/media3/session/h0;->d:I

    iput-object p1, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    iput p2, p0, Landroidx/media3/session/h0;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/media3/session/h0;->d:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Landroidx/media3/session/h0;->e:I

    iget-object v1, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    check-cast v1, Landroid/app/PendingIntent;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerStub;->k(ILandroid/app/PendingIntent;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/h0;->e:I

    iget-object v1, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/SessionError;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerStub;->p(ILandroidx/media3/session/SessionError;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 2

    .line 2
    iget v0, p0, Landroidx/media3/session/h0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/MediaItem;

    iget v1, p0, Landroidx/media3/session/h0;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->l(Landroidx/media3/common/MediaItem;ILandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Timeline;

    iget v1, p0, Landroidx/media3/session/h0;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->j(Landroidx/media3/common/Timeline;ILandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/h0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/PlayerWrapper;

    iget v1, p0, Landroidx/media3/session/h0;->e:I

    invoke-static {v1, v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->o(ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
