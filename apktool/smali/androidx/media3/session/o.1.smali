.class public final synthetic Landroidx/media3/session/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/o;->d:I

    iput p1, p0, Landroidx/media3/session/o;->e:I

    iput p2, p0, Landroidx/media3/session/o;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/o;->d:I

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Landroidx/media3/session/o;->e:I

    iget v1, p0, Landroidx/media3/session/o;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->d0(IILandroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/o;->e:I

    iget v1, p0, Landroidx/media3/session/o;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaSessionStub;->U(IILandroidx/media3/session/PlayerWrapper;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Landroidx/media3/common/Player$Listener;

    iget v0, p0, Landroidx/media3/session/o;->e:I

    iget v1, p0, Landroidx/media3/session/o;->f:I

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->t(IILandroidx/media3/common/Player$Listener;)V

    return-void
.end method
