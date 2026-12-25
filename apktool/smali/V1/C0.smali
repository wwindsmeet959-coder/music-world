.class public abstract LV1/C0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LF1/e;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LV1/C0;->a:LJ/Y0;

    return-void
.end method

.method public static final a(LV/q;LJ/p;I)V
    .locals 3

    const v0, -0x6c428ec7

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    or-int/lit8 v0, p2, 0x6

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p0, LV/n;->a:LV/n;

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {p1, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/a;

    const v1, -0x7a13b758

    invoke-virtual {p1, v1}, LJ/p;->V(I)V

    invoke-virtual {p1, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v2, v1, :cond_3

    :cond_2
    new-instance v2, LI1/b;

    const/4 v1, 0x1

    invoke-direct {v2, v1, v0}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    sget-object v0, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v0, v2}, Landroidx/compose/ui/draw/a;->b(LV/q;LD2/c;)LV/q;

    move-result-object v0

    invoke-static {p1, v0}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_1
    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v0, LV1/w;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p2, v1}, LV1/w;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LJ/s0;->d:LD2/e;

    :cond_4
    return-void
.end method

.method public static final b(LV/q;JIFFLJ/p;I)V
    .locals 20

    move-object/from16 v1, p0

    move/from16 v8, p3

    move/from16 v9, p4

    move/from16 v10, p5

    move-object/from16 v0, p6

    move/from16 v6, p7

    const v2, 0x61eb60

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v6, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v6

    goto :goto_1

    :cond_1
    move v2, v6

    :goto_1
    and-int/lit8 v4, v6, 0x30

    move-wide/from16 v14, p1

    if-nez v4, :cond_3

    invoke-virtual {v0, v14, v15}, LJ/p;->f(J)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v2, v4

    :cond_3
    and-int/lit16 v4, v6, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v0, v8}, LJ/p;->e(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v2, v4

    :cond_5
    and-int/lit16 v4, v6, 0xc00

    if-nez v4, :cond_7

    invoke-virtual {v0, v9}, LJ/p;->d(F)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_4

    :cond_6
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v2, v4

    :cond_7
    and-int/lit16 v4, v6, 0x6000

    if-nez v4, :cond_9

    invoke-virtual {v0, v10}, LJ/p;->d(F)Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v4, 0x4000

    goto :goto_5

    :cond_8
    const/16 v4, 0x2000

    :goto_5
    or-int/2addr v2, v4

    :cond_9
    and-int/lit16 v4, v2, 0x2493

    const/16 v11, 0x2492

    if-ne v4, v11, :cond_b

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_b
    :goto_6
    const-string v4, "eq"

    invoke-static {v4, v0}, Lo/e;->k(Ljava/lang/String;LJ/p;)Lo/H;

    move-result-object v4

    const v11, -0x5d81db39

    invoke-virtual {v0, v11}, LJ/p;->V(I)V

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12, v8}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v11, 0x0

    move v5, v11

    :goto_7
    if-ge v5, v8, :cond_c

    rem-int/lit8 v13, v5, 0x2

    int-to-float v13, v13

    const v17, 0x3dcccccd    # 0.1f

    mul-float v13, v13, v17

    const/high16 v17, 0x3e800000    # 0.25f

    add-float v13, v13, v17

    rem-int/lit8 v7, v5, 0x3

    int-to-float v7, v7

    const v17, 0x3df5c28f    # 0.12f

    mul-float v7, v7, v17

    const v17, 0x3f733333    # 0.95f

    sub-float v7, v17, v7

    mul-int/lit8 v3, v5, 0x6e

    add-int/lit16 v3, v3, 0x1a4

    sget-object v6, Lo/y;->a:Lo/u;

    move/from16 v18, v2

    const/4 v2, 0x2

    invoke-static {v3, v11, v6, v2}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v3

    invoke-static {v3, v2}, Lo/e;->j(Lo/m0;I)Lo/D;

    move-result-object v3

    const-string v6, "bar"

    invoke-static {v5, v6}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/16 v17, 0x1008

    move v2, v11

    move-object v11, v4

    move-object v2, v12

    move v12, v13

    move-object/from16 v19, v4

    const/16 v4, 0x800

    move v13, v7

    move-object v14, v3

    move-object v15, v6

    move-object/from16 v16, p6

    invoke-static/range {v11 .. v17}, Lo/e;->d(Lo/H;FFLo/D;Ljava/lang/String;LJ/p;I)Lo/E;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    move-wide/from16 v14, p1

    move/from16 v6, p7

    move-object v12, v2

    move/from16 v2, v18

    move-object/from16 v4, v19

    const/4 v11, 0x0

    goto :goto_7

    :cond_c
    move/from16 v18, v2

    move v3, v11

    move-object v2, v12

    const/16 v4, 0x800

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    int-to-float v5, v8

    mul-float/2addr v5, v9

    const v6, 0x3f666666    # 0.9f

    mul-float/2addr v6, v9

    add-int/lit8 v7, v8, -0x1

    int-to-float v7, v7

    mul-float/2addr v6, v7

    add-float/2addr v6, v5

    invoke-static {v1, v6, v10}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v11

    const v5, -0x5d81a0cf

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    move/from16 v5, v18

    and-int/lit16 v6, v5, 0x1c00

    const/4 v7, 0x1

    if-ne v6, v4, :cond_d

    move v4, v7

    goto :goto_8

    :cond_d
    move v4, v3

    :goto_8
    and-int/lit16 v6, v5, 0x380

    const/16 v12, 0x100

    if-ne v6, v12, :cond_e

    move v6, v7

    goto :goto_9

    :cond_e
    move v6, v3

    :goto_9
    or-int/2addr v4, v6

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v4, v6

    and-int/lit8 v5, v5, 0x70

    const/16 v6, 0x20

    if-ne v5, v6, :cond_f

    goto :goto_a

    :cond_f
    move v7, v3

    :goto_a
    or-int/2addr v4, v7

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_11

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_10

    goto :goto_b

    :cond_10
    move v13, v3

    goto :goto_c

    :cond_11
    :goto_b
    new-instance v12, LV1/q0;

    move-object v5, v2

    move v13, v3

    move-object v2, v12

    move/from16 v3, p4

    move/from16 v4, p3

    move-wide/from16 v6, p1

    invoke-direct/range {v2 .. v7}, LV1/q0;-><init>(FILjava/util/ArrayList;J)V

    invoke-virtual {v0, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v5, v12

    :goto_c
    check-cast v5, LD2/c;

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    invoke-static {v11, v5, v0, v13}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    :goto_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v11

    if-eqz v11, :cond_12

    new-instance v12, LV1/r0;

    move-object v0, v12

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/r0;-><init>(LV/q;JIFFI)V

    iput-object v12, v11, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method

.method public static final c(Ljava/lang/String;LV/q;ZZLJ/p;II)V
    .locals 42

    move-object/from16 v2, p0

    move-object/from16 v3, p4

    move/from16 v0, p5

    const-string v1, "text"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, -0x2a3b261c

    invoke-virtual {v3, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v0, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v3, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v0

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    or-int/lit8 v4, v1, 0x30

    and-int/lit8 v5, p6, 0x4

    if-eqz v5, :cond_3

    or-int/lit16 v4, v1, 0x1b0

    :cond_2
    move/from16 v1, p2

    goto :goto_3

    :cond_3
    and-int/lit16 v1, v0, 0x180

    if-nez v1, :cond_2

    move/from16 v1, p2

    invoke-virtual {v3, v1}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_2

    :cond_4
    const/16 v6, 0x80

    :goto_2
    or-int/2addr v4, v6

    :goto_3
    and-int/lit8 v6, p6, 0x8

    if-eqz v6, :cond_6

    or-int/lit16 v4, v4, 0xc00

    :cond_5
    move/from16 v7, p3

    goto :goto_5

    :cond_6
    and-int/lit16 v7, v0, 0xc00

    if-nez v7, :cond_5

    move/from16 v7, p3

    invoke-virtual {v3, v7}, LJ/p;->h(Z)Z

    move-result v8

    if-eqz v8, :cond_7

    const/16 v8, 0x800

    goto :goto_4

    :cond_7
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v4, v8

    :goto_5
    and-int/lit16 v8, v4, 0x493

    const/16 v9, 0x492

    if-ne v8, v9, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v8

    if-nez v8, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    move-object/from16 v2, p1

    move-object v0, v3

    move v4, v7

    move v3, v1

    goto/16 :goto_11

    :cond_9
    :goto_6
    sget-object v15, LV/n;->a:LV/n;

    const/4 v8, 0x0

    if-eqz v5, :cond_a

    move/from16 v25, v8

    goto :goto_7

    :cond_a
    move/from16 v25, v1

    :goto_7
    if-eqz v6, :cond_b

    move/from16 v26, v8

    goto :goto_8

    :cond_b
    move/from16 v26, v7

    :goto_8
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v3, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v5, LW1/c;->d:LJ/Y0;

    invoke-virtual {v3, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/b;

    sget-object v6, Lx/e;->a:Lx/d;

    invoke-static {v15, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    if-eqz v26, :cond_c

    iget-wide v9, v1, LW1/a;->j:J

    goto :goto_b

    :cond_c
    if-eqz v25, :cond_e

    iget-boolean v9, v1, LW1/a;->a:Z

    if-eqz v9, :cond_d

    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3df5c28f    # 0.12f

    :goto_9
    invoke-static {v11, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_b

    :cond_d
    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3f266666    # 0.65f

    goto :goto_9

    :cond_e
    iget-boolean v9, v1, LW1/a;->a:Z

    if-eqz v9, :cond_f

    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3d8f5c29    # 0.07f

    :goto_a
    invoke-static {v11, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_b

    :cond_f
    sget-wide v9, Lc0/u;->b:J

    const v11, 0x3d3851ec    # 0.045f

    goto :goto_a

    :goto_b
    sget-object v11, Lc0/p;->a:LI0/E;

    invoke-static {v7, v9, v10, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v7

    const/4 v13, 0x1

    int-to-float v9, v13

    const v10, 0x7b62ca63

    invoke-virtual {v3, v10}, LJ/p;->V(I)V

    if-eqz v25, :cond_10

    invoke-static/range {p4 .. p4}, LW1/c;->e(LJ/p;)Lc0/C;

    move-result-object v10

    goto :goto_d

    :cond_10
    new-instance v10, Lc0/S;

    if-eqz v26, :cond_11

    iget-wide v11, v1, LW1/a;->h:J

    const/high16 v14, 0x3e800000    # 0.25f

    invoke-static {v14, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v11

    goto :goto_c

    :cond_11
    iget-wide v11, v1, LW1/a;->f:J

    :goto_c
    invoke-direct {v10, v11, v12}, Lc0/S;-><init>(J)V

    :goto_d
    invoke-virtual {v3, v8}, LJ/p;->q(Z)V

    invoke-static {v7, v9, v10, v6}, Ld1/S;->e(LV/q;FLc0/p;Lx/d;)LV/q;

    move-result-object v6

    const/16 v7, 0xa

    int-to-float v9, v7

    const/4 v10, 0x5

    int-to-float v10, v10

    invoke-static {v6, v9, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v6

    sget-object v9, LV/b;->d:LV/i;

    invoke-static {v9, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v9, v3, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v3, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v12, v3, LJ/p;->O:Z

    if-eqz v12, :cond_12

    invoke-virtual {v3, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_12
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_e
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v3, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v3, LJ/p;->O:Z

    if-nez v10, :cond_13

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_14

    :cond_13
    invoke-static {v9, v3, v9, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v5, v5, LW1/b;->e:LD0/J;

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v30

    const-wide v6, 0x3fd999999999999aL    # 0.4

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v35

    sget-object v32, LI0/y;->i:LI0/y;

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v28, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v37, 0x0

    const v41, 0xffff79

    move-object/from16 v27, v5

    invoke-static/range {v27 .. v41}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    if-eqz v26, :cond_15

    iget-wide v5, v1, LW1/a;->h:J

    :goto_f
    move-wide/from16 v27, v5

    goto :goto_10

    :cond_15
    iget-wide v5, v1, LW1/a;->c:J

    goto :goto_f

    :goto_10
    and-int/lit8 v22, v4, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v13, v16

    const/16 v16, 0x2

    move-object/from16 v29, v15

    move/from16 v15, v16

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v23, 0xc30

    const v24, 0xd7fa

    move-object/from16 v0, p0

    move-wide/from16 v2, v27

    move-object/from16 v21, p4

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p4

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move/from16 v3, v25

    move/from16 v4, v26

    move-object/from16 v2, v29

    :goto_11
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_16

    new-instance v8, LV1/f0;

    move-object v0, v8

    move-object/from16 v1, p0

    move/from16 v5, p5

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/f0;-><init>(Ljava/lang/String;LV/q;ZZII)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final d(LD2/a;LV/q;LJ/p;I)V
    .locals 38

    move-object/from16 v6, p0

    move-object/from16 v9, p2

    move/from16 v10, p3

    const-string v0, "onOpen"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x40142f49

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v10, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v9, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    or-int/lit8 v0, v0, 0x30

    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_3

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object/from16 v1, p1

    move-object v0, v9

    goto/16 :goto_8

    :cond_3
    :goto_2
    sget-object v7, LV/n;->a:LV/n;

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v15, v0

    check-cast v15, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, LW1/b;

    const/16 v0, 0x16

    int-to-float v0, v0

    invoke-static {v0}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v7, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const/16 v1, 0x1c

    int-to-float v1, v1

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const/16 v21, 0xd

    move/from16 v18, v1

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    invoke-static {v1, v0}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    iget-boolean v2, v15, LW1/a;->a:Z

    if-eqz v2, :cond_4

    sget-wide v2, Lc0/u;->d:J

    const v4, 0x3d3851ec    # 0.045f

    :goto_3
    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    goto :goto_4

    :cond_4
    sget-wide v2, Lc0/u;->d:J

    const v4, 0x3f051eb8    # 0.52f

    goto :goto_3

    :goto_4
    sget-object v4, Lc0/p;->a:LI0/E;

    invoke-static {v1, v2, v3, v4}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const/4 v11, 0x1

    int-to-float v2, v11

    iget-wide v3, v15, LW1/a;->f:J

    invoke-static {v1, v2, v3, v4, v0}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x7

    move-object/from16 v4, p0

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    const/16 v1, 0xe

    int-to-float v1, v1

    const/16 v2, 0xb

    int-to-float v2, v2

    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->n:LV/h;

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/16 v3, 0x36

    invoke-static {v2, v1, v9, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v9, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v9, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v5, v9, LJ/p;->O:Z

    if-eqz v5, :cond_5

    invoke-virtual {v9, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_5
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v9, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v9, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v9, LJ/p;->O:Z

    if-nez v8, :cond_6

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v8, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_7

    :cond_6
    invoke-static {v2, v9, v2, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v9, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x22

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v0, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    new-instance v8, Lc0/u;

    iget-wide v11, v15, LW1/a;->h:J

    invoke-direct {v8, v11, v12}, Lc0/u;-><init>(J)V

    new-instance v11, Lc0/u;

    move-object/from16 v16, v14

    iget-wide v13, v15, LW1/a;->i:J

    invoke-direct {v11, v13, v14}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v11}, [Lc0/u;

    move-result-object v8

    invoke-static {v8}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v19

    new-instance v8, Lc0/C;

    const-wide/16 v21, 0x0

    const/16 v25, 0x0

    const/16 v20, 0x0

    const-wide v23, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v18, v8

    invoke-direct/range {v18 .. v25}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v0, v8}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v0

    sget-object v8, LV/b;->h:LV/i;

    const/4 v14, 0x0

    invoke-static {v8, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v11, v9, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v9, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v13, v9, LJ/p;->O:Z

    if-eqz v13, :cond_8

    invoke-virtual {v9, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_8
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_6
    invoke-static {v5, v9, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v9, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v8, v9, LJ/p;->O:Z

    if-nez v8, :cond_9

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v8, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a

    :cond_9
    invoke-static {v11, v9, v11, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v2, v9, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-string v0, "Nishant"

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    if-eqz v8, :cond_f

    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    const-string v8, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v8, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v8, "toUpperCase(...)"

    invoke-static {v8, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v13, v16

    iget-object v8, v13, LW1/b;->h:LD0/J;

    const/16 v11, 0xf

    invoke-static {v11}, Lp3/l;->M(I)J

    move-result-wide v21

    sget-object v23, LI0/y;->k:LI0/y;

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v19, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const v32, 0xfffff9

    move-object/from16 v18, v8

    invoke-static/range {v18 .. v32}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v27

    sget-wide v32, Lc0/u;->d:J

    const/16 v26, 0x0

    const/16 v29, 0x180

    const/4 v8, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v13

    const/high16 v34, 0x3f800000    # 1.0f

    move-object/from16 v13, v16

    move-object/from16 v35, v17

    move-object/from16 v14, v16

    move-object/from16 v36, v15

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v30, 0x0

    const v31, 0xfffa

    move-object/from16 v37, v7

    move-object v7, v0

    move-object v0, v9

    move-wide/from16 v9, v32

    move-object/from16 v28, p2

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    invoke-static/range {v34 .. v34}, Lt/f0;->c(F)LV/q;

    move-result-object v7

    sget-object v8, Lt/i;->c:Lt/c;

    sget-object v9, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v8, v9, v0, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_b

    invoke-virtual {v0, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_7
    invoke-static {v5, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_c

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_c
    invoke-static {v9, v0, v9, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v2, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, LI0/y;->j:LI0/y;

    const/16 v28, 0x0

    const/16 v29, 0x0

    move-object/from16 v2, v35

    iget-object v3, v2, LW1/b;->k:LD0/J;

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffffb

    move-object/from16 v16, v3

    move-object/from16 v21, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v27

    const/16 v26, 0x0

    const/16 v29, 0x0

    const-string v7, "Created by Nishant"

    const/4 v8, 0x0

    move-object/from16 v3, v36

    iget-wide v9, v3, LW1/a;->b:J

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v4, 0x0

    move v5, v15

    move-object v15, v4

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x2

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v30, 0xc30

    const v31, 0xd7fa

    move-object/from16 v28, p2

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const-wide/high16 v7, 0x4027000000000000L    # 11.5

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v12

    const/16 v21, 0x0

    const/16 v22, 0x0

    iget-object v9, v2, LW1/b;->k:LD0/J;

    const-wide/16 v10, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const v23, 0xfffffd

    invoke-static/range {v9 .. v23}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v27

    const/16 v26, 0x0

    const/16 v29, 0x6

    const-string v7, "Founder & Creator of AR MUSIC"

    const/4 v8, 0x0

    iget-wide v9, v3, LW1/a;->c:J

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x2

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v30, 0xc30

    const v31, 0xd7fa

    move-object/from16 v28, p2

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    const-wide/high16 v7, 0x4023000000000000L    # 9.5

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v19

    const-wide v7, 0x3fe6666666666666L    # 0.7

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    iget-object v2, v2, LW1/b;->e:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff79

    move-object/from16 v16, v2

    move-object/from16 v21, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v27

    const/16 v26, 0x0

    const/16 v29, 0x6

    const-string v7, "ABOUT"

    const/4 v8, 0x0

    iget-wide v9, v3, LW1/a;->h:J

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v30, 0x0

    const v31, 0xfffa

    move-object/from16 v28, p2

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    move-object/from16 v1, v37

    :goto_8
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v2, LV1/e;

    const/4 v3, 0x1

    move/from16 v4, p3

    invoke-direct {v2, v4, v3, v6, v1}, LV1/e;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v2, v0, LJ/s0;->d:LD2/e;

    :cond_e
    return-void

    :cond_f
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Char sequence is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final e(IILJ/p;LV/q;)V
    .locals 4

    const v0, 0x693b6308

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 v2, p0, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, p0, 0x6

    if-nez v2, :cond_2

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    move v2, v1

    :goto_0
    or-int/2addr v2, p0

    goto :goto_1

    :cond_2
    move v2, p0

    :goto_1
    and-int/lit8 v2, v2, 0x3

    if-ne v2, v1, :cond_4

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_3

    :cond_4
    :goto_2
    if-eqz v0, :cond_5

    sget-object p3, LV/n;->a:LV/n;

    :cond_5
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/4 v1, 0x1

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {p2, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    iget-wide v1, v1, LW1/a;->f:J

    sget-object v3, Lc0/p;->a:LI0/E;

    invoke-static {v0, v1, v2, v3}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, p2, v1}, Lt/n;->a(LV/q;LJ/p;I)V

    :goto_3
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, LV1/m0;

    const/4 v1, 0x1

    invoke-direct {v0, p3, p0, p1, v1}, LV1/m0;-><init>(LV/q;III)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_6
    return-void
.end method

.method public static final f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V
    .locals 19

    move-object/from16 v8, p0

    move-object/from16 v15, p6

    move/from16 v14, p7

    const-string v0, "title"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x39ec5bca

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v8}, LJ/p;->g(Ljava/lang/Object;)Z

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

    move-object/from16 v13, p1

    if-nez v1, :cond_3

    invoke-virtual {v15, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    or-int/lit16 v0, v0, 0x180

    and-int/lit16 v1, v14, 0xc00

    move-object/from16 v12, p3

    if-nez v1, :cond_5

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x800

    goto :goto_3

    :cond_4
    const/16 v1, 0x400

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v14, 0x6000

    move-object/from16 v11, p4

    if-nez v1, :cond_7

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x4000

    goto :goto_4

    :cond_6
    const/16 v1, 0x2000

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit8 v1, p8, 0x20

    const/high16 v3, 0x30000

    if-eqz v1, :cond_9

    or-int/2addr v0, v3

    :cond_8
    move-object/from16 v3, p5

    goto :goto_6

    :cond_9
    and-int/2addr v3, v14

    if-nez v3, :cond_8

    move-object/from16 v3, p5

    invoke-virtual {v15, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/high16 v4, 0x20000

    goto :goto_5

    :cond_a
    const/high16 v4, 0x10000

    :goto_5
    or-int/2addr v0, v4

    :goto_6
    const v4, 0x12493

    and-int/2addr v0, v4

    const v4, 0x12492

    if-ne v0, v4, :cond_c

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v6, v3

    move-object/from16 v3, p2

    goto/16 :goto_9

    :cond_c
    :goto_7
    sget-object v10, LV/n;->a:LV/n;

    if-eqz v1, :cond_d

    const/4 v0, 0x0

    move-object/from16 v18, v0

    goto :goto_8

    :cond_d
    move-object/from16 v18, v3

    :goto_8
    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/b;

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/a;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    const/16 v0, 0x1c

    int-to-float v7, v0

    const/16 v0, 0x18

    int-to-float v0, v0

    int-to-float v1, v2

    new-instance v6, Lt/Z;

    invoke-direct {v6, v0, v1, v0, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v5, LV1/x0;

    move-object v0, v5

    move-object/from16 v1, v18

    move-object v2, v4

    move-object/from16 v4, p0

    move-object v8, v5

    move-object/from16 v5, p1

    move-object/from16 v16, v6

    move-object/from16 v6, p3

    move/from16 v17, v7

    move-object/from16 v7, p4

    invoke-direct/range {v0 .. v7}, LV1/x0;-><init>(Li0/f;LW1/a;LW1/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;)V

    const v0, 0x1c6f7ec5

    invoke-static {v0, v8, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v3, 0x301b0

    const/16 v4, 0x18

    move-object v5, v10

    move/from16 v10, v17

    move-object/from16 v11, v16

    move v12, v1

    move v13, v2

    move-object v14, v0

    move-object/from16 v15, p6

    move/from16 v16, v3

    move/from16 v17, v4

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move-object v3, v5

    move-object/from16 v6, v18

    :goto_9
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_e

    new-instance v10, LV1/d0;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/d0;-><init>(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final g(ZLV/q;JIFFLJ/p;II)V
    .locals 19

    move/from16 v9, p0

    move-object/from16 v10, p7

    move/from16 v11, p8

    const v0, -0x7c8742ff

    invoke-virtual {v10, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v11, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v10, v9}, LJ/p;->h(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v11

    goto :goto_1

    :cond_1
    move v0, v11

    :goto_1
    or-int/lit8 v0, v0, 0x30

    and-int/lit16 v1, v11, 0x180

    if-nez v1, :cond_4

    and-int/lit8 v1, p9, 0x4

    if-nez v1, :cond_2

    move-wide/from16 v1, p2

    invoke-virtual {v10, v1, v2}, LJ/p;->f(J)Z

    move-result v3

    if-eqz v3, :cond_3

    const/16 v3, 0x100

    goto :goto_2

    :cond_2
    move-wide/from16 v1, p2

    :cond_3
    const/16 v3, 0x80

    :goto_2
    or-int/2addr v0, v3

    goto :goto_3

    :cond_4
    move-wide/from16 v1, p2

    :goto_3
    and-int/lit16 v3, v11, 0xc00

    move/from16 v12, p4

    if-nez v3, :cond_6

    invoke-virtual {v10, v12}, LJ/p;->e(I)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x800

    goto :goto_4

    :cond_5
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v0, v3

    :cond_6
    and-int/lit16 v3, v11, 0x6000

    move/from16 v13, p5

    if-nez v3, :cond_8

    invoke-virtual {v10, v13}, LJ/p;->d(F)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x4000

    goto :goto_5

    :cond_7
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v0, v3

    :cond_8
    const/high16 v3, 0x30000

    and-int/2addr v3, v11

    move/from16 v14, p6

    if-nez v3, :cond_a

    invoke-virtual {v10, v14}, LJ/p;->d(F)Z

    move-result v3

    if-eqz v3, :cond_9

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_9
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v0, v3

    :cond_a
    const v3, 0x12493

    and-int/2addr v3, v0

    const v4, 0x12492

    if-ne v3, v4, :cond_c

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-wide v3, v1

    move-object/from16 v2, p1

    goto/16 :goto_c

    :cond_c
    :goto_7
    invoke-virtual/range {p7 .. p7}, LJ/p;->S()V

    and-int/lit8 v3, v11, 0x1

    if-eqz v3, :cond_f

    invoke-virtual/range {p7 .. p7}, LJ/p;->A()Z

    move-result v3

    if-eqz v3, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    and-int/lit8 v3, p9, 0x4

    if-eqz v3, :cond_e

    and-int/lit16 v0, v0, -0x381

    :cond_e
    move-object/from16 v15, p1

    move-wide/from16 v16, v1

    goto :goto_9

    :cond_f
    :goto_8
    sget-object v3, LV/n;->a:LV/n;

    and-int/lit8 v4, p9, 0x4

    if-eqz v4, :cond_10

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    iget-wide v1, v1, LW1/a;->h:J

    and-int/lit16 v0, v0, -0x381

    :cond_10
    move-wide/from16 v16, v1

    move-object v15, v3

    :goto_9
    invoke-virtual/range {p7 .. p7}, LJ/p;->r()V

    sget-object v1, LU1/m;->a:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LU1/n;

    iget-object v1, v1, LU1/n;->b:LU1/o;

    const v2, 0x492a708b

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    const/4 v8, 0x0

    if-eqz v9, :cond_11

    sget-object v2, LU1/o;->g:LU1/o;

    if-eq v1, v2, :cond_11

    sget-object v1, LV1/C0;->a:LJ/Y0;

    invoke-virtual {v10, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_11

    const/4 v1, 0x1

    goto :goto_a

    :cond_11
    move v1, v8

    :goto_a
    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    if-eqz v1, :cond_12

    const v1, -0x23db2cea

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    shr-int/lit8 v0, v0, 0x3

    const v1, 0xfffe

    and-int v7, v0, v1

    move-object v0, v15

    move-wide/from16 v1, v16

    move/from16 v3, p4

    move/from16 v4, p5

    move/from16 v5, p6

    move-object/from16 v6, p7

    invoke-static/range {v0 .. v7}, LV1/C0;->b(LV/q;JIFFLJ/p;I)V

    invoke-virtual {v10, v8}, LJ/p;->q(Z)V

    goto :goto_b

    :cond_12
    const v1, -0x23d9e691

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const v1, 0x7fffe

    and-int v18, v0, v1

    move/from16 v0, p0

    move-object v1, v15

    move-wide/from16 v2, v16

    move/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v7, p7

    move v9, v8

    move/from16 v8, v18

    invoke-static/range {v0 .. v8}, LV1/C0;->s(ZLV/q;JIFFLJ/p;I)V

    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    :goto_b
    move-object v2, v15

    move-wide/from16 v3, v16

    :goto_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_13

    new-instance v15, LV1/e0;

    move-object v0, v15

    move/from16 v1, p0

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p8

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LV1/e0;-><init>(ZLV/q;JIFFII)V

    iput-object v15, v10, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final h(LJ/p;I)V
    .locals 27

    move-object/from16 v7, p0

    move/from16 v2, p1

    const v0, -0x3220751

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    if-nez v2, :cond_1

    invoke-virtual/range {p0 .. p0}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual/range {p0 .. p0}, LJ/p;->Q()V

    move-object v1, v7

    goto/16 :goto_4

    :cond_1
    :goto_0
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/a;

    sget-object v1, LV/n;->a:LV/n;

    const/16 v3, 0xe

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    const/4 v3, 0x3

    int-to-float v3, v3

    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v1, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    iget-wide v3, v0, LW1/a;->d:J

    const/high16 v5, 0x3f400000    # 0.75f

    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v5, v7, LJ/p;->P:I

    invoke-virtual/range {p0 .. p0}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v7, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p0 .. p0}, LJ/p;->Z()V

    iget-boolean v9, v7, LJ/p;->O:Z

    if-eqz v9, :cond_2

    invoke-virtual {v7, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual/range {p0 .. p0}, LJ/p;->i0()V

    :goto_1
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v7, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v7, LJ/p;->O:Z

    if-nez v6, :cond_3

    invoke-virtual/range {p0 .. p0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    :cond_3
    invoke-static {v5, v7, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v7, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    iget-object v8, v1, LW1/b;->e:LD0/J;

    const/16 v1, 0x8

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v11

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v16

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v9, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v18, 0x0

    const v22, 0xffff7d

    invoke-static/range {v8 .. v22}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    iget-boolean v0, v0, LW1/a;->a:Z

    if-eqz v0, :cond_5

    sget-wide v0, Lc0/u;->b:J

    :goto_2
    move-wide/from16 v25, v0

    goto :goto_3

    :cond_5
    sget-wide v0, Lc0/u;->d:J

    goto :goto_2

    :goto_3
    sget-object v21, LI0/y;->k:LI0/y;

    const/16 v19, 0x0

    const v22, 0x30006

    const-string v0, "E"

    const/4 v1, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v23, 0x0

    const v24, 0xffda

    move-wide/from16 v2, v25

    move-object/from16 v7, v21

    move-object/from16 v21, p0

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    move-object/from16 v1, p0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_4
    invoke-virtual/range {p0 .. p0}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v1, LV1/s0;

    move/from16 v2, p1

    invoke-direct {v1, v2}, LV1/s0;-><init>(I)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_6
    return-void
.end method

.method public static final i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move/from16 v4, p4

    const-string v2, "text"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0x18af087c

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v4, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v4

    goto :goto_1

    :cond_1
    move v2, v4

    :goto_1
    and-int/lit8 v3, p5, 0x2

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x30

    :cond_2
    move-object/from16 v5, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_2

    move-object/from16 v5, p1

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_2

    :cond_4
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v2, v6

    :goto_3
    and-int/lit8 v6, p5, 0x4

    if-eqz v6, :cond_6

    or-int/lit16 v2, v2, 0x180

    :cond_5
    move-object/from16 v7, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v7, v4, 0x180

    if-nez v7, :cond_5

    move-object/from16 v7, p2

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    const/16 v8, 0x100

    goto :goto_4

    :cond_7
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v2, v8

    :goto_5
    and-int/lit16 v8, v2, 0x93

    const/16 v9, 0x92

    if-ne v8, v9, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v8

    if-nez v8, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v2, v5

    move-object v3, v7

    goto/16 :goto_b

    :cond_9
    :goto_6
    if-eqz v3, :cond_a

    sget-object v3, LV/n;->a:LV/n;

    move-object/from16 v27, v3

    goto :goto_7

    :cond_a
    move-object/from16 v27, v5

    :goto_7
    if-eqz v6, :cond_b

    const/4 v3, 0x0

    move-object v5, v3

    goto :goto_8

    :cond_b
    move-object v5, v7

    :goto_8
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "toUpperCase(...)"

    invoke-static {v6, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v6, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW1/b;

    iget-object v15, v6, LW1/b;->d:LD0/J;

    const v6, 0x45d98158

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    if-nez v5, :cond_c

    sget-object v6, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LW1/a;

    iget-wide v6, v6, LW1/a;->d:J

    :goto_9
    move-wide/from16 v22, v6

    goto :goto_a

    :cond_c
    iget-wide v6, v5, Lc0/u;->a:J

    goto :goto_9

    :goto_a
    const/4 v6, 0x0

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    and-int/lit8 v24, v2, 0x70

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v28, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object v2, v3

    move-object/from16 v3, v27

    move-object/from16 v29, v5

    move-wide/from16 v4, v22

    move-object/from16 v22, v28

    move-object/from16 v23, p3

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, v27

    move-object/from16 v3, v29

    :goto_b
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_d

    new-instance v7, LV1/b0;

    move-object v0, v7

    move-object/from16 v1, p0

    move/from16 v4, p4

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LV1/b0;-><init>(Ljava/lang/String;LV/q;Lc0/u;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_d
    return-void
.end method

.method public static final j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V
    .locals 49

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v0, p10

    move/from16 v15, p11

    move/from16 v13, p12

    const-string v1, "text"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "onClick"

    invoke-static {v1, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x3c1a8df6

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v15, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v15

    goto :goto_1

    :cond_1
    move v1, v15

    :goto_1
    and-int/lit8 v5, v15, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v1, v5

    :cond_3
    and-int/lit8 v5, v13, 0x4

    if-eqz v5, :cond_5

    or-int/lit16 v1, v1, 0x180

    :cond_4
    move-object/from16 v7, p2

    goto :goto_4

    :cond_5
    and-int/lit16 v7, v15, 0x180

    if-nez v7, :cond_4

    move-object/from16 v7, p2

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/16 v8, 0x100

    goto :goto_3

    :cond_6
    const/16 v8, 0x80

    :goto_3
    or-int/2addr v1, v8

    :goto_4
    and-int/lit8 v8, v13, 0x8

    if-eqz v8, :cond_8

    or-int/lit16 v1, v1, 0xc00

    :cond_7
    move-object/from16 v9, p3

    goto :goto_6

    :cond_8
    and-int/lit16 v9, v15, 0xc00

    if-nez v9, :cond_7

    move-object/from16 v9, p3

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_9

    const/16 v10, 0x800

    goto :goto_5

    :cond_9
    const/16 v10, 0x400

    :goto_5
    or-int/2addr v1, v10

    :goto_6
    and-int/lit8 v10, v13, 0x10

    if-eqz v10, :cond_b

    or-int/lit16 v1, v1, 0x6000

    :cond_a
    move-object/from16 v11, p4

    goto :goto_8

    :cond_b
    and-int/lit16 v11, v15, 0x6000

    if-nez v11, :cond_a

    move-object/from16 v11, p4

    invoke-virtual {v0, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_c

    const/16 v12, 0x4000

    goto :goto_7

    :cond_c
    const/16 v12, 0x2000

    :goto_7
    or-int/2addr v1, v12

    :goto_8
    and-int/lit8 v12, v13, 0x20

    const/high16 v14, 0x30000

    if-eqz v12, :cond_e

    or-int/2addr v1, v14

    :cond_d
    move/from16 v14, p5

    goto :goto_a

    :cond_e
    and-int/2addr v14, v15

    if-nez v14, :cond_d

    move/from16 v14, p5

    invoke-virtual {v0, v14}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x20000

    goto :goto_9

    :cond_f
    const/high16 v16, 0x10000

    :goto_9
    or-int v1, v1, v16

    :goto_a
    and-int/lit8 v16, v13, 0x40

    const/high16 v17, 0x180000

    if-eqz v16, :cond_10

    or-int v1, v1, v17

    move/from16 v4, p6

    goto :goto_c

    :cond_10
    and-int v17, v15, v17

    move/from16 v4, p6

    if-nez v17, :cond_12

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v18

    if-eqz v18, :cond_11

    const/high16 v18, 0x100000

    goto :goto_b

    :cond_11
    const/high16 v18, 0x80000

    :goto_b
    or-int v1, v1, v18

    :cond_12
    :goto_c
    and-int/lit16 v6, v13, 0x80

    const/high16 v19, 0xc00000

    if-eqz v6, :cond_13

    or-int v1, v1, v19

    move/from16 v2, p7

    goto :goto_e

    :cond_13
    and-int v19, v15, v19

    move/from16 v2, p7

    if-nez v19, :cond_15

    invoke-virtual {v0, v2}, LJ/p;->h(Z)Z

    move-result v19

    if-eqz v19, :cond_14

    const/high16 v19, 0x800000

    goto :goto_d

    :cond_14
    const/high16 v19, 0x400000

    :goto_d
    or-int v1, v1, v19

    :cond_15
    :goto_e
    and-int/lit16 v2, v13, 0x100

    const/high16 v19, 0x6000000

    if-eqz v2, :cond_16

    or-int v1, v1, v19

    move/from16 v3, p8

    goto :goto_10

    :cond_16
    and-int v19, v15, v19

    move/from16 v3, p8

    if-nez v19, :cond_18

    invoke-virtual {v0, v3}, LJ/p;->h(Z)Z

    move-result v19

    if-eqz v19, :cond_17

    const/high16 v19, 0x4000000

    goto :goto_f

    :cond_17
    const/high16 v19, 0x2000000

    :goto_f
    or-int v1, v1, v19

    :cond_18
    :goto_10
    and-int/lit16 v3, v13, 0x200

    const/high16 v19, 0x30000000

    if-eqz v3, :cond_1a

    or-int v1, v1, v19

    move/from16 v4, p9

    :cond_19
    :goto_11
    move/from16 v25, v1

    goto :goto_13

    :cond_1a
    and-int v19, v15, v19

    move/from16 v4, p9

    if-nez v19, :cond_19

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v19

    if-eqz v19, :cond_1b

    const/high16 v19, 0x20000000

    goto :goto_12

    :cond_1b
    const/high16 v19, 0x10000000

    :goto_12
    or-int v1, v1, v19

    goto :goto_11

    :goto_13
    const v1, 0x12492493

    and-int v1, v25, v1

    const v4, 0x12492492

    if-ne v1, v4, :cond_1d

    invoke-virtual/range {p10 .. p10}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_14

    :cond_1c
    invoke-virtual/range {p10 .. p10}, LJ/p;->Q()V

    move/from16 v8, p7

    move/from16 v10, p9

    move-object v1, v0

    move-object v3, v7

    move-object v4, v9

    move-object v5, v11

    move v6, v14

    move/from16 v7, p6

    move/from16 v9, p8

    goto/16 :goto_33

    :cond_1d
    :goto_14
    sget-object v4, LV/n;->a:LV/n;

    if-eqz v5, :cond_1e

    move-object v7, v4

    :cond_1e
    const/4 v1, 0x0

    if-eqz v8, :cond_1f

    move-object/from16 v26, v1

    goto :goto_15

    :cond_1f
    move-object/from16 v26, v9

    :goto_15
    if-eqz v10, :cond_20

    move-object/from16 v27, v1

    goto :goto_16

    :cond_20
    move-object/from16 v27, v11

    :goto_16
    if-eqz v12, :cond_21

    const/16 v28, 0x0

    goto :goto_17

    :cond_21
    move/from16 v28, v14

    :goto_17
    if-eqz v16, :cond_22

    const/16 v29, 0x0

    goto :goto_18

    :cond_22
    move/from16 v29, p6

    :goto_18
    const/4 v14, 0x1

    if-eqz v6, :cond_23

    move/from16 v30, v14

    goto :goto_19

    :cond_23
    move/from16 v30, p7

    :goto_19
    if-eqz v2, :cond_24

    const/16 v31, 0x0

    goto :goto_1a

    :cond_24
    move/from16 v31, p8

    :goto_1a
    if-eqz v3, :cond_25

    const/16 v32, 0x0

    goto :goto_1b

    :cond_25
    move/from16 v32, p9

    :goto_1b
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    if-eqz v31, :cond_26

    const/16 v3, 0x14

    int-to-float v3, v3

    goto :goto_1c

    :cond_26
    const/16 v3, 0x10

    int-to-float v5, v3

    move v3, v5

    :goto_1c
    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    if-eqz v28, :cond_29

    if-eqz v29, :cond_27

    iget-wide v5, v1, LW1/a;->b:J

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    iget-wide v9, v1, LW1/a;->b:J

    invoke-direct {v5, v9, v10}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v5}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_1d

    :cond_27
    iget-wide v5, v1, LW1/a;->h:J

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    iget-wide v9, v1, LW1/a;->i:J

    invoke-direct {v5, v9, v10}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v5}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    :goto_1d
    new-instance v6, Lc0/C;

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const-wide v19, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 p2, v6

    move-object/from16 p3, v5

    move-object/from16 p4, v12

    move-wide/from16 p5, v8

    move-wide/from16 p7, v19

    move/from16 p9, v10

    invoke-direct/range {p2 .. p9}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    if-eqz v29, :cond_28

    iget-boolean v1, v1, LW1/a;->a:Z

    if-eqz v1, :cond_28

    const-wide v8, 0xff141416L

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    goto :goto_1e

    :cond_28
    sget-wide v8, Lc0/u;->d:J

    :goto_1e
    move-wide v9, v8

    goto/16 :goto_20

    :cond_29
    if-eqz v29, :cond_2a

    iget-wide v5, v1, LW1/a;->j:J

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    iget-wide v9, v1, LW1/a;->j:J

    invoke-direct {v5, v9, v10}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v5}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    new-instance v6, Lc0/C;

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const-wide v19, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 p2, v6

    move-object/from16 p3, v5

    move-object/from16 p4, v12

    move-wide/from16 p5, v8

    move-wide/from16 p7, v19

    move/from16 p9, v10

    invoke-direct/range {p2 .. p9}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    iget-wide v8, v1, LW1/a;->h:J

    goto :goto_1e

    :cond_2a
    iget-boolean v5, v1, LW1/a;->a:Z

    if-eqz v5, :cond_2b

    sget-wide v5, Lc0/u;->d:J

    const v8, 0x3e0f5c29    # 0.14f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v8

    new-instance v10, Lc0/u;

    invoke-direct {v10, v8, v9}, Lc0/u;-><init>(J)V

    const v8, 0x3d75c28f    # 0.06f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v8}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    new-instance v6, Lc0/C;

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const-wide v19, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 p2, v6

    move-object/from16 p3, v5

    move-object/from16 p4, v12

    move-wide/from16 p5, v8

    move-wide/from16 p7, v19

    move/from16 p9, v10

    invoke-direct/range {p2 .. p9}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    goto :goto_1f

    :cond_2b
    sget-wide v5, Lc0/u;->d:J

    const v8, 0x3f6147ae    # 0.88f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v8

    new-instance v10, Lc0/u;

    invoke-direct {v10, v8, v9}, Lc0/u;-><init>(J)V

    const v8, 0x3f051eb8    # 0.52f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v8}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    new-instance v6, Lc0/C;

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const-wide v19, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 p2, v6

    move-object/from16 p3, v5

    move-object/from16 p4, v12

    move-wide/from16 p5, v8

    move-wide/from16 p7, v19

    move/from16 p9, v10

    invoke-direct/range {p2 .. p9}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    :goto_1f
    iget-wide v8, v1, LW1/a;->b:J

    goto/16 :goto_1e

    :goto_20
    const/16 v12, 0xc

    if-eqz v31, :cond_2c

    const/16 v1, 0x16

    int-to-float v1, v1

    goto :goto_21

    :cond_2c
    if-eqz v32, :cond_2d

    int-to-float v1, v12

    goto :goto_21

    :cond_2d
    const/16 v1, 0x10

    int-to-float v5, v1

    move v1, v5

    :goto_21
    const/16 v5, 0xa

    const/16 v8, 0xe

    const/16 v12, 0x8

    if-eqz v31, :cond_2e

    int-to-float v11, v8

    goto :goto_22

    :cond_2e
    if-eqz v32, :cond_2f

    int-to-float v11, v12

    goto :goto_22

    :cond_2f
    int-to-float v11, v5

    :goto_22
    if-eqz v30, :cond_30

    const/high16 v19, 0x3f800000    # 1.0f

    :goto_23
    move/from16 v8, v19

    goto :goto_24

    :cond_30
    const v19, 0x3ee66666    # 0.45f

    goto :goto_23

    :goto_24
    invoke-static {v7, v8}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object v8

    if-eqz v28, :cond_31

    :goto_25
    int-to-float v5, v5

    goto :goto_26

    :cond_31
    const/4 v5, 0x4

    goto :goto_25

    :goto_26
    const/16 v12, 0x18

    invoke-static {v8, v5, v3, v12}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v5

    invoke-static {v5, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    invoke-static {v5, v6}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v5

    int-to-float v6, v14

    const v8, -0x4283be56

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    if-eqz v28, :cond_32

    new-instance v8, Lc0/S;

    sget-wide v14, Lc0/u;->d:J

    const v12, 0x3e3851ec    # 0.18f

    invoke-static {v12, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v14

    invoke-direct {v8, v14, v15}, Lc0/S;-><init>(J)V

    :goto_27
    const/4 v12, 0x0

    goto :goto_28

    :cond_32
    invoke-static/range {p10 .. p10}, LW1/c;->e(LJ/p;)Lc0/C;

    move-result-object v8

    goto :goto_27

    :goto_28
    invoke-virtual {v0, v12}, LJ/p;->q(Z)V

    invoke-static {v5, v6, v8, v3}, Ld1/S;->e(LV/q;FLc0/p;Lx/d;)LV/q;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x6

    move-object/from16 p2, v3

    move/from16 p3, v30

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, p1

    move/from16 p7, v8

    invoke-static/range {p2 .. p7}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    invoke-static {v3, v1, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    const/4 v5, 0x0

    invoke-static {v3, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v5, v0, LJ/p;->P:I

    invoke-virtual/range {p10 .. p10}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p10 .. p10}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_33

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_29

    :cond_33
    invoke-virtual/range {p10 .. p10}, LJ/p;->i0()V

    :goto_29
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v0, LJ/p;->O:Z

    if-nez v12, :cond_34

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_35

    :cond_34
    invoke-static {v5, v0, v5, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_35
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, LV/b;->n:LV/h;

    const/16 v12, 0x8

    int-to-float v12, v12

    invoke-static {v12}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    const/16 v14, 0x36

    invoke-static {v12, v1, v0, v14}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v12, v0, LJ/p;->P:I

    invoke-virtual/range {p10 .. p10}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v15

    invoke-virtual/range {p10 .. p10}, LJ/p;->Z()V

    move-object/from16 v23, v7

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_36

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_2a

    :cond_36
    invoke-virtual/range {p10 .. p10}, LJ/p;->i0()V

    :goto_2a
    invoke-static {v11, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v0, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_37

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_38

    :cond_37
    invoke-static {v12, v0, v12, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_38
    invoke-static {v5, v0, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0x67aa81b7

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    if-eqz v26, :cond_3a

    if-eqz v31, :cond_39

    const/16 v1, 0x12

    :goto_2b
    int-to-float v1, v1

    goto :goto_2c

    :cond_39
    const/16 v1, 0x10

    goto :goto_2b

    :goto_2c
    invoke-static {v4, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    shr-int/lit8 v3, v25, 0x9

    const/16 v8, 0xe

    and-int/2addr v3, v8

    or-int/lit8 v3, v3, 0x30

    const/4 v5, 0x0

    move-object/from16 p2, v26

    move-object/from16 p3, v5

    move-object/from16 p4, v1

    move-wide/from16 p5, v9

    move-object/from16 p7, p10

    move/from16 p8, v3

    invoke-static/range {p2 .. p8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :goto_2d
    const/4 v3, 0x0

    goto :goto_2e

    :cond_3a
    const/16 v8, 0xe

    goto :goto_2d

    :goto_2e
    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    iget-object v1, v2, LW1/b;->l:LD0/J;

    if-eqz v31, :cond_3b

    const-wide/high16 v5, 0x402d000000000000L    # 14.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v5

    :goto_2f
    move-wide/from16 v36, v5

    goto :goto_30

    :cond_3b
    const/16 v2, 0xd

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v5

    goto :goto_2f

    :goto_30
    sget-object v38, LI0/y;->j:LI0/y;

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v34, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const-wide/16 v43, 0x0

    const v47, 0xfffff9

    move-object/from16 v33, v1

    invoke-static/range {v33 .. v47}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    and-int/lit8 v22, v25, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    const-wide/16 v5, 0x0

    move-object v2, v4

    move-wide v4, v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v33, v23

    const/4 v11, 0x0

    move/from16 v34, v8

    move-object v8, v11

    const-wide/16 v11, 0x0

    move-wide v14, v9

    move-wide v9, v11

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v35, 0xc

    const-wide/16 v23, 0x0

    move-wide/from16 p2, v14

    const/4 v15, 0x1

    move-wide/from16 v13, v23

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x1

    const/16 v23, 0xc00

    const v24, 0xdffa

    move-object/from16 v0, p0

    move-object/from16 v48, v2

    move-wide/from16 v2, p2

    move-object/from16 v21, p10

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v0, 0x67aaa5cc

    move-object/from16 v1, p10

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    if-eqz v27, :cond_3d

    const v0, 0x3f4ccccd    # 0.8f

    move-wide/from16 v8, p2

    invoke-static {v0, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v2

    if-eqz v31, :cond_3c

    const/16 v0, 0x11

    :goto_31
    int-to-float v0, v0

    move-object/from16 v4, v48

    goto :goto_32

    :cond_3c
    const/16 v0, 0xf

    goto :goto_31

    :goto_32
    invoke-static {v4, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    shr-int/lit8 v4, v25, 0xc

    and-int/lit8 v4, v4, 0xe

    or-int/lit8 v4, v4, 0x30

    const/4 v5, 0x0

    move-object/from16 p2, v27

    move-object/from16 p3, v5

    move-object/from16 p4, v0

    move-wide/from16 p5, v2

    move-object/from16 p7, p10

    move/from16 p8, v4

    invoke-static/range {p2 .. p8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :cond_3d
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    move-object/from16 v4, v26

    move-object/from16 v5, v27

    move/from16 v6, v28

    move/from16 v7, v29

    move/from16 v8, v30

    move/from16 v9, v31

    move/from16 v10, v32

    move-object/from16 v3, v33

    :goto_33
    invoke-virtual/range {p10 .. p10}, LJ/p;->u()LJ/s0;

    move-result-object v13

    if-eqz v13, :cond_3e

    new-instance v14, LV1/v0;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v11, p11

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, LV1/v0;-><init>(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZII)V

    iput-object v14, v13, LJ/s0;->d:LD2/e;

    :cond_3e
    return-void
.end method

.method public static final k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V
    .locals 23

    move-object/from16 v6, p1

    move/from16 v7, p6

    move-object/from16 v15, p10

    move/from16 v14, p11

    move/from16 v13, p12

    const-string v0, "onClick"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x6fc21af8

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v15, v11}, LJ/p;->g(Ljava/lang/Object;)Z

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

    if-nez v1, :cond_3

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    or-int/lit16 v0, v0, 0x180

    and-int/lit16 v1, v14, 0xc00

    move-object/from16 v12, p3

    if-nez v1, :cond_5

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x800

    goto :goto_3

    :cond_4
    const/16 v1, 0x400

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, v13, 0x10

    if-eqz v1, :cond_7

    or-int/lit16 v0, v0, 0x6000

    :cond_6
    move/from16 v2, p4

    goto :goto_5

    :cond_7
    and-int/lit16 v2, v14, 0x6000

    if-nez v2, :cond_6

    move/from16 v2, p4

    invoke-virtual {v15, v2}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_4

    :cond_8
    const/16 v3, 0x2000

    :goto_4
    or-int/2addr v0, v3

    :goto_5
    and-int/lit8 v3, v13, 0x20

    const/high16 v4, 0x30000

    if-eqz v3, :cond_a

    or-int/2addr v0, v4

    :cond_9
    move/from16 v4, p5

    goto :goto_7

    :cond_a
    and-int/2addr v4, v14

    if-nez v4, :cond_9

    move/from16 v4, p5

    invoke-virtual {v15, v4}, LJ/p;->h(Z)Z

    move-result v5

    if-eqz v5, :cond_b

    const/high16 v5, 0x20000

    goto :goto_6

    :cond_b
    const/high16 v5, 0x10000

    :goto_6
    or-int/2addr v0, v5

    :goto_7
    const/high16 v5, 0x180000

    and-int/2addr v5, v14

    if-nez v5, :cond_d

    invoke-virtual {v15, v7}, LJ/p;->d(F)Z

    move-result v5

    if-eqz v5, :cond_c

    const/high16 v5, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v5, 0x80000

    :goto_8
    or-int/2addr v0, v5

    :cond_d
    and-int/lit16 v5, v13, 0x80

    const/high16 v8, 0xc00000

    if-eqz v5, :cond_f

    or-int/2addr v0, v8

    :cond_e
    move/from16 v8, p7

    goto :goto_a

    :cond_f
    and-int/2addr v8, v14

    if-nez v8, :cond_e

    move/from16 v8, p7

    invoke-virtual {v15, v8}, LJ/p;->d(F)Z

    move-result v9

    if-eqz v9, :cond_10

    const/high16 v9, 0x800000

    goto :goto_9

    :cond_10
    const/high16 v9, 0x400000

    :goto_9
    or-int/2addr v0, v9

    :goto_a
    and-int/lit16 v9, v13, 0x100

    const/high16 v10, 0x6000000

    if-eqz v9, :cond_12

    or-int/2addr v0, v10

    :cond_11
    move-object/from16 v10, p8

    goto :goto_c

    :cond_12
    and-int/2addr v10, v14

    if-nez v10, :cond_11

    move-object/from16 v10, p8

    invoke-virtual {v15, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_13

    const/high16 v16, 0x4000000

    goto :goto_b

    :cond_13
    const/high16 v16, 0x2000000

    :goto_b
    or-int v0, v0, v16

    :goto_c
    and-int/lit16 v2, v13, 0x200

    const/high16 v16, 0x30000000

    if-eqz v2, :cond_15

    or-int v0, v0, v16

    move/from16 v4, p9

    :cond_14
    :goto_d
    move/from16 v16, v0

    goto :goto_f

    :cond_15
    and-int v16, v14, v16

    move/from16 v4, p9

    if-nez v16, :cond_14

    invoke-virtual {v15, v4}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_16

    const/high16 v16, 0x20000000

    goto :goto_e

    :cond_16
    const/high16 v16, 0x10000000

    :goto_e
    or-int v0, v0, v16

    goto :goto_d

    :goto_f
    const v0, 0x12492493

    and-int v0, v16, v0

    const v4, 0x12492492

    if-ne v0, v4, :cond_18

    invoke-virtual/range {p10 .. p10}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_10

    :cond_17
    invoke-virtual/range {p10 .. p10}, LJ/p;->Q()V

    move-object/from16 v3, p2

    move/from16 v5, p4

    move/from16 v6, p5

    move-object v9, v10

    move/from16 v10, p9

    goto/16 :goto_1b

    :cond_18
    :goto_10
    sget-object v4, LV/n;->a:LV/n;

    if-eqz v1, :cond_19

    const/16 v17, 0x0

    goto :goto_11

    :cond_19
    move/from16 v17, p4

    :goto_11
    if-eqz v3, :cond_1a

    const/16 v18, 0x1

    goto :goto_12

    :cond_1a
    move/from16 v18, p5

    :goto_12
    if-eqz v5, :cond_1b

    const/16 v3, 0x14

    int-to-float v3, v3

    move v8, v3

    :cond_1b
    if-eqz v9, :cond_1c

    const/4 v3, 0x0

    move-object v10, v3

    :cond_1c
    if-eqz v2, :cond_1d

    const/16 v19, 0x1

    goto :goto_13

    :cond_1d
    move/from16 v19, p9

    :goto_13
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v3, Lx/e;->a:Lx/d;

    if-eqz v10, :cond_1e

    iget-wide v0, v10, Lc0/u;->a:J

    :goto_14
    move-wide/from16 v20, v0

    goto :goto_15

    :cond_1e
    if-eqz v17, :cond_1f

    iget-wide v0, v2, LW1/a;->h:J

    goto :goto_14

    :cond_1f
    iget-wide v0, v2, LW1/a;->b:J

    goto :goto_14

    :goto_15
    invoke-static {v4, v7}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    const v1, 0x2411ad89

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    if-eqz v19, :cond_21

    const/4 v1, 0x3

    int-to-float v1, v1

    const/16 v5, 0x18

    invoke-static {v0, v1, v3, v5}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v0

    invoke-static {v0, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    iget-boolean v1, v2, LW1/a;->a:Z

    if-eqz v1, :cond_20

    move-object/from16 p5, v3

    sget-wide v2, Lc0/u;->d:J

    const v1, 0x3e051eb8    # 0.13f

    invoke-static {v1, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v5

    new-instance v1, Lc0/u;

    invoke-direct {v1, v5, v6}, Lc0/u;-><init>(J)V

    const v5, 0x3d4ccccd    # 0.05f

    invoke-static {v5, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    new-instance v5, Lc0/u;

    invoke-direct {v5, v2, v3}, Lc0/u;-><init>(J)V

    filled-new-array {v1, v5}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-static {v1, v2, v3}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v1

    goto :goto_16

    :cond_20
    move-object/from16 p5, v3

    sget-wide v1, Lc0/u;->d:J

    const v3, 0x3f6b851f    # 0.92f

    invoke-static {v3, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v5

    new-instance v3, Lc0/u;

    invoke-direct {v3, v5, v6}, Lc0/u;-><init>(J)V

    const v5, 0x3f0ccccd    # 0.55f

    invoke-static {v5, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance v5, Lc0/u;

    invoke-direct {v5, v1, v2}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v5}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-static {v1, v2, v3}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v1

    :goto_16
    invoke-static {v0, v1}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v0

    const/4 v1, 0x1

    int-to-float v2, v1

    invoke-static/range {p10 .. p10}, LW1/c;->e(LJ/p;)Lc0/C;

    move-result-object v3

    move-object/from16 v5, p5

    invoke-static {v0, v2, v3, v5}, Ld1/S;->e(LV/q;FLc0/p;Lx/d;)LV/q;

    move-result-object v0

    :goto_17
    const/4 v2, 0x0

    goto :goto_18

    :cond_21
    move-object v5, v3

    const/4 v1, 0x1

    invoke-static {v0, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    goto :goto_17

    :goto_18
    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    if-eqz v18, :cond_22

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_19

    :cond_22
    const v3, 0x3ecccccd    # 0.4f

    :goto_19
    invoke-static {v0, v3}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object v0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    move v9, v2

    move v2, v1

    move/from16 v1, v18

    move-object v2, v3

    move-object v3, v5

    move-object v5, v4

    move-object/from16 v4, p1

    move-object/from16 v22, v5

    move v5, v6

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->h:LV/i;

    invoke-static {v1, v9}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v2, v15, LJ/p;->P:I

    invoke-virtual/range {p10 .. p10}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p10 .. p10}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_23

    invoke-virtual {v15, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_1a

    :cond_23
    invoke-virtual/range {p10 .. p10}, LJ/p;->i0()V

    :goto_1a
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_24

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_25

    :cond_24
    invoke-static {v2, v15, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_25
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v0, v22

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    and-int/lit8 v2, v16, 0xe

    shr-int/lit8 v3, v16, 0x6

    and-int/lit8 v3, v3, 0x70

    or-int/2addr v2, v3

    move v3, v8

    move-object/from16 v8, p0

    move-object/from16 v9, p3

    move-object v4, v10

    move-object v10, v1

    move-wide/from16 v11, v20

    move-object/from16 v13, p10

    move v14, v2

    invoke-static/range {v8 .. v14}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    move v8, v3

    move-object v9, v4

    move/from16 v5, v17

    move/from16 v6, v18

    move/from16 v10, v19

    move-object v3, v0

    :goto_1b
    invoke-virtual/range {p10 .. p10}, LJ/p;->u()LJ/s0;

    move-result-object v13

    if-eqz v13, :cond_26

    new-instance v14, LV1/w0;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move/from16 v7, p6

    move/from16 v11, p11

    move/from16 v12, p12

    invoke-direct/range {v0 .. v12}, LV1/w0;-><init>(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZII)V

    iput-object v14, v13, LJ/s0;->d:LD2/e;

    :cond_26
    return-void
.end method

.method public static final l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v6, p5

    move-object/from16 v0, p6

    move/from16 v7, p7

    const v2, -0x27c84586

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v7, 0x6

    const/4 v3, 0x2

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int/2addr v2, v7

    goto :goto_1

    :cond_1
    move v2, v7

    :goto_1
    and-int/lit8 v4, p8, 0x2

    if-eqz v4, :cond_3

    or-int/lit8 v2, v2, 0x30

    :cond_2
    move/from16 v5, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v5, v7, 0x30

    if-nez v5, :cond_2

    move/from16 v5, p1

    invoke-virtual {v0, v5}, LJ/p;->d(F)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x20

    goto :goto_2

    :cond_4
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v2, v8

    :goto_3
    and-int/lit8 v8, p8, 0x4

    if-eqz v8, :cond_6

    or-int/lit16 v2, v2, 0x180

    :cond_5
    move-object/from16 v9, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v9, v7, 0x180

    if-nez v9, :cond_5

    move-object/from16 v9, p2

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    const/16 v10, 0x100

    goto :goto_4

    :cond_7
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v2, v10

    :goto_5
    and-int/lit8 v10, p8, 0x8

    if-eqz v10, :cond_9

    or-int/lit16 v2, v2, 0xc00

    :cond_8
    move/from16 v11, p3

    goto :goto_7

    :cond_9
    and-int/lit16 v11, v7, 0xc00

    if-nez v11, :cond_8

    move/from16 v11, p3

    invoke-virtual {v0, v11}, LJ/p;->d(F)Z

    move-result v12

    if-eqz v12, :cond_a

    const/16 v12, 0x800

    goto :goto_6

    :cond_a
    const/16 v12, 0x400

    :goto_6
    or-int/2addr v2, v12

    :goto_7
    const/high16 v12, 0x30000

    and-int/2addr v12, v7

    if-nez v12, :cond_c

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_b

    const/high16 v12, 0x20000

    goto :goto_8

    :cond_b
    const/high16 v12, 0x10000

    :goto_8
    or-int/2addr v2, v12

    :cond_c
    const v12, 0x10493

    and-int/2addr v12, v2

    const v13, 0x10492

    if-ne v12, v13, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v12

    if-nez v12, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move v2, v5

    move-object v3, v9

    move v4, v11

    move/from16 v5, p4

    goto/16 :goto_13

    :cond_e
    :goto_9
    if-eqz v4, :cond_f

    const/16 v4, 0x1c

    int-to-float v4, v4

    goto :goto_a

    :cond_f
    move v4, v5

    :goto_a
    if-eqz v8, :cond_10

    const/16 v5, 0x14

    int-to-float v5, v5

    new-instance v8, Lt/Z;

    invoke-direct {v8, v5, v5, v5, v5}, Lt/Z;-><init>(FFFF)V

    goto :goto_b

    :cond_10
    move-object v8, v9

    :goto_b
    if-eqz v10, :cond_11

    const/16 v5, 0xa

    int-to-float v5, v5

    move v11, v5

    :cond_11
    and-int/lit8 v5, p8, 0x10

    if-eqz v5, :cond_12

    const/high16 v5, 0x3f800000    # 1.0f

    goto :goto_c

    :cond_12
    move/from16 v5, p4

    :goto_c
    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v9

    sget-object v10, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v10}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LW1/a;

    sget-object v12, LU1/m;->a:LJ/Y0;

    invoke-virtual {v0, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LU1/n;

    iget-object v12, v12, LU1/n;->b:LU1/o;

    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    const/4 v15, 0x0

    const/4 v14, 0x1

    if-eqz v12, :cond_15

    if-eq v12, v14, :cond_14

    if-ne v12, v3, :cond_13

    int-to-float v3, v15

    :goto_d
    move v13, v3

    goto :goto_e

    :cond_13
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_14
    const v3, 0x3ee66666    # 0.45f

    mul-float/2addr v3, v11

    goto :goto_d

    :cond_15
    move v13, v11

    :goto_e
    int-to-float v3, v15

    invoke-static {v13, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v12

    sget-object v16, LV/n;->a:LV/n;

    if-lez v12, :cond_17

    sget-wide v14, Lc0/u;->b:J

    const v12, 0x3eb33333    # 0.35f

    invoke-static {v12, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v17

    invoke-static {v12, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v19

    invoke-static {v13, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v3

    if-gtz v3, :cond_16

    const/4 v3, 0x1

    goto :goto_f

    :cond_16
    new-instance v3, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;

    const/4 v15, 0x0

    move-object v12, v3

    move-object/from16 p3, v3

    const/4 v3, 0x1

    move-object v14, v9

    move-wide/from16 v16, v17

    move-wide/from16 v18, v19

    invoke-direct/range {v12 .. v19}, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;-><init>(FLc0/P;ZJJ)V

    move-object/from16 v16, p3

    :goto_f
    move-object/from16 v12, v16

    goto :goto_10

    :cond_17
    move v3, v14

    goto :goto_f

    :goto_10
    invoke-interface {v1, v12}, LV/q;->c(LV/q;)LV/q;

    move-result-object v12

    invoke-static {v12, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v12

    iget-boolean v10, v10, LW1/a;->a:Z

    const v13, 0x3f5c28f6    # 0.86f

    if-eqz v10, :cond_18

    const-wide v14, 0xff2f3035L

    invoke-static {v14, v15}, Lc0/p;->d(J)J

    move-result-wide v14

    invoke-static {v13, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v13

    new-instance v10, Lc0/u;

    invoke-direct {v10, v13, v14}, Lc0/u;-><init>(J)V

    const-wide v13, 0xff1b1b1fL

    invoke-static {v13, v14}, Lc0/p;->d(J)J

    move-result-wide v13

    const v15, 0x3f428f5c    # 0.76f

    invoke-static {v15, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v13

    new-instance v15, Lc0/u;

    invoke-direct {v15, v13, v14}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v15}, [Lc0/u;

    move-result-object v10

    invoke-static {v10}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    new-instance v10, Lc0/C;

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/4 v15, 0x0

    const-wide v18, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object v13, v10

    invoke-direct/range {v13 .. v20}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    goto :goto_11

    :cond_18
    sget-wide v14, Lc0/u;->d:J

    invoke-static {v13, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v13

    new-instance v10, Lc0/u;

    invoke-direct {v10, v13, v14}, Lc0/u;-><init>(J)V

    const-wide v13, 0xfff7f6f2L

    invoke-static {v13, v14}, Lc0/p;->d(J)J

    move-result-wide v13

    const v15, 0x3f1eb852    # 0.62f

    invoke-static {v15, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v13

    new-instance v15, Lc0/u;

    invoke-direct {v15, v13, v14}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v15}, [Lc0/u;

    move-result-object v10

    invoke-static {v10}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v14

    new-instance v10, Lc0/C;

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/4 v15, 0x0

    const-wide v18, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object v13, v10

    invoke-direct/range {v13 .. v20}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    :goto_11
    invoke-static {v12, v10}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v10

    int-to-float v12, v3

    invoke-static/range {p6 .. p6}, LW1/c;->e(LJ/p;)Lc0/C;

    move-result-object v13

    invoke-static {v10, v12, v13, v9}, Ld1/S;->e(LV/q;FLc0/p;Lx/d;)LV/q;

    move-result-object v9

    invoke-static {v9, v8}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v9

    shr-int/lit8 v2, v2, 0x6

    and-int/lit16 v2, v2, 0x1c00

    sget-object v10, LV/b;->d:LV/i;

    const/4 v12, 0x0

    invoke-static {v10, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v12, v0, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v0, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v14, Lu0/k;->c:Lu0/j;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v15, v0, LJ/p;->O:Z

    if-eqz v15, :cond_19

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_12

    :cond_19
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_12
    sget-object v14, Lu0/j;->f:Lu0/h;

    invoke-static {v14, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v0, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v0, LJ/p;->O:Z

    if-nez v13, :cond_1a

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_1b

    :cond_1a
    invoke-static {v12, v0, v12, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    shr-int/lit8 v2, v2, 0x6

    and-int/lit8 v2, v2, 0x70

    or-int/lit8 v2, v2, 0x6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v6, v9, v0, v2}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    move v2, v4

    move-object v3, v8

    move v4, v11

    :goto_13
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1c

    new-instance v10, LV1/u0;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v6, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/u0;-><init>(LV/q;FLt/Z;FFLR/a;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1c
    return-void
.end method

.method public static final m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V
    .locals 31

    move/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v0, p6

    move/from16 v11, p7

    const/4 v12, 0x0

    const/16 v2, 0x10

    const/16 v13, 0x20

    const/4 v14, 0x6

    const/4 v15, 0x1

    const-string v3, "onChange"

    invoke-static {v3, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v3, 0x6a83e34c

    invoke-virtual {v0, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v11, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->d(F)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v11

    goto :goto_1

    :cond_1
    move v3, v11

    :goto_1
    and-int/lit8 v4, v11, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    move v4, v13

    goto :goto_2

    :cond_2
    move v4, v2

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v11, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v0, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_5
    and-int/lit16 v4, v11, 0xc00

    if-nez v4, :cond_8

    and-int/lit8 v4, p8, 0x8

    if-nez v4, :cond_6

    move-object/from16 v4, p3

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    const/16 v5, 0x800

    goto :goto_4

    :cond_6
    move-object/from16 v4, p3

    :cond_7
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v3, v5

    goto :goto_5

    :cond_8
    move-object/from16 v4, p3

    :goto_5
    and-int/lit8 v5, p8, 0x10

    if-eqz v5, :cond_a

    or-int/lit16 v3, v3, 0x6000

    :cond_9
    move/from16 v8, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v8, v11, 0x6000

    if-nez v8, :cond_9

    move/from16 v8, p4

    invoke-virtual {v0, v8}, LJ/p;->h(Z)Z

    move-result v17

    if-eqz v17, :cond_b

    const/16 v17, 0x4000

    goto :goto_6

    :cond_b
    const/16 v17, 0x2000

    :goto_6
    or-int v3, v3, v17

    :goto_7
    and-int/lit8 v17, p8, 0x20

    const/high16 v18, 0x30000

    if-eqz v17, :cond_c

    or-int v3, v3, v18

    move/from16 v14, p5

    goto :goto_9

    :cond_c
    and-int v18, v11, v18

    move/from16 v14, p5

    if-nez v18, :cond_e

    invoke-virtual {v0, v14}, LJ/p;->d(F)Z

    move-result v19

    if-eqz v19, :cond_d

    const/high16 v19, 0x20000

    goto :goto_8

    :cond_d
    const/high16 v19, 0x10000

    :goto_8
    or-int v3, v3, v19

    :cond_e
    :goto_9
    const v19, 0x12493

    and-int v7, v3, v19

    const v13, 0x12492

    if-ne v7, v13, :cond_10

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_f

    goto :goto_a

    :cond_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move v5, v8

    move v6, v14

    goto/16 :goto_1d

    :cond_10
    :goto_a
    invoke-virtual/range {p6 .. p6}, LJ/p;->S()V

    and-int/lit8 v7, v11, 0x1

    const/high16 v13, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    if-eqz v7, :cond_13

    invoke-virtual/range {p6 .. p6}, LJ/p;->A()Z

    move-result v7

    if-eqz v7, :cond_11

    goto :goto_b

    :cond_11
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    and-int/lit8 v5, p8, 0x8

    if-eqz v5, :cond_12

    and-int/lit16 v3, v3, -0x1c01

    :cond_12
    move v7, v3

    move/from16 v17, v8

    move v8, v14

    move-object v14, v4

    goto :goto_c

    :cond_13
    :goto_b
    and-int/lit8 v7, p8, 0x8

    if-eqz v7, :cond_14

    new-instance v4, LK2/a;

    invoke-direct {v4, v6, v13}, LK2/a;-><init>(FF)V

    and-int/lit16 v3, v3, -0x1c01

    :cond_14
    if-eqz v5, :cond_15

    move v8, v15

    :cond_15
    if-eqz v17, :cond_12

    const/16 v5, 0x1e

    int-to-float v5, v5

    move v7, v3

    move-object v14, v4

    move/from16 v17, v8

    move v8, v5

    :goto_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->r()V

    sget-object v3, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LW1/a;

    const v3, -0x4c515d79

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v3, v4, :cond_16

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    sget-object v15, LJ/W;->i:LJ/W;

    invoke-static {v3, v15}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v3

    invoke-virtual {v0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v15, v3

    check-cast v15, LJ/c0;

    invoke-virtual {v0, v12}, LJ/p;->q(Z)V

    sget-object v3, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v0, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP0/b;

    int-to-float v2, v2

    invoke-interface {v3, v2}, LP0/b;->E(F)F

    move-result v3

    iget v2, v14, LK2/a;->a:F

    sub-float v2, v1, v2

    iget v12, v14, LK2/a;->b:F

    iget v6, v14, LK2/a;->a:F

    sub-float/2addr v12, v6

    div-float/2addr v2, v12

    const/4 v6, 0x0

    invoke-static {v2, v6, v13}, LE1/b;->B(FFF)F

    move-result v12

    invoke-static {v10, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    if-eqz v17, :cond_17

    goto :goto_d

    :cond_17
    const v13, 0x3ecccccd    # 0.4f

    :goto_d
    invoke-static {v2, v13}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object v2

    const v6, -0x4c5113e1

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_18

    new-instance v6, LV1/l;

    const/4 v13, 0x1

    invoke-direct {v6, v15, v13}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    check-cast v6, LD2/c;

    const/4 v13, 0x0

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    invoke-static {v2, v6}, Landroidx/compose/ui/layout/a;->c(LV/q;LD2/c;)LV/q;

    move-result-object v13

    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const v2, -0x4c510b95

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    const v2, 0xe000

    and-int/2addr v2, v7

    const/16 v1, 0x4000

    if-ne v2, v1, :cond_19

    const/16 v21, 0x1

    goto :goto_e

    :cond_19
    const/16 v21, 0x0

    :goto_e
    invoke-virtual {v0, v3}, LJ/p;->d(F)Z

    move-result v22

    or-int v21, v21, v22

    and-int/lit8 v1, v7, 0x70

    move/from16 p3, v2

    const/16 v2, 0x20

    if-ne v1, v2, :cond_1a

    const/4 v2, 0x1

    goto :goto_f

    :cond_1a
    const/4 v2, 0x0

    :goto_f
    or-int v2, v21, v2

    move/from16 p4, v3

    and-int/lit16 v3, v7, 0x1c00

    xor-int/lit16 v3, v3, 0xc00

    move/from16 v21, v8

    const/16 v8, 0x800

    if-le v3, v8, :cond_1b

    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v20

    if-nez v20, :cond_1c

    :cond_1b
    move/from16 v20, v3

    goto :goto_10

    :cond_1c
    move/from16 v20, v3

    goto :goto_11

    :goto_10
    and-int/lit16 v3, v7, 0xc00

    if-ne v3, v8, :cond_1d

    :goto_11
    const/4 v3, 0x1

    goto :goto_12

    :cond_1d
    const/4 v3, 0x0

    :goto_12
    or-int/2addr v2, v3

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1f

    if-ne v3, v4, :cond_1e

    goto :goto_13

    :cond_1e
    move/from16 v24, p3

    move/from16 p3, p4

    move-object/from16 v27, v4

    move-object/from16 v28, v5

    move-object/from16 v29, v6

    move v9, v7

    move/from16 v25, v20

    move/from16 v16, v21

    const/4 v10, 0x4

    goto :goto_14

    :cond_1f
    :goto_13
    new-instance v3, LV1/z0;

    const/16 v23, 0x0

    move/from16 v24, p3

    move-object v2, v3

    move/from16 p3, p4

    move-object/from16 v26, v3

    move/from16 v25, v20

    move/from16 v3, v17

    move-object/from16 v27, v4

    move/from16 v4, p3

    move-object/from16 v28, v5

    move-object/from16 v5, p1

    move-object/from16 v29, v6

    move-object v6, v14

    move v9, v7

    move-object v7, v15

    move/from16 v16, v21

    const/4 v10, 0x4

    move-object/from16 v8, v23

    invoke-direct/range {v2 .. v8}, LV1/z0;-><init>(ZFLD2/c;LK2/a;LJ/c0;Lu2/d;)V

    move-object/from16 v2, v26

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v3, v2

    :goto_14
    check-cast v3, LD2/e;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    sget-object v2, Lo0/w;->a:Lo0/i;

    new-instance v2, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;

    move-object/from16 v4, v29

    invoke-direct {v2, v4, v14, v3, v10}, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;-><init>(Ljava/lang/Object;Ljava/lang/Object;LD2/e;I)V

    invoke-interface {v13, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v13

    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    const v2, -0x4c50fd84

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move/from16 v3, v24

    const/16 v2, 0x4000

    move/from16 v7, p3

    if-ne v3, v2, :cond_20

    const/4 v2, 0x1

    goto :goto_15

    :cond_20
    const/4 v2, 0x0

    :goto_15
    invoke-virtual {v0, v7}, LJ/p;->d(F)Z

    move-result v3

    or-int/2addr v2, v3

    const/16 v3, 0x20

    if-ne v1, v3, :cond_21

    const/4 v1, 0x1

    goto :goto_16

    :cond_21
    const/4 v1, 0x0

    :goto_16
    or-int/2addr v1, v2

    move/from16 v3, v25

    const/16 v2, 0x800

    if-le v3, v2, :cond_22

    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_23

    :cond_22
    and-int/lit16 v3, v9, 0xc00

    if-ne v3, v2, :cond_24

    :cond_23
    const/4 v2, 0x1

    goto :goto_17

    :cond_24
    const/4 v2, 0x0

    :goto_17
    or-int/2addr v1, v2

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_26

    move-object/from16 v1, v27

    if-ne v2, v1, :cond_25

    goto :goto_18

    :cond_25
    move/from16 v30, v7

    move-object v15, v8

    goto :goto_19

    :cond_26
    move-object/from16 v1, v27

    :goto_18
    new-instance v9, LV1/B0;

    const/16 v19, 0x0

    move-object v2, v9

    move/from16 v3, v17

    move v4, v7

    move-object/from16 v5, p1

    move-object v6, v14

    move/from16 v30, v7

    move-object v7, v15

    move-object v15, v8

    move-object/from16 v8, v19

    invoke-direct/range {v2 .. v8}, LV1/B0;-><init>(ZFLD2/c;LK2/a;LJ/c0;Lu2/d;)V

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_19
    check-cast v2, LD2/e;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    new-instance v4, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;

    invoke-direct {v4, v15, v14, v2, v10}, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;-><init>(Ljava/lang/Object;Ljava/lang/Object;LD2/e;I)V

    invoke-interface {v13, v4}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    sget-object v4, LV/b;->g:LV/i;

    invoke-static {v4, v3}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v3, v0, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_27

    invoke-virtual {v0, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1a

    :cond_27
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_1a
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_28

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_29

    :cond_28
    invoke-static {v3, v0, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x7b5d8582

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move-object/from16 v3, v28

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    move/from16 v4, v30

    invoke-virtual {v0, v4}, LJ/p;->d(F)Z

    move-result v5

    or-int/2addr v2, v5

    invoke-virtual {v0, v12}, LJ/p;->d(F)Z

    move-result v5

    or-int/2addr v2, v5

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_2b

    if-ne v5, v1, :cond_2a

    goto :goto_1b

    :cond_2a
    const/4 v1, 0x0

    goto :goto_1c

    :cond_2b
    :goto_1b
    new-instance v5, LV1/g0;

    const/4 v1, 0x0

    invoke-direct {v5, v3, v4, v12, v1}, LV1/g0;-><init>(LW1/a;FFI)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_1c
    check-cast v5, LD2/c;

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    sget-object v1, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v2, 0x6

    invoke-static {v1, v5, v0, v2}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object v4, v14

    move/from16 v6, v16

    move/from16 v5, v17

    :goto_1d
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_2c

    new-instance v10, LV1/h0;

    move-object v0, v10

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/h0;-><init>(FLD2/c;LV/q;LK2/a;ZFII)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_2c
    return-void
.end method

.method public static final n(ZLD2/c;LV/q;LJ/p;I)V
    .locals 22

    move/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v8, p3

    move/from16 v9, p4

    const-string v2, "onCheckedChange"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0x3338ad24

    invoke-virtual {v8, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v9, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v8, v0}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v9

    goto :goto_1

    :cond_1
    move v2, v9

    :goto_1
    and-int/lit8 v3, v9, 0x30

    const/16 v12, 0x20

    if-nez v3, :cond_3

    invoke-virtual {v8, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    move v3, v12

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    or-int/lit16 v13, v2, 0x180

    and-int/lit16 v2, v13, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_5

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object/from16 v14, p2

    goto/16 :goto_b

    :cond_5
    :goto_3
    sget-object v14, LV/n;->a:LV/n;

    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v8, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    if-eqz v0, :cond_6

    iget-wide v2, v2, LW1/a;->h:J

    goto :goto_5

    :cond_6
    iget-boolean v2, v2, LW1/a;->a:Z

    if-eqz v2, :cond_7

    sget-wide v2, Lc0/u;->d:J

    const v4, 0x3e23d70a    # 0.16f

    :goto_4
    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    goto :goto_5

    :cond_7
    sget-wide v2, Lc0/u;->b:J

    const v4, 0x3df5c28f    # 0.12f

    goto :goto_4

    :goto_5
    const/4 v4, 0x0

    const-string v5, "toggle"

    const/16 v7, 0xa

    move-object/from16 v6, p3

    invoke-static/range {v2 .. v7}, Ln/B;->a(JLo/m0;Ljava/lang/String;LJ/p;I)LJ/X0;

    move-result-object v2

    const/16 v3, 0x30

    int-to-float v3, v3

    const/16 v4, 0x1c

    int-to-float v4, v4

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    sget-object v4, Lx/e;->a:Lx/d;

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v5, v2, Lc0/u;->a:J

    sget-object v2, Lc0/p;->a:LI0/E;

    invoke-static {v3, v5, v6, v2}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v5, 0x1

    int-to-float v6, v5

    const v7, -0x48fa5af4

    invoke-virtual {v8, v7}, LJ/p;->V(I)V

    if-eqz v0, :cond_8

    new-instance v7, Lc0/S;

    sget-wide v10, Lc0/u;->d:J

    const v15, 0x3e6147ae    # 0.22f

    invoke-static {v15, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v10

    invoke-direct {v7, v10, v11}, Lc0/S;-><init>(J)V

    goto :goto_6

    :cond_8
    invoke-static/range {p3 .. p3}, LW1/c;->e(LJ/p;)Lc0/C;

    move-result-object v7

    :goto_6
    const/4 v10, 0x0

    invoke-virtual {v8, v10}, LJ/p;->q(Z)V

    invoke-static {v3, v6, v7, v4}, Ld1/S;->e(LV/q;FLc0/p;Lx/d;)LV/q;

    move-result-object v16

    const v3, -0x48fa47bd

    invoke-virtual {v8, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v3, v6, :cond_9

    new-instance v3, Ls/i;

    invoke-direct {v3}, Ls/i;-><init>()V

    invoke-virtual {v8, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object/from16 v17, v3

    check-cast v17, Ls/i;

    invoke-virtual {v8, v10}, LJ/p;->q(Z)V

    const v3, -0x48fa3c87

    invoke-virtual {v8, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v13, 0x70

    if-ne v3, v12, :cond_a

    move v3, v5

    goto :goto_7

    :cond_a
    move v3, v10

    :goto_7
    and-int/lit8 v7, v13, 0xe

    const/4 v11, 0x4

    if-ne v7, v11, :cond_b

    move v7, v5

    goto :goto_8

    :cond_b
    move v7, v10

    :goto_8
    or-int/2addr v3, v7

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_c

    if-ne v7, v6, :cond_d

    :cond_c
    new-instance v7, LV1/i0;

    const/4 v3, 0x0

    invoke-direct {v7, v1, v0, v3}, LV1/i0;-><init>(LD2/c;ZI)V

    invoke-virtual {v8, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v20, v7

    check-cast v20, LD2/a;

    invoke-virtual {v8, v10}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x1c

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v3

    const/4 v6, 0x3

    int-to-float v6, v6

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v3

    if-eqz v0, :cond_e

    sget-object v6, LV/b;->i:LV/i;

    goto :goto_9

    :cond_e
    sget-object v6, LV/b;->g:LV/i;

    :goto_9
    invoke-static {v6, v10}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v7, v8, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v8, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v13, v8, LJ/p;->O:Z

    if-eqz v13, :cond_f

    invoke-virtual {v8, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_f
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_a
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v8, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v8, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v11, v8, LJ/p;->O:Z

    if-nez v11, :cond_10

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_11

    :cond_10
    invoke-static {v7, v8, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_11
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v8, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v3, 0x16

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    const/4 v6, 0x2

    int-to-float v6, v6

    const/16 v7, 0x18

    invoke-static {v3, v6, v4, v7}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v3

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    sget-wide v6, Lc0/u;->d:J

    invoke-static {v3, v6, v7, v2}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    invoke-static {v2, v8, v10}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v8, v5}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_12

    new-instance v3, LV1/j0;

    invoke-direct {v3, v0, v1, v14, v9}, LV1/j0;-><init>(ZLD2/c;LV/q;I)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method

.method public static final o(JFLJ/p;II)V
    .locals 14

    move-object/from16 v7, p3

    const v0, 0x45e5e2b6

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x2

    if-nez v0, :cond_1

    and-int/lit8 v0, p5, 0x1

    move-wide v2, p0

    if-nez v0, :cond_0

    invoke-virtual {v7, p0, p1}, LJ/p;->f(J)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int v0, p4, v0

    goto :goto_1

    :cond_1
    move-wide v2, p0

    move/from16 v0, p4

    :goto_1
    and-int/lit8 v4, p5, 0x2

    if-eqz v4, :cond_3

    or-int/lit8 v0, v0, 0x30

    :cond_2
    move/from16 v5, p2

    goto :goto_3

    :cond_3
    and-int/lit8 v5, p4, 0x30

    if-nez v5, :cond_2

    move/from16 v5, p2

    invoke-virtual {v7, v5}, LJ/p;->d(F)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_2

    :cond_4
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v0, v6

    :goto_3
    and-int/lit8 v0, v0, 0x13

    const/16 v6, 0x12

    if-ne v0, v6, :cond_6

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-wide v1, v2

    move v3, v5

    goto/16 :goto_a

    :cond_6
    :goto_4
    invoke-virtual/range {p3 .. p3}, LJ/p;->S()V

    and-int/lit8 v0, p4, 0x1

    const/4 v8, 0x0

    if-eqz v0, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->A()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    :cond_8
    move-wide v9, v2

    move v11, v5

    goto :goto_6

    :cond_9
    :goto_5
    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_a

    const v0, 0x54251226

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/a;

    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    iget-wide v2, v0, LW1/a;->k:J

    :cond_a
    if-eqz v4, :cond_8

    const/4 v0, 0x7

    int-to-float v0, v0

    move v11, v0

    move-wide v9, v2

    :goto_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->r()V

    const v0, 0x5b89f406

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    sget-object v0, LU1/m;->a:LJ/Y0;

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LU1/n;

    iget-object v0, v0, LU1/n;->b:LU1/o;

    sget-object v2, LU1/o;->g:LU1/o;

    if-eq v0, v2, :cond_c

    sget-object v0, LV1/C0;->a:LJ/Y0;

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_7

    :cond_b
    move v0, v8

    goto :goto_8

    :cond_c
    :goto_7
    const/4 v0, 0x1

    :goto_8
    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    sget-object v12, Lc0/p;->a:LI0/E;

    sget-object v13, LV/n;->a:LV/n;

    if-eqz v0, :cond_d

    const v0, 0x15b5fd39

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    invoke-static {v13, v11}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    sget-object v1, Lx/e;->a:Lx/d;

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    const v1, 0x3f59999a    # 0.85f

    invoke-static {v1, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v1

    invoke-static {v0, v1, v2, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    invoke-static {v0, v7, v8}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    goto :goto_9

    :cond_d
    const v0, 0x15b7bef7

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    const-string v0, "pulse"

    invoke-static {v0, v7}, Lo/e;->k(Ljava/lang/String;LJ/p;)Lo/H;

    move-result-object v0

    const/16 v2, 0x44c

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {v2, v8, v3, v4}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v2

    invoke-static {v2, v1}, Lo/e;->j(Lo/m0;I)Lo/D;

    move-result-object v3

    const/high16 v2, 0x3f800000    # 1.0f

    const-string v4, "dot"

    const v1, 0x3eb33333    # 0.35f

    const/16 v6, 0x71b8

    move-object/from16 v5, p3

    invoke-static/range {v0 .. v6}, Lo/e;->d(Lo/H;FFLo/D;Ljava/lang/String;LJ/p;I)Lo/E;

    move-result-object v0

    invoke-static {v13, v11}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    sget-object v2, Lx/e;->a:Lx/d;

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1, v9, v10, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const v2, 0x5b8a4b05

    invoke-virtual {v7, v2}, LJ/p;->V(I)V

    invoke-virtual {v7, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_e

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_f

    :cond_e
    new-instance v3, LI1/b;

    const/4 v2, 0x2

    invoke-direct {v3, v2, v0}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v7, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v3, LD2/c;

    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    invoke-static {v1, v3}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v0

    invoke-static {v0, v7, v8}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    :goto_9
    move-wide v1, v9

    move v3, v11

    :goto_a
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_10

    new-instance v7, LV1/t0;

    move-object v0, v7

    move/from16 v4, p4

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LV1/t0;-><init>(JFII)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_10
    return-void
.end method

.method public static final p(IILJ/p;LV/q;)V
    .locals 30

    move/from16 v0, p1

    move-object/from16 v13, p2

    const v1, 0x72093dd0

    invoke-virtual {v13, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v0, 0x6

    const-string v2, "Play any song from Home or Search and AR MUSIC builds a random, artist-diverse radio queue in the same mood \u2014 then keeps adding more songs as the queue runs down. No demo tracks, only music you choose."

    if-nez v1, :cond_1

    invoke-virtual {v13, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v0

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    or-int/lit8 v3, v1, 0x30

    and-int/lit16 v4, v0, 0x180

    if-nez v4, :cond_2

    or-int/lit16 v3, v1, 0xb0

    :cond_2
    and-int/lit16 v1, v3, 0x93

    const/16 v4, 0x92

    if-ne v1, v4, :cond_4

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move/from16 v1, p0

    move-object/from16 v2, p3

    goto/16 :goto_5

    :cond_4
    :goto_2
    invoke-virtual/range {p2 .. p2}, LJ/p;->S()V

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_6

    invoke-virtual/range {p2 .. p2}, LJ/p;->A()Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    and-int/lit16 v1, v3, -0x381

    move/from16 v3, p0

    move-object/from16 v26, p3

    goto :goto_4

    :cond_6
    :goto_3
    sget-object v1, LV/n;->a:LV/n;

    and-int/lit16 v3, v3, -0x381

    const/4 v4, 0x5

    move-object/from16 v26, v1

    move v1, v3

    move v3, v4

    :goto_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->r()V

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v13, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/b;

    iget-object v4, v4, LW1/b;->j:LD0/J;

    sget-object v5, LW1/c;->c:LJ/Y0;

    invoke-virtual {v13, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/a;

    iget-wide v14, v5, LW1/a;->c:J

    new-instance v12, LO0/g;

    invoke-direct {v12, v3}, LO0/g;-><init>(I)V

    and-int/lit8 v23, v1, 0x7e

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v1, 0x0

    move-object/from16 v21, v12

    move-object v12, v1

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v24, 0x0

    const v25, 0xfdf8

    move-object v1, v2

    move-object/from16 v2, v26

    move/from16 v29, v3

    move-object/from16 v22, v4

    move-wide/from16 v3, v27

    move-object/from16 v13, v21

    move-object/from16 v21, v22

    move-object/from16 v22, p2

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, v26

    move/from16 v1, v29

    :goto_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v3

    if-eqz v3, :cond_7

    new-instance v4, LV1/m0;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v1, v0, v5}, LV1/m0;-><init>(LV/q;III)V

    iput-object v4, v3, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;LD2/e;LJ/p;II)V
    .locals 38

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v11, p5

    move/from16 v12, p6

    const-string v0, "eyebrow"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0xe601c11

    invoke-virtual {v11, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v11, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v12

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    and-int/lit8 v1, v12, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v12, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v11, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, p7, 0x8

    if-eqz v1, :cond_7

    or-int/lit16 v0, v0, 0xc00

    :cond_6
    move-object/from16 v2, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v2, v12, 0xc00

    if-nez v2, :cond_6

    move-object/from16 v2, p3

    invoke-virtual {v11, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x800

    goto :goto_4

    :cond_8
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v0, v3

    :goto_5
    and-int/lit8 v3, p7, 0x10

    if-eqz v3, :cond_a

    or-int/lit16 v0, v0, 0x6000

    :cond_9
    move-object/from16 v4, p4

    :goto_6
    move v9, v0

    goto :goto_8

    :cond_a
    and-int/lit16 v4, v12, 0x6000

    if-nez v4, :cond_9

    move-object/from16 v4, p4

    invoke-virtual {v11, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    const/16 v5, 0x4000

    goto :goto_7

    :cond_b
    const/16 v5, 0x2000

    :goto_7
    or-int/2addr v0, v5

    goto :goto_6

    :goto_8
    and-int/lit16 v0, v9, 0x2493

    const/16 v5, 0x2492

    if-ne v0, v5, :cond_d

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_9

    :cond_c
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object v5, v4

    move-object v0, v11

    move-object v4, v2

    goto/16 :goto_13

    :cond_d
    :goto_9
    sget-object v15, LV/n;->a:LV/n;

    if-eqz v1, :cond_e

    move-object v13, v15

    goto :goto_a

    :cond_e
    move-object v13, v2

    :goto_a
    if-eqz v3, :cond_f

    const/4 v0, 0x0

    move-object v14, v0

    goto :goto_b

    :cond_f
    move-object v14, v4

    :goto_b
    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v11, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, LW1/b;

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v11, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LW1/a;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v13, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->o:LV/h;

    sget-object v3, Lt/i;->f:Lt/d;

    const/16 v4, 0x36

    invoke-static {v3, v2, v11, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 p4, v5

    iget-boolean v5, v11, LJ/p;->O:Z

    if-eqz v5, :cond_10

    invoke-virtual {v11, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_10
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_c
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v11, LJ/p;->O:Z

    if-nez v6, :cond_11

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v6, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_12

    :cond_11
    invoke-static {v3, v11, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_12
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    sget-object v6, Lt/i;->c:Lt/c;

    sget-object v12, LV/b;->p:LV/g;

    move-object/from16 v16, v13

    const/4 v13, 0x0

    invoke-static {v6, v12, v11, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v12, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v17, v14

    iget-boolean v14, v11, LJ/p;->O:Z

    if-eqz v14, :cond_13

    invoke-virtual {v11, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_13
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_d
    invoke-static {v5, v11, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v11, LJ/p;->O:Z

    if-nez v0, :cond_14

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    :cond_14
    invoke-static {v12, v11, v12, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    invoke-static {v3, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v4, v9, 0xe

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x6

    move-object/from16 v0, p0

    move-object/from16 v3, p5

    move-object/from16 v6, p4

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x6

    int-to-float v0, v0

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v11, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const v0, 0x296e6a38

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    new-instance v0, LD0/d;

    invoke-direct {v0}, LD0/d;-><init>()V

    iget-object v1, v0, LD0/d;->a:Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0xc

    const/4 v3, 0x1

    if-eqz v8, :cond_18

    invoke-static/range {p2 .. p2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_16

    goto :goto_e

    :cond_16
    iget-wide v4, v6, LW1/a;->h:J

    new-instance v12, LD0/B;

    new-instance v13, LI0/s;

    invoke-direct {v13, v3}, LI0/s;-><init>(I)V

    const/16 v36, 0x0

    const v37, 0xfff6

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    move-object/from16 v18, v12

    move-wide/from16 v19, v4

    move-object/from16 v24, v13

    invoke-direct/range {v18 .. v37}, LD0/B;-><init>(JJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;I)V

    new-instance v4, LD0/c;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    const/4 v13, 0x0

    invoke-direct {v4, v5, v13, v2, v12}, LD0/c;-><init>(IIILjava/lang/Object;)V

    iget-object v5, v0, LD0/d;->e:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v12, v0, LD0/d;->b:Ljava/util/ArrayList;

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_17

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v4, v3

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD0/c;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    iput v1, v4, LD0/c;->c:I

    goto :goto_e

    :cond_17
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Nothing to pop."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_18
    :goto_e
    invoke-virtual {v0}, LD0/d;->c()LD0/g;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    iget-object v4, v10, LW1/b;->a:LI0/o;

    invoke-static/range {p5 .. p5}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_19

    const/16 v5, 0x24

    :goto_f
    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v12

    move-wide/from16 v21, v12

    goto :goto_10

    :cond_19
    const/16 v5, 0x2e

    goto :goto_f

    :goto_10
    invoke-static/range {p5 .. p5}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_1a

    const/16 v5, 0x26

    :goto_11
    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v12

    move-wide/from16 v29, v12

    goto :goto_12

    :cond_1a
    const/16 v5, 0x30

    goto :goto_11

    :goto_12
    const-wide v12, -0x401ccccccccccccdL    # -0.6

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v26

    new-instance v5, LD0/J;

    const/16 v24, 0x0

    const/16 v28, 0x0

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    const v31, 0xfdff5d

    move-object/from16 v18, v5

    move-object/from16 v25, v4

    invoke-direct/range {v18 .. v31}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iget-wide v12, v6, LW1/a;->b:J

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/4 v10, 0x0

    const-wide/16 v18, 0x0

    move v6, v1

    move-wide/from16 v30, v12

    move-object/from16 v1, v16

    move-object/from16 v4, v17

    move-wide/from16 v13, v18

    const/4 v12, 0x0

    move-object v6, v15

    move-object v15, v12

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v33, 0x0

    move/from16 v34, v9

    move-object v9, v0

    move-object v0, v11

    move-wide/from16 v11, v30

    move-object/from16 v30, v5

    move-object/from16 v31, p5

    invoke-static/range {v9 .. v33}, LG/M;->c(LD0/g;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILjava/util/Map;LD2/c;LD0/J;LJ/p;II)V

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    const v5, 0x7ec85cf9

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    if-eqz v4, :cond_1b

    int-to-float v5, v2

    invoke-static {v6, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v0, v5}, Lt/b;->b(LJ/p;LV/q;)V

    shr-int/lit8 v2, v34, 0xc

    and-int/lit8 v2, v2, 0xe

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v4, v0, v2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    move-object v5, v4

    move-object v4, v1

    :goto_13
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1c

    new-instance v10, LV1/x;

    const/4 v11, 0x1

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v6, p6

    move/from16 v7, p7

    move v8, v11

    invoke-direct/range {v0 .. v8}, LV1/x;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;III)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1c
    return-void
.end method

.method public static final r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V
    .locals 34

    move-object/from16 v6, p0

    move-object/from16 v9, p5

    move/from16 v10, p6

    const-string v0, "eyebrow"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x40e41ef6

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v10, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v9, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v1, v10, 0x30

    move-object/from16 v7, p1

    if-nez v1, :cond_3

    invoke-virtual {v9, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    or-int/lit16 v1, v0, 0x180

    and-int/lit8 v2, p7, 0x8

    if-eqz v2, :cond_5

    or-int/lit16 v1, v0, 0xd80

    :cond_4
    move-object/from16 v0, p3

    goto :goto_4

    :cond_5
    and-int/lit16 v0, v10, 0xc00

    if-nez v0, :cond_4

    move-object/from16 v0, p3

    invoke-virtual {v9, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_3

    :cond_6
    const/16 v3, 0x400

    :goto_3
    or-int/2addr v1, v3

    :goto_4
    and-int/lit8 v3, p7, 0x10

    if-eqz v3, :cond_8

    or-int/lit16 v1, v1, 0x6000

    :cond_7
    move-object/from16 v4, p4

    :goto_5
    move v15, v1

    goto :goto_7

    :cond_8
    and-int/lit16 v4, v10, 0x6000

    if-nez v4, :cond_7

    move-object/from16 v4, p4

    invoke-virtual {v9, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    const/16 v5, 0x4000

    goto :goto_6

    :cond_9
    const/16 v5, 0x2000

    :goto_6
    or-int/2addr v1, v5

    goto :goto_5

    :goto_7
    and-int/lit16 v1, v15, 0x2493

    const/16 v5, 0x2492

    if-ne v1, v5, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_8

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object/from16 v32, v0

    move-object v5, v4

    move-object v3, v9

    move-object/from16 v4, p2

    goto/16 :goto_d

    :cond_b
    :goto_8
    sget-object v14, LV/n;->a:LV/n;

    const/4 v1, 0x0

    if-eqz v2, :cond_c

    move-object/from16 v32, v1

    goto :goto_9

    :cond_c
    move-object/from16 v32, v0

    :goto_9
    if-eqz v3, :cond_d

    move-object/from16 v33, v1

    goto :goto_a

    :cond_d
    move-object/from16 v33, v4

    :goto_a
    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, LW1/b;

    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, LW1/a;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const/16 v1, 0x8

    int-to-float v1, v1

    const/16 v2, 0xc

    int-to-float v2, v2

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x5

    move/from16 v18, v1

    move/from16 v20, v2

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->o:LV/h;

    sget-object v3, Lt/i;->f:Lt/d;

    const/16 v4, 0x36

    invoke-static {v3, v2, v9, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v9, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v9, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v12, v9, LJ/p;->O:Z

    if-eqz v12, :cond_e

    invoke-virtual {v9, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_e
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_b
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v9, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v9, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v9, LJ/p;->O:Z

    if-nez v13, :cond_f

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v13, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    :cond_f
    invoke-static {v3, v9, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v9, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    const/4 v6, 0x0

    invoke-static {v3, v13, v9, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v13, v9, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v9, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v7, v9, LJ/p;->O:Z

    if-eqz v7, :cond_11

    invoke-virtual {v9, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_11
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_c
    invoke-static {v12, v9, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v9, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v9, LJ/p;->O:Z

    if-nez v2, :cond_12

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13

    :cond_12
    invoke-static {v13, v9, v13, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    invoke-static {v0, v9, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v4, v15, 0xe

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x6

    move-object/from16 v0, p0

    move-object/from16 v3, p5

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x5

    int-to-float v0, v0

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v9, v0}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v0, v8, LW1/b;->h:LD0/J;

    iget-wide v1, v11, LW1/a;->b:J

    shr-int/lit8 v3, v15, 0x3

    and-int/lit8 v29, v3, 0xe

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/4 v8, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v3, 0x0

    move-object v4, v14

    move-object v14, v3

    move v5, v15

    move-object v15, v3

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v30, 0x0

    const v31, 0xfffa

    move-object/from16 v7, p1

    move-object v3, v9

    move-wide v9, v1

    move-object/from16 v27, v0

    move-object/from16 v28, p5

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    const v1, -0x2030c09f

    invoke-virtual {v3, v1}, LJ/p;->V(I)V

    if-eqz v32, :cond_14

    if-eqz v33, :cond_14

    shr-int/lit8 v1, v5, 0x9

    and-int/lit8 v14, v1, 0x7e

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v15, 0x3c

    move-object/from16 v7, v32

    move-object/from16 v8, v33

    move-object/from16 v13, p5

    invoke-static/range {v7 .. v15}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    :cond_14
    const/4 v1, 0x0

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    move-object/from16 v5, v33

    :goto_d
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_15

    new-instance v10, LV1/x;

    const/4 v8, 0x2

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v3, v4

    move-object/from16 v4, v32

    move/from16 v6, p6

    move/from16 v7, p7

    invoke-direct/range {v0 .. v8}, LV1/x;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;III)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_15
    return-void
.end method

.method public static final s(ZLV/q;JIFFLJ/p;I)V
    .locals 16

    move-object/from16 v2, p1

    move/from16 v9, p4

    move/from16 v10, p5

    move/from16 v11, p6

    move-object/from16 v0, p7

    move/from16 v12, p8

    const v1, 0x5a9c588f

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v12, 0x6

    if-nez v1, :cond_1

    move/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->h(Z)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v12

    goto :goto_1

    :cond_1
    move/from16 v1, p0

    move v4, v12

    :goto_1
    and-int/lit8 v5, v12, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v5, v12, 0x180

    move-wide/from16 v13, p2

    if-nez v5, :cond_5

    invoke-virtual {v0, v13, v14}, LJ/p;->f(J)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v4, v5

    :cond_5
    and-int/lit16 v5, v12, 0xc00

    const/16 v7, 0x800

    if-nez v5, :cond_7

    invoke-virtual {v0, v9}, LJ/p;->e(I)Z

    move-result v5

    if-eqz v5, :cond_6

    move v5, v7

    goto :goto_4

    :cond_6
    const/16 v5, 0x400

    :goto_4
    or-int/2addr v4, v5

    :cond_7
    and-int/lit16 v5, v12, 0x6000

    const/16 v8, 0x4000

    if-nez v5, :cond_9

    invoke-virtual {v0, v10}, LJ/p;->d(F)Z

    move-result v5

    if-eqz v5, :cond_8

    move v5, v8

    goto :goto_5

    :cond_8
    const/16 v5, 0x2000

    :goto_5
    or-int/2addr v4, v5

    :cond_9
    const/high16 v5, 0x30000

    and-int/2addr v5, v12

    if-nez v5, :cond_b

    invoke-virtual {v0, v11}, LJ/p;->d(F)Z

    move-result v5

    if-eqz v5, :cond_a

    const/high16 v5, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v5, 0x10000

    :goto_6
    or-int/2addr v4, v5

    :cond_b
    const v5, 0x12493

    and-int/2addr v5, v4

    const v15, 0x12492

    if-ne v5, v15, :cond_d

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_d
    :goto_7
    int-to-float v5, v9

    mul-float/2addr v5, v10

    const v15, 0x3f666666    # 0.9f

    mul-float/2addr v15, v10

    add-int/lit8 v6, v9, -0x1

    int-to-float v6, v6

    mul-float/2addr v15, v6

    add-float/2addr v15, v5

    invoke-static {v2, v15, v11}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v15

    const v5, 0x6e7bef0d

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const v5, 0xe000

    and-int/2addr v5, v4

    const/4 v6, 0x1

    const/4 v3, 0x0

    if-ne v5, v8, :cond_e

    move v5, v6

    goto :goto_8

    :cond_e
    move v5, v3

    :goto_8
    and-int/lit16 v8, v4, 0x1c00

    if-ne v8, v7, :cond_f

    move v7, v6

    goto :goto_9

    :cond_f
    move v7, v3

    :goto_9
    or-int/2addr v5, v7

    and-int/lit8 v7, v4, 0xe

    const/4 v8, 0x4

    if-ne v7, v8, :cond_10

    move v7, v6

    goto :goto_a

    :cond_10
    move v7, v3

    :goto_a
    or-int/2addr v5, v7

    and-int/lit16 v4, v4, 0x380

    const/16 v7, 0x100

    if-ne v4, v7, :cond_11

    goto :goto_b

    :cond_11
    move v6, v3

    :goto_b
    or-int v4, v5, v6

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_12

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_13

    :cond_12
    new-instance v8, LV1/k0;

    move v6, v3

    move-object v3, v8

    move/from16 v4, p5

    move/from16 v5, p4

    move v1, v6

    move-wide/from16 v6, p2

    move-object v1, v8

    move/from16 v8, p0

    invoke-direct/range {v3 .. v8}, LV1/k0;-><init>(FIJZ)V

    invoke-virtual {v0, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v5, v1

    :cond_13
    check-cast v5, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-static {v15, v5, v0, v1}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    :goto_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_14

    new-instance v8, LV1/l0;

    move-object v0, v8

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object v9, v8

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/l0;-><init>(ZLV/q;JIFFI)V

    iput-object v9, v15, LJ/s0;->d:LD2/e;

    :cond_14
    return-void
.end method

.method public static final t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V
    .locals 42

    move-object/from16 v2, p0

    move-object/from16 v0, p1

    move-object/from16 v15, p6

    move/from16 v13, p7

    const-string v1, "text"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "onClick"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, -0x3bdc0400    # -655.9375f

    invoke-virtual {v15, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v13, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v13

    goto :goto_1

    :cond_1
    move v1, v13

    :goto_1
    and-int/lit8 v3, v13, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v1, v3

    :cond_3
    or-int/lit16 v3, v1, 0x180

    and-int/lit8 v4, p8, 0x8

    if-eqz v4, :cond_5

    or-int/lit16 v3, v1, 0xd80

    :cond_4
    move-object/from16 v1, p3

    goto :goto_4

    :cond_5
    and-int/lit16 v1, v13, 0xc00

    if-nez v1, :cond_4

    move-object/from16 v1, p3

    invoke-virtual {v15, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x800

    goto :goto_3

    :cond_6
    const/16 v5, 0x400

    :goto_3
    or-int/2addr v3, v5

    :goto_4
    and-int/lit8 v5, p8, 0x10

    if-eqz v5, :cond_8

    or-int/lit16 v3, v3, 0x6000

    :cond_7
    move-object/from16 v6, p4

    goto :goto_6

    :cond_8
    and-int/lit16 v6, v13, 0x6000

    if-nez v6, :cond_7

    move-object/from16 v6, p4

    invoke-virtual {v15, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    const/16 v7, 0x4000

    goto :goto_5

    :cond_9
    const/16 v7, 0x2000

    :goto_5
    or-int/2addr v3, v7

    :goto_6
    and-int/lit8 v7, p8, 0x20

    const/high16 v8, 0x30000

    if-eqz v7, :cond_b

    or-int/2addr v3, v8

    :cond_a
    move/from16 v8, p5

    :goto_7
    move v10, v3

    goto :goto_9

    :cond_b
    and-int/2addr v8, v13

    if-nez v8, :cond_a

    move/from16 v8, p5

    invoke-virtual {v15, v8}, LJ/p;->h(Z)Z

    move-result v9

    if-eqz v9, :cond_c

    const/high16 v9, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v9, 0x10000

    :goto_8
    or-int/2addr v3, v9

    goto :goto_7

    :goto_9
    const v3, 0x12493

    and-int/2addr v3, v10

    const v9, 0x12492

    if-ne v3, v9, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_a

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object/from16 v3, p2

    move-object v4, v1

    move-object v5, v6

    move v6, v8

    move-object v0, v15

    goto/16 :goto_15

    :cond_e
    :goto_a
    sget-object v14, LV/n;->a:LV/n;

    const/4 v3, 0x0

    if-eqz v4, :cond_f

    move-object/from16 v25, v3

    goto :goto_b

    :cond_f
    move-object/from16 v25, v1

    :goto_b
    if-eqz v5, :cond_10

    move-object v12, v3

    goto :goto_c

    :cond_10
    move-object v12, v6

    :goto_c
    const/4 v11, 0x1

    if-eqz v7, :cond_11

    move/from16 v26, v11

    goto :goto_d

    :cond_11
    move/from16 v26, v8

    :goto_d
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    if-eqz v26, :cond_12

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_e

    :cond_12
    const v3, 0x3ecccccd    # 0.4f

    :goto_e
    invoke-static {v14, v3}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object v3

    const/16 v4, 0xa

    int-to-float v4, v4

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x6

    move/from16 v4, v26

    move-object/from16 v7, p1

    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/4 v4, 0x6

    int-to-float v4, v4

    invoke-static {v3, v4, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v5, LV/b;->n:LV/h;

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v6, 0x36

    invoke-static {v4, v5, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_13

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_13
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_f
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v15, LJ/p;->O:Z

    if-nez v6, :cond_14

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_15

    :cond_14
    invoke-static {v5, v15, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v3, -0x63123ce3

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    const/16 v9, 0xe

    if-eqz v25, :cond_17

    if-eqz v12, :cond_16

    iget-wide v3, v12, Lc0/u;->a:J

    :goto_10
    move-wide v6, v3

    goto :goto_11

    :cond_16
    iget-wide v3, v1, LW1/a;->h:J

    goto :goto_10

    :goto_11
    int-to-float v3, v9

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    shr-int/lit8 v3, v10, 0x9

    and-int/2addr v3, v9

    or-int/lit16 v8, v3, 0x1b0

    const/4 v4, 0x0

    move-object/from16 v3, v25

    move/from16 v16, v8

    move-object/from16 v8, p6

    move/from16 v17, v9

    move/from16 v9, v16

    invoke-static/range {v3 .. v9}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    goto :goto_12

    :cond_17
    move/from16 v17, v9

    :goto_12
    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/b;

    iget-object v3, v3, LW1/b;->l:LD0/J;

    const-wide/high16 v4, 0x4029000000000000L    # 12.5

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v30

    sget-object v32, LI0/y;->j:LI0/y;

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v28, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const-wide/16 v37, 0x0

    const v41, 0xfffff9

    move-object/from16 v27, v3

    invoke-static/range {v27 .. v41}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    if-eqz v12, :cond_18

    iget-wide v3, v12, Lc0/u;->a:J

    :goto_13
    move-wide/from16 v27, v3

    goto :goto_14

    :cond_18
    iget-wide v3, v1, LW1/a;->h:J

    goto :goto_13

    :goto_14
    and-int/lit8 v22, v10, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v3, 0x0

    move-object v11, v3

    move-object/from16 v29, v12

    move-object v12, v3

    const-wide/16 v16, 0x0

    move-object/from16 v30, v14

    move-wide/from16 v13, v16

    const/4 v3, 0x0

    move v15, v3

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v23, 0xc00

    const v24, 0xdffa

    move-object/from16 v0, p0

    move-wide/from16 v2, v27

    move-object/from16 v21, p6

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p6

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object/from16 v4, v25

    move/from16 v6, v26

    move-object/from16 v5, v29

    move-object/from16 v3, v30

    :goto_15
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_19

    new-instance v10, LV1/c0;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/c0;-><init>(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZII)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_19
    return-void
.end method

.method public static final u(Lcom/ar/music/app/data/Track;ILV1/j4;LV1/S2;Ljava/util/List;LV/q;ZZLjava/lang/Integer;Ljava/lang/String;LD2/a;LJ/p;III)V
    .locals 55

    move-object/from16 v6, p0

    move/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move/from16 v11, p7

    move-object/from16 v14, p11

    move/from16 v15, p12

    const-string v0, "track"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "state"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queue"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x1a71fb76

    invoke-virtual {v14, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v15, 0x6

    const/4 v12, 0x2

    if-nez v0, :cond_2

    and-int/lit8 v0, v15, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v14, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v14, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    or-int/2addr v0, v15

    goto :goto_2

    :cond_2
    move v0, v15

    :goto_2
    and-int/lit8 v1, v15, 0x30

    if-nez v1, :cond_4

    invoke-virtual {v14, v7}, LJ/p;->e(I)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit16 v1, v15, 0x180

    if-nez v1, :cond_7

    and-int/lit16 v1, v15, 0x200

    if-nez v1, :cond_5

    invoke-virtual {v14, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_4

    :cond_5
    invoke-virtual {v14, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_4
    if-eqz v1, :cond_6

    const/16 v1, 0x100

    goto :goto_5

    :cond_6
    const/16 v1, 0x80

    :goto_5
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v15, 0xc00

    if-nez v1, :cond_a

    and-int/lit16 v1, v15, 0x1000

    if-nez v1, :cond_8

    invoke-virtual {v14, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_6

    :cond_8
    invoke-virtual {v14, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_6
    if-eqz v1, :cond_9

    const/16 v1, 0x800

    goto :goto_7

    :cond_9
    const/16 v1, 0x400

    :goto_7
    or-int/2addr v0, v1

    :cond_a
    and-int/lit16 v1, v15, 0x6000

    if-nez v1, :cond_c

    invoke-virtual {v14, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    const/16 v1, 0x4000

    goto :goto_8

    :cond_b
    const/16 v1, 0x2000

    :goto_8
    or-int/2addr v0, v1

    :cond_c
    const/high16 v1, 0x30000

    or-int/2addr v0, v1

    const/high16 v1, 0x180000

    and-int/2addr v1, v15

    if-nez v1, :cond_e

    move/from16 v1, p6

    invoke-virtual {v14, v1}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_d

    const/high16 v16, 0x100000

    goto :goto_9

    :cond_d
    const/high16 v16, 0x80000

    :goto_9
    or-int v0, v0, v16

    goto :goto_a

    :cond_e
    move/from16 v1, p6

    :goto_a
    const/high16 v16, 0xc00000

    and-int v16, v15, v16

    if-nez v16, :cond_10

    invoke-virtual {v14, v11}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x800000

    goto :goto_b

    :cond_f
    const/high16 v16, 0x400000

    :goto_b
    or-int v0, v0, v16

    :cond_10
    const/high16 v16, 0x6000000

    or-int v0, v0, v16

    const/high16 v16, 0x30000000

    and-int v16, v15, v16

    move-object/from16 v15, p9

    if-nez v16, :cond_12

    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_11

    const/high16 v17, 0x20000000

    goto :goto_c

    :cond_11
    const/high16 v17, 0x10000000

    :goto_c
    or-int v0, v0, v17

    :cond_12
    move/from16 v15, p14

    and-int/lit16 v4, v15, 0x400

    if-eqz v4, :cond_13

    or-int/lit8 v18, p13, 0x6

    move-object/from16 v5, p10

    move/from16 v37, v18

    goto :goto_e

    :cond_13
    and-int/lit8 v18, p13, 0x6

    move-object/from16 v5, p10

    if-nez v18, :cond_15

    invoke-virtual {v14, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_14

    const/16 v19, 0x4

    goto :goto_d

    :cond_14
    move/from16 v19, v12

    :goto_d
    or-int v19, p13, v19

    move/from16 v37, v19

    goto :goto_e

    :cond_15
    move/from16 v37, p13

    :goto_e
    const v19, 0x12492493

    and-int v13, v0, v19

    const v3, 0x12492492

    if-ne v13, v3, :cond_17

    and-int/lit8 v3, v37, 0x3

    if-ne v3, v12, :cond_17

    invoke-virtual/range {p11 .. p11}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_16

    goto :goto_f

    :cond_16
    invoke-virtual/range {p11 .. p11}, LJ/p;->Q()V

    move-object/from16 v6, p5

    move-object/from16 v38, p8

    move-object v11, v5

    move-object v9, v14

    goto/16 :goto_3a

    :cond_17
    :goto_f
    sget-object v13, LV/n;->a:LV/n;

    const/16 v38, 0x0

    if-eqz v4, :cond_18

    move-object/from16 v39, v38

    goto :goto_10

    :cond_18
    move-object/from16 v39, v5

    :goto_10
    sget-object v3, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LW1/a;

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LW1/b;

    iget-object v3, v8, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v3}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v3, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v40

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    iget-object v12, v8, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v12, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_19

    iget-boolean v3, v8, LV1/j4;->F:Z

    if-eqz v3, :cond_19

    const/16 v22, 0x1

    goto :goto_11

    :cond_19
    const/16 v22, 0x0

    :goto_11
    iget-object v3, v8, LV1/j4;->g:Ljava/util/List;

    if-eqz v3, :cond_1b

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v23

    if-eqz v23, :cond_1b

    :cond_1a
    const/16 v41, 0x0

    goto :goto_12

    :cond_1b
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v23

    if-eqz v23, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual/range {v23 .. v23}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v15

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v15, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1c

    const/16 v41, 0x1

    :goto_12
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, LV1/j4;->j:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    const v2, 0x3eb2705b

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    const/high16 v2, 0x380000

    and-int/2addr v2, v0

    const/high16 v3, 0x100000

    if-ne v2, v3, :cond_1d

    const/4 v2, 0x1

    goto :goto_13

    :cond_1d
    const/4 v2, 0x0

    :goto_13
    and-int/lit16 v15, v0, 0x1c00

    const/16 v3, 0x800

    if-eq v15, v3, :cond_1f

    and-int/lit16 v3, v0, 0x1000

    if-eqz v3, :cond_1e

    invoke-virtual {v14, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1e

    goto :goto_14

    :cond_1e
    const/4 v3, 0x0

    goto :goto_15

    :cond_1f
    :goto_14
    const/4 v3, 0x1

    :goto_15
    or-int/2addr v2, v3

    and-int/lit8 v3, v0, 0xe

    const/4 v8, 0x4

    if-eq v3, v8, :cond_21

    and-int/lit8 v20, v0, 0x8

    if-eqz v20, :cond_20

    invoke-virtual {v14, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_20

    goto :goto_16

    :cond_20
    const/16 v20, 0x0

    goto :goto_17

    :cond_21
    :goto_16
    const/16 v20, 0x1

    :goto_17
    or-int v2, v2, v20

    invoke-virtual {v14, v12}, LJ/p;->h(Z)Z

    move-result v20

    or-int v2, v2, v20

    invoke-virtual {v14, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v20

    or-int v2, v2, v20

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move/from16 v23, v15

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v2, :cond_23

    if-ne v8, v15, :cond_22

    goto :goto_18

    :cond_22
    move/from16 v42, v0

    move/from16 v43, v3

    move-object/from16 v44, v4

    move-object/from16 p5, v15

    const/16 v10, 0x10

    move-object v15, v5

    goto :goto_19

    :cond_23
    :goto_18
    new-instance v8, LV1/n0;

    move v2, v0

    move-object v0, v8

    move/from16 v1, p6

    move/from16 v42, v2

    move-object/from16 v2, p3

    move/from16 v43, v3

    move-object/from16 v3, p0

    move-object/from16 v44, v4

    move v4, v12

    move-object/from16 p5, v15

    const/16 v10, 0x10

    move-object v15, v5

    move-object/from16 v5, p4

    invoke-direct/range {v0 .. v5}, LV1/n0;-><init>(ZLV1/S2;Lcom/ar/music/app/data/Track;ZLjava/util/List;)V

    invoke-virtual {v14, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_19
    move-object v4, v8

    check-cast v4, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v14, v0}, LJ/p;->q(Z)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v13, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    int-to-float v10, v10

    invoke-static {v10}, Lx/e;->a(F)Lx/d;

    move-result-object v1

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    if-eqz v12, :cond_25

    iget-wide v1, v15, LW1/a;->j:J

    iget-boolean v3, v15, LW1/a;->a:Z

    if-eqz v3, :cond_24

    const v3, 0x3eb33333    # 0.35f

    goto :goto_1a

    :cond_24
    const v3, 0x3f19999a    # 0.6f

    :goto_1a
    invoke-static {v3, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    goto :goto_1b

    :cond_25
    sget-wide v1, Lc0/u;->g:J

    :goto_1b
    sget-object v3, Lc0/p;->a:LI0/E;

    invoke-static {v0, v1, v2, v3}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x7

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    const/16 v1, 0x8

    int-to-float v1, v1

    const/4 v2, 0x7

    int-to-float v2, v2

    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v2, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v2, v14, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v14, LJ/p;->P:I

    invoke-virtual/range {p11 .. p11}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v17, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p11 .. p11}, LJ/p;->Z()V

    move-object/from16 v17, v15

    iget-boolean v15, v14, LJ/p;->O:Z

    if-eqz v15, :cond_26

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1c

    :cond_26
    invoke-virtual/range {p11 .. p11}, LJ/p;->i0()V

    :goto_1c
    sget-object v15, Lu0/j;->f:Lu0/h;

    invoke-static {v15, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    move/from16 v45, v10

    iget-boolean v10, v14, LJ/p;->O:Z

    if-nez v10, :cond_27

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v10, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_28

    :cond_27
    invoke-static {v4, v14, v4, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_28
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v14, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lt/g0;->b:Lt/g0;

    const/16 v9, 0x1a

    int-to-float v9, v9

    invoke-static {v13, v9}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v9

    sget-object v10, LV/b;->h:LV/i;

    move-object/from16 v18, v13

    const/4 v13, 0x0

    invoke-static {v10, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v13, v14, LJ/p;->P:I

    move/from16 v46, v1

    invoke-virtual/range {p11 .. p11}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v14, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-virtual/range {p11 .. p11}, LJ/p;->Z()V

    iget-boolean v11, v14, LJ/p;->O:Z

    if-eqz v11, :cond_29

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1d

    :cond_29
    invoke-virtual/range {p11 .. p11}, LJ/p;->i0()V

    :goto_1d
    invoke-static {v15, v14, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v14, LJ/p;->O:Z

    if-nez v1, :cond_2a

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v1, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2b

    :cond_2a
    invoke-static {v13, v14, v13, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    invoke-static {v4, v14, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0xc

    if-eqz v12, :cond_2c

    const v11, 0x66b91d96

    invoke-virtual {v14, v11}, LJ/p;->V(I)V

    const/4 v11, 0x2

    int-to-float v13, v11

    int-to-float v11, v1

    const-wide/16 v24, 0x0

    const/16 v19, 0x3

    const/16 v26, 0x0

    const v27, 0x36c00

    const/16 v28, 0x6

    move/from16 v47, v12

    const/4 v1, 0x2

    move/from16 v12, v22

    move/from16 v20, v13

    move-object/from16 v48, v18

    const/16 v18, 0x0

    move-object/from16 v13, v26

    move-object/from16 v50, p5

    move-object v9, v14

    move-object/from16 v51, v15

    move-object/from16 v10, v17

    move/from16 v1, v18

    move/from16 v49, v23

    move-wide/from16 v14, v24

    move/from16 v16, v19

    move/from16 v17, v20

    move/from16 v18, v11

    move-object/from16 v19, p11

    move/from16 v20, v27

    move/from16 v21, v28

    invoke-static/range {v12 .. v21}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    move-object/from16 v11, v44

    :goto_1e
    const/4 v14, 0x1

    goto/16 :goto_1f

    :cond_2c
    move-object/from16 v50, p5

    move/from16 v47, v12

    move-object v9, v14

    move-object/from16 v51, v15

    move-object/from16 v10, v17

    move-object/from16 v48, v18

    move/from16 v49, v23

    const/4 v1, 0x0

    const v11, 0x66bae353

    invoke-virtual {v9, v11}, LJ/p;->V(I)V

    add-int/lit8 v11, v7, 0x1

    invoke-static {v11}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x2

    invoke-static {v12, v11}, LN2/o;->L0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move-object/from16 v14, v44

    iget-object v15, v14, LW1/b;->e:LD0/J;

    const-wide/high16 v12, 0x4025000000000000L    # 10.5

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v18

    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v23

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v25, 0x0

    const v29, 0xffff7d

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    iget-wide v12, v10, LW1/a;->d:J

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/4 v15, 0x0

    move-wide/from16 v52, v12

    move-object v13, v15

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v35, 0x0

    const v36, 0xfffa

    move-object v12, v11

    move-object v11, v14

    move-wide/from16 v14, v52

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    goto :goto_1e

    :goto_1f
    invoke-virtual {v9, v14}, LJ/p;->q(Z)V

    const/4 v12, 0x6

    int-to-float v12, v12

    move-object/from16 v15, v48

    invoke-static {v15, v12}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v13

    invoke-static {v9, v13}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v13, 0x2e

    int-to-float v13, v13

    invoke-static {v15, v13}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v13

    const/16 v14, 0xc

    int-to-float v14, v14

    sget v1, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v1, v1, 0x1b0

    move/from16 v7, v43

    or-int/2addr v1, v7

    invoke-static {v6, v13, v14, v9, v1}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    invoke-static {v15, v14}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v9, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v13

    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v6, 0x0

    invoke-static {v1, v14, v9, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v6, v9, LJ/p;->P:I

    invoke-virtual/range {p11 .. p11}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v9, v13}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual/range {p11 .. p11}, LJ/p;->Z()V

    move/from16 v43, v7

    iget-boolean v7, v9, LJ/p;->O:Z

    if-eqz v7, :cond_2d

    invoke-virtual {v9, v8}, LJ/p;->m(LD2/a;)V

    :goto_20
    move-object/from16 v7, v51

    goto :goto_21

    :cond_2d
    invoke-virtual/range {p11 .. p11}, LJ/p;->i0()V

    goto :goto_20

    :goto_21
    invoke-static {v7, v9, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v9, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v9, LJ/p;->O:Z

    if-nez v1, :cond_2e

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v1, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2f

    :cond_2e
    invoke-static {v6, v9, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2f
    invoke-static {v4, v9, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/16 v6, 0x36

    invoke-static {v1, v2, v9, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v12, v9, LJ/p;->P:I

    invoke-virtual/range {p11 .. p11}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v9, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v14

    invoke-virtual/range {p11 .. p11}, LJ/p;->Z()V

    iget-boolean v6, v9, LJ/p;->O:Z

    if-eqz v6, :cond_30

    invoke-virtual {v9, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_22

    :cond_30
    invoke-virtual/range {p11 .. p11}, LJ/p;->i0()V

    :goto_22
    invoke-static {v7, v9, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v9, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v9, LJ/p;->O:Z

    if-nez v1, :cond_31

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_32

    :cond_31
    invoke-static {v12, v9, v12, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_32
    invoke-static {v4, v9, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v12

    iget-object v1, v11, LW1/b;->j:LD0/J;

    sget-object v21, LI0/y;->j:LI0/y;

    const/16 v6, 0xe

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffff9

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    if-eqz v47, :cond_33

    iget-wide v13, v10, LW1/a;->h:J

    :goto_23
    move-wide/from16 v51, v13

    const/4 v1, 0x0

    const/high16 v6, 0x3f800000    # 1.0f

    goto :goto_24

    :cond_33
    iget-wide v13, v10, LW1/a;->b:J

    goto :goto_23

    :goto_24
    invoke-virtual {v0, v6, v1}, Lt/g0;->g(FZ)LV/q;

    move-result-object v13

    const/16 v31, 0x0

    const/16 v34, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    const/16 v35, 0xc30

    const v36, 0xd7f8

    move-object v6, v15

    const/4 v1, 0x1

    move-wide/from16 v14, v51

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v12, 0x67764c43

    invoke-virtual {v9, v12}, LJ/p;->V(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getExplicit()Z

    move-result v12

    if-eqz v12, :cond_34

    const/4 v12, 0x0

    invoke-static {v9, v12}, LV1/C0;->h(LJ/p;I)V

    goto :goto_25

    :cond_34
    const/4 v12, 0x0

    :goto_25
    invoke-virtual {v9, v12}, LJ/p;->q(Z)V

    const v12, 0x67765306

    invoke-virtual {v9, v12}, LJ/p;->V(I)V

    if-eqz v41, :cond_35

    invoke-static {}, LE1/b;->J()Li0/f;

    move-result-object v12

    iget-wide v14, v10, LW1/a;->k:J

    const/16 v13, 0xd

    int-to-float v13, v13

    invoke-static {v6, v13}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v16

    const/16 v18, 0x1b0

    const/4 v13, 0x0

    move-wide/from16 v19, v14

    move-object/from16 v14, v16

    move-wide/from16 v15, v19

    move-object/from16 v17, p11

    invoke-static/range {v12 .. v18}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :cond_35
    const/4 v12, 0x0

    invoke-virtual {v9, v12}, LJ/p;->q(Z)V

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    const/4 v12, 0x5

    int-to-float v12, v12

    invoke-static {v12}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    const/16 v13, 0x36

    invoke-static {v12, v2, v9, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v12, v9, LJ/p;->P:I

    invoke-virtual/range {p11 .. p11}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v9, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v14

    invoke-virtual/range {p11 .. p11}, LJ/p;->Z()V

    iget-boolean v15, v9, LJ/p;->O:Z

    if-eqz v15, :cond_36

    invoke-virtual {v9, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_26

    :cond_36
    invoke-virtual/range {p11 .. p11}, LJ/p;->i0()V

    :goto_26
    invoke-static {v7, v9, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v9, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v9, LJ/p;->O:Z

    if-nez v2, :cond_37

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_38

    :cond_37
    invoke-static {v12, v9, v12, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_38
    invoke-static {v4, v9, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v12

    iget-wide v14, v10, LW1/a;->c:J

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v0, v3, v2}, Lt/g0;->g(FZ)LV/q;

    move-result-object v13

    const/16 v31, 0x0

    const/16 v34, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    iget-object v2, v11, LW1/b;->k:LD0/J;

    move-object/from16 v32, v2

    const/16 v35, 0xc30

    const v36, 0xd7f8

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x67769b15

    invoke-virtual {v9, v2}, LJ/p;->V(I)V

    if-eqz p7, :cond_39

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_39

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Single"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_39

    const/16 v31, 0x0

    const/16 v34, 0x6

    const-string v12, "\u00b7"

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->e:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    iget-object v2, v11, LW1/b;->k:LD0/J;

    move-object/from16 v32, v2

    const/16 v35, 0x0

    const v36, 0xfffa

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v12

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v0, v3, v2}, Lt/g0;->g(FZ)LV/q;

    move-result-object v13

    const/16 v31, 0x0

    const/16 v34, 0x0

    iget-wide v14, v10, LW1/a;->d:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    iget-object v0, v11, LW1/b;->k:LD0/J;

    move-object/from16 v32, v0

    const/16 v35, 0xc30

    const v36, 0xd7f8

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_39
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    const v0, 0x6f1f8519

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    invoke-static/range {p11 .. p11}, LV1/C0;->w(LJ/p;)Z

    move-result v0

    if-nez v0, :cond_3a

    move/from16 v0, v46

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v9, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v12

    const-wide/high16 v2, 0x4025000000000000L    # 10.5

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v16

    const/16 v25, 0x0

    const/16 v26, 0x0

    iget-object v13, v11, LW1/b;->e:LD0/J;

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xfffffd

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->d:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v35, 0x0

    const v36, 0xfffa

    move-object/from16 v33, p11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_3a
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x2

    int-to-float v0, v0

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v9, v0}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v40, :cond_3b

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v0

    :goto_27
    move-object v12, v0

    goto :goto_28

    :cond_3b
    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v0

    goto :goto_27

    :goto_28
    const/16 v0, 0x22

    int-to-float v7, v0

    const/16 v0, 0x11

    int-to-float v0, v0

    iget-wide v4, v10, LW1/a;->d:J

    if-eqz v40, :cond_3c

    iget-wide v2, v10, LW1/a;->h:J

    goto :goto_29

    :cond_3c
    move-wide v2, v4

    :goto_29
    if-eqz v40, :cond_3d

    const-string v8, "Remove from Liked Songs"

    :goto_2a
    move-object v15, v8

    goto :goto_2b

    :cond_3d
    const-string v8, "Add to Liked Songs"

    goto :goto_2a

    :goto_2b
    const v8, 0x6f1fb0fd

    invoke-virtual {v9, v8}, LJ/p;->V(I)V

    move/from16 v10, v49

    const/16 v8, 0x800

    if-eq v10, v8, :cond_3f

    move/from16 v11, v42

    and-int/lit16 v13, v11, 0x1000

    move-object/from16 v14, p3

    if-eqz v13, :cond_3e

    invoke-virtual {v9, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_3e

    goto :goto_2c

    :cond_3e
    move/from16 v8, v43

    const/4 v1, 0x4

    const/4 v13, 0x0

    goto :goto_2d

    :cond_3f
    move-object/from16 v14, p3

    move/from16 v11, v42

    :goto_2c
    move v13, v1

    move/from16 v8, v43

    const/4 v1, 0x4

    :goto_2d
    if-eq v8, v1, :cond_41

    and-int/lit8 v16, v11, 0x8

    move-wide/from16 v25, v4

    move-object/from16 v5, p0

    if-eqz v16, :cond_40

    invoke-virtual {v9, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_40

    goto :goto_2e

    :cond_40
    const/4 v4, 0x0

    goto :goto_2f

    :cond_41
    move-wide/from16 v25, v4

    move-object/from16 v5, p0

    :goto_2e
    const/4 v4, 0x1

    :goto_2f
    or-int/2addr v4, v13

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v4, :cond_42

    move-object/from16 v4, v50

    if-ne v13, v4, :cond_43

    goto :goto_30

    :cond_42
    move-object/from16 v4, v50

    :goto_30
    new-instance v13, LV1/P;

    const/4 v1, 0x1

    invoke-direct {v13, v14, v5, v1}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v9, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_43
    check-cast v13, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v9, v1}, LJ/p;->q(Z)V

    new-instance v1, Lc0/u;

    invoke-direct {v1, v2, v3}, Lc0/u;-><init>(J)V

    const/16 v17, 0x0

    const/16 v21, 0x0

    const/4 v2, 0x0

    const/high16 v23, 0x30d80000

    const/16 v24, 0x24

    move-object v3, v14

    move-object v14, v2

    move/from16 v16, v40

    move/from16 v18, v7

    move/from16 v19, v0

    move-object/from16 v20, v1

    move-object/from16 v22, p11

    invoke-static/range {v12 .. v24}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-static {}, LE1/b;->N()Li0/f;

    move-result-object v12

    const/16 v0, 0x12

    int-to-float v15, v0

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "More options for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    const v0, 0x6f1fe312

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    const/16 v0, 0x800

    if-eq v10, v0, :cond_45

    and-int/lit16 v0, v11, 0x1000

    if-eqz v0, :cond_44

    invoke-virtual {v9, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_44

    goto :goto_32

    :cond_44
    const/4 v0, 0x0

    :goto_31
    const/4 v1, 0x4

    goto :goto_33

    :cond_45
    :goto_32
    const/4 v0, 0x1

    goto :goto_31

    :goto_33
    if-eq v8, v1, :cond_47

    and-int/lit8 v1, v11, 0x8

    if-eqz v1, :cond_46

    invoke-virtual {v9, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_46

    goto :goto_34

    :cond_46
    const/4 v1, 0x0

    goto :goto_35

    :cond_47
    :goto_34
    const/4 v1, 0x1

    :goto_35
    or-int/2addr v0, v1

    const/high16 v1, 0xe000000

    and-int/2addr v1, v11

    const/high16 v2, 0x4000000

    if-ne v1, v2, :cond_48

    const/4 v1, 0x1

    goto :goto_36

    :cond_48
    const/4 v1, 0x0

    :goto_36
    or-int/2addr v0, v1

    const/high16 v1, 0x70000000

    and-int/2addr v1, v11

    const/high16 v2, 0x20000000

    if-ne v1, v2, :cond_49

    const/4 v1, 0x1

    goto :goto_37

    :cond_49
    const/4 v1, 0x0

    :goto_37
    or-int/2addr v0, v1

    invoke-virtual/range {p11 .. p11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_4b

    if-ne v1, v4, :cond_4a

    goto :goto_38

    :cond_4a
    move-object/from16 p5, v12

    move-wide/from16 v11, v25

    const/4 v14, 0x0

    goto :goto_39

    :cond_4b
    :goto_38
    new-instance v8, LV1/o0;

    const/4 v10, 0x0

    move-object v0, v8

    const/4 v11, 0x1

    const/4 v14, 0x0

    move-object/from16 v1, p3

    move-object/from16 v2, p0

    move-object/from16 v3, v38

    move-object/from16 p5, v12

    move-wide/from16 v11, v25

    move-object/from16 v4, p9

    move v5, v10

    invoke-direct/range {v0 .. v5}, LV1/o0;-><init>(LV1/S2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v9, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v8

    :goto_39
    move-object v13, v1

    check-cast v13, LD2/a;

    invoke-virtual {v9, v14}, LJ/p;->q(Z)V

    new-instance v0, Lc0/u;

    invoke-direct {v0, v11, v12}, Lc0/u;-><init>(J)V

    const/16 v17, 0x0

    const/16 v21, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/high16 v23, 0x30d80000

    const/16 v24, 0x34

    move-wide v3, v11

    move-object/from16 v12, p5

    move v5, v14

    move-object v14, v1

    move v1, v15

    move-object/from16 v15, v16

    move/from16 v16, v2

    move/from16 v18, v7

    move/from16 v19, v1

    move-object/from16 v20, v0

    move-object/from16 v22, p11

    invoke-static/range {v12 .. v24}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const v0, 0x6f2007f4

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    if-eqz v39, :cond_4c

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v12

    const/16 v0, 0x20

    int-to-float v0, v0

    new-instance v1, Lc0/u;

    invoke-direct {v1, v3, v4}, Lc0/u;-><init>(J)V

    shl-int/lit8 v2, v37, 0x3

    and-int/lit8 v2, v2, 0x70

    const v3, 0x30d80c00

    or-int v23, v2, v3

    const/16 v17, 0x0

    const/16 v21, 0x0

    const/4 v14, 0x0

    const-string v15, "Remove"

    const/16 v16, 0x0

    const/16 v24, 0x34

    move-object/from16 v13, v39

    move/from16 v18, v0

    move/from16 v19, v45

    move-object/from16 v20, v1

    move-object/from16 v22, p11

    invoke-static/range {v12 .. v24}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    :cond_4c
    invoke-virtual {v9, v5}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    move-object/from16 v11, v39

    :goto_3a
    invoke-virtual/range {p11 .. p11}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_4d

    new-instance v14, LV1/p0;

    move-object v0, v14

    move-object/from16 v1, p0

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, v38

    move-object/from16 v10, p9

    move/from16 v12, p12

    move/from16 v13, p13

    move-object/from16 v54, v14

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, LV1/p0;-><init>(Lcom/ar/music/app/data/Track;ILV1/j4;LV1/S2;Ljava/util/List;LV/q;ZZLjava/lang/Integer;Ljava/lang/String;LD2/a;III)V

    move-object/from16 v0, v54

    iput-object v0, v15, LJ/s0;->d:LD2/e;

    :cond_4d
    return-void
.end method

.method public static final v(ZFLD2/c;LK2/a;LJ/c0;F)V
    .locals 1

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p1

    const/high16 p4, 0x3f800000    # 1.0f

    invoke-static {p0, p4}, LE1/b;->y(FF)F

    move-result p0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p1, v0

    sub-float/2addr p5, p1

    div-float/2addr p5, p0

    const/4 p0, 0x0

    invoke-static {p5, p0, p4}, LE1/b;->B(FFF)F

    move-result p0

    iget p1, p3, LK2/a;->b:F

    iget p3, p3, LK2/a;->a:F

    sub-float/2addr p1, p3

    mul-float/2addr p1, p0

    add-float/2addr p1, p3

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    invoke-interface {p2, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public static final w(LJ/p;)Z
    .locals 3

    const v0, -0x43fa7f42

    invoke-virtual {p0, v0}, LJ/p;->V(I)V

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {p0, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/res/Configuration;

    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v1, 0x208

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    invoke-virtual {p0, v2}, LJ/p;->q(Z)V

    return v0
.end method
