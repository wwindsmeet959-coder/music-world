.class public final synthetic Landroidx/media3/session/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaSession$ControllerInfo;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSession$ControllerInfo;II)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/M0;->d:I

    iput-object p1, p0, Landroidx/media3/session/M0;->e:Landroidx/media3/session/MediaSession$ControllerInfo;

    iput p2, p0, Landroidx/media3/session/M0;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/M0;->d:I

    check-cast p1, Lcom/google/common/util/concurrent/A;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/M0;->e:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget v1, p0, Landroidx/media3/session/M0;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->e0(Landroidx/media3/session/MediaSession$ControllerInfo;ILcom/google/common/util/concurrent/A;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/M0;->e:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget v1, p0, Landroidx/media3/session/M0;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->j(Landroidx/media3/session/MediaSession$ControllerInfo;ILcom/google/common/util/concurrent/A;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
