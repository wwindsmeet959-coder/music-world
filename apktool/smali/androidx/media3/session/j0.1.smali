.class public final synthetic Landroidx/media3/session/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(ILandroid/os/Bundle;)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/j0;->d:I

    iput-object p2, p0, Landroidx/media3/session/j0;->e:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/session/j0;->e:Landroid/os/Bundle;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerStub;->l(Landroid/os/Bundle;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 1

    .line 2
    iget v0, p0, Landroidx/media3/session/j0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/j0;->e:Landroid/os/Bundle;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->B(Landroid/os/Bundle;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/j0;->e:Landroid/os/Bundle;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->u(Landroid/os/Bundle;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/j0;->e:Landroid/os/Bundle;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->e(Landroid/os/Bundle;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
