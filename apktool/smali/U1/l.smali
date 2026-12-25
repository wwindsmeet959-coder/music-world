.class public final LU1/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:LU1/i;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/os/PowerManager;

.field public final c:Landroid/hardware/display/DisplayManager;

.field public final d:LT2/Q;

.field public final e:LT2/Q;

.field public final f:LU1/j;

.field public final g:LU1/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LU1/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LU1/l;->Companion:LU1/i;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/l;->a:Landroid/content/Context;

    const-class v0, Landroid/os/PowerManager;

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    iput-object v0, p0, LU1/l;->b:Landroid/os/PowerManager;

    const-class v0, Landroid/hardware/display/DisplayManager;

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/display/DisplayManager;

    iput-object v0, p0, LU1/l;->c:Landroid/hardware/display/DisplayManager;

    invoke-virtual {p0}, LU1/l;->a()LU1/a;

    move-result-object v0

    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, LU1/l;->d:LT2/Q;

    iput-object v0, p0, LU1/l;->e:LT2/Q;

    new-instance v0, LU1/k;

    invoke-direct {v0, p0}, LU1/k;-><init>(LU1/l;)V

    new-instance v1, LU1/j;

    invoke-direct {v1, p0}, LU1/j;-><init>(LU1/l;)V

    iput-object v1, p0, LU1/l;->f:LU1/j;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v2, 0x0

    const/16 v3, 0x1d

    if-lt v1, v3, :cond_0

    new-instance v1, LU1/h;

    invoke-direct {v1, p0}, LU1/h;-><init>(LU1/l;)V

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    iput-object v1, p0, LU1/l;->g:LU1/h;

    :try_start_0
    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v4, "android.os.action.POWER_SAVE_MODE_CHANGED"

    invoke-virtual {v1, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.BATTERY_CHANGED"

    invoke-virtual {v1, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    :try_start_1
    iget-object p1, p0, LU1/l;->c:Landroid/hardware/display/DisplayManager;

    if-eqz p1, :cond_1

    iget-object v0, p0, LU1/l;->f:LU1/j;

    invoke-virtual {p1, v0, v2}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_2
    iget-object p1, p0, LU1/l;->g:LU1/h;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v3, :cond_2

    if-eqz p1, :cond_2

    :try_start_2
    iget-object v0, p0, LU1/l;->b:Landroid/os/PowerManager;

    if-eqz v0, :cond_2

    invoke-static {v0, p1}, LA0/b;->w(Landroid/os/PowerManager;LU1/h;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_2
    :goto_3
    return-void
.end method


# virtual methods
.method public final a()LU1/a;
    .locals 18

    move-object/from16 v1, p0

    iget-object v2, v1, LU1/l;->a:Landroid/content/Context;

    const/4 v3, 0x1

    const/4 v4, 0x0

    iget-object v5, v1, LU1/l;->b:Landroid/os/PowerManager;

    if-eqz v5, :cond_0

    :try_start_0
    invoke-virtual {v5}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    move-result v0

    if-ne v0, v3, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v4

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_2
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v7, v0, Lq2/k;

    if-eqz v7, :cond_1

    move-object v0, v6

    :cond_1
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1d

    if-lt v0, v6, :cond_4

    if-eqz v5, :cond_2

    :try_start_1
    invoke-static {v5}, LA0/b;->b(Landroid/os/PowerManager;)I

    move-result v0

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_2
    move v0, v4

    :goto_3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :goto_4
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_5
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    instance-of v6, v0, Lq2/k;

    if-eqz v6, :cond_3

    move-object v0, v5

    :cond_3
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move v10, v0

    goto :goto_6

    :cond_4
    move v10, v4

    :goto_6
    const/4 v5, 0x0

    :try_start_2
    const-string v0, "activity"

    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v6, v0, Landroid/app/ActivityManager;

    if-eqz v6, :cond_5

    check-cast v0, Landroid/app/ActivityManager;

    goto :goto_7

    :catchall_2
    move-exception v0

    goto :goto_b

    :cond_5
    move-object v0, v5

    :goto_7
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    move-result v6

    if-ne v6, v3, :cond_6

    goto :goto_9

    :cond_6
    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroid/app/ActivityManager;->getMemoryClass()I

    move-result v0

    goto :goto_8

    :cond_7
    const/16 v0, 0x200

    :goto_8
    const/16 v6, 0xc0

    if-ge v0, v6, :cond_8

    :goto_9
    move v0, v3

    goto :goto_a

    :cond_8
    move v0, v4

    :goto_a
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_c

    :goto_b
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_c
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v7, v0, Lq2/k;

    if-eqz v7, :cond_9

    move-object v0, v6

    :cond_9
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    :try_start_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1e

    if-lt v0, v6, :cond_a

    invoke-static {v2}, LE0/h;->l(Landroid/content/Context;)Landroid/view/Display;

    move-result-object v0

    goto :goto_e

    :catchall_3
    move-exception v0

    goto :goto_d

    :cond_a
    iget-object v0, v1, LU1/l;->c:Landroid/hardware/display/DisplayManager;

    if-eqz v0, :cond_b

    invoke-virtual {v0, v4}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_e

    :cond_b
    move-object v0, v5

    goto :goto_e

    :goto_d
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_e
    instance-of v2, v0, Lq2/k;

    if-eqz v2, :cond_c

    move-object v0, v5

    :cond_c
    move-object v2, v0

    check-cast v2, Landroid/view/Display;

    const/high16 v6, 0x42700000    # 60.0f

    if-eqz v2, :cond_d

    :try_start_4
    invoke-virtual {v2}, Landroid/view/Display;->getRefreshRate()F

    move-result v0

    goto :goto_f

    :catchall_4
    move-exception v0

    goto :goto_10

    :cond_d
    move v0, v6

    :goto_f
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_11

    :goto_10
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_11
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    instance-of v7, v0, Lq2/k;

    if-eqz v7, :cond_e

    move-object v0, v6

    :cond_e
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v7

    if-eqz v2, :cond_f

    :try_start_5
    invoke-virtual {v2}, Landroid/view/Display;->getMode()Landroid/view/Display$Mode;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto :goto_12

    :catchall_5
    move-exception v0

    move-object v6, v0

    invoke-static {v6}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    goto :goto_12

    :cond_f
    move-object v0, v5

    :goto_12
    instance-of v6, v0, Lq2/k;

    if-eqz v6, :cond_10

    move-object v0, v5

    :cond_10
    move-object v6, v0

    check-cast v6, Landroid/view/Display$Mode;

    if-eqz v2, :cond_11

    :try_start_6
    invoke-virtual {v2}, Landroid/view/Display;->getSupportedModes()[Landroid/view/Display$Mode;

    move-result-object v0

    if-eqz v0, :cond_11

    invoke-static {v0}, Lr2/k;->K([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    goto :goto_13

    :catchall_6
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    goto :goto_13

    :cond_11
    move-object v0, v5

    :goto_13
    instance-of v2, v0, Lq2/k;

    if-eqz v2, :cond_12

    move-object v0, v5

    :cond_12
    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_13

    sget-object v0, Lr2/t;->d:Lr2/t;

    :cond_13
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_14
    :goto_14
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_17

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v13, v9

    check-cast v13, Landroid/view/Display$Mode;

    if-eqz v6, :cond_16

    invoke-virtual {v13}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v14

    invoke-virtual {v6}, Landroid/view/Display$Mode;->getPhysicalWidth()I

    move-result v15

    if-ne v14, v15, :cond_15

    invoke-virtual {v13}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v13

    invoke-virtual {v6}, Landroid/view/Display$Mode;->getPhysicalHeight()I

    move-result v14

    if-ne v13, v14, :cond_15

    goto :goto_15

    :cond_15
    move v13, v4

    goto :goto_16

    :cond_16
    :goto_15
    move v13, v3

    :goto_16
    if-eqz v13, :cond_14

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_17
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_18

    goto :goto_17

    :cond_18
    move-object v0, v2

    :goto_17
    new-instance v2, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/Display$Mode;

    invoke-virtual {v6}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1a
    :goto_19
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    const/16 v9, 0x18

    if-gt v9, v8, :cond_1b

    const/16 v9, 0xf1

    if-ge v8, v9, :cond_1b

    move v8, v3

    goto :goto_1a

    :cond_1b
    move v8, v4

    :goto_1a
    if-eqz v8, :cond_1a

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_1c
    invoke-static {v0}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lr2/l;->S(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    const/16 v2, 0x3c

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v8, 0x5a

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/16 v13, 0x78

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array {v6, v9, v14}, [Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v6}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v9

    invoke-interface {v0, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v9

    :cond_1d
    invoke-interface {v9}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v14

    if-eqz v14, :cond_1f

    invoke-interface {v9}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, Ljava/lang/Number;

    invoke-virtual {v15}, Ljava/lang/Number;->intValue()I

    move-result v15

    if-gt v15, v13, :cond_1e

    move v15, v3

    goto :goto_1b

    :cond_1e
    move v15, v4

    :goto_1b
    if-eqz v15, :cond_1d

    goto :goto_1c

    :cond_1f
    move-object v14, v5

    :goto_1c
    check-cast v14, Ljava/lang/Integer;

    if-eqz v14, :cond_20

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto/16 :goto_22

    :cond_20
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v9

    invoke-interface {v6, v9}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v6

    :goto_1d
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v9

    if-eqz v9, :cond_26

    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Ljava/lang/Number;

    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    move-result v14

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_21

    goto :goto_20

    :cond_21
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_1e
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_24

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Number;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v16

    sub-int v16, v16, v14

    invoke-static/range {v16 .. v16}, Ljava/lang/Math;->abs(I)I

    move-result v3

    const/4 v4, 0x2

    if-gt v3, v4, :cond_22

    const/4 v3, 0x1

    goto :goto_1f

    :cond_22
    const/4 v3, 0x0

    :goto_1f
    if-eqz v3, :cond_23

    const/4 v4, 0x1

    goto :goto_20

    :cond_23
    const/4 v3, 0x1

    const/4 v4, 0x0

    goto :goto_1e

    :cond_24
    const/4 v4, 0x0

    :goto_20
    if-eqz v4, :cond_25

    move-object v5, v9

    goto :goto_21

    :cond_25
    const/4 v3, 0x1

    const/4 v4, 0x0

    goto :goto_1d

    :cond_26
    :goto_21
    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_27

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_22

    :cond_27
    invoke-static {v0}, Lr2/l;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_28

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_22

    :cond_28
    move v5, v2

    :goto_22
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_29

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_26

    :cond_29
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    const/16 v9, 0x30

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/16 v17, 0x90

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v9, v14, v15, v8, v2}, [Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v2, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2b

    if-gt v6, v13, :cond_2a

    goto :goto_24

    :cond_2a
    const/4 v2, 0x0

    goto :goto_25

    :cond_2b
    :goto_24
    const/4 v2, 0x1

    :goto_25
    if-eqz v2, :cond_2c

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    const/16 v2, 0x3c

    const/16 v8, 0x5a

    goto :goto_23

    :cond_2d
    invoke-static {v3}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    :goto_26
    int-to-float v8, v5

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2e

    const/16 v2, 0x3c

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :cond_2e
    move-object v9, v0

    new-instance v0, LU1/a;

    move-object v6, v0

    invoke-direct/range {v6 .. v12}, LU1/a;-><init>(FFLjava/util/List;IZZ)V

    return-object v0
.end method
