.class public final Lcom/google/common/util/concurrent/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV2/g;Ljava/lang/Runnable;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lcom/google/common/util/concurrent/u;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Ld1/A;LA/A;Landroid/animation/ValueAnimator;)V
    .locals 0

    const/4 p2, 0x4

    iput p2, p0, Lcom/google/common/util/concurrent/u;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    iput-object p4, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/google/common/util/concurrent/u;->d:I

    iput-object p1, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    iput-object p2, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lcom/google/common/util/concurrent/u;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, Ld1/v;->g(Landroid/view/View;)V

    iget-object v0, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v0, Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void

    :pswitch_0
    const/4 v0, 0x0

    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    sget-object v2, Lu2/j;->d:Lu2/j;

    invoke-static {v1, v2}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    :goto_0
    iget-object v1, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v1, LV2/g;

    invoke-virtual {v1}, LV2/g;->V()Ljava/lang/Runnable;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    iput-object v2, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    const/16 v2, 0x10

    if-lt v0, v2, :cond_0

    iget-object v2, v1, LV2/g;->g:LQ2/s;

    invoke-virtual {v2, v1}, LQ2/s;->T(Lu2/i;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, v1, p0}, LQ2/s;->R(Lu2/i;Ljava/lang/Runnable;)V

    :goto_1
    return-void

    :pswitch_1
    iget-object v0, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    check-cast v0, LQ2/h;

    iget-object v1, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v1, LR2/d;

    invoke-virtual {v0, v1}, LQ2/h;->B(LQ2/s;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v0, LQ2/h;

    iget-object v1, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    check-cast v1, LQ2/O;

    invoke-virtual {v0, v1}, LQ2/h;->B(LQ2/s;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lcom/google/common/util/concurrent/u;->e:Ljava/lang/Object;

    check-cast v0, Lcom/google/common/util/concurrent/A;

    instance-of v1, v0, Ld2/a;

    iget-object v2, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/t;

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Ld2/a;

    invoke-virtual {v1}, Ld2/a;->tryInternalFastPathGetFailure()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-interface {v2, v1}, Lcom/google/common/util/concurrent/t;->onFailure(Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_2
    :try_start_1
    invoke-static {v0}, Landroid/support/v4/media/session/b;->N(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {v2, v0}, Lcom/google/common/util/concurrent/t;->onSuccess(Ljava/lang/Object;)V

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-interface {v2, v0}, Lcom/google/common/util/concurrent/t;->onFailure(Ljava/lang/Throwable;)V

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    invoke-interface {v2, v0}, Lcom/google/common/util/concurrent/t;->onFailure(Ljava/lang/Throwable;)V

    :goto_2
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

.method public toString()Ljava/lang/String;
    .locals 4

    iget v0, p0, Lcom/google/common/util/concurrent/u;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, LI0/h;

    const-class v1, Lcom/google/common/util/concurrent/u;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LI0/h;-><init>(Ljava/lang/String;)V

    new-instance v1, LA/A;

    const/16 v2, 0xd

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LA/A;-><init>(IZ)V

    iget-object v2, v0, LI0/h;->g:Ljava/lang/Object;

    check-cast v2, LA/A;

    iput-object v1, v2, LA/A;->e:Ljava/lang/Object;

    iput-object v1, v0, LI0/h;->g:Ljava/lang/Object;

    iget-object v2, p0, Lcom/google/common/util/concurrent/u;->f:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/t;

    iput-object v2, v1, LA/A;->f:Ljava/lang/Object;

    invoke-virtual {v0}, LI0/h;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
