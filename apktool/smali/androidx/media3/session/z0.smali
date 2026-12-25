.class public final synthetic Landroidx/media3/session/z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/SessionError;


# direct methods
.method public synthetic constructor <init>(ILandroidx/media3/session/SessionError;)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/z0;->d:I

    iput-object p2, p0, Landroidx/media3/session/z0;->e:Landroidx/media3/session/SessionError;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/z0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/z0;->e:Landroidx/media3/session/SessionError;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->z(Landroidx/media3/session/SessionError;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/z0;->e:Landroidx/media3/session/SessionError;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->n(Landroidx/media3/session/SessionError;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/z0;->e:Landroidx/media3/session/SessionError;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->g(Landroidx/media3/session/SessionError;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
