.class public final synthetic Landroidx/media3/session/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:J

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;J)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/session/A;->e:Ljava/lang/Object;

    iput-wide p2, p0, Landroidx/media3/session/A;->d:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/media3/session/A;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroidx/media3/common/MediaItem;

    iget-wide v2, p0, Landroidx/media3/session/A;->d:J

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    invoke-static/range {v1 .. v6}, Landroidx/media3/session/MediaSessionStub;->s(Landroidx/media3/common/MediaItem;JLandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 3

    .line 2
    iget-object v0, p0, Landroidx/media3/session/A;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerImplBase;

    iget-wide v1, p0, Landroidx/media3/session/A;->d:J

    invoke-static {v0, v1, v2, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->K0(Landroidx/media3/session/MediaControllerImplBase;JLandroidx/media3/session/IMediaSession;I)V

    return-void
.end method
