.class public final synthetic Landroidx/media3/session/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILandroidx/media3/session/SessionCommand;Landroid/os/Bundle;Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Landroidx/media3/session/O;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/O;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/O;->g:Ljava/lang/Object;

    iput p1, p0, Landroidx/media3/session/O;->d:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibrarySessionImpl;Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/O;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/O;->f:Ljava/lang/Object;

    iput p3, p0, Landroidx/media3/session/O;->d:I

    iput-object p4, p0, Landroidx/media3/session/O;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Landroidx/media3/session/MediaController$Listener;

    iget-object v0, p0, Landroidx/media3/session/O;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/SessionCommand;

    iget-object v1, p0, Landroidx/media3/session/O;->g:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    iget-object v2, p0, Landroidx/media3/session/O;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaControllerImplBase;

    iget v3, p0, Landroidx/media3/session/O;->d:I

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/session/MediaControllerImplBase;->T(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/SessionCommand;Landroid/os/Bundle;ILandroidx/media3/session/MediaController$Listener;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/session/O;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroidx/media3/session/MediaLibrarySessionImpl;

    iget-object v0, p0, Landroidx/media3/session/O;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget v3, p0, Landroidx/media3/session/O;->d:I

    iget-object v0, p0, Landroidx/media3/session/O;->g:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    move-object v5, p1

    move v6, p2

    invoke-static/range {v1 .. v6}, Landroidx/media3/session/MediaLibrarySessionImpl;->T(Landroidx/media3/session/MediaLibrarySessionImpl;Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void
.end method
