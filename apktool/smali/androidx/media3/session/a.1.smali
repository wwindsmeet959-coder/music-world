.class public final synthetic Landroidx/media3/session/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/ConnectedControllersManager;Landroidx/media3/session/ConnectedControllersManager$AsyncCommand;Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/a;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p6, p0, Landroidx/media3/session/a;->d:I

    iput-object p1, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/session/a;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/legacy/MediaControllerCompat;

    iget-object v1, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/G;

    iget-object v2, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/legacy/MediaSessionCompat$Token;

    iget-object v4, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    check-cast v4, Landroid/content/Context;

    invoke-static {v4, v2, v3, v0, v1}, Landroidx/media3/session/SessionToken;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/media3/session/legacy/MediaSessionCompat$Token;Landroidx/media3/session/legacy/MediaControllerCompat;Lcom/google/common/util/concurrent/G;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaController;

    iget-object v1, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSession;

    iget-object v2, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaNotificationManager;

    iget-object v4, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    check-cast v4, Landroid/os/Bundle;

    invoke-static {v3, v1, v2, v4, v0}, Landroidx/media3/session/MediaNotificationManager;->d(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;Ljava/lang/String;Landroid/os/Bundle;Landroidx/media3/session/MediaController;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ConditionVariable;

    iget-object v1, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v3, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v4, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v3, v1, v2, v4, v0}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->q(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/common/util/ConditionVariable;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/G;

    iget-object v2, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v3, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    check-cast v3, LZ1/Y;

    iget-object v4, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    invoke-static {v4, v2, v3, v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->f(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Ljava/util/concurrent/atomic/AtomicInteger;LZ1/Y;Ljava/util/ArrayList;Lcom/google/common/util/concurrent/G;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/a;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v1, p0, Landroidx/media3/session/a;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/ConnectedControllersManager$AsyncCommand;

    iget-object v2, p0, Landroidx/media3/session/a;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v3, p0, Landroidx/media3/session/a;->e:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/ConnectedControllersManager;

    iget-object v4, p0, Landroidx/media3/session/a;->i:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;

    invoke-static {v3, v1, v2, v4, v0}, Landroidx/media3/session/ConnectedControllersManager;->b(Landroidx/media3/session/ConnectedControllersManager;Landroidx/media3/session/ConnectedControllersManager$AsyncCommand;Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
