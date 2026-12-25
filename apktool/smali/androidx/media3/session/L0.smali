.class public final synthetic Landroidx/media3/session/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionStub$ControllerPlayerTask;
.implements Landroidx/media3/session/MediaSessionStub$MediaItemPlayerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaSessionStub;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionStub;II)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/L0;->d:I

    iput-object p1, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iput p2, p0, Landroidx/media3/session/L0;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/media3/session/L0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/L0;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionStub;->k(Landroidx/media3/session/MediaSessionStub;ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/L0;->f:I

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionStub;->g(Landroidx/media3/session/MediaSessionStub;ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V
    .locals 2

    .line 2
    iget v0, p0, Landroidx/media3/session/L0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/L0;->f:I

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->L(Landroidx/media3/session/MediaSessionStub;ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/L0;->f:I

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->B(Landroidx/media3/session/MediaSessionStub;ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/L0;->e:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/L0;->f:I

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->u0(Landroidx/media3/session/MediaSessionStub;ILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
