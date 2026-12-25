.class public final synthetic Landroidx/media3/session/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;I)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/W;->d:I

    iput-object p1, p0, Landroidx/media3/session/W;->e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/IMediaSession;I)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/W;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/W;->e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;->d(Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/W;->e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;->a(Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/W;->e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;->c(Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/W;->e:Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;->b(Landroidx/media3/session/MediaControllerImplBase$SurfaceCallback;Landroidx/media3/session/IMediaSession;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
