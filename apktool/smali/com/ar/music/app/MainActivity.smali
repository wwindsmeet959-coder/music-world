.class public final Lcom/ar/music/app/MainActivity;
.super Lc/l;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# static fields
.field public static final synthetic B:I


# instance fields
.field public final A:LD0/p;

.field public w:Ll2/f;

.field public volatile x:Ll2/a;

.field public final y:Ljava/lang/Object;

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Lc/l;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/ar/music/app/MainActivity;->y:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ar/music/app/MainActivity;->z:Z

    new-instance v0, LT1/o;

    invoke-direct {v0, p0}, LT1/o;-><init>(Lcom/ar/music/app/MainActivity;)V

    iget-object v1, p0, Lc/l;->e:Le/a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Le/a;->b:Lc/l;

    if-eqz v2, :cond_0

    invoke-virtual {v0, v2}, LT1/o;->a(Lc/l;)V

    :cond_0
    iget-object v1, v1, Le/a;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    new-instance v0, LT1/q;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LT1/q;-><init>(Lcom/ar/music/app/MainActivity;I)V

    new-instance v1, LD0/p;

    const-class v2, LV1/S2;

    invoke-static {v2}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v2

    new-instance v3, LT1/q;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, LT1/q;-><init>(Lcom/ar/music/app/MainActivity;I)V

    new-instance v4, LT1/q;

    const/4 v5, 0x2

    invoke-direct {v4, p0, v5}, LT1/q;-><init>(Lcom/ar/music/app/MainActivity;I)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, LD0/p;->e:Ljava/lang/Object;

    iput-object v3, v1, LD0/p;->f:Ljava/lang/Object;

    iput-object v0, v1, LD0/p;->g:Ljava/lang/Object;

    iput-object v4, v1, LD0/p;->h:Ljava/lang/Object;

    iput-object v1, p0, Lcom/ar/music/app/MainActivity;->A:LD0/p;

    return-void
.end method


# virtual methods
.method public final generatedComponent()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/ar/music/app/MainActivity;->h()Ll2/a;

    move-result-object v0

    invoke-virtual {v0}, Ll2/a;->generatedComponent()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ll2/a;
    .locals 2

    iget-object v0, p0, Lcom/ar/music/app/MainActivity;->x:Ll2/a;

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/ar/music/app/MainActivity;->y:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/ar/music/app/MainActivity;->x:Ll2/a;

    if-nez v1, :cond_0

    new-instance v1, Ll2/a;

    invoke-direct {v1, p0}, Ll2/a;-><init>(Landroid/app/Activity;)V

    iput-object v1, p0, Lcom/ar/music/app/MainActivity;->x:Ll2/a;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/MainActivity;->x:Ll2/a;

    return-object v0
.end method

.method public final i(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lc/l;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object p1

    instance-of p1, p1, Ln2/b;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/ar/music/app/MainActivity;->h()Ll2/a;

    move-result-object p1

    invoke-virtual {p1}, Ll2/a;->b()Ll2/f;

    move-result-object p1

    iput-object p1, p0, Lcom/ar/music/app/MainActivity;->w:Ll2/f;

    invoke-virtual {p1}, Ll2/f;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/MainActivity;->w:Ll2/f;

    invoke-virtual {p0}, Lc/l;->c()Lr1/d;

    move-result-object v0

    invoke-virtual {p1, v0}, Ll2/f;->c(Lr1/c;)V

    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 57

    move-object/from16 v0, p0

    const/4 v1, 0x0

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_0

    new-instance v3, Lb1/c;

    invoke-direct {v3, v0}, Lb1/c;-><init>(Lcom/ar/music/app/MainActivity;)V

    goto :goto_0

    :cond_0
    new-instance v3, LA/G;

    const/16 v4, 0x15

    invoke-direct {v3, v4, v0}, LA/G;-><init>(ILjava/lang/Object;)V

    :goto_0
    invoke-virtual {v3}, LA/G;->o()V

    invoke-virtual/range {p0 .. p1}, Lcom/ar/music/app/MainActivity;->i(Landroid/os/Bundle;)V

    sget v3, Lc/m;->a:I

    sget-object v3, Lc/B;->f:Lc/B;

    new-instance v5, Lc/C;

    invoke-direct {v5, v1, v1, v3}, Lc/C;-><init>(IILD2/c;)V

    sget v4, Lc/m;->a:I

    sget v6, Lc/m;->b:I

    new-instance v7, Lc/C;

    invoke-direct {v7, v4, v6, v3}, Lc/C;-><init>(IILD2/c;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v8

    const-string v4, "window.decorView"

    invoke-static {v4, v8}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const-string v6, "view.resources"

    invoke-static {v6, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v3, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-static {v6, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v3, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_1

    new-instance v2, Lc/q;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :cond_1
    const/16 v3, 0x1d

    if-lt v2, v3, :cond_2

    new-instance v2, Lc/p;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :cond_2
    const/16 v3, 0x1c

    if-lt v2, v3, :cond_3

    new-instance v2, Lc/o;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    goto :goto_1

    :cond_3
    new-instance v2, Lc/n;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    :goto_1
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v3

    const-string v11, "window"

    invoke-static {v11, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v4, v2

    move-object v6, v7

    move-object v7, v3

    invoke-virtual/range {v4 .. v10}, Lc/n;->b(Lc/C;Lc/C;Landroid/view/Window;Landroid/view/View;ZZ)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v3

    invoke-static {v11, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Lc/n;->a(Landroid/view/Window;)V

    const/4 v2, 0x1

    if-eqz p1, :cond_5

    iget-object v3, v0, Lcom/ar/music/app/MainActivity;->A:LD0/p;

    invoke-virtual {v3}, LD0/p;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/S2;

    iput-boolean v2, v3, LV1/S2;->A:Z

    :cond_4
    iget-object v4, v3, LV1/S2;->m:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LV1/j4;

    const/16 v53, 0x0

    const v56, 0xffff

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v54, 0x0

    const v55, -0x3000001

    invoke-static/range {v6 .. v56}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    :cond_5
    new-instance v3, LT1/p;

    invoke-direct {v3, v1, v0}, LT1/p;-><init>(ILjava/lang/Object;)V

    new-instance v4, LR/a;

    const v5, 0x45bfb73a

    invoke-direct {v4, v5, v2, v3}, LR/a;-><init>(IZLq2/e;)V

    sget-object v2, Ld/f;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    const v3, 0x1020002

    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v2, v1, Lv0/e0;

    const/4 v3, 0x0

    if-eqz v2, :cond_6

    check-cast v1, Lv0/e0;

    goto :goto_2

    :cond_6
    move-object v1, v3

    :goto_2
    if-eqz v1, :cond_7

    invoke-virtual {v1, v3}, Lv0/a;->setParentCompositionContext(LJ/r;)V

    invoke-virtual {v1, v4}, Lv0/e0;->setContent(LD2/e;)V

    goto :goto_3

    :cond_7
    new-instance v1, Lv0/e0;

    invoke-direct {v1, v0}, Lv0/e0;-><init>(Lcom/ar/music/app/MainActivity;)V

    invoke-virtual {v1, v3}, Lv0/a;->setParentCompositionContext(LJ/r;)V

    invoke-virtual {v1, v4}, Lv0/e0;->setContent(LD2/e;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-static {v2}, Landroidx/lifecycle/N;->e(Landroid/view/View;)Landroidx/lifecycle/t;

    move-result-object v3

    if-nez v3, :cond_8

    const v3, 0x7f07005d

    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_8
    sget-object v3, Landroidx/lifecycle/Z;->h:Landroidx/lifecycle/Z;

    invoke-static {v2, v3}, LM2/l;->f0(Ljava/lang/Object;LD2/c;)LM2/j;

    move-result-object v3

    sget-object v4, Landroidx/lifecycle/Z;->i:Landroidx/lifecycle/Z;

    invoke-static {v3, v4}, LM2/l;->g0(LM2/j;LD2/c;)LM2/g;

    move-result-object v3

    invoke-static {v3}, LM2/l;->e0(LM2/g;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/lifecycle/Y;

    if-nez v3, :cond_9

    const v3, 0x7f070060

    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_9
    invoke-static {v2}, Le1/f;->j(Landroid/view/View;)Lx1/f;

    move-result-object v3

    if-nez v3, :cond_a

    const v3, 0x7f07005f

    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_a
    sget-object v2, Ld/f;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v0, v1, v2}, Lc/l;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :goto_3
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    iget-object v0, p0, Lcom/ar/music/app/MainActivity;->w:Ll2/f;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ll2/f;->a()V

    :cond_0
    return-void
.end method
