.class public final synthetic Landroidx/media3/session/q0;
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


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/media3/session/q0;->d:I

    iput-object p3, p0, Landroidx/media3/session/q0;->f:Ljava/lang/Object;

    iput p1, p0, Landroidx/media3/session/q0;->e:I

    iput-object p4, p0, Landroidx/media3/session/q0;->g:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/media3/session/q0;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionStub$SessionTask;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Landroidx/media3/session/q0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/q0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/q0;->g:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/q0;->h:Ljava/lang/Object;

    iput p4, p0, Landroidx/media3/session/q0;->e:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Landroidx/media3/session/q0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/q0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionStub$SessionTask;

    iget-object v1, p0, Landroidx/media3/session/q0;->g:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSessionImpl;

    iget-object v2, p0, Landroidx/media3/session/q0;->h:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession$ControllerInfo;

    iget v3, p0, Landroidx/media3/session/q0;->e:I

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaSessionStub;->p0(Landroidx/media3/session/MediaSessionStub$SessionTask;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/q0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionLegacyStub$2;

    iget v1, p0, Landroidx/media3/session/q0;->e:I

    iget-object v2, p0, Landroidx/media3/session/q0;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, p0, Landroidx/media3/session/q0;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaSessionLegacyStub$2;->a(Landroidx/media3/session/MediaSessionLegacyStub$2;ILjava/util/List;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/q0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaNotificationManager;

    iget v1, p0, Landroidx/media3/session/q0;->e:I

    iget-object v2, p0, Landroidx/media3/session/q0;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaSession;

    iget-object v3, p0, Landroidx/media3/session/q0;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaNotification;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaNotificationManager;->a(Landroidx/media3/session/MediaNotificationManager;ILandroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
