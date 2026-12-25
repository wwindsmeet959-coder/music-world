.class public final synthetic Landroidx/media3/session/B0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/B0;->d:I

    iput-wide p1, p0, Landroidx/media3/session/B0;->e:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    iget-wide v0, p0, Landroidx/media3/session/B0;->e:J

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->f0(JLandroidx/media3/session/PlayerWrapper;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/B0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, Landroidx/media3/session/B0;->e:J

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->q(JLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-wide v0, p0, Landroidx/media3/session/B0;->e:J

    invoke-static {v0, v1, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->i(JLandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
