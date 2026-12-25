.class public final synthetic Landroidx/media3/session/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/PlayerInfo;

.field public final synthetic f:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/PlayerInfo;Ljava/lang/Integer;I)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/D;->d:I

    iput-object p1, p0, Landroidx/media3/session/D;->e:Landroidx/media3/session/PlayerInfo;

    iput-object p2, p0, Landroidx/media3/session/D;->f:Ljava/lang/Integer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Landroidx/media3/session/D;->d:I

    check-cast p1, Landroidx/media3/common/Player$Listener;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/D;->e:Landroidx/media3/session/PlayerInfo;

    iget-object v1, p0, Landroidx/media3/session/D;->f:Ljava/lang/Integer;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->W0(Landroidx/media3/session/PlayerInfo;Ljava/lang/Integer;Landroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/D;->e:Landroidx/media3/session/PlayerInfo;

    iget-object v1, p0, Landroidx/media3/session/D;->f:Ljava/lang/Integer;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->q(Landroidx/media3/session/PlayerInfo;Ljava/lang/Integer;Landroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/D;->e:Landroidx/media3/session/PlayerInfo;

    iget-object v1, p0, Landroidx/media3/session/D;->f:Ljava/lang/Integer;

    invoke-static {v0, v1, p1}, Landroidx/media3/session/MediaControllerImplBase;->D(Landroidx/media3/session/PlayerInfo;Ljava/lang/Integer;Landroidx/media3/common/Player$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
