.class public abstract Lq/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LS0/x;

.field public static final b:Lq/b;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, LS0/x;

    const/16 v1, 0xe

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, LS0/x;-><init>(ZI)V

    sput-object v0, Lq/o;->a:LS0/x;

    new-instance v0, Lq/b;

    sget-wide v4, Lc0/u;->d:J

    sget-wide v8, Lc0/u;->b:J

    const v1, 0x3ec28f5c    # 0.38f

    invoke-static {v1, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v10

    invoke-static {v1, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v12

    move-object v3, v0

    move-wide v6, v8

    invoke-direct/range {v3 .. v13}, Lq/b;-><init>(JJJJJ)V

    sput-object v0, Lq/o;->b:Lq/b;

    return-void
.end method

.method public static final a(Lq/b;LV/q;LR/a;LJ/p;I)V
    .locals 8

    const v0, -0x36e94d1d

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

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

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

    goto/16 :goto_6

    :cond_7
    :goto_4
    sget v1, Lq/j;->d:F

    sget v2, Lq/j;->e:F

    invoke-static {v2}, Lx/e;->a(F)Lx/d;

    move-result-object v2

    const/16 v3, 0x1c

    invoke-static {p1, v1, v2, v3}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v1

    iget-wide v2, p0, Lq/b;->a:J

    sget-object v4, Lc0/p;->a:LI0/E;

    invoke-static {v1, v2, v3, v4}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1}, Landroidx/compose/foundation/layout/a;->w(LV/q;)LV/q;

    move-result-object v1

    sget v2, Lq/j;->i:F

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-static {v1, v3, v2, v4}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    invoke-static {p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v2

    invoke-static {v1, v2}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v1

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x1c00

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v5, 0x0

    invoke-static {v2, v3, p3, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, p3, LJ/p;->P:I

    invoke-virtual {p3}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {p3, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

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

    invoke-static {v6, p3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, p3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v5, p3, LJ/p;->O:Z

    if-nez v5, :cond_9

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    :cond_9
    invoke-static {v3, p3, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, p3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lt/x;->a:Lt/x;

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p2, v1, p3, v0}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p3, v4}, LJ/p;->q(Z)V

    :goto_6
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_b

    new-instance v6, LC/a;

    const/4 v5, 0x3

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

.method public static final b(Ljava/lang/String;ZLq/b;LV/q;LD2/f;LD2/a;LJ/p;I)V
    .locals 34

    move/from16 v6, p1

    move-object/from16 v7, p2

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v15, p6

    move/from16 v14, p7

    const v0, 0x2f25fb7f

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    move-object/from16 v13, p0

    if-nez v0, :cond_1

    invoke-virtual {v15, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_3

    invoke-virtual {v15, v6}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v14, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v15, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v14, 0xc00

    move-object/from16 v12, p3

    if-nez v1, :cond_7

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v14, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    const/high16 v1, 0x30000

    and-int/2addr v1, v14

    const/high16 v3, 0x20000

    if-nez v1, :cond_b

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    move v1, v3

    goto :goto_6

    :cond_a
    const/high16 v1, 0x10000

    :goto_6
    or-int/2addr v0, v1

    :cond_b
    move v11, v0

    const v0, 0x12493

    and-int/2addr v0, v11

    const v1, 0x12492

    if-ne v0, v1, :cond_d

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v1, v15

    goto/16 :goto_11

    :cond_d
    :goto_7
    sget-object v5, Lq/j;->f:LV/h;

    sget-object v0, Lt/i;->a:Lt/g0;

    sget v4, Lq/j;->h:F

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    and-int/lit8 v0, v11, 0x70

    if-ne v0, v2, :cond_e

    const/4 v0, 0x1

    goto :goto_8

    :cond_e
    const/4 v0, 0x0

    :goto_8
    const/high16 v2, 0x70000

    and-int/2addr v2, v11

    if-ne v2, v3, :cond_f

    const/4 v2, 0x1

    goto :goto_9

    :cond_f
    const/4 v2, 0x0

    :goto_9
    or-int/2addr v0, v2

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_10

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v2, v0, :cond_11

    :cond_10
    new-instance v2, Ld/c;

    invoke-direct {v2, v9, v6}, Ld/c;-><init>(LD2/a;Z)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object/from16 v17, v2

    check-cast v17, LD2/a;

    const/16 v18, 0x4

    const/4 v3, 0x0

    move-object/from16 v0, p3

    move-object v2, v1

    move/from16 v1, p1

    move-object v14, v2

    move-object/from16 v2, p0

    move v10, v4

    move-object/from16 v4, v17

    move-object v9, v5

    move/from16 v5, v18

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    sget v2, Lq/j;->a:F

    sget v3, Lq/j;->b:F

    sget v4, Lq/j;->c:F

    invoke-static {v0, v2, v4, v3, v4}, Landroidx/compose/foundation/layout/a;->v(LV/q;FFFF)LV/q;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v10, v2, v3}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v0

    const/16 v2, 0x36

    invoke-static {v14, v9, v15, v2}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_12

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_12
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_a
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v15, LJ/p;->O:Z

    if-nez v10, :cond_13

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v10, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_14

    :cond_13
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v8, :cond_15

    const v0, 0x210e0ccd

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    const/4 v0, 0x0

    :goto_b
    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    goto :goto_e

    :cond_15
    const v0, 0x210e0cce

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    sget-object v21, LV/n;->a:LV/n;

    sget v25, Lq/j;->j:F

    const/16 v26, 0x2

    const/16 v23, 0x0

    move/from16 v22, v25

    move/from16 v24, v25

    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/layout/a;->s(LV/q;FFFFI)LV/q;

    move-result-object v0

    sget-object v10, LV/b;->d:LV/i;

    const/4 v14, 0x0

    invoke-static {v10, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v14, v15, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_16

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_16
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_c
    invoke-static {v9, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_17

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    :cond_17
    invoke-static {v14, v15, v14, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_18
    invoke-static {v3, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v6, :cond_19

    iget-wide v0, v7, Lq/b;->c:J

    goto :goto_d

    :cond_19
    iget-wide v0, v7, Lq/b;->e:J

    :goto_d
    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v8, v2, v15, v1}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x1

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    goto :goto_b

    :goto_e
    if-eqz v6, :cond_1a

    iget-wide v0, v7, Lq/b;->b:J

    :goto_f
    move-wide/from16 v21, v0

    goto :goto_10

    :cond_1a
    iget-wide v0, v7, Lq/b;->d:J

    goto :goto_f

    :goto_10
    new-instance v12, LD0/J;

    sget-wide v23, Lq/j;->k:J

    sget-object v25, Lq/j;->l:LI0/y;

    sget-wide v28, Lq/j;->n:J

    sget v30, Lq/j;->g:I

    sget-wide v31, Lq/j;->m:J

    const/16 v27, 0x0

    const v33, 0xfd7f78

    const/16 v26, 0x0

    move-object/from16 v20, v12

    invoke-direct/range {v20 .. v33}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    const/high16 v0, 0x3f800000    # 1.0f

    float-to-double v1, v0

    const-wide/16 v3, 0x0

    cmpl-double v1, v1, v3

    if-lez v1, :cond_1c

    new-instance v1, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {v0, v2}, LE1/b;->z(FF)F

    move-result v0

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    and-int/lit8 v0, v11, 0xe

    const/high16 v3, 0x180000

    or-int v20, v0, v3

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v0, 0x0

    const/4 v14, 0x0

    const/4 v3, 0x0

    const/16 v16, 0x1

    const/16 v21, 0x1b8

    move-object/from16 v10, p0

    move-object v11, v1

    move-object v13, v0

    move v0, v2

    move-object v1, v15

    move v15, v3

    move-object/from16 v19, p6

    invoke-static/range {v10 .. v21}, Ly/X;->b(Ljava/lang/String;LV/q;LD0/J;LD2/c;IZIILA/G;LJ/p;II)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_11
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1b

    new-instance v10, Ln/h;

    move-object v0, v10

    move-object/from16 v1, p0

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Ln/h;-><init>(Ljava/lang/String;ZLq/b;LV/q;LD2/f;LD2/a;I)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1b
    return-void

    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid weight 1.0; must be greater than zero"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final c(Lq/g;LD2/a;LV/q;LA/w;LJ/p;I)V
    .locals 25

    move-object/from16 v7, p4

    move/from16 v8, p5

    const v0, 0x2a7121cd

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v8, 0x6

    move-object/from16 v9, p0

    if-nez v0, :cond_1

    invoke-virtual {v7, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v1, v8, 0x30

    move-object/from16 v10, p1

    if-nez v1, :cond_3

    invoke-virtual {v7, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v8, 0x180

    move-object/from16 v11, p2

    if-nez v1, :cond_5

    invoke-virtual {v7, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v8, 0xc00

    move-object/from16 v12, p3

    if-nez v1, :cond_7

    invoke-virtual {v7, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_9
    :goto_5
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v7, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v7, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/res/Configuration;

    invoke-virtual {v7, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v2, v3

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_a

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_12

    :cond_a
    sget-object v2, Lq/o;->b:Lq/b;

    iget-wide v3, v2, Lq/b;->a:J

    const v5, 0x1010031

    filled-new-array {v5}, [I

    move-result-object v5

    const v6, 0x1030086

    invoke-virtual {v1, v6, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v5

    invoke-static {v3, v4}, Lc0/p;->F(J)I

    move-result v6

    const/4 v13, 0x0

    invoke-virtual {v5, v13, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v14

    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    if-ne v14, v6, :cond_b

    :goto_6
    move-wide v15, v3

    goto :goto_7

    :cond_b
    invoke-static {v14}, Lc0/p;->c(I)J

    move-result-wide v3

    goto :goto_6

    :goto_7
    const v3, 0x1010036

    filled-new-array {v3}, [I

    move-result-object v3

    const v4, 0x1030080

    invoke-virtual {v1, v4, v3}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v1

    invoke-virtual {v1, v13}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    iget-wide v4, v2, Lq/b;->b:J

    invoke-static {v4, v5}, Lc0/p;->F(J)I

    move-result v1

    const/4 v6, 0x0

    if-eqz v3, :cond_c

    const v13, 0x101009e

    filled-new-array {v13}, [I

    move-result-object v13

    invoke-virtual {v3, v13, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v13

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_8

    :cond_c
    move-object v13, v6

    :goto_8
    if-eqz v13, :cond_e

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v14, v1, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Lc0/p;->c(I)J

    move-result-wide v4

    :cond_e
    :goto_9
    move-wide/from16 v19, v4

    iget-wide v1, v2, Lq/b;->d:J

    invoke-static {v1, v2}, Lc0/p;->F(J)I

    move-result v4

    if-eqz v3, :cond_f

    const v5, -0x101009e

    filled-new-array {v5}, [I

    move-result-object v5

    invoke-virtual {v3, v5, v4}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :cond_f
    if-eqz v6, :cond_11

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v4, :cond_10

    goto :goto_a

    :cond_10
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Lc0/p;->c(I)J

    move-result-wide v1

    :cond_11
    :goto_a
    move-wide/from16 v23, v1

    new-instance v3, Lq/b;

    move-object v14, v3

    move-wide/from16 v17, v19

    move-wide/from16 v21, v23

    invoke-direct/range {v14 .. v24}, Lq/b;-><init>(JJJJJ)V

    invoke-virtual {v7, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v3, Lq/b;

    and-int/lit16 v1, v0, 0x3fe

    shl-int/lit8 v0, v0, 0x3

    const v2, 0xe000

    and-int/2addr v0, v2

    or-int v6, v1, v0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    invoke-static/range {v0 .. v6}, Lq/o;->d(Lq/g;LD2/a;LV/q;Lq/b;LA/w;LJ/p;I)V

    :goto_b
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_13

    new-instance v13, LG/p;

    const/4 v6, 0x1

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LG/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v13, v7, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final d(Lq/g;LD2/a;LV/q;Lq/b;LA/w;LJ/p;I)V
    .locals 9

    const v0, 0x56425b5b

    invoke-virtual {p5, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p5, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p6

    goto :goto_1

    :cond_1
    move v0, p6

    :goto_1
    and-int/lit8 v1, p6, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p5, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p6, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p5, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p6, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p5, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, p6, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {p5, p4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    and-int/lit16 v1, v0, 0x2493

    const/16 v2, 0x2492

    if-ne v1, v2, :cond_b

    invoke-virtual {p5}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {p5}, LJ/p;->Q()V

    goto :goto_7

    :cond_b
    :goto_6
    sget-object v4, Lq/o;->a:LS0/x;

    new-instance v1, LG/u;

    invoke-direct {v1, p3, p2, p4}, LG/u;-><init>(Lq/b;LV/q;LA/w;)V

    const v2, 0x2f709e7d

    invoke-static {v2, v1, p5}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    and-int/lit8 v1, v0, 0xe

    or-int/lit16 v1, v1, 0xd80

    and-int/lit8 v0, v0, 0x70

    or-int v7, v1, v0

    const/4 v8, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v6, p5

    invoke-static/range {v2 .. v8}, LS0/k;->a(LS0/w;LD2/a;LS0/x;LR/a;LJ/p;II)V

    :goto_7
    invoke-virtual {p5}, LJ/p;->u()LJ/s0;

    move-result-object p5

    if-eqz p5, :cond_c

    new-instance v7, Ln/d;

    move-object v0, v7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p6

    invoke-direct/range {v0 .. v6}, Ln/d;-><init>(Lq/g;LD2/a;LV/q;Lq/b;LA/w;I)V

    iput-object v7, p5, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method
