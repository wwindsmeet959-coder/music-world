.class public abstract LG1/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG1/s;

.field public static final b:LG1/A;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, LG1/s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LG1/t;->a:LG1/s;

    new-instance v0, LG1/A;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LG1/t;->b:LG1/A;

    return-void
.end method

.method public static final a(LG1/u;Ljava/lang/String;LV/q;LD2/c;LD2/c;LV/d;Ls0/j;FLc0/l;IZLJ/p;II)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v3, p6

    move/from16 v2, p9

    move-object/from16 v1, p11

    move/from16 v15, p12

    const v7, -0x1920fec5

    invoke-virtual {v1, v7}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v7, v15, 0xe

    const/4 v8, 0x4

    if-nez v7, :cond_1

    invoke-virtual {v1, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    move v7, v8

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v15

    goto :goto_1

    :cond_1
    move v7, v15

    :goto_1
    and-int/lit8 v10, v15, 0x70

    move-object/from16 v14, p1

    if-nez v10, :cond_3

    invoke-virtual {v1, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2

    const/16 v10, 0x20

    goto :goto_2

    :cond_2
    const/16 v10, 0x10

    :goto_2
    or-int/2addr v7, v10

    :cond_3
    and-int/lit16 v10, v15, 0x380

    if-nez v10, :cond_5

    invoke-virtual {v1, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    const/16 v10, 0x100

    goto :goto_3

    :cond_4
    const/16 v10, 0x80

    :goto_3
    or-int/2addr v7, v10

    :cond_5
    and-int/lit16 v10, v15, 0x1c00

    if-nez v10, :cond_7

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    const/16 v10, 0x800

    goto :goto_4

    :cond_6
    const/16 v10, 0x400

    :goto_4
    or-int/2addr v7, v10

    :cond_7
    const v10, 0xe000

    and-int v11, v15, v10

    if-nez v11, :cond_9

    invoke-virtual {v1, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    const/16 v11, 0x4000

    goto :goto_5

    :cond_8
    const/16 v11, 0x2000

    :goto_5
    or-int/2addr v7, v11

    :cond_9
    const/high16 v11, 0x70000

    and-int v12, v15, v11

    move-object/from16 v13, p5

    if-nez v12, :cond_b

    invoke-virtual {v1, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    const/high16 v12, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v12, 0x10000

    :goto_6
    or-int/2addr v7, v12

    :cond_b
    const/high16 v12, 0x380000

    and-int v16, v15, v12

    if-nez v16, :cond_d

    invoke-virtual {v1, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v16, 0x80000

    :goto_7
    or-int v7, v7, v16

    :cond_d
    const/high16 v16, 0x1c00000

    and-int v17, v15, v16

    move/from16 v12, p7

    if-nez v17, :cond_f

    invoke-virtual {v1, v12}, LJ/p;->d(F)Z

    move-result v18

    if-eqz v18, :cond_e

    const/high16 v18, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v18, 0x400000

    :goto_8
    or-int v7, v7, v18

    :cond_f
    const/high16 v18, 0xe000000

    and-int v18, v15, v18

    move-object/from16 v11, p8

    if-nez v18, :cond_11

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_10

    const/high16 v19, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v19, 0x2000000

    :goto_9
    or-int v7, v7, v19

    :cond_11
    const/high16 v19, 0x70000000

    and-int v19, v15, v19

    if-nez v19, :cond_13

    invoke-virtual {v1, v2}, LJ/p;->e(I)Z

    move-result v19

    if-eqz v19, :cond_12

    const/high16 v19, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v19, 0x10000000

    :goto_a
    or-int v7, v7, v19

    :cond_13
    and-int/lit8 v19, p13, 0xe

    move/from16 v10, p10

    if-nez v19, :cond_15

    invoke-virtual {v1, v10}, LJ/p;->h(Z)Z

    move-result v20

    if-eqz v20, :cond_14

    goto :goto_b

    :cond_14
    const/4 v8, 0x2

    :goto_b
    or-int v8, p13, v8

    goto :goto_c

    :cond_15
    move/from16 v8, p13

    :goto_c
    const v20, 0x5b6db6db

    and-int v9, v7, v20

    const v10, 0x12492492

    if-ne v9, v10, :cond_17

    and-int/lit8 v9, v8, 0xb

    const/4 v10, 0x2

    if-ne v9, v10, :cond_17

    invoke-virtual/range {p11 .. p11}, LJ/p;->C()Z

    move-result v9

    if-nez v9, :cond_16

    goto :goto_d

    :cond_16
    invoke-virtual/range {p11 .. p11}, LJ/p;->Q()V

    goto/16 :goto_12

    :cond_17
    :goto_d
    iget-object v9, v0, LG1/u;->a:LP1/i;

    sget-object v10, LG1/D;->b:LQ1/e;

    const v10, 0x63ff5e82

    invoke-virtual {v1, v10}, LJ/p;->W(I)V

    sget-object v10, LJ/l;->a:LJ/W;

    iget-object v11, v9, LP1/i;->A:LP1/d;

    const/4 v12, 0x0

    iget-object v11, v11, LP1/d;->a:LQ1/h;

    if-eqz v11, :cond_18

    invoke-virtual {v1, v12}, LJ/p;->q(Z)V

    goto :goto_f

    :cond_18
    const v11, 0x1856439f

    invoke-virtual {v1, v11}, LJ/p;->W(I)V

    sget-object v11, Ls0/i;->d:Ls0/l;

    invoke-static {v3, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_19

    sget-object v11, LG1/D;->b:LQ1/e;

    goto :goto_e

    :cond_19
    const v11, 0x18564e9e

    invoke-virtual {v1, v11}, LJ/p;->W(I)V

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v10, :cond_1a

    new-instance v11, LG1/x;

    invoke-direct {v11}, LG1/x;-><init>()V

    invoke-virtual {v1, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v11, LG1/x;

    invoke-virtual {v1, v12}, LJ/p;->q(Z)V

    :goto_e
    invoke-virtual {v1, v12}, LJ/p;->q(Z)V

    const v12, -0xd8b4232

    invoke-virtual {v1, v12}, LJ/p;->W(I)V

    const v12, 0x18565abd

    invoke-virtual {v1, v12}, LJ/p;->W(I)V

    invoke-virtual {v1, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v21

    or-int v12, v12, v21

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_1b

    if-ne v13, v10, :cond_1c

    :cond_1b
    invoke-static {v9}, LP1/i;->a(LP1/i;)LP1/h;

    move-result-object v9

    iput-object v11, v9, LP1/h;->o:LQ1/h;

    const/4 v11, 0x0

    iput-object v11, v9, LP1/h;->q:Landroidx/lifecycle/N;

    iput-object v11, v9, LP1/h;->r:LQ1/h;

    iput-object v11, v9, LP1/h;->s:LQ1/f;

    invoke-virtual {v9}, LP1/h;->a()LP1/i;

    move-result-object v13

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1c
    move-object v9, v13

    check-cast v9, LP1/i;

    const/4 v11, 0x0

    invoke-virtual {v1, v11}, LJ/p;->q(Z)V

    invoke-virtual {v1, v11}, LJ/p;->q(Z)V

    invoke-virtual {v1, v11}, LJ/p;->q(Z)V

    :goto_f
    shr-int/lit8 v11, v7, 0x6

    const v12, 0xe000

    and-int/2addr v12, v11

    const v13, 0x62169369

    invoke-virtual {v1, v13}, LJ/p;->W(I)V

    const v13, 0x38ccb86a

    invoke-virtual {v1, v13}, LJ/p;->W(I)V

    const-string v13, "rememberAsyncImagePainter"

    invoke-static {v13}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-static {v9, v1}, LG1/D;->a(LP1/i;LJ/p;)LP1/i;

    move-result-object v13

    invoke-static {v13}, LG1/t;->e(LP1/i;)V

    const v14, 0x413fabbd

    invoke-virtual {v1, v14}, LJ/p;->W(I)V

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v15, v0, LG1/u;->c:LF1/l;

    if-ne v14, v10, :cond_1d

    :try_start_1
    new-instance v14, LG1/r;

    invoke-direct {v14, v13, v15}, LG1/r;-><init>(LP1/i;LF1/l;)V

    invoke-virtual {v1, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_10

    :catchall_0
    move-exception v0

    goto/16 :goto_13

    :cond_1d
    :goto_10
    move-object v10, v14

    check-cast v10, LG1/r;

    const/4 v14, 0x0

    invoke-virtual {v1, v14}, LJ/p;->q(Z)V

    iput-object v5, v10, LG1/r;->o:LD2/c;

    iput-object v6, v10, LG1/r;->p:LD2/c;

    iput-object v3, v10, LG1/r;->q:Ls0/j;

    iput v2, v10, LG1/r;->r:I

    sget-object v14, Lv0/r0;->a:LJ/Y0;

    invoke-virtual {v1, v14}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    iput-boolean v14, v10, LG1/r;->s:Z

    iget-object v14, v10, LG1/r;->v:LJ/j0;

    invoke-virtual {v14, v15}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v14, v10, LG1/r;->u:LJ/j0;

    invoke-virtual {v14, v13}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v10}, LG1/r;->a()V

    const/4 v13, 0x0

    invoke-virtual {v1, v13}, LJ/p;->q(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {v1, v13}, LJ/p;->q(Z)V

    iget-object v9, v9, LP1/i;->x:LQ1/h;

    instance-of v13, v9, LG1/x;

    if-eqz v13, :cond_1e

    check-cast v9, LV/q;

    invoke-interface {v4, v9}, LV/q;->c(LV/q;)LV/q;

    move-result-object v9

    goto :goto_11

    :cond_1e
    move-object v9, v4

    :goto_11
    shl-int/lit8 v7, v7, 0x3

    and-int/lit16 v7, v7, 0x380

    and-int/lit16 v13, v11, 0x1c00

    or-int/2addr v7, v13

    or-int/2addr v7, v12

    const/high16 v12, 0x70000

    and-int/2addr v12, v11

    or-int/2addr v7, v12

    const/high16 v12, 0x380000

    and-int/2addr v11, v12

    or-int/2addr v7, v11

    shl-int/lit8 v8, v8, 0x15

    and-int v8, v8, v16

    or-int v16, v7, v8

    move-object v7, v9

    move-object v8, v10

    move-object/from16 v9, p1

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    move/from16 v12, p7

    move-object/from16 v13, p8

    move/from16 v14, p10

    move-object/from16 v15, p11

    invoke-static/range {v7 .. v16}, LG1/t;->c(LV/q;LG1/r;Ljava/lang/String;LV/d;Ls0/j;FLc0/l;ZLJ/p;I)V

    :goto_12
    invoke-virtual/range {p11 .. p11}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_1f

    new-instance v14, LG1/a;

    move-object v1, v14

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move/from16 v9, p7

    move-object/from16 v10, p8

    move/from16 v11, p9

    move/from16 v12, p10

    move/from16 v13, p12

    move-object v0, v14

    move/from16 v14, p13

    invoke-direct/range {v1 .. v14}, LG1/a;-><init>(LG1/u;Ljava/lang/String;LV/q;LD2/c;LD2/c;LV/d;Ls0/j;FLc0/l;IZII)V

    iput-object v0, v15, LJ/s0;->d:LD2/e;

    :cond_1f
    return-void

    :goto_13
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public static final b(LP1/i;Ljava/lang/String;LV/q;LJ/p;I)V
    .locals 15

    move-object/from16 v14, p3

    sget-object v6, Ls0/i;->a:Ls0/L;

    const v0, 0x567d9ae5

    invoke-virtual {v14, v0}, LJ/p;->W(I)V

    sget-object v3, LG1/r;->w:LG1/c;

    sget-object v5, LV/b;->h:LV/i;

    sget-object v0, LG1/t;->b:LG1/A;

    sget-object v1, LG1/B;->a:LJ/Y0;

    invoke-virtual {v14, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF1/l;

    if-nez v1, :cond_0

    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v14, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-static {v1}, LF1/a;->a(Landroid/content/Context;)LF1/l;

    move-result-object v1

    :cond_0
    shl-int/lit8 v2, p4, 0x3

    and-int/lit16 v2, v2, 0x1c00

    const v4, 0xc00208

    or-int/2addr v2, v4

    const v4, 0x791ea4c2

    invoke-virtual {v14, v4}, LJ/p;->W(I)V

    new-instance v4, LG1/u;

    move-object v7, p0

    invoke-direct {v4, p0, v0, v1}, LG1/u;-><init>(LP1/i;LG1/A;LF1/l;)V

    shr-int/lit8 v0, v2, 0x3

    and-int/lit16 v0, v0, 0x380

    const/high16 v1, 0x180000

    or-int v12, v0, v1

    const/4 v13, 0x0

    const/4 v7, 0x0

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v11, 0x1

    move-object v0, v4

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object v4, v7

    move v7, v8

    move-object v8, v9

    move v9, v10

    move v10, v11

    move-object/from16 v11, p3

    invoke-static/range {v0 .. v13}, LG1/t;->a(LG1/u;Ljava/lang/String;LV/q;LD2/c;LD2/c;LV/d;Ls0/j;FLc0/l;IZLJ/p;II)V

    const/4 v0, 0x0

    invoke-virtual {v14, v0}, LJ/p;->q(Z)V

    invoke-virtual {v14, v0}, LJ/p;->q(Z)V

    return-void
.end method

.method public static final c(LV/q;LG1/r;Ljava/lang/String;LV/d;Ls0/j;FLc0/l;ZLJ/p;I)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v8, p7

    move-object/from16 v0, p8

    move/from16 v9, p9

    const/4 v2, 0x0

    const v4, 0x2e5be4e8    # 4.9998145E-11f

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v9, 0xe

    if-nez v4, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v9

    goto :goto_1

    :cond_1
    move v4, v9

    :goto_1
    and-int/lit8 v5, v9, 0x70

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v4, v6

    goto :goto_3

    :cond_3
    move-object/from16 v5, p1

    :goto_3
    and-int/lit16 v6, v9, 0x380

    if-nez v6, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_4

    :cond_4
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v4, v6

    :cond_5
    and-int/lit16 v6, v9, 0x1c00

    if-nez v6, :cond_7

    move-object/from16 v6, p3

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_5

    :cond_6
    const/16 v7, 0x400

    :goto_5
    or-int/2addr v4, v7

    goto :goto_6

    :cond_7
    move-object/from16 v6, p3

    :goto_6
    const v7, 0xe000

    and-int/2addr v7, v9

    if-nez v7, :cond_9

    move-object/from16 v7, p4

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x4000

    goto :goto_7

    :cond_8
    const/16 v10, 0x2000

    :goto_7
    or-int/2addr v4, v10

    goto :goto_8

    :cond_9
    move-object/from16 v7, p4

    :goto_8
    const/high16 v10, 0x70000

    and-int/2addr v10, v9

    move/from16 v15, p5

    if-nez v10, :cond_b

    invoke-virtual {v0, v15}, LJ/p;->d(F)Z

    move-result v10

    if-eqz v10, :cond_a

    const/high16 v10, 0x20000

    goto :goto_9

    :cond_a
    const/high16 v10, 0x10000

    :goto_9
    or-int/2addr v4, v10

    :cond_b
    const/high16 v10, 0x380000

    and-int/2addr v10, v9

    move-object/from16 v14, p6

    if-nez v10, :cond_d

    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c

    const/high16 v10, 0x100000

    goto :goto_a

    :cond_c
    const/high16 v10, 0x80000

    :goto_a
    or-int/2addr v4, v10

    :cond_d
    const/high16 v10, 0x1c00000

    and-int/2addr v10, v9

    if-nez v10, :cond_f

    invoke-virtual {v0, v8}, LJ/p;->h(Z)Z

    move-result v10

    if-eqz v10, :cond_e

    const/high16 v10, 0x800000

    goto :goto_b

    :cond_e
    const/high16 v10, 0x400000

    :goto_b
    or-int/2addr v4, v10

    :cond_f
    const v10, 0x16db6db

    and-int/2addr v4, v10

    const v10, 0x492492

    if-ne v4, v10, :cond_11

    invoke-virtual/range {p8 .. p8}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_10

    goto :goto_c

    :cond_10
    invoke-virtual/range {p8 .. p8}, LJ/p;->Q()V

    goto/16 :goto_f

    :cond_11
    :goto_c
    sget-object v4, LG1/D;->b:LQ1/e;

    if-eqz v3, :cond_12

    new-instance v4, LG1/C;

    invoke-direct {v4, v3, v2}, LG1/C;-><init>(Ljava/lang/String;I)V

    invoke-static {v1, v4}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v4

    goto :goto_d

    :cond_12
    move-object v4, v1

    :goto_d
    if-eqz v8, :cond_13

    invoke-static {v4}, LG2/a;->o(LV/q;)LV/q;

    move-result-object v4

    :cond_13
    new-instance v13, Lcoil/compose/ContentPainterElement;

    move-object v10, v13

    move-object/from16 v11, p1

    move-object/from16 v12, p3

    move-object v2, v13

    move-object/from16 v13, p4

    move/from16 v14, p5

    move-object/from16 v15, p6

    invoke-direct/range {v10 .. v15}, Lcoil/compose/ContentPainterElement;-><init>(LG1/r;LV/d;Ls0/j;FLc0/l;)V

    invoke-interface {v4, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    sget-object v4, LG1/d;->a:LG1/d;

    const v10, 0x207baf9a

    invoke-virtual {v0, v10}, LJ/p;->W(I)V

    iget v10, v0, LJ/p;->P:I

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p8 .. p8}, LJ/p;->n()LJ/n0;

    move-result-object v11

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    const v13, 0x53ca7ea5

    invoke-virtual {v0, v13}, LJ/p;->W(I)V

    invoke-virtual/range {p8 .. p8}, LJ/p;->Z()V

    iget-boolean v13, v0, LJ/p;->O:Z

    if-eqz v13, :cond_14

    new-instance v13, LA/z;

    const/4 v14, 0x7

    invoke-direct {v13, v14, v12}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_14
    invoke-virtual/range {p8 .. p8}, LJ/p;->i0()V

    :goto_e
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v0, LJ/p;->O:Z

    if-nez v4, :cond_15

    invoke-virtual/range {p8 .. p8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v4, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_16

    :cond_15
    invoke-static {v10, v0, v10, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_f
    invoke-virtual/range {p8 .. p8}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_17

    new-instance v11, LG1/b;

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LG1/b;-><init>(LV/q;LG1/r;Ljava/lang/String;LV/d;Ls0/j;FLc0/l;ZI)V

    iput-object v11, v10, LJ/s0;->d:LD2/e;

    :cond_17
    return-void
.end method

.method public static d(Ljava/lang/String;)V
    .locals 4

    const-string v0, "If you wish to display this "

    const-string v1, ", use androidx.compose.foundation.Image."

    invoke-static {v0, p0, v1}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unsupported type: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ". "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static final e(LP1/i;)V
    .locals 3

    iget-object v0, p0, LP1/i;->b:Ljava/lang/Object;

    instance-of v1, v0, LP1/h;

    if-nez v1, :cond_4

    instance-of v1, v0, Lc0/g;

    const/4 v2, 0x0

    if-nez v1, :cond_3

    instance-of v1, v0, Li0/f;

    if-nez v1, :cond_2

    instance-of v0, v0, Lh0/b;

    if-nez v0, :cond_1

    iget-object p0, p0, LP1/i;->c:LG1/n;

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "request.target must be null."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    const-string p0, "Painter"

    invoke-static {p0}, LG1/t;->d(Ljava/lang/String;)V

    throw v2

    :cond_2
    const-string p0, "ImageVector"

    invoke-static {p0}, LG1/t;->d(Ljava/lang/String;)V

    throw v2

    :cond_3
    const-string p0, "ImageBitmap"

    invoke-static {p0}, LG1/t;->d(Ljava/lang/String;)V

    throw v2

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
