.class public final LV1/y3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:LW1/b;

.field public final synthetic h:LW1/a;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LJ/c0;LJ/c0;LJ/c0;LJ/c0;LW1/b;LW1/a;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/y3;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/y3;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/y3;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/y3;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/y3;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/y3;->g:LW1/b;

    iput-object p6, p0, LV1/y3;->h:LW1/a;

    return-void
.end method

.method public constructor <init>(LV1/S2;LV1/j4;LW1/a;LW1/b;Ld/i;Ld/i;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LV1/y3;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LV1/y3;->i:Ljava/lang/Object;

    iput-object p5, p0, LV1/y3;->e:Ljava/lang/Object;

    iput-object p6, p0, LV1/y3;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/y3;->g:LW1/b;

    iput-object p3, p0, LV1/y3;->h:LW1/a;

    iput-object p1, p0, LV1/y3;->j:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LV1/j4;LW1/a;LV1/S2;LW1/b;LJ/c0;LJ/c0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/y3;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/y3;->i:Ljava/lang/Object;

    iput-object p2, p0, LV1/y3;->h:LW1/a;

    iput-object p3, p0, LV1/y3;->j:Ljava/lang/Object;

    iput-object p4, p0, LV1/y3;->g:LW1/b;

    iput-object p5, p0, LV1/y3;->e:Ljava/lang/Object;

    iput-object p6, p0, LV1/y3;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Li0/f;LR/a;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LV1/y3;->d:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/y3;->g:LW1/b;

    iput-object p2, p0, LV1/y3;->h:LW1/a;

    iput-object p3, p0, LV1/y3;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/y3;->j:Ljava/lang/Object;

    iput-object p5, p0, LV1/y3;->e:Ljava/lang/Object;

    iput-object p6, p0, LV1/y3;->f:Ljava/lang/Object;

    return-void
.end method

.method private final d(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 46

    move-object/from16 v0, p0

    const/4 v2, 0x3

    const/4 v3, 0x0

    move-object/from16 v4, p1

    check-cast v4, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v5, p3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    const-string v6, "$this$GlassPanel"

    invoke-static {v6, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v4, v5, 0x11

    const/16 v5, 0x10

    if-ne v4, v5, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_e

    :cond_1
    :goto_0
    sget-object v4, LV/n;->a:LV/n;

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v6, LV/b;->p:LV/g;

    invoke-static {v5, v6, v15, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v10, v15, LJ/p;->O:Z

    if-eqz v10, :cond_2

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v15, LJ/p;->O:Z

    if-nez v7, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v7, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    :cond_3
    invoke-static {v6, v15, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v5, v0, LV1/y3;->i:Ljava/lang/Object;

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    const-wide/16 v7, 0x0

    move-wide v9, v7

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_5

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v11}, Lcom/ar/music/app/data/DownloadRecord;->getSizeBytes()J

    move-result-wide v11

    add-long/2addr v9, v11

    goto :goto_2

    :cond_5
    const-string v6, "Plan"

    const-string v11, "AR MUSIC Listener"

    const/16 v14, 0x36

    invoke-static {v6, v11, v15, v14}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    iget-object v6, v5, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    const-string v11, "Profiles on this device"

    const/4 v13, 0x6

    invoke-static {v11, v6, v15, v13}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v6, "Library storage"

    const-string v11, "This device only"

    invoke-static {v6, v11, v15, v14}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    iget-object v12, v5, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v12}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    const-string v11, "Saved albums"

    invoke-static {v11, v6, v15, v13}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    iget-object v6, v5, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    cmp-long v7, v9, v7

    const-string v8, " \u00b7 "

    if-lez v7, :cond_6

    invoke-static {v9, v10}, Lcom/ar/music/app/data/ModelsKt;->formatBytes(J)Ljava/lang/String;

    move-result-object v7

    invoke-static {v8, v7}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    goto :goto_3

    :cond_6
    const-string v7, ""

    :goto_3
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "Downloaded songs"

    invoke-static {v7, v6, v15, v13}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    invoke-virtual {v12}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    const-string v7, "Recent searches"

    invoke-static {v7, v6, v15, v13}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    iget-object v5, v5, LV1/j4;->V:LU1/n;

    iget-object v6, v5, LU1/n;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    goto :goto_4

    :sswitch_0
    const-string v7, "high"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    goto :goto_4

    :cond_7
    const-string v6, "High performance"

    goto :goto_5

    :sswitch_1
    const-string v7, "low"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    goto :goto_4

    :sswitch_2
    const-string v7, "battery"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    goto :goto_4

    :cond_8
    const-string v6, "Battery saver"

    goto :goto_5

    :sswitch_3
    const-string v7, "balanced"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_9

    :goto_4
    const-string v6, "Auto"

    goto :goto_5

    :cond_9
    const-string v6, "Balanced"

    :goto_5
    new-instance v7, LG1/c;

    invoke-direct {v7, v2}, LG1/c;-><init>(I)V

    iget-object v5, v5, LU1/n;->d:LU1/a;

    iget-object v5, v5, LU1/a;->c:Ljava/util/List;

    const-string v17, "/"

    const/16 v21, 0x1e

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v16, v5

    move-object/from16 v20, v7

    invoke-static/range {v16 .. v21}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v5

    const-string v7, " Hz"

    invoke-virtual {v5, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Performance"

    invoke-static {v6, v5, v15, v13}, LE1/b;->a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const/16 v5, 0xc

    int-to-float v5, v5

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v15, v5}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v4, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    sget-object v7, LV/b;->m:LV/h;

    invoke-static {v6, v7, v15, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_a

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_6
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v15, LJ/p;->O:Z

    if-nez v13, :cond_b

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_c

    :cond_b
    invoke-static {v7, v15, v7, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v14, Lu0/j;->d:Lu0/h;

    invoke-static {v14, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lp3/d;->i:Li0/f;

    move-object/from16 p3, v14

    move-object/from16 v16, v12

    move-object/from16 v17, v10

    move-object/from16 v18, v9

    const v1, 0x406ccccd    # 3.7f

    const v7, 0x3fcb851f    # 1.59f

    const/high16 v11, -0x3f600000    # -5.0f

    const/high16 v13, 0x40800000    # 4.0f

    const/high16 v14, 0x41200000    # 10.0f

    if-eqz v5, :cond_d

    move-object v9, v5

    const/high16 v10, 0x40c00000    # 6.0f

    const/high16 v11, 0x3f800000    # 1.0f

    const/high16 v13, -0x40800000    # -1.0f

    goto/16 :goto_7

    :cond_d
    new-instance v5, Li0/e;

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-string v31, "Rounded.Upload"

    const/high16 v32, 0x41c00000    # 24.0f

    const/high16 v33, 0x41c00000    # 24.0f

    const/high16 v34, 0x41c00000    # 24.0f

    const/high16 v35, 0x41c00000    # 24.0f

    const-wide/16 v36, 0x0

    const/16 v40, 0x60

    move-object/from16 v30, v5

    invoke-direct/range {v30 .. v40}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v23, Li0/G;->a:I

    new-instance v12, Lc0/S;

    sget-wide v9, Lc0/u;->b:J

    invoke-direct {v12, v9, v10}, Lc0/S;-><init>(J)V

    new-instance v9, LE2/z;

    invoke-direct {v9, v2, v3}, LE2/z;-><init>(IZ)V

    const/high16 v10, 0x41800000    # 16.0f

    invoke-virtual {v9, v14, v10}, LE2/z;->m(FF)V

    invoke-virtual {v9, v13}, LE2/z;->j(F)V

    const/high16 v33, 0x3f800000    # 1.0f

    const v34, -0x4119999a    # -0.45f

    const v31, 0x3f0ccccd    # 0.55f

    const/16 v32, 0x0

    const/high16 v35, 0x3f800000    # 1.0f

    const/high16 v36, -0x40800000    # -1.0f

    move-object/from16 v30, v9

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v9, v11}, LE2/z;->r(F)V

    invoke-virtual {v9, v7}, LE2/z;->j(F)V

    const v33, 0x3fab851f    # 1.34f

    const v34, -0x4075c28f    # -1.08f

    const v31, 0x3f63d70a    # 0.89f

    const v35, 0x3f35c28f    # 0.71f

    const v36, -0x40251eb8    # -1.71f

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    const v10, 0x414b5c29    # 12.71f

    invoke-virtual {v9, v10, v1}, LE2/z;->k(FF)V

    const v33, -0x407d70a4    # -1.02f

    const v34, -0x413851ec    # -0.39f

    const v31, -0x413851ec    # -0.39f

    const v32, -0x413851ec    # -0.39f

    const v35, -0x404b851f    # -1.41f

    const/16 v36, 0x0

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    const v10, 0x40d6b852    # 6.71f

    const v11, 0x4104a3d7    # 8.29f

    invoke-virtual {v9, v10, v11}, LE2/z;->k(FF)V

    const v33, -0x41bd70a4    # -0.19f

    const v34, 0x3fdae148    # 1.71f

    const v31, -0x40deb852    # -0.63f

    const v32, 0x3f2147ae    # 0.63f

    const v35, 0x3f333333    # 0.7f

    const v36, 0x3fdae148    # 1.71f

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    const/high16 v10, 0x41100000    # 9.0f

    invoke-virtual {v9, v10, v14}, LE2/z;->k(FF)V

    const/high16 v10, 0x40a00000    # 5.0f

    invoke-virtual {v9, v10}, LE2/z;->r(F)V

    const v33, 0x3ee66666    # 0.45f

    const/high16 v34, 0x3f800000    # 1.0f

    const/16 v31, 0x0

    const v32, 0x3f0ccccd    # 0.55f

    const/high16 v35, 0x3f800000    # 1.0f

    const/high16 v36, 0x3f800000    # 1.0f

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const/high16 v7, 0x41900000    # 18.0f

    const/high16 v10, 0x40c00000    # 6.0f

    invoke-virtual {v9, v10, v7}, LE2/z;->m(FF)V

    const/high16 v10, 0x41400000    # 12.0f

    invoke-virtual {v9, v10}, LE2/z;->j(F)V

    const/high16 v33, 0x3f800000    # 1.0f

    const v34, 0x3ee66666    # 0.45f

    const v31, 0x3f0ccccd    # 0.55f

    const/16 v32, 0x0

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    const/high16 v7, 0x3f800000    # 1.0f

    const/high16 v10, -0x40800000    # -1.0f

    const v11, -0x4119999a    # -0.45f

    invoke-virtual {v9, v11, v7, v10, v7}, LE2/z;->o(FFFF)V

    const/high16 v7, 0x41a00000    # 20.0f

    const/high16 v10, 0x40c00000    # 6.0f

    invoke-virtual {v9, v10, v7}, LE2/z;->k(FF)V

    const/high16 v33, -0x40800000    # -1.0f

    const v34, -0x4119999a    # -0.45f

    const v31, -0x40f33333    # -0.55f

    const/high16 v35, -0x40800000    # -1.0f

    const/high16 v36, -0x40800000    # -1.0f

    invoke-virtual/range {v30 .. v36}, LE2/z;->h(FFFFFF)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v11, 0x3f800000    # 1.0f

    const/high16 v13, -0x40800000    # -1.0f

    invoke-virtual {v9, v7, v13, v11, v13}, LE2/z;->o(FFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    iget-object v7, v9, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v7, v12}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v5

    sput-object v5, Lp3/d;->i:Li0/f;

    move-object v9, v5

    :goto_7
    invoke-static {v11}, Lt/f0;->c(F)LV/q;

    move-result-object v7

    const v5, 0x767a7cd

    invoke-virtual {v15, v5}, LJ/p;->V(I)V

    iget-object v5, v0, LV1/y3;->e:Ljava/lang/Object;

    check-cast v5, Ld/i;

    invoke-virtual {v15, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v1, LJ/l;->a:LJ/W;

    if-nez v12, :cond_e

    if-ne v10, v1, :cond_f

    :cond_e
    new-instance v10, LV1/H3;

    const/4 v12, 0x1

    invoke-direct {v10, v5, v12}, LV1/H3;-><init>(Ld/i;I)V

    invoke-virtual {v15, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v10, LD2/a;

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const v28, 0x30006

    const/16 v29, 0x3d0

    const-string v5, "Export library"

    const/4 v12, 0x0

    const/16 v30, 0x1

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    move-object/from16 v41, v6

    move-object v6, v10

    const v10, -0x4119999a    # -0.45f

    move-object/from16 v42, v8

    move-object v8, v9

    move-object/from16 v43, v18

    move-object v9, v12

    move-object/from16 v12, v17

    const/high16 v17, 0x41400000    # 12.0f

    const/high16 v18, 0x40c00000    # 6.0f

    move/from16 v10, v30

    move/from16 v19, v11

    move/from16 v11, v31

    move-object/from16 v44, v12

    move-object/from16 v30, v16

    move/from16 v12, v32

    move/from16 v13, v33

    move-object/from16 v45, p3

    move/from16 v14, v34

    move-object/from16 p1, v15

    move/from16 v16, v28

    move/from16 v17, v29

    invoke-static/range {v5 .. v17}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    sget-object v5, LE1/b;->c:Li0/f;

    if-eqz v5, :cond_10

    move-object v8, v5

    goto/16 :goto_8

    :cond_10
    new-instance v5, Li0/e;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-string v7, "Rounded.FileUpload"

    const/high16 v8, 0x41c00000    # 24.0f

    const/high16 v9, 0x41c00000    # 24.0f

    const/high16 v10, 0x41c00000    # 24.0f

    const/high16 v11, 0x41c00000    # 24.0f

    const-wide/16 v12, 0x0

    const/16 v16, 0x60

    move-object v6, v5

    invoke-direct/range {v6 .. v16}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v6, Li0/G;->a:I

    new-instance v6, Lc0/S;

    sget-wide v7, Lc0/u;->b:J

    invoke-direct {v6, v7, v8}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    invoke-direct {v7, v2, v3}, LE2/z;-><init>(IZ)V

    const v2, 0x40eccccd    # 7.4f

    const/high16 v8, 0x41200000    # 10.0f

    invoke-virtual {v7, v2, v8}, LE2/z;->m(FF)V

    const v2, 0x3fcb851f    # 1.59f

    invoke-virtual {v7, v2}, LE2/z;->j(F)V

    const/high16 v8, 0x40a00000    # 5.0f

    invoke-virtual {v7, v8}, LE2/z;->r(F)V

    const v12, 0x3ee66666    # 0.45f

    const/high16 v13, 0x3f800000    # 1.0f

    const/4 v10, 0x0

    const v11, 0x3f0ccccd    # 0.55f

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v9, 0x40800000    # 4.0f

    invoke-virtual {v7, v9}, LE2/z;->j(F)V

    const/high16 v12, 0x3f800000    # 1.0f

    const v13, -0x4119999a    # -0.45f

    const v10, 0x3f0ccccd    # 0.55f

    const/4 v11, 0x0

    const/high16 v15, -0x40800000    # -1.0f

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v9, -0x3f600000    # -5.0f

    invoke-virtual {v7, v9}, LE2/z;->r(F)V

    invoke-virtual {v7, v2}, LE2/z;->j(F)V

    const v12, 0x3fab851f    # 1.34f

    const v13, -0x4075c28f    # -1.08f

    const v10, 0x3f63d70a    # 0.89f

    const v14, 0x3f35c28f    # 0.71f

    const v15, -0x40251eb8    # -1.71f

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const v2, 0x414b3333    # 12.7f

    const v9, 0x406ccccd    # 3.7f

    invoke-virtual {v7, v2, v9}, LE2/z;->k(FF)V

    const v12, -0x407d70a4    # -1.02f

    const v13, -0x413851ec    # -0.39f

    const v10, -0x413851ec    # -0.39f

    const v11, -0x413851ec    # -0.39f

    const v14, -0x404b851f    # -1.41f

    const/4 v15, 0x0

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const v2, 0x40d66666    # 6.7f

    const v9, 0x4104a3d7    # 8.29f

    invoke-virtual {v7, v2, v9}, LE2/z;->k(FF)V

    const v12, 0x40d051ec    # 6.51f

    const/high16 v13, 0x41200000    # 10.0f

    const v10, 0x40c23d71    # 6.07f

    const v11, 0x410eb852    # 8.92f

    const v14, 0x40eccccd    # 7.4f

    const/high16 v15, 0x41200000    # 10.0f

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    const/high16 v2, 0x41980000    # 19.0f

    invoke-virtual {v7, v8, v2}, LE2/z;->m(FF)V

    const v12, 0x3ee66666    # 0.45f

    const/high16 v13, 0x3f800000    # 1.0f

    const/4 v10, 0x0

    const v11, 0x3f0ccccd    # 0.55f

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v2, 0x41400000    # 12.0f

    invoke-virtual {v7, v2}, LE2/z;->j(F)V

    const/high16 v12, 0x3f800000    # 1.0f

    const v13, -0x4119999a    # -0.45f

    const v10, 0x3f0ccccd    # 0.55f

    const/4 v11, 0x0

    const/high16 v15, -0x40800000    # -1.0f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v2, -0x40800000    # -1.0f

    const v8, -0x4119999a    # -0.45f

    invoke-virtual {v7, v8, v2, v2, v2}, LE2/z;->o(FFFF)V

    const/high16 v2, 0x40c00000    # 6.0f

    invoke-virtual {v7, v2}, LE2/z;->i(F)V

    const/high16 v12, 0x40a00000    # 5.0f

    const v13, 0x4193999a    # 18.45f

    const v10, 0x40ae6666    # 5.45f

    const/high16 v11, 0x41900000    # 18.0f

    const/high16 v14, 0x40a00000    # 5.0f

    const/high16 v15, 0x41980000    # 19.0f

    invoke-virtual/range {v9 .. v15}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v2, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v2, v6}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v2

    sput-object v2, LE1/b;->c:Li0/f;

    move-object v8, v2

    :goto_8
    invoke-static/range {v19 .. v19}, Lt/f0;->c(F)LV/q;

    move-result-object v7

    const v2, 0x767c026

    move-object/from16 v15, p1

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/y3;->f:Ljava/lang/Object;

    check-cast v2, Ld/i;

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_11

    if-ne v6, v1, :cond_12

    :cond_11
    new-instance v6, LV1/H3;

    const/4 v5, 0x2

    invoke-direct {v6, v2, v5}, LV1/H3;-><init>(Ld/i;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v6, LD2/a;

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const/16 v16, 0x6

    const/16 v17, 0x3f0

    const-string v5, "Import web library"

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v2, v15

    invoke-static/range {v5 .. v17}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v5, 0x1

    invoke-virtual {v2, v5}, LJ/p;->q(Z)V

    const/4 v5, 0x6

    int-to-float v5, v5

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v2, v5}, Lt/b;->b(LJ/p;LV/q;)V

    move/from16 v5, v19

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->n:LV/h;

    sget-object v7, Lt/i;->f:Lt/d;

    const/16 v8, 0x36

    invoke-static {v7, v6, v2, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v2, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v9, v2, LJ/p;->O:Z

    if-eqz v9, :cond_13

    move-object/from16 v9, v44

    invoke-virtual {v2, v9}, LJ/p;->m(LD2/a;)V

    :goto_9
    move-object/from16 v9, v43

    goto :goto_a

    :cond_13
    invoke-virtual {v2}, LJ/p;->i0()V

    goto :goto_9

    :goto_a
    invoke-static {v9, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v6, v41

    invoke-static {v6, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v2, LJ/p;->O:Z

    if-nez v6, :cond_14

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_15

    :cond_14
    move-object/from16 v6, v42

    goto :goto_c

    :cond_15
    :goto_b
    move-object/from16 v6, v45

    goto :goto_d

    :goto_c
    invoke-static {v7, v2, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_b

    :goto_d
    invoke-static {v6, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v4, v0, LV1/y3;->g:LW1/b;

    iget-object v6, v4, LW1/b;->k:LD0/J;

    const/16 v4, 0xb

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v9

    const/16 v19, 0x0

    const v20, 0xfffffd

    const-wide/16 v7, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v6 .. v20}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v25

    iget-object v4, v0, LV1/y3;->h:LW1/a;

    iget-wide v7, v4, LW1/a;->d:J

    invoke-static {v5}, Lt/f0;->c(F)LV/q;

    move-result-object v6

    const/16 v28, 0x0

    const v29, 0xfff8

    const-string v5, "Import reads the JSON exported from AR MUSIC on the web."

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x6

    move-object/from16 v26, v2

    invoke-static/range {v5 .. v29}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v4, 0x7680cd7

    invoke-virtual {v2, v4}, LJ/p;->V(I)V

    iget-object v4, v0, LV1/y3;->j:Ljava/lang/Object;

    check-cast v4, LV1/S2;

    invoke-virtual {v2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_16

    if-ne v6, v1, :cond_17

    :cond_16
    new-instance v6, LV1/h3;

    const/16 v1, 0x17

    invoke-direct {v6, v4, v1}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v6, LD2/a;

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v3, 0x1

    xor-int/lit8 v10, v1, 0x1

    const/4 v12, 0x6

    const/16 v13, 0x1c

    const-string v5, "Clear searches"

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v11, v2

    invoke-static/range {v5 .. v13}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_e
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :sswitch_data_0
    .sparse-switch
        -0x72ba92f8 -> :sswitch_3
        -0x13be51f3 -> :sswitch_2
        0x1a354 -> :sswitch_1
        0x30dda2 -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 115

    move-object/from16 v0, p0

    iget v1, v0, LV1/y3;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v9, 0x10

    if-ne v1, v9, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v2, v14, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, LV/b;->n:LV/h;

    const/16 v3, 0x9

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/16 v4, 0x36

    invoke-static {v3, v2, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0x20

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, Lx/e;->a:Lx/d;

    invoke-static {v2, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    iget-object v5, v0, LV1/y3;->h:LW1/a;

    iget-wide v3, v5, LW1/a;->j:J

    sget-object v6, Lc0/p;->a:LI0/E;

    invoke-static {v2, v3, v4, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    invoke-static {v3, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_8

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    :cond_9
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    int-to-float v2, v9

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-object v2, v0, LV1/y3;->e:Ljava/lang/Object;

    check-cast v2, Li0/f;

    const/16 v13, 0x1b0

    const/4 v3, 0x0

    move-object/from16 p3, v10

    iget-wide v9, v5, LW1/a;->h:J

    move-object/from16 v16, v14

    move-object v14, v5

    move-wide v5, v9

    move-object v10, v7

    move-object v7, v15

    move-object v9, v8

    move v8, v13

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v13, 0x1

    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    iget-object v8, v0, LV1/y3;->g:LW1/b;

    iget-object v2, v8, LW1/b;->i:LD0/J;

    const/16 v3, 0x10

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v20

    const/16 v30, 0x0

    const v31, 0xfffffd

    const-wide/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    move-object/from16 v17, v2

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v2, v0, LV1/y3;->j:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v14, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/16 v17, 0x0

    move-object/from16 v32, v8

    move-object/from16 v8, v17

    move-object/from16 v33, v9

    move-object/from16 v9, v17

    move-object/from16 v34, p3

    move-object/from16 v35, v10

    move-object/from16 v10, v17

    const-wide/16 v17, 0x0

    move-object/from16 v36, v11

    move-object/from16 v37, v12

    move-wide/from16 v11, v17

    const/16 v17, 0x0

    const/16 v27, 0x0

    move-object/from16 v13, v17

    move-object/from16 v40, v14

    move-object/from16 v39, v16

    move-object/from16 v14, v17

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v2, 0x4

    int-to-float v13, v2

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const-wide/high16 v2, 0x4027000000000000L    # 11.5

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v44

    const/16 v54, 0x0

    const v55, 0xfffffd

    move-object/from16 v2, v32

    iget-object v2, v2, LW1/b;->k:LD0/J;

    const-wide/16 v42, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v49, 0x0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    move-object/from16 v41, v2

    invoke-static/range {v41 .. v55}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    iget-object v2, v0, LV1/y3;->i:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/4 v3, 0x0

    move-object/from16 v4, v40

    iget-wide v4, v4, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move/from16 v28, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v28 .. v28}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/4 v4, 0x6

    move-object/from16 v5, v39

    invoke-static {v2, v5, v3, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v3, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-eqz v6, :cond_b

    move-object/from16 v6, v36

    invoke-virtual {v3, v6}, LJ/p;->m(LD2/a;)V

    :goto_4
    move-object/from16 v6, v37

    goto :goto_5

    :cond_b
    invoke-virtual {v3}, LJ/p;->i0()V

    goto :goto_4

    :goto_5
    invoke-static {v6, v3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v34

    invoke-static {v2, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v3, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    move-object/from16 v2, v33

    goto :goto_7

    :cond_d
    :goto_6
    move-object/from16 v2, v35

    goto :goto_8

    :goto_7
    invoke-static {v4, v3, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_6

    :goto_8
    invoke-static {v2, v3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, v0, LV1/y3;->f:Ljava/lang/Object;

    check-cast v2, LR/a;

    invoke-virtual {v2, v3, v1}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x1

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    :goto_9
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    invoke-direct/range {p0 .. p3}, LV1/y3;->d(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_f

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_e

    goto :goto_a

    :cond_e
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_f
    :goto_a
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v2, v3, v15, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_10

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_10
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_b
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_11

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_12

    :cond_11
    invoke-static {v3, v15, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_12
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Privacy"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/16 v2, 0x8

    int-to-float v11, v2

    invoke-static {v1, v11}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v0, LV1/y3;->e:Ljava/lang/Object;

    move-object v12, v2

    check-cast v12, LJ/c0;

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const v2, -0x39bf3706

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v2, :cond_13

    if-ne v3, v13, :cond_14

    :cond_13
    new-instance v3, LV1/l;

    const/16 v2, 0x9

    invoke-direct {v3, v12, v2}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v6, v3

    check-cast v6, LD2/c;

    invoke-virtual {v15, v10}, LJ/p;->q(Z)V

    const-string v3, "Hides your listening stats, top artists and recently played from the profile screen."

    const/4 v5, 0x0

    const-string v2, "Private local presentation"

    const/16 v8, 0x36

    const/16 v9, 0x8

    move-object v7, v15

    invoke-static/range {v2 .. v9}, Lp3/l;->k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V

    iget-object v2, v0, LV1/y3;->f:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/4 v14, 0x1

    xor-int/lit8 v5, v3, 0x1

    const v3, -0x39bf1f64

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_15

    if-ne v6, v13, :cond_16

    :cond_15
    new-instance v6, LV1/l;

    const/16 v3, 0xa

    invoke-direct {v6, v2, v3}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    check-cast v6, LD2/c;

    invoke-virtual {v15, v10}, LJ/p;->q(Z)V

    const-string v2, "Show listening history"

    const-string v3, "Allows top artists and mood stats to appear on your profile."

    const/16 v8, 0x36

    const/4 v9, 0x0

    move-object v7, v15

    invoke-static/range {v2 .. v9}, Lp3/l;->k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V

    iget-object v2, v0, LV1/y3;->i:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    xor-int/lit8 v5, v3, 0x1

    const v3, -0x39bf0825

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_17

    if-ne v6, v13, :cond_18

    :cond_17
    new-instance v6, LV1/l;

    const/16 v3, 0xb

    invoke-direct {v6, v2, v3}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    check-cast v6, LD2/c;

    invoke-virtual {v15, v10}, LJ/p;->q(Z)V

    const-string v2, "Show recently played"

    const-string v3, "Allows the Recently played list to appear on your profile."

    const/16 v8, 0x36

    const/4 v9, 0x0

    move-object v7, v15

    invoke-static/range {v2 .. v9}, Lp3/l;->k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V

    iget-object v2, v0, LV1/y3;->j:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const v3, -0x39bef284

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_19

    if-ne v5, v13, :cond_1a

    :cond_19
    new-instance v5, LV1/l;

    const/16 v3, 0xc

    invoke-direct {v5, v2, v3}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object v6, v5

    check-cast v6, LD2/c;

    invoke-virtual {v15, v10}, LJ/p;->q(Z)V

    const-string v3, "Shows your picture; when off, your theme monogram is shown instead."

    const/4 v5, 0x0

    const-string v2, "Show profile picture"

    const/16 v8, 0x36

    const/16 v9, 0x8

    move-object v7, v15

    invoke-static/range {v2 .. v9}, Lp3/l;->k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V

    invoke-static {v1, v11}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->consentLine()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v0, LV1/y3;->g:LW1/b;

    iget-object v1, v1, LW1/b;->k:LD0/J;

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v1, v0, LV1/y3;->h:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v1, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x0

    move-object v14, v1

    const-wide/16 v16, 0x0

    move-object v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_c
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v14, 0x10

    if-ne v1, v14, :cond_1c

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_d

    :cond_1b
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_38

    :cond_1c
    :goto_d
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    const/4 v11, 0x0

    invoke-static {v2, v13, v15, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    sget-object v6, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_1d

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_1d
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_e
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_1e

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1f

    :cond_1e
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1f
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v4, 0x14

    int-to-float v5, v4

    const/16 v4, 0xc

    int-to-float v4, v4

    const/16 v14, 0x12

    int-to-float v14, v14

    const/4 v11, 0x6

    int-to-float v6, v11

    invoke-static {v3, v5, v14, v4, v6}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v3

    sget-object v14, LV/b;->m:LV/h;

    sget-object v11, Lt/i;->a:Lt/g0;

    move/from16 v17, v6

    const/16 v6, 0x30

    move/from16 v18, v4

    invoke-static {v11, v14, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v6, v15, LJ/p;->P:I

    move/from16 v20, v5

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v21, v11

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_20

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_20
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_f
    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_21

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_22

    :cond_21
    invoke-static {v6, v15, v6, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_22
    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/4 v11, 0x0

    invoke-static {v2, v13, v15, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_23

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_23
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_10
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_24

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_25

    :cond_24
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_25
    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/16 v22, 0x6

    const-string v2, "Playback"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move/from16 v5, v18

    move/from16 v56, v5

    move/from16 p2, v20

    move-object v5, v15

    move/from16 v57, v17

    move-object/from16 v58, v7

    move/from16 v7, v22

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x3

    int-to-float v6, v2

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v7, v0, LV1/y3;->g:LW1/b;

    iget-object v4, v7, LW1/b;->h:LD0/J;

    iget-object v5, v0, LV1/y3;->h:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "In the queue"

    const/4 v3, 0x0

    move-object/from16 p3, v12

    iget-wide v11, v5, LW1/a;->b:J

    move-object/from16 v22, v4

    move-object/from16 v59, v5

    move-wide v4, v11

    const-wide/16 v11, 0x0

    move/from16 v60, v6

    move-object/from16 v61, v7

    move-wide v6, v11

    const/4 v11, 0x0

    move-object v12, v8

    move-object v8, v11

    move-object/from16 v62, v9

    move-object v9, v11

    move-object/from16 v63, v10

    move-object v10, v11

    const-wide/16 v18, 0x0

    move-object/from16 v64, p3

    move-object/from16 v65, v12

    move-object/from16 v66, v21

    move-wide/from16 v11, v18

    const/16 v16, 0x0

    move-object/from16 v67, v13

    move-object/from16 v13, v16

    move-object/from16 v68, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x6

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v2, v60

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v15, p1

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v3, v0, LV1/y3;->i:Ljava/lang/Object;

    move-object v14, v3

    check-cast v14, LV1/j4;

    iget-object v3, v14, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    iget-object v13, v14, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v4

    iget v5, v14, LV1/j4;->I:I

    sub-int/2addr v4, v5

    const/4 v11, 0x1

    sub-int/2addr v4, v11

    if-gez v4, :cond_26

    const/4 v4, 0x0

    :cond_26
    iget-boolean v12, v14, LV1/j4;->N:Z

    iget-boolean v5, v14, LV1/j4;->L:Z

    const-string v6, ""

    if-eqz v5, :cond_28

    if-eqz v12, :cond_27

    const-string v6, " \u00b7 adding more\u2026"

    :cond_27
    const-string v5, " \u00b7 Mood radio"

    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    :cond_28
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " tracks \u00b7 "

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " up next"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v10, v59

    iget-wide v4, v10, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move-object/from16 v69, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move/from16 v27, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v28, v13

    move-object/from16 v13, v16

    move-object/from16 v70, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v61

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move v6, v2

    move-object/from16 v2, v23

    move-object/from16 v23, p1

    move-object/from16 v71, v3

    move/from16 v60, v6

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->F()Li0/f;

    move-result-object v2

    const/16 v3, 0x26

    int-to-float v8, v3

    const v3, -0x3802368

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/y3;->j:Ljava/lang/Object;

    move-object v13, v3

    check-cast v13, LV1/S2;

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v3, :cond_29

    if-ne v4, v12, :cond_2a

    :cond_29
    new-instance v4, LV1/h3;

    const/16 v3, 0x9

    invoke-direct {v4, v13, v3}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2a
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v11, 0x0

    invoke-virtual {v15, v11}, LJ/p;->q(Z)V

    const v16, 0xd80c00

    const/16 v17, 0x334

    const/4 v4, 0x0

    const-string v5, "Close queue"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/16 v18, 0x0

    move/from16 v9, p2

    move/from16 v11, v18

    move-object/from16 v72, v12

    move-object v12, v15

    move-object/from16 v73, v13

    move/from16 v13, v16

    move v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const v2, -0x610d2d3a

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    sget-object v14, LV/b;->n:LV/h;

    const/16 v13, 0x8

    const/16 v11, 0x36

    if-eqz v27, :cond_2e

    const/4 v2, 0x4

    int-to-float v2, v2

    move/from16 v12, p2

    invoke-static {v1, v12, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    int-to-float v3, v13

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static {v3, v14, v15, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2b

    move-object/from16 v10, v64

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    :goto_11
    move-object/from16 v9, v63

    goto :goto_12

    :cond_2b
    move-object/from16 v10, v64

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_11

    :goto_12
    invoke-static {v9, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v8, v62

    invoke-static {v8, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_2c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2d

    :cond_2c
    move-object/from16 v7, v65

    goto :goto_13

    :cond_2d
    move-object/from16 v6, v58

    move-object/from16 v7, v65

    goto :goto_14

    :goto_13
    invoke-static {v4, v15, v4, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v6, v58

    :goto_14
    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v4, 0x0

    const/16 v16, 0x0

    move-object/from16 v5, v69

    iget-wide v2, v5, LW1/a;->h:J

    const/16 v17, 0x2

    move-object v0, v5

    move-object v5, v15

    move-object/from16 v74, v6

    move/from16 v6, v16

    move-object/from16 v75, v7

    move/from16 v7, v17

    invoke-static/range {v2 .. v7}, LV1/C0;->o(JFLJ/p;II)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Finding more songs in the same mood\u2026"

    const/4 v3, 0x0

    iget-wide v4, v0, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/16 v16, 0x0

    move-object/from16 v76, v8

    move-object/from16 v8, v16

    move-object/from16 v77, v9

    move-object/from16 v9, v16

    move-object/from16 v78, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move/from16 v79, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v80, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v71

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, p1

    move-object/from16 v81, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_15
    const/4 v15, 0x0

    goto :goto_16

    :cond_2e
    move/from16 v79, p2

    move-object/from16 v80, v14

    move-object v2, v15

    move-object/from16 v74, v58

    move-object/from16 v76, v62

    move-object/from16 v77, v63

    move-object/from16 v78, v64

    move-object/from16 v75, v65

    move-object/from16 v0, v69

    move-object/from16 v81, v71

    goto :goto_15

    :goto_16
    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const v3, -0x610cf970

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    sget-object v14, Lc0/p;->a:LI0/E;

    move-object/from16 v13, v70

    iget-object v3, v13, LV1/j4;->O:Ljava/lang/String;

    const/16 v11, 0xe

    if-eqz v3, :cond_34

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v1, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v10, 0x10

    int-to-float v5, v10

    move/from16 v9, v57

    invoke-static {v4, v5, v9}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    int-to-float v5, v11

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    const v5, 0x3df5c28f    # 0.12f

    iget-wide v6, v0, LW1/a;->l:J

    invoke-static {v5, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v5

    invoke-static {v4, v5, v6, v14}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v4

    const/16 v5, 0x8

    int-to-float v5, v5

    move/from16 v8, v56

    invoke-static {v4, v8, v5}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    move-object/from16 v6, v66

    move-object/from16 v5, v80

    const/16 v7, 0x30

    invoke-static {v6, v5, v2, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v10

    iget v7, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v2, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v15, v2, LJ/p;->O:Z

    if-eqz v15, :cond_2f

    move-object/from16 v15, v78

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    :goto_17
    move-object/from16 v64, v15

    move-object/from16 v15, v77

    goto :goto_18

    :cond_2f
    move-object/from16 v15, v78

    invoke-virtual {v2}, LJ/p;->i0()V

    goto :goto_17

    :goto_18
    invoke-static {v15, v2, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v10, v76

    invoke-static {v10, v2, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v11, v2, LJ/p;->O:Z

    if-nez v11, :cond_30

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_31

    :cond_30
    move-object/from16 v11, v75

    goto :goto_19

    :cond_31
    move-object/from16 v12, v74

    move-object/from16 v11, v75

    goto :goto_1a

    :goto_19
    invoke-static {v7, v2, v7, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v12, v74

    :goto_1a
    invoke-static {v12, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "Radio: "

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v23

    const/high16 v16, 0x3f800000    # 1.0f

    invoke-static/range {v16 .. v16}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 v80, v5

    iget-wide v4, v0, LW1/a;->b:J

    move-object/from16 v7, v80

    const-wide/16 v17, 0x0

    move-object/from16 v82, v6

    move-object/from16 v83, v7

    move-wide/from16 v6, v17

    const/16 v17, 0x0

    move/from16 v84, v8

    move-object/from16 v8, v17

    move/from16 v85, v9

    move-object/from16 v9, v17

    move-object/from16 v86, v10

    move-object/from16 v10, v17

    const-wide/16 v17, 0x0

    move-object/from16 v87, v11

    move-object/from16 v88, v12

    move-wide/from16 v11, v17

    const/16 v16, 0x0

    move-object/from16 v70, v13

    move-object/from16 v13, v16

    move-object/from16 v89, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v91, v15

    move-object/from16 v90, v64

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v81

    iget-object v7, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v7

    const/16 v24, 0x0

    move-object v7, v2

    move-object/from16 v2, v23

    move-object/from16 v23, v7

    move-object/from16 v59, v0

    move-object/from16 v92, v6

    move-object v0, v7

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x37f9d8f

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move-object/from16 v15, v73

    invoke-virtual {v0, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v14, v72

    if-nez v2, :cond_32

    if-ne v3, v14, :cond_33

    :cond_32
    new-instance v3, LV1/h3;

    const/16 v2, 0xa

    invoke-direct {v3, v15, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_33
    check-cast v3, LD2/a;

    const/4 v13, 0x0

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Try again"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v0

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    goto :goto_1b

    :cond_34
    move-object/from16 v59, v0

    move-object v0, v2

    move-object/from16 v70, v13

    move-object/from16 v89, v14

    move v13, v15

    move/from16 v84, v56

    move/from16 v85, v57

    move-object/from16 v82, v66

    move-object/from16 v14, v72

    move-object/from16 v15, v73

    move-object/from16 v88, v74

    move-object/from16 v87, v75

    move-object/from16 v86, v76

    move-object/from16 v91, v77

    move-object/from16 v90, v78

    move-object/from16 v83, v80

    move-object/from16 v92, v81

    const/4 v2, 0x1

    :goto_1b
    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    const/16 v3, 0x10

    int-to-float v11, v3

    move/from16 v12, v85

    invoke-static {v1, v11, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/4 v10, 0x6

    invoke-static {v10, v13, v0, v3}, LV1/C0;->e(IILJ/p;LV/q;)V

    move-object/from16 v9, p0

    move v8, v2

    iget-object v2, v9, LV1/y3;->e:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, LJ/c0;

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v6, "queue"

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v4, 0x2

    if-eqz v2, :cond_35

    const v2, 0x3f785f96

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-static {v1}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    const/4 v3, 0x0

    move/from16 v5, v84

    invoke-static {v2, v5, v3, v4}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v5

    const/16 v16, 0x0

    const/16 v17, 0x18

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v2, v70

    move-object v3, v15

    move-object v4, v5

    move-object/from16 v73, v15

    const/16 v15, 0xa

    move/from16 v5, v18

    move-object/from16 v93, v6

    move/from16 v6, v19

    move-object/from16 p1, v7

    move-object v7, v0

    move/from16 v8, v16

    move/from16 v9, v17

    invoke-static/range {v2 .. v9}, Lm0/d;->m(LV1/j4;LV1/S2;LV/q;ZILJ/p;II)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    move-object v15, v1

    move/from16 v101, v11

    move/from16 v100, v12

    move v12, v13

    move-object/from16 v102, v14

    move-object/from16 v14, v59

    move-object/from16 v103, v73

    move-object/from16 v96, v86

    move-object/from16 v97, v87

    move-object/from16 v94, v88

    move-object/from16 v98, v90

    move-object/from16 v99, v91

    move-object/from16 v1, v92

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v13, 0x1

    goto/16 :goto_21

    :cond_35
    move-object/from16 v93, v6

    move-object/from16 p1, v7

    move-object/from16 v73, v15

    move/from16 v5, v84

    const/16 v15, 0xa

    const v2, 0x3f7aca60

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-static {v1}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v0}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v3

    invoke-static {v2, v3}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    int-to-float v3, v15

    move/from16 v4, v79

    invoke-static {v2, v4, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    move-object/from16 v4, v67

    invoke-static {v3, v4, v0, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v6, v0, LJ/p;->O:Z

    if-eqz v6, :cond_36

    move-object/from16 v9, v90

    invoke-virtual {v0, v9}, LJ/p;->m(LD2/a;)V

    :goto_1c
    move-object/from16 v8, v91

    goto :goto_1d

    :cond_36
    move-object/from16 v9, v90

    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_1c

    :goto_1d
    invoke-static {v8, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v6, v86

    invoke-static {v6, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_37

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_38

    :cond_37
    move-object/from16 v7, v87

    goto :goto_1f

    :cond_38
    move-object/from16 v7, v87

    :goto_1e
    move-object/from16 v4, v88

    goto :goto_20

    :goto_1f
    invoke-static {v4, v0, v4, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_1e

    :goto_20
    invoke-static {v4, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Songs are found and streamed in high quality directly on this device through AR Stream. Downloaded songs are stored on this device for offline listening."

    const/4 v3, 0x0

    move/from16 v16, v11

    move-object/from16 v5, v59

    iget-wide v10, v5, LW1/a;->c:J

    move-object/from16 v94, v4

    move-object/from16 v95, v5

    move-wide v4, v10

    const-wide/16 v10, 0x0

    move-object/from16 v96, v6

    move-object/from16 v97, v7

    move-wide v6, v10

    const/4 v10, 0x0

    move-object v11, v8

    move-object v8, v10

    move-object/from16 v98, v9

    move-object v9, v10

    const-wide/16 v17, 0x0

    move-object/from16 v99, v11

    move/from16 v100, v12

    move/from16 v101, v16

    move-wide/from16 v11, v17

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v102, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v103, v73

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v92

    iget-object v6, v3, LW1/b;->j:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, v0

    move-object/from16 p3, v1

    move-object v1, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Lyrics are matched by title, artist, album and duration via LRCLIB. Queue, library and settings are stored on this device (Room + DataStore)."

    const/4 v3, 0x0

    move-object/from16 v15, v95

    iget-wide v4, v15, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v104, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v3, v1, LW1/b;->j:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x6

    move-object/from16 v23, v0

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p3

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v15, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x16

    int-to-float v3, v3

    const/16 v4, 0xe

    int-to-float v4, v4

    new-instance v5, Lt/Z;

    invoke-direct {v5, v4, v4, v4, v4}, Lt/Z;-><init>(FFFF)V

    new-instance v4, LV1/d1;

    const/4 v6, 0x2

    move-object/from16 v7, v70

    move-object/from16 v14, v104

    invoke-direct {v4, v1, v14, v7, v6}, LV1/d1;-><init>(LW1/b;LW1/a;Ljava/lang/Object;I)V

    const v6, 0x52a9edaf

    invoke-static {v6, v4, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v9, 0x30db6

    const/16 v10, 0x10

    move-object v4, v5

    move/from16 v5, v60

    move-object v8, v0

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v13, 0x1

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    const/4 v12, 0x0

    invoke-virtual {v0, v12}, LJ/p;->q(Z)V

    :goto_21
    const/4 v2, 0x0

    invoke-static {v12, v13, v0, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v15, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0xa

    int-to-float v3, v3

    move/from16 v4, v101

    invoke-static {v2, v4, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->f:Lt/d;

    move-object/from16 v4, v83

    const/16 v5, 0x36

    invoke-static {v3, v4, v0, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v5, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_39

    move-object/from16 v11, v98

    invoke-virtual {v0, v11}, LJ/p;->m(LD2/a;)V

    :goto_22
    move-object/from16 v10, v99

    goto :goto_23

    :cond_39
    move-object/from16 v11, v98

    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_22

    :goto_23
    invoke-static {v10, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v9, v96

    invoke-static {v9, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_3a

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3b

    :cond_3a
    move-object/from16 v8, v97

    goto :goto_24

    :cond_3b
    move-object/from16 v6, v94

    move-object/from16 v8, v97

    goto :goto_25

    :goto_24
    invoke-static {v5, v0, v5, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v6, v94

    :goto_25
    invoke-static {v6, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v7, p0

    iget-object v2, v7, LV1/y3;->f:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, LJ/c0;

    invoke-interface {v5}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    iget-wide v12, v14, LW1/a;->c:J

    if-eqz v2, :cond_42

    const v2, -0x6c52f743

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move-object/from16 v2, v82

    const/16 v3, 0x30

    invoke-static {v2, v4, v0, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v4

    move-object/from16 p2, v5

    invoke-static {v0, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_3c

    invoke-virtual {v0, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_26

    :cond_3c
    invoke-virtual {v0}, LJ/p;->i0()V

    :goto_26
    invoke-static {v10, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_3d

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3e

    :cond_3d
    invoke-static {v3, v0, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3e
    invoke-static {v6, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Clear all?"

    const/4 v3, 0x0

    iget-wide v4, v14, LW1/a;->b:J

    move-object/from16 v7, p2

    const-wide/16 v16, 0x0

    move-object/from16 v105, v6

    move-object/from16 v106, v7

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v107, v8

    move-object/from16 v8, v16

    move-object/from16 v108, v9

    move-object/from16 v9, v16

    move-object/from16 v109, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v110, v11

    move-wide/from16 v111, v12

    const/4 v13, 0x0

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v113, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v114, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v3, v1, LW1/b;->k:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x6

    move-object/from16 v23, v0

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x6cc19f02

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move-object/from16 v3, v103

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v15, v102

    if-nez v2, :cond_40

    if-ne v4, v15, :cond_3f

    goto :goto_27

    :cond_3f
    move-object/from16 v11, v106

    goto :goto_28

    :cond_40
    :goto_27
    new-instance v4, LV1/B;

    const/4 v2, 0x3

    move-object/from16 v11, v106

    invoke-direct {v4, v3, v11, v2}, LV1/B;-><init>(LV1/S2;LJ/c0;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_28
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v14, 0x0

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    new-instance v6, Lc0/u;

    move-object/from16 v13, v113

    iget-wide v4, v13, LW1/a;->h:J

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    const/4 v9, 0x6

    const/16 v10, 0x2c

    const-string v2, "Yes"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v8, v0

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const v2, -0x6cc18eeb

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v15, :cond_41

    new-instance v2, LV1/m;

    const/16 v3, 0xd

    invoke-direct {v2, v11, v3}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_41
    move-object v3, v2

    check-cast v3, LD2/a;

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    new-instance v6, Lc0/u;

    move-wide/from16 v11, v111

    invoke-direct {v6, v11, v12}, Lc0/u;-><init>(J)V

    const/16 v9, 0x36

    const/16 v10, 0x2c

    const-string v2, "Keep"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v8, v0

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v10, 0x1

    invoke-virtual {v0, v10}, LJ/p;->q(Z)V

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    move-wide/from16 v27, v11

    move v11, v10

    goto :goto_29

    :cond_42
    move-object/from16 v105, v6

    move-object/from16 v107, v8

    move-object/from16 v108, v9

    move-object/from16 v109, v10

    move-object/from16 v110, v11

    move-wide v8, v12

    move-object v13, v14

    move-object/from16 v114, v15

    move-object/from16 v15, v102

    const/4 v10, 0x1

    const/4 v14, 0x0

    move-object v11, v5

    const v2, -0x6c4c9a30

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-interface/range {v28 .. v28}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    xor-int/lit8 v7, v2, 0x1

    const v2, -0x37e51cb

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v15, :cond_43

    new-instance v2, LV1/m;

    const/16 v3, 0xe

    invoke-direct {v2, v11, v3}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_43
    move-object v3, v2

    check-cast v3, LD2/a;

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    new-instance v6, Lc0/u;

    invoke-direct {v6, v8, v9}, Lc0/u;-><init>(J)V

    const/16 v11, 0x36

    const/16 v12, 0xc

    const-string v2, "Clear queue"

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-wide/from16 v27, v8

    move-object v8, v0

    move v9, v11

    move v11, v10

    move v10, v12

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    :goto_29
    sget-object v2, Lx/e;->a:Lx/d;

    move-object/from16 v4, v114

    invoke-static {v4, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    iget-boolean v5, v13, LW1/a;->a:Z

    if-eqz v5, :cond_44

    sget-wide v6, Lc0/u;->d:J

    const v8, 0x3d75c28f    # 0.06f

    :goto_2a
    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v6

    move-object/from16 v12, v89

    goto :goto_2b

    :cond_44
    sget-wide v6, Lc0/u;->d:J

    const v8, 0x3f0ccccd    # 0.55f

    goto :goto_2a

    :goto_2b
    invoke-static {v3, v6, v7, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    int-to-float v6, v11

    iget-wide v7, v13, LW1/a;->f:J

    invoke-static {v3, v6, v7, v8, v2}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    move/from16 v3, v60

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v2

    const/4 v3, 0x2

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    move-object/from16 v7, v68

    const/4 v6, 0x6

    invoke-static {v3, v7, v0, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v6, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_45

    move-object/from16 v8, v110

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    :goto_2c
    move-object/from16 v8, v109

    goto :goto_2d

    :cond_45
    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_2c

    :goto_2d
    invoke-static {v8, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v108

    invoke-static {v3, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_46

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_47

    :cond_46
    move-object/from16 v3, v107

    goto :goto_2f

    :cond_47
    :goto_2e
    move-object/from16 v3, v105

    goto :goto_30

    :goto_2f
    invoke-static {v6, v0, v6, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_2e

    :goto_30
    invoke-static {v3, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, -0x6cc12e63

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    new-instance v2, Lq2/i;

    const-string v3, "Queue"

    move-object/from16 v6, v93

    invoke-direct {v2, v6, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v6, "info"

    const-string v7, "Info"

    invoke-direct {v3, v6, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3}, [Lq2/i;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v29

    :goto_31
    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_50

    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/i;

    iget-object v3, v2, Lq2/i;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-interface/range {p1 .. p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v4, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    if-eqz v6, :cond_48

    iget-wide v8, v13, LW1/a;->b:J

    goto :goto_32

    :cond_48
    sget-wide v8, Lc0/u;->g:J

    :goto_32
    invoke-static {v7, v8, v9, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v16

    const v7, 0x5e14829

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_4a

    if-ne v8, v15, :cond_49

    goto :goto_33

    :cond_49
    move-object/from16 v10, p1

    goto :goto_34

    :cond_4a
    :goto_33
    new-instance v8, LV1/x3;

    const/4 v7, 0x0

    move-object/from16 v10, p1

    invoke-direct {v8, v3, v10, v7}, LV1/x3;-><init>(Ljava/lang/String;LJ/c0;I)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_34
    move-object/from16 v20, v8

    check-cast v20, LD2/a;

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/16 v7, 0xd

    int-to-float v7, v7

    move/from16 v9, v100

    invoke-static {v3, v7, v9}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v7, LV/b;->h:LV/i;

    invoke-static {v7, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v8, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v0, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual {v0}, LJ/p;->Z()V

    move-object/from16 p3, v4

    iget-boolean v4, v0, LJ/p;->O:Z

    if-eqz v4, :cond_4b

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_35

    :cond_4b
    invoke-virtual {v0}, LJ/p;->i0()V

    :goto_35
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v0, LJ/p;->O:Z

    if-nez v7, :cond_4c

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v7, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4d

    :cond_4c
    invoke-static {v8, v0, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4d
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v33

    const/16 v43, 0x0

    const v44, 0xfffffd

    iget-object v3, v1, LW1/b;->l:LD0/J;

    const-wide/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    if-eqz v6, :cond_4f

    if-eqz v5, :cond_4e

    const-wide v3, 0xff141416L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    :goto_36
    move-wide/from16 v30, v3

    goto :goto_37

    :cond_4e
    sget-wide v3, Lc0/u;->d:J

    goto :goto_36

    :cond_4f
    move-wide/from16 v30, v27

    :goto_37
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v4, 0x0

    move/from16 v32, v9

    move-object v9, v4

    move-object/from16 v33, v10

    move-object v10, v4

    const-wide/16 v16, 0x0

    move-object/from16 v34, v12

    const/4 v4, 0x1

    move-wide/from16 v11, v16

    const/4 v14, 0x0

    move-object/from16 v35, v13

    move-object v13, v14

    move-object/from16 v36, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v37, p3

    move/from16 v38, v5

    move-wide/from16 v4, v30

    move-object/from16 v23, v0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    move v11, v2

    move/from16 v100, v32

    move-object/from16 p1, v33

    move-object/from16 v12, v34

    move-object/from16 v13, v35

    move-object/from16 v15, v36

    move-object/from16 v4, v37

    move/from16 v5, v38

    const/4 v14, 0x0

    goto/16 :goto_31

    :cond_50
    move v2, v11

    move v3, v14

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_38
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
