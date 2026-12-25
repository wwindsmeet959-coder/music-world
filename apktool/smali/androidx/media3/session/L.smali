.class public final synthetic Landroidx/media3/session/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/L;->d:I

    iput-boolean p1, p0, Landroidx/media3/session/L;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/L;->d:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaSessionStub;->R(ZLandroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_0
    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaSessionStub;->p(ZLandroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_1
    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaSessionStub;->a0(ZLandroidx/media3/session/PlayerWrapper;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerImplBase;->b(ZLandroidx/media3/common/Player$Listener;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/L;->d:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->w(ZLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->n(ZLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_1
    iget-boolean v0, p0, Landroidx/media3/session/L;->e:Z

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->p(ZLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
