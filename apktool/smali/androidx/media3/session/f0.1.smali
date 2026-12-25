.class public final synthetic Landroidx/media3/session/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I

.field public final synthetic g:Landroidx/media3/session/MediaLibraryService$LibraryParams;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/f0;->d:I

    iput-object p2, p0, Landroidx/media3/session/f0;->e:Ljava/lang/String;

    iput p1, p0, Landroidx/media3/session/f0;->f:I

    iput-object p4, p0, Landroidx/media3/session/f0;->g:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/session/f0;->d:I

    check-cast p1, Landroidx/media3/session/MediaBrowserImplBase;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/f0;->e:Ljava/lang/String;

    iget v1, p0, Landroidx/media3/session/f0;->f:I

    iget-object v2, p0, Landroidx/media3/session/f0;->g:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaControllerStub;->r(Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaBrowserImplBase;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/f0;->e:Ljava/lang/String;

    iget v1, p0, Landroidx/media3/session/f0;->f:I

    iget-object v2, p0, Landroidx/media3/session/f0;->g:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaControllerStub;->h(Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaBrowserImplBase;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 3

    .line 2
    iget-object v0, p0, Landroidx/media3/session/f0;->g:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    iget-object v1, p0, Landroidx/media3/session/f0;->e:Ljava/lang/String;

    iget v2, p0, Landroidx/media3/session/f0;->f:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaLibrarySessionImpl;->L(Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void
.end method
