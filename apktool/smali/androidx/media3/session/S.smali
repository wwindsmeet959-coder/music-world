.class public final synthetic Landroidx/media3/session/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/session/MediaSessionStub$ControllerPlayerTask;
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:J

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IJLjava/lang/Object;)V
    .locals 0

    iput-object p4, p0, Landroidx/media3/session/S;->f:Ljava/lang/Object;

    iput p1, p0, Landroidx/media3/session/S;->d:I

    iput-wide p2, p0, Landroidx/media3/session/S;->e:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-wide v2, p0, Landroidx/media3/session/S;->e:J

    iget-object v0, p0, Landroidx/media3/session/S;->f:Ljava/lang/Object;

    check-cast v0, LZ1/Y;

    iget v1, p0, Landroidx/media3/session/S;->d:I

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    invoke-static/range {v0 .. v6}, Landroidx/media3/session/MediaSessionStub;->g0(LZ1/Y;IJLandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 6

    .line 2
    iget-wide v2, p0, Landroidx/media3/session/S;->e:J

    iget-object v0, p0, Landroidx/media3/session/S;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/S;->d:I

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaControllerImplBase;->s0(Landroidx/media3/session/MediaControllerImplBase;IJLandroidx/media3/session/IMediaSession;I)V

    return-void
.end method

.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 6

    .line 3
    iget-wide v2, p0, Landroidx/media3/session/S;->e:J

    iget-object v0, p0, Landroidx/media3/session/S;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/S;->d:I

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaSessionStub;->J(Landroidx/media3/session/MediaSessionStub;IJLandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void
.end method
