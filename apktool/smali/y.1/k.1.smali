.class public abstract Ly/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x28

    int-to-float v0, v0

    invoke-static {v0, v0}, LG2/a;->a(FF)J

    return-void
.end method

.method public static final a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V
    .locals 41

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v10, p8

    move-object/from16 v0, p16

    move/from16 v15, p17

    move/from16 v14, p18

    move/from16 v13, p19

    const v3, 0x3857730f

    invoke-virtual {v0, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v15, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v15

    goto :goto_1

    :cond_1
    move v3, v15

    :goto_1
    and-int/lit8 v5, v15, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v3, v5

    :cond_3
    and-int/lit16 v5, v15, 0x180

    move-object/from16 v12, p2

    if-nez v5, :cond_5

    invoke-virtual {v0, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v3, v5

    :cond_5
    or-int/lit16 v3, v3, 0x6c00

    const/high16 v5, 0x30000

    and-int v6, v15, v5

    move-object/from16 v9, p5

    if-nez v6, :cond_7

    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/high16 v6, 0x20000

    goto :goto_4

    :cond_6
    const/high16 v6, 0x10000

    :goto_4
    or-int/2addr v3, v6

    :cond_7
    and-int/lit8 v6, v13, 0x40

    const/high16 v7, 0x180000

    if-eqz v6, :cond_9

    or-int/2addr v3, v7

    :cond_8
    move-object/from16 v7, p6

    goto :goto_6

    :cond_9
    and-int/2addr v7, v15

    if-nez v7, :cond_8

    move-object/from16 v7, p6

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    const/high16 v8, 0x100000

    goto :goto_5

    :cond_a
    const/high16 v8, 0x80000

    :goto_5
    or-int/2addr v3, v8

    :goto_6
    and-int/lit16 v8, v13, 0x80

    const/high16 v16, 0xc00000

    if-eqz v8, :cond_b

    or-int v3, v3, v16

    move-object/from16 v11, p7

    goto :goto_8

    :cond_b
    and-int v16, v15, v16

    move-object/from16 v11, p7

    if-nez v16, :cond_d

    invoke-virtual {v0, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_c

    const/high16 v17, 0x800000

    goto :goto_7

    :cond_c
    const/high16 v17, 0x400000

    :goto_7
    or-int v3, v3, v17

    :cond_d
    :goto_8
    const/high16 v17, 0x6000000

    and-int v17, v15, v17

    if-nez v17, :cond_f

    invoke-virtual {v0, v10}, LJ/p;->h(Z)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x4000000

    goto :goto_9

    :cond_e
    const/high16 v17, 0x2000000

    :goto_9
    or-int v3, v3, v17

    :cond_f
    const/high16 v17, 0x30000000

    and-int v17, v15, v17

    if-nez v17, :cond_12

    and-int/lit16 v4, v13, 0x200

    if-nez v4, :cond_10

    move/from16 v4, p9

    invoke-virtual {v0, v4}, LJ/p;->e(I)Z

    move-result v18

    if-eqz v18, :cond_11

    const/high16 v18, 0x20000000

    goto :goto_a

    :cond_10
    move/from16 v4, p9

    :cond_11
    const/high16 v18, 0x10000000

    :goto_a
    or-int v3, v3, v18

    goto :goto_b

    :cond_12
    move/from16 v4, p9

    :goto_b
    or-int/lit16 v5, v14, 0xdb6

    and-int/lit16 v4, v14, 0x6000

    if-nez v4, :cond_14

    move-object/from16 v4, p14

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_13

    const/16 v19, 0x4000

    goto :goto_c

    :cond_13
    const/16 v19, 0x2000

    :goto_c
    or-int v5, v5, v19

    :goto_d
    const/high16 v18, 0x30000

    goto :goto_e

    :cond_14
    move-object/from16 v4, p14

    goto :goto_d

    :goto_e
    or-int v18, v5, v18

    const v5, 0x12492493

    and-int/2addr v5, v3

    const v4, 0x12492492

    if-ne v5, v4, :cond_16

    const v4, 0x12493

    and-int v4, v18, v4

    const v5, 0x12492

    if-ne v4, v5, :cond_16

    invoke-virtual/range {p16 .. p16}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_15

    goto :goto_f

    :cond_15
    invoke-virtual/range {p16 .. p16}, LJ/p;->Q()V

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v33, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v16, p15

    move-object v8, v11

    move/from16 v11, p10

    goto/16 :goto_22

    :cond_16
    :goto_f
    invoke-virtual/range {p16 .. p16}, LJ/p;->S()V

    and-int/lit8 v4, v15, 0x1

    const/16 v21, 0x1

    if-eqz v4, :cond_19

    invoke-virtual/range {p16 .. p16}, LJ/p;->A()Z

    move-result v4

    if-eqz v4, :cond_17

    goto :goto_10

    :cond_17
    invoke-virtual/range {p16 .. p16}, LJ/p;->Q()V

    and-int/lit16 v4, v13, 0x200

    if-eqz v4, :cond_18

    const v4, -0x70000001

    and-int/2addr v3, v4

    :cond_18
    move/from16 v30, p3

    move/from16 v31, p4

    move/from16 v33, p9

    move/from16 v34, p10

    move-object/from16 v35, p11

    move-object/from16 v36, p12

    move-object/from16 v37, p13

    move-object/from16 v38, p15

    move v8, v3

    move-object/from16 v32, v11

    move-object v11, v7

    goto :goto_16

    :cond_19
    :goto_10
    if-eqz v6, :cond_1a

    sget-object v4, Ly/a0;->g:Ly/a0;

    goto :goto_11

    :cond_1a
    move-object v4, v7

    :goto_11
    if-eqz v8, :cond_1b

    sget-object v6, Ly/Z;->g:Ly/Z;

    goto :goto_12

    :cond_1b
    move-object v6, v11

    :goto_12
    and-int/lit16 v7, v13, 0x200

    if-eqz v7, :cond_1d

    if-eqz v10, :cond_1c

    move/from16 v7, v21

    :goto_13
    const v8, -0x70000001

    goto :goto_14

    :cond_1c
    const v7, 0x7fffffff

    goto :goto_13

    :goto_14
    and-int/2addr v3, v8

    goto :goto_15

    :cond_1d
    move/from16 v7, p9

    :goto_15
    sget-object v8, LJ0/E;->a:LC/r;

    sget-object v11, Ly/i;->f:Ly/i;

    sget-object v19, Ly/q;->a:LR/a;

    move-object/from16 v32, v6

    move/from16 v33, v7

    move-object/from16 v35, v8

    move-object/from16 v36, v11

    move-object/from16 v38, v19

    move/from16 v30, v21

    move/from16 v34, v30

    const/16 v31, 0x0

    const/16 v37, 0x0

    move v8, v3

    move-object v11, v4

    :goto_16
    invoke-virtual/range {p16 .. p16}, LJ/p;->r()V

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v7, LJ/l;->a:LJ/W;

    sget-object v4, LJ/W;->i:LJ/W;

    const/4 v6, 0x6

    if-ne v3, v7, :cond_1e

    new-instance v3, LJ0/w;

    const-wide/16 v12, 0x0

    invoke-direct {v3, v1, v6, v12, v13}, LJ0/w;-><init>(Ljava/lang/String;IJ)V

    invoke-static {v3, v4}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v3

    invoke-virtual {v0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    move-object v12, v3

    check-cast v12, LJ/c0;

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ0/w;

    iget-wide v5, v3, LJ0/w;->b:J

    new-instance v13, LJ0/w;

    new-instance v9, LD0/g;

    const/4 v14, 0x0

    const/4 v15, 0x6

    invoke-direct {v9, v1, v14, v15}, LD0/g;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    iget-object v3, v3, LJ0/w;->c:LD0/I;

    invoke-direct {v13, v9, v5, v6, v3}, LJ0/w;-><init>(LD0/g;JLD0/I;)V

    invoke-virtual {v0, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_1f

    if-ne v5, v7, :cond_20

    :cond_1f
    new-instance v5, LC/c0;

    const/16 v3, 0xd

    invoke-direct {v5, v13, v12, v3}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    check-cast v5, LD2/a;

    invoke-static {v5, v0}, LJ/d;->j(LD2/a;LJ/p;)V

    and-int/lit8 v3, v8, 0xe

    const/4 v5, 0x4

    if-ne v3, v5, :cond_21

    move/from16 v3, v21

    goto :goto_17

    :cond_21
    const/4 v3, 0x0

    :goto_17
    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_22

    if-ne v5, v7, :cond_23

    :cond_22
    invoke-static {v1, v4}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v5

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_23
    move-object v15, v5

    check-cast v15, LJ/c0;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v22, LJ0/m;

    new-instance v3, LJ0/n;

    iget v4, v11, Ly/a0;->a:I

    invoke-direct {v3, v4}, LJ0/n;-><init>(I)V

    const/4 v5, -0x1

    invoke-static {v4, v5}, LJ0/n;->a(II)Z

    move-result v4

    if-nez v4, :cond_24

    goto :goto_18

    :cond_24
    move-object v3, v14

    :goto_18
    if-eqz v3, :cond_25

    iget v3, v3, LJ0/n;->a:I

    move v6, v3

    goto :goto_19

    :cond_25
    const/4 v6, 0x0

    :goto_19
    iget-object v3, v11, Ly/a0;->b:Ljava/lang/Boolean;

    if-eqz v3, :cond_26

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    move v9, v3

    goto :goto_1a

    :cond_26
    move/from16 v9, v21

    :goto_1a
    new-instance v3, LJ0/o;

    iget v4, v11, Ly/a0;->c:I

    invoke-direct {v3, v4}, LJ0/o;-><init>(I)V

    const/4 v14, 0x0

    invoke-static {v4, v14}, LJ0/o;->a(II)Z

    move-result v4

    if-nez v4, :cond_27

    goto :goto_1b

    :cond_27
    const/4 v3, 0x0

    :goto_1b
    if-eqz v3, :cond_28

    iget v3, v3, LJ0/o;->a:I

    move/from16 v17, v3

    goto :goto_1c

    :cond_28
    move/from16 v17, v21

    :goto_1c
    new-instance v3, LJ0/l;

    iget v4, v11, Ly/a0;->d:I

    invoke-direct {v3, v4}, LJ0/l;-><init>(I)V

    invoke-static {v4, v5}, LJ0/l;->a(II)Z

    move-result v4

    if-nez v4, :cond_29

    move-object v5, v3

    goto :goto_1d

    :cond_29
    const/4 v5, 0x0

    :goto_1d
    if-eqz v5, :cond_2a

    iget v3, v5, LJ0/l;->a:I

    move/from16 v19, v3

    goto :goto_1e

    :cond_2a
    move/from16 v19, v21

    :goto_1e
    iget-object v3, v11, Ly/a0;->f:LK0/b;

    if-nez v3, :cond_2b

    sget-object v3, LK0/b;->f:LK0/b;

    :cond_2b
    move-object/from16 v20, v3

    move-object/from16 v3, v22

    move/from16 v4, p8

    move v5, v6

    move v6, v9

    move-object v9, v7

    move/from16 v7, v17

    move v14, v8

    move/from16 v8, v19

    move-object v1, v9

    move-object/from16 v9, v20

    invoke-direct/range {v3 .. v9}, LJ0/m;-><init>(ZIZIILK0/b;)V

    xor-int/lit8 v19, v10, 0x1

    if-eqz v10, :cond_2c

    move/from16 v3, v21

    goto :goto_1f

    :cond_2c
    move/from16 v3, v34

    :goto_1f
    if-eqz v10, :cond_2d

    move/from16 v20, v21

    goto :goto_20

    :cond_2d
    move/from16 v20, v33

    :goto_20
    invoke-virtual {v0, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v5, v14, 0x70

    const/16 v6, 0x20

    if-ne v5, v6, :cond_2e

    move/from16 v5, v21

    goto :goto_21

    :cond_2e
    const/4 v5, 0x0

    :goto_21
    or-int/2addr v4, v5

    invoke-virtual/range {p16 .. p16}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_2f

    if-ne v5, v1, :cond_30

    :cond_2f
    new-instance v5, LS/h;

    const/16 v1, 0xa

    invoke-direct {v5, v2, v12, v15, v1}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_30
    move-object v12, v5

    check-cast v12, LD2/c;

    and-int/lit16 v1, v14, 0x380

    shr-int/lit8 v4, v14, 0x6

    and-int/lit16 v4, v4, 0x1c00

    or-int/2addr v1, v4

    shl-int/lit8 v4, v18, 0x9

    const v5, 0xe000

    and-int v6, v4, v5

    or-int/2addr v1, v6

    const/high16 v6, 0x70000

    and-int v7, v4, v6

    or-int/2addr v1, v7

    const/high16 v7, 0x380000

    and-int/2addr v7, v4

    or-int/2addr v1, v7

    const/high16 v7, 0x1c00000

    and-int/2addr v4, v7

    or-int v28, v1, v4

    shr-int/lit8 v1, v14, 0xf

    and-int/lit16 v1, v1, 0x380

    and-int/lit16 v4, v14, 0x1c00

    or-int/2addr v1, v4

    and-int v4, v14, v5

    or-int/2addr v1, v4

    and-int v4, v18, v6

    or-int v29, v1, v4

    move-object v7, v11

    move-object v11, v13

    move-object/from16 v13, p2

    move-object/from16 v14, p5

    move-object/from16 v15, v35

    move-object/from16 v16, v36

    move-object/from16 v17, v37

    move-object/from16 v18, p14

    move/from16 v21, v3

    move-object/from16 v23, v32

    move/from16 v24, v30

    move/from16 v25, v31

    move-object/from16 v26, v38

    move-object/from16 v27, p16

    invoke-static/range {v11 .. v29}, Ly/X;->d(LJ0/w;LD2/c;LV/q;LD0/J;LC/r;LD2/c;Ls/i;Lc0/p;ZIILJ0/m;Ly/Z;ZZLD2/f;LJ/p;II)V

    move/from16 v4, v30

    move/from16 v5, v31

    move-object/from16 v8, v32

    move/from16 v11, v34

    move-object/from16 v12, v35

    move-object/from16 v13, v36

    move-object/from16 v14, v37

    move-object/from16 v16, v38

    :goto_22
    invoke-virtual/range {p16 .. p16}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_31

    new-instance v9, Ly/j;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move-object/from16 v39, v9

    move/from16 v9, p8

    move/from16 v10, v33

    move-object/from16 v40, v15

    move-object/from16 v15, p14

    move/from16 v17, p17

    move/from16 v18, p18

    move/from16 v19, p19

    invoke-direct/range {v0 .. v19}, Ly/j;-><init>(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;III)V

    move-object/from16 v1, v39

    move-object/from16 v0, v40

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_31
    return-void
.end method
