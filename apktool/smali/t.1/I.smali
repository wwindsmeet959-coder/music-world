.class public abstract Lt/I;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt/z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt/z;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt/I;->a:Lt/z;

    return-void
.end method

.method public static final a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V
    .locals 23

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    move/from16 v13, p8

    const v0, 0x1a191c2e

    invoke-virtual {v12, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p9, 0x1

    const/4 v1, 0x4

    if-eqz v0, :cond_0

    or-int/lit8 v2, v13, 0x6

    move v3, v2

    move-object/from16 v2, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v13, 0x6

    if-nez v2, :cond_2

    move-object/from16 v2, p0

    invoke-virtual {v12, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    move v3, v1

    goto :goto_0

    :cond_1
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v13

    goto :goto_1

    :cond_2
    move-object/from16 v2, p0

    move v3, v13

    :goto_1
    and-int/lit8 v4, v13, 0x30

    const/16 v5, 0x20

    if-nez v4, :cond_4

    invoke-virtual {v12, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    move v4, v5

    goto :goto_2

    :cond_3
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_4
    and-int/lit16 v4, v13, 0x180

    const/16 v6, 0x100

    if-nez v4, :cond_6

    invoke-virtual {v12, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    move v4, v6

    goto :goto_3

    :cond_5
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_6
    const v4, 0x36c00

    or-int/2addr v3, v4

    const/high16 v4, 0x180000

    and-int/2addr v4, v13

    if-nez v4, :cond_8

    invoke-virtual {v12, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    const/high16 v4, 0x100000

    goto :goto_4

    :cond_7
    const/high16 v4, 0x80000

    :goto_4
    or-int/2addr v3, v4

    :cond_8
    move/from16 v16, v3

    const v3, 0x92493

    and-int v3, v16, v3

    const v4, 0x92492

    if-ne v3, v4, :cond_a

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_5

    :cond_9
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object v1, v2

    goto/16 :goto_17

    :cond_a
    :goto_5
    if-eqz v0, :cond_b

    sget-object v0, LV/n;->a:LV/n;

    move-object v8, v0

    goto :goto_6

    :cond_b
    move-object v8, v2

    :goto_6
    sget-object v7, Lt/O;->e:Lt/O;

    const/high16 v0, 0x70000

    and-int v4, v16, v0

    const/high16 v2, 0x20000

    const/16 v17, 0x0

    if-ne v4, v2, :cond_c

    const/4 v0, 0x1

    goto :goto_7

    :cond_c
    move/from16 v0, v17

    :goto_7
    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v0, :cond_d

    if-ne v2, v14, :cond_e

    :cond_d
    new-instance v2, Lt/K;

    iget v0, v7, Lt/O;->a:I

    iget v3, v7, Lt/O;->b:I

    invoke-direct {v2, v0, v3}, Lt/K;-><init>(II)V

    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    move-object v3, v2

    check-cast v3, Lt/K;

    shr-int/lit8 v0, v16, 0x3

    and-int/lit8 v2, v0, 0xe

    xor-int/lit8 v2, v2, 0x6

    if-le v2, v1, :cond_f

    invoke-virtual {v12, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    :cond_f
    and-int/lit8 v2, v0, 0x6

    if-ne v2, v1, :cond_11

    :cond_10
    const/4 v1, 0x1

    goto :goto_8

    :cond_11
    move/from16 v1, v17

    :goto_8
    and-int/lit8 v2, v0, 0x70

    xor-int/lit8 v2, v2, 0x30

    if-le v2, v5, :cond_12

    invoke-virtual {v12, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13

    :cond_12
    and-int/lit8 v2, v0, 0x30

    if-ne v2, v5, :cond_14

    :cond_13
    const/4 v2, 0x1

    goto :goto_9

    :cond_14
    move/from16 v2, v17

    :goto_9
    or-int/2addr v1, v2

    and-int/lit16 v2, v0, 0x380

    xor-int/lit16 v2, v2, 0x180

    const v5, 0x7fffffff

    if-le v2, v6, :cond_16

    invoke-virtual {v12, v5}, LJ/p;->e(I)Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_a

    :cond_15
    const/4 v2, 0x1

    goto :goto_b

    :cond_16
    :goto_a
    move/from16 v2, v17

    :goto_b
    or-int/2addr v1, v2

    and-int/lit16 v0, v0, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/16 v2, 0x800

    const v6, 0x7fffffff

    if-le v0, v2, :cond_18

    invoke-virtual {v12, v6}, LJ/p;->e(I)Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_c

    :cond_17
    const/4 v0, 0x1

    goto :goto_d

    :cond_18
    :goto_c
    move/from16 v0, v17

    :goto_d
    or-int/2addr v0, v1

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1a

    if-ne v1, v14, :cond_19

    goto :goto_e

    :cond_19
    move-object/from16 p3, v3

    move/from16 v21, v4

    move/from16 v18, v5

    move/from16 v19, v6

    move-object/from16 v22, v7

    move-object v9, v8

    goto :goto_f

    :cond_1a
    :goto_e
    invoke-interface/range {p1 .. p1}, Lt/e;->a()F

    move-result v18

    invoke-interface/range {p2 .. p2}, Lt/g;->a()F

    move-result v19

    new-instance v2, Lt/N;

    sget-object v20, Lt/I;->a:Lt/z;

    move-object v0, v2

    move-object/from16 v1, p1

    move-object v15, v2

    move-object/from16 v2, p2

    move-object/from16 p3, v3

    move/from16 v3, v18

    move/from16 v21, v4

    move-object/from16 v4, v20

    move/from16 v18, v5

    move/from16 v5, v19

    move/from16 v19, v6

    move/from16 v6, v18

    move-object/from16 v22, v7

    move/from16 v7, v19

    move-object v9, v8

    move-object/from16 v8, p3

    invoke-direct/range {v0 .. v8}, Lt/N;-><init>(Lt/e;Lt/g;FLt/z;FIILt/K;)V

    invoke-virtual {v12, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v15

    :goto_f
    check-cast v1, Lt/N;

    move/from16 v0, v21

    const/high16 v2, 0x20000

    if-ne v0, v2, :cond_1b

    const/4 v3, 0x1

    goto :goto_10

    :cond_1b
    move/from16 v3, v17

    :goto_10
    const/high16 v0, 0x380000

    and-int v0, v16, v0

    const/high16 v2, 0x100000

    if-ne v0, v2, :cond_1c

    const/4 v0, 0x1

    goto :goto_11

    :cond_1c
    move/from16 v0, v17

    :goto_11
    or-int/2addr v0, v3

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_1e

    if-ne v2, v14, :cond_1d

    goto :goto_12

    :cond_1d
    move-object/from16 v3, v22

    const/4 v5, 0x1

    goto :goto_15

    :cond_1e
    :goto_12
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, LD0/a;

    const/16 v3, 0xa

    invoke-direct {v0, v3, v11}, LD0/a;-><init>(ILjava/lang/Object;)V

    new-instance v3, LR/a;

    const v4, -0x8511341

    const/4 v5, 0x1

    invoke-direct {v3, v4, v5, v0}, LR/a;-><init>(IZLq2/e;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    move-object/from16 v3, v22

    iget-object v4, v3, Lt/O;->c:LD2/c;

    move-object/from16 v6, p3

    if-eqz v4, :cond_1f

    invoke-interface {v4, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD2/e;

    goto :goto_13

    :cond_1f
    move-object v4, v0

    :goto_13
    iget-object v7, v3, Lt/O;->d:LD2/c;

    if-eqz v7, :cond_20

    invoke-interface {v7, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD2/e;

    :cond_20
    const/4 v6, 0x2

    invoke-static {v6}, Lo/j;->b(I)I

    move-result v7

    if-eq v7, v6, :cond_23

    const/4 v6, 0x3

    if-eq v7, v6, :cond_21

    goto :goto_14

    :cond_21
    if-eqz v4, :cond_22

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_22
    if-eqz v0, :cond_24

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_23
    if-eqz v4, :cond_24

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_24
    :goto_14
    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_15
    check-cast v2, Ljava/util/List;

    new-instance v0, LD0/a;

    const/16 v4, 0x8

    invoke-direct {v0, v4, v2}, LD0/a;-><init>(ILjava/lang/Object;)V

    new-instance v2, LR/a;

    const v4, -0x74725ab7

    invoke-direct {v2, v4, v5, v0}, LR/a;-><init>(IZLq2/e;)V

    invoke-virtual {v12, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_25

    if-ne v4, v14, :cond_26

    :cond_25
    new-instance v4, Ls0/K;

    invoke-direct {v4, v1}, Ls0/K;-><init>(Lt/N;)V

    invoke-virtual {v12, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    check-cast v4, Ls0/H;

    iget v0, v12, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v12, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v8, v12, LJ/p;->O:Z

    if-eqz v8, :cond_27

    invoke-virtual {v12, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_16

    :cond_27
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_16
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v12, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v12, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v12, LJ/p;->O:Z

    if-nez v4, :cond_28

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_29

    :cond_28
    invoke-static {v0, v12, v0, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v12, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v2, v12, v0}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    move-object v6, v3

    move-object v1, v9

    move/from16 v4, v18

    move/from16 v5, v19

    :goto_17
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_2a

    new-instance v14, Lt/F;

    move-object v0, v14

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move/from16 v8, p8

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Lt/F;-><init>(LV/q;Lt/e;Lt/g;IILt/O;LR/a;II)V

    iput-object v14, v12, LJ/s0;->d:LD2/e;

    :cond_2a
    return-void
.end method

.method public static final b(Ljava/util/List;LD2/f;LD2/f;IIIIILt/K;)J
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    invoke-interface/range {p0 .. p0}, Ljava/util/List;->isEmpty()Z

    move-result v4

    const/4 v12, 0x0

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    if-eqz v4, :cond_0

    invoke-static {v12, v12}, Ll/i;->a(II)J

    move-result-wide v0

    return-wide v0

    :cond_0
    const v14, 0x7fffffff

    invoke-static {v12, v3, v12, v14}, Lp3/l;->d(IIII)J

    move-result-wide v7

    new-instance v26, Lt/E;

    move-object/from16 v4, v26

    move/from16 v5, p6

    move-object/from16 v6, p8

    move/from16 v9, p7

    move/from16 v10, p4

    move/from16 v11, p5

    invoke-direct/range {v4 .. v11}, Lt/E;-><init>(ILt/K;JIII)V

    invoke-static {v12, v0}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ls0/G;

    if-eqz v4, :cond_1

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v2, v4, v13, v5}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    goto :goto_0

    :cond_1
    move v5, v12

    :goto_0
    if-eqz v4, :cond_2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v1, v4, v13, v6}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    goto :goto_1

    :cond_2
    move v6, v12

    :goto_1
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    move-result v7

    const/4 v8, 0x1

    if-le v7, v8, :cond_3

    move/from16 v16, v8

    goto :goto_2

    :cond_3
    move/from16 v16, v12

    :goto_2
    invoke-static {v3, v14}, Ll/i;->a(II)J

    move-result-wide v18

    if-nez v4, :cond_4

    const/16 v20, 0x0

    goto :goto_3

    :cond_4
    invoke-static {v6, v5}, Ll/i;->a(II)J

    move-result-wide v9

    new-instance v11, Ll/i;

    invoke-direct {v11, v9, v10}, Ll/i;-><init>(J)V

    move-object/from16 v20, v11

    :goto_3
    const/16 v17, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v15, v26

    move/from16 v21, v9

    move/from16 v22, v10

    move/from16 v23, v11

    invoke-virtual/range {v15 .. v25}, Lt/E;->b(ZIJLl/i;IIIZZ)Lo0/c;

    move-result-object v13

    iget-boolean v13, v13, Lo0/c;->b:Z

    const-wide v27, 0xffffffffL

    if-eqz v13, :cond_7

    move-object/from16 v0, p8

    if-eqz v4, :cond_5

    goto :goto_4

    :cond_5
    move v8, v12

    :goto_4
    invoke-virtual {v0, v12, v12, v8}, Lt/K;->a(IIZ)Ll/i;

    move-result-object v0

    if-eqz v0, :cond_6

    iget-wide v0, v0, Ll/i;->a:J

    and-long v0, v0, v27

    long-to-int v0, v0

    goto :goto_5

    :cond_6
    move v0, v12

    :goto_5
    invoke-static {v0, v12}, Ll/i;->a(II)J

    move-result-wide v0

    return-wide v0

    :cond_7
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    move-result v4

    move v15, v3

    move v13, v12

    move/from16 v16, v13

    move/from16 v29, v16

    :goto_6
    if-ge v13, v4, :cond_10

    sub-int v6, v15, v6

    add-int/lit8 v15, v13, 0x1

    invoke-static {v11, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-static {v15, v0}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ls0/G;

    if-eqz v11, :cond_8

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v2, v11, v7, v8}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    goto :goto_7

    :cond_8
    move v7, v12

    :goto_7
    if-eqz v11, :cond_9

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v1, v11, v8, v12}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    add-int v8, v8, p4

    goto :goto_8

    :cond_9
    const/4 v8, 0x0

    :goto_8
    add-int/lit8 v13, v13, 0x2

    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    move-result v12

    if-ge v13, v12, :cond_a

    const/16 v16, 0x1

    goto :goto_9

    :cond_a
    const/16 v16, 0x0

    :goto_9
    sub-int v12, v15, v29

    invoke-static {v6, v14}, Ll/i;->a(II)J

    move-result-wide v18

    if-nez v11, :cond_b

    move/from16 p8, v15

    const/16 v20, 0x0

    goto :goto_a

    :cond_b
    move/from16 p8, v15

    invoke-static {v8, v7}, Ll/i;->a(II)J

    move-result-wide v14

    new-instance v13, Ll/i;

    invoke-direct {v13, v14, v15}, Ll/i;-><init>(J)V

    move-object/from16 v20, v13

    :goto_a
    const/16 v24, 0x0

    const/16 v25, 0x0

    move/from16 v13, p8

    move-object/from16 v15, v26

    move/from16 v17, v12

    move/from16 v21, v9

    move/from16 v22, v10

    move/from16 v23, v5

    invoke-virtual/range {v15 .. v25}, Lt/E;->b(ZIJLl/i;IIIZZ)Lo0/c;

    move-result-object v14

    iget-boolean v15, v14, Lo0/c;->a:Z

    if-eqz v15, :cond_f

    add-int v5, v5, p5

    add-int/2addr v5, v10

    if-eqz v11, :cond_c

    const/16 v17, 0x1

    goto :goto_b

    :cond_c
    const/16 v17, 0x0

    :goto_b
    move-object/from16 v15, v26

    move-object/from16 v16, v14

    move/from16 v18, v9

    move/from16 v19, v5

    move/from16 v20, v6

    move/from16 v21, v12

    invoke-virtual/range {v15 .. v21}, Lt/E;->a(Lo0/c;ZIIII)Lt/D;

    move-result-object v6

    sub-int v8, v8, p4

    add-int/lit8 v9, v9, 0x1

    iget-boolean v10, v14, Lo0/c;->b:Z

    if-eqz v10, :cond_e

    if-eqz v6, :cond_d

    iget-boolean v0, v6, Lt/D;->d:Z

    if-nez v0, :cond_d

    iget-wide v0, v6, Lt/D;->c:J

    and-long v0, v0, v27

    long-to-int v0, v0

    add-int v0, v0, p5

    add-int/2addr v5, v0

    :cond_d
    move v10, v5

    goto :goto_d

    :cond_e
    move v15, v3

    move v10, v5

    move v6, v8

    move/from16 v29, v13

    const/4 v11, 0x0

    goto :goto_c

    :cond_f
    move v11, v5

    move v15, v6

    move v6, v8

    :goto_c
    move v5, v7

    move/from16 v16, v13

    const/4 v8, 0x1

    const/4 v12, 0x0

    const v14, 0x7fffffff

    goto/16 :goto_6

    :cond_10
    move/from16 v13, v16

    :goto_d
    sub-int v10, v10, p5

    invoke-static {v10, v13}, Ll/i;->a(II)J

    move-result-wide v0

    return-wide v0
.end method

.method public static final c(Ls0/G;Lt/N;JLD2/c;)J
    .locals 2

    invoke-static {p0}, Lt/b;->f(Ls0/G;)Lt/c0;

    move-result-object v0

    invoke-static {v0}, Lt/b;->g(Lt/c0;)F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    invoke-static {p0}, Lt/b;->f(Ls0/G;)Lt/c0;

    invoke-interface {p0, p2, p3}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p0

    invoke-interface {p4, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ls0/Q;->n0()I

    move-result p1

    invoke-virtual {p0}, Ls0/Q;->m0()I

    move-result p0

    invoke-static {p1, p0}, Ll/i;->a(II)J

    move-result-wide p0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p1, 0x7fffffff

    invoke-interface {p0, p1}, Ls0/G;->f0(I)I

    move-result p1

    invoke-interface {p0, p1}, Ls0/G;->j0(I)I

    move-result p0

    invoke-static {p1, p0}, Ll/i;->a(II)J

    move-result-wide p0

    :goto_0
    return-wide p0
.end method
