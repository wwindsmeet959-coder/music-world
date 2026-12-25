.class public final synthetic Landroidx/media3/session/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;
.implements Landroidx/media3/session/MediaNotification$Provider$Callback;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILandroidx/media3/session/SessionCommand;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/P;->d:I

    iput-object p2, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    iput p2, p0, Landroidx/media3/session/P;->d:I

    iput-object p3, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput-object p1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    iput p3, p0, Landroidx/media3/session/P;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onNotificationChanged(Landroidx/media3/session/MediaNotification;)V
    .locals 3

    iget-object v0, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession;

    iget-object v1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaNotificationManager;

    iget v2, p0, Landroidx/media3/session/P;->d:I

    invoke-static {v1, v2, v0, p1}, Landroidx/media3/session/MediaNotificationManager;->c(Landroidx/media3/session/MediaNotificationManager;ILandroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;)V

    return-void
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaControllerImplBase;

    iget v2, p0, Landroidx/media3/session/P;->d:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->n0(Landroidx/media3/session/MediaControllerImplBase;ILjava/util/List;Landroidx/media3/session/IMediaSession;I)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 3

    .line 2
    iget-object v0, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    iget v1, p0, Landroidx/media3/session/P;->d:I

    iget-object v2, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/SessionCommand;

    invoke-static {v1, v2, v0, p1}, Landroidx/media3/session/MediaControllerStub;->f(ILandroidx/media3/session/SessionCommand;Landroid/os/Bundle;Landroidx/media3/session/MediaControllerImplBase;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 3

    .line 3
    iget v0, p0, Landroidx/media3/session/P;->d:I

    iget-object v1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Player$PositionInfo;

    iget-object v2, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/Player$PositionInfo;

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl$PlayerListener;->m(Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;ILandroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 3

    .line 4
    iget v0, p0, Landroidx/media3/session/P;->d:I

    iget-object v1, p0, Landroidx/media3/session/P;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/P;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/legacy/MediaDescriptionCompat;

    invoke-static {v1, v2, v0, p1}, Landroidx/media3/session/MediaSessionLegacyStub;->l(Landroidx/media3/session/MediaSessionLegacyStub;Landroidx/media3/session/legacy/MediaDescriptionCompat;ILandroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void
.end method
