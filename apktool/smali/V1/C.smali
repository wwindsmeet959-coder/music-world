.class public final LV1/C;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Landroid/app/Activity;

.field public final synthetic e:LJ/c0;


# direct methods
.method public constructor <init>(Landroid/app/Activity;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/C;->d:Landroid/app/Activity;

    iput-object p2, p0, LV1/C;->e:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LV1/C;

    iget-object v0, p0, LV1/C;->e:LJ/c0;

    iget-object v1, p0, LV1/C;->d:Landroid/app/Activity;

    invoke-direct {p1, v1, v0, p2}, LV1/C;-><init>(Landroid/app/Activity;LJ/c0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/C;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/C;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/C;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object v0, p0, LV1/C;->d:Landroid/app/Activity;

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    iget-object v1, p0, LV1/C;->e:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->V:LU1/n;

    iget-object v2, v2, LU1/n;->d:LU1/a;

    iget-boolean v2, v2, LU1/a;->e:Z

    if-nez v2, :cond_16

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v1, v1, LV1/j4;->V:LU1/n;

    iget v1, v1, LU1/n;->c:I

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_1

    invoke-static {v0}, LE0/h;->k(Landroid/app/Activity;)Landroid/view/Display;

    move-result-object v2

    if-nez v2, :cond_2

    goto/16 :goto_8

    :cond_1
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v2

    if-nez v2, :cond_2

    goto/16 :goto_8

    :cond_2
    :try_start_0
    invoke-virtual {v2}, Landroid/view/Display;->getMode()Landroid/view/Display$Mode;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v3

    invoke-static {v3}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v3

    :goto_0
    instance-of v4, v3, Lq2/k;

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    move-object v3, v5

    :cond_3
    check-cast v3, Landroid/view/Display$Mode;

    if-nez v3, :cond_4

    goto/16 :goto_8

    :cond_4
    :try_start_1
    invoke-virtual {v2}, Landroid/view/Display;->getSupportedModes()[Landroid/view/Display$Mode;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {v2}, Lr2/k;->K([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v2

    goto :goto_1

    :cond_5
    move-object v2, v5

    goto :goto_2

    :goto_1
    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v2

    :goto_2
    instance-of v4, v2, Lq2/k;

    if-eqz v4, :cond_6

    move-object v2, v5

    :cond_6
    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_7

    sget-object v2, Lr2/t;->d:Lr2/t;

    :cond_7
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8

    goto/16 :goto_8

    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_9
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Landroid/view/Display$Mode;

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v9

    invoke-virtual {v3}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v10

    if-ne v9, v10, :cond_9

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v8

    invoke-virtual {v3}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v9

    if-ne v8, v9, :cond_9

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_a
    const/16 v6, 0x3c

    const/16 v7, 0x78

    invoke-static {v1, v6, v7}, LE1/b;->C(III)I

    move-result v1

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_b

    goto :goto_4

    :cond_b
    move-object v2, v4

    :goto_4
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_c
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/high16 v7, 0x3f800000    # 1.0f

    if-eqz v6, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Landroid/view/Display$Mode;

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v8

    int-to-float v9, v1

    add-float/2addr v9, v7

    cmpg-float v7, v8, v9

    if-gtz v7, :cond_c

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_d
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_e

    goto :goto_6

    :cond_e
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_f

    goto :goto_6

    :cond_f
    move-object v4, v5

    check-cast v4, Landroid/view/Display$Mode;

    invoke-virtual {v4}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v4

    :cond_10
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Landroid/view/Display$Mode;

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v8

    invoke-static {v4, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v9

    if-gez v9, :cond_11

    move-object v5, v6

    move v4, v8

    :cond_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_10

    :goto_6
    check-cast v5, Landroid/view/Display$Mode;

    if-nez v5, :cond_12

    goto :goto_8

    :cond_12
    invoke-virtual {v3}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v2

    int-to-float v1, v1

    sub-float/2addr v1, v7

    cmpl-float v1, v2, v1

    if-ltz v1, :cond_13

    invoke-virtual {v3}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v1

    invoke-virtual {v5}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    cmpg-float v1, v1, v7

    if-gez v1, :cond_13

    goto :goto_8

    :cond_13
    invoke-virtual {v5}, Landroid/view/Display$Mode;->getModeId()I

    move-result v1

    invoke-virtual {v3}, Landroid/view/Display$Mode;->getModeId()I

    move-result v2

    if-ne v1, v2, :cond_14

    goto :goto_8

    :cond_14
    :try_start_2
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    invoke-virtual {v5}, Landroid/view/Display$Mode;->getModeId()I

    move-result v2

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->preferredDisplayModeId:I

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_7
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v2, v0, Lq2/k;

    if-eqz v2, :cond_15

    move-object v0, v1

    :cond_15
    check-cast v0, Ljava/lang/Boolean;

    :cond_16
    :goto_8
    return-object p1
.end method
