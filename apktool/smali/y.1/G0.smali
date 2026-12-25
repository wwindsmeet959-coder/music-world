.class public final Ly/G0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LD0/g;

.field public final b:LJ/j0;

.field public c:LD0/g;

.field public final d:LT/t;


# direct methods
.method public constructor <init>(LD0/g;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/G0;->a:LD0/g;

    sget-object v0, LJ/W;->i:LJ/W;

    const/4 v1, 0x0

    invoke-static {v1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/G0;->b:LJ/j0;

    new-instance v0, LD0/d;

    invoke-direct {v0, p1}, LD0/d;-><init>(LD0/g;)V

    iget-object v1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {p1, v1}, LD0/g;->a(I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD0/e;

    iget-object v4, v3, LD0/e;->a:Ljava/lang/Object;

    check-cast v4, LD0/l;

    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v4

    if-eqz v4, :cond_0

    iget-object v4, v4, LD0/H;->a:LD0/B;

    if-eqz v4, :cond_0

    iget v5, v3, LD0/e;->b:I

    iget v3, v3, LD0/e;->c:I

    invoke-virtual {v0, v4, v5, v3}, LD0/d;->a(LD0/B;II)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LD0/d;->c()LD0/g;

    move-result-object p1

    iput-object p1, p0, Ly/G0;->c:LD0/g;

    new-instance p1, LT/t;

    invoke-direct {p1}, LT/t;-><init>()V

    iput-object p1, p0, Ly/G0;->d:LT/t;

    return-void
.end method


# virtual methods
.method public final a(LJ/p;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    const v3, 0x44d294da

    invoke-virtual {v1, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v2, 0x6

    const/4 v5, 0x2

    if-nez v3, :cond_1

    invoke-virtual {v1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    or-int/2addr v3, v2

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    and-int/lit8 v6, v3, 0x3

    if-ne v6, v5, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_3
    :goto_2
    sget-object v6, Lv0/f0;->p:LJ/Y0;

    invoke-virtual {v1, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lv0/W;

    iget-object v7, v0, Ly/G0;->c:LD0/g;

    iget-object v8, v7, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    invoke-virtual {v7, v8}, LD0/g;->a(I)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    const/4 v10, 0x0

    :goto_3
    if-ge v10, v8, :cond_1c

    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LD0/e;

    iget v12, v11, LD0/e;->b:I

    iget v13, v11, LD0/e;->c:I

    if-eq v12, v13, :cond_1b

    const v12, 0x52793e0a

    invoke-virtual {v1, v12}, LJ/p;->V(I)V

    new-instance v12, Ly/o;

    const/4 v14, 0x2

    invoke-direct {v12, v0, v14}, Ly/o;-><init>(Ly/G0;I)V

    invoke-virtual {v12}, Ly/o;->a()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    iget v15, v11, LD0/e;->b:I

    if-nez v12, :cond_4

    goto :goto_6

    :cond_4
    iget-object v12, v0, Ly/G0;->b:LJ/j0;

    invoke-virtual {v12}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LD0/G;

    if-eqz v12, :cond_7

    invoke-virtual {v12, v15, v13}, LD0/G;->j(II)Lc0/i;

    move-result-object v4

    invoke-virtual {v12, v15}, LD0/G;->b(I)Lb0/d;

    move-result-object v5

    add-int/lit8 v14, v13, -0x1

    invoke-virtual {v12, v14}, LD0/G;->b(I)Lb0/d;

    move-result-object v14

    invoke-virtual {v12, v15}, LD0/G;->e(I)I

    move-result v9

    invoke-virtual {v12, v13}, LD0/G;->e(I)I

    move-result v12

    if-ne v9, v12, :cond_5

    iget v9, v14, Lb0/d;->a:F

    iget v12, v5, Lb0/d;->a:F

    invoke-static {v9, v12}, Ljava/lang/Math;->min(FF)F

    move-result v9

    goto :goto_4

    :cond_5
    const/4 v9, 0x0

    :goto_4
    iget v5, v5, Lb0/d;->b:F

    invoke-static {v9, v5}, La/a;->P(FF)J

    move-result-wide v18

    const-wide v20, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long v18, v18, v20

    iget-object v5, v4, Lc0/i;->d:Landroid/graphics/Matrix;

    if-nez v5, :cond_6

    new-instance v5, Landroid/graphics/Matrix;

    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    iput-object v5, v4, Lc0/i;->d:Landroid/graphics/Matrix;

    goto :goto_5

    :cond_6
    invoke-virtual {v5}, Landroid/graphics/Matrix;->reset()V

    :goto_5
    iget-object v5, v4, Lc0/i;->d:Landroid/graphics/Matrix;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static/range {v18 .. v19}, Lb0/c;->d(J)F

    move-result v9

    invoke-static/range {v18 .. v19}, Lb0/c;->e(J)F

    move-result v12

    invoke-virtual {v5, v9, v12}, Landroid/graphics/Matrix;->setTranslate(FF)V

    iget-object v5, v4, Lc0/i;->d:Landroid/graphics/Matrix;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v9, v4, Lc0/i;->a:Landroid/graphics/Path;

    invoke-virtual {v9, v5}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    goto :goto_7

    :cond_7
    :goto_6
    const/4 v4, 0x0

    :goto_7
    if-eqz v4, :cond_8

    new-instance v5, Lk3/d;

    const/16 v9, 0xa

    invoke-direct {v5, v9, v4}, Lk3/d;-><init>(ILjava/lang/Object;)V

    goto :goto_8

    :cond_8
    const/4 v5, 0x0

    :goto_8
    sget-object v4, LV/n;->a:LV/n;

    if-eqz v5, :cond_a

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    if-nez v5, :cond_9

    goto :goto_9

    :cond_9
    move-object v4, v5

    :cond_a
    :goto_9
    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v5, v9, :cond_b

    new-instance v5, Ls/i;

    invoke-direct {v5}, Ls/i;-><init>()V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, Ls/i;

    new-instance v12, Ly/H0;

    new-instance v14, Landroidx/media3/exoplayer/analytics/x;

    invoke-direct {v14, v0, v15, v13}, Landroidx/media3/exoplayer/analytics/x;-><init>(Ljava/lang/Object;II)V

    invoke-direct {v12, v14}, Ly/H0;-><init>(Landroidx/media3/exoplayer/analytics/x;)V

    invoke-interface {v4, v12}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    invoke-static {v4, v5}, Landroidx/compose/foundation/a;->h(LV/q;Ls/i;)LV/q;

    move-result-object v4

    sget-object v12, Lo0/o;->a:Lo0/n;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lo0/q;->b:Lo0/a;

    invoke-static {v4, v12}, Lo0/q;->h(LV/q;Lo0/a;)LV/q;

    move-result-object v4

    sget-object v12, Ly/i;->r:Ly/i;

    invoke-static {v4, v12}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v4

    invoke-virtual {v1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v12, v13

    invoke-virtual {v1, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v12, v13

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_c

    if-ne v13, v9, :cond_d

    :cond_c
    new-instance v13, Lh3/e;

    const/16 v12, 0x9

    invoke-direct {v13, v0, v11, v6, v12}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v13, LD2/a;

    invoke-static {v4, v5, v13}, Landroidx/compose/foundation/a;->g(LV/q;Ls/i;LD2/a;)LV/q;

    move-result-object v4

    const/4 v12, 0x0

    invoke-static {v4, v1, v12}, Lt/n;->a(LV/q;LJ/p;I)V

    iget-object v4, v11, LD0/e;->a:Ljava/lang/Object;

    check-cast v4, LD0/l;

    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v12

    if-eqz v12, :cond_e

    iget-object v13, v12, LD0/H;->a:LD0/B;

    if-nez v13, :cond_f

    iget-object v13, v12, LD0/H;->b:LD0/B;

    if-nez v13, :cond_f

    iget-object v13, v12, LD0/H;->c:LD0/B;

    if-nez v13, :cond_f

    iget-object v12, v12, LD0/H;->d:LD0/B;

    if-nez v12, :cond_f

    :cond_e
    const/4 v4, 0x0

    const/4 v13, 0x2

    const/16 v16, 0x4

    goto/16 :goto_11

    :cond_f
    const v12, 0x5286d076

    invoke-virtual {v1, v12}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_10

    new-instance v12, Ly/c0;

    invoke-direct {v12}, Ly/c0;-><init>()V

    invoke-virtual {v1, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v12, Ly/c0;

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_11

    new-instance v13, Ly/E0;

    const/4 v14, 0x0

    invoke-direct {v13, v12, v5, v14}, Ly/E0;-><init>(Ly/c0;Ls/i;Lu2/d;)V

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_a

    :cond_11
    const/4 v14, 0x0

    :goto_a
    check-cast v13, LD2/e;

    invoke-static {v13, v1, v5}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v5, v12, Ly/c0;->a:LJ/g0;

    invoke-virtual {v5}, LJ/g0;->f()I

    move-result v5

    const/4 v13, 0x2

    and-int/2addr v5, v13

    const/4 v15, 0x1

    if-eqz v5, :cond_12

    move v5, v15

    goto :goto_b

    :cond_12
    const/4 v5, 0x0

    :goto_b
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v18

    iget-object v5, v12, Ly/c0;->a:LJ/g0;

    invoke-virtual {v5}, LJ/g0;->f()I

    move-result v17

    and-int/lit8 v17, v17, 0x1

    if-eqz v17, :cond_13

    move/from16 v17, v15

    goto :goto_c

    :cond_13
    const/16 v17, 0x0

    :goto_c
    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v19

    invoke-virtual {v5}, LJ/g0;->f()I

    move-result v5

    const/16 v16, 0x4

    and-int/lit8 v5, v5, 0x4

    if-eqz v5, :cond_14

    goto :goto_d

    :cond_14
    const/4 v15, 0x0

    :goto_d
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v20

    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v5

    if-eqz v5, :cond_15

    iget-object v5, v5, LD0/H;->a:LD0/B;

    move-object/from16 v21, v5

    goto :goto_e

    :cond_15
    move-object/from16 v21, v14

    :goto_e
    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v5

    if-eqz v5, :cond_16

    iget-object v5, v5, LD0/H;->b:LD0/B;

    move-object/from16 v22, v5

    goto :goto_f

    :cond_16
    move-object/from16 v22, v14

    :goto_f
    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v5

    if-eqz v5, :cond_17

    iget-object v5, v5, LD0/H;->c:LD0/B;

    move-object/from16 v23, v5

    goto :goto_10

    :cond_17
    move-object/from16 v23, v14

    :goto_10
    invoke-virtual {v4}, LD0/l;->a()LD0/H;

    move-result-object v4

    if-eqz v4, :cond_18

    iget-object v14, v4, LD0/H;->d:LD0/B;

    :cond_18
    move-object/from16 v24, v14

    filled-new-array/range {v18 .. v24}, [Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v5, v14

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v5, :cond_19

    if-ne v14, v9, :cond_1a

    :cond_19
    new-instance v14, LS/h;

    const/16 v5, 0xd

    invoke-direct {v14, v0, v11, v12, v5}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v14, LD2/c;

    shl-int/lit8 v5, v3, 0x6

    and-int/lit16 v5, v5, 0x380

    invoke-virtual {v0, v4, v14, v1, v5}, Ly/G0;->b([Ljava/lang/Object;LD2/c;LJ/p;I)V

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    goto :goto_12

    :goto_11
    const v5, 0x52a3520e

    invoke-virtual {v1, v5}, LJ/p;->V(I)V

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    :goto_12
    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    goto :goto_13

    :cond_1b
    move v13, v5

    const/4 v4, 0x0

    const/16 v16, 0x4

    const v5, 0x52a3884e

    invoke-virtual {v1, v5}, LJ/p;->V(I)V

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    :goto_13
    add-int/lit8 v10, v10, 0x1

    move v5, v13

    goto/16 :goto_3

    :cond_1c
    :goto_14
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_1d

    new-instance v3, LS0/q;

    const/4 v4, 0x7

    invoke-direct {v3, v0, v2, v4}, LS0/q;-><init>(Ljava/lang/Object;II)V

    iput-object v3, v1, LJ/s0;->d:LD2/e;

    :cond_1d
    return-void
.end method

.method public final b([Ljava/lang/Object;LD2/c;LJ/p;I)V
    .locals 7

    const v0, -0x7c28da43

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x30

    const/16 v1, 0x20

    if-nez v0, :cond_1

    invoke-virtual {p3, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit16 v2, p4, 0x180

    if-nez v2, :cond_3

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    array-length v2, p1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x0

    const v4, -0x18d62237

    const/4 v5, 0x0

    invoke-virtual {p3, v4, v5, v2, v3}, LJ/p;->R(IILjava/lang/Object;Ljava/lang/Object;)V

    array-length v2, p1

    move v3, v5

    :goto_3
    if-ge v3, v2, :cond_5

    aget-object v4, p1, v3

    invoke-virtual {p3, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x4

    goto :goto_4

    :cond_4
    move v4, v5

    :goto_4
    or-int/2addr v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {p3, v5}, LJ/p;->q(Z)V

    and-int/lit8 v2, v0, 0xe

    if-nez v2, :cond_6

    or-int/lit8 v0, v0, 0x2

    :cond_6
    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_8

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_6

    :cond_8
    :goto_5
    new-instance v2, LE2/z;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LE2/z;-><init>(I)V

    iget-object v3, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, p1}, LE2/z;->b(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, v0, 0x70

    if-ne v0, v1, :cond_9

    const/4 v5, 0x1

    :cond_9
    or-int v0, v3, v5

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_a

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_b

    :cond_a
    new-instance v1, Ly/n;

    const/4 v0, 0x1

    invoke-direct {v1, p0, p2, v0}, Ly/n;-><init>(Ly/G0;LD2/c;I)V

    invoke-virtual {p3, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v1, LD2/c;

    invoke-static {v2, v1, p3}, LJ/d;->f([Ljava/lang/Object;LD2/c;LJ/p;)V

    :goto_6
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_c

    new-instance v6, LC/a;

    const/16 v5, 0x8

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LC/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v6, p3, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method
