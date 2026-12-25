.class public abstract Lr2/x;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LV/q;Lu/w;Lt/Z;ZZLr/m;ZILV/c;Lt/g;LV/h;Lt/e;LD2/c;LJ/p;III)V
    .locals 44

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    move/from16 v13, p4

    move/from16 v12, p6

    move-object/from16 v11, p13

    move/from16 v10, p14

    move/from16 v9, p15

    move/from16 v8, p16

    const/16 v6, 0x200

    const/16 v3, 0x400

    const/16 v4, 0x100

    const v7, 0x25001c13

    invoke-virtual {v11, v7}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v7, v10, 0x6

    const/16 v18, 0x2

    if-nez v7, :cond_1

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    move/from16 v7, v18

    :goto_0
    or-int/2addr v7, v10

    goto :goto_1

    :cond_1
    move v7, v10

    :goto_1
    and-int/lit8 v19, v10, 0x30

    const/16 v20, 0x10

    if-nez v19, :cond_3

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_2

    const/16 v19, 0x20

    goto :goto_2

    :cond_2
    move/from16 v19, v20

    :goto_2
    or-int v7, v7, v19

    :cond_3
    and-int/lit16 v2, v10, 0x180

    const/16 v22, 0x80

    if-nez v2, :cond_5

    invoke-virtual {v11, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    move v2, v4

    goto :goto_3

    :cond_4
    move/from16 v2, v22

    :goto_3
    or-int/2addr v7, v2

    :cond_5
    and-int/lit16 v2, v10, 0xc00

    if-nez v2, :cond_7

    invoke-virtual {v11, v14}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    move v2, v3

    :goto_4
    or-int/2addr v7, v2

    :cond_7
    and-int/lit16 v2, v10, 0x6000

    if-nez v2, :cond_9

    invoke-virtual {v11, v13}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v7, v2

    :cond_9
    const/high16 v2, 0x30000

    and-int/2addr v2, v10

    if-nez v2, :cond_b

    move-object/from16 v2, p5

    invoke-virtual {v11, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v24

    if-eqz v24, :cond_a

    const/high16 v24, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v24, 0x10000

    :goto_6
    or-int v7, v7, v24

    goto :goto_7

    :cond_b
    move-object/from16 v2, p5

    :goto_7
    const/high16 v24, 0x180000

    and-int v25, v10, v24

    if-nez v25, :cond_d

    invoke-virtual {v11, v12}, LJ/p;->h(Z)Z

    move-result v25

    if-eqz v25, :cond_c

    const/high16 v25, 0x100000

    goto :goto_8

    :cond_c
    const/high16 v25, 0x80000

    :goto_8
    or-int v7, v7, v25

    :cond_d
    const/high16 v25, 0xc00000

    or-int v27, v7, v25

    and-int/lit16 v5, v8, 0x100

    const/high16 v30, 0x6000000

    if-eqz v5, :cond_f

    const/high16 v27, 0x6c00000

    or-int v27, v7, v27

    :cond_e
    move-object/from16 v7, p8

    goto :goto_a

    :cond_f
    and-int v7, v10, v30

    if-nez v7, :cond_e

    move-object/from16 v7, p8

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_10

    const/high16 v31, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v31, 0x2000000

    :goto_9
    or-int v27, v27, v31

    :goto_a
    and-int/lit16 v4, v8, 0x200

    const/high16 v32, 0x30000000

    if-eqz v4, :cond_12

    or-int v27, v27, v32

    move-object/from16 v6, p9

    :cond_11
    :goto_b
    move/from16 v1, v27

    goto :goto_d

    :cond_12
    and-int v33, v10, v32

    move-object/from16 v6, p9

    if-nez v33, :cond_11

    invoke-virtual {v11, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v34

    if-eqz v34, :cond_13

    const/high16 v34, 0x20000000

    goto :goto_c

    :cond_13
    const/high16 v34, 0x10000000

    :goto_c
    or-int v27, v27, v34

    goto :goto_b

    :goto_d
    and-int/2addr v3, v8

    if-eqz v3, :cond_14

    or-int/lit8 v18, v9, 0x6

    :goto_e
    const/16 v2, 0x800

    goto :goto_f

    :cond_14
    and-int/lit8 v27, v9, 0x6

    move-object/from16 v2, p10

    if-nez v27, :cond_16

    invoke-virtual {v11, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_15

    const/16 v18, 0x4

    :cond_15
    or-int v18, v9, v18

    goto :goto_e

    :cond_16
    move/from16 v18, v9

    goto :goto_e

    :goto_f
    and-int/lit16 v6, v8, 0x800

    if-eqz v6, :cond_17

    or-int/lit8 v18, v18, 0x30

    goto :goto_10

    :cond_17
    and-int/lit8 v2, v9, 0x30

    if-nez v2, :cond_19

    move-object/from16 v2, p11

    invoke-virtual {v11, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_18

    const/16 v20, 0x20

    :cond_18
    or-int v18, v18, v20

    goto :goto_10

    :cond_19
    move-object/from16 v2, p11

    :goto_10
    and-int/lit16 v2, v9, 0x180

    if-nez v2, :cond_1b

    move-object/from16 v2, p12

    invoke-virtual {v11, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_1a

    const/16 v22, 0x100

    :cond_1a
    or-int v18, v18, v22

    :goto_11
    move/from16 v2, v18

    goto :goto_12

    :cond_1b
    move-object/from16 v2, p12

    goto :goto_11

    :goto_12
    const v18, 0x12492493

    and-int v7, v1, v18

    const v8, 0x12492492

    if-ne v7, v8, :cond_1d

    and-int/lit16 v7, v2, 0x93

    const/16 v8, 0x92

    if-ne v7, v8, :cond_1d

    invoke-virtual/range {p13 .. p13}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_1c

    goto :goto_13

    :cond_1c
    invoke-virtual/range {p13 .. p13}, LJ/p;->Q()V

    move-object/from16 v12, p0

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v16, p9

    move-object/from16 v20, p10

    move-object/from16 v25, p11

    move-object v10, v0

    goto/16 :goto_31

    :cond_1d
    :goto_13
    const/4 v7, 0x0

    if-eqz v5, :cond_1e

    move-object v8, v7

    goto :goto_14

    :cond_1e
    move-object/from16 v8, p8

    :goto_14
    if-eqz v4, :cond_1f

    move-object v5, v7

    goto :goto_15

    :cond_1f
    move-object/from16 v5, p9

    :goto_15
    if-eqz v3, :cond_20

    move-object v4, v7

    goto :goto_16

    :cond_20
    move-object/from16 v4, p10

    :goto_16
    if-eqz v6, :cond_21

    goto :goto_17

    :cond_21
    move-object/from16 v7, p11

    :goto_17
    shr-int/lit8 v3, v1, 0x3

    and-int/lit8 v18, v3, 0xe

    shr-int/lit8 v3, v2, 0x3

    and-int/lit8 v3, v3, 0x70

    or-int v3, v18, v3

    invoke-static/range {p12 .. p13}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v6

    and-int/lit8 v20, v3, 0xe

    xor-int/lit8 v9, v20, 0x6

    const/4 v12, 0x4

    if-le v9, v12, :cond_22

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_23

    :cond_22
    and-int/lit8 v3, v3, 0x6

    if-ne v3, v12, :cond_24

    :cond_23
    const/4 v3, 0x1

    goto :goto_18

    :cond_24
    const/4 v3, 0x0

    :goto_18
    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v3, :cond_26

    if-ne v9, v12, :cond_25

    goto :goto_19

    :cond_25
    move-object/from16 v20, v5

    goto :goto_1a

    :cond_26
    :goto_19
    new-instance v3, Lu/c;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const v9, 0x7fffffff

    invoke-static {v9}, LJ/d;->M(I)LJ/g0;

    move-result-object v10

    iput-object v10, v3, Lu/c;->a:LJ/g0;

    invoke-static {v9}, LJ/d;->M(I)LJ/g0;

    move-result-object v9

    iput-object v9, v3, Lu/c;->b:LJ/g0;

    new-instance v9, LF/v;

    const/4 v10, 0x1

    invoke-direct {v9, v6, v10}, LF/v;-><init>(LJ/c0;I)V

    sget-object v6, LJ/W;->g:LJ/W;

    sget-object v10, LJ/N0;->a:LI0/h;

    new-instance v10, LJ/G;

    invoke-direct {v10, v9, v6}, LJ/G;-><init>(LD2/a;LJ/W;)V

    new-instance v9, Lh3/e;

    move-object/from16 v20, v5

    const/4 v5, 0x4

    invoke-direct {v9, v10, v0, v3, v5}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v3, LJ/G;

    invoke-direct {v3, v9, v6}, LJ/G;-><init>(LD2/a;LJ/W;)V

    new-instance v9, LV2/i;

    const-string v40, "getValue()Ljava/lang/Object;"

    const/16 v35, 0x0

    const-class v37, LJ/X0;

    const-string v39, "value"

    const/16 v36, 0x1

    move-object/from16 v34, v9

    move-object/from16 v38, v3

    invoke-direct/range {v34 .. v40}, LV2/i;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_1a
    move-object/from16 v22, v9

    check-cast v22, LL2/c;

    shr-int/lit8 v3, v1, 0x9

    and-int/lit8 v3, v3, 0x70

    or-int v3, v18, v3

    and-int/lit8 v5, v3, 0xe

    xor-int/lit8 v5, v5, 0x6

    const/4 v6, 0x4

    if-le v5, v6, :cond_27

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_28

    :cond_27
    and-int/lit8 v5, v3, 0x6

    if-ne v5, v6, :cond_29

    :cond_28
    const/4 v10, 0x1

    goto :goto_1b

    :cond_29
    const/4 v10, 0x0

    :goto_1b
    and-int/lit8 v5, v3, 0x70

    xor-int/lit8 v5, v5, 0x30

    const/16 v9, 0x20

    if-le v5, v9, :cond_2a

    invoke-virtual {v11, v13}, LJ/p;->h(Z)Z

    move-result v5

    if-nez v5, :cond_2b

    :cond_2a
    and-int/lit8 v3, v3, 0x30

    if-ne v3, v9, :cond_2c

    :cond_2b
    const/4 v3, 0x1

    goto :goto_1c

    :cond_2c
    const/4 v3, 0x0

    :goto_1c
    or-int/2addr v3, v10

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_2d

    if-ne v5, v12, :cond_2e

    :cond_2d
    new-instance v5, Lu/d;

    invoke-direct {v5, v0, v13}, Lu/d;-><init>(Lu/w;Z)V

    invoke-virtual {v11, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2e
    move-object/from16 v21, v5

    check-cast v21, Lu/d;

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v12, :cond_2f

    invoke-static/range {p13 .. p13}, LJ/d;->B(LJ/p;)LV2/c;

    move-result-object v3

    new-instance v5, LJ/y;

    invoke-direct {v5, v3}, LJ/y;-><init>(LV2/c;)V

    invoke-virtual {v11, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v3, v5

    :cond_2f
    check-cast v3, LJ/y;

    iget-object v10, v3, LJ/y;->d:LV2/c;

    sget-object v3, Lv0/f0;->e:LJ/Y0;

    invoke-virtual {v11, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, Lc0/z;

    sget-object v3, Lv0/f0;->t:LJ/z;

    invoke-virtual {v11, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const/16 v17, 0x1

    xor-int/lit8 v5, v3, 0x1

    and-int/lit16 v3, v1, 0x1c00

    const v27, 0xfff0

    and-int v27, v1, v27

    shr-int/lit8 v34, v1, 0x6

    const/high16 v35, 0x70000

    and-int v35, v34, v35

    or-int v27, v27, v35

    const/high16 v35, 0x380000

    and-int v34, v34, v35

    or-int v27, v27, v34

    shl-int/lit8 v2, v2, 0x15

    const/high16 v34, 0x1c00000

    and-int v36, v2, v34

    or-int v27, v27, v36

    const/high16 v36, 0xe000000

    and-int v2, v2, v36

    or-int v2, v27, v2

    const/high16 v16, 0x70000000

    and-int v27, v1, v16

    or-int v2, v2, v27

    and-int/lit8 v27, v2, 0x70

    xor-int/lit8 v6, v27, 0x30

    move/from16 v27, v1

    const/16 v1, 0x20

    if-le v6, v1, :cond_30

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_31

    :cond_30
    and-int/lit8 v6, v2, 0x30

    if-ne v6, v1, :cond_32

    :cond_31
    move/from16 v6, v17

    goto :goto_1d

    :cond_32
    const/4 v6, 0x0

    :goto_1d
    and-int/lit16 v1, v2, 0x380

    xor-int/lit16 v1, v1, 0x180

    move/from16 v38, v3

    const/16 v3, 0x100

    if-le v1, v3, :cond_33

    invoke-virtual {v11, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_34

    :cond_33
    and-int/lit16 v1, v2, 0x180

    if-ne v1, v3, :cond_35

    :cond_34
    move/from16 v1, v17

    goto :goto_1e

    :cond_35
    const/4 v1, 0x0

    :goto_1e
    or-int/2addr v1, v6

    and-int/lit16 v3, v2, 0x1c00

    xor-int/lit16 v3, v3, 0xc00

    const/16 v6, 0x800

    if-le v3, v6, :cond_36

    invoke-virtual {v11, v14}, LJ/p;->h(Z)Z

    move-result v3

    if-nez v3, :cond_37

    :cond_36
    and-int/lit16 v3, v2, 0xc00

    if-ne v3, v6, :cond_38

    :cond_37
    move/from16 v3, v17

    goto :goto_1f

    :cond_38
    const/4 v3, 0x0

    :goto_1f
    or-int/2addr v1, v3

    const v3, 0xe000

    and-int/2addr v3, v2

    xor-int/lit16 v3, v3, 0x6000

    const/16 v6, 0x4000

    if-le v3, v6, :cond_39

    invoke-virtual {v11, v13}, LJ/p;->h(Z)Z

    move-result v3

    if-nez v3, :cond_3a

    :cond_39
    and-int/lit16 v3, v2, 0x6000

    if-ne v3, v6, :cond_3b

    :cond_3a
    move/from16 v3, v17

    goto :goto_20

    :cond_3b
    const/4 v3, 0x0

    :goto_20
    or-int/2addr v1, v3

    and-int v3, v2, v35

    xor-int v3, v3, v24

    const/high16 v6, 0x100000

    if-le v3, v6, :cond_3c

    invoke-virtual {v11, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3d

    :cond_3c
    and-int v3, v2, v24

    if-ne v3, v6, :cond_3e

    :cond_3d
    move/from16 v3, v17

    goto :goto_21

    :cond_3e
    const/4 v3, 0x0

    :goto_21
    or-int/2addr v1, v3

    and-int v3, v2, v34

    xor-int v3, v3, v25

    const/high16 v6, 0x800000

    if-le v3, v6, :cond_3f

    invoke-virtual {v11, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_40

    :cond_3f
    and-int v3, v2, v25

    if-ne v3, v6, :cond_41

    :cond_40
    move/from16 v3, v17

    goto :goto_22

    :cond_41
    const/4 v3, 0x0

    :goto_22
    or-int/2addr v1, v3

    and-int v3, v2, v36

    xor-int v3, v3, v30

    const/high16 v6, 0x4000000

    if-le v3, v6, :cond_42

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_43

    :cond_42
    and-int v3, v2, v30

    if-ne v3, v6, :cond_44

    :cond_43
    move/from16 v3, v17

    goto :goto_23

    :cond_44
    const/4 v3, 0x0

    :goto_23
    or-int/2addr v1, v3

    const/high16 v3, 0x70000000

    and-int/2addr v3, v2

    xor-int v3, v3, v32

    const/high16 v6, 0x20000000

    if-le v3, v6, :cond_45

    move-object/from16 v3, v20

    invoke-virtual {v11, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_46

    goto :goto_24

    :cond_45
    move-object/from16 v3, v20

    :goto_24
    and-int v2, v2, v32

    if-ne v2, v6, :cond_47

    :cond_46
    move/from16 v2, v17

    goto :goto_25

    :cond_47
    const/4 v2, 0x0

    :goto_25
    or-int/2addr v1, v2

    invoke-virtual {v11, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v11, v5}, LJ/p;->h(Z)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    const/4 v6, 0x0

    if-nez v1, :cond_49

    if-ne v2, v12, :cond_48

    goto :goto_26

    :cond_48
    move-object/from16 v16, v3

    move-object/from16 v20, v4

    move/from16 p8, v6

    move-object/from16 v25, v7

    move-object/from16 v26, v8

    move-object v0, v11

    move-object/from16 v41, v12

    move/from16 v19, v38

    const/16 v24, 0x200

    goto :goto_27

    :cond_49
    :goto_26
    new-instance v1, Lu/m;

    move-object v2, v1

    move-object/from16 v16, v3

    move/from16 v19, v38

    move-object/from16 v3, p1

    move-object/from16 v20, v4

    move/from16 v4, p4

    move/from16 v23, v5

    move-object/from16 v5, p2

    move/from16 p8, v6

    const/16 v24, 0x200

    move/from16 v6, p3

    move-object/from16 v25, v7

    move-object/from16 v7, v22

    move-object/from16 v26, v8

    move-object/from16 v8, v16

    move-object/from16 v28, v9

    move-object/from16 v9, v25

    move-object/from16 v29, v10

    move/from16 v10, v23

    move-object v0, v11

    move/from16 v11, p8

    move-object/from16 v41, v12

    move-object/from16 v12, v29

    move-object/from16 v13, v28

    move-object/from16 v14, v26

    move-object/from16 v15, v20

    invoke-direct/range {v2 .. v15}, Lu/m;-><init>(Lu/w;ZLt/Z;ZLL2/c;Lt/g;Lt/e;ZILV2/c;Lc0/z;LV/c;LV/h;)V

    invoke-virtual {v0, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_27
    move-object v1, v2

    check-cast v1, LD2/e;

    if-eqz p4, :cond_4a

    sget-object v2, Lr/T;->d:Lr/T;

    :goto_28
    move-object/from16 v10, p1

    move-object v11, v0

    move-object v0, v2

    goto :goto_29

    :cond_4a
    sget-object v2, Lr/T;->e:Lr/T;

    goto :goto_28

    :goto_29
    iget-object v2, v10, Lu/w;->l:Lu/r;

    move-object/from16 v12, p0

    invoke-interface {v12, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    iget-object v3, v10, Lu/w;->m:Lv/d;

    invoke-interface {v2, v3}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    move-object/from16 v3, v22

    move-object/from16 v4, v21

    move-object v5, v0

    move/from16 v6, p6

    move/from16 v7, p3

    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/lazy/layout/c;->a(LV/q;LL2/c;Lu/d;Lr/T;ZZ)LV/q;

    move-result-object v8

    shr-int/lit8 v2, v27, 0x12

    and-int/lit8 v2, v2, 0x70

    or-int v2, v18, v2

    and-int/lit8 v3, v2, 0xe

    xor-int/lit8 v3, v3, 0x6

    const/4 v4, 0x4

    if-le v3, v4, :cond_4b

    invoke-virtual {v11, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4c

    :cond_4b
    and-int/lit8 v3, v2, 0x6

    if-ne v3, v4, :cond_4d

    :cond_4c
    move/from16 v7, v17

    goto :goto_2a

    :cond_4d
    const/4 v7, 0x0

    :goto_2a
    and-int/lit8 v2, v2, 0x70

    xor-int/lit8 v2, v2, 0x30

    const/16 v3, 0x20

    move/from16 v13, p8

    if-le v2, v3, :cond_4f

    invoke-virtual {v11, v13}, LJ/p;->e(I)Z

    move-result v2

    if-nez v2, :cond_4e

    goto :goto_2b

    :cond_4e
    move/from16 v2, v17

    goto :goto_2c

    :cond_4f
    :goto_2b
    const/4 v2, 0x0

    :goto_2c
    or-int/2addr v2, v7

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_50

    move-object/from16 v2, v41

    if-ne v3, v2, :cond_51

    goto :goto_2d

    :cond_50
    move-object/from16 v2, v41

    :goto_2d
    new-instance v3, Lu/f;

    invoke-direct {v3, v10, v13}, Lu/f;-><init>(Lu/w;I)V

    invoke-virtual {v11, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_51
    check-cast v3, Lu/f;

    sget-object v4, Lv0/f0;->l:LJ/Y0;

    invoke-virtual {v11, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LP0/k;

    or-int v4, v24, v19

    and-int v5, v27, v35

    or-int/2addr v4, v5

    if-nez p6, :cond_52

    const v2, -0x70b12a07

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    const/4 v9, 0x0

    invoke-virtual {v11, v9}, LJ/p;->q(Z)V

    move/from16 v14, p3

    goto :goto_30

    :cond_52
    const/4 v9, 0x0

    const v5, -0x70b0c2db

    invoke-virtual {v11, v5}, LJ/p;->V(I)V

    invoke-virtual {v11, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v10, Lu/w;->o:Lo0/h;

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v5, v14

    and-int/lit16 v14, v4, 0x1c00

    xor-int/lit16 v14, v14, 0xc00

    const/16 v15, 0x800

    if-le v14, v15, :cond_53

    move/from16 v14, p3

    invoke-virtual {v11, v14}, LJ/p;->h(Z)Z

    move-result v18

    if-nez v18, :cond_55

    goto :goto_2e

    :cond_53
    move/from16 v14, p3

    :goto_2e
    and-int/lit16 v4, v4, 0xc00

    if-ne v4, v15, :cond_54

    goto :goto_2f

    :cond_54
    move/from16 v17, v9

    :cond_55
    :goto_2f
    or-int v4, v5, v17

    invoke-virtual {v11, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_56

    if-ne v5, v2, :cond_57

    :cond_56
    new-instance v15, Lv/p;

    move-object v2, v15

    move-object v4, v7

    move/from16 v5, p3

    move-object v7, v0

    invoke-direct/range {v2 .. v7}, Lv/p;-><init>(Lu/f;Lo0/h;ZLP0/k;Lr/T;)V

    invoke-virtual {v11, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v5, v15

    :cond_57
    check-cast v5, Lv/p;

    invoke-interface {v8, v5}, LV/q;->c(LV/q;)LV/q;

    move-result-object v8

    invoke-virtual {v11, v9}, LJ/p;->q(Z)V

    :goto_30
    iget-object v2, v10, Lu/w;->n:Landroidx/compose/foundation/lazy/layout/a;

    iget-object v2, v2, Landroidx/compose/foundation/lazy/layout/a;->i:LV/q;

    invoke-interface {v8, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    iget-object v8, v10, Lu/w;->g:Ls/i;

    move-object/from16 v3, p1

    move-object v4, v0

    move/from16 v5, p6

    move/from16 v6, p3

    move-object/from16 v7, p5

    move-object/from16 v9, p13

    invoke-static/range {v2 .. v9}, Ld1/r;->l(LV/q;Lr/o0;Lr/T;ZZLr/m;Ls/i;LJ/p;)LV/q;

    move-result-object v3

    const/4 v7, 0x0

    iget-object v4, v10, Lu/w;->p:Lv/E;

    move-object/from16 v2, v22

    move-object v5, v1

    move-object/from16 v6, p13

    invoke-static/range {v2 .. v7}, Ld1/d;->b(LL2/c;LV/q;Lv/E;LD2/e;LJ/p;I)V

    move v8, v13

    move-object/from16 v9, v26

    :goto_31
    invoke-virtual/range {p13 .. p13}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_58

    new-instance v13, Lu/j;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v10, v16

    move-object/from16 v11, v20

    move-object/from16 v12, v25

    move-object v14, v13

    move-object/from16 v13, p12

    move-object/from16 v42, v14

    move/from16 v14, p14

    move-object/from16 v43, v15

    move/from16 v15, p15

    move/from16 v16, p16

    invoke-direct/range {v0 .. v16}, Lu/j;-><init>(LV/q;Lu/w;Lt/Z;ZZLr/m;ZILV/c;Lt/g;LV/h;Lt/e;LD2/c;III)V

    move-object/from16 v1, v42

    move-object/from16 v0, v43

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_58
    return-void
.end method

.method public static final b(Lu/i;Ljava/lang/Object;ILjava/lang/Object;LJ/p;I)V
    .locals 7

    const v0, 0x55d242fd

    invoke-virtual {p4, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p4, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p4, p2}, LJ/p;->e(I)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p5, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p4, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v0, v0, 0x493

    const/16 v1, 0x492

    if-ne v0, v1, :cond_9

    invoke-virtual {p4}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p4}, LJ/p;->Q()V

    goto :goto_6

    :cond_9
    :goto_5
    move-object v0, p1

    check-cast v0, LS/c;

    new-instance v1, LC/Q;

    invoke-direct {v1, p2, p3, p0}, LC/Q;-><init>(ILjava/lang/Object;Lu/i;)V

    const v2, 0x3a785bde

    invoke-static {v2, v1, p4}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const/16 v2, 0x30

    invoke-interface {v0, p3, v1, p4, v2}, LS/c;->e(Ljava/lang/Object;LR/a;LJ/p;I)V

    :goto_6
    invoke-virtual {p4}, LJ/p;->u()LJ/s0;

    move-result-object p4

    if-eqz p4, :cond_a

    new-instance v6, Lv/w;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lv/w;-><init>(Lu/i;Ljava/lang/Object;ILjava/lang/Object;I)V

    iput-object v6, p4, LJ/s0;->d:LD2/e;

    :cond_a
    return-void
.end method

.method public static final c(Lkotlinx/serialization/encoding/Encoder;)V
    .locals 3

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p0, Lf3/r;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lf3/r;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final d(ZIII)I
    .locals 2

    const/4 v0, 0x0

    if-lt p2, p3, :cond_1

    if-eqz p0, :cond_0

    goto :goto_3

    :cond_0
    sub-int v0, p3, p2

    goto :goto_3

    :cond_1
    if-nez p0, :cond_2

    if-gt p2, p1, :cond_4

    goto :goto_0

    :cond_2
    sub-int v1, p3, p2

    if-le v1, p1, :cond_4

    :goto_0
    if-eqz p0, :cond_3

    goto :goto_1

    :cond_3
    sub-int/2addr p1, p2

    :goto_1
    move v0, p1

    goto :goto_3

    :cond_4
    if-eqz p0, :cond_5

    if-gt p2, p1, :cond_6

    goto :goto_2

    :cond_5
    sub-int v1, p3, p2

    if-le v1, p1, :cond_6

    :goto_2
    if-nez p0, :cond_3

    goto :goto_1

    :cond_6
    if-nez p0, :cond_0

    :goto_3
    return v0
.end method

.method public static final e(Lkotlinx/serialization/encoding/Decoder;)Lf3/q;
    .locals 3

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p0, Lf3/q;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lf3/q;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final f(Ljava/util/ArrayList;)Z
    .locals 11

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ge v0, v1, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-static {p0}, Lr2/m;->t(Ljava/util/List;)I

    move-result v4

    move v5, v1

    :goto_0
    if-ge v5, v4, :cond_3

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LB0/n;

    check-cast v3, LB0/n;

    invoke-virtual {v3}, LB0/n;->e()Lb0/d;

    move-result-object v8

    invoke-virtual {v8}, Lb0/d;->a()J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/c;->d(J)F

    move-result v8

    invoke-virtual {v7}, LB0/n;->e()Lb0/d;

    move-result-object v9

    invoke-virtual {v9}, Lb0/d;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/c;->d(J)F

    move-result v9

    sub-float/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    invoke-virtual {v3}, LB0/n;->e()Lb0/d;

    move-result-object v3

    invoke-virtual {v3}, Lb0/d;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/c;->e(J)F

    move-result v3

    invoke-virtual {v7}, LB0/n;->e()Lb0/d;

    move-result-object v7

    invoke-virtual {v7}, Lb0/d;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/c;->e(J)F

    move-result v7

    sub-float/2addr v3, v7

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    invoke-static {v8, v3}, La/a;->P(FF)J

    move-result-wide v7

    new-instance v3, Lb0/c;

    invoke-direct {v3, v7, v8}, Lb0/c;-><init>(J)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v3, v6

    goto :goto_0

    :cond_2
    :goto_1
    sget-object v0, Lr2/t;->d:Lr2/t;

    :cond_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result p0

    if-ne p0, v2, :cond_4

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lb0/c;

    iget-wide v3, p0, Lb0/c;->a:J

    goto :goto_3

    :cond_4
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_7

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0}, Lr2/m;->t(Ljava/util/List;)I

    move-result v3

    if-gt v2, v3, :cond_5

    move v4, v2

    :goto_2
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb0/c;

    iget-wide v5, v5, Lb0/c;->a:J

    check-cast p0, Lb0/c;

    iget-wide v7, p0, Lb0/c;->a:J

    invoke-static {v7, v8, v5, v6}, Lb0/c;->h(JJ)J

    move-result-wide v5

    new-instance p0, Lb0/c;

    invoke-direct {p0, v5, v6}, Lb0/c;-><init>(J)V

    if-eq v4, v3, :cond_5

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_5
    check-cast p0, Lb0/c;

    iget-wide v3, p0, Lb0/c;->a:J

    :goto_3
    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result p0

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v0

    cmpg-float p0, v0, p0

    if-gez p0, :cond_6

    goto :goto_4

    :cond_6
    move v2, v1

    :goto_4
    return v2

    :cond_7
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Empty collection can\'t be reduced."

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final g(JLr/T;)V
    .locals 2

    sget-object v0, Lr/T;->d:Lr/T;

    const v1, 0x7fffffff

    if-ne p2, v0, :cond_1

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result p0

    if-eq p0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result p0

    if-eq p0, v1, :cond_2

    :goto_0
    return-void

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ll1/g;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ll1/g;-><init>(LD2/e;Lu2/d;)V

    invoke-interface {p0, v0, p2}, Lh1/h;->a(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static i(Ljava/lang/String;)Lh3/q;
    .locals 10

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lh3/q;->c:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->lookingAt()Z

    move-result v1

    const/16 v2, 0x22

    if-eqz v1, :cond_5

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "typeSubtype.group(1)"

    invoke-static {v4, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v5, "US"

    invoke-static {v5, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v5, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x2

    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v6

    const-string v7, "typeSubtype.group(2)"

    invoke-static {v7, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    sget-object v5, Lh3/q;->d:Ljava/util/regex/Pattern;

    invoke-virtual {v5, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v7, 0x0

    if-ge v0, v6, :cond_4

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v5, v0, v6}, Ljava/util/regex/Matcher;->region(II)Ljava/util/regex/Matcher;

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->lookingAt()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v5, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->end()I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v5, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_1

    const/4 v6, 0x3

    invoke-virtual {v5, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v6

    goto :goto_1

    :cond_1
    const-string v8, "\'"

    invoke-static {v6, v7, v8}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-static {v6, v7, v8}, LN2/v;->l0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-le v7, v3, :cond_2

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    sub-int/2addr v7, v1

    invoke-virtual {v6, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    const-string v7, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v7, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    :goto_1
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->end()I

    move-result v0

    goto :goto_0

    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Parameter is not formatted correctly: \""

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    const-string v3, "this as java.lang.String).substring(startIndex)"

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\" for: \""

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1, p0, v2}, LB/j;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    new-instance v0, Lh3/q;

    new-array v1, v7, [Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-direct {v0, p0, v1}, Lh3/q;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    return-object v0

    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "No subtype found for: \""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final j(Landroid/view/View;)Lg1/a;
    .locals 2

    const v0, 0x7f070045

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg1/a;

    if-nez v1, :cond_0

    new-instance v1, Lg1/a;

    invoke-direct {v1}, Lg1/a;-><init>()V

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public static final k(III)I
    .locals 1

    if-lez p2, :cond_4

    if-lt p0, p1, :cond_0

    goto :goto_6

    :cond_0
    rem-int v0, p1, p2

    if-ltz v0, :cond_1

    goto :goto_0

    :cond_1
    add-int/2addr v0, p2

    :goto_0
    rem-int/2addr p0, p2

    if-ltz p0, :cond_2

    goto :goto_1

    :cond_2
    add-int/2addr p0, p2

    :goto_1
    sub-int/2addr v0, p0

    rem-int/2addr v0, p2

    if-ltz v0, :cond_3

    goto :goto_2

    :cond_3
    add-int/2addr v0, p2

    :goto_2
    sub-int/2addr p1, v0

    goto :goto_6

    :cond_4
    if-gez p2, :cond_9

    if-gt p0, p1, :cond_5

    goto :goto_6

    :cond_5
    neg-int p2, p2

    rem-int/2addr p0, p2

    if-ltz p0, :cond_6

    goto :goto_3

    :cond_6
    add-int/2addr p0, p2

    :goto_3
    rem-int v0, p1, p2

    if-ltz v0, :cond_7

    goto :goto_4

    :cond_7
    add-int/2addr v0, p2

    :goto_4
    sub-int/2addr p0, v0

    rem-int/2addr p0, p2

    if-ltz p0, :cond_8

    goto :goto_5

    :cond_8
    add-int/2addr p0, p2

    :goto_5
    add-int/2addr p1, p0

    :goto_6
    return p1

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Step is zero."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static l(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;
    .locals 2

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-interface {p1, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/NoSuchElementException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Key "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " is missing in the map."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    return-object v0
.end method

.method public static varargs m([Lq2/i;)Ljava/util/LinkedHashMap;
    .locals 2

    new-instance v0, Ljava/util/LinkedHashMap;

    array-length v1, p0

    invoke-static {v1}, Lr2/x;->n(I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-static {v0, p0}, Lr2/x;->q(Ljava/util/HashMap;[Lq2/i;)V

    return-object v0
.end method

.method public static n(I)I
    .locals 1

    if-gez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x3

    if-ge p0, v0, :cond_1

    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_1
    const/high16 v0, 0x40000000    # 2.0f

    if-ge p0, v0, :cond_2

    int-to-float p0, p0

    const/high16 v0, 0x3f400000    # 0.75f

    div-float/2addr p0, v0

    const/high16 v0, 0x3f800000    # 1.0f

    add-float/2addr p0, v0

    float-to-int p0, p0

    goto :goto_0

    :cond_2
    const p0, 0x7fffffff

    :goto_0
    return p0
.end method

.method public static varargs o([Lq2/i;)Ljava/util/Map;
    .locals 2

    array-length v0, p0

    if-lez v0, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    array-length v1, p0

    invoke-static {v1}, Lr2/x;->n(I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-static {v0, p0}, Lr2/x;->q(Ljava/util/HashMap;[Lq2/i;)V

    goto :goto_0

    :cond_0
    sget-object v0, Lr2/u;->d:Lr2/u;

    :goto_0
    return-object v0
.end method

.method public static final p(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "method"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "GET"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "HEAD"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final q(Ljava/util/HashMap;[Lq2/i;)V
    .locals 4

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    iget-object v3, v2, Lq2/i;->d:Ljava/lang/Object;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    invoke-interface {p0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static r(Ljava/util/ArrayList;)Ljava/util/Map;
    .locals 3

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v1

    invoke-static {v1}, Lr2/x;->n(I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq2/i;

    iget-object v2, v1, Lq2/i;->d:Ljava/lang/Object;

    iget-object v1, v1, Lq2/i;->e:Ljava/lang/Object;

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lq2/i;

    const-string v0, "pair"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lq2/i;->d:Ljava/lang/Object;

    iget-object p0, p0, Lq2/i;->e:Ljava/lang/Object;

    invoke-static {v0, p0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    const-string p0, "singletonMap(...)"

    invoke-static {p0, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    sget-object v0, Lr2/u;->d:Lr2/u;

    :cond_2
    :goto_1
    return-object v0
.end method

.method public static s(Ljava/util/Map;)Ljava/util/Map;
    .locals 2

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    invoke-static {p0}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lr2/x;->u(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p0

    goto :goto_0

    :cond_1
    sget-object p0, Lr2/u;->d:Lr2/u;

    :goto_0
    return-object p0
.end method

.method public static t(Ljava/util/Map;)Ljava/util/LinkedHashMap;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    return-object v0
.end method

.method public static final u(Ljava/util/Map;)Ljava/util/Map;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map$Entry;

    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, p0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object p0

    const-string v0, "with(...)"

    invoke-static {v0, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method
