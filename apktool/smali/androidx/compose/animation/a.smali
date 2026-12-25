.class public abstract Landroidx/compose/animation/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v0, p5

    move/from16 v6, p6

    const/16 v7, 0x180

    sget-object v8, Ln/g;->f:Ln/g;

    sget-object v9, Ln/i;->e:Ln/i;

    const v10, -0x352a56be    # -7001249.0f

    invoke-virtual {v0, v10}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v10, v6, 0x6

    const/4 v11, 0x4

    if-nez v10, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_0

    move v10, v11

    goto :goto_0

    :cond_0
    const/4 v10, 0x2

    :goto_0
    or-int/2addr v10, v6

    goto :goto_1

    :cond_1
    move v10, v6

    :goto_1
    and-int/lit8 v12, v6, 0x30

    if-nez v12, :cond_3

    invoke-virtual {v0, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v10, v8

    :cond_3
    and-int/lit16 v8, v6, 0x180

    if-nez v8, :cond_5

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_3

    :cond_4
    const/16 v8, 0x80

    :goto_3
    or-int/2addr v10, v8

    :cond_5
    and-int/lit16 v8, v6, 0xc00

    if-nez v8, :cond_7

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/16 v8, 0x800

    goto :goto_4

    :cond_6
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v10, v8

    :cond_7
    and-int/lit16 v8, v6, 0x6000

    if-nez v8, :cond_9

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    const/16 v8, 0x4000

    goto :goto_5

    :cond_8
    const/16 v8, 0x2000

    :goto_5
    or-int/2addr v10, v8

    :cond_9
    const/high16 v8, 0x30000

    and-int/2addr v8, v6

    if-nez v8, :cond_b

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    const/high16 v8, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v8, 0x10000

    :goto_6
    or-int/2addr v10, v8

    :cond_b
    const/high16 v8, 0x180000

    or-int/2addr v8, v10

    const/high16 v10, 0xc00000

    and-int/2addr v10, v6

    if-nez v10, :cond_d

    invoke-virtual {v0, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c

    const/high16 v10, 0x800000

    goto :goto_7

    :cond_c
    const/high16 v10, 0x400000

    :goto_7
    or-int/2addr v8, v10

    :cond_d
    const v10, 0x492493

    and-int/2addr v10, v8

    const v12, 0x492492

    if-ne v10, v12, :cond_f

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v10

    if-nez v10, :cond_e

    goto :goto_9

    :cond_e
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    :goto_8
    move-object v7, v5

    move-object v5, v2

    goto/16 :goto_1d

    :cond_f
    :goto_9
    iget-object v10, v1, Lo/h0;->d:LJ/j0;

    invoke-virtual {v10}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    const/4 v13, 0x0

    if-nez v12, :cond_11

    invoke-virtual/range {p0 .. p0}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    if-nez v12, :cond_11

    invoke-virtual/range {p0 .. p0}, Lo/h0;->g()Z

    move-result v12

    if-nez v12, :cond_11

    invoke-virtual/range {p0 .. p0}, Lo/h0;->d()Z

    move-result v12

    if-eqz v12, :cond_10

    goto :goto_a

    :cond_10
    const v7, 0x6ab53bda

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    goto :goto_8

    :cond_11
    :goto_a
    const v12, 0x6a9260d1

    invoke-virtual {v0, v12}, LJ/p;->V(I)V

    and-int/lit8 v12, v8, 0xe

    or-int/lit8 v14, v12, 0x30

    and-int/lit8 v15, v14, 0xe

    xor-int/lit8 v7, v15, 0x6

    if-le v7, v11, :cond_12

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_13

    :cond_12
    and-int/lit8 v7, v14, 0x6

    if-ne v7, v11, :cond_14

    :cond_13
    const/4 v7, 0x1

    goto :goto_b

    :cond_14
    const/4 v7, 0x0

    :goto_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v7, :cond_15

    if-ne v14, v13, :cond_16

    :cond_15
    invoke-virtual/range {p0 .. p0}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v0, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    invoke-virtual/range {p0 .. p0}, Lo/h0;->g()Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-virtual/range {p0 .. p0}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v14

    :cond_17
    const v7, -0x1bd001fd

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-static {v1, v14, v0}, Landroidx/compose/animation/a;->d(Lo/h0;Ljava/lang/Object;LJ/p;)Ln/l;

    move-result-object v14

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    invoke-virtual {v10}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-static {v1, v10, v0}, Landroidx/compose/animation/a;->d(Lo/h0;Ljava/lang/Object;LJ/p;)Ln/l;

    move-result-object v7

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    or-int/lit16 v10, v15, 0xc00

    sget v11, Lo/l0;->a:I

    and-int/lit8 v11, v10, 0xe

    xor-int/lit8 v11, v11, 0x6

    const/4 v15, 0x4

    if-le v11, v15, :cond_18

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_19

    :cond_18
    and-int/lit8 v6, v10, 0x6

    if-ne v6, v15, :cond_1a

    :cond_19
    const/4 v6, 0x1

    goto :goto_c

    :cond_1a
    const/4 v6, 0x0

    :goto_c
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v6, :cond_1c

    if-ne v15, v13, :cond_1b

    goto :goto_d

    :cond_1b
    move/from16 v17, v8

    goto :goto_e

    :cond_1c
    :goto_d
    new-instance v15, Lo/h0;

    new-instance v6, Lo/M;

    invoke-direct {v6, v14}, Lo/M;-><init>(Ljava/lang/Object;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v17, v8

    iget-object v8, v1, Lo/h0;->c:Ljava/lang/String;

    const-string v2, " > EnterExitTransition"

    invoke-static {v5, v8, v2}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v15, v6, v1, v2}, Lo/h0;-><init>(Lo/M;Lo/h0;Ljava/lang/String;)V

    invoke-virtual {v0, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_e
    move-object v2, v15

    check-cast v2, Lo/h0;

    const/4 v5, 0x4

    if-le v11, v5, :cond_1d

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1e

    :cond_1d
    and-int/lit8 v6, v10, 0x6

    if-ne v6, v5, :cond_1f

    :cond_1e
    const/4 v5, 0x1

    goto :goto_f

    :cond_1f
    const/4 v5, 0x0

    :goto_f
    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_20

    if-ne v6, v13, :cond_21

    :cond_20
    new-instance v6, LA/w;

    const/16 v5, 0x13

    invoke-direct {v6, v1, v2, v5}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_21
    check-cast v6, LD2/c;

    invoke-static {v2, v6, v0}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual/range {p0 .. p0}, Lo/h0;->g()Z

    move-result v5

    if-eqz v5, :cond_22

    invoke-virtual {v2, v14, v7}, Lo/h0;->k(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_10

    :cond_22
    invoke-virtual {v2, v7}, Lo/h0;->l(Ljava/lang/Object;)V

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v6, v2, Lo/h0;->k:LJ/j0;

    invoke-virtual {v6, v5}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_10
    invoke-static {v9, v0}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v5

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v6

    iget-object v7, v2, Lo/h0;->d:LJ/j0;

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v9, v6, v8}, Ln/i;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v8, v9

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    const/4 v10, 0x0

    if-nez v8, :cond_23

    if-ne v9, v13, :cond_24

    :cond_23
    new-instance v9, Ln/f;

    invoke-direct {v9, v2, v5, v10}, Ln/f;-><init>(Lo/h0;LJ/c0;Lu2/d;)V

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v9, LD2/e;

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v8, LJ/W;->i:LJ/W;

    if-ne v5, v13, :cond_25

    invoke-static {v6, v8}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v5

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    check-cast v5, LJ/c0;

    sget-object v6, Lq2/y;->a:Lq2/y;

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v11, :cond_26

    if-ne v14, v13, :cond_27

    :cond_26
    new-instance v14, LJ/O0;

    invoke-direct {v14, v9, v5, v10}, LJ/O0;-><init>(LD2/e;LJ/c0;Lu2/d;)V

    invoke-virtual {v0, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    check-cast v14, LD2/e;

    invoke-static {v14, v0, v6}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v6

    sget-object v9, Ln/l;->f:Ln/l;

    if-ne v6, v9, :cond_29

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_29

    invoke-interface {v5}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_28

    goto :goto_11

    :cond_28
    const v2, 0x6ab5249a

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    move-object/from16 v5, p1

    move-object/from16 v7, p4

    const/4 v2, 0x0

    goto/16 :goto_1c

    :cond_29
    :goto_11
    const v5, 0x6a9ffbb7

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const/4 v5, 0x4

    if-ne v12, v5, :cond_2a

    const/4 v5, 0x1

    goto :goto_12

    :cond_2a
    const/4 v5, 0x0

    :goto_12
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_2b

    if-ne v6, v13, :cond_2c

    :cond_2b
    new-instance v6, Ln/j;

    invoke-direct {v6}, Ln/j;-><init>()V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2c
    check-cast v6, Ln/j;

    sget-object v5, Ln/q;->a:Lo/S;

    sget-object v5, Ln/o;->e:Ln/o;

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_2d

    if-ne v11, v13, :cond_2e

    :cond_2d
    invoke-static {v3, v8}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v11

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2e
    check-cast v11, LJ/c0;

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v12

    sget-object v14, Ln/l;->e:Ln/l;

    if-ne v9, v12, :cond_30

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v14, :cond_30

    invoke-virtual {v2}, Lo/h0;->g()Z

    move-result v9

    if-eqz v9, :cond_2f

    invoke-interface {v11, v3}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_13

    :cond_2f
    sget-object v9, Ln/v;->b:Ln/v;

    invoke-interface {v11, v9}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_13

    :cond_30
    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v14, :cond_31

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ln/v;

    invoke-virtual {v9, v3}, Ln/v;->a(Ln/v;)Ln/v;

    move-result-object v9

    invoke-interface {v11, v9}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_31
    :goto_13
    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ln/v;

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_32

    if-ne v12, v13, :cond_33

    :cond_32
    invoke-static {v4, v8}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v12

    invoke-virtual {v0, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_33
    check-cast v12, LJ/c0;

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v11

    if-ne v8, v11, :cond_35

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v14, :cond_35

    invoke-virtual {v2}, Lo/h0;->g()Z

    move-result v7

    if-eqz v7, :cond_34

    invoke-interface {v12, v4}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_14

    :cond_34
    sget-object v7, Ln/w;->b:Ln/w;

    invoke-interface {v12, v7}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_14

    :cond_35
    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v14, :cond_36

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ln/w;

    invoke-virtual {v7, v4}, Ln/w;->a(Ln/w;)Ln/w;

    move-result-object v7

    invoke-interface {v12, v7}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_36
    :goto_14
    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ln/w;

    iget-object v8, v9, Ln/v;->a:Ln/E;

    iget-object v8, v8, Ln/E;->b:Ln/C;

    if-nez v8, :cond_38

    iget-object v8, v7, Ln/w;->a:Ln/E;

    iget-object v8, v8, Ln/E;->b:Ln/C;

    if-eqz v8, :cond_37

    goto :goto_15

    :cond_37
    const/4 v8, 0x0

    goto :goto_16

    :cond_38
    :goto_15
    const/4 v8, 0x1

    :goto_16
    iget-object v11, v7, Ln/w;->a:Ln/E;

    if-eqz v8, :cond_3a

    const v8, -0x30f533db

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    sget-object v8, Lo/o0;->g:Lo/n0;

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v13, :cond_39

    const-string v11, "Built-in slide"

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_39
    check-cast v11, Ljava/lang/String;

    const/16 v12, 0x180

    invoke-static {v2, v8, v11, v0, v12}, Lo/l0;->a(Lo/h0;Lo/n0;Ljava/lang/String;LJ/p;I)Lo/b0;

    move-result-object v8

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    move-object/from16 v22, v8

    goto :goto_17

    :cond_3a
    const/4 v11, 0x0

    const v8, -0x30f3b590

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    move-object/from16 v22, v10

    :goto_17
    const v8, -0x30f0fa21

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    const v8, -0x30edb141

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    iget-object v8, v9, Ln/v;->a:Ln/E;

    iget-object v12, v7, Ln/w;->a:Ln/E;

    const/4 v12, 0x1

    xor-int/lit8 v14, v11, 0x1

    iget-object v8, v8, Ln/E;->a:Ln/x;

    if-nez v8, :cond_3c

    iget-object v8, v7, Ln/w;->a:Ln/E;

    iget-object v8, v8, Ln/E;->a:Ln/x;

    if-eqz v8, :cond_3b

    goto :goto_18

    :cond_3b
    const/4 v8, 0x0

    goto :goto_19

    :cond_3c
    :goto_18
    const/4 v8, 0x1

    :goto_19
    iget-object v11, v7, Ln/w;->a:Ln/E;

    if-eqz v8, :cond_3e

    const v8, -0x28419f14

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    sget-object v8, Lo/o0;->a:Lo/n0;

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v13, :cond_3d

    const-string v11, "Built-in alpha"

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    check-cast v11, Ljava/lang/String;

    const/16 v12, 0x180

    invoke-static {v2, v8, v11, v0, v12}, Lo/l0;->a(Lo/h0;Lo/n0;Ljava/lang/String;LJ/p;I)Lo/b0;

    move-result-object v8

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    goto :goto_1a

    :cond_3e
    const/4 v11, 0x0

    const v8, -0x283f88d1

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    move-object v8, v10

    :goto_1a
    const v12, -0x283c8d71

    invoke-virtual {v0, v12}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    const v12, -0x28392d51

    invoke-virtual {v0, v12}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    invoke-virtual {v0, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v0, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v0, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_3f

    if-ne v12, v13, :cond_40

    :cond_3f
    new-instance v12, Ln/m;

    invoke-direct {v12, v8, v2, v9, v7}, Ln/m;-><init>(Lo/b0;Lo/h0;Ln/v;Ln/w;)V

    invoke-virtual {v0, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_40
    move-object/from16 v26, v12

    check-cast v26, Ln/m;

    sget-object v8, LV/n;->a:LV/n;

    invoke-virtual {v0, v14}, LJ/p;->h(Z)Z

    move-result v11

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_41

    if-ne v12, v13, :cond_42

    :cond_41
    new-instance v12, Ln/p;

    invoke-direct {v12, v5, v14}, Ln/p;-><init>(LD2/a;Z)V

    invoke-virtual {v0, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_42
    check-cast v12, LD2/c;

    invoke-static {v8, v12}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v11

    new-instance v12, Landroidx/compose/animation/EnterExitTransitionElement;

    move-object/from16 v18, v12

    move-object/from16 v19, v2

    move-object/from16 v20, v10

    move-object/from16 v21, v10

    move-object/from16 v23, v9

    move-object/from16 v24, v7

    move-object/from16 v25, v5

    invoke-direct/range {v18 .. v26}, Landroidx/compose/animation/EnterExitTransitionElement;-><init>(Lo/h0;Lo/b0;Lo/b0;Lo/b0;Ln/v;Ln/w;LD2/a;Ln/m;)V

    invoke-interface {v11, v12}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    const v5, 0x5e47d710    # 3.599999E18f

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    invoke-interface {v2, v8}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    move-object/from16 v5, p1

    invoke-interface {v5, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v13, :cond_43

    new-instance v7, Ln/c;

    invoke-direct {v7, v6}, Ln/c;-><init>(Ln/j;)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_43
    check-cast v7, Ln/c;

    iget v8, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v10, Lu0/k;->c:Lu0/j;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_44

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_1b

    :cond_44
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_1b
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v0, LJ/p;->O:Z

    if-nez v9, :cond_45

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_46

    :cond_45
    invoke-static {v8, v0, v8, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_46
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v2, v17, 0x12

    and-int/lit8 v2, v2, 0x70

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object/from16 v7, p4

    invoke-virtual {v7, v6, v0, v2}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_1c
    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_1d
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_47

    new-instance v9, Ln/d;

    const/4 v10, 0x0

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    move v7, v10

    invoke-direct/range {v0 .. v7}, Ln/d;-><init>(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;II)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_47
    return-void
.end method

.method public static final b(ZLV/q;Ln/v;Ln/w;Ljava/lang/String;LR/a;LJ/p;I)V
    .locals 15

    move-object/from16 v7, p6

    move/from16 v8, p7

    const v0, 0x7c7f8c4e

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v8, 0x6

    move v9, p0

    if-nez v0, :cond_1

    invoke-virtual {v7, p0}, LJ/p;->h(Z)Z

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
    or-int/lit8 v0, v0, 0x30

    and-int/lit16 v1, v8, 0x180

    move-object/from16 v10, p2

    if-nez v1, :cond_3

    invoke-virtual {v7, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v8, 0xc00

    move-object/from16 v11, p3

    if-nez v1, :cond_5

    invoke-virtual {v7, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x800

    goto :goto_3

    :cond_4
    const/16 v1, 0x400

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    or-int/lit16 v0, v0, 0x6000

    const/high16 v1, 0x30000

    and-int/2addr v1, v8

    move-object/from16 v12, p5

    if-nez v1, :cond_7

    invoke-virtual {v7, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/high16 v1, 0x20000

    goto :goto_4

    :cond_6
    const/high16 v1, 0x10000

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    const v1, 0x12493

    and-int/2addr v1, v0

    const v2, 0x12492

    if-ne v1, v2, :cond_9

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object/from16 v2, p1

    move-object/from16 v5, p4

    goto :goto_6

    :cond_9
    :goto_5
    sget-object v13, LV/n;->a:LV/n;

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    and-int/lit8 v2, v0, 0xe

    shr-int/lit8 v3, v0, 0x9

    and-int/lit8 v3, v3, 0x70

    or-int/2addr v2, v3

    sget v3, Lo/l0;->a:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LJ/l;->a:LJ/W;

    const-string v14, "AnimatedVisibility"

    if-ne v3, v4, :cond_a

    new-instance v3, Lo/h0;

    new-instance v5, Lo/M;

    invoke-direct {v5, v1}, Lo/M;-><init>(Ljava/lang/Object;)V

    const/4 v6, 0x0

    invoke-direct {v3, v5, v6, v14}, Lo/h0;-><init>(Lo/M;Lo/h0;Ljava/lang/String;)V

    invoke-virtual {v7, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lo/h0;

    and-int/lit8 v5, v2, 0x8

    or-int/lit8 v5, v5, 0x30

    and-int/lit8 v2, v2, 0xe

    or-int/2addr v2, v5

    invoke-virtual {v3, v1, v7, v2}, Lo/h0;->a(Ljava/lang/Object;LJ/p;I)V

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_b

    new-instance v1, Lo/k0;

    const/4 v2, 0x1

    invoke-direct {v1, v3, v2}, Lo/k0;-><init>(Lo/h0;I)V

    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v1, LD2/c;

    invoke-static {v3, v1, v7}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    shl-int/lit8 v1, v0, 0x3

    and-int/lit16 v2, v1, 0x380

    or-int/lit8 v2, v2, 0x30

    and-int/lit16 v4, v1, 0x1c00

    or-int/2addr v2, v4

    const v4, 0xe000

    and-int/2addr v1, v4

    or-int/2addr v1, v2

    const/high16 v2, 0x70000

    and-int/2addr v0, v2

    or-int v6, v1, v0

    move-object v0, v3

    move-object v1, v13

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/a;->c(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V

    move-object v2, v13

    move-object v5, v14

    :goto_6
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v13

    if-eqz v13, :cond_c

    new-instance v14, Ln/h;

    move-object v0, v14

    move v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Ln/h;-><init>(ZLV/q;Ln/v;Ln/w;Ljava/lang/String;LR/a;I)V

    iput-object v14, v13, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final c(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V
    .locals 16

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p5

    move/from16 v10, p6

    sget-object v0, Ln/g;->f:Ln/g;

    const v1, 0x19a0f3eb

    invoke-virtual {v9, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v10, 0x6

    const/4 v2, 0x4

    if-nez v1, :cond_1

    invoke-virtual {v9, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v10

    goto :goto_1

    :cond_1
    move v1, v10

    :goto_1
    and-int/lit8 v3, v10, 0x30

    const/16 v4, 0x20

    if-nez v3, :cond_3

    invoke-virtual {v9, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    move v0, v4

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr v1, v0

    :cond_3
    and-int/lit16 v0, v10, 0x180

    if-nez v0, :cond_5

    invoke-virtual {v9, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x100

    goto :goto_3

    :cond_4
    const/16 v0, 0x80

    :goto_3
    or-int/2addr v1, v0

    :cond_5
    and-int/lit16 v0, v10, 0xc00

    move-object/from16 v11, p2

    if-nez v0, :cond_7

    invoke-virtual {v9, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/16 v0, 0x800

    goto :goto_4

    :cond_6
    const/16 v0, 0x400

    :goto_4
    or-int/2addr v1, v0

    :cond_7
    and-int/lit16 v0, v10, 0x6000

    move-object/from16 v12, p3

    if-nez v0, :cond_9

    invoke-virtual {v9, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    const/16 v0, 0x4000

    goto :goto_5

    :cond_8
    const/16 v0, 0x2000

    :goto_5
    or-int/2addr v1, v0

    :cond_9
    const/high16 v0, 0x30000

    and-int v3, v10, v0

    move-object/from16 v13, p4

    if-nez v3, :cond_b

    invoke-virtual {v9, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v1, v3

    :cond_b
    const v3, 0x12493

    and-int/2addr v3, v1

    const v5, 0x12492

    if-ne v3, v5, :cond_d

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    goto :goto_9

    :cond_d
    :goto_7
    and-int/lit8 v3, v1, 0x70

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ne v3, v4, :cond_e

    move v4, v6

    goto :goto_8

    :cond_e
    move v4, v5

    :goto_8
    and-int/lit8 v14, v1, 0xe

    if-ne v14, v2, :cond_f

    move v5, v6

    :cond_f
    or-int v2, v4, v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_10

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v4, v2, :cond_11

    :cond_10
    new-instance v4, LC/f0;

    const/4 v2, 0x1

    invoke-direct {v4, v2, v7}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v9, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v4, LD2/f;

    invoke-static {v8, v4}, Landroidx/compose/ui/layout/a;->a(LV/q;LD2/f;)LV/q;

    move-result-object v2

    or-int/2addr v0, v14

    or-int/2addr v0, v3

    and-int/lit16 v3, v1, 0x1c00

    or-int/2addr v0, v3

    const v3, 0xe000

    and-int/2addr v3, v1

    or-int/2addr v0, v3

    const/high16 v3, 0x1c00000

    shl-int/lit8 v1, v1, 0x6

    and-int/2addr v1, v3

    or-int v6, v0, v1

    move-object/from16 v0, p0

    move-object v1, v2

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/a;->a(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;LJ/p;I)V

    :goto_9
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_12

    new-instance v14, Ln/d;

    const/4 v15, 0x1

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    move v7, v15

    invoke-direct/range {v0 .. v7}, Ln/d;-><init>(Lo/h0;LV/q;Ln/v;Ln/w;LR/a;II)V

    iput-object v14, v9, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method

.method public static final d(Lo/h0;Ljava/lang/Object;LJ/p;)Ln/l;
    .locals 6

    const/4 v0, 0x0

    const v1, -0x35c429c8

    const/4 v2, 0x0

    invoke-virtual {p2, v1, v2, p0, v0}, LJ/p;->R(IILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lo/h0;->g()Z

    move-result v0

    sget-object v1, Ln/l;->d:Ln/l;

    sget-object v3, Ln/l;->f:Ln/l;

    sget-object v4, Ln/l;->e:Ln/l;

    if-eqz v0, :cond_1

    const v0, 0x7d3f3e2b

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, v2}, LJ/p;->q(Z)V

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    move-object v1, v4

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_6

    move-object v1, v3

    goto :goto_1

    :cond_1
    const v0, 0x7d42cf94

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v0, v5, :cond_2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v5, LJ/W;->i:LJ/W;

    invoke-static {v0, v5}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, LJ/c0;

    invoke-virtual {p0}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_4

    move-object v1, v4

    goto :goto_0

    :cond_4
    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_5

    move-object v1, v3

    :cond_5
    :goto_0
    invoke-virtual {p2, v2}, LJ/p;->q(Z)V

    :cond_6
    :goto_1
    invoke-virtual {p2, v2}, LJ/p;->q(Z)V

    return-object v1
.end method
