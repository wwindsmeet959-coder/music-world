.class public final synthetic Landroidx/media3/session/N0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/common/MediaItem;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/MediaItem;I)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/N0;->d:I

    iput-object p1, p0, Landroidx/media3/session/N0;->e:Landroidx/media3/common/MediaItem;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Landroidx/media3/session/N0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/N0;->e:Landroidx/media3/common/MediaItem;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->P(Landroidx/media3/common/MediaItem;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/N0;->e:Landroidx/media3/common/MediaItem;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->z(Landroidx/media3/common/MediaItem;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/N0;->e:Landroidx/media3/common/MediaItem;

    invoke-static {v0, p1, p2, p3}, Landroidx/media3/session/MediaSessionStub;->D(Landroidx/media3/common/MediaItem;Landroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSession$ControllerInfo;I)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
