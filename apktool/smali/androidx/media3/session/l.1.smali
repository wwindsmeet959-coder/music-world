.class public final synthetic Landroidx/media3/session/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaControllerHolder;

.field public final synthetic f:Landroidx/media3/session/MediaController;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerHolder;Landroidx/media3/session/MediaController;I)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/l;->d:I

    iput-object p1, p0, Landroidx/media3/session/l;->e:Landroidx/media3/session/MediaControllerHolder;

    iput-object p2, p0, Landroidx/media3/session/l;->f:Landroidx/media3/session/MediaController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Landroidx/media3/session/l;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/l;->e:Landroidx/media3/session/MediaControllerHolder;

    iget-object v1, p0, Landroidx/media3/session/l;->f:Landroidx/media3/session/MediaController;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaControllerHolder;->j(Landroidx/media3/session/MediaControllerHolder;Landroidx/media3/session/MediaController;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/l;->e:Landroidx/media3/session/MediaControllerHolder;

    iget-object v1, p0, Landroidx/media3/session/l;->f:Landroidx/media3/session/MediaController;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaController$Builder;->a(Landroidx/media3/session/MediaControllerHolder;Landroidx/media3/session/MediaController;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
