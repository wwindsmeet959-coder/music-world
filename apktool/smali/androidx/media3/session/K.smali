.class public final synthetic Landroidx/media3/session/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;III)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/K;->d:Landroidx/media3/session/MediaControllerImplBase;

    iput p2, p0, Landroidx/media3/session/K;->e:I

    iput p3, p0, Landroidx/media3/session/K;->f:I

    iput p4, p0, Landroidx/media3/session/K;->g:I

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/IMediaSession;I)V
    .locals 6

    iget-object v0, p0, Landroidx/media3/session/K;->d:Landroidx/media3/session/MediaControllerImplBase;

    iget v1, p0, Landroidx/media3/session/K;->e:I

    iget v2, p0, Landroidx/media3/session/K;->f:I

    iget v3, p0, Landroidx/media3/session/K;->g:I

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaControllerImplBase;->b0(Landroidx/media3/session/MediaControllerImplBase;IIILandroidx/media3/session/IMediaSession;I)V

    return-void
.end method
