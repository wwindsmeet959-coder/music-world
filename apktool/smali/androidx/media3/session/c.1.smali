.class public final synthetic Landroidx/media3/session/c;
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


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/ConnectedControllersManager;Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, Landroidx/media3/session/c;->d:I

    iput-object p1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Landroidx/media3/session/c;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionImpl;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionStub$MediaItemPlayerTask;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-static {v0, v2, v1, v3}, Landroidx/media3/session/MediaSessionStub;->v0(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/MediaSessionStub$MediaItemPlayerTask;Ljava/util/List;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionImpl;

    iget-object v1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionStub;

    iget-object v2, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/IMediaController;

    invoke-static {v1, v2, v0, v3}, Landroidx/media3/session/MediaSessionStub;->Y(Landroidx/media3/session/MediaSessionStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/IMediaController;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/G;

    iget-object v1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/Consumer;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Lcom/google/common/util/concurrent/A;

    invoke-static {v1, v0, v2, v3}, Landroidx/media3/session/MediaSessionStub;->w0(Landroidx/media3/session/MediaSessionImpl;Lcom/google/common/util/concurrent/G;Landroidx/media3/common/util/Consumer;Lcom/google/common/util/concurrent/A;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ConditionVariable;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionServiceLegacyStub;

    iget-object v3, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-static {v2, v1, v3, v0}, Landroidx/media3/session/MediaSessionServiceLegacyStub;->a(Landroidx/media3/session/MediaSessionServiceLegacyStub;Ljava/util/concurrent/atomic/AtomicReference;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/common/util/ConditionVariable;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v2, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSessionLegacyStub$ControllerLegacyCbForBroadcast;

    iget-object v3, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-static {v2, v1, v3, v0}, Landroidx/media3/session/MediaSessionLegacyStub$ControllerLegacyCbForBroadcast;->a(Landroidx/media3/session/MediaSessionLegacyStub$ControllerLegacyCbForBroadcast;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/ArrayList;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaNotificationManager$MediaControllerListener;

    iget-object v1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaNotificationManager;

    iget-object v2, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/A;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaSession;

    invoke-static {v1, v2, v0, v3}, Landroidx/media3/session/MediaNotificationManager;->h(Landroidx/media3/session/MediaNotificationManager;Lcom/google/common/util/concurrent/A;Landroidx/media3/session/MediaNotificationManager$MediaControllerListener;Landroidx/media3/session/MediaSession;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaNotificationManager;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaController;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Landroid/os/Bundle;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaNotificationManager;->g(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaController;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    :pswitch_6
    iget-object v0, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaLibrarySessionImpl;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/A;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaLibrarySessionImpl;->R(Landroidx/media3/session/MediaLibrarySessionImpl;Lcom/google/common/util/concurrent/A;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/lang/String;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v1, v0, v2, v3}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->k(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Ljava/lang/String;)V

    return-void

    :pswitch_8
    iget-object v0, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    iget-object v3, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v1, v0, v2, v3}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->b(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroid/os/Bundle;Ljava/lang/String;)V

    return-void

    :pswitch_9
    iget-object v0, p0, Landroidx/media3/session/c;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/ConnectedControllersManager;

    iget-object v1, p0, Landroidx/media3/session/c;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v2, p0, Landroidx/media3/session/c;->h:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;

    iget-object v3, p0, Landroidx/media3/session/c;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/ConnectedControllersManager;->a(Landroidx/media3/session/ConnectedControllersManager;Ljava/util/concurrent/atomic/AtomicBoolean;Landroidx/media3/session/ConnectedControllersManager$ConnectedControllerRecord;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
