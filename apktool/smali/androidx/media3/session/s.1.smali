.class public final synthetic Landroidx/media3/session/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaControllerImplBase$RemoteSessionTask;
.implements Landroidx/media3/common/util/ListenerSet$IterationFinishedEvent;
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerImplBase;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;I)V
    .locals 0

    iput p2, p0, Landroidx/media3/session/s;->d:I

    iput-object p1, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    check-cast p1, Landroidx/media3/session/MediaController$Listener;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerImplBase;->s(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/MediaController$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    check-cast p1, Landroidx/media3/session/MediaController$Listener;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerImplBase;->u0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/MediaController$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/session/s;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerImplBase;->A0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerImplBase;->H0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/Player$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;Landroidx/media3/common/FlagSet;)V
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->y0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/common/Player$Listener;Landroidx/media3/common/FlagSet;)V

    return-void
.end method

.method public run(Landroidx/media3/session/IMediaSession;I)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/s;->d:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->n(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->U0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->u(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->w0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_4
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->l1(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_5
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->l(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_6
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->g1(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_7
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->t0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_8
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->j1(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_9
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->d1(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_a
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->z(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_b
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->O0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_c
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->I0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_d
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->W(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_e
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->D0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_f
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->r0(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_10
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->c(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    :pswitch_11
    iget-object v0, p0, Landroidx/media3/session/s;->e:Landroidx/media3/session/MediaControllerImplBase;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaControllerImplBase;->x(Landroidx/media3/session/MediaControllerImplBase;Landroidx/media3/session/IMediaSession;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
