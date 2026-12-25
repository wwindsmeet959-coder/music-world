.class public final synthetic Landroidx/media3/session/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Z)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/r;->d:I

    iput-object p2, p0, Landroidx/media3/session/r;->e:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/r;->g:Ljava/lang/Object;

    iput-boolean p4, p0, Landroidx/media3/session/r;->f:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/session/r;->d:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Landroidx/media3/session/r;->f:Z

    iget-object v1, p0, Landroidx/media3/session/r;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaControllerImplBase;

    iget-object v2, p0, Landroidx/media3/session/r;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->j0(Landroidx/media3/session/MediaControllerImplBase;Ljava/util/List;ZLandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_0
    iget-boolean v0, p0, Landroidx/media3/session/r;->f:Z

    iget-object v1, p0, Landroidx/media3/session/r;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaControllerImplBase;

    iget-object v2, p0, Landroidx/media3/session/r;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/AudioAttributes;

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->O(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/AudioAttributes;ZLandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_1
    iget-boolean v0, p0, Landroidx/media3/session/r;->f:Z

    iget-object v1, p0, Landroidx/media3/session/r;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaControllerImplBase;

    iget-object v2, p0, Landroidx/media3/session/r;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/MediaItem;

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->P0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/MediaItem;ZLandroidx/media3/session/IMediaSession;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 3

    .line 2
    iget-boolean v0, p0, Landroidx/media3/session/r;->f:Z

    iget-object v1, p0, Landroidx/media3/session/r;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/r;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/MediaItem;

    invoke-static {v1, v2, v0, p1}, Landroidx/media3/session/MediaSessionLegacyStub;->x(Landroidx/media3/session/MediaSessionLegacyStub;Landroidx/media3/common/MediaItem;ZLandroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void
.end method
