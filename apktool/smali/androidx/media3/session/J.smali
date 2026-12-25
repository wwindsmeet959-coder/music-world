.class public final synthetic Landroidx/media3/session/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic f:Z

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;ZII)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/J;->d:I

    iput-object p1, p0, Landroidx/media3/session/J;->e:Landroidx/media3/session/MediaControllerImplBase;

    iput-boolean p2, p0, Landroidx/media3/session/J;->f:Z

    iput p3, p0, Landroidx/media3/session/J;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, Landroidx/media3/session/J;->d:I

    check-cast p1, Landroidx/media3/session/MediaController$Listener;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/J;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget-boolean v1, p0, Landroidx/media3/session/J;->f:Z

    iget v2, p0, Landroidx/media3/session/J;->g:I

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaControllerImplBase;->m0(Landroidx/media3/session/MediaControllerImplBase;ZILandroidx/media3/session/MediaController$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/J;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget-boolean v1, p0, Landroidx/media3/session/J;->f:Z

    iget v2, p0, Landroidx/media3/session/J;->g:I

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaControllerImplBase;->F0(Landroidx/media3/session/MediaControllerImplBase;ZILandroidx/media3/session/MediaController$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 3

    iget v0, p0, Landroidx/media3/session/J;->g:I

    iget-object v1, p0, Landroidx/media3/session/J;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget-boolean v2, p0, Landroidx/media3/session/J;->f:Z

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->X0(Landroidx/media3/session/MediaControllerImplBase;ZILandroidx/media3/session/IMediaSession;I)V

    return-void
.end method
