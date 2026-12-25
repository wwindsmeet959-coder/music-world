.class public abstract LG/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x30

    int-to-float v0, v0

    sput v0, LG/y;->a:F

    sput v0, LG/y;->b:F

    const/16 v0, 0xc

    int-to-float v0, v0

    sput v0, LG/y;->c:F

    const/16 v0, 0x8

    int-to-float v0, v0

    sput v0, LG/y;->d:F

    const/16 v0, 0x70

    int-to-float v0, v0

    sput v0, LG/y;->e:F

    const/16 v0, 0x118

    int-to-float v0, v0

    sput v0, LG/y;->f:F

    return-void
.end method

.method public static final a(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;LJ/p;I)V
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p3

    move-wide/from16 v13, p5

    move/from16 v0, p7

    move-object/from16 v15, p9

    move-object/from16 v12, p10

    move/from16 v11, p11

    const/16 v2, 0x30

    const v3, -0x906ed38

    invoke-virtual {v12, v3}, LJ/p;->X(I)LJ/p;

    const/4 v3, 0x6

    and-int/lit8 v4, v11, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v12, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v11

    goto :goto_1

    :cond_1
    move v4, v11

    :goto_1
    and-int/lit8 v7, v11, 0x30

    if-nez v7, :cond_4

    and-int/lit8 v7, v11, 0x40

    if-nez v7, :cond_2

    invoke-virtual {v12, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    goto :goto_2

    :cond_2
    invoke-virtual {v12, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    :goto_2
    if-eqz v7, :cond_3

    const/16 v7, 0x20

    goto :goto_3

    :cond_3
    const/16 v7, 0x10

    :goto_3
    or-int/2addr v4, v7

    :cond_4
    and-int/lit16 v7, v11, 0x180

    if-nez v7, :cond_6

    move-object/from16 v7, p2

    invoke-virtual {v12, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_5

    const/16 v18, 0x100

    goto :goto_4

    :cond_5
    const/16 v18, 0x80

    :goto_4
    or-int v4, v4, v18

    goto :goto_5

    :cond_6
    move-object/from16 v7, p2

    :goto_5
    and-int/lit16 v5, v11, 0xc00

    if-nez v5, :cond_8

    invoke-virtual {v12, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    const/16 v5, 0x800

    goto :goto_6

    :cond_7
    const/16 v5, 0x400

    :goto_6
    or-int/2addr v4, v5

    :cond_8
    and-int/lit16 v5, v11, 0x6000

    if-nez v5, :cond_a

    move-object/from16 v5, p4

    invoke-virtual {v12, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_9

    const/16 v19, 0x4000

    goto :goto_7

    :cond_9
    const/16 v19, 0x2000

    :goto_7
    or-int v4, v4, v19

    goto :goto_8

    :cond_a
    move-object/from16 v5, p4

    :goto_8
    const/high16 v19, 0x30000

    and-int v19, v11, v19

    if-nez v19, :cond_c

    invoke-virtual {v12, v13, v14}, LJ/p;->f(J)Z

    move-result v19

    if-eqz v19, :cond_b

    const/high16 v19, 0x20000

    goto :goto_9

    :cond_b
    const/high16 v19, 0x10000

    :goto_9
    or-int v4, v4, v19

    :cond_c
    const/high16 v19, 0x180000

    and-int v19, v11, v19

    if-nez v19, :cond_e

    invoke-virtual {v12, v0}, LJ/p;->d(F)Z

    move-result v19

    if-eqz v19, :cond_d

    const/high16 v19, 0x100000

    goto :goto_a

    :cond_d
    const/high16 v19, 0x80000

    :goto_a
    or-int v4, v4, v19

    :cond_e
    const/high16 v19, 0xc00000

    and-int v19, v11, v19

    move/from16 v10, p8

    if-nez v19, :cond_10

    invoke-virtual {v12, v10}, LJ/p;->d(F)Z

    move-result v20

    if-eqz v20, :cond_f

    const/high16 v20, 0x800000

    goto :goto_b

    :cond_f
    const/high16 v20, 0x400000

    :goto_b
    or-int v4, v4, v20

    :cond_10
    const/high16 v20, 0x6000000

    and-int v20, v11, v20

    const/4 v6, 0x0

    if-nez v20, :cond_12

    invoke-virtual {v12, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_11

    const/high16 v20, 0x4000000

    goto :goto_c

    :cond_11
    const/high16 v20, 0x2000000

    :goto_c
    or-int v4, v4, v20

    :cond_12
    const/high16 v20, 0x30000000

    and-int v20, v11, v20

    if-nez v20, :cond_14

    invoke-virtual {v12, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_13

    const/high16 v20, 0x20000000

    goto :goto_d

    :cond_13
    const/high16 v20, 0x10000000

    :goto_d
    or-int v4, v4, v20

    :cond_14
    const v20, 0x12492493

    and-int v6, v4, v20

    const v3, 0x12492492

    if-ne v6, v3, :cond_16

    invoke-virtual/range {p10 .. p10}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_15

    goto :goto_e

    :cond_15
    invoke-virtual/range {p10 .. p10}, LJ/p;->Q()V

    move-object v3, v12

    goto/16 :goto_1f

    :cond_16
    :goto_e
    shr-int/lit8 v3, v4, 0x3

    and-int/lit8 v3, v3, 0xe

    or-int/2addr v2, v3

    sget v3, Lo/l0;->a:I

    and-int/lit8 v3, v2, 0xe

    const/4 v6, 0x6

    xor-int/2addr v3, v6

    const/4 v6, 0x4

    if-le v3, v6, :cond_17

    invoke-virtual {v12, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    :cond_17
    const/4 v3, 0x6

    and-int/2addr v2, v3

    if-ne v2, v6, :cond_19

    :cond_18
    const/4 v2, 0x1

    goto :goto_f

    :cond_19
    const/4 v2, 0x0

    :goto_f
    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v6, LJ/l;->a:LJ/W;

    if-nez v2, :cond_1a

    if-ne v3, v6, :cond_1b

    :cond_1a
    new-instance v3, Lo/h0;

    const-string v2, "DropDownMenu"

    const/4 v5, 0x0

    invoke-direct {v3, v8, v5, v2}, Lo/h0;-><init>(Lo/M;Lo/h0;Ljava/lang/String;)V

    invoke-virtual {v12, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v3, Lo/h0;

    const v2, 0x3d71e83b

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    iget-object v2, v8, Lo/M;->c:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    const/4 v5, 0x0

    invoke-virtual {v3, v2, v12, v5}, Lo/h0;->a(Ljava/lang/Object;LJ/p;I)V

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_1c

    if-ne v5, v6, :cond_1d

    :cond_1c
    new-instance v5, Lo/k0;

    const/4 v2, 0x0

    invoke-direct {v5, v3, v2}, Lo/k0;-><init>(Lo/h0;I)V

    invoke-virtual {v12, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v5, LD2/c;

    invoke-static {v3, v5, v12}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    sget-object v2, Lo/o0;->a:Lo/n0;

    invoke-virtual {v3}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const v5, 0x7f7efbe4

    invoke-virtual {v12, v5}, LJ/p;->V(I)V

    const v21, 0x3f4ccccd    # 0.8f

    const/high16 v22, 0x3f800000    # 1.0f

    if-eqz v2, :cond_1e

    move/from16 v2, v22

    :goto_10
    const/4 v5, 0x0

    goto :goto_11

    :cond_1e
    move/from16 v2, v21

    goto :goto_10

    :goto_11
    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iget-object v5, v3, Lo/h0;->d:LJ/j0;

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ljava/lang/Boolean;

    invoke-virtual/range {v23 .. v23}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v23

    const v7, 0x7f7efbe4

    invoke-virtual {v12, v7}, LJ/p;->V(I)V

    if-eqz v23, :cond_1f

    move/from16 v21, v22

    :cond_1f
    const/4 v7, 0x0

    invoke-virtual {v12, v7}, LJ/p;->q(Z)V

    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v3}, Lo/h0;->f()Lo/c0;

    move-result-object v10

    const v11, 0x3d92afbf

    invoke-virtual {v12, v11}, LJ/p;->V(I)V

    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v10, v11, v0}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_20

    sget-object v10, Lo/y;->b:Lo/u;

    const/16 v13, 0x78

    const/4 v1, 0x0

    const/4 v14, 0x2

    invoke-static {v13, v1, v10, v14}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v10

    move v13, v1

    const/4 v1, 0x1

    goto :goto_12

    :cond_20
    const/4 v1, 0x0

    const/16 v10, 0x4a

    const/4 v1, 0x1

    const/4 v13, 0x4

    const/4 v14, 0x0

    invoke-static {v1, v10, v14, v13}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v10

    const/4 v13, 0x0

    :goto_12
    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    invoke-static {v3, v2, v7, v10, v12}, Lo/l0;->b(Lo/h0;Ljava/lang/Float;Ljava/lang/Float;Lo/m0;LJ/p;)Lo/d0;

    move-result-object v7

    invoke-virtual {v3}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const v10, -0xeddbe08

    invoke-virtual {v12, v10}, LJ/p;->V(I)V

    const/4 v13, 0x0

    if-eqz v2, :cond_21

    move/from16 v2, v22

    :goto_13
    const/4 v14, 0x0

    goto :goto_14

    :cond_21
    move v2, v13

    goto :goto_13

    :goto_14
    invoke-virtual {v12, v14}, LJ/p;->q(Z)V

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-virtual {v12, v10}, LJ/p;->V(I)V

    if-eqz v5, :cond_22

    :goto_15
    const/4 v5, 0x0

    goto :goto_16

    :cond_22
    move/from16 v22, v13

    goto :goto_15

    :goto_16
    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v3}, Lo/h0;->f()Lo/c0;

    move-result-object v13

    const v14, -0x50ca0a2d

    invoke-virtual {v12, v14}, LJ/p;->V(I)V

    invoke-virtual {v13, v11, v0}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    const/16 v0, 0x1e

    const/4 v11, 0x6

    const/4 v13, 0x0

    invoke-static {v0, v5, v13, v11}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v0

    goto :goto_17

    :cond_23
    const/4 v11, 0x6

    const/4 v13, 0x0

    const/16 v0, 0x4b

    invoke-static {v0, v5, v13, v11}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v0

    :goto_17
    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-static {v3, v2, v10, v0, v12}, Lo/l0;->b(Lo/h0;Ljava/lang/Float;Ljava/lang/Float;Lo/m0;LJ/p;)Lo/d0;

    move-result-object v0

    sget-object v2, Lv0/r0;->a:LJ/Y0;

    invoke-virtual {v12, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    sget-object v10, LV/n;->a:LV/n;

    invoke-virtual {v12, v3}, LJ/p;->h(Z)Z

    move-result v2

    invoke-virtual {v12, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    and-int/lit8 v5, v4, 0x70

    const/16 v11, 0x20

    if-eq v5, v11, :cond_25

    and-int/lit8 v5, v4, 0x40

    if-eqz v5, :cond_24

    invoke-virtual {v12, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_24

    goto :goto_18

    :cond_24
    const/4 v5, 0x0

    goto :goto_19

    :cond_25
    :goto_18
    move v5, v1

    :goto_19
    or-int/2addr v2, v5

    invoke-virtual {v12, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    and-int/lit16 v4, v4, 0x380

    const/16 v5, 0x100

    if-ne v4, v5, :cond_26

    goto :goto_1a

    :cond_26
    const/4 v1, 0x0

    :goto_1a
    or-int/2addr v1, v2

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_27

    if-ne v2, v6, :cond_28

    :cond_27
    new-instance v1, LG/t;

    move-object v2, v1

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object v6, v7

    move-object v7, v0

    invoke-direct/range {v2 .. v7}, LG/t;-><init>(ZLo/M;LJ/c0;Lo/d0;Lo/d0;)V

    invoke-virtual {v12, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_28
    check-cast v2, LD2/c;

    invoke-static {v10, v2}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v11

    new-instance v0, LG/u;

    const/4 v2, 0x0

    move-object/from16 v1, p0

    invoke-direct {v0, v1, v9, v15, v2}, LG/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v2, 0x5dca9b0d

    invoke-static {v2, v0, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v17

    sget-object v0, LG/J;->a:LJ/z;

    sget-object v0, LG/h;->a:LJ/Y0;

    const v0, -0x64310eb0

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    sget-object v0, LG/h;->a:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LG/f;

    iget-wide v2, v0, LG/f;->a:J

    move-wide/from16 v4, p5

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_29

    iget-wide v2, v0, LG/f;->b:J

    goto/16 :goto_1c

    :cond_29
    iget-wide v2, v0, LG/f;->f:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2a

    iget-wide v2, v0, LG/f;->g:J

    goto/16 :goto_1c

    :cond_2a
    iget-wide v2, v0, LG/f;->j:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2b

    iget-wide v2, v0, LG/f;->k:J

    goto/16 :goto_1c

    :cond_2b
    iget-wide v2, v0, LG/f;->n:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2c

    iget-wide v2, v0, LG/f;->o:J

    goto/16 :goto_1c

    :cond_2c
    iget-wide v2, v0, LG/f;->w:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2d

    iget-wide v2, v0, LG/f;->x:J

    goto/16 :goto_1c

    :cond_2d
    iget-wide v2, v0, LG/f;->c:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2e

    iget-wide v2, v0, LG/f;->d:J

    goto/16 :goto_1c

    :cond_2e
    iget-wide v2, v0, LG/f;->h:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_2f

    iget-wide v2, v0, LG/f;->i:J

    goto/16 :goto_1c

    :cond_2f
    iget-wide v2, v0, LG/f;->l:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_30

    iget-wide v2, v0, LG/f;->m:J

    goto/16 :goto_1c

    :cond_30
    iget-wide v2, v0, LG/f;->y:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_31

    iget-wide v2, v0, LG/f;->z:J

    goto :goto_1c

    :cond_31
    iget-wide v2, v0, LG/f;->u:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_32

    iget-wide v2, v0, LG/f;->v:J

    goto :goto_1c

    :cond_32
    iget-wide v2, v0, LG/f;->p:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    iget-wide v6, v0, LG/f;->q:J

    if-eqz v2, :cond_33

    :goto_1b
    move-wide v2, v6

    goto :goto_1c

    :cond_33
    iget-wide v2, v0, LG/f;->r:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_34

    iget-wide v2, v0, LG/f;->s:J

    goto :goto_1c

    :cond_34
    iget-wide v2, v0, LG/f;->D:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_35

    goto :goto_1b

    :cond_35
    iget-wide v2, v0, LG/f;->F:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_36

    goto :goto_1b

    :cond_36
    iget-wide v2, v0, LG/f;->G:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_37

    goto :goto_1b

    :cond_37
    iget-wide v2, v0, LG/f;->H:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_38

    goto :goto_1b

    :cond_38
    iget-wide v2, v0, LG/f;->I:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v2

    if-eqz v2, :cond_39

    goto :goto_1b

    :cond_39
    iget-wide v2, v0, LG/f;->J:J

    invoke-static {v4, v5, v2, v3}, Lc0/u;->d(JJ)Z

    move-result v0

    if-eqz v0, :cond_3a

    goto :goto_1b

    :cond_3a
    sget-wide v2, Lc0/u;->h:J

    :goto_1c
    const-wide/16 v6, 0x10

    cmp-long v0, v2, v6

    if-eqz v0, :cond_3b

    :goto_1d
    const/4 v0, 0x0

    goto :goto_1e

    :cond_3b
    sget-object v0, LG/j;->a:LJ/z;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc0/u;

    iget-wide v2, v0, Lc0/u;->a:J

    goto :goto_1d

    :goto_1e
    invoke-virtual {v12, v0}, LJ/p;->q(Z)V

    sget-object v0, LG/J;->a:LJ/z;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LP0/e;

    iget v6, v6, LP0/e;->d:F

    add-float v6, v6, p7

    sget-object v7, LG/j;->a:LJ/z;

    new-instance v10, Lc0/u;

    invoke-direct {v10, v2, v3}, Lc0/u;-><init>(J)V

    invoke-virtual {v7, v10}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v2

    new-instance v3, LP0/e;

    invoke-direct {v3, v6}, LP0/e;-><init>(F)V

    invoke-virtual {v0, v3}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v0

    filled-new-array {v2, v0}, [LJ/q0;

    move-result-object v0

    new-instance v2, LG/I;

    move-object v10, v2

    move-object v3, v12

    move-object/from16 v12, p4

    move-wide/from16 v13, p5

    move v15, v6

    move/from16 v16, p8

    invoke-direct/range {v10 .. v17}, LG/I;-><init>(LV/q;Lc0/P;JFFLR/a;)V

    const v4, -0x43a11cd

    invoke-static {v4, v2, v3}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/16 v4, 0x38

    invoke-static {v0, v2, v3, v4}, LJ/d;->b([LJ/q0;LR/a;LJ/p;I)V

    :goto_1f
    invoke-virtual/range {p10 .. p10}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_3c

    new-instance v13, LG/v;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, LG/v;-><init>(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;I)V

    iput-object v13, v12, LJ/s0;->d:LD2/e;

    :cond_3c
    return-void
.end method

.method public static final b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V
    .locals 17

    move-object/from16 v8, p7

    move-object/from16 v0, p9

    move/from16 v10, p10

    const v1, -0x5d43aee9

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v10, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v10

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v2, v10

    :goto_1
    and-int/lit8 v3, v10, 0x30

    move-object/from16 v9, p1

    if-nez v3, :cond_3

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v10, 0x180

    move-object/from16 v7, p2

    if-nez v3, :cond_5

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v3, v10, 0xc00

    move-object/from16 v6, p3

    if-nez v3, :cond_7

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v10, 0x6000

    move-object/from16 v5, p4

    if-nez v3, :cond_9

    invoke-virtual {v0, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x4000

    goto :goto_5

    :cond_8
    const/16 v3, 0x2000

    :goto_5
    or-int/2addr v2, v3

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v10

    move/from16 v4, p5

    if-nez v3, :cond_b

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v2, v3

    :cond_b
    const/high16 v3, 0x180000

    and-int/2addr v3, v10

    if-nez v3, :cond_d

    move-object/from16 v3, p6

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/high16 v11, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v11, 0x80000

    :goto_7
    or-int/2addr v2, v11

    goto :goto_8

    :cond_d
    move-object/from16 v3, p6

    :goto_8
    const/high16 v11, 0xc00000

    and-int/2addr v11, v10

    if-nez v11, :cond_f

    invoke-virtual {v0, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_e

    const/high16 v11, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v11, 0x400000

    :goto_9
    or-int/2addr v2, v11

    :cond_f
    const/high16 v11, 0x6000000

    and-int/2addr v11, v10

    move-object/from16 v15, p8

    if-nez v11, :cond_11

    invoke-virtual {v0, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_10

    const/high16 v11, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v11, 0x2000000

    :goto_a
    or-int/2addr v2, v11

    :cond_11
    const v11, 0x2492493

    and-int/2addr v2, v11

    const v11, 0x2492492

    if-ne v2, v11, :cond_13

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_12

    goto :goto_b

    :cond_12
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_13
    :goto_b
    const/4 v2, 0x1

    const/4 v11, 0x6

    invoke-static {v11, v11, v0, v2}, LG/B;->a(IILJ/p;Z)Lp/Z;

    move-result-object v13

    const/16 v16, 0x18

    move-object/from16 v11, p2

    move-object/from16 v12, p8

    move/from16 v14, p5

    move-object/from16 v15, p1

    invoke-static/range {v11 .. v16}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v11

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v11, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v11

    sget v12, LG/y;->b:F

    sget v13, LG/y;->f:F

    sget v14, LG/y;->e:F

    const/high16 v15, 0x7fc00000    # Float.NaN

    invoke-static {v11, v14, v12, v13, v15}, Landroidx/compose/foundation/layout/a;->v(LV/q;FFFF)LV/q;

    move-result-object v11

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v11

    sget-object v12, LV/b;->n:LV/h;

    sget-object v13, Lt/i;->a:Lt/g0;

    const/16 v14, 0x30

    invoke-static {v13, v12, v0, v14}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v12

    iget v13, v0, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v0, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v14, v0, LJ/p;->O:Z

    if-eqz v14, :cond_14

    invoke-virtual {v0, v2}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_14
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_c
    sget-object v2, Lu0/j;->f:Lu0/h;

    invoke-static {v2, v0, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v0, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v0, LJ/p;->O:Z

    if-nez v12, :cond_15

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_16

    :cond_15
    invoke-static {v13, v0, v13, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, LG/O;->a:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/N;

    iget-object v11, v2, LG/N;->m:LD0/J;

    new-instance v12, LG/x;

    const/4 v13, 0x1

    move-object v2, v12

    move-object/from16 v3, p3

    move-object/from16 v4, p6

    move/from16 v5, p5

    move-object/from16 v6, p4

    move-object/from16 v7, p0

    invoke-direct/range {v2 .. v7}, LG/x;-><init>(LD2/e;LG/s;ZLD2/e;LR/a;)V

    const v2, 0x3f7b66ec

    invoke-static {v2, v12, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/16 v3, 0x30

    invoke-static {v11, v2, v0, v3}, LG/M;->a(LD0/J;LR/a;LJ/p;I)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_17

    new-instance v13, LG/d;

    const/4 v11, 0x1

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p10

    invoke-direct/range {v0 .. v11}, LG/d;-><init>(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;II)V

    iput-object v13, v12, LJ/s0;->d:LD2/e;

    :cond_17
    return-void
.end method
