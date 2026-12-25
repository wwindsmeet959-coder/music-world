.class public final synthetic Landroidx/media3/common/util/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/media3/common/util/b;->d:I

    iput-object p3, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    iput p1, p0, Landroidx/media3/common/util/b;->e:I

    iput-object p4, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/common/util/b;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    iput p3, p0, Landroidx/media3/common/util/b;->e:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Landroidx/media3/common/util/b;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    check-cast v0, Lu1/a;

    iget-object v0, v0, Lu1/a;->b:Lu1/d;

    iget v1, p0, Landroidx/media3/common/util/b;->e:I

    iget-object v2, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    check-cast v2, Ljava/io/Serializable;

    invoke-interface {v0, v1, v2}, Lu1/d;->b(ILjava/io/Serializable;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    check-cast v0, [S

    iget-object v1, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget v2, p0, Landroidx/media3/common/util/b;->e:I

    invoke-static {v1, v2, v0}, Lcom/ar/music/app/playback/LaunchSound;->b(Landroid/content/Context;I[S)V

    return-void

    :pswitch_1
    const-string v0, "this$0"

    iget-object v1, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    check-cast v1, Lc/k;

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "$e"

    iget-object v2, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    check-cast v2, Landroid/content/IntentSender$SendIntentException;

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v3, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    invoke-virtual {v0, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const-string v3, "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    move-result-object v0

    const/4 v2, 0x0

    iget v3, p0, Landroidx/media3/common/util/b;->e:I

    invoke-virtual {v1, v3, v2, v0}, Lc/k;->a(IILandroid/content/Intent;)Z

    return-void

    :pswitch_2
    iget v0, p0, Landroidx/media3/common/util/b;->e:I

    iget-object v1, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;

    iget-object v2, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/exoplayer/drm/DrmSessionEventListener;

    invoke-static {v1, v2, v0}, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;->c(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;I)V

    return-void

    :pswitch_3
    iget-object v0, p0, Landroidx/media3/common/util/b;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    iget v1, p0, Landroidx/media3/common/util/b;->e:I

    iget-object v2, p0, Landroidx/media3/common/util/b;->g:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/ListenerSet$Event;

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/ListenerSet;->a(Ljava/util/concurrent/CopyOnWriteArraySet;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
