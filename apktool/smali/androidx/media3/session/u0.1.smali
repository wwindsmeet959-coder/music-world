.class public final synthetic Landroidx/media3/session/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LZ1/Y;


# direct methods
.method public synthetic constructor <init>(ILZ1/Y;)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/u0;->d:I

    iput-object p2, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/session/u0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->E(LZ1/Y;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->v(LZ1/Y;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->M(LZ1/Y;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 1

    .line 2
    iget v0, p0, Landroidx/media3/session/u0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->F(LZ1/Y;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->a(LZ1/Y;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->d(LZ1/Y;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/u0;->e:LZ1/Y;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->t(LZ1/Y;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
