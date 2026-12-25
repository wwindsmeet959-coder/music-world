.class public final synthetic LV1/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(ZLandroid/app/Activity;Landroid/content/Context;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/l1;->d:Z

    iput-object p2, p0, LV1/l1;->e:Landroid/app/Activity;

    iput-object p3, p0, LV1/l1;->f:Landroid/content/Context;

    iput p4, p0, LV1/l1;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    check-cast p1, LJ/J;

    const-string v0, "$this$DisposableEffect"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p1, p0, LV1/l1;->d:Z

    if-eqz p1, :cond_13

    iget-object p1, p0, LV1/l1;->e:Landroid/app/Activity;

    if-nez p1, :cond_0

    goto/16 :goto_9

    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->preferredDisplayModeId:I

    iget-object v2, p0, LV1/l1;->f:Landroid/content/Context;

    const-class v3, Landroid/view/WindowManager;

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/WindowManager;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1e

    const/4 v6, 0x0

    if-lt v4, v5, :cond_1

    invoke-static {v2}, LE0/h;->l(Landroid/content/Context;)Landroid/view/Display;

    move-result-object v3

    goto :goto_0

    :cond_1
    if-eqz v3, :cond_2

    invoke-interface {v3}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v3

    goto :goto_0

    :cond_2
    move-object v3, v6

    :goto_0
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Landroid/view/Display;->getMode()Landroid/view/Display$Mode;

    move-result-object v4

    goto :goto_1

    :cond_3
    move-object v4, v6

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Landroid/view/Display;->getSupportedModes()[Landroid/view/Display$Mode;

    move-result-object v3

    goto :goto_2

    :cond_4
    move-object v3, v6

    :goto_2
    const/4 v5, 0x0

    if-nez v3, :cond_5

    new-array v3, v5, [Landroid/view/Display$Mode;

    :cond_5
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    array-length v8, v3

    move v9, v5

    :goto_3
    if-ge v9, v8, :cond_7

    aget-object v10, v3, v9

    if-eqz v4, :cond_6

    invoke-virtual {v10}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v11

    invoke-virtual {v4}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v12

    if-ne v11, v12, :cond_6

    invoke-virtual {v10}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v11

    invoke-virtual {v4}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v12

    if-ne v11, v12, :cond_6

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_7
    :try_start_0
    const-class v8, Landroid/os/PowerManager;

    invoke-virtual {v2, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/PowerManager;

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    move-result v2

    const/4 v8, 0x1

    if-ne v2, v8, :cond_8

    move v5, v8

    goto :goto_4

    :catchall_0
    move-exception v2

    goto :goto_5

    :cond_8
    :goto_4
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :goto_5
    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v2

    :goto_6
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v8, v2, Lq2/k;

    if-eqz v8, :cond_9

    move-object v2, v5

    :cond_9
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-static {v3}, Lr2/k;->K([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_b
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Landroid/view/Display$Mode;

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v8

    const/16 v9, 0x78

    iget v10, p0, LV1/l1;->g:I

    const/16 v11, 0x3c

    invoke-static {v10, v11, v9}, LE1/b;->C(III)I

    move-result v9

    int-to-float v9, v9

    const v10, 0x3f7d70a4    # 0.99f

    add-float/2addr v9, v10

    cmpg-float v8, v8, v9

    if-gtz v8, :cond_b

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_c
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_8

    :cond_d
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-nez v5, :cond_e

    goto :goto_8

    :cond_e
    move-object v5, v6

    check-cast v5, Landroid/view/Display$Mode;

    invoke-virtual {v5}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v5

    :cond_f
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Landroid/view/Display$Mode;

    invoke-virtual {v8}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v8

    invoke-static {v5, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v9

    if-gez v9, :cond_10

    move-object v6, v7

    move v5, v8

    :cond_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_f

    :goto_8
    check-cast v6, Landroid/view/Display$Mode;

    if-nez v2, :cond_12

    if-eqz v6, :cond_12

    if-eqz v4, :cond_11

    invoke-virtual {v6}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v2

    invoke-virtual {v4}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v3

    const/high16 v4, 0x3f000000    # 0.5f

    add-float/2addr v3, v4

    cmpl-float v2, v2, v3

    if-lez v2, :cond_12

    :cond_11
    invoke-virtual {v6}, Landroid/view/Display$Mode;->getModeId()I

    move-result v2

    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->preferredDisplayModeId:I

    invoke-virtual {p1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    :cond_12
    new-instance v0, LV1/q1;

    invoke-direct {v0, p1, v1}, LV1/q1;-><init>(Landroid/view/Window;I)V

    goto :goto_a

    :cond_13
    :goto_9
    new-instance v0, LV1/G;

    const/4 p1, 0x2

    invoke-direct {v0, p1}, LV1/G;-><init>(I)V

    :goto_a
    return-object v0
.end method
