.class public final synthetic Landroidx/media3/session/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaLibrarySessionImpl;

.field public final synthetic f:Lcom/google/common/util/concurrent/A;

.field public final synthetic g:Landroidx/media3/session/MediaSession$ControllerInfo;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibrarySessionImpl;Lcom/google/common/util/concurrent/A;Landroidx/media3/session/MediaSession$ControllerInfo;I)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/p0;->d:I

    iput-object p1, p0, Landroidx/media3/session/p0;->e:Landroidx/media3/session/MediaLibrarySessionImpl;

    iput-object p2, p0, Landroidx/media3/session/p0;->f:Lcom/google/common/util/concurrent/A;

    iput-object p3, p0, Landroidx/media3/session/p0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroidx/media3/session/p0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/p0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/p0;->e:Landroidx/media3/session/MediaLibrarySessionImpl;

    iget-object v2, p0, Landroidx/media3/session/p0;->f:Lcom/google/common/util/concurrent/A;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaLibrarySessionImpl;->M(Landroidx/media3/session/MediaLibrarySessionImpl;Lcom/google/common/util/concurrent/A;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/p0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/p0;->e:Landroidx/media3/session/MediaLibrarySessionImpl;

    iget-object v2, p0, Landroidx/media3/session/p0;->f:Lcom/google/common/util/concurrent/A;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaLibrarySessionImpl;->Q(Landroidx/media3/session/MediaLibrarySessionImpl;Lcom/google/common/util/concurrent/A;Landroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
