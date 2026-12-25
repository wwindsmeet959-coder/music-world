.class public final synthetic Landroidx/media3/session/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionStub$ControllerPlayerTask;
.implements Landroidx/media3/session/MediaSessionStub$MediaItemPlayerTask;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaSessionStub;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionStub;II)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/session/I0;->d:Landroidx/media3/session/MediaSessionStub;

    iput p2, p0, Landroidx/media3/session/I0;->e:I

    iput p3, p0, Landroidx/media3/session/I0;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/session/I0;->f:I

    iget-object v1, p0, Landroidx/media3/session/I0;->d:Landroidx/media3/session/MediaSessionStub;

    iget v2, p0, Landroidx/media3/session/I0;->e:I

    invoke-static {v1, v2, v0, p1, p2}, Landroidx/media3/session/MediaSessionStub;->m0(Landroidx/media3/session/MediaSessionStub;IILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void
.end method

.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V
    .locals 6

    .line 2
    iget v2, p0, Landroidx/media3/session/I0;->f:I

    iget-object v0, p0, Landroidx/media3/session/I0;->d:Landroidx/media3/session/MediaSessionStub;

    iget v1, p0, Landroidx/media3/session/I0;->e:I

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaSessionStub;->n0(Landroidx/media3/session/MediaSessionStub;IILandroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void
.end method
