.class public final synthetic Landroidx/media3/session/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;Ljava/util/List;II)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Landroidx/media3/session/K0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/K0;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/K0;->h:Ljava/lang/Object;

    iput p3, p0, Landroidx/media3/session/K0;->f:I

    iput p4, p0, Landroidx/media3/session/K0;->g:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;IILandroidx/media3/session/MediaLibraryService$LibraryParams;I)V
    .locals 0

    .line 2
    iput p5, p0, Landroidx/media3/session/K0;->d:I

    iput-object p1, p0, Landroidx/media3/session/K0;->e:Ljava/lang/Object;

    iput p2, p0, Landroidx/media3/session/K0;->f:I

    iput p3, p0, Landroidx/media3/session/K0;->g:I

    iput-object p4, p0, Landroidx/media3/session/K0;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Landroidx/media3/session/K0;->d:I

    packed-switch v0, :pswitch_data_0

    move-object v5, p1

    check-cast v5, Landroidx/media3/session/MediaLibrarySessionImpl;

    iget v2, p0, Landroidx/media3/session/K0;->f:I

    iget v3, p0, Landroidx/media3/session/K0;->g:I

    iget-object p1, p0, Landroidx/media3/session/K0;->e:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    iget-object p1, p0, Landroidx/media3/session/K0;->h:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    move-object v6, p2

    move v7, p3

    invoke-static/range {v1 .. v7}, Landroidx/media3/session/MediaSessionStub;->i0(Ljava/lang/String;IILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaLibrarySessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_0
    move-object v4, p1

    check-cast v4, Landroidx/media3/session/MediaLibrarySessionImpl;

    iget v1, p0, Landroidx/media3/session/K0;->f:I

    iget v2, p0, Landroidx/media3/session/K0;->g:I

    iget-object p1, p0, Landroidx/media3/session/K0;->e:Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Ljava/lang/String;

    iget-object p1, p0, Landroidx/media3/session/K0;->h:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    move-object v5, p2

    move v6, p3

    invoke-static/range {v0 .. v6}, Landroidx/media3/session/MediaSessionStub;->V(Ljava/lang/String;IILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaLibrarySessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 7

    .line 2
    iget-object v0, p0, Landroidx/media3/session/K0;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroidx/media3/session/MediaControllerImplBase;

    iget-object v0, p0, Landroidx/media3/session/K0;->h:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/util/List;

    iget v3, p0, Landroidx/media3/session/K0;->f:I

    iget v4, p0, Landroidx/media3/session/K0;->g:I

    move-object v5, p1

    move v6, p2

    invoke-static/range {v1 .. v6}, Landroidx/media3/session/MediaControllerImplBase;->P(Landroidx/media3/session/MediaControllerImplBase;Ljava/util/List;IILandroidx/media3/session/IMediaSession;I)V

    return-void
.end method
