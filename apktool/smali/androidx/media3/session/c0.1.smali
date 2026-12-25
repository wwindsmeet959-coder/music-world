.class public final synthetic Landroidx/media3/session/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Z)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/c0;->d:I

    iput-object p2, p0, Landroidx/media3/session/c0;->f:Ljava/lang/Object;

    iput-boolean p3, p0, Landroidx/media3/session/c0;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/c0;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    iget-object v0, p0, Landroidx/media3/session/c0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/AudioAttributes;

    iget-boolean v1, p0, Landroidx/media3/session/c0;->e:Z

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->q0(Landroidx/media3/common/AudioAttributes;ZLandroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_0
    check-cast p1, Landroidx/media3/session/MediaController$Listener;

    iget-object v0, p0, Landroidx/media3/session/c0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerImplLegacy$ControllerCompatCallback;

    iget-boolean v1, p0, Landroidx/media3/session/c0;->e:Z

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplLegacy$ControllerCompatCallback;->d(Landroidx/media3/session/MediaControllerImplLegacy$ControllerCompatCallback;ZLandroidx/media3/session/MediaController$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Landroidx/media3/session/c0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/c0;->f:Ljava/lang/Object;

    check-cast v0, LZ1/Y;

    iget-boolean v1, p0, Landroidx/media3/session/c0;->e:Z

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->K(LZ1/Y;ZLandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/c0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/MediaItem;

    iget-boolean v1, p0, Landroidx/media3/session/c0;->e:Z

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->x(Landroidx/media3/common/MediaItem;ZLandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
