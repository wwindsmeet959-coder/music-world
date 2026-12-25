.class public abstract Ly/X;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly/U;

.field public static final b:Lo0/a;

.field public static final c:Ly/J0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Ly/U;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ly/U;-><init>(I)V

    sput-object v0, Ly/X;->a:Ly/U;

    new-instance v0, Lo0/a;

    const/16 v1, 0x3f0

    invoke-direct {v0, v1}, Lo0/a;-><init>(I)V

    sput-object v0, Ly/X;->b:Lo0/a;

    new-instance v0, Ly/J0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Ly/J0;-><init>(II)V

    sput-object v0, Ly/X;->c:Ly/J0;

    return-void
.end method

.method public static final a(LD0/g;LV/q;LD0/J;LD2/c;IZIILjava/util/Map;LA/G;LJ/p;I)V
    .locals 31

    move-object/from16 v13, p0

    move/from16 v15, p6

    move/from16 v14, p7

    move-object/from16 v12, p10

    move/from16 v11, p11

    const v1, -0x3f70023c

    invoke-virtual {v12, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v11, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v12, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v11

    goto :goto_1

    :cond_1
    move v1, v11

    :goto_1
    and-int/lit8 v3, v11, 0x30

    if-nez v3, :cond_3

    move-object/from16 v3, p1

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    goto :goto_3

    :cond_3
    move-object/from16 v3, p1

    :goto_3
    and-int/lit16 v4, v11, 0x180

    move-object/from16 v9, p2

    if-nez v4, :cond_5

    invoke-virtual {v12, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_4

    :cond_4
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v1, v4

    :cond_5
    and-int/lit16 v4, v11, 0xc00

    move-object/from16 v8, p3

    if-nez v4, :cond_7

    invoke-virtual {v12, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_5

    :cond_6
    const/16 v4, 0x400

    :goto_5
    or-int/2addr v1, v4

    :cond_7
    and-int/lit16 v4, v11, 0x6000

    move/from16 v7, p4

    if-nez v4, :cond_9

    invoke-virtual {v12, v7}, LJ/p;->e(I)Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v4, 0x4000

    goto :goto_6

    :cond_8
    const/16 v4, 0x2000

    :goto_6
    or-int/2addr v1, v4

    :cond_9
    const/high16 v4, 0x30000

    and-int/2addr v4, v11

    move/from16 v6, p5

    if-nez v4, :cond_b

    invoke-virtual {v12, v6}, LJ/p;->h(Z)Z

    move-result v4

    if-eqz v4, :cond_a

    const/high16 v4, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v4, 0x10000

    :goto_7
    or-int/2addr v1, v4

    :cond_b
    const/high16 v4, 0x180000

    and-int/2addr v4, v11

    if-nez v4, :cond_d

    invoke-virtual {v12, v15}, LJ/p;->e(I)Z

    move-result v4

    if-eqz v4, :cond_c

    const/high16 v4, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v4, 0x80000

    :goto_8
    or-int/2addr v1, v4

    :cond_d
    const/high16 v4, 0xc00000

    and-int/2addr v4, v11

    if-nez v4, :cond_f

    invoke-virtual {v12, v14}, LJ/p;->e(I)Z

    move-result v4

    if-eqz v4, :cond_e

    const/high16 v4, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v4, 0x400000

    :goto_9
    or-int/2addr v1, v4

    :cond_f
    const/high16 v4, 0x6000000

    and-int/2addr v4, v11

    move-object/from16 v5, p8

    if-nez v4, :cond_11

    invoke-virtual {v12, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    const/high16 v4, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v4, 0x2000000

    :goto_a
    or-int/2addr v1, v4

    :cond_11
    const/high16 v4, 0x30000000

    or-int/2addr v1, v4

    const v4, 0x12492493

    and-int/2addr v4, v1

    const v0, 0x12492492

    if-ne v4, v0, :cond_13

    invoke-virtual/range {p10 .. p10}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_12

    goto :goto_b

    :cond_12
    invoke-virtual/range {p10 .. p10}, LJ/p;->Q()V

    move-object/from16 v10, p9

    move-object v2, v12

    goto/16 :goto_17

    :cond_13
    :goto_b
    invoke-static {v14, v15}, Ly/X;->w(II)V

    sget-object v0, LC/N;->a:LJ/z;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_22

    const v0, -0x5e710e46

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    const/4 v0, 0x0

    invoke-virtual {v12, v0}, LJ/p;->q(Z)V

    sget-object v4, Ly/h;->a:Lq2/i;

    iget-object v4, v13, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    iget-object v2, v13, LD0/g;->d:Ljava/util/List;

    if-eqz v2, :cond_17

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v10

    :goto_c
    if-ge v0, v10, :cond_16

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v2

    move-object/from16 v2, v19

    check-cast v2, LD0/e;

    iget-object v3, v2, LD0/e;->a:Ljava/lang/Object;

    instance-of v3, v3, Ljava/lang/String;

    if-eqz v3, :cond_15

    const-string v3, "androidx.compose.foundation.text.inlineContent"

    iget-object v5, v2, LD0/e;->d:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_15

    iget v3, v2, LD0/e;->b:I

    iget v2, v2, LD0/e;->c:I

    const/4 v5, 0x0

    invoke-static {v5, v4, v3, v2}, LD0/h;->c(IIII)Z

    move-result v2

    if-eqz v2, :cond_14

    const/4 v0, 0x1

    goto :goto_f

    :cond_14
    :goto_d
    const/16 v18, 0x1

    goto :goto_e

    :cond_15
    const/4 v5, 0x0

    goto :goto_d

    :goto_e
    add-int/lit8 v0, v0, 0x1

    move-object/from16 v3, p1

    move-object/from16 v5, p8

    move-object/from16 v2, v20

    goto :goto_c

    :cond_16
    const/4 v5, 0x0

    const/16 v18, 0x1

    move v0, v5

    goto :goto_10

    :cond_17
    move v5, v0

    :goto_f
    const/16 v18, 0x1

    :goto_10
    invoke-static/range {p0 .. p0}, Lp3/l;->Q(LD0/g;)Z

    move-result v2

    const/16 v30, 0x0

    if-nez v0, :cond_1b

    if-nez v2, :cond_1b

    const v0, -0x5e6e6a35

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const v10, 0x1ffff

    move-object/from16 v4, p1

    move/from16 v16, v5

    move v5, v2

    move v6, v3

    move-object v7, v0

    move v8, v1

    move v9, v10

    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object v0

    sget-object v1, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v12, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, LI0/k;

    const/16 v17, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move/from16 v7, v16

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v11, v30

    move-object v15, v12

    move-object/from16 v12, v17

    invoke-static/range {v0 .. v12}, Ly/X;->v(LV/q;LD0/g;LD0/J;LD2/c;IZIILI0/k;Ljava/util/List;LD2/c;LA/G;LD2/c;)LV/q;

    move-result-object v0

    sget-object v1, Ly/g;->c:Ly/g;

    iget v2, v15, LJ/p;->P:I

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p10 .. p10}, LJ/p;->n()LJ/n0;

    move-result-object v3

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p10 .. p10}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_18

    invoke-virtual {v15, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_18
    invoke-virtual/range {p10 .. p10}, LJ/p;->i0()V

    :goto_11
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_1a

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_13

    :cond_19
    :goto_12
    const/4 v2, 0x1

    goto :goto_14

    :cond_1a
    :goto_13
    invoke-static {v2, v15, v2, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_12

    :goto_14
    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    move-object v2, v15

    goto/16 :goto_16

    :cond_1b
    move v3, v5

    move-object v15, v12

    move/from16 v2, v18

    const v4, -0x5e60a490

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    and-int/lit8 v4, v1, 0xe

    const/4 v5, 0x4

    if-ne v4, v5, :cond_1c

    move v10, v2

    goto :goto_15

    :cond_1c
    move v10, v3

    :goto_15
    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v4, LJ/l;->a:LJ/W;

    if-nez v10, :cond_1d

    if-ne v2, v4, :cond_1e

    :cond_1d
    sget-object v2, LJ/W;->i:LJ/W;

    invoke-static {v13, v2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/g;

    sget-object v6, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v15, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v24, v6

    check-cast v24, LI0/k;

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_1f

    if-ne v7, v4, :cond_20

    :cond_1f
    new-instance v7, Lr/p0;

    const/4 v4, 0x2

    invoke-direct {v7, v2, v4}, Lr/p0;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    move-object/from16 v26, v7

    check-cast v26, LD2/c;

    shr-int/lit8 v2, v1, 0x3

    and-int/lit16 v2, v2, 0x38e

    shr-int/lit8 v4, v1, 0xc

    const v6, 0xe000

    and-int/2addr v4, v6

    or-int/2addr v2, v4

    shl-int/lit8 v4, v1, 0x9

    const/high16 v6, 0x70000

    and-int/2addr v4, v6

    or-int/2addr v2, v4

    shl-int/lit8 v4, v1, 0x6

    const/high16 v6, 0x380000

    and-int/2addr v6, v4

    or-int/2addr v2, v6

    const/high16 v6, 0x1c00000

    and-int/2addr v6, v4

    or-int/2addr v2, v6

    const/high16 v6, 0xe000000

    and-int/2addr v6, v4

    or-int/2addr v2, v6

    const/high16 v6, 0x70000000

    and-int/2addr v4, v6

    or-int v28, v2, v4

    shr-int/lit8 v1, v1, 0x15

    and-int/lit16 v1, v1, 0x380

    move-object/from16 v14, p1

    move-object v2, v15

    move-object v15, v5

    move-object/from16 v16, p3

    move/from16 v17, v0

    move-object/from16 v18, p8

    move-object/from16 v19, p2

    move/from16 v20, p4

    move/from16 v21, p5

    move/from16 v22, p6

    move/from16 v23, p7

    move-object/from16 v25, v30

    move-object/from16 v27, p10

    move/from16 v29, v1

    invoke-static/range {v14 .. v29}, Ly/X;->f(LV/q;LD0/g;LD2/c;ZLjava/util/Map;LD0/J;IZIILI0/k;LA/G;LD2/c;LJ/p;II)V

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_16
    move-object/from16 v10, v30

    :goto_17
    invoke-virtual/range {p10 .. p10}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_21

    new-instance v14, Ly/m;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, Ly/m;-><init>(LD0/g;LV/q;LD0/J;LD2/c;IZIILjava/util/Map;LA/G;I)V

    iput-object v14, v12, LJ/s0;->d:LD2/e;

    :cond_21
    return-void

    :cond_22
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public static final b(Ljava/lang/String;LV/q;LD0/J;LD2/c;IZIILA/G;LJ/p;II)V
    .locals 27

    move-object/from16 v9, p0

    move/from16 v8, p6

    move-object/from16 v7, p9

    move/from16 v6, p10

    move/from16 v5, p11

    const v0, -0x46bd8e2e

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v7, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v6

    goto :goto_1

    :cond_1
    move v0, v6

    :goto_1
    and-int/lit8 v1, v6, 0x30

    move-object/from16 v4, p1

    if-nez v1, :cond_3

    invoke-virtual {v7, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v6, 0x180

    move-object/from16 v3, p2

    if-nez v1, :cond_5

    invoke-virtual {v7, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, v5, 0x8

    if-eqz v1, :cond_7

    or-int/lit16 v0, v0, 0xc00

    :cond_6
    move-object/from16 v2, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v2, v6, 0xc00

    if-nez v2, :cond_6

    move-object/from16 v2, p3

    invoke-virtual {v7, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x800

    goto :goto_4

    :cond_8
    const/16 v10, 0x400

    :goto_4
    or-int/2addr v0, v10

    :goto_5
    and-int/lit8 v10, v5, 0x10

    if-eqz v10, :cond_a

    or-int/lit16 v0, v0, 0x6000

    :cond_9
    move/from16 v11, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v11, v6, 0x6000

    if-nez v11, :cond_9

    move/from16 v11, p4

    invoke-virtual {v7, v11}, LJ/p;->e(I)Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0x4000

    goto :goto_6

    :cond_b
    const/16 v12, 0x2000

    :goto_6
    or-int/2addr v0, v12

    :goto_7
    and-int/lit8 v12, v5, 0x20

    const/high16 v13, 0x30000

    if-eqz v12, :cond_d

    or-int/2addr v0, v13

    :cond_c
    move/from16 v13, p5

    goto :goto_9

    :cond_d
    and-int/2addr v13, v6

    if-nez v13, :cond_c

    move/from16 v13, p5

    invoke-virtual {v7, v13}, LJ/p;->h(Z)Z

    move-result v14

    if-eqz v14, :cond_e

    const/high16 v14, 0x20000

    goto :goto_8

    :cond_e
    const/high16 v14, 0x10000

    :goto_8
    or-int/2addr v0, v14

    :goto_9
    const/high16 v14, 0x180000

    and-int/2addr v14, v6

    if-nez v14, :cond_10

    invoke-virtual {v7, v8}, LJ/p;->e(I)Z

    move-result v14

    if-eqz v14, :cond_f

    const/high16 v14, 0x100000

    goto :goto_a

    :cond_f
    const/high16 v14, 0x80000

    :goto_a
    or-int/2addr v0, v14

    :cond_10
    and-int/lit16 v14, v5, 0x80

    const/high16 v15, 0xc00000

    if-eqz v14, :cond_12

    or-int/2addr v0, v15

    :cond_11
    move/from16 v15, p7

    goto :goto_c

    :cond_12
    and-int/2addr v15, v6

    if-nez v15, :cond_11

    move/from16 v15, p7

    invoke-virtual {v7, v15}, LJ/p;->e(I)Z

    move-result v16

    if-eqz v16, :cond_13

    const/high16 v16, 0x800000

    goto :goto_b

    :cond_13
    const/high16 v16, 0x400000

    :goto_b
    or-int v0, v0, v16

    :goto_c
    const/high16 v16, 0x6000000

    or-int v0, v0, v16

    const v16, 0x2492493

    and-int v0, v0, v16

    const v2, 0x2492492

    if-ne v0, v2, :cond_15

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_14

    goto :goto_d

    :cond_14
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    move-object/from16 v4, p3

    move-object/from16 v23, p8

    move-object v12, v7

    move v5, v11

    move v6, v13

    move v8, v15

    goto/16 :goto_14

    :cond_15
    :goto_d
    const/16 v23, 0x0

    if-eqz v1, :cond_16

    move-object/from16 v24, v23

    goto :goto_e

    :cond_16
    move-object/from16 v24, p3

    :goto_e
    const/4 v2, 0x1

    if-eqz v10, :cond_17

    move/from16 v25, v2

    goto :goto_f

    :cond_17
    move/from16 v25, v11

    :goto_f
    if-eqz v12, :cond_18

    move/from16 v26, v2

    goto :goto_10

    :cond_18
    move/from16 v26, v13

    :goto_10
    if-eqz v14, :cond_19

    move v1, v2

    goto :goto_11

    :cond_19
    move v1, v15

    :goto_11
    invoke-static {v1, v8}, Ly/X;->w(II)V

    sget-object v0, LC/N;->a:LJ/z;

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1f

    const v0, -0x5eb16ea6

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    const/4 v0, 0x0

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    if-eqz v24, :cond_1a

    const v10, -0x5eaf9054

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v15, 0x1ffff

    move-object/from16 v10, p1

    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object v10

    new-instance v11, LD0/g;

    const/4 v12, 0x0

    const/4 v13, 0x6

    invoke-direct {v11, v9, v12, v13}, LD0/g;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    sget-object v12, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v7, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v18, v12

    check-cast v18, LI0/k;

    const/16 v22, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v12, p2

    move-object/from16 v13, v24

    move/from16 v14, v25

    move/from16 v15, v26

    move/from16 v16, p6

    move/from16 v17, v1

    move-object/from16 v21, v23

    invoke-static/range {v10 .. v22}, Ly/X;->v(LV/q;LD0/g;LD0/J;LD2/c;IZIILI0/k;Ljava/util/List;LD2/c;LA/G;LD2/c;)LV/q;

    move-result-object v10

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    move v15, v1

    move v14, v2

    move-object v12, v7

    goto :goto_12

    :cond_1a
    const v10, -0x5ea4eadf

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v15, 0x1ffff

    move-object/from16 v10, p1

    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object v10

    new-instance v11, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;

    sget-object v12, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v7, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LI0/k;

    move v13, v0

    move-object v0, v11

    move v15, v1

    move-object/from16 v1, p0

    move v14, v2

    move-object/from16 v2, p2

    move-object v3, v12

    move/from16 v4, v25

    move/from16 v5, v26

    move/from16 v6, p6

    move-object v12, v7

    move v7, v15

    move-object/from16 v8, v23

    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;-><init>(Ljava/lang/String;LD0/J;LI0/k;IZIILA/G;)V

    invoke-interface {v10, v11}, LV/q;->c(LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    :goto_12
    sget-object v0, Ly/g;->c:Ly/g;

    iget v1, v12, LJ/p;->P:I

    invoke-static {v12, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v3

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v5, v12, LJ/p;->O:Z

    if-eqz v5, :cond_1b

    invoke-virtual {v12, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_1b
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_13
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v12, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v12, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v12, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v12, LJ/p;->O:Z

    if-nez v2, :cond_1c

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    :cond_1c
    invoke-static {v1, v12, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-virtual {v12, v14}, LJ/p;->q(Z)V

    move v8, v15

    move-object/from16 v4, v24

    move/from16 v5, v25

    move/from16 v6, v26

    :goto_14
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_1e

    new-instance v13, Ly/l;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v7, p6

    move-object/from16 v9, v23

    move/from16 v10, p10

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, Ly/l;-><init>(Ljava/lang/String;LV/q;LD0/J;LD2/c;IZIILA/G;II)V

    iput-object v13, v12, LJ/s0;->d:LD2/e;

    :cond_1e
    return-void

    :cond_1f
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public static final c(LC/X;LR/a;LJ/p;I)V
    .locals 11

    const v0, -0x7658948d

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_4

    :cond_5
    :goto_3
    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v1, v2, :cond_6

    new-instance v1, Lq/n;

    invoke-direct {v1}, Lq/n;-><init>()V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    move-object v3, v1

    check-cast v3, Lq/n;

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_7

    new-instance v1, Lp/K;

    const/16 v2, 0xe

    invoke-direct {v1, v2, v3}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    move-object v4, v1

    check-cast v4, LD2/a;

    new-instance v5, LA/w;

    const/4 v1, 0x2

    invoke-direct {v5, p0, v3, v1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0}, LC/X;->h()Z

    move-result v7

    shl-int/lit8 v0, v0, 0xc

    const/high16 v1, 0x70000

    and-int/2addr v0, v1

    or-int/lit8 v10, v0, 0x36

    const/4 v6, 0x0

    move-object v8, p1

    move-object v9, p2

    invoke-static/range {v3 .. v10}, Ld1/S;->b(Lq/n;LD2/a;LA/w;LV/q;ZLR/a;LJ/p;I)V

    :goto_4
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, LC/Q;

    const/16 v1, 0xc

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final d(LJ0/w;LD2/c;LV/q;LD0/J;LC/r;LD2/c;Ls/i;Lc0/p;ZIILJ0/m;Ly/Z;ZZLD2/f;LJ/p;II)V
    .locals 87

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move-object/from16 v12, p3

    move-object/from16 v11, p4

    move-object/from16 v10, p6

    move-object/from16 v9, p7

    move/from16 v8, p8

    move/from16 v7, p9

    move-object/from16 v6, p11

    move-object/from16 v5, p12

    move/from16 v4, p13

    move/from16 v3, p14

    move-object/from16 v2, p16

    move/from16 v1, p17

    move/from16 v0, p18

    const v3, -0x3924b996

    invoke-virtual {v2, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v1, 0x6

    const/16 v17, 0x2

    if-nez v3, :cond_1

    invoke-virtual {v2, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move/from16 v3, v17

    :goto_0
    or-int/2addr v3, v1

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    and-int/lit8 v18, v1, 0x30

    if-nez v18, :cond_3

    invoke-virtual {v2, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_2

    const/16 v18, 0x20

    goto :goto_2

    :cond_2
    const/16 v18, 0x10

    :goto_2
    or-int v3, v3, v18

    :cond_3
    const/16 v4, 0x180

    and-int/lit16 v14, v1, 0x180

    const/16 v18, 0x100

    if-nez v14, :cond_5

    invoke-virtual {v2, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_4

    move/from16 v14, v18

    goto :goto_3

    :cond_4
    const/16 v14, 0x80

    :goto_3
    or-int/2addr v3, v14

    :cond_5
    and-int/lit16 v14, v1, 0xc00

    const/16 v20, 0x400

    if-nez v14, :cond_7

    invoke-virtual {v2, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_6

    const/16 v14, 0x800

    goto :goto_4

    :cond_6
    move/from16 v14, v20

    :goto_4
    or-int/2addr v3, v14

    :cond_7
    and-int/lit16 v14, v1, 0x6000

    const/16 v25, 0x2000

    if-nez v14, :cond_9

    invoke-virtual {v2, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_8

    const/16 v14, 0x4000

    goto :goto_5

    :cond_8
    move/from16 v14, v25

    :goto_5
    or-int/2addr v3, v14

    :cond_9
    const/high16 v14, 0x30000

    and-int v27, v1, v14

    const/high16 v28, 0x10000

    const/high16 v29, 0x20000

    move-object/from16 v4, p5

    if-nez v27, :cond_b

    invoke-virtual {v2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_a

    move/from16 v30, v29

    goto :goto_6

    :cond_a
    move/from16 v30, v28

    :goto_6
    or-int v3, v3, v30

    :cond_b
    const/high16 v30, 0x180000

    and-int v30, v1, v30

    if-nez v30, :cond_d

    invoke-virtual {v2, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_c

    const/high16 v30, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v30, 0x80000

    :goto_7
    or-int v3, v3, v30

    :cond_d
    const/high16 v30, 0xc00000

    and-int v30, v1, v30

    if-nez v30, :cond_f

    invoke-virtual {v2, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_e

    const/high16 v30, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v30, 0x400000

    :goto_8
    or-int v3, v3, v30

    :cond_f
    const/high16 v30, 0x6000000

    and-int v30, v1, v30

    if-nez v30, :cond_11

    invoke-virtual {v2, v8}, LJ/p;->h(Z)Z

    move-result v30

    if-eqz v30, :cond_10

    const/high16 v30, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v30, 0x2000000

    :goto_9
    or-int v3, v3, v30

    :cond_11
    const/high16 v30, 0x30000000

    and-int v30, v1, v30

    if-nez v30, :cond_13

    invoke-virtual {v2, v7}, LJ/p;->e(I)Z

    move-result v30

    if-eqz v30, :cond_12

    const/high16 v30, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v30, 0x10000000

    :goto_a
    or-int v3, v3, v30

    :cond_13
    and-int/lit8 v30, v0, 0x6

    move/from16 v4, p10

    if-nez v30, :cond_15

    invoke-virtual {v2, v4}, LJ/p;->e(I)Z

    move-result v30

    if-eqz v30, :cond_14

    const/16 v17, 0x4

    :cond_14
    or-int v17, v0, v17

    goto :goto_b

    :cond_15
    move/from16 v17, v0

    :goto_b
    and-int/lit8 v30, v0, 0x30

    if-nez v30, :cond_17

    invoke-virtual {v2, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_16

    const/16 v30, 0x20

    goto :goto_c

    :cond_16
    const/16 v30, 0x10

    :goto_c
    or-int v17, v17, v30

    :cond_17
    const/16 v14, 0x180

    and-int/lit16 v4, v0, 0x180

    if-nez v4, :cond_19

    invoke-virtual {v2, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_18

    move/from16 v4, v18

    goto :goto_d

    :cond_18
    const/16 v4, 0x80

    :goto_d
    or-int v17, v17, v4

    :cond_19
    and-int/lit16 v4, v0, 0xc00

    if-nez v4, :cond_1b

    move/from16 v4, p13

    const/4 v14, 0x4

    invoke-virtual {v2, v4}, LJ/p;->h(Z)Z

    move-result v18

    if-eqz v18, :cond_1a

    const/16 v20, 0x800

    :cond_1a
    or-int v17, v17, v20

    goto :goto_e

    :cond_1b
    move/from16 v4, p13

    :goto_e
    and-int/lit16 v14, v0, 0x6000

    if-nez v14, :cond_1d

    move/from16 v14, p14

    const/16 v4, 0x10

    invoke-virtual {v2, v14}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_1c

    const/16 v25, 0x4000

    :cond_1c
    or-int v17, v17, v25

    :goto_f
    const/high16 v16, 0x30000

    goto :goto_10

    :cond_1d
    move/from16 v14, p14

    const/16 v4, 0x10

    goto :goto_f

    :goto_10
    and-int v16, v0, v16

    move-object/from16 v4, p15

    if-nez v16, :cond_1f

    invoke-virtual {v2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_1e

    move/from16 v28, v29

    :cond_1e
    or-int v17, v17, v28

    :cond_1f
    move/from16 v4, v17

    const v17, 0x12492493

    and-int v0, v3, v17

    const v5, 0x12492492

    if-ne v0, v5, :cond_21

    const v0, 0x12493

    and-int/2addr v0, v4

    const v5, 0x12492

    if-ne v0, v5, :cond_21

    invoke-virtual/range {p16 .. p16}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_20

    goto :goto_11

    :cond_20
    invoke-virtual/range {p16 .. p16}, LJ/p;->Q()V

    move-object v1, v2

    goto/16 :goto_4f

    :cond_21
    :goto_11
    invoke-virtual/range {p16 .. p16}, LJ/p;->S()V

    const/4 v0, 0x1

    and-int/lit8 v5, v1, 0x1

    if-eqz v5, :cond_23

    invoke-virtual/range {p16 .. p16}, LJ/p;->A()Z

    move-result v0

    if-eqz v0, :cond_22

    goto :goto_12

    :cond_22
    invoke-virtual/range {p16 .. p16}, LJ/p;->Q()V

    :cond_23
    :goto_12
    invoke-virtual/range {p16 .. p16}, LJ/p;->r()V

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v0, v5, :cond_24

    new-instance v0, La0/p;

    invoke-direct {v0}, La0/p;-><init>()V

    invoke-virtual {v2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v0, La0/p;

    move-object/from16 v22, v0

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_25

    sget-object v0, LA/F;->a:LA/E;

    new-instance v0, LA/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    check-cast v0, LA/h;

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_26

    new-instance v1, LJ0/x;

    invoke-direct {v1, v0}, LJ0/x;-><init>(LJ0/r;)V

    invoke-virtual {v2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    check-cast v1, LJ0/x;

    move-object/from16 v25, v0

    sget-object v0, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP0/b;

    move-object/from16 v28, v0

    sget-object v0, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI0/k;

    move-object/from16 v29, v0

    sget-object v0, LC/i0;->a:LJ/z;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LC/h0;

    move/from16 v32, v4

    move-object/from16 v33, v5

    iget-wide v4, v0, LC/h0;->b:J

    sget-object v0, Lv0/f0;->g:LJ/Y0;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La0/h;

    move-object/from16 v34, v0

    sget-object v0, Lv0/f0;->r:LJ/Y0;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/T0;

    move-object/from16 v35, v0

    sget-object v0, Lv0/f0;->n:LJ/Y0;

    invoke-virtual {v2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/I0;

    move-object/from16 v36, v1

    const/4 v1, 0x1

    if-ne v7, v1, :cond_27

    if-nez v8, :cond_27

    iget-boolean v1, v6, LJ0/m;->a:Z

    if-eqz v1, :cond_27

    sget-object v1, Lr/T;->e:Lr/T;

    goto :goto_13

    :cond_27
    sget-object v1, Lr/T;->d:Lr/T;

    :goto_13
    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v17

    sget-object v18, Ly/B0;->f:LA/A;

    invoke-virtual {v2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    move-wide/from16 v37, v4

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v5, v33

    if-nez v19, :cond_28

    if-ne v4, v5, :cond_29

    :cond_28
    new-instance v4, Lp/K;

    const/16 v6, 0x10

    invoke-direct {v4, v6, v1}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_29
    move-object v1, v4

    check-cast v1, LD2/a;

    const/16 v20, 0x0

    const/16 v21, 0x4

    move-object/from16 v16, v17

    move-object/from16 v17, v18

    move-object/from16 v18, v1

    move-object/from16 v19, p16

    invoke-static/range {v16 .. v21}, Lp3/l;->Z([Ljava/lang/Object;LA/A;LD2/a;LJ/p;II)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Ly/B0;

    and-int/lit8 v4, v3, 0xe

    const/4 v1, 0x4

    if-ne v4, v1, :cond_2a

    const/4 v1, 0x1

    goto :goto_14

    :cond_2a
    const/4 v1, 0x0

    :goto_14
    const v16, 0xe000

    and-int v3, v3, v16

    move/from16 v17, v4

    const/16 v4, 0x4000

    if-ne v3, v4, :cond_2b

    const/4 v3, 0x1

    goto :goto_15

    :cond_2b
    const/4 v3, 0x0

    :goto_15
    or-int/2addr v1, v3

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v18, v6

    iget-object v6, v15, LJ0/w;->c:LD0/I;

    iget-object v4, v15, LJ0/w;->a:LD0/g;

    if-nez v1, :cond_2d

    if-ne v3, v5, :cond_2c

    goto :goto_16

    :cond_2c
    const/16 v19, 0x20

    goto :goto_18

    :cond_2d
    :goto_16
    invoke-static {v11, v4}, Ly/X;->o(LC/r;LD0/g;)LJ0/D;

    move-result-object v1

    if-eqz v6, :cond_2e

    iget-object v3, v1, LJ0/D;->b:Ly/J0;

    sget v19, LD0/I;->c:I

    iget-wide v7, v6, LD0/I;->a:J

    const/16 v19, 0x20

    shr-long v9, v7, v19

    long-to-int v9, v9

    invoke-virtual {v3, v9}, Ly/J0;->a(I)I

    const-wide v20, 0xffffffffL

    and-long v7, v7, v20

    long-to-int v7, v7

    invoke-virtual {v3, v7}, Ly/J0;->a(I)I

    invoke-static {v9, v7}, Ljava/lang/Math;->min(II)I

    move-result v8

    invoke-static {v9, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    new-instance v9, LD0/d;

    iget-object v1, v1, LJ0/D;->a:LD0/g;

    invoke-direct {v9, v1}, LD0/d;-><init>(LD0/g;)V

    new-instance v1, LD0/B;

    move-object/from16 v39, v1

    sget-object v56, LO0/h;->c:LO0/h;

    const/16 v53, 0x0

    const v58, 0xefff

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v49, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v54, 0x0

    const/16 v57, 0x0

    invoke-direct/range {v39 .. v58}, LD0/B;-><init>(JJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;I)V

    invoke-virtual {v9, v1, v8, v7}, LD0/d;->a(LD0/B;II)V

    invoke-virtual {v9}, LD0/d;->c()LD0/g;

    move-result-object v1

    new-instance v7, LJ0/D;

    invoke-direct {v7, v1, v3}, LJ0/D;-><init>(LD0/g;Ly/J0;)V

    move-object v3, v7

    goto :goto_17

    :cond_2e
    const/16 v19, 0x20

    move-object v3, v1

    :goto_17
    invoke-virtual {v2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_18
    move-object v10, v3

    check-cast v10, LJ0/D;

    iget-object v9, v10, LJ0/D;->a:LD0/g;

    invoke-virtual/range {p16 .. p16}, LJ/p;->z()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_7e

    iget v1, v8, LJ/s0;->a:I

    const/4 v3, 0x1

    or-int/2addr v1, v3

    iput v1, v8, LJ/s0;->a:I

    invoke-virtual {v2, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v20, v6

    sget-object v6, Lr2/t;->d:Lr2/t;

    if-nez v1, :cond_30

    if-ne v7, v5, :cond_2f

    goto :goto_19

    :cond_2f
    move-object/from16 v11, p7

    move-object/from16 v68, v4

    move-object/from16 v69, v5

    move-object v13, v9

    move/from16 v67, v17

    move-object/from16 v70, v18

    move-object/from16 v71, v20

    move-object/from16 v59, v22

    move-object/from16 v60, v25

    move/from16 v66, v32

    move-object/from16 v61, v34

    move-object/from16 v62, v35

    move-object/from16 v64, v36

    move-wide/from16 v14, v37

    move-object v9, v2

    move-object/from16 v18, v6

    goto/16 :goto_1a

    :cond_30
    :goto_19
    new-instance v7, Ly/b0;

    new-instance v1, Ly/l0;

    const/16 v21, 0x1

    const/16 v23, 0x1

    const v24, 0x7fffffff

    move-object/from16 v63, v0

    move-object/from16 v59, v22

    move-object/from16 v60, v25

    move-object/from16 v61, v34

    move-object/from16 v62, v35

    move-object v0, v1

    move-object/from16 v65, v1

    move-object/from16 v64, v36

    move-object v1, v9

    move-object/from16 v2, p3

    move v14, v3

    move/from16 v3, v24

    move-object/from16 v68, v4

    move/from16 v67, v17

    move/from16 v66, v32

    move-wide/from16 v14, v37

    move/from16 v4, v21

    move-object/from16 v69, v5

    move/from16 v5, p8

    move-object/from16 v70, v18

    move-object/from16 v71, v20

    move-object/from16 v18, v6

    move/from16 v6, v23

    move-object/from16 v72, v7

    move-object/from16 v7, v28

    move-object/from16 v73, v8

    move-object/from16 v8, v29

    move-object/from16 v11, p7

    move-object v13, v9

    move-object/from16 v9, v18

    invoke-direct/range {v0 .. v9}, Ly/l0;-><init>(LD0/g;LD0/J;IIZILP0/b;LI0/k;Ljava/util/List;)V

    move-object/from16 v0, v63

    move-object/from16 v3, v65

    move-object/from16 v2, v72

    move-object/from16 v1, v73

    invoke-direct {v2, v3, v1, v0}, Ly/b0;-><init>(Ly/l0;LJ/s0;Lv0/I0;)V

    move-object/from16 v9, p16

    invoke-virtual {v9, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v7, v2

    :goto_1a
    move-object v8, v7

    check-cast v8, Ly/b0;

    move-object/from16 v7, p1

    iput-object v7, v8, Ly/b0;->s:LD2/c;

    iput-wide v14, v8, Ly/b0;->w:J

    iget-object v0, v8, Ly/b0;->r:Ly/Y;

    move-object/from16 v15, p12

    iput-object v15, v0, Ly/Y;->b:Ly/Z;

    move-object/from16 v14, v61

    iput-object v14, v0, Ly/Y;->c:La0/h;

    move-object/from16 v6, v68

    iput-object v6, v8, Ly/b0;->j:LD0/g;

    iget-object v0, v8, Ly/b0;->a:Ly/l0;

    iget-object v1, v0, Ly/l0;->a:LD0/g;

    invoke-static {v1, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v5, 0x1

    const v3, 0x7fffffff

    const/4 v4, 0x1

    if-eqz v1, :cond_35

    iget-object v1, v0, Ly/l0;->b:LD0/J;

    invoke-static {v1, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_35

    iget-boolean v1, v0, Ly/l0;->e:Z

    move/from16 v2, p8

    if-ne v1, v2, :cond_34

    iget v1, v0, Ly/l0;->f:I

    invoke-static {v1, v5}, LG2/a;->r(II)Z

    move-result v1

    if-eqz v1, :cond_34

    iget v1, v0, Ly/l0;->c:I

    if-ne v1, v3, :cond_34

    iget v1, v0, Ly/l0;->d:I

    if-ne v1, v4, :cond_34

    iget-object v1, v0, Ly/l0;->g:LP0/b;

    move-object/from16 v68, v6

    move-object/from16 v6, v28

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_33

    iget-object v1, v0, Ly/l0;->i:Ljava/util/List;

    move-object/from16 v28, v6

    move-object/from16 v6, v18

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_32

    iget-object v1, v0, Ly/l0;->h:LI0/k;

    move-object/from16 v18, v6

    move-object/from16 v6, v29

    if-eq v1, v6, :cond_31

    goto :goto_1d

    :cond_31
    move-object v13, v8

    move-object v15, v9

    move-object/from16 v20, v28

    move-object/from16 v74, v68

    goto :goto_1e

    :cond_32
    move-object/from16 v18, v6

    :goto_1b
    move-object/from16 v6, v29

    goto :goto_1d

    :cond_33
    move-object/from16 v28, v6

    goto :goto_1b

    :cond_34
    :goto_1c
    move-object/from16 v68, v6

    goto :goto_1b

    :cond_35
    move/from16 v2, p8

    goto :goto_1c

    :goto_1d
    new-instance v19, Ly/l0;

    move-object/from16 v0, v19

    move-object v1, v13

    move-object/from16 v2, p3

    move v13, v5

    move/from16 v5, p8

    move-object/from16 v21, v18

    move-object/from16 v20, v28

    move-object/from16 v74, v68

    move-object/from16 v18, v6

    move v6, v13

    move-object/from16 v7, v20

    move-object v13, v8

    move-object/from16 v8, v18

    move-object v15, v9

    move-object/from16 v9, v21

    invoke-direct/range {v0 .. v9}, Ly/l0;-><init>(LD0/g;LD0/J;IIZILP0/b;LI0/k;Ljava/util/List;)V

    :goto_1e
    iget-object v1, v13, Ly/b0;->a:Ly/l0;

    if-eq v1, v0, :cond_36

    const/4 v1, 0x1

    iput-boolean v1, v13, Ly/b0;->p:Z

    :cond_36
    iput-object v0, v13, Ly/b0;->a:Ly/l0;

    iget-object v0, v13, Ly/b0;->e:LJ0/C;

    iget-object v1, v13, Ly/b0;->d:LA/A;

    iget-object v2, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v2, LJ0/j;

    invoke-virtual {v2}, LJ0/j;->c()LD0/I;

    move-result-object v2

    move-object/from16 v3, v71

    invoke-static {v3, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iget-object v4, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v4, LJ0/w;

    iget-object v4, v4, LJ0/w;->a:LD0/g;

    move-object/from16 v5, v74

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v9, p0

    iget-wide v6, v9, LJ0/w;->b:J

    if-nez v4, :cond_37

    new-instance v4, LJ0/j;

    invoke-direct {v4, v5, v6, v7}, LJ0/j;-><init>(LD0/g;J)V

    iput-object v4, v1, LA/A;->f:Ljava/lang/Object;

    const/4 v4, 0x1

    :goto_1f
    const/4 v5, 0x0

    goto :goto_20

    :cond_37
    iget-object v4, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v4, LJ0/w;

    iget-wide v4, v4, LJ0/w;->b:J

    invoke-static {v4, v5, v6, v7}, LD0/I;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_38

    iget-object v4, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v4, LJ0/j;

    invoke-static {v6, v7}, LD0/I;->e(J)I

    move-result v5

    invoke-static {v6, v7}, LD0/I;->d(J)I

    move-result v6

    invoke-virtual {v4, v5, v6}, LJ0/j;->f(II)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    goto :goto_20

    :cond_38
    const/4 v4, 0x0

    goto :goto_1f

    :goto_20
    const/4 v6, -0x1

    if-nez v3, :cond_39

    iget-object v3, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v3, LJ0/j;

    iput v6, v3, LJ0/j;->d:I

    iput v6, v3, LJ0/j;->e:I

    goto :goto_21

    :cond_39
    iget-wide v7, v3, LD0/I;->a:J

    invoke-static {v7, v8}, LD0/I;->b(J)Z

    move-result v3

    if-nez v3, :cond_3a

    iget-object v3, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v3, LJ0/j;

    invoke-static {v7, v8}, LD0/I;->e(J)I

    move-result v6

    invoke-static {v7, v8}, LD0/I;->d(J)I

    move-result v7

    invoke-virtual {v3, v6, v7}, LJ0/j;->e(II)V

    :cond_3a
    :goto_21
    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    if-nez v4, :cond_3c

    if-nez v5, :cond_3b

    if-nez v2, :cond_3b

    goto :goto_22

    :cond_3b
    move-object v2, v9

    goto :goto_23

    :cond_3c
    :goto_22
    iget-object v2, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v2, LJ0/j;

    const/4 v3, -0x1

    iput v3, v2, LJ0/j;->d:I

    iput v3, v2, LJ0/j;->e:I

    const/4 v2, 0x3

    invoke-static {v9, v8, v6, v7, v2}, LJ0/w;->a(LJ0/w;LD0/g;JI)LJ0/w;

    move-result-object v2

    :goto_23
    iget-object v3, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LJ0/w;

    iput-object v2, v1, LA/A;->e:Ljava/lang/Object;

    if-eqz v0, :cond_3d

    invoke-virtual {v0, v3, v2}, LJ0/C;->a(LJ0/w;LJ0/w;)V

    :cond_3d
    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v5, v69

    if-ne v0, v5, :cond_3e

    new-instance v0, Ly/I0;

    invoke-direct {v0}, Ly/I0;-><init>()V

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3e
    move-object v4, v0

    check-cast v4, Ly/I0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-boolean v2, v4, Ly/I0;->f:Z

    if-nez v2, :cond_40

    iget-object v2, v4, Ly/I0;->e:Ljava/lang/Long;

    if-eqz v2, :cond_3f

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    :cond_3f
    const/16 v2, 0x1388

    int-to-long v2, v2

    add-long/2addr v6, v2

    cmp-long v2, v0, v6

    if-lez v2, :cond_41

    :cond_40
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v4, Ly/I0;->e:Ljava/lang/Long;

    invoke-virtual {v4, v9}, Ly/I0;->a(LJ0/w;)V

    :cond_41
    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_42

    new-instance v0, LC/X;

    invoke-direct {v0, v4}, LC/X;-><init>(Ly/I0;)V

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_42
    move-object v7, v0

    check-cast v7, LC/X;

    iget-object v6, v10, LJ0/D;->b:Ly/J0;

    iput-object v6, v7, LC/X;->b:Ly/J0;

    iget-object v0, v13, Ly/b0;->t:Ly/A;

    iput-object v0, v7, LC/X;->c:LE2/m;

    iput-object v13, v7, LC/X;->d:Ly/b0;

    iget-object v0, v7, LC/X;->e:LJ/j0;

    invoke-virtual {v0, v9}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lv0/f0;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/c0;

    iput-object v0, v7, LC/X;->f:Lv0/c0;

    sget-object v0, Lv0/f0;->o:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/K0;

    iput-object v0, v7, LC/X;->g:Lv0/K0;

    sget-object v0, Lv0/f0;->j:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk0/a;

    iput-object v0, v7, LC/X;->h:Lk0/a;

    move-object/from16 v3, v59

    iput-object v3, v7, LC/X;->i:La0/p;

    const/4 v0, 0x1

    xor-int/lit8 v18, p14, 0x1

    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, v7, LC/X;->j:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-static/range {p13 .. p13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, v7, LC/X;->k:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_43

    invoke-static/range {p16 .. p16}, LJ/d;->B(LJ/p;)LV2/c;

    move-result-object v0

    new-instance v1, LJ/y;

    invoke-direct {v1, v0}, LJ/y;-><init>(LV2/c;)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v0, v1

    :cond_43
    check-cast v0, LJ/y;

    iget-object v2, v0, LJ/y;->d:LV2/c;

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_44

    new-instance v0, Lw/c;

    invoke-direct {v0}, Lw/c;-><init>()V

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_44
    move-object v1, v0

    check-cast v1, Lw/c;

    sget-object v0, LV/n;->a:LV/n;

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    move-object/from16 v61, v14

    move/from16 v12, v66

    and-int/lit16 v14, v12, 0x1c00

    const/16 v11, 0x800

    if-ne v14, v11, :cond_45

    const/16 v21, 0x1

    goto :goto_24

    :cond_45
    const/16 v21, 0x0

    :goto_24
    or-int v19, v19, v21

    and-int v11, v12, v16

    move/from16 v16, v14

    const/16 v14, 0x4000

    if-ne v11, v14, :cond_46

    const/16 v21, 0x1

    goto :goto_25

    :cond_46
    const/16 v21, 0x0

    :goto_25
    or-int v19, v19, v21

    move-object/from16 v14, v64

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v21

    or-int v19, v19, v21

    move/from16 v22, v11

    move/from16 v11, v67

    const/4 v8, 0x4

    if-ne v11, v8, :cond_47

    const/4 v8, 0x1

    goto :goto_26

    :cond_47
    const/4 v8, 0x0

    :goto_26
    or-int v8, v19, v8

    and-int/lit8 v19, v12, 0x70

    move/from16 v67, v11

    xor-int/lit8 v11, v19, 0x30

    move-object/from16 v19, v10

    const/16 v10, 0x20

    if-le v11, v10, :cond_49

    move-object/from16 v10, p11

    invoke-virtual {v15, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v23

    if-nez v23, :cond_48

    :goto_27
    move-object/from16 v23, v0

    goto :goto_28

    :cond_48
    move-object/from16 v23, v0

    const/16 v10, 0x20

    goto :goto_29

    :cond_49
    move-object/from16 v10, p11

    goto :goto_27

    :goto_28
    and-int/lit8 v0, v12, 0x30

    const/16 v10, 0x20

    if-ne v0, v10, :cond_4a

    :goto_29
    const/4 v0, 0x1

    goto :goto_2a

    :cond_4a
    const/4 v0, 0x0

    :goto_2a
    or-int/2addr v0, v8

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v0, v8

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v0, v8

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v0, v8

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v0, v8

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v0, :cond_4c

    if-ne v8, v5, :cond_4b

    goto :goto_2b

    :cond_4b
    move-object/from16 v26, v4

    move-object/from16 v75, v5

    move-object/from16 v27, v6

    move-object/from16 v28, v7

    move/from16 v25, v11

    move/from16 v66, v12

    move-object/from16 v21, v13

    move-object/from16 v64, v14

    move-object/from16 v76, v19

    move-object/from16 v12, v23

    move-object/from16 v13, p6

    move-object/from16 v23, v1

    move-object v11, v3

    goto :goto_2c

    :cond_4c
    :goto_2b
    new-instance v8, Ly/C;

    move/from16 v66, v12

    move-object/from16 v12, v23

    move-object v0, v8

    move-object/from16 v23, v1

    move-object v1, v13

    move-object/from16 v24, v2

    move/from16 v2, p13

    move/from16 v25, v11

    move-object v11, v3

    move/from16 v3, p14

    move-object/from16 v26, v4

    move-object v4, v14

    move-object/from16 v75, v5

    move-object/from16 v5, p0

    move-object/from16 v27, v6

    move-object/from16 v6, p11

    move-object/from16 v28, v7

    move-object/from16 v7, v27

    move-object/from16 v64, v14

    move-object v14, v8

    move-object/from16 v8, v28

    move-object/from16 v9, v24

    move-object/from16 v21, v13

    move-object/from16 v76, v19

    move-object/from16 v13, p6

    move-object/from16 v10, v23

    invoke-direct/range {v0 .. v10}, Ly/C;-><init>(Ly/b0;ZZLJ0/x;LJ0/w;LJ0/m;Ly/J0;LC/X;LQ2/w;Lw/c;)V

    invoke-virtual {v15, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v8, v14

    :goto_2c
    check-cast v8, LD2/c;

    invoke-static {v12, v11}, Landroidx/compose/ui/focus/a;->a(LV/q;La0/p;)LV/q;

    move-result-object v0

    invoke-static {v0, v8}, Landroidx/compose/ui/focus/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v0

    move/from16 v14, p13

    invoke-static {v0, v14, v13}, Landroidx/compose/foundation/c;->a(LV/q;ZLs/i;)LV/q;

    move-result-object v10

    if-eqz v14, :cond_4d

    if-nez p14, :cond_4d

    const/4 v3, 0x1

    goto :goto_2d

    :cond_4d
    const/4 v3, 0x0

    :goto_2d
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v15}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v9

    sget-object v7, Lq2/y;->a:Lq2/y;

    invoke-virtual {v15, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v8, v21

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v6, v64

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v5, v28

    invoke-virtual {v15, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v3, v25

    const/16 v4, 0x20

    move-object/from16 v2, p11

    if-le v3, v4, :cond_4e

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4f

    :cond_4e
    and-int/lit8 v1, v66, 0x30

    if-ne v1, v4, :cond_50

    :cond_4f
    const/4 v1, 0x1

    goto :goto_2e

    :cond_50
    const/4 v1, 0x0

    :goto_2e
    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_52

    move-object/from16 v0, v75

    if-ne v1, v0, :cond_51

    goto :goto_2f

    :cond_51
    move/from16 v25, v3

    move-object/from16 v77, v6

    move-object/from16 v24, v9

    move-object/from16 v21, v10

    move-object v10, v0

    move-object v9, v5

    goto :goto_30

    :cond_52
    move-object/from16 v0, v75

    :goto_2f
    new-instance v1, Ly/s;

    const/16 v19, 0x0

    move-object/from16 v21, v10

    move-object v10, v0

    move-object v0, v1

    move-object v13, v1

    move-object v1, v8

    move-object v2, v9

    move-object/from16 v24, v9

    move v9, v3

    move-object v3, v6

    move-object v4, v5

    move/from16 v25, v9

    move-object v9, v5

    move-object/from16 v5, p11

    move-object/from16 v77, v6

    move-object/from16 v6, v19

    invoke-direct/range {v0 .. v6}, Ly/s;-><init>(Ly/b0;LJ/c0;LJ0/x;LC/X;LJ0/m;Lu2/d;)V

    invoke-virtual {v15, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v13

    :goto_30
    check-cast v1, LD2/e;

    invoke-static {v1, v15, v7}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_53

    if-ne v1, v10, :cond_54

    :cond_53
    new-instance v1, Ly/A;

    const/4 v0, 0x1

    invoke-direct {v1, v8, v0}, Ly/A;-><init>(Ly/b0;I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_54
    check-cast v1, LD2/c;

    const v0, 0x845fed

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, LC/C;

    const/4 v7, 0x0

    invoke-direct {v2, v1, v7}, LC/C;-><init>(LD2/c;Lu2/d;)V

    invoke-static {v12, v0, v2}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v13

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v6, v22

    const/16 v1, 0x4000

    if-ne v6, v1, :cond_55

    const/4 v3, 0x1

    goto :goto_31

    :cond_55
    const/4 v3, 0x0

    :goto_31
    or-int/2addr v0, v3

    move/from16 v5, v16

    const/16 v1, 0x800

    if-ne v5, v1, :cond_56

    const/4 v3, 0x1

    goto :goto_32

    :cond_56
    const/4 v3, 0x0

    :goto_32
    or-int/2addr v0, v3

    move-object/from16 v4, v27

    invoke-virtual {v15, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_58

    if-ne v1, v10, :cond_57

    goto :goto_33

    :cond_57
    move-object/from16 v27, v4

    move/from16 v78, v6

    move-object/from16 v59, v11

    move v11, v5

    goto :goto_34

    :cond_58
    :goto_33
    new-instance v3, Ly/E;

    move-object v0, v3

    move-object v1, v8

    move-object v2, v11

    move-object v7, v3

    move/from16 v3, p14

    move-object/from16 v27, v4

    move/from16 v4, p13

    move-object/from16 v59, v11

    move v11, v5

    move-object v5, v9

    move/from16 v78, v6

    move-object/from16 v6, v27

    invoke-direct/range {v0 .. v6}, Ly/E;-><init>(Ly/b0;La0/p;ZZLC/X;Ly/J0;)V

    invoke-virtual {v15, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v7

    :goto_34
    check-cast v1, LD2/c;

    if-eqz v14, :cond_59

    new-instance v0, LC/H;

    move-object/from16 v7, p6

    invoke-direct {v0, v1, v7}, LC/H;-><init>(LD2/c;Ls/i;)V

    invoke-static {v13, v0}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v13

    goto :goto_35

    :cond_59
    move-object/from16 v7, p6

    :goto_35
    new-instance v0, LC/y;

    iget-object v1, v9, LC/X;->u:LA/G;

    iget-object v2, v9, LC/X;->t:LC/U;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, LC/y;-><init>(LA/G;Ly/m0;Lu2/d;)V

    new-instance v3, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;

    const/4 v4, 0x4

    invoke-direct {v3, v1, v2, v0, v4}, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;-><init>(Ljava/lang/Object;Ljava/lang/Object;LD2/e;I)V

    invoke-interface {v13, v3}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    sget-object v1, Ly/X;->b:Lo0/a;

    invoke-static {v0, v1}, Lo0/q;->h(LV/q;Lo0/a;)LV/q;

    move-result-object v13

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v6, v67

    if-ne v6, v4, :cond_5a

    const/4 v3, 0x1

    goto :goto_36

    :cond_5a
    const/4 v3, 0x0

    :goto_36
    or-int/2addr v0, v3

    move-object/from16 v5, v27

    invoke-virtual {v15, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_5c

    if-ne v1, v10, :cond_5b

    goto :goto_37

    :cond_5b
    move-object/from16 v4, p0

    goto :goto_38

    :cond_5c
    :goto_37
    new-instance v1, LS/h;

    const/16 v0, 0xb

    move-object/from16 v4, p0

    invoke-direct {v1, v8, v4, v5, v0}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_38
    check-cast v1, LD2/c;

    invoke-static {v12, v1}, Landroidx/compose/ui/draw/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v16

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x800

    if-ne v11, v1, :cond_5d

    const/4 v3, 0x1

    goto :goto_39

    :cond_5d
    const/4 v3, 0x0

    :goto_39
    or-int/2addr v0, v3

    move-object/from16 v3, v62

    invoke-virtual {v15, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v1, 0x4

    if-ne v6, v1, :cond_5e

    const/4 v1, 0x1

    goto :goto_3a

    :cond_5e
    const/4 v1, 0x0

    :goto_3a
    or-int/2addr v0, v1

    invoke-virtual {v15, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_60

    if-ne v1, v10, :cond_5f

    goto :goto_3b

    :cond_5f
    move-object/from16 v19, v3

    move-object/from16 v27, v5

    move-object/from16 v22, v13

    move v13, v6

    goto :goto_3c

    :cond_60
    :goto_3b
    new-instance v2, Ly/D;

    move-object v0, v2

    move-object v1, v8

    move-object v7, v2

    move/from16 v2, p13

    move-object/from16 v19, v3

    move-object/from16 v22, v13

    move-object v13, v4

    move-object v4, v9

    move-object/from16 v27, v5

    move-object/from16 v5, p0

    move v13, v6

    move-object/from16 v6, v27

    invoke-direct/range {v0 .. v6}, Ly/D;-><init>(Ly/b0;ZLv0/T0;LC/X;LJ0/w;Ly/J0;)V

    invoke-virtual {v15, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v7

    :goto_3c
    check-cast v1, LD2/c;

    invoke-static {v12, v1}, Landroidx/compose/ui/layout/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v28

    move-object/from16 v3, v76

    invoke-virtual {v15, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-ne v13, v1, :cond_61

    const/4 v1, 0x1

    goto :goto_3d

    :cond_61
    const/4 v1, 0x0

    :goto_3d
    or-int/2addr v0, v1

    const/16 v1, 0x800

    if-ne v11, v1, :cond_62

    const/4 v1, 0x1

    goto :goto_3e

    :cond_62
    const/4 v1, 0x0

    :goto_3e
    or-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->h(Z)Z

    move-result v2

    or-int/2addr v0, v2

    move/from16 v2, v78

    const/16 v1, 0x4000

    if-ne v2, v1, :cond_63

    const/4 v1, 0x1

    goto :goto_3f

    :cond_63
    const/4 v1, 0x0

    :goto_3f
    or-int/2addr v0, v1

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v11, v27

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v6, v25

    const/16 v7, 0x20

    move-object/from16 v5, p11

    if-le v6, v7, :cond_64

    invoke-virtual {v15, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_65

    :cond_64
    and-int/lit8 v1, v66, 0x30

    if-ne v1, v7, :cond_66

    :cond_65
    const/4 v1, 0x1

    goto :goto_40

    :cond_66
    const/4 v1, 0x0

    :goto_40
    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_68

    if-ne v1, v10, :cond_67

    goto :goto_41

    :cond_67
    move/from16 v80, v6

    move-object/from16 v79, v9

    move-object/from16 v69, v10

    move/from16 v67, v13

    move-object v10, v8

    goto :goto_42

    :cond_68
    :goto_41
    new-instance v4, Ly/G;

    move-object v0, v4

    move-object v1, v3

    move-object/from16 v2, p0

    move/from16 v3, p13

    move/from16 v67, v13

    move-object v13, v4

    move/from16 v4, p14

    move-object/from16 v5, p11

    move/from16 v25, v6

    move-object v6, v8

    move-object v7, v11

    move-object/from16 v69, v10

    move-object v10, v8

    move-object v8, v9

    move-object/from16 v79, v9

    move/from16 v80, v25

    move-object/from16 v9, v59

    invoke-direct/range {v0 .. v9}, Ly/G;-><init>(LJ0/D;LJ0/w;ZZLJ0/m;Ly/b0;Ly/J0;LC/X;La0/p;)V

    invoke-virtual {v15, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v13

    :goto_42
    check-cast v1, LD2/c;

    sget-object v0, LB0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v13, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    const/4 v0, 0x1

    invoke-direct {v13, v1, v0}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(LD2/c;Z)V

    if-eqz v14, :cond_6a

    if-nez p14, :cond_6a

    move-object/from16 v0, v19

    check-cast v0, Lv0/U0;

    invoke-virtual {v0}, Lv0/U0;->a()Z

    move-result v0

    if-eqz v0, :cond_6a

    iget-object v0, v10, Ly/b0;->x:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD0/I;

    iget-wide v0, v0, LD0/I;->a:J

    invoke-static {v0, v1}, LD0/I;->b(J)Z

    move-result v0

    if-eqz v0, :cond_6a

    iget-object v0, v10, Ly/b0;->y:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD0/I;

    iget-wide v0, v0, LD0/I;->a:J

    invoke-static {v0, v1}, LD0/I;->b(J)Z

    move-result v0

    if-nez v0, :cond_69

    goto :goto_43

    :cond_69
    const/4 v3, 0x1

    goto :goto_44

    :cond_6a
    :goto_43
    const/4 v3, 0x0

    :goto_44
    sget v0, Ly/p0;->a:F

    if-eqz v3, :cond_6b

    new-instance v0, Ly/o0;

    move-object/from16 v9, p0

    move-object/from16 v8, p7

    move/from16 v1, v67

    invoke-direct {v0, v8, v10, v9, v11}, Ly/o0;-><init>(Lc0/p;Ly/b0;LJ0/w;Ly/J0;)V

    invoke-static {v12, v0}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    move-object/from16 v25, v0

    :goto_45
    move-object/from16 v7, v79

    goto :goto_46

    :cond_6b
    move-object/from16 v9, p0

    move-object/from16 v8, p7

    move/from16 v1, v67

    move-object/from16 v25, v12

    goto :goto_45

    :goto_46
    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v6, v69

    if-nez v0, :cond_6c

    if-ne v2, v6, :cond_6d

    :cond_6c
    new-instance v2, Ly/t;

    const/4 v0, 0x0

    invoke-direct {v2, v7, v0}, Ly/t;-><init>(LC/X;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6d
    check-cast v2, LD2/c;

    invoke-static {v7, v2, v15}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual {v15, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v2, v77

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    const/4 v3, 0x4

    if-ne v1, v3, :cond_6e

    const/4 v3, 0x1

    goto :goto_47

    :cond_6e
    const/4 v3, 0x0

    :goto_47
    or-int/2addr v0, v3

    move/from16 v4, v80

    const/16 v5, 0x20

    move-object/from16 v3, p11

    if-le v4, v5, :cond_6f

    invoke-virtual {v15, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_70

    :cond_6f
    and-int/lit8 v1, v66, 0x30

    if-ne v1, v5, :cond_71

    :cond_70
    const/4 v1, 0x1

    goto :goto_48

    :cond_71
    const/4 v1, 0x0

    :goto_48
    or-int/2addr v0, v1

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_73

    if-ne v1, v6, :cond_72

    goto :goto_49

    :cond_72
    move v14, v5

    move-object/from16 v29, v13

    move v13, v4

    goto :goto_4a

    :cond_73
    :goto_49
    new-instance v1, Lo/a;

    const/16 v27, 0x4

    move-object v0, v1

    move-object/from16 v81, v1

    move-object v1, v10

    move-object/from16 v3, p0

    move-object/from16 v29, v13

    move v13, v4

    move-object/from16 v4, p11

    move v14, v5

    move/from16 v5, v27

    invoke-direct/range {v0 .. v5}, Lo/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v0, v81

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v0

    :goto_4a
    check-cast v1, LD2/c;

    move-object/from16 v5, p11

    invoke-static {v5, v1, v15}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    move/from16 v4, p9

    const/4 v3, 0x1

    if-ne v4, v3, :cond_74

    move/from16 v17, v3

    goto :goto_4b

    :cond_74
    const/16 v17, 0x0

    :goto_4b
    iget v2, v5, LJ0/m;->e:I

    new-instance v1, Ly/s0;

    iget-object v0, v10, Ly/b0;->t:Ly/A;

    move-object/from16 v27, v0

    move-object v0, v1

    move-object v14, v1

    move-object v1, v10

    move/from16 v30, v2

    move-object v2, v7

    move/from16 v31, v3

    move-object/from16 v3, p0

    move/from16 v4, v18

    move/from16 v5, v17

    move-object/from16 v82, v6

    move-object v6, v11

    move-object/from16 v17, v11

    move-object v11, v7

    move-object/from16 v7, v26

    move-object/from16 v8, v27

    move/from16 v9, v30

    invoke-direct/range {v0 .. v9}, Ly/s0;-><init>(Ly/b0;LC/X;LJ0/w;ZZLy/J0;Ly/I0;Ly/A;I)V

    invoke-static {v12, v14}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    invoke-interface/range {v24 .. v24}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v15, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    const/16 v3, 0x20

    move-object/from16 v14, p11

    if-le v13, v3, :cond_75

    invoke-virtual {v15, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_76

    :cond_75
    and-int/lit8 v4, v66, 0x30

    if-ne v4, v3, :cond_77

    :cond_76
    move/from16 v3, v31

    goto :goto_4c

    :cond_77
    const/4 v3, 0x0

    :goto_4c
    or-int/2addr v2, v3

    move-object/from16 v3, v60

    invoke-virtual {v15, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_78

    move-object/from16 v2, v82

    if-ne v4, v2, :cond_79

    :cond_78
    new-instance v4, Lo/I;

    move-object/from16 v2, v59

    invoke-direct {v4, v10, v2, v14, v3}, Lo/I;-><init>(Ly/b0;La0/p;LJ0/m;LA/h;)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_79
    check-cast v4, LD2/a;

    invoke-static {v4, v1}, Landroidx/compose/foundation/text/handwriting/a;->a(LD2/a;Z)LV/q;

    move-result-object v1

    move-object/from16 v13, p2

    invoke-static {v13, v3, v10, v11}, Landroidx/compose/foundation/text/input/internal/a;->a(LV/q;LA/h;Ly/b0;LC/X;)LV/q;

    move-result-object v2

    invoke-interface {v2, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    move-object/from16 v2, v21

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    new-instance v2, Lv/M;

    const/16 v3, 0xa

    move-object/from16 v4, v61

    invoke-direct {v2, v4, v10, v3}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1, v2}, Landroidx/compose/ui/input/key/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v1

    new-instance v2, Lv/M;

    const/16 v3, 0x8

    invoke-direct {v2, v10, v11, v3}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1, v2}, Landroidx/compose/ui/input/key/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v1

    invoke-interface {v1, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    new-instance v1, Ly/z0;

    move-object/from16 v9, p6

    move/from16 v8, p13

    move-object/from16 v6, v70

    invoke-direct {v1, v6, v8, v9}, Ly/z0;-><init>(Ly/B0;ZLs/i;)V

    invoke-static {v0, v1}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    move-object/from16 v1, v22

    invoke-interface {v0, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    move-object/from16 v1, v29

    invoke-interface {v0, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    new-instance v1, Ly/A;

    const/4 v2, 0x0

    invoke-direct {v1, v10, v2}, Ly/A;-><init>(Ly/b0;I)V

    invoke-static {v0, v1}, Landroidx/compose/ui/layout/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v7

    if-eqz v8, :cond_7a

    invoke-virtual {v10}, Ly/b0;->b()Z

    move-result v0

    if-eqz v0, :cond_7a

    iget-object v0, v10, Ly/b0;->q:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7a

    move-object/from16 v0, v19

    check-cast v0, Lv0/U0;

    invoke-virtual {v0}, Lv0/U0;->a()Z

    move-result v0

    if-eqz v0, :cond_7a

    goto :goto_4d

    :cond_7a
    const/16 v31, 0x0

    :goto_4d
    if-eqz v31, :cond_7c

    invoke-static {}, Lp/i0;->a()Z

    move-result v0

    if-nez v0, :cond_7b

    move-object v0, v12

    goto :goto_4e

    :cond_7b
    new-instance v0, LC/f0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v11}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-static {v12, v0}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    :goto_4e
    move-object v12, v0

    :cond_7c
    new-instance v5, Ly/y;

    move-object v0, v5

    move-object/from16 v1, p15

    move-object v2, v10

    move-object/from16 v3, p3

    move/from16 v4, p10

    move-object v10, v5

    move/from16 v5, p9

    move-object/from16 v83, v7

    move-object/from16 v7, p0

    move-object/from16 v8, p4

    move-object/from16 v9, v25

    move-object/from16 v84, v10

    move-object/from16 v10, v16

    move-object/from16 v79, v11

    move-object/from16 v18, v17

    move-object/from16 v11, v28

    move-object/from16 v13, v23

    move-object/from16 v14, v79

    move/from16 v15, v31

    move/from16 v16, p14

    move-object/from16 v17, p5

    move-object/from16 v19, v20

    invoke-direct/range {v0 .. v19}, Ly/y;-><init>(LD2/f;Ly/b0;LD0/J;IILy/B0;LJ0/w;LC/r;LV/q;LV/q;LV/q;LV/q;Lw/c;LC/X;ZZLD2/c;Ly/J0;LP0/b;)V

    const v0, -0x164ff220

    move-object/from16 v1, p16

    move-object/from16 v2, v84

    invoke-static {v0, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    move-object/from16 v2, v79

    move-object/from16 v3, v83

    const/16 v4, 0x180

    invoke-static {v3, v2, v0, v1, v4}, Ly/X;->e(LV/q;LC/X;LR/a;LJ/p;I)V

    :goto_4f
    invoke-virtual/range {p16 .. p16}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_7d

    new-instance v14, Ly/z;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v85, v14

    move/from16 v14, p13

    move-object/from16 v86, v15

    move/from16 v15, p14

    move-object/from16 v16, p15

    move/from16 v17, p17

    move/from16 v18, p18

    invoke-direct/range {v0 .. v18}, Ly/z;-><init>(LJ0/w;LD2/c;LV/q;LD0/J;LC/r;LD2/c;Ls/i;Lc0/p;ZIILJ0/m;Ly/Z;ZZLD2/f;II)V

    move-object/from16 v1, v85

    move-object/from16 v0, v86

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_7d
    return-void

    :cond_7e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "no recompose scope found"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final e(LV/q;LC/X;LR/a;LJ/p;I)V
    .locals 8

    const v0, -0x1399887

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_6

    :cond_7
    :goto_4
    sget-object v1, LV/b;->d:LV/i;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v3, p3, LJ/p;->P:I

    invoke-virtual {p3}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {p3, p0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {p3}, LJ/p;->Z()V

    iget-boolean v7, p3, LJ/p;->O:Z

    if-eqz v7, :cond_8

    invoke-virtual {p3, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_8
    invoke-virtual {p3}, LJ/p;->i0()V

    :goto_5
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, p3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, p3, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v4, p3, LJ/p;->O:Z

    if-nez v4, :cond_9

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    :cond_9
    invoke-static {v3, p3, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, p3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p1, p2, p3, v0}, Ly/X;->c(LC/X;LR/a;LJ/p;I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    :goto_6
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_b

    new-instance v6, LC/a;

    const/4 v5, 0x7

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LC/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v6, p3, LJ/s0;->d:LD2/e;

    :cond_b
    return-void
.end method

.method public static final f(LV/q;LD0/g;LD2/c;ZLjava/util/Map;LD0/J;IZIILI0/k;LA/G;LD2/c;LJ/p;II)V
    .locals 37

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v0, p13

    move/from16 v14, p14

    move/from16 v15, p15

    const v9, 0x2673e498

    invoke-virtual {v0, v9}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v9, v14, 0x6

    if-nez v9, :cond_1

    move-object/from16 v9, p0

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_0

    const/4 v12, 0x4

    goto :goto_0

    :cond_0
    const/4 v12, 0x2

    :goto_0
    or-int/2addr v12, v14

    goto :goto_1

    :cond_1
    move-object/from16 v9, p0

    move v12, v14

    :goto_1
    and-int/lit8 v13, v14, 0x30

    const/16 v16, 0x10

    if-nez v13, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2

    const/16 v13, 0x20

    goto :goto_2

    :cond_2
    move/from16 v13, v16

    :goto_2
    or-int/2addr v12, v13

    :cond_3
    and-int/lit16 v13, v14, 0x180

    const/16 v18, 0x80

    if-nez v13, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x100

    goto :goto_3

    :cond_4
    move/from16 v13, v18

    :goto_3
    or-int/2addr v12, v13

    :cond_5
    and-int/lit16 v13, v14, 0xc00

    const/16 v20, 0x400

    const/16 v21, 0x800

    if-nez v13, :cond_7

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v13

    if-eqz v13, :cond_6

    move/from16 v13, v21

    goto :goto_4

    :cond_6
    move/from16 v13, v20

    :goto_4
    or-int/2addr v12, v13

    :cond_7
    and-int/lit16 v13, v14, 0x6000

    if-nez v13, :cond_9

    invoke-virtual {v0, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    const/16 v13, 0x4000

    goto :goto_5

    :cond_8
    const/16 v13, 0x2000

    :goto_5
    or-int/2addr v12, v13

    :cond_9
    const/high16 v13, 0x30000

    and-int/2addr v13, v14

    if-nez v13, :cond_b

    move-object/from16 v13, p5

    invoke-virtual {v0, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_a

    const/high16 v22, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v22, 0x10000

    :goto_6
    or-int v12, v12, v22

    goto :goto_7

    :cond_b
    move-object/from16 v13, p5

    :goto_7
    const/high16 v22, 0x180000

    and-int v22, v14, v22

    move/from16 v11, p6

    if-nez v22, :cond_d

    invoke-virtual {v0, v11}, LJ/p;->e(I)Z

    move-result v23

    if-eqz v23, :cond_c

    const/high16 v23, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v23, 0x80000

    :goto_8
    or-int v12, v12, v23

    :cond_d
    const/high16 v23, 0xc00000

    and-int v23, v14, v23

    move/from16 v6, p7

    if-nez v23, :cond_f

    invoke-virtual {v0, v6}, LJ/p;->h(Z)Z

    move-result v23

    if-eqz v23, :cond_e

    const/high16 v23, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v23, 0x400000

    :goto_9
    or-int v12, v12, v23

    :cond_f
    const/high16 v23, 0x6000000

    and-int v23, v14, v23

    move/from16 v8, p8

    if-nez v23, :cond_11

    invoke-virtual {v0, v8}, LJ/p;->e(I)Z

    move-result v23

    if-eqz v23, :cond_10

    const/high16 v23, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v23, 0x2000000

    :goto_a
    or-int v12, v12, v23

    :cond_11
    const/high16 v23, 0x30000000

    and-int v23, v14, v23

    move/from16 v1, p9

    if-nez v23, :cond_13

    invoke-virtual {v0, v1}, LJ/p;->e(I)Z

    move-result v23

    if-eqz v23, :cond_12

    const/high16 v23, 0x20000000

    goto :goto_b

    :cond_12
    const/high16 v23, 0x10000000

    :goto_b
    or-int v12, v12, v23

    :cond_13
    and-int/lit8 v23, v15, 0x6

    move-object/from16 v7, p10

    if-nez v23, :cond_15

    invoke-virtual {v0, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_14

    const/16 v17, 0x4

    goto :goto_c

    :cond_14
    const/16 v17, 0x2

    :goto_c
    or-int v17, v15, v17

    goto :goto_d

    :cond_15
    move/from16 v17, v15

    :goto_d
    and-int/lit8 v19, v15, 0x30

    const/4 v10, 0x0

    if-nez v19, :cond_17

    invoke-virtual {v0, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_16

    const/16 v16, 0x20

    :cond_16
    or-int v17, v17, v16

    :cond_17
    and-int/lit16 v10, v15, 0x180

    if-nez v10, :cond_19

    move-object/from16 v10, p11

    invoke-virtual {v0, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_18

    const/16 v18, 0x100

    :cond_18
    or-int v17, v17, v18

    goto :goto_e

    :cond_19
    move-object/from16 v10, p11

    :goto_e
    and-int/lit16 v1, v15, 0xc00

    if-nez v1, :cond_1b

    move-object/from16 v1, p12

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_1a

    move/from16 v20, v21

    :cond_1a
    or-int v17, v17, v20

    :goto_f
    move/from16 v1, v17

    goto :goto_10

    :cond_1b
    move-object/from16 v1, p12

    goto :goto_f

    :goto_10
    const v17, 0x12492493

    and-int v6, v12, v17

    const v7, 0x12492492

    if-ne v6, v7, :cond_1d

    and-int/lit16 v1, v1, 0x493

    const/16 v6, 0x492

    if-ne v1, v6, :cond_1d

    invoke-virtual/range {p13 .. p13}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_11

    :cond_1c
    invoke-virtual/range {p13 .. p13}, LJ/p;->Q()V

    goto/16 :goto_27

    :cond_1d
    :goto_11
    invoke-static/range {p1 .. p1}, Lp3/l;->Q(LD0/g;)Z

    move-result v1

    sget-object v6, LJ/l;->a:LJ/W;

    if-eqz v1, :cond_21

    const v1, -0x24ea1f1f

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    and-int/lit8 v1, v12, 0x70

    const/16 v7, 0x20

    if-ne v1, v7, :cond_1e

    const/4 v1, 0x1

    goto :goto_12

    :cond_1e
    const/4 v1, 0x0

    :goto_12
    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v1, :cond_1f

    if-ne v7, v6, :cond_20

    :cond_1f
    new-instance v7, Ly/G0;

    invoke-direct {v7, v2}, Ly/G0;-><init>(LD0/g;)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    move-object v1, v7

    check-cast v1, Ly/G0;

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    goto :goto_13

    :cond_21
    const/4 v7, 0x0

    const v1, -0x24e93cae

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    :goto_13
    invoke-static/range {p1 .. p1}, Lp3/l;->Q(LD0/g;)Z

    move-result v7

    if-eqz v7, :cond_25

    const v7, -0x24e653f3

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    and-int/lit8 v7, v12, 0x70

    const/16 v8, 0x20

    if-ne v7, v8, :cond_22

    const/4 v7, 0x1

    goto :goto_14

    :cond_22
    const/4 v7, 0x0

    :goto_14
    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_23

    if-ne v8, v6, :cond_24

    :cond_23
    new-instance v8, LC/c0;

    const/16 v7, 0xe

    invoke-direct {v8, v1, v2, v7}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v8, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    goto :goto_16

    :cond_25
    const v7, -0x24e4ad55

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    and-int/lit8 v7, v12, 0x70

    const/16 v8, 0x20

    if-ne v7, v8, :cond_26

    const/4 v7, 0x1

    goto :goto_15

    :cond_26
    const/4 v7, 0x0

    :goto_15
    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_27

    if-ne v8, v6, :cond_28

    :cond_27
    new-instance v8, Lp/K;

    const/16 v7, 0xd

    invoke-direct {v8, v7, v2}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_28
    check-cast v8, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    :goto_16
    if-eqz v4, :cond_30

    if-eqz v5, :cond_2f

    sget-object v7, Ly/h;->a:Lq2/i;

    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_29

    goto/16 :goto_19

    :cond_29
    iget-object v7, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    iget-object v9, v2, LD0/g;->d:Ljava/util/List;

    if-eqz v9, :cond_2b

    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v11

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v11

    const/4 v13, 0x0

    :goto_17
    if-ge v13, v11, :cond_2c

    move/from16 v17, v11

    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v18, v9

    move-object v9, v11

    check-cast v9, LD0/e;

    iget-object v14, v9, LD0/e;->a:Ljava/lang/Object;

    instance-of v14, v14, Ljava/lang/String;

    if-eqz v14, :cond_2a

    const-string v14, "androidx.compose.foundation.text.inlineContent"

    iget-object v15, v9, LD0/e;->d:Ljava/lang/String;

    invoke-virtual {v14, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_2a

    iget v14, v9, LD0/e;->b:I

    iget v9, v9, LD0/e;->c:I

    const/4 v15, 0x0

    invoke-static {v15, v7, v14, v9}, LD0/h;->c(IIII)Z

    move-result v9

    if-eqz v9, :cond_2a

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2a
    const/4 v9, 0x1

    add-int/2addr v13, v9

    move/from16 v14, p14

    move/from16 v15, p15

    move/from16 v11, v17

    move-object/from16 v9, v18

    goto :goto_17

    :cond_2b
    sget-object v10, Lr2/t;->d:Lr2/t;

    :cond_2c
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v11

    const/4 v13, 0x0

    :goto_18
    if-ge v13, v11, :cond_2e

    invoke-interface {v10, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LD0/e;

    iget-object v14, v14, LD0/e;->a:Ljava/lang/Object;

    invoke-interface {v5, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_2d

    const/4 v14, 0x1

    add-int/2addr v13, v14

    goto :goto_18

    :cond_2d
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_2e
    new-instance v10, Lq2/i;

    invoke-direct {v10, v7, v9}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1a

    :cond_2f
    :goto_19
    sget-object v10, Ly/h;->a:Lq2/i;

    goto :goto_1a

    :cond_30
    new-instance v10, Lq2/i;

    const/4 v7, 0x0

    invoke-direct {v10, v7, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1a
    iget-object v7, v10, Lq2/i;->d:Ljava/lang/Object;

    move-object/from16 v31, v7

    check-cast v31, Ljava/util/List;

    iget-object v7, v10, Lq2/i;->e:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    if-eqz v4, :cond_32

    const v9, -0x24e02e56

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v6, :cond_31

    sget-object v9, LJ/W;->i:LJ/W;

    const/4 v10, 0x0

    invoke-static {v10, v9}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v9

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_1b

    :cond_31
    const/4 v10, 0x0

    :goto_1b
    check-cast v9, LJ/c0;

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    goto :goto_1c

    :cond_32
    const/4 v10, 0x0

    const/4 v11, 0x0

    const v9, -0x24def58e

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    move-object v9, v10

    :goto_1c
    if-eqz v4, :cond_35

    const v10, -0x24dda945

    invoke-virtual {v0, v10}, LJ/p;->V(I)V

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_33

    if-ne v11, v6, :cond_34

    :cond_33
    new-instance v11, Lr/p0;

    const/4 v10, 0x3

    invoke-direct {v11, v9, v10}, Lr/p0;-><init>(LJ/c0;I)V

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_34
    check-cast v11, LD2/c;

    const/4 v13, 0x0

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    move-object/from16 v32, v11

    goto :goto_1d

    :cond_35
    const/4 v13, 0x0

    const v11, -0x24dcb04e

    invoke-virtual {v0, v11}, LJ/p;->V(I)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    move-object/from16 v32, v10

    :goto_1d
    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const v21, 0x1ffff

    move-object/from16 v16, p0

    invoke-static/range {v16 .. v21}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object v10

    invoke-interface {v8}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v23, v8

    check-cast v23, LD0/g;

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    and-int/lit16 v11, v12, 0x380

    const/16 v13, 0x100

    if-ne v11, v13, :cond_36

    const/4 v11, 0x1

    goto :goto_1e

    :cond_36
    const/4 v11, 0x0

    :goto_1e
    or-int/2addr v8, v11

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v8, :cond_37

    if-ne v11, v6, :cond_38

    :cond_37
    new-instance v11, Ly/n;

    const/4 v8, 0x0

    invoke-direct {v11, v1, v3, v8}, Ly/n;-><init>(Ly/G0;LD2/c;I)V

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    move-object/from16 v25, v11

    check-cast v25, LD2/c;

    move-object/from16 v22, v10

    move-object/from16 v24, p5

    move/from16 v26, p6

    move/from16 v27, p7

    move/from16 v28, p8

    move/from16 v29, p9

    move-object/from16 v30, p10

    move-object/from16 v33, p11

    move-object/from16 v34, p12

    invoke-static/range {v22 .. v34}, Ly/X;->v(LV/q;LD0/g;LD0/J;LD2/c;IZIILI0/k;Ljava/util/List;LD2/c;LA/G;LD2/c;)LV/q;

    move-result-object v8

    if-nez v4, :cond_3b

    const v9, -0x24cc35a3

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_3a

    if-ne v10, v6, :cond_39

    goto :goto_1f

    :cond_39
    const/4 v6, 0x0

    goto :goto_20

    :cond_3a
    :goto_1f
    new-instance v10, Ly/o;

    const/4 v6, 0x0

    invoke-direct {v10, v1, v6}, Ly/o;-><init>(Ly/G0;I)V

    invoke-virtual {v0, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_20
    check-cast v10, LD2/a;

    new-instance v9, Ly/d0;

    invoke-direct {v9, v10}, Ly/d0;-><init>(LD2/a;)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_21

    :cond_3b
    const v10, -0x24c9c1c4

    invoke-virtual {v0, v10}, LJ/p;->V(I)V

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_3c

    if-ne v11, v6, :cond_3d

    :cond_3c
    new-instance v11, Ly/o;

    const/4 v10, 0x1

    invoke-direct {v11, v1, v10}, Ly/o;-><init>(Ly/G0;I)V

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    check-cast v11, LD2/a;

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v10, :cond_3e

    if-ne v13, v6, :cond_3f

    :cond_3e
    new-instance v13, LF/v;

    const/4 v6, 0x3

    invoke-direct {v13, v9, v6}, LF/v;-><init>(LJ/c0;I)V

    invoke-virtual {v0, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3f
    check-cast v13, LD2/a;

    new-instance v9, LS0/h;

    const/4 v6, 0x1

    invoke-direct {v9, v11, v13, v6}, LS0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/4 v6, 0x0

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    :goto_21
    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p13 .. p13}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p13 .. p13}, LJ/p;->Z()V

    iget-boolean v13, v0, LJ/p;->O:Z

    if-eqz v13, :cond_40

    invoke-virtual {v0, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_22

    :cond_40
    invoke-virtual/range {p13 .. p13}, LJ/p;->i0()V

    :goto_22
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v0, LJ/p;->O:Z

    if-nez v10, :cond_41

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_42

    :cond_41
    invoke-static {v6, v0, v6, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_42
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v1, :cond_43

    const v1, -0x1eb99bdb

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const/4 v6, 0x0

    :goto_23
    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_24

    :cond_43
    const/4 v6, 0x0

    const v8, 0x200a875c

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v1, v0, v6}, Ly/G0;->a(LJ/p;I)V

    goto :goto_23

    :goto_24
    if-nez v7, :cond_44

    const v1, -0x1eb8d21d

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    :goto_25
    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    goto :goto_26

    :cond_44
    const v1, -0x1eb8d21c

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const/4 v1, 0x3

    shr-int/lit8 v1, v12, 0x3

    const/16 v8, 0xe

    and-int/2addr v1, v8

    invoke-static {v2, v7, v0, v1}, Ly/h;->a(LD0/g;Ljava/util/List;LJ/p;I)V

    goto :goto_25

    :goto_26
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_27
    invoke-virtual/range {p13 .. p13}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_45

    new-instance v14, Ly/p;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v35, v14

    move/from16 v14, p14

    move-object/from16 v36, v15

    move/from16 v15, p15

    invoke-direct/range {v0 .. v15}, Ly/p;-><init>(LV/q;LD0/g;LD2/c;ZLjava/util/Map;LD0/J;IZIILI0/k;LA/G;LD2/c;II)V

    move-object/from16 v1, v35

    move-object/from16 v0, v36

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_45
    return-void
.end method

.method public static final g(LC/X;LJ/p;I)V
    .locals 15

    move-object v0, p0

    move-object/from16 v7, p1

    move/from16 v8, p2

    const/4 v1, 0x1

    const/4 v9, 0x0

    const v2, -0x5597ad88

    invoke-virtual {v7, v2}, LJ/p;->X(I)LJ/p;

    const/4 v10, 0x6

    and-int/lit8 v2, v8, 0x6

    const/4 v3, 0x2

    if-nez v2, :cond_1

    invoke-virtual {v7, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int/2addr v2, v8

    goto :goto_1

    :cond_1
    move v2, v8

    :goto_1
    and-int/lit8 v2, v2, 0x3

    if-ne v2, v3, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_3
    :goto_2
    iget-object v2, v0, LC/X;->d:Ly/b0;

    if-eqz v2, :cond_e

    iget-object v2, v2, Ly/b0;->o:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-ne v2, v1, :cond_e

    iget-object v2, v0, LC/X;->d:Ly/b0;

    const/4 v4, 0x0

    if-eqz v2, :cond_4

    iget-object v2, v2, Ly/b0;->a:Ly/l0;

    iget-object v2, v2, Ly/l0;->a:LD0/g;

    goto :goto_3

    :cond_4
    move-object v2, v4

    :goto_3
    if-eqz v2, :cond_e

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_e

    const v2, -0x11039298

    invoke-virtual {v7, v2}, LJ/p;->V(I)V

    invoke-virtual {v7, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, LJ/l;->a:LJ/W;

    if-nez v2, :cond_5

    if-ne v5, v6, :cond_6

    :cond_5
    new-instance v5, LC/U;

    invoke-direct {v5, p0, v9}, LC/U;-><init>(LC/X;I)V

    invoke-virtual {v7, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v5, Ly/m0;

    sget-object v2, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v7, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/b;

    iget-object v11, v0, LC/X;->b:Ly/J0;

    invoke-virtual {p0}, LC/X;->j()LJ0/w;

    move-result-object v12

    iget-wide v12, v12, LJ0/w;->b:J

    sget v14, LD0/I;->c:I

    const/16 v14, 0x20

    shr-long/2addr v12, v14

    long-to-int v12, v12

    invoke-virtual {v11, v12}, Ly/J0;->a(I)I

    iget-object v11, v0, LC/X;->d:Ly/b0;

    if-eqz v11, :cond_7

    invoke-virtual {v11}, Ly/b0;->d()Ly/D0;

    move-result-object v11

    goto :goto_4

    :cond_7
    move-object v11, v4

    :goto_4
    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v11, v11, Ly/D0;->a:LD0/G;

    iget-object v13, v11, LD0/G;->a:LD0/F;

    iget-object v13, v13, LD0/F;->a:LD0/g;

    iget-object v13, v13, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    invoke-static {v12, v9, v13}, LE1/b;->C(III)I

    move-result v12

    invoke-virtual {v11, v12}, LD0/G;->c(I)Lb0/d;

    move-result-object v11

    sget v12, Ly/p0;->a:F

    invoke-interface {v2, v12}, LP0/b;->E(F)F

    move-result v2

    int-to-float v3, v3

    div-float/2addr v2, v3

    iget v3, v11, Lb0/d;->a:F

    add-float/2addr v2, v3

    iget v3, v11, Lb0/d;->d:F

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v2

    invoke-virtual {v7, v2, v3}, LJ/p;->f(J)Z

    move-result v11

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_8

    if-ne v12, v6, :cond_9

    :cond_8
    new-instance v12, Ly/I;

    invoke-direct {v12, v2, v3}, Ly/I;-><init>(J)V

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object v11, v12

    check-cast v11, LC/n;

    sget-object v12, LV/n;->a:LV/n;

    invoke-virtual {v7, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    invoke-virtual {v7, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_a

    if-ne v14, v6, :cond_b

    :cond_a
    new-instance v14, Ly/M;

    invoke-direct {v14, v5, p0, v4}, Ly/M;-><init>(Ly/m0;LC/X;Lu2/d;)V

    invoke-virtual {v7, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v14, LD2/e;

    invoke-static {v12, v5, v14}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v4

    invoke-virtual {v7, v2, v3}, LJ/p;->f(J)Z

    move-result v5

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_c

    if-ne v12, v6, :cond_d

    :cond_c
    new-instance v12, Ly/d;

    invoke-direct {v12, v2, v3, v1}, Ly/d;-><init>(JI)V

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v12, LD2/c;

    invoke-static {v4, v12}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v2

    const/4 v6, 0x0

    const-wide/16 v3, 0x0

    move-object v1, v11

    move-object/from16 v5, p1

    invoke-static/range {v1 .. v6}, Ly/f;->a(LC/n;LV/q;JLJ/p;I)V

    invoke-virtual {v7, v9}, LJ/p;->q(Z)V

    goto :goto_5

    :cond_e
    const v1, -0x10f16b42

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    invoke-virtual {v7, v9}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_f

    new-instance v2, LS0/q;

    invoke-direct {v2, p0, v8, v10}, LS0/q;-><init>(Ljava/lang/Object;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_f
    return-void
.end method

.method public static final h(LC/X;ZLJ/p;I)V
    .locals 10

    const v0, 0x25552d88

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v3, 0x12

    if-ne v1, v3, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_a

    :cond_5
    :goto_3
    const/4 v1, 0x0

    if-eqz p1, :cond_f

    const v3, -0x4caa8122

    invoke-virtual {p2, v3}, LJ/p;->V(I)V

    iget-object v3, p0, LC/X;->d:Ly/b0;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Ly/b0;->d()Ly/D0;

    move-result-object v3

    if-eqz v3, :cond_7

    iget-object v3, v3, Ly/D0;->a:LD0/G;

    iget-object v6, p0, LC/X;->d:Ly/b0;

    if-eqz v6, :cond_6

    iget-boolean v6, v6, Ly/b0;->p:Z

    goto :goto_4

    :cond_6
    move v6, v5

    :goto_4
    if-nez v6, :cond_7

    move-object v4, v3

    :cond_7
    if-nez v4, :cond_9

    const v0, -0x4ca6908c

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    :cond_8
    :goto_5
    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    goto/16 :goto_9

    :cond_9
    const v3, -0x4ca6908b

    invoke-virtual {p2, v3}, LJ/p;->V(I)V

    invoke-virtual {p0}, LC/X;->j()LJ0/w;

    move-result-object v3

    iget-wide v6, v3, LJ0/w;->b:J

    invoke-static {v6, v7}, LD0/I;->b(J)Z

    move-result v3

    if-nez v3, :cond_c

    const v3, -0x642c2aa0

    invoke-virtual {p2, v3}, LJ/p;->V(I)V

    iget-object v3, p0, LC/X;->b:Ly/J0;

    invoke-virtual {p0}, LC/X;->j()LJ0/w;

    move-result-object v6

    iget-wide v6, v6, LJ0/w;->b:J

    shr-long/2addr v6, v2

    long-to-int v2, v6

    invoke-virtual {v3, v2}, Ly/J0;->a(I)I

    iget-object v3, p0, LC/X;->b:Ly/J0;

    invoke-virtual {p0}, LC/X;->j()LJ0/w;

    move-result-object v6

    iget-wide v6, v6, LJ0/w;->b:J

    const-wide v8, 0xffffffffL

    and-long/2addr v6, v8

    long-to-int v6, v6

    invoke-virtual {v3, v6}, Ly/J0;->a(I)I

    invoke-virtual {v4, v2}, LD0/G;->a(I)LO0/f;

    move-result-object v2

    sub-int/2addr v6, v5

    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {v4, v3}, LD0/G;->a(I)LO0/f;

    move-result-object v3

    iget-object v4, p0, LC/X;->d:Ly/b0;

    if-eqz v4, :cond_a

    iget-object v4, v4, Ly/b0;->m:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-ne v4, v5, :cond_a

    const v4, -0x642610e1

    invoke-virtual {p2, v4}, LJ/p;->V(I)V

    shl-int/lit8 v4, v0, 0x6

    and-int/lit16 v4, v4, 0x380

    or-int/lit8 v4, v4, 0x6

    invoke-static {v5, v2, p0, p2, v4}, Lp3/d;->n(ZLO0/f;LC/X;LJ/p;I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    goto :goto_6

    :cond_a
    const v2, -0x642262a6

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    :goto_6
    iget-object v2, p0, LC/X;->d:Ly/b0;

    if-eqz v2, :cond_b

    iget-object v2, v2, Ly/b0;->n:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-ne v2, v5, :cond_b

    const v2, -0x64212d60

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    invoke-static {v1, v3, p0, p2, v0}, Lp3/d;->n(ZLO0/f;LC/X;LJ/p;I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    goto :goto_7

    :cond_b
    const v0, -0x641d82e6

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    :goto_7
    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    goto :goto_8

    :cond_c
    const v0, -0x641d3d26

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    :goto_8
    iget-object v0, p0, LC/X;->d:Ly/b0;

    if-eqz v0, :cond_8

    iget-object v2, p0, LC/X;->r:LJ0/w;

    iget-object v2, v2, LJ0/w;->a:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p0}, LC/X;->j()LJ0/w;

    move-result-object v3

    iget-object v3, v3, LJ0/w;->a:LD0/g;

    iget-object v3, v3, LD0/g;->a:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v0, Ly/b0;->l:LJ/j0;

    if-nez v2, :cond_d

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v3, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_d
    invoke-virtual {v0}, Ly/b0;->b()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-virtual {p0}, LC/X;->o()V

    goto/16 :goto_5

    :cond_e
    invoke-virtual {p0}, LC/X;->k()V

    goto/16 :goto_5

    :goto_9
    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    goto :goto_a

    :cond_f
    const v0, 0x26d2223f

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    invoke-virtual {p0}, LC/X;->k()V

    :goto_a
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_10

    new-instance v0, Ly/H;

    invoke-direct {v0, p0, p1, p3}, Ly/H;-><init>(LC/X;ZI)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_10
    return-void
.end method

.method public static final i(Ly/b0;)V
    .locals 6

    iget-object v0, p0, Ly/b0;->e:LJ0/C;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v2, p0, Ly/b0;->d:LA/A;

    iget-object v2, v2, LA/A;->e:Ljava/lang/Object;

    check-cast v2, LJ0/w;

    const/4 v3, 0x3

    const-wide/16 v4, 0x0

    invoke-static {v2, v1, v4, v5, v3}, LJ0/w;->a(LJ0/w;LD0/g;JI)LJ0/w;

    move-result-object v2

    iget-object v3, p0, Ly/b0;->t:Ly/A;

    invoke-virtual {v3, v2}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LJ0/C;->a:LJ0/x;

    iget-object v3, v2, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_0
    invoke-virtual {v3, v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v0, v2, LJ0/x;->a:LJ0/r;

    invoke-interface {v0}, LJ0/r;->h()V

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v0, :cond_0

    :cond_2
    :goto_0
    iput-object v1, p0, Ly/b0;->e:LJ0/C;

    return-void
.end method

.method public static final j(LP0/b;ILJ0/D;LD0/G;ZI)Lb0/d;
    .locals 1

    if-eqz p3, :cond_0

    iget-object p2, p2, LJ0/D;->b:Ly/J0;

    invoke-virtual {p2, p1}, Ly/J0;->a(I)I

    invoke-virtual {p3, p1}, LD0/G;->c(I)Lb0/d;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lb0/d;->e:Lb0/d;

    :goto_0
    sget p2, Ly/p0;->a:F

    invoke-interface {p0, p2}, LP0/b;->S(F)I

    move-result p0

    iget p2, p1, Lb0/d;->a:F

    if-eqz p4, :cond_1

    int-to-float p3, p5

    sub-float/2addr p3, p2

    int-to-float v0, p0

    sub-float/2addr p3, v0

    goto :goto_1

    :cond_1
    move p3, p2

    :goto_1
    if-eqz p4, :cond_2

    int-to-float p0, p5

    sub-float/2addr p0, p2

    goto :goto_2

    :cond_2
    int-to-float p0, p0

    add-float/2addr p0, p2

    :goto_2
    new-instance p2, Lb0/d;

    iget p4, p1, Lb0/d;->b:F

    iget p1, p1, Lb0/d;->d:F

    invoke-direct {p2, p3, p4, p0, p1}, Lb0/d;-><init>(FFFF)V

    return-object p2
.end method

.method public static final k(Landroid/view/KeyEvent;I)Z
    .locals 2

    invoke-static {p0}, Lm0/d;->P(Landroid/view/KeyEvent;)J

    move-result-wide v0

    const/16 p0, 0x20

    shr-long/2addr v0, p0

    long-to-int p0, v0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final l(Ljava/util/List;LD2/a;)Ljava/util/ArrayList;
    .locals 10

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, Ljava/util/ArrayList;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_5

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/G;

    invoke-interface {v3}, Ls0/G;->j()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"

    invoke-static {v5, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, Ly/H0;

    iget-object v4, v4, Ly/H0;->a:Landroidx/media3/exoplayer/analytics/x;

    iget-object v5, v4, Landroidx/media3/exoplayer/analytics/x;->f:Ljava/lang/Object;

    check-cast v5, Ly/G0;

    iget-object v5, v5, Ly/G0;->b:LJ/j0;

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/G;

    if-nez v5, :cond_0

    sget-object v4, Ly/F0;->e:Ly/F0;

    new-instance v5, Lo/s0;

    invoke-direct {v5, v1, v1, v4}, Lo/s0;-><init>(IILD2/a;)V

    goto :goto_1

    :cond_0
    iget v6, v4, Landroidx/media3/exoplayer/analytics/x;->d:I

    iget v4, v4, Landroidx/media3/exoplayer/analytics/x;->e:I

    invoke-virtual {v5, v6, v4}, LD0/G;->j(II)Lc0/i;

    move-result-object v4

    invoke-virtual {v4}, Lc0/i;->e()Lb0/d;

    move-result-object v4

    invoke-static {v4}, Lm0/d;->d0(Lb0/d;)LP0/i;

    move-result-object v4

    iget v5, v4, LP0/i;->c:I

    iget v6, v4, LP0/i;->a:I

    sub-int/2addr v5, v6

    invoke-virtual {v4}, LP0/i;->a()I

    move-result v6

    new-instance v7, Lp/K;

    const/16 v8, 0x11

    invoke-direct {v7, v8, v4}, Lp/K;-><init>(ILjava/lang/Object;)V

    new-instance v4, Lo/s0;

    invoke-direct {v4, v5, v6, v7}, Lo/s0;-><init>(IILD2/a;)V

    move-object v5, v4

    :goto_1
    iget v4, v5, Lo/s0;->d:I

    const v6, 0x3fffe

    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    move-result v7

    const v8, 0x7fffffff

    if-ne v4, v8, :cond_1

    move v4, v8

    goto :goto_2

    :cond_1
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    move-result v4

    :goto_2
    if-ne v4, v8, :cond_2

    move v6, v7

    goto :goto_3

    :cond_2
    move v6, v4

    :goto_3
    invoke-static {v6}, Lp3/l;->o(I)I

    move-result v6

    iget v9, v5, Lo/s0;->e:I

    if-ne v9, v8, :cond_3

    goto :goto_4

    :cond_3
    invoke-static {v6, v9}, Ljava/lang/Math;->min(II)I

    move-result v8

    :goto_4
    invoke-static {v6, v9}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-static {v7, v4, v6, v8}, Lp3/l;->d(IIII)J

    move-result-wide v6

    invoke-interface {v3, v6, v7}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v3

    new-instance v4, Lq2/i;

    iget-object v5, v5, Lo/s0;->f:Ljava/lang/Object;

    check-cast v5, LE2/m;

    invoke-direct {v4, v3, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_4
    const/4 p1, 0x0

    :cond_5
    return-object p1
.end method

.method public static final m(LJ0/x;Ly/b0;LJ0/w;LJ0/m;Ly/J0;)V
    .locals 5

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LS/h;

    iget-object v2, p1, Ly/b0;->d:LA/A;

    iget-object v3, p1, Ly/b0;->t:Ly/A;

    const/16 v4, 0xc

    invoke-direct {v1, v2, v3, v0, v4}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v2, p0, LJ0/x;->a:LJ0/r;

    iget-object v3, p1, Ly/b0;->u:Ly/A;

    invoke-interface {v2, p2, p3, v1, v3}, LJ0/r;->g(LJ0/w;LJ0/m;LS/h;Ly/A;)V

    new-instance p3, LJ0/C;

    invoke-direct {p3, p0, v2}, LJ0/C;-><init>(LJ0/x;LJ0/r;)V

    iget-object p0, p0, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p0, p3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iput-object p3, v0, LE2/w;->d:Ljava/lang/Object;

    iput-object p3, p1, Ly/b0;->e:LJ0/C;

    invoke-static {p1, p2, p4}, Ly/X;->t(Ly/b0;LJ0/w;Ly/J0;)V

    return-void
.end method

.method public static final n(F)I
    .locals 2

    float-to-double v0, p0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-float p0, v0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method public static final o(LC/r;LD0/g;)LJ0/D;
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    iget-object v0, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0x64

    invoke-static {p0, v2}, Ljava/lang/Math;->min(II)I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_0

    invoke-static {v5, v1, v5}, Ly/X;->x(III)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    invoke-static {p0, v1, p0}, Ly/X;->x(III)V

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    :goto_1
    if-ge v4, v2, :cond_1

    invoke-static {v4, p0, v4}, Ly/X;->y(III)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    invoke-static {v1, p0, v1}, Ly/X;->y(III)V

    new-instance p0, LJ0/D;

    new-instance v1, Ly/J0;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-direct {v1, v2, v0}, Ly/J0;-><init>(II)V

    invoke-direct {p0, p1, v1}, LJ0/D;-><init>(LD0/g;Ly/J0;)V

    return-object p0
.end method

.method public static final p(ILjava/lang/String;)I
    .locals 9

    invoke-static {}, Lm1/h;->c()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {}, Lm1/h;->a()Lm1/h;

    move-result-object v0

    invoke-virtual {v0}, Lm1/h;->b()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_5

    iget-object v0, v0, Lm1/h;->e:Lm1/e;

    iget-object v2, v0, Lm1/e;->b:LI0/h;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, -0x1

    if-ltz p0, :cond_3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-lt p0, v3, :cond_1

    goto :goto_1

    :cond_1
    instance-of v3, p1, Landroid/text/Spanned;

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    move-object v3, p1

    check-cast v3, Landroid/text/Spanned;

    add-int/lit8 v5, p0, 0x1

    const-class v6, Lm1/r;

    invoke-interface {v3, p0, v5, v6}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Lm1/r;

    array-length v6, v5

    if-lez v6, :cond_2

    aget-object v2, v5, v4

    invoke-interface {v3, v2}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v2

    goto :goto_2

    :cond_2
    add-int/lit8 v3, p0, -0x10

    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v5, p0, 0x10

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    new-instance v8, Lm1/m;

    invoke-direct {v8, p0}, Lm1/m;-><init>(I)V

    const v6, 0x7fffffff

    const/4 v7, 0x1

    move-object v3, p1

    invoke-virtual/range {v2 .. v8}, LI0/h;->t(Ljava/lang/CharSequence;IIIZLm1/l;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm1/m;

    iget v2, v2, Lm1/m;->f:I

    goto :goto_2

    :cond_3
    :goto_1
    move v2, v0

    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    if-ne v2, v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v1, v3

    :cond_5
    :goto_3
    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    :cond_6
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->following(I)I

    move-result p0

    return p0
.end method

.method public static final q(Ljava/lang/CharSequence;I)I
    .locals 3

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    :goto_0
    if-ge p1, v0, :cond_1

    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    const/16 v2, 0xa

    if-ne v1, v2, :cond_0

    return p1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    return p0
.end method

.method public static final r(Ljava/lang/CharSequence;I)I
    .locals 2

    :goto_0
    if-lez p1, :cond_1

    add-int/lit8 v0, p1, -0x1

    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_0

    return p1

    :cond_0
    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final s(ILjava/lang/String;)I
    .locals 11

    invoke-static {}, Lm1/h;->c()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {}, Lm1/h;->a()Lm1/h;

    move-result-object v0

    invoke-virtual {v0}, Lm1/h;->b()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_5

    add-int/lit8 v2, p0, -0x1

    const/4 v3, 0x0

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget-object v0, v0, Lm1/h;->e:Lm1/e;

    iget-object v4, v0, Lm1/e;->b:LI0/h;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, -0x1

    if-ltz v2, :cond_3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v5

    if-lt v2, v5, :cond_1

    goto :goto_1

    :cond_1
    instance-of v5, p1, Landroid/text/Spanned;

    if-eqz v5, :cond_2

    move-object v5, p1

    check-cast v5, Landroid/text/Spanned;

    add-int/lit8 v6, v2, 0x1

    const-class v7, Lm1/r;

    invoke-interface {v5, v2, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Lm1/r;

    array-length v7, v6

    if-lez v7, :cond_2

    aget-object v2, v6, v3

    invoke-interface {v5, v2}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v2

    goto :goto_2

    :cond_2
    add-int/lit8 v5, v2, -0x10

    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v6

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v5, v2, 0x10

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v7

    new-instance v10, Lm1/m;

    invoke-direct {v10, v2}, Lm1/m;-><init>(I)V

    const v8, 0x7fffffff

    const/4 v9, 0x1

    move-object v5, p1

    invoke-virtual/range {v4 .. v10}, LI0/h;->t(Ljava/lang/CharSequence;IIIZLm1/l;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm1/m;

    iget v2, v2, Lm1/m;->e:I

    goto :goto_2

    :cond_3
    :goto_1
    move v2, v0

    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    if-ne v2, v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v1, v3

    :cond_5
    :goto_3
    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    :cond_6
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->preceding(I)I

    move-result p0

    return p0
.end method

.method public static final t(Ly/b0;LJ0/w;Ly/J0;)V
    .locals 11

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LT/i;->f()LD2/c;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v0}, LT/u;->d(LT/i;)LT/i;

    move-result-object v2

    :try_start_0
    invoke-virtual {p0}, Ly/b0;->d()Ly/D0;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    invoke-static {v0, v2, v1}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    return-void

    :cond_1
    :try_start_1
    iget-object v8, p0, Ly/b0;->e:LJ0/C;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v8, :cond_2

    invoke-static {v0, v2, v1}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    return-void

    :cond_2
    :try_start_2
    invoke-virtual {p0}, Ly/b0;->c()Ls0/r;

    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v7, :cond_3

    invoke-static {v0, v2, v1}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    return-void

    :cond_3
    :try_start_3
    iget-object v5, p0, Ly/b0;->a:Ly/l0;

    iget-object v6, v3, Ly/D0;->a:LD0/G;

    invoke-virtual {p0}, Ly/b0;->b()Z

    move-result v9

    move-object v4, p1

    move-object v10, p2

    invoke-static/range {v4 .. v10}, Ly/X;->u(LJ0/w;Ly/l0;LD0/G;Ls0/r;LJ0/C;ZLy/J0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-static {v0, v2, v1}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    return-void

    :catchall_0
    move-exception p0

    invoke-static {v0, v2, v1}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p0
.end method

.method public static u(LJ0/w;Ly/l0;LD0/G;Ls0/r;LJ0/C;ZLy/J0;)V
    .locals 2

    if-nez p5, :cond_0

    return-void

    :cond_0
    iget-wide v0, p0, LJ0/w;->b:J

    invoke-static {v0, v1}, LD0/I;->d(J)I

    move-result p0

    invoke-virtual {p6, p0}, Ly/J0;->a(I)I

    iget-object p5, p2, LD0/G;->a:LD0/F;

    iget-object p5, p5, LD0/F;->a:LD0/g;

    iget-object p5, p5, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p5}, Ljava/lang/String;->length()I

    move-result p5

    if-ge p0, p5, :cond_1

    invoke-virtual {p2, p0}, LD0/G;->b(I)Lb0/d;

    move-result-object p0

    goto :goto_0

    :cond_1
    if-eqz p0, :cond_2

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {p2, p0}, LD0/G;->b(I)Lb0/d;

    move-result-object p0

    goto :goto_0

    :cond_2
    iget-object p0, p1, Ly/l0;->g:LP0/b;

    iget-object p2, p1, Ly/l0;->h:LI0/k;

    iget-object p1, p1, Ly/l0;->b:LD0/J;

    invoke-static {p1, p0, p2}, Ly/q0;->b(LD0/J;LP0/b;LI0/k;)J

    move-result-wide p0

    new-instance p2, Lb0/d;

    const-wide p5, 0xffffffffL

    and-long/2addr p0, p5

    long-to-int p0, p0

    int-to-float p0, p0

    const/4 p1, 0x0

    const/high16 p5, 0x3f800000    # 1.0f

    invoke-direct {p2, p1, p1, p5, p0}, Lb0/d;-><init>(FFFF)V

    move-object p0, p2

    :goto_0
    iget p1, p0, Lb0/d;->a:F

    iget p2, p0, Lb0/d;->b:F

    invoke-static {p1, p2}, La/a;->P(FF)J

    move-result-wide p1

    invoke-interface {p3, p1, p2}, Ls0/r;->a0(J)J

    move-result-wide p1

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p3

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    invoke-static {p3, p1}, La/a;->P(FF)J

    move-result-wide p1

    invoke-virtual {p0}, Lb0/d;->c()F

    move-result p3

    invoke-virtual {p0}, Lb0/d;->b()F

    move-result p0

    invoke-static {p3, p0}, Lp3/d;->m(FF)J

    move-result-wide p5

    invoke-static {p1, p2, p5, p6}, Landroid/support/v4/media/session/b;->k(JJ)Lb0/d;

    move-result-object p0

    iget-object p1, p4, LJ0/C;->a:LJ0/x;

    iget-object p1, p1, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ0/C;

    invoke-static {p1, p4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p4, LJ0/C;->b:LJ0/r;

    invoke-interface {p1, p0}, LJ0/r;->c(Lb0/d;)V

    :cond_3
    return-void
.end method

.method public static final v(LV/q;LD0/g;LD0/J;LD2/c;IZIILI0/k;Ljava/util/List;LD2/c;LA/G;LD2/c;)LV/q;
    .locals 14

    new-instance v13, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    move-object v0, v13

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p8

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;-><init>(LD0/g;LD0/J;LI0/k;LD2/c;IZIILjava/util/List;LD2/c;LA/G;LD2/c;)V

    sget-object v0, LV/n;->a:LV/n;

    move-object v1, p0

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    invoke-interface {v0, v13}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    return-object v0
.end method

.method public static final w(II)V
    .locals 2

    if-lez p0, :cond_1

    if-lez p1, :cond_1

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    const-string v0, "minLines "

    const-string v1, " must be less than or equal to maxLines "

    invoke-static {p0, p1, v0, v1}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "both minLines "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " and maxLines "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " must be greater than zero"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final x(III)V
    .locals 2

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OffsetMapping.originalToTransformed returned invalid mapping: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " -> "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " is not in range of transformed text [0, "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x5d

    invoke-static {v0, p1, p0}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final y(III)V
    .locals 2

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OffsetMapping.transformedToOriginal returned invalid mapping: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " -> "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " is not in range of original text [0, "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x5d

    invoke-static {v0, p1, p0}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
