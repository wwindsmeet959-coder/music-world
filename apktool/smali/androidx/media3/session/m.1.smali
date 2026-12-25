.class public final synthetic Landroidx/media3/session/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/m;->d:I

    iput-object p2, p0, Landroidx/media3/session/m;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/m;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/m;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaSessionImpl;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaSessionImpl;->J(Landroidx/media3/session/MediaSessionImpl;Ljava/lang/Runnable;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/m;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaNotificationManager;->f(Landroid/os/Handler;Ljava/lang/Runnable;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/m;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaLibrarySessionImpl;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaLibrarySessionImpl;->S(Landroidx/media3/session/MediaLibrarySessionImpl;Ljava/lang/Runnable;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Landroidx/media3/session/m;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/session/MediaControllerHolder;

    invoke-static {v0, p1}, Landroidx/media3/session/MediaControllerHolder;->i(Landroidx/media3/session/MediaControllerHolder;Ljava/lang/Runnable;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
