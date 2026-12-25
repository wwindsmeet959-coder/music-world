.class public final synthetic Landroidx/media3/session/U0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Landroidx/media3/session/MediaLibraryService$LibraryParams;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/U0;->d:I

    iput-object p1, p0, Landroidx/media3/session/U0;->e:Ljava/lang/String;

    iput-object p3, p0, Landroidx/media3/session/U0;->f:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Landroidx/media3/session/U0;->d:I

    check-cast p1, Landroidx/media3/session/MediaLibrarySessionImpl;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/U0;->e:Ljava/lang/String;

    iget-object v1, p0, Landroidx/media3/session/U0;->f:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->h(Ljava/lang/String;Landroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaLibrarySessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/U0;->e:Ljava/lang/String;

    iget-object v1, p0, Landroidx/media3/session/U0;->f:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v0, v1, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->S(Ljava/lang/String;Landroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaLibrarySessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
