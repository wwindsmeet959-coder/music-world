.class public final synthetic Landroidx/media3/session/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;
.implements Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;
.implements Lcom/google/common/util/concurrent/r;


# instance fields
.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibraryService$MediaLibrarySession;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/lang/String;Landroidx/media3/session/MediaLibraryService$LibraryParams;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/media3/session/j;->d:Ljava/lang/Object;

    iput-object p1, p0, Landroidx/media3/session/j;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/j;->e:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/j;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, Landroidx/media3/session/j;->d:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/j;->e:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/j;->f:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/j;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Landroidx/media3/session/MediaBrowser$Listener;

    iget-object v0, p0, Landroidx/media3/session/j;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Landroidx/media3/session/j;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v2, p0, Landroidx/media3/session/j;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaBrowserImplLegacy$SubscribeCallback;

    iget-object v3, p0, Landroidx/media3/session/j;->g:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/session/MediaBrowserImplLegacy$SubscribeCallback;->a(Landroidx/media3/session/MediaBrowserImplLegacy$SubscribeCallback;Ljava/lang/String;Ljava/util/List;Landroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaBrowser$Listener;)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/A;
    .locals 4

    check-cast p1, Landroidx/media3/session/LibraryResult;

    iget-object v0, p0, Landroidx/media3/session/j;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaLibraryService$MediaLibrarySession;

    iget-object v1, p0, Landroidx/media3/session/j;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Landroidx/media3/session/j;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v3, p0, Landroidx/media3/session/j;->g:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/session/MediaLibraryService$MediaLibrarySession$Callback;->b(Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/MediaLibraryService$MediaLibrarySession;Ljava/lang/String;Landroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/LibraryResult;)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 4

    iget-object v0, p0, Landroidx/media3/session/j;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/SessionCommand;

    iget-object v1, p0, Landroidx/media3/session/j;->d:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/j;->f:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    iget-object v3, p0, Landroidx/media3/session/j;->g:Ljava/lang/Object;

    check-cast v3, Landroid/os/ResultReceiver;

    invoke-static {v1, v0, v2, v3, p1}, Landroidx/media3/session/MediaSessionLegacyStub;->k(Landroidx/media3/session/MediaSessionLegacyStub;Landroidx/media3/session/SessionCommand;Landroid/os/Bundle;Landroid/os/ResultReceiver;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void
.end method
