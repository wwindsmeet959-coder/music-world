.class public final synthetic Landroidx/media3/session/C0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(IZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/C0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/C0;->f:I

    iput-boolean p2, p0, Landroidx/media3/session/C0;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(ZII)V
    .locals 0

    .line 2
    iput p3, p0, Landroidx/media3/session/C0;->d:I

    iput-boolean p1, p0, Landroidx/media3/session/C0;->e:Z

    iput p2, p0, Landroidx/media3/session/C0;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    iget-boolean v0, p0, Landroidx/media3/session/C0;->e:Z

    iget v1, p0, Landroidx/media3/session/C0;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->r(ZILandroidx/media3/session/PlayerWrapper;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/C0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Landroidx/media3/session/C0;->e:Z

    iget v1, p0, Landroidx/media3/session/C0;->f:I

    invoke-static {v1, v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->k(IZLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/C0;->f:I

    iget-boolean v1, p0, Landroidx/media3/session/C0;->e:Z

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->u(IZLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
