.class public final synthetic Landroidx/media3/session/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:LZ1/Y;


# direct methods
.method public synthetic constructor <init>(IILZ1/Y;)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/e0;->d:I

    iput p1, p0, Landroidx/media3/session/e0;->e:I

    iput-object p3, p0, Landroidx/media3/session/e0;->f:LZ1/Y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/e0;->d:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Landroidx/media3/session/e0;->e:I

    iget-object v1, p0, Landroidx/media3/session/e0;->f:LZ1/Y;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerStub;->j(ILZ1/Y;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/e0;->e:I

    iget-object v1, p0, Landroidx/media3/session/e0;->f:LZ1/Y;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerStub;->i(ILZ1/Y;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
