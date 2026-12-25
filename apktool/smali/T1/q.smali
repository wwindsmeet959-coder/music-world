.class public final LT1/q;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lcom/ar/music/app/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/MainActivity;I)V
    .locals 0

    iput p2, p0, LT1/q;->e:I

    iput-object p1, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LT1/q;->e:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lc/z;

    new-instance v1, LF/t;

    iget-object v2, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    const/16 v3, 0x8

    invoke-direct {v1, v3, v2}, LF/t;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1}, Lc/z;-><init>(LF/t;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v1, v3, :cond_1

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, LV1/f2;

    const/16 v4, 0x9

    invoke-direct {v3, v2, v0, v4}, LV1/f2;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    new-instance v1, Lc/f;

    invoke-direct {v1, v0, v2}, Lc/f;-><init>(Lc/z;Lcom/ar/music/app/MainActivity;)V

    iget-object v2, v2, Lc/l;->d:Landroidx/lifecycle/v;

    invoke-virtual {v2, v1}, Landroidx/lifecycle/v;->a(Landroidx/lifecycle/s;)V

    :cond_1
    :goto_0
    return-object v0

    :pswitch_0
    new-instance v0, Lc/r;

    iget-object v1, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    new-instance v2, LT1/q;

    const/4 v3, 0x4

    invoke-direct {v2, v1, v3}, LT1/q;-><init>(Lcom/ar/music/app/MainActivity;I)V

    iget-object v1, v1, Lc/l;->i:Lc/j;

    invoke-direct {v0, v1, v2}, Lc/r;-><init>(Ljava/util/concurrent/Executor;LT1/q;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Lc/l;->reportFullyDrawn()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    new-instance v0, Landroidx/lifecycle/Q;

    iget-object v1, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v3

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    invoke-direct {v0, v2, v1, v3}, Landroidx/lifecycle/Q;-><init>(Landroid/app/Application;Lcom/ar/music/app/MainActivity;Landroid/os/Bundle;)V

    return-object v0

    :pswitch_3
    iget-object v0, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Lc/l;->c()Lr1/d;

    move-result-object v0

    return-object v0

    :pswitch_4
    iget-object v0, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Lc/l;->d()LP1/n;

    move-result-object v0

    return-object v0

    :pswitch_5
    iget-object v0, p0, LT1/q;->f:Lcom/ar/music/app/MainActivity;

    iget-object v1, v0, Lc/l;->t:Lq2/n;

    invoke-virtual {v1}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/V;

    invoke-static {v0, v1}, Lk2/a;->a(Lc/l;Landroidx/lifecycle/V;)Landroidx/lifecycle/V;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
