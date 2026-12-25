.class public final synthetic Landroidx/media3/session/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/session/MediaControllerStub$ControllerTask;
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;
.implements Landroidx/media3/session/MediaSessionStub$MediaItemsWithStartPositionPlayerTask;
.implements Landroidx/media3/common/util/Consumer;
.implements Landroidx/media3/session/MediaSessionStub$MediaItemPlayerTask;
.implements LY1/d;
.implements Landroidx/media3/session/DefaultMediaNotificationProvider$NotificationIdProvider;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/T;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/T;->d:I

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-interface {p1}, Landroidx/media3/common/Player;->clearMediaItems()V

    return-void

    :pswitch_1
    invoke-static {p1}, Landroidx/media3/session/MediaSessionStub;->b0(Landroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_2
    invoke-interface {p1}, Landroidx/media3/common/Player;->prepare()V

    return-void

    :pswitch_3
    invoke-virtual {p1}, Landroidx/media3/session/PlayerWrapper;->stop()V

    return-void

    :pswitch_4
    invoke-static {p1}, Landroidx/media3/session/MediaSessionStub;->N(Landroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_5
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekToNext()V

    return-void

    :pswitch_6
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekForward()V

    return-void

    :pswitch_7
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekToPreviousMediaItem()V

    return-void

    :pswitch_8
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekToPrevious()V

    return-void

    :pswitch_9
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekBack()V

    return-void

    :pswitch_a
    invoke-static {p1}, Landroidx/media3/session/MediaSessionStub;->F(Landroidx/media3/session/PlayerWrapper;)V

    return-void

    :pswitch_b
    invoke-interface {p1}, Landroidx/media3/common/Player;->seekToNextMediaItem()V

    return-void

    :pswitch_c
    invoke-interface {p1}, Landroidx/media3/common/Player;->pause()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Landroidx/media3/session/T;->d:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    check-cast p1, Landroidx/media3/common/MediaItem;

    invoke-virtual {p1}, Landroidx/media3/common/MediaItem;->toBundleIncludeLocalConfiguration()Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Landroid/os/Bundle;

    invoke-static {p1}, Landroidx/media3/common/MediaItem;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/MediaItem;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Landroidx/media3/common/MediaItem;

    invoke-virtual {p1}, Landroidx/media3/common/MediaItem;->toBundle()Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Landroidx/media3/session/CommandButton;

    invoke-virtual {p1}, Landroidx/media3/session/CommandButton;->toBundle()Landroid/os/Bundle;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public getNotificationId(Landroidx/media3/session/MediaSession;)I
    .locals 1

    iget v0, p0, Landroidx/media3/session/T;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Landroidx/media3/session/DefaultMediaNotificationProvider$Builder;->b(Landroidx/media3/session/MediaSession;)I

    move-result p1

    return p1

    :pswitch_0
    invoke-static {p1}, Landroidx/media3/session/DefaultMediaNotificationProvider;->a(Landroidx/media3/session/MediaSession;)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {p1}, Landroidx/media3/session/MediaControllerImplBase;->A(Landroidx/media3/common/Player$Listener;)V

    return-void
.end method

.method public run(Landroidx/media3/session/MediaControllerImplBase;)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/session/T;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1}, Landroidx/media3/session/MediaControllerStub;->m(Landroidx/media3/session/MediaControllerImplBase;)V

    return-void

    :pswitch_0
    invoke-virtual {p1}, Landroidx/media3/session/MediaControllerImplBase;->onRenderedFirstFrame()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 0

    .line 2
    invoke-interface {p1, p2}, Landroidx/media3/session/MediaSession$ControllerCb;->onRenderedFirstFrame(I)V

    return-void
.end method

.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V
    .locals 1

    .line 3
    iget v0, p0, Landroidx/media3/session/T;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->l0(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void

    :pswitch_0
    invoke-static {p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->y(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$ControllerInfo;Ljava/util/List;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_0
    .end packed-switch
.end method

.method public run(Landroidx/media3/session/PlayerWrapper;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;)V
    .locals 0

    .line 4
    invoke-static {p1, p2}, Landroidx/media3/session/MediaUtils;->setMediaItemsWithStartIndexAndPosition(Landroidx/media3/common/Player;Landroidx/media3/session/MediaSession$MediaItemsWithStartPosition;)V

    return-void
.end method
