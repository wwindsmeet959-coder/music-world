.class public final LF1/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LP1/c;

.field public final c:Lq2/n;

.field public final d:LS1/i;

.field public final e:LV2/c;

.field public final f:LA/A;

.field public final g:LF1/b;

.field public final h:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;LP1/c;Lq2/n;Lq2/n;Lq2/n;LF1/b;LS1/i;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p6

    move-object/from16 v2, p7

    const/4 v3, 0x3

    const/4 v4, 0x4

    const/4 v5, 0x1

    const/4 v6, 0x5

    const/4 v7, 0x2

    const/4 v8, 0x0

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v9, p1

    iput-object v9, v0, LF1/l;->a:Landroid/content/Context;

    move-object/from16 v9, p2

    iput-object v9, v0, LF1/l;->b:LP1/c;

    move-object/from16 v9, p3

    iput-object v9, v0, LF1/l;->c:Lq2/n;

    iput-object v2, v0, LF1/l;->d:LS1/i;

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object v9

    sget-object v10, LQ2/F;->a:LX2/e;

    sget-object v10, LV2/n;->a:LR2/d;

    iget-object v10, v10, LR2/d;->i:LR2/d;

    invoke-static {v9, v10}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object v9

    new-instance v10, LF1/k;

    invoke-direct {v10, v0}, LF1/k;-><init>(LF1/l;)V

    invoke-interface {v9, v10}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v9

    invoke-static {v9}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v9

    iput-object v9, v0, LF1/l;->e:LV2/c;

    new-instance v9, LS1/k;

    invoke-direct {v9, v0}, LS1/k;-><init>(LF1/l;)V

    new-instance v10, LA/A;

    invoke-direct {v10, v0, v9}, LA/A;-><init>(LF1/l;LS1/k;)V

    iput-object v10, v0, LF1/l;->f:LA/A;

    new-instance v11, LD0/p;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iget-object v12, v1, LF1/b;->a:Ljava/util/List;

    invoke-static {v12}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v12

    iput-object v12, v11, LD0/p;->d:Ljava/lang/Object;

    iget-object v12, v1, LF1/b;->b:Ljava/util/List;

    invoke-static {v12}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v12

    iput-object v12, v11, LD0/p;->e:Ljava/lang/Object;

    iget-object v12, v1, LF1/b;->c:Ljava/util/List;

    invoke-static {v12}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v12

    iput-object v12, v11, LD0/p;->f:Ljava/lang/Object;

    iget-object v12, v1, LF1/b;->d:Ljava/util/List;

    invoke-static {v12}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v12

    iput-object v12, v11, LD0/p;->g:Ljava/lang/Object;

    iget-object v1, v1, LF1/b;->e:Ljava/util/List;

    invoke-static {v1}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    iput-object v1, v11, LD0/p;->h:Ljava/lang/Object;

    new-instance v1, LM1/a;

    invoke-direct {v1, v7}, LM1/a;-><init>(I)V

    const-class v12, Lh3/o;

    invoke-virtual {v11, v1, v12}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LM1/a;

    invoke-direct {v1, v6}, LM1/a;-><init>(I)V

    const-class v12, Ljava/lang/String;

    invoke-virtual {v11, v1, v12}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LM1/a;

    invoke-direct {v1, v5}, LM1/a;-><init>(I)V

    const-class v12, Landroid/net/Uri;

    invoke-virtual {v11, v1, v12}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LM1/a;

    invoke-direct {v1, v4}, LM1/a;-><init>(I)V

    invoke-virtual {v11, v1, v12}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LM1/a;

    invoke-direct {v1, v3}, LM1/a;-><init>(I)V

    const-class v13, Ljava/lang/Integer;

    invoke-virtual {v11, v1, v13}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LM1/a;

    invoke-direct {v1, v8}, LM1/a;-><init>(I)V

    const-class v13, [B

    invoke-virtual {v11, v1, v13}, LD0/p;->e(LM1/a;Ljava/lang/Class;)V

    new-instance v1, LL1/c;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v13, v11, LD0/p;->f:Ljava/lang/Object;

    check-cast v13, Ljava/util/ArrayList;

    new-instance v14, Lq2/i;

    invoke-direct {v14, v1, v12}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, LL1/a;

    iget-boolean v14, v2, LS1/i;->a:Z

    invoke-direct {v1, v14}, LL1/a;-><init>(Z)V

    new-instance v14, Lq2/i;

    const-class v15, Ljava/io/File;

    invoke-direct {v14, v1, v15}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, LJ1/i;

    iget-boolean v14, v2, LS1/i;->c:Z

    move-object/from16 v7, p4

    move-object/from16 v5, p5

    invoke-direct {v1, v5, v7, v14}, LJ1/i;-><init>(Lq2/n;Lq2/n;Z)V

    invoke-virtual {v11, v1, v12}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    invoke-direct {v1, v6}, LJ1/a;-><init>(I)V

    invoke-virtual {v11, v1, v15}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    invoke-direct {v1, v8}, LJ1/a;-><init>(I)V

    invoke-virtual {v11, v1, v12}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    invoke-direct {v1, v3}, LJ1/a;-><init>(I)V

    invoke-virtual {v11, v1, v12}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    const/4 v3, 0x6

    invoke-direct {v1, v3}, LJ1/a;-><init>(I)V

    invoke-virtual {v11, v1, v12}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    invoke-direct {v1, v4}, LJ1/a;-><init>(I)V

    const-class v3, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v11, v1, v3}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    const/4 v3, 0x1

    invoke-direct {v1, v3}, LJ1/a;-><init>(I)V

    const-class v3, Landroid/graphics/Bitmap;

    invoke-virtual {v11, v1, v3}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LJ1/a;

    const/4 v3, 0x2

    invoke-direct {v1, v3}, LJ1/a;-><init>(I)V

    const-class v3, Ljava/nio/ByteBuffer;

    invoke-virtual {v11, v1, v3}, LD0/p;->d(LJ1/f;Ljava/lang/Class;)V

    new-instance v1, LH1/c;

    iget v3, v2, LS1/i;->d:I

    iget-object v2, v2, LS1/i;->e:LH1/j;

    invoke-direct {v1, v3, v2}, LH1/c;-><init>(ILH1/j;)V

    iget-object v2, v11, LD0/p;->h:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, LF1/b;

    iget-object v3, v11, LD0/p;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-static {v3}, LG2/a;->M(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v3

    iget-object v4, v11, LD0/p;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    invoke-static {v4}, LG2/a;->M(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v4

    invoke-static {v13}, LG2/a;->M(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v5

    iget-object v6, v11, LD0/p;->g:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    invoke-static {v6}, LG2/a;->M(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v6

    invoke-static {v2}, LG2/a;->M(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v2

    move-object/from16 p1, v1

    move-object/from16 p2, v3

    move-object/from16 p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v2

    invoke-direct/range {p1 .. p6}, LF1/b;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    iput-object v1, v0, LF1/l;->g:LF1/b;

    new-instance v1, LK1/h;

    invoke-direct {v1, v0, v9, v10}, LK1/h;-><init>(LF1/l;LS1/k;LA/A;)V

    invoke-static {v3, v1}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    iput-object v1, v0, LF1/l;->h:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    return-void
.end method

.method public static final a(LF1/l;LP1/i;ILw2/c;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v0, LF1/i;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LF1/i;

    iget v3, v2, LF1/i;->k:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LF1/i;->k:I

    goto :goto_0

    :cond_0
    new-instance v2, LF1/i;

    invoke-direct {v2, v1, v0}, LF1/i;-><init>(LF1/l;Lw2/c;)V

    :goto_0
    iget-object v0, v2, LF1/i;->i:Ljava/lang/Object;

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v2, LF1/i;->k:I

    const/4 v5, 0x0

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object v1, v2, LF1/i;->g:LF1/c;

    iget-object v3, v2, LF1/i;->f:LP1/i;

    iget-object v4, v2, LF1/i;->e:LP1/a;

    iget-object v2, v2, LF1/i;->d:LF1/l;

    :try_start_0
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v8, v4

    move-object v4, v1

    move-object v1, v2

    goto/16 :goto_9

    :catchall_0
    move-exception v0

    move-object v11, v1

    move-object v1, v2

    goto/16 :goto_d

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v1, v2, LF1/i;->h:Landroid/graphics/Bitmap;

    iget-object v4, v2, LF1/i;->g:LF1/c;

    iget-object v7, v2, LF1/i;->f:LP1/i;

    iget-object v8, v2, LF1/i;->e:LP1/a;

    iget-object v9, v2, LF1/i;->d:LF1/l;

    :try_start_1
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v1

    move-object v1, v9

    goto/16 :goto_8

    :catchall_1
    move-exception v0

    move-object v11, v4

    move-object v3, v7

    :goto_1
    move-object v4, v8

    move-object v1, v9

    goto/16 :goto_d

    :cond_3
    iget-object v1, v2, LF1/i;->g:LF1/c;

    iget-object v4, v2, LF1/i;->f:LP1/i;

    iget-object v8, v2, LF1/i;->e:LP1/a;

    iget-object v9, v2, LF1/i;->d:LF1/l;

    :try_start_2
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object v11, v1

    move-object v1, v9

    goto :goto_3

    :catchall_2
    move-exception v0

    move-object v11, v1

    move-object v3, v4

    goto :goto_1

    :cond_4
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-interface {v2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->j(Lu2/i;)LQ2/X;

    move-result-object v0

    iget-object v4, v1, LF1/l;->f:LA/A;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v4, p1

    iget-object v9, v4, LP1/i;->w:Landroidx/lifecycle/N;

    new-instance v10, LP1/a;

    invoke-direct {v10, v9, v0}, LP1/a;-><init>(Landroidx/lifecycle/N;LQ2/X;)V

    invoke-static/range {p1 .. p1}, LP1/i;->a(LP1/i;)LP1/h;

    move-result-object v0

    iget-object v4, v1, LF1/l;->b:LP1/c;

    iput-object v4, v0, LP1/h;->b:LP1/c;

    iput-object v5, v0, LP1/h;->s:LQ1/f;

    invoke-virtual {v0}, LP1/h;->a()LP1/i;

    move-result-object v4

    sget-object v11, LF1/c;->a:LF1/c;

    :try_start_3
    iget-object v0, v4, LP1/i;->b:Ljava/lang/Object;

    sget-object v12, LP1/k;->a:LP1/k;

    if-eq v0, v12, :cond_d

    invoke-virtual {v9, v10}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/s;)V

    if-nez p2, :cond_5

    iget-object v0, v4, LP1/i;->w:Landroidx/lifecycle/N;

    iput-object v1, v2, LF1/i;->d:LF1/l;

    iput-object v10, v2, LF1/i;->e:LP1/a;

    iput-object v4, v2, LF1/i;->f:LP1/i;

    iput-object v11, v2, LF1/i;->g:LF1/c;

    iput v8, v2, LF1/i;->k:I

    invoke-static {v0, v2}, Lm0/d;->u(Landroidx/lifecycle/N;Lw2/c;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-ne v0, v3, :cond_5

    goto/16 :goto_e

    :goto_2
    move-object v3, v4

    move-object v4, v10

    goto/16 :goto_d

    :catchall_3
    move-exception v0

    goto :goto_2

    :cond_5
    move-object v8, v10

    :goto_3
    :try_start_4
    iget-object v0, v1, LF1/l;->c:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN1/d;

    if-eqz v0, :cond_6

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_6

    :goto_4
    move-object v3, v4

    :goto_5
    move-object v4, v8

    goto/16 :goto_d

    :cond_6
    :goto_6
    iget-object v0, v4, LP1/i;->B:LP1/c;

    iget-object v0, v0, LP1/c;->j:Landroid/graphics/drawable/Drawable;

    sget-object v9, LS1/d;->a:LP1/c;

    iget-object v9, v4, LP1/i;->c:LG1/n;

    if-eqz v9, :cond_8

    new-instance v10, LG1/g;

    iget-object v9, v9, LG1/n;->a:LG1/r;

    if-eqz v0, :cond_7

    invoke-virtual {v9, v0}, LG1/r;->j(Landroid/graphics/drawable/Drawable;)Lh0/b;

    move-result-object v0

    goto :goto_7

    :cond_7
    move-object v0, v5

    :goto_7
    invoke-direct {v10, v0}, LG1/g;-><init>(Lh0/b;)V

    invoke-virtual {v9, v10}, LG1/r;->k(LG1/i;)V

    :cond_8
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v4, LP1/i;->x:LQ1/h;

    iput-object v1, v2, LF1/i;->d:LF1/l;

    iput-object v8, v2, LF1/i;->e:LP1/a;

    iput-object v4, v2, LF1/i;->f:LP1/i;

    iput-object v11, v2, LF1/i;->g:LF1/c;

    iput-object v5, v2, LF1/i;->h:Landroid/graphics/Bitmap;

    iput v7, v2, LF1/i;->k:I

    invoke-interface {v0, v2}, LQ1/h;->f(LF1/i;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    if-ne v0, v3, :cond_9

    goto/16 :goto_e

    :cond_9
    move-object v7, v4

    move-object/from16 v17, v5

    move-object v4, v11

    :goto_8
    :try_start_5
    move-object v15, v0

    check-cast v15, LQ1/g;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v7, LP1/i;->s:LQ2/s;

    new-instance v9, LF1/j;

    const/16 v18, 0x0

    move-object v12, v9

    move-object v13, v7

    move-object v14, v1

    move-object/from16 v16, v4

    invoke-direct/range {v12 .. v18}, LF1/j;-><init>(LP1/i;LF1/l;LQ1/g;LF1/c;Landroid/graphics/Bitmap;Lu2/d;)V

    iput-object v1, v2, LF1/i;->d:LF1/l;

    iput-object v8, v2, LF1/i;->e:LP1/a;

    iput-object v7, v2, LF1/i;->f:LP1/i;

    iput-object v4, v2, LF1/i;->g:LF1/c;

    iput-object v5, v2, LF1/i;->h:Landroid/graphics/Bitmap;

    iput v6, v2, LF1/i;->k:I

    invoke-static {v0, v9, v2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    if-ne v0, v3, :cond_a

    goto :goto_e

    :cond_a
    move-object v3, v7

    :goto_9
    :try_start_6
    check-cast v0, LP1/j;

    instance-of v2, v0, LP1/p;

    if-eqz v2, :cond_b

    move-object v2, v0

    check-cast v2, LP1/p;

    iget-object v5, v3, LP1/i;->c:LG1/n;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LP1/p;->b:LP1/i;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_b

    :goto_a
    move-object v11, v4

    goto :goto_5

    :catchall_4
    move-exception v0

    goto :goto_a

    :cond_b
    instance-of v2, v0, LP1/e;

    if-eqz v2, :cond_c

    move-object v2, v0

    check-cast v2, LP1/e;

    iget-object v5, v3, LP1/i;->c:LG1/n;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v5, v4}, LF1/l;->b(LP1/e;LG1/n;LF1/c;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :goto_b
    iget-object v1, v8, LP1/a;->d:Landroidx/lifecycle/N;

    invoke-virtual {v1, v8}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :goto_c
    move-object v3, v0

    goto :goto_e

    :cond_c
    :try_start_7
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_5
    move-exception v0

    move-object v11, v4

    move-object v3, v7

    goto/16 :goto_5

    :catchall_6
    move-exception v0

    goto/16 :goto_4

    :cond_d
    :try_start_8
    new-instance v0, LP1/l;

    const-string v2, "The request\'s data is null."

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :goto_d
    :try_start_9
    instance-of v2, v0, Ljava/util/concurrent/CancellationException;

    if-nez v2, :cond_e

    iget-object v1, v1, LF1/l;->f:LA/A;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v0}, LA/A;->w(LP1/i;Ljava/lang/Throwable;)LP1/e;

    move-result-object v0

    iget-object v1, v3, LP1/i;->c:LG1/n;

    invoke-static {v0, v1, v11}, LF1/l;->b(LP1/e;LG1/n;LF1/c;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    iget-object v1, v4, LP1/a;->d:Landroidx/lifecycle/N;

    invoke-virtual {v1, v4}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    goto :goto_c

    :goto_e
    return-object v3

    :catchall_7
    move-exception v0

    goto :goto_f

    :cond_e
    :try_start_a
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    :goto_f
    iget-object v1, v4, LP1/a;->d:Landroidx/lifecycle/N;

    invoke-virtual {v1, v4}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    throw v0
.end method

.method public static b(LP1/e;LG1/n;LF1/c;)V
    .locals 0

    iget-object p0, p0, LP1/e;->b:LP1/i;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
