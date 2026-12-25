.class public final synthetic Landroidx/media3/session/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/r0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/r0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/r0;->g:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/session/r0;->h:Ljava/lang/Object;

    iput-boolean p4, p0, Landroidx/media3/session/r0;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionLegacyStub$1;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;ZLandroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/session/r0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/r0;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/session/r0;->g:Ljava/lang/Object;

    iput-boolean p3, p0, Landroidx/media3/session/r0;->e:Z

    iput-object p4, p0, Landroidx/media3/session/r0;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Landroidx/media3/session/r0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/r0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionLegacyStub$1;

    iget-object v1, p0, Landroidx/media3/session/r0;->g:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;

    iget-boolean v2, p0, Landroidx/media3/session/r0;->e:Z

    iget-object v3, p0, Landroidx/media3/session/r0;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaSessionLegacyStub$1;->a(Landroidx/media3/session/MediaSessionLegacyStub$1;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;ZLandroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/r0;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaNotificationManager;

    iget-object v1, p0, Landroidx/media3/session/r0;->g:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/session/MediaSession;

    iget-object v2, p0, Landroidx/media3/session/r0;->h:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/session/MediaNotification;

    iget-boolean v3, p0, Landroidx/media3/session/r0;->e:Z

    invoke-static {v0, v1, v2, v3}, Landroidx/media3/session/MediaNotificationManager;->b(Landroidx/media3/session/MediaNotificationManager;Landroidx/media3/session/MediaSession;Landroidx/media3/session/MediaNotification;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
