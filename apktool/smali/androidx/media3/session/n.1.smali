.class public final synthetic Landroidx/media3/session/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/common/util/ListenerSet$Event;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;II)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/n;->d:I

    iput-object p1, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iput p2, p0, Landroidx/media3/session/n;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/n;->d:I

    check-cast p1, Landroidx/media3/common/Player$Listener;

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->f(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->r(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->x0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->o(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->i1(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->Q0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/common/Player$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/n;->d:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->Z0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->q0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->U(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->J0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->L0(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_5
    iget-object v0, p0, Landroidx/media3/session/n;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/n;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->g(Landroidx/media3/session/MediaControllerImplBase;ILandroidx/media3/session/IMediaSession;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
