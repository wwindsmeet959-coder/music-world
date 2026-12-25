.class public final synthetic Landroidx/media3/session/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplLegacy;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/ArrayList;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/b0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/b0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/b0;->g:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/b0;->h:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/b0;->i:Ljava/lang/Object;

    iput p5, p0, Landroidx/media3/session/b0;->e:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionLegacyStub;Landroidx/media3/session/SessionCommand;ILandroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/session/b0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/b0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/b0;->g:Ljava/lang/Object;

    iput p3, p0, Landroidx/media3/session/b0;->e:I

    iput-object p4, p0, Landroidx/media3/session/b0;->h:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/media3/session/b0;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/session/b0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/b0;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/SessionCommand;

    iget v1, p0, Landroidx/media3/session/b0;->e:I

    iget-object v2, p0, Landroidx/media3/session/b0;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionLegacyStub;

    iget-object v3, p0, Landroidx/media3/session/b0;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;

    iget-object v4, p0, Landroidx/media3/session/b0;->i:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;

    invoke-static {v2, v0, v1, v3, v4}, Landroidx/media3/session/MediaSessionLegacyStub;->w(Landroidx/media3/session/MediaSessionLegacyStub;Landroidx/media3/session/SessionCommand;ILandroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/b0;->i:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/media3/session/b0;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v2, p0, Landroidx/media3/session/b0;->h:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, p0, Landroidx/media3/session/b0;->f:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaControllerImplLegacy;

    iget v4, p0, Landroidx/media3/session/b0;->e:I

    invoke-static {v3, v1, v2, v0, v4}, Landroidx/media3/session/MediaControllerImplLegacy;->r(Landroidx/media3/session/MediaControllerImplLegacy;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/ArrayList;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
