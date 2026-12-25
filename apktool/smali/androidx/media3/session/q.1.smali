.class public final synthetic Landroidx/media3/session/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;III)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/q;->d:I

    iput-object p1, p0, Landroidx/media3/session/q;->e:Landroidx/media3/session/MediaControllerImplBase;

    iput p2, p0, Landroidx/media3/session/q;->f:I

    iput p3, p0, Landroidx/media3/session/q;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/IMediaSession;I)V
    .locals 3

    iget v0, p0, Landroidx/media3/session/q;->d:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Landroidx/media3/session/q;->g:I

    iget-object v1, p0, Landroidx/media3/session/q;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v2, p0, Landroidx/media3/session/q;->f:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->h0(Landroidx/media3/session/MediaControllerImplBase;IILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/q;->g:I

    iget-object v1, p0, Landroidx/media3/session/q;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v2, p0, Landroidx/media3/session/q;->f:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->v0(Landroidx/media3/session/MediaControllerImplBase;IILandroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_1
    iget v0, p0, Landroidx/media3/session/q;->g:I

    iget-object v1, p0, Landroidx/media3/session/q;->e:Landroidx/media3/session/MediaControllerImplBase;

    iget v2, p0, Landroidx/media3/session/q;->f:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->y(Landroidx/media3/session/MediaControllerImplBase;IILandroidx/media3/session/IMediaSession;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
