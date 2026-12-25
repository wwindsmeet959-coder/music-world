.class public final synthetic Landroidx/media3/session/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic e:Landroidx/media3/common/MediaItem;

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/MediaItem;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/H;->d:Landroidx/media3/session/MediaControllerImplBase;

    iput-object p2, p0, Landroidx/media3/session/H;->e:Landroidx/media3/common/MediaItem;

    iput-wide p3, p0, Landroidx/media3/session/H;->f:J

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/IMediaSession;I)V
    .locals 6

    iget-wide v2, p0, Landroidx/media3/session/H;->f:J

    iget-object v0, p0, Landroidx/media3/session/H;->d:Landroidx/media3/session/MediaControllerImplBase;

    iget-object v1, p0, Landroidx/media3/session/H;->e:Landroidx/media3/common/MediaItem;

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaControllerImplBase;->T0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/MediaItem;JLandroidx/media3/session/IMediaSession;I)V

    return-void
.end method
