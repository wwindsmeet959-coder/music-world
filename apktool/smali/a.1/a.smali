.class public abstract La/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF0/e;
.implements Lkotlinx/serialization/encoding/Decoder;
.implements Lc3/a;


# static fields
.field public static d:Li0/f;

.field public static e:Li0/f;

.field public static f:Li0/f;

.field public static g:Li0/f;

.field public static h:Li0/f;

.field public static i:Li0/f;

.field public static j:Li0/f;

.field public static k:Li0/f;


# direct methods
.method public static final A0(LV2/r;LV2/r;LD2/e;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x2

    :try_start_0
    invoke-static {v0, p2}, LE2/A;->d(ILjava/lang/Object;)V

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    new-instance p2, LQ2/p;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LQ2/p;-><init>(Ljava/lang/Throwable;Z)V

    move-object p1, p2

    :goto_0
    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1}, LQ2/f0;->R(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LQ2/y;->e:LV2/u;

    if-ne p0, p1, :cond_1

    goto :goto_1

    :cond_1
    instance-of p1, p0, LQ2/p;

    if-nez p1, :cond_2

    invoke-static {p0}, LQ2/y;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :goto_1
    return-object p2

    :cond_2
    check-cast p0, LQ2/p;

    iget-object p0, p0, LQ2/p;->a:Ljava/lang/Throwable;

    throw p0
.end method

.method public static final B0(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final G(Lcom/ar/music/app/data/LyricCue;IIDLjava/lang/String;ZZLD2/a;LJ/p;I)V
    .locals 61

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v0, p9

    move/from16 v15, p10

    sget-object v14, LV/n;->a:LV/n;

    const/16 v12, 0x30

    const/16 v11, 0x8

    const v10, 0x299ad51a

    invoke-virtual {v0, v10}, LJ/p;->X(I)LJ/p;

    const/4 v10, 0x6

    and-int/lit8 v17, v15, 0x6

    move-object/from16 v18, v14

    const/4 v14, 0x4

    const/4 v10, 0x2

    if-nez v17, :cond_2

    and-int/lit8 v17, v15, 0x8

    if-nez v17, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    :goto_0
    if-eqz v17, :cond_1

    move/from16 v17, v14

    goto :goto_1

    :cond_1
    move/from16 v17, v10

    :goto_1
    or-int v17, v15, v17

    goto :goto_2

    :cond_2
    move/from16 v17, v15

    :goto_2
    and-int/lit8 v20, v15, 0x30

    const/16 v21, 0x10

    if-nez v20, :cond_4

    invoke-virtual {v0, v2}, LJ/p;->e(I)Z

    move-result v20

    if-eqz v20, :cond_3

    const/16 v20, 0x20

    goto :goto_3

    :cond_3
    move/from16 v20, v21

    :goto_3
    or-int v17, v17, v20

    :cond_4
    and-int/lit16 v11, v15, 0x180

    if-nez v11, :cond_6

    invoke-virtual {v0, v3}, LJ/p;->e(I)Z

    move-result v11

    if-eqz v11, :cond_5

    const/16 v11, 0x100

    goto :goto_4

    :cond_5
    const/16 v11, 0x80

    :goto_4
    or-int v17, v17, v11

    :cond_6
    and-int/lit16 v11, v15, 0xc00

    if-nez v11, :cond_8

    invoke-virtual {v0, v4, v5}, LJ/p;->c(D)Z

    move-result v11

    if-eqz v11, :cond_7

    const/16 v11, 0x800

    goto :goto_5

    :cond_7
    const/16 v11, 0x400

    :goto_5
    or-int v17, v17, v11

    :cond_8
    and-int/lit16 v11, v15, 0x6000

    if-nez v11, :cond_a

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    const/16 v11, 0x4000

    goto :goto_6

    :cond_9
    const/16 v11, 0x2000

    :goto_6
    or-int v17, v17, v11

    :cond_a
    const/high16 v11, 0x30000

    and-int/2addr v11, v15

    if-nez v11, :cond_c

    invoke-virtual {v0, v7}, LJ/p;->h(Z)Z

    move-result v11

    if-eqz v11, :cond_b

    const/high16 v11, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v11, 0x10000

    :goto_7
    or-int v17, v17, v11

    :cond_c
    const/high16 v11, 0x180000

    and-int/2addr v11, v15

    if-nez v11, :cond_e

    invoke-virtual {v0, v8}, LJ/p;->h(Z)Z

    move-result v11

    if-eqz v11, :cond_d

    const/high16 v11, 0x100000

    goto :goto_8

    :cond_d
    const/high16 v11, 0x80000

    :goto_8
    or-int v17, v17, v11

    :cond_e
    const/high16 v11, 0xc00000

    and-int/2addr v11, v15

    if-nez v11, :cond_10

    move-object/from16 v11, p8

    invoke-virtual {v0, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_f

    const/high16 v22, 0x800000

    goto :goto_9

    :cond_f
    const/high16 v22, 0x400000

    :goto_9
    or-int v17, v17, v22

    goto :goto_a

    :cond_10
    move-object/from16 v11, p8

    :goto_a
    const v22, 0x492493

    and-int v12, v17, v22

    const v13, 0x492492

    if-ne v12, v13, :cond_12

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v12

    if-nez v12, :cond_11

    goto :goto_b

    :cond_11
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    goto/16 :goto_56

    :cond_12
    :goto_b
    sget-object v12, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LW1/a;

    sget-object v12, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LW1/b;

    if-ne v2, v3, :cond_13

    const/4 v15, 0x1

    goto :goto_c

    :cond_13
    const/4 v15, 0x0

    :goto_c
    if-ge v2, v3, :cond_14

    const/16 v22, 0x1

    goto :goto_d

    :cond_14
    const/16 v22, 0x0

    :goto_d
    add-int/lit8 v9, v3, 0x4

    if-le v2, v9, :cond_15

    const/16 v28, 0x1

    goto :goto_e

    :cond_15
    const/16 v28, 0x0

    :goto_e
    const/high16 v34, 0x3f800000    # 1.0f

    const-string v9, "apple"

    if-eqz v15, :cond_16

    move/from16 v14, v34

    goto :goto_10

    :cond_16
    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_17

    if-eqz v28, :cond_17

    const v25, 0x3e23d70a    # 0.16f

    :goto_f
    move/from16 v14, v25

    goto :goto_10

    :cond_17
    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_18

    if-eqz v22, :cond_18

    const v25, 0x3e8f5c29    # 0.28f

    goto :goto_f

    :cond_18
    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_19

    const v25, 0x3eb851ec    # 0.36f

    goto :goto_f

    :cond_19
    if-eqz v28, :cond_1a

    const v25, 0x3e75c28f    # 0.24f

    goto :goto_f

    :cond_1a
    if-eqz v22, :cond_1b

    const v25, 0x3ed70a3d    # 0.42f

    goto :goto_f

    :cond_1b
    const v25, 0x3f0f5c29    # 0.56f

    goto :goto_f

    :goto_10
    const/16 v25, 0x1a4

    if-eqz v8, :cond_1c

    const/4 v1, 0x0

    goto :goto_11

    :cond_1c
    move/from16 v1, v25

    :goto_11
    sget-object v3, Lo/y;->a:Lo/u;

    const/4 v11, 0x0

    invoke-static {v1, v11, v3, v10}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v1

    const-string v3, "lyricAlpha"

    invoke-static {v14, v1, v3, v0}, Lo/h;->a(FLo/z;Ljava/lang/String;LJ/p;)LJ/X0;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->hashCode()I

    move-result v3

    const-string v14, "karaoke"

    const-string v11, "holo"

    const-string v2, "classic"

    move-object/from16 v29, v1

    const-string v1, "minimal"

    sparse-switch v3, :sswitch_data_0

    goto :goto_13

    :sswitch_0
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    :cond_1d
    :goto_12
    move/from16 v3, v34

    goto :goto_14

    :sswitch_1
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    goto :goto_13

    :cond_1e
    if-eqz v15, :cond_1d

    const v3, 0x3f818937    # 1.012f

    goto :goto_14

    :sswitch_2
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1f

    goto :goto_13

    :cond_1f
    if-eqz v15, :cond_20

    const v3, 0x3f847ae1    # 1.035f

    goto :goto_14

    :cond_20
    if-eqz v28, :cond_21

    const v3, 0x3f733333    # 0.95f

    goto :goto_14

    :cond_21
    const v3, 0x3f7851ec    # 0.97f

    goto :goto_14

    :sswitch_3
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_22

    goto :goto_13

    :sswitch_4
    invoke-virtual {v6, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_22

    :goto_13
    goto :goto_12

    :cond_22
    if-eqz v15, :cond_1d

    const v3, 0x3f828f5c    # 1.02f

    :goto_14
    const/4 v10, 0x0

    move-object/from16 v30, v9

    move-object/from16 v31, v11

    if-eqz v8, :cond_23

    const/4 v9, 0x6

    const/4 v11, 0x0

    invoke-static {v11, v11, v10, v9}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v32

    move-object/from16 v9, v32

    move-object/from16 v32, v14

    const/4 v14, 0x4

    goto :goto_15

    :cond_23
    const v9, 0x3f3851ec    # 0.72f

    const/high16 v11, 0x43960000    # 300.0f

    move-object/from16 v32, v14

    const/4 v14, 0x4

    invoke-static {v9, v11, v10, v14}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v9

    :goto_15
    const-string v11, "lyricScale"

    invoke-static {v3, v9, v11, v0}, Lo/h;->a(FLo/z;Ljava/lang/String;LJ/p;)LJ/X0;

    move-result-object v3

    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_24

    if-eqz v15, :cond_24

    iget-wide v10, v13, LW1/a;->h:J

    goto :goto_16

    :cond_24
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_25

    if-eqz v15, :cond_25

    iget-wide v10, v13, LW1/a;->b:J

    goto :goto_16

    :cond_25
    if-eqz v15, :cond_26

    iget-wide v10, v13, LW1/a;->b:J

    goto :goto_16

    :cond_26
    iget-wide v10, v13, LW1/a;->c:J

    :goto_16
    move-object/from16 v19, v12

    move-object/from16 v24, v13

    if-eqz v8, :cond_27

    const/4 v9, 0x0

    :goto_17
    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x6

    goto :goto_18

    :cond_27
    move/from16 v9, v25

    goto :goto_17

    :goto_18
    invoke-static {v9, v13, v12, v14}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v12

    const/16 v25, 0x8

    const-string v33, "lyricColor"

    move-object/from16 v35, v30

    const/4 v13, 0x2

    move-wide v9, v10

    move-object/from16 v37, v31

    move-object v11, v12

    move-object/from16 v39, v19

    move-object/from16 v12, v33

    move-object/from16 v41, v24

    const/4 v8, 0x3

    move-object/from16 v13, p9

    move v8, v14

    move-object/from16 v42, v18

    move-object/from16 v43, v32

    move/from16 v14, v25

    invoke-static/range {v9 .. v14}, Ln/B;->a(JLo/m0;Ljava/lang/String;LJ/p;I)LJ/X0;

    move-result-object v44

    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->hashCode()I

    move-result v9

    const/16 v10, 0x1c

    const/16 v11, 0x12

    const/16 v12, 0xc

    sparse-switch v9, :sswitch_data_1

    :goto_19
    move-object/from16 v9, v35

    :goto_1a
    move-object/from16 v13, v37

    goto :goto_1e

    :sswitch_5
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_28

    goto :goto_19

    :cond_28
    if-eqz v7, :cond_29

    invoke-static {v12}, Lp3/l;->M(I)J

    move-result-wide v13

    :goto_1b
    move-wide/from16 v18, v13

    move-object/from16 v9, v35

    :goto_1c
    move-object/from16 v13, v37

    goto :goto_1f

    :cond_29
    const/16 v9, 0xf

    invoke-static {v9}, Lp3/l;->M(I)J

    move-result-wide v13

    goto :goto_1b

    :sswitch_6
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2a

    goto :goto_19

    :cond_2a
    if-eqz v7, :cond_2b

    invoke-static {v11}, Lp3/l;->M(I)J

    move-result-wide v13

    goto :goto_1b

    :cond_2b
    const/16 v9, 0x22

    invoke-static {v9}, Lp3/l;->M(I)J

    move-result-wide v13

    goto :goto_1b

    :sswitch_7
    move-object/from16 v9, v35

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_2c

    goto :goto_1a

    :cond_2c
    if-eqz v7, :cond_2d

    const/16 v13, 0x11

    :goto_1d
    invoke-static {v13}, Lp3/l;->M(I)J

    move-result-wide v13

    move-wide/from16 v18, v13

    goto :goto_1c

    :cond_2d
    const/16 v13, 0x1e

    goto :goto_1d

    :sswitch_8
    move-object/from16 v9, v35

    move-object/from16 v13, v37

    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_2f

    :goto_1e
    if-eqz v7, :cond_2e

    invoke-static/range {v21 .. v21}, Lp3/l;->M(I)J

    move-result-wide v18

    goto :goto_1f

    :cond_2e
    const/16 v14, 0x1b

    invoke-static {v14}, Lp3/l;->M(I)J

    move-result-wide v18

    goto :goto_1f

    :cond_2f
    if-eqz v7, :cond_30

    invoke-static/range {v21 .. v21}, Lp3/l;->M(I)J

    move-result-wide v18

    goto :goto_1f

    :cond_30
    invoke-static {v10}, Lp3/l;->M(I)J

    move-result-wide v18

    :goto_1f
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    const-wide v20, 0xff00000000L

    if-eqz v14, :cond_31

    invoke-static/range {v18 .. v19}, Lp3/l;->v(J)V

    and-long v10, v18, v20

    invoke-static/range {v18 .. v19}, LP0/m;->c(J)F

    move-result v20

    const v21, 0x3f947ae1    # 1.16f

    mul-float v14, v20, v21

    invoke-static {v14, v10, v11}, Lp3/l;->W(FJ)J

    move-result-wide v10

    goto :goto_20

    :cond_31
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_32

    invoke-static/range {v18 .. v19}, Lp3/l;->v(J)V

    and-long v10, v18, v20

    invoke-static/range {v18 .. v19}, LP0/m;->c(J)F

    move-result v14

    const/high16 v20, 0x3fc00000    # 1.5f

    mul-float v14, v14, v20

    invoke-static {v14, v10, v11}, Lp3/l;->W(FJ)J

    move-result-wide v10

    goto :goto_20

    :cond_32
    invoke-static/range {v18 .. v19}, Lp3/l;->v(J)V

    and-long v10, v18, v20

    invoke-static/range {v18 .. v19}, LP0/m;->c(J)F

    move-result v14

    const v20, 0x3f9eb852    # 1.24f

    mul-float v14, v14, v20

    invoke-static {v14, v10, v11}, Lp3/l;->W(FJ)J

    move-result-wide v10

    :goto_20
    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->hashCode()I

    move-result v14

    const-wide v20, -0x4036666666666666L    # -0.2

    sparse-switch v14, :sswitch_data_2

    :goto_21
    move-object/from16 v14, v39

    goto/16 :goto_25

    :sswitch_9
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_33

    goto :goto_21

    :cond_33
    move-object/from16 v14, v39

    iget-object v12, v14, LW1/b;->c:LI0/o;

    sget-object v50, LI0/y;->i:LI0/y;

    invoke-static/range {v20 .. v21}, Lp3/l;->L(D)J

    move-result-wide v53

    new-instance v20, LD0/J;

    const/16 v51, 0x0

    const/16 v55, 0x0

    const-wide/16 v46, 0x0

    const v58, 0xfdff59

    move-object/from16 v45, v20

    move-wide/from16 v48, v18

    move-object/from16 v52, v12

    move-wide/from16 v56, v10

    invoke-direct/range {v45 .. v58}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    :goto_22
    move-object/from16 v8, v20

    goto/16 :goto_26

    :sswitch_a
    move-object/from16 v14, v39

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_34

    goto/16 :goto_25

    :cond_34
    iget-object v12, v14, LW1/b;->a:LI0/o;

    sget-object v50, LI0/y;->h:LI0/y;

    invoke-static/range {v20 .. v21}, Lp3/l;->L(D)J

    move-result-wide v53

    new-instance v20, LD0/J;

    new-instance v8, LI0/s;

    invoke-direct {v8, v15}, LI0/s;-><init>(I)V

    const-wide/16 v46, 0x0

    const/16 v55, 0x0

    const v58, 0xfdff51

    move-object/from16 v45, v20

    move-wide/from16 v48, v18

    move-object/from16 v51, v8

    move-object/from16 v52, v12

    move-wide/from16 v56, v10

    invoke-direct/range {v45 .. v58}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    goto :goto_22

    :sswitch_b
    move-object/from16 v14, v39

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_35

    goto :goto_25

    :cond_35
    iget-object v8, v14, LW1/b;->j:LD0/J;

    iget-object v12, v14, LW1/b;->b:LI0/o;

    if-eqz v15, :cond_36

    sget-object v20, LI0/y;->k:LI0/y;

    :goto_23
    move-object/from16 v50, v20

    goto :goto_24

    :cond_36
    sget-object v20, LI0/y;->j:LI0/y;

    goto :goto_23

    :goto_24
    const-wide v24, -0x401999999999999aL    # -0.7

    invoke-static/range {v24 .. v25}, Lp3/l;->L(D)J

    move-result-wide v53

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v46, 0x0

    const/16 v51, 0x0

    const v59, 0xfdff59

    move-object/from16 v45, v8

    move-wide/from16 v48, v18

    move-object/from16 v52, v12

    move-wide/from16 v55, v10

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    goto :goto_22

    :sswitch_c
    move-object/from16 v14, v39

    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_37

    :goto_25
    iget-object v8, v14, LW1/b;->j:LD0/J;

    iget-object v12, v14, LW1/b;->b:LI0/o;

    sget-object v50, LI0/y;->k:LI0/y;

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v46, 0x0

    const/16 v51, 0x0

    const-wide/16 v53, 0x0

    const v59, 0xfdffd9

    move-object/from16 v45, v8

    move-wide/from16 v48, v18

    move-object/from16 v52, v12

    move-wide/from16 v55, v10

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    goto/16 :goto_22

    :cond_37
    iget-object v8, v14, LW1/b;->j:LD0/J;

    iget-object v12, v14, LW1/b;->b:LI0/o;

    sget-object v50, LI0/y;->k:LI0/y;

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v46, 0x0

    const/16 v51, 0x0

    const-wide/16 v53, 0x0

    const v59, 0xfdffd9

    move-object/from16 v45, v8

    move-wide/from16 v48, v18

    move-object/from16 v52, v12

    move-wide/from16 v55, v10

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    goto/16 :goto_22

    :goto_26
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getStartMs()I

    move-result v10

    int-to-double v10, v10

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getEndMs()I

    move-result v12

    move-object/from16 v37, v13

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getStartMs()I

    move-result v13

    if-le v12, v13, :cond_38

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getEndMs()I

    move-result v12

    int-to-double v12, v12

    :goto_27
    move-object/from16 v35, v8

    goto :goto_28

    :cond_38
    const-wide v12, 0x40b0680000000000L    # 4200.0

    add-double/2addr v12, v10

    goto :goto_27

    :goto_28
    if-eqz v15, :cond_3a

    sub-double v24, v4, v10

    sub-double/2addr v12, v10

    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    cmpg-double v20, v12, v10

    if-gez v20, :cond_39

    move-wide v12, v10

    :cond_39
    div-double v45, v24, v12

    const-wide/16 v47, 0x0

    const-wide/high16 v49, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v45 .. v50}, LE1/b;->A(DDD)D

    move-result-wide v10

    double-to-float v10, v10

    move v11, v10

    goto :goto_29

    :cond_3a
    if-eqz v22, :cond_3b

    move/from16 v11, v34

    goto :goto_29

    :cond_3b
    const/4 v11, 0x0

    :goto_29
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    const/4 v12, 0x7

    if-eqz v10, :cond_3e

    if-eqz v7, :cond_3c

    const/4 v10, 0x6

    int-to-float v8, v10

    goto :goto_2a

    :cond_3c
    const/16 v8, 0xc

    int-to-float v10, v8

    move v8, v10

    :goto_2a
    if-eqz v7, :cond_3d

    const/4 v10, 0x3

    int-to-float v13, v10

    goto :goto_2b

    :cond_3d
    int-to-float v13, v12

    :goto_2b
    new-instance v10, Lt/Z;

    invoke-direct {v10, v8, v13, v8, v13}, Lt/Z;-><init>(FFFF)V

    :goto_2c
    const/16 v8, 0x8

    goto :goto_32

    :cond_3e
    invoke-static {v6, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_41

    if-eqz v7, :cond_3f

    const/4 v8, 0x6

    int-to-float v10, v8

    goto :goto_2d

    :cond_3f
    const/4 v8, 0x6

    const/16 v10, 0xe

    int-to-float v13, v10

    move v10, v13

    :goto_2d
    if-eqz v7, :cond_40

    const/4 v13, 0x2

    int-to-float v12, v13

    goto :goto_2e

    :cond_40
    int-to-float v12, v8

    :goto_2e
    invoke-static {v10, v12}, Landroidx/compose/foundation/layout/a;->b(FF)Lt/Z;

    move-result-object v10

    goto :goto_2c

    :cond_41
    if-eqz v7, :cond_42

    const/4 v8, 0x4

    int-to-float v8, v8

    move v10, v8

    const/16 v8, 0x8

    goto :goto_2f

    :cond_42
    const/16 v8, 0x8

    int-to-float v10, v8

    :goto_2f
    if-eqz v7, :cond_43

    const/4 v12, 0x3

    :goto_30
    int-to-float v13, v12

    goto :goto_31

    :cond_43
    const/4 v12, 0x6

    goto :goto_30

    :goto_31
    invoke-static {v10, v13}, Landroidx/compose/foundation/layout/a;->b(FF)Lt/Z;

    move-result-object v10

    :goto_32
    invoke-static/range {v42 .. v42}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v12

    if-eqz v7, :cond_44

    const/4 v13, 0x1

    int-to-float v8, v13

    move/from16 v36, v11

    move v11, v8

    :goto_33
    const/4 v8, 0x0

    goto :goto_34

    :cond_44
    move/from16 v36, v11

    const/4 v8, 0x2

    const/4 v13, 0x1

    int-to-float v11, v8

    goto :goto_33

    :goto_34
    invoke-static {v12, v8, v11, v13}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v11

    if-eqz v7, :cond_45

    const/16 v8, 0xc

    int-to-float v8, v8

    goto :goto_35

    :cond_45
    const/16 v8, 0x12

    int-to-float v12, v8

    move v8, v12

    :goto_35
    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v11, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    invoke-static {v6, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_46

    if-eqz v15, :cond_46

    move-object v12, v14

    move-object/from16 v11, v41

    iget-wide v13, v11, LW1/a;->b:J

    const v4, 0x3d4ccccd    # 0.05f

    invoke-static {v4, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v5

    invoke-virtual {v11}, LW1/a;->b()J

    move-result-wide v13

    invoke-static {v4, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v4

    filled-new-array {v5, v4}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v46

    new-instance v4, Lc0/C;

    const-wide/16 v48, 0x0

    const/16 v52, 0x0

    const/16 v47, 0x0

    const-wide v50, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v45, v4

    invoke-direct/range {v45 .. v52}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    goto :goto_36

    :cond_46
    move-object v12, v14

    move-object/from16 v11, v41

    invoke-static {v6, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_47

    if-eqz v15, :cond_47

    iget-wide v4, v11, LW1/a;->j:J

    const v13, 0x3f0ccccd    # 0.55f

    invoke-static {v13, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    invoke-static {v4, v5}, Lc0/u;->a(J)Lc0/u;

    move-result-object v4

    invoke-static {}, Lc0/p;->v()J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v5

    filled-new-array {v4, v5}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v46

    new-instance v4, Lc0/C;

    const-wide/16 v48, 0x0

    const/16 v52, 0x0

    const/16 v47, 0x0

    const-wide v50, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v45, v4

    invoke-direct/range {v45 .. v52}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    goto :goto_36

    :cond_47
    sget v4, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->v()J

    move-result-wide v4

    invoke-static {v4, v5}, Lc0/u;->a(J)Lc0/u;

    move-result-object v4

    invoke-static {}, Lc0/p;->v()J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v5

    filled-new-array {v4, v5}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v46

    new-instance v4, Lc0/C;

    const-wide/16 v48, 0x0

    const/16 v52, 0x0

    const/16 v47, 0x0

    const-wide v50, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v45, v4

    invoke-direct/range {v45 .. v52}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    :goto_36
    invoke-static {v8, v4}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v22

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v23, 0x0

    const/16 v27, 0x7

    move-object/from16 v26, p8

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    invoke-static {v4, v10}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v4

    sget-object v5, LV/b;->d:LV/i;

    const/4 v8, 0x0

    invoke-static {v5, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    invoke-static/range {p9 .. p9}, LJ/d;->H(LJ/p;)I

    move-result v13

    invoke-virtual/range {p9 .. p9}, LJ/p;->y()LJ/n0;

    move-result-object v14

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v22, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v8

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v22

    if-eqz v22, :cond_48

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_37

    :cond_48
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_37
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v8

    invoke-static {v8, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v8

    invoke-static {v8, v0, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v8

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v10

    if-nez v10, :cond_49

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v10, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4a

    :cond_49
    invoke-static {v13, v0, v13, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4a
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v8

    invoke-static {v8, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v42 .. v42}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v4

    const v8, 0x424ca5e3

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    move-object/from16 v10, v29

    invoke-virtual {v0, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v8, v13

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v8, :cond_4b

    if-ne v13, v14, :cond_4c

    :cond_4b
    new-instance v13, LR2/c;

    const/4 v8, 0x3

    invoke-direct {v13, v3, v10, v8}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4c
    check-cast v13, LD2/c;

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    invoke-static {v4, v13}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v3

    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_51

    const/4 v4, 0x2

    if-nez p7, :cond_50

    if-nez v7, :cond_50

    const/4 v8, 0x0

    if-eqz v15, :cond_4d

    int-to-float v9, v8

    goto :goto_39

    :cond_4d
    if-eqz v28, :cond_4e

    const-wide v9, 0x400999999999999aL    # 3.2

    :goto_38
    double-to-float v9, v9

    goto :goto_39

    :cond_4e
    const-wide v9, 0x3ff999999999999aL    # 1.6

    goto :goto_38

    :goto_39
    int-to-float v10, v8

    invoke-static {v9, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    if-lez v8, :cond_4f

    invoke-static {v9, v10}, Ljava/lang/Float;->compare(FF)I

    move-result v8

    :cond_4f
    new-instance v8, LZ/a;

    const/4 v10, 0x1

    const/4 v13, 0x0

    invoke-direct {v8, v9, v9, v13, v10}, LZ/a;-><init>(FFIZ)V

    move-object/from16 v9, v42

    invoke-static {v9, v8}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v8

    goto :goto_3b

    :cond_50
    move-object/from16 v9, v42

    goto :goto_3a

    :cond_51
    move-object/from16 v9, v42

    const/4 v4, 0x2

    :goto_3a
    move-object v8, v9

    :goto_3b
    invoke-interface {v3, v8}, LV/q;->c(LV/q;)LV/q;

    move-result-object v3

    sget-object v8, LV/b;->m:LV/h;

    sget-object v10, Lt/i;->a:Lt/g0;

    const/16 v13, 0x30

    invoke-static {v10, v8, v0, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    invoke-static/range {p9 .. p9}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual/range {p9 .. p9}, LJ/p;->y()LJ/n0;

    move-result-object v13

    invoke-static {v0, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v4

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_52

    invoke-virtual {v0, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_3c

    :cond_52
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_3c
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v4

    invoke-static {v4, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v0, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v8

    if-nez v8, :cond_53

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v8, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_54

    :cond_53
    invoke-static {v10, v0, v10, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_54
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v4

    invoke-static {v4, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x5

    const/16 v4, 0x9

    const/16 v8, 0x14

    if-eqz v1, :cond_5c

    const v1, 0x19db2944

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    if-eqz v7, :cond_55

    const/16 v1, 0xe

    int-to-float v1, v1

    goto :goto_3d

    :cond_55
    int-to-float v1, v8

    :goto_3d
    invoke-static {v9, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v22

    if-eqz v7, :cond_56

    const/4 v1, 0x6

    int-to-float v1, v1

    :goto_3e
    move/from16 v24, v1

    goto :goto_3f

    :cond_56
    int-to-float v1, v4

    goto :goto_3e

    :goto_3f
    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v23, 0x0

    const/16 v27, 0xd

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v5, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    invoke-static/range {p9 .. p9}, LJ/d;->H(LJ/p;)I

    move-result v2

    invoke-virtual/range {p9 .. p9}, LJ/p;->y()LJ/n0;

    move-result-object v8

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v10

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v12

    if-eqz v12, :cond_57

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_40

    :cond_57
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_40
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v10

    invoke-static {v10, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v8

    if-nez v8, :cond_58

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_59

    :cond_58
    invoke-static {v2, v0, v2, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_59
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v2

    invoke-static {v2, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v15, :cond_5a

    const/4 v1, 0x7

    int-to-float v1, v1

    goto :goto_41

    :cond_5a
    int-to-float v1, v3

    :goto_41
    invoke-static {v9, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {}, Lx/e;->b()Lx/d;

    move-result-object v2

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    if-eqz v15, :cond_5b

    invoke-virtual {v11}, LW1/a;->a()J

    move-result-wide v2

    goto :goto_42

    :cond_5b
    invoke-virtual {v11}, LW1/a;->d()J

    move-result-wide v2

    const v4, 0x3f266666    # 0.65f

    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    :goto_42
    invoke-static {v2, v3, v1}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->s()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    move-object v2, v9

    move-object v1, v11

    move-object v8, v14

    move v3, v15

    move/from16 v60, v36

    move-object/from16 v4, v37

    goto/16 :goto_4b

    :cond_5c
    invoke-static {v6, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_61

    const v1, 0x19e3456b

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const/4 v1, 0x1

    add-int/lit8 v1, p1, 0x1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v2, v1}, LN2/o;->L0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12}, LW1/b;->d()LD0/J;

    move-result-object v16

    if-eqz v7, :cond_5d

    const/16 v2, 0x8

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v12

    :goto_43
    move-wide/from16 v19, v12

    goto :goto_44

    :cond_5d
    const-wide/high16 v12, 0x4023000000000000L    # 9.5

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v12

    goto :goto_43

    :goto_44
    const-wide v12, 0x3fd999999999999aL    # 0.4

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    if-eqz v15, :cond_5e

    invoke-virtual {v11}, LW1/a;->a()J

    move-result-wide v12

    :goto_45
    move-wide/from16 v40, v12

    goto :goto_46

    :cond_5e
    iget-wide v12, v11, LW1/a;->e:J

    goto :goto_45

    :goto_46
    if-eqz v7, :cond_5f

    int-to-float v2, v8

    goto :goto_47

    :cond_5f
    const/16 v2, 0x1c

    int-to-float v2, v2

    :goto_47
    invoke-static {v9, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v16

    if-eqz v7, :cond_60

    int-to-float v2, v3

    :goto_48
    move/from16 v18, v2

    goto :goto_49

    :cond_60
    int-to-float v2, v4

    goto :goto_48

    :goto_49
    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v17, 0x0

    const/16 v21, 0xd

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v10

    const/16 v28, 0x0

    const/16 v31, 0x0

    const-wide/16 v2, 0x0

    move-object v8, v14

    move-object/from16 v4, v37

    move-wide v13, v2

    const/4 v2, 0x0

    move v3, v15

    move-object v15, v2

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfff8

    move-object v2, v9

    move-object v9, v1

    move-object v1, v11

    move/from16 v60, v36

    move-wide/from16 v11, v40

    move-object/from16 v30, p9

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    goto/16 :goto_4b

    :cond_61
    move-object v2, v9

    move-object v1, v11

    move-object v8, v14

    move v3, v15

    move/from16 v60, v36

    move-object/from16 v4, v37

    const v9, 0x19ea61f1

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    if-eqz v3, :cond_63

    if-nez v7, :cond_63

    const v9, 0x19ec6cd3

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    const/4 v9, 0x3

    int-to-float v9, v9

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v9

    invoke-static/range {v18 .. v19}, LP0/m;->c(J)F

    move-result v10

    const v11, 0x3f8ccccd    # 1.1f

    mul-float/2addr v10, v11

    new-instance v11, LP0/e;

    invoke-direct {v11, v10}, LP0/e;-><init>(F)V

    const/16 v10, 0x12

    int-to-float v10, v10

    new-instance v12, LP0/e;

    invoke-direct {v12, v10}, LP0/e;-><init>(F)V

    invoke-virtual {v11, v12}, LP0/e;->compareTo(Ljava/lang/Object;)I

    move-result v10

    if-gez v10, :cond_62

    move-object v11, v12

    :cond_62
    iget v10, v11, LP0/e;->d:F

    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {}, Lx/e;->b()Lx/d;

    move-result-object v10

    invoke-static {v9, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v9

    invoke-virtual {v1}, LW1/a;->a()J

    move-result-wide v10

    const v12, 0x3f59999a    # 0.85f

    invoke-static {v12, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v10

    invoke-static {v10, v11, v9}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v9, v0, v10}, Lt/n;->a(LV/q;LJ/p;I)V

    const/16 v9, 0xa

    int-to-float v9, v9

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v0, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    goto :goto_4a

    :cond_63
    if-nez v7, :cond_64

    const v9, 0x19f30e13

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    const/16 v9, 0xd

    int-to-float v9, v9

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v0, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    goto :goto_4a

    :cond_64
    const v9, 0x19f42f20

    invoke-virtual {v0, v9}, LJ/p;->V(I)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    :goto_4a
    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    :goto_4b
    invoke-static/range {v34 .. v34}, Lt/f0;->c(F)LV/q;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v5, v10}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    invoke-static/range {p9 .. p9}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual/range {p9 .. p9}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v0, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_65

    invoke-virtual {v0, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_4c

    :cond_65
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_4c
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v5

    invoke-static {v5, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v5

    invoke-virtual/range {p9 .. p9}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_66

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_67

    :cond_66
    invoke-static {v10, v0, v10, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_67
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v5

    invoke-static {v5, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-wide v37, 0x408f400000000000L    # 1000.0

    if-eqz v3, :cond_68

    move-object/from16 v5, v43

    invoke-static {v6, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_69

    invoke-static {v6, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_68

    goto :goto_4d

    :cond_68
    move-object/from16 v5, v35

    goto/16 :goto_54

    :cond_69
    :goto_4d
    const v3, -0x5004504

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    invoke-static {v6, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LW1/a;->d()J

    move-result-wide v9

    if-eqz v3, :cond_6a

    const v3, 0x3e99999a    # 0.3f

    :goto_4e
    invoke-static {v3, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    move-wide/from16 v46, v9

    goto :goto_4f

    :cond_6a
    const v3, 0x3eae147b    # 0.34f

    goto :goto_4e

    :goto_4f
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getText()Ljava/lang/String;

    move-result-object v9

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v53, 0x0

    const-wide/16 v55, 0x0

    const v59, 0xfffffe

    move-object/from16 v45, v35

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffe

    move-object/from16 v30, p9

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v10, v60

    const/4 v3, 0x0

    cmpl-float v3, v10, v3

    if-lez v3, :cond_6f

    invoke-static {v6, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6b

    div-double v3, p3, v37

    double-to-float v1, v3

    invoke-static {v1}, La/a;->p0(F)Lc0/C;

    move-result-object v1

    move-object/from16 v5, v35

    invoke-static {v5, v1}, LD0/J;->a(LD0/J;Lc0/C;)LD0/J;

    move-result-object v1

    :goto_50
    move-object/from16 v29, v1

    goto :goto_53

    :cond_6b
    move-object/from16 v5, v35

    invoke-virtual {v1}, LW1/a;->f()Z

    move-result v3

    if-eqz v3, :cond_6c

    const-wide v3, 0xfff7f5f0L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    :goto_51
    move-wide/from16 v46, v3

    goto :goto_52

    :cond_6c
    invoke-virtual {v1}, LW1/a;->b()J

    move-result-wide v3

    goto :goto_51

    :goto_52
    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v53, 0x0

    const-wide/16 v55, 0x0

    const v59, 0xfffffe

    move-object/from16 v45, v5

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v1

    goto :goto_50

    :goto_53
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getText()Ljava/lang/String;

    move-result-object v9

    const v1, -0x5aff9f31

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v10}, LJ/p;->d(F)Z

    move-result v1

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6d

    if-ne v3, v8, :cond_6e

    :cond_6d
    new-instance v3, LV1/G1;

    const/4 v1, 0x0

    invoke-direct {v3, v10, v1}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6e
    check-cast v3, LD2/c;

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    invoke-static {v2, v3}, Landroidx/compose/ui/draw/a;->c(LV/q;LD2/c;)LV/q;

    move-result-object v10

    const/16 v28, 0x0

    const/16 v31, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffc

    move-object/from16 v30, p9

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_6f
    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    goto/16 :goto_55

    :goto_54
    invoke-static {v6, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_70

    if-eqz v3, :cond_70

    const v1, -0x4ef958e

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getText()Ljava/lang/String;

    move-result-object v9

    div-double v1, p3, v37

    double-to-float v1, v1

    invoke-static {v1}, La/a;->p0(F)Lc0/C;

    move-result-object v1

    invoke-static {v5, v1}, LD0/J;->a(LD0/J;Lc0/C;)LD0/J;

    move-result-object v29

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffe

    move-object/from16 v30, p9

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    goto :goto_55

    :cond_70
    const v1, -0x4ed59a1

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricCue;->getText()Ljava/lang/String;

    move-result-object v9

    invoke-interface/range {v44 .. v44}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc0/u;

    iget-wide v1, v1, Lc0/u;->a:J

    const/16 v57, 0x0

    const/16 v58, 0x0

    const-wide/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v53, 0x0

    const-wide/16 v55, 0x0

    const v59, 0xfffffe

    move-object/from16 v45, v5

    move-wide/from16 v46, v1

    invoke-static/range {v45 .. v59}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffe

    move-object/from16 v30, p9

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p9 .. p9}, LJ/p;->t()V

    :goto_55
    invoke-virtual/range {p9 .. p9}, LJ/p;->s()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->s()V

    invoke-virtual/range {p9 .. p9}, LJ/p;->s()V

    :goto_56
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v11

    if-eqz v11, :cond_71

    new-instance v12, LV1/H1;

    move-object v0, v12

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, LV1/H1;-><init>(Lcom/ar/music/app/data/LyricCue;IIDLjava/lang/String;ZZLD2/a;I)V

    invoke-virtual {v11, v12}, LJ/s0;->f(LD2/e;)V

    :cond_71
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x37caea1c -> :sswitch_4
        0x30f4ca -> :sswitch_3
        0x58b835a -> :sswitch_2
        0x32e13892 -> :sswitch_1
        0x3f738da1 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        0x30f4ca -> :sswitch_8
        0x58b835a -> :sswitch_7
        0x32e13892 -> :sswitch_6
        0x3f738da1 -> :sswitch_5
    .end sparse-switch

    :sswitch_data_2
    .sparse-switch
        0x30f4ca -> :sswitch_c
        0x58b835a -> :sswitch_b
        0x32e13892 -> :sswitch_a
        0x3f738da1 -> :sswitch_9
    .end sparse-switch
.end method

.method public static final H(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 53

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const-string v2, "state"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "vm"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0x3d280724

    invoke-virtual {v15, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v14, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v14

    goto :goto_1

    :cond_1
    move v2, v14

    :goto_1
    and-int/lit8 v3, v14, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit8 v2, v2, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v0, v15

    goto/16 :goto_18

    :cond_5
    :goto_3
    iget-object v2, v0, LV1/j4;->e:Ljava/util/Map;

    iget-object v3, v0, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lcom/ar/music/app/data/Track;

    if-nez v13, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_6

    new-instance v3, LV1/g;

    const/4 v4, 0x7

    invoke-direct {v3, v0, v1, v14, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_6
    return-void

    :cond_7
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, LW1/b;

    iget-object v11, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getLyricStyle()Ljava/lang/String;

    move-result-object v27

    iget-object v2, v0, LV1/j4;->T:LV1/a2;

    iget-object v3, v2, LV1/a2;->c:Lcom/ar/music/app/data/LyricsDoc;

    const/4 v4, 0x0

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lcom/ar/music/app/data/LyricsDoc;->getTrackId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v13}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    move-object/from16 v28, v3

    goto :goto_4

    :cond_8
    move-object/from16 v28, v4

    :goto_4
    invoke-virtual {v13}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    iget-object v5, v2, LV1/a2;->a:Ljava/lang/String;

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v7, 0x0

    if-eqz v3, :cond_a

    iget-boolean v3, v2, LV1/a2;->b:Z

    if-eqz v3, :cond_9

    goto :goto_5

    :cond_9
    move/from16 v29, v7

    goto :goto_6

    :cond_a
    :goto_5
    const/16 v29, 0x1

    :goto_6
    invoke-virtual {v13}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    iget-object v2, v2, LV1/a2;->d:Ljava/lang/String;

    move-object/from16 v30, v2

    goto :goto_7

    :cond_b
    move-object/from16 v30, v4

    :goto_7
    iget-object v2, v1, LV1/S2;->p:LT2/A;

    invoke-static {v2, v15}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v31

    invoke-virtual {v13}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-boolean v3, v0, LV1/j4;->o:Z

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const v5, 0x10569a40

    invoke-virtual {v15, v5}, LJ/p;->V(I)V

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v5, :cond_c

    if-ne v6, v14, :cond_d

    :cond_c
    new-instance v6, LV1/M1;

    invoke-direct {v6, v0, v1, v13, v4}, LV1/M1;-><init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Track;Lu2/d;)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v6, LD2/e;

    invoke-virtual {v15, v7}, LJ/p;->q(Z)V

    invoke-static {v2, v3, v6, v15}, LJ/d;->h(Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    if-eqz v28, :cond_e

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    goto :goto_8

    :cond_e
    move-object v2, v4

    :goto_8
    const-string v3, "synced"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/LyricsDoc;->getHasWordSync()Z

    move-result v2

    if-eqz v2, :cond_f

    const-string v2, "word-synced \u00b7 "

    goto :goto_9

    :cond_f
    const-string v2, "synced \u00b7 "

    :goto_9
    invoke-static/range {v27 .. v27}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_a
    move-object/from16 v22, v2

    goto :goto_c

    :cond_10
    if-eqz v28, :cond_11

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    goto :goto_b

    :cond_11
    move-object v2, v4

    :goto_b
    const-string v3, "plain"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    const-string v2, "plain text"

    goto :goto_a

    :cond_12
    if-eqz v28, :cond_13

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v4

    :cond_13
    const-string v2, "instrumental"

    invoke-static {v4, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_14

    goto :goto_a

    :cond_14
    invoke-static/range {v27 .. v27}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_a

    :goto_c
    sget-object v6, LV/n;->a:LV/n;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v6, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    invoke-static {v3, v4, v15, v7}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v12

    iget v8, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v19, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v19, v14

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_15

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_15
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_d
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->e:Lu0/h;

    invoke-static {v12, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->g:Lu0/h;

    move-object/from16 v23, v11

    iget-boolean v11, v15, LJ/p;->O:Z

    if-nez v11, :cond_16

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v25, v13

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_17

    goto :goto_e

    :cond_16
    move-object/from16 v25, v13

    :goto_e
    invoke-static {v8, v15, v8, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    sget-object v13, Lu0/j;->d:Lu0/h;

    invoke-static {v13, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v6, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v8

    sget-object v2, LV/b;->n:LV/h;

    sget-object v11, Lt/i;->f:Lt/d;

    move-object/from16 v21, v6

    const/16 v6, 0x36

    invoke-static {v11, v2, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v6, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v15, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-eqz v0, :cond_18

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_18
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_f
    invoke-static {v5, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_19

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    :cond_19
    invoke-static {v6, v15, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    invoke-static {v13, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/4 v8, 0x0

    invoke-static {v3, v4, v15, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_1b

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_1b
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_10
    invoke-static {v5, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_1c

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1d

    :cond_1c
    invoke-static {v4, v15, v4, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-static {v13, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v2, "Lyrics"

    const/4 v6, 0x6

    const/4 v11, 0x6

    move-object/from16 v32, v5

    move-object/from16 v5, p2

    move-object/from16 v0, v21

    move-object/from16 v33, v7

    move v7, v11

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x2

    int-to-float v2, v2

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v10, LW1/b;->k:LD0/J;

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v37

    const/16 v46, 0x0

    const/16 v47, 0x0

    const-wide/16 v35, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v42, 0x0

    const-wide/16 v44, 0x0

    const v48, 0xfffffd

    move-object/from16 v34, v2

    invoke-static/range {v34 .. v48}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v34

    iget-wide v4, v9, LW1/a;->d:J

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v2, 0x0

    move v11, v8

    move-object v8, v2

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v17, 0x0

    move-object/from16 v49, v12

    move-object/from16 v35, v23

    const/4 v2, 0x1

    move-wide/from16 v11, v17

    const/16 v16, 0x0

    move-object/from16 v50, v13

    move-object/from16 v36, v25

    move-object/from16 v13, v16

    move-object/from16 v52, v14

    move-object/from16 v51, v19

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v25, 0xc30

    const v26, 0xd7fa

    move-object/from16 v2, v22

    move-object/from16 v22, v34

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p2

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const v2, 0x42b33341

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v11, v51

    if-nez v2, :cond_1e

    if-ne v3, v11, :cond_1f

    :cond_1e
    new-instance v3, LV1/c1;

    const/16 v2, 0xb

    invoke-direct {v3, v1, v2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    check-cast v3, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    invoke-static {}, Landroid/support/v4/media/session/b;->O()Li0/f;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v2, "Lyric screen"

    const/4 v4, 0x0

    const/4 v9, 0x6

    const/16 v10, 0x34

    move-object/from16 v8, p2

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v2, 0x6

    int-to-float v2, v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v2, v15, v0, v3}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v0

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_20

    const/16 v2, 0x96

    :goto_11
    int-to-float v2, v2

    goto :goto_12

    :cond_20
    const/16 v2, 0xaa

    goto :goto_11

    :goto_12
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    sget-object v2, LV/b;->d:LV/i;

    invoke-static {v2, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_21

    move-object/from16 v5, v52

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    :goto_13
    move-object/from16 v5, v32

    goto :goto_14

    :cond_21
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    goto :goto_13

    :goto_14
    invoke-static {v5, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v49

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_22

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_23

    :cond_22
    move-object/from16 v2, v33

    goto :goto_16

    :cond_23
    :goto_15
    move-object/from16 v2, v50

    goto :goto_17

    :goto_16
    invoke-static {v3, v15, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_15

    :goto_17
    invoke-static {v2, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface/range {v31 .. v31}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/X2;

    iget-wide v7, v0, LV1/X2;->a:D

    invoke-virtual/range {v35 .. v35}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v9

    const v0, 0x42b3733f

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_24

    if-ne v2, v11, :cond_25

    :cond_24
    new-instance v2, LV1/A;

    const/4 v0, 0x2

    invoke-direct {v2, v1, v0}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    move-object v10, v2

    check-cast v10, LD2/c;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const v0, 0x42b378e2

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_26

    if-ne v2, v11, :cond_27

    :cond_26
    new-instance v2, LV1/c1;

    const/16 v0, 0xc

    invoke-direct {v2, v1, v0}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    move-object v11, v2

    check-cast v11, LD2/a;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    sget v0, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shl-int/lit8 v0, v0, 0x3

    const/high16 v2, 0x30000000

    or-int/2addr v0, v2

    const/16 v16, 0x6

    const-string v12, "compact"

    sget-object v13, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v2, v36

    move-object/from16 v3, v28

    move/from16 v4, v29

    move-object/from16 v5, v30

    move-object/from16 v6, v27

    move v1, v14

    move-object/from16 v14, p2

    move v15, v0

    invoke-static/range {v2 .. v16}, La/a;->O(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;LJ/p;II)V

    move-object/from16 v0, p2

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_18
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_28

    new-instance v1, LV1/g;

    const/16 v2, 0x8

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v3, v4, v5, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_28
    return-void
.end method

.method public static final I(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 74

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move/from16 v12, p3

    const/16 v0, 0x30

    const/16 v8, 0x9

    const/4 v7, 0x0

    const/4 v6, 0x1

    const-string v1, "state"

    invoke-static {v1, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "vm"

    invoke-static {v1, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x499ba960    # 1275180.0f

    invoke-virtual {v13, v1}, LJ/p;->X(I)LJ/p;

    const/4 v5, 0x6

    and-int/lit8 v1, v12, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v12

    goto :goto_1

    :cond_1
    move v1, v12

    :goto_1
    and-int/lit8 v2, v12, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    move/from16 v41, v1

    and-int/lit8 v1, v41, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v15, v13

    goto/16 :goto_26

    :cond_5
    :goto_3
    iget-object v1, v15, LV1/j4;->e:Ljava/util/Map;

    iget-object v2, v15, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ar/music/app/data/Track;

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v13, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v13, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/b;

    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v13, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/res/Configuration;

    iget v4, v4, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v10, 0x3d4

    if-lt v4, v10, :cond_6

    move/from16 v42, v6

    goto :goto_4

    :cond_6
    move/from16 v42, v7

    :goto_4
    iget-object v4, v15, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getLyricStyle()Ljava/lang/String;

    move-result-object v43

    sget-object v4, Lv0/f0;->p:LJ/Y0;

    invoke-virtual {v13, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, Lv0/W;

    iget-object v4, v15, LV1/j4;->T:LV1/a2;

    const/4 v11, 0x0

    if-eqz v2, :cond_8

    iget-object v0, v4, LV1/a2;->c:Lcom/ar/music/app/data/LyricsDoc;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Lcom/ar/music/app/data/LyricsDoc;->getTrackId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v9, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_5

    :cond_7
    move-object v0, v11

    :goto_5
    move-object/from16 v44, v0

    goto :goto_6

    :cond_8
    move-object/from16 v44, v11

    :goto_6
    if-eqz v2, :cond_a

    iget-object v0, v4, LV1/a2;->a:Ljava/lang/String;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-boolean v0, v4, LV1/a2;->b:Z

    if-eqz v0, :cond_a

    :cond_9
    move/from16 v45, v6

    goto :goto_7

    :cond_a
    move/from16 v45, v7

    :goto_7
    if-eqz v2, :cond_b

    iget-object v0, v4, LV1/a2;->a:Ljava/lang/String;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, v4, LV1/a2;->d:Ljava/lang/String;

    move-object/from16 v46, v0

    goto :goto_8

    :cond_b
    move-object/from16 v46, v11

    :goto_8
    iget-object v0, v14, LV1/S2;->p:LT2/A;

    invoke-static {v0, v13}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    const v0, -0xd49274a

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v0, v9, :cond_c

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v4, LJ/W;->i:LJ/W;

    invoke-static {v0, v4}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {v13, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object v5, v0

    check-cast v5, LJ/c0;

    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    const v0, -0xd4920a4

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_d

    if-ne v4, v9, :cond_e

    :cond_d
    new-instance v4, LV1/B;

    invoke-direct {v4, v14, v5, v6}, LV1/B;-><init>(LV1/S2;LJ/c0;I)V

    invoke-virtual {v13, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v4, LD2/a;

    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    invoke-static {v7, v4, v13, v7, v6}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    const v0, -0xd4916d1

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    if-nez v2, :cond_12

    sget-object v0, Lq2/y;->a:Lq2/y;

    const v1, -0xd4910d8

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_f

    if-ne v2, v9, :cond_10

    :cond_f
    new-instance v2, LV1/N1;

    invoke-direct {v2, v14, v11}, LV1/N1;-><init>(LV1/S2;Lu2/d;)V

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v2, LD2/e;

    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    invoke-static {v2, v13, v0}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_11

    new-instance v1, LV1/g;

    invoke-direct {v1, v15, v14, v12, v8}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_11
    return-void

    :cond_12
    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v0

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v24

    invoke-static/range {v24 .. v24}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    if-eqz v44, :cond_13

    invoke-virtual/range {v44 .. v44}, Lcom/ar/music/app/data/LyricsDoc;->getAttributionName()Ljava/lang/String;

    move-result-object v24

    move-object/from16 v6, v24

    goto :goto_9

    :cond_13
    move-object v6, v11

    :goto_9
    if-eqz v44, :cond_14

    invoke-virtual/range {v44 .. v44}, Lcom/ar/music/app/data/LyricsDoc;->getAttributionUrl()Ljava/lang/String;

    move-result-object v25

    move-object/from16 v47, v25

    goto :goto_a

    :cond_14
    move-object/from16 v47, v11

    :goto_a
    const-string v25, "Lyric library"

    if-nez v44, :cond_16

    :cond_15
    move-object/from16 v48, v25

    goto :goto_d

    :cond_16
    invoke-virtual/range {v44 .. v44}, Lcom/ar/music/app/data/LyricsDoc;->getSource()Ljava/lang/String;

    move-result-object v8

    const-string v7, "lrclib"

    invoke-static {v8, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_19

    if-eqz v6, :cond_18

    invoke-static {v6}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_17

    goto :goto_c

    :cond_17
    const-string v7, "Lyrics via "

    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    :goto_b
    move-object/from16 v48, v6

    goto :goto_d

    :cond_18
    :goto_c
    const-string v6, "Lyrics via LRCLIB"

    goto :goto_b

    :cond_19
    invoke-virtual/range {v44 .. v44}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v6

    const-string v7, "plain"

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_15

    const-string v6, "Plain lyrics"

    goto :goto_b

    :goto_d
    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    const v7, -0xd48c9d2

    invoke-virtual {v13, v7}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v13, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_1a

    if-ne v8, v9, :cond_1b

    :cond_1a
    new-instance v8, LV1/O1;

    invoke-direct {v8, v14, v2, v11}, LV1/O1;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Lu2/d;)V

    invoke-virtual {v13, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v8, LD2/e;

    const/4 v7, 0x0

    invoke-virtual {v13, v7}, LJ/p;->q(Z)V

    invoke-static {v8, v13, v6}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, LV/n;->a:LV/n;

    iget-wide v6, v1, LW1/a;->m:J

    new-instance v8, Lc0/u;

    invoke-direct {v8, v6, v7}, Lc0/u;-><init>(J)V

    new-instance v6, Lc0/u;

    move-object v7, v2

    move-object/from16 v25, v3

    iget-wide v2, v1, LW1/a;->n:J

    invoke-direct {v6, v2, v3}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v6}, [Lc0/u;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const/16 v3, 0xe

    const/4 v6, 0x0

    invoke-static {v2, v6, v3}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v2

    sget-object v8, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v8, v2}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->d:LV/i;

    const/4 v6, 0x0

    invoke-static {v3, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v6, v13, LJ/p;->P:I

    move-object/from16 v28, v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v13, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v29, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v29, v4

    iget-boolean v4, v13, LJ/p;->O:Z

    if-eqz v4, :cond_1c

    invoke-virtual {v13, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_1c
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_e
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v13, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v13, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    move-object/from16 v30, v5

    iget-boolean v5, v13, LJ/p;->O:Z

    if-nez v5, :cond_1d

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v31, v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1e

    goto :goto_f

    :cond_1d
    move-object/from16 v31, v7

    :goto_f
    invoke-static {v6, v13, v6, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1e
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x35df8138

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_20

    if-ne v5, v9, :cond_1f

    goto :goto_10

    :cond_1f
    const/4 v2, 0x0

    goto :goto_11

    :cond_20
    :goto_10
    new-instance v5, LV1/I1;

    const/4 v2, 0x0

    invoke-direct {v5, v0, v2}, LV1/I1;-><init>(Lcom/ar/music/app/data/Palette;I)V

    invoke-virtual {v13, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_11
    check-cast v5, LD2/c;

    invoke-virtual {v13, v2}, LJ/p;->q(Z)V

    const/4 v0, 0x6

    invoke-static {v8, v5, v13, v0}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    sget-object v0, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static/range {p2 .. p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object v0

    sget-object v2, Lt/o0;->a:Lt0/g;

    new-instance v2, LC/f0;

    iget-object v0, v0, Lt/m0;->g:Lt/a;

    const/4 v6, 0x3

    invoke-direct {v2, v6, v0}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-static {v8, v2}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    const/16 v5, 0xc

    if-eqz v42, :cond_21

    const/16 v2, 0x1a

    int-to-float v2, v2

    :goto_12
    const/4 v5, 0x6

    goto :goto_13

    :cond_21
    int-to-float v2, v5

    goto :goto_12

    :goto_13
    int-to-float v6, v5

    invoke-static {v0, v2, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v6, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    move-object/from16 v33, v8

    const/4 v5, 0x0

    invoke-static {v6, v2, v13, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v5, v13, LJ/p;->P:I

    move-object/from16 v34, v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v2

    invoke-static {v13, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v35, v6

    iget-boolean v6, v13, LJ/p;->O:Z

    if-eqz v6, :cond_22

    invoke-virtual {v13, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_14

    :cond_22
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_14
    invoke-static {v4, v13, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v13, LJ/p;->O:Z

    if-nez v2, :cond_23

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_24

    :cond_23
    invoke-static {v5, v13, v5, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_24
    invoke-static {v7, v13, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v11, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    sget-object v2, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v2, v13, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v5, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v13, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v8, v13, LJ/p;->O:Z

    if-eqz v8, :cond_25

    invoke-virtual {v13, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_15

    :cond_25
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_15
    invoke-static {v4, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v13, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v13, LJ/p;->O:Z

    if-nez v2, :cond_26

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_27

    :cond_26
    invoke-static {v5, v13, v5, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_27
    invoke-static {v7, v13, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lp3/l;->F()Li0/f;

    move-result-object v0

    const/16 v2, 0x2a

    int-to-float v6, v2

    const/16 v2, 0x18

    int-to-float v8, v2

    const v2, 0x42731e45

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_28

    if-ne v5, v9, :cond_29

    :cond_28
    new-instance v5, LV1/c1;

    const/16 v2, 0xd

    invoke-direct {v5, v14, v2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v13, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_29
    move-object v2, v5

    check-cast v2, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const/16 v27, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-string v38, "Close lyrics"

    const/16 v39, 0x0

    const/16 v40, 0x0

    const v49, 0xd80c00

    const/16 v50, 0x334

    move-object/from16 v52, v1

    move-object/from16 v51, v28

    move-object v1, v2

    move-object/from16 v53, v31

    move-object/from16 v54, v34

    move-object/from16 v2, v37

    move-object/from16 v56, v3

    move-object/from16 v55, v25

    move-object/from16 v3, v38

    move-object/from16 v58, v4

    move-object/from16 v57, v29

    move/from16 v4, v39

    move/from16 v16, v5

    move-object/from16 v59, v30

    move/from16 v5, v40

    move-object/from16 v60, v35

    const/4 v14, 0x1

    const/16 v17, 0x3

    move-object v14, v7

    move v7, v8

    move-object/from16 v61, v33

    const/high16 v62, 0x3f800000    # 1.0f

    const/16 v63, 0x9

    move-object/from16 v8, v27

    move-object/from16 v64, v9

    move/from16 v65, v17

    move/from16 v9, v36

    move-object/from16 v66, v10

    move-object/from16 v10, p2

    move-object/from16 v67, v11

    move/from16 v11, v49

    move-object v15, v12

    move/from16 v12, v50

    invoke-static/range {v0 .. v12}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/16 v0, 0xc

    int-to-float v0, v0

    move-object/from16 v12, v67

    invoke-static {v12, v0}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v13, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v62 .. v62}, Lt/f0;->c(F)LV/q;

    move-result-object v0

    move-object/from16 v10, v54

    move-object/from16 v11, v60

    const/4 v9, 0x0

    invoke-static {v11, v10, v13, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v13, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v4, v13, LJ/p;->O:Z

    if-eqz v4, :cond_2a

    invoke-virtual {v13, v15}, LJ/p;->m(LD2/a;)V

    :goto_16
    move-object/from16 v8, v58

    goto :goto_17

    :cond_2a
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    goto :goto_16

    :goto_17
    invoke-static {v8, v13, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v7, v56

    invoke-static {v7, v13, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v13, LJ/p;->O:Z

    if-nez v1, :cond_2b

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2c

    :cond_2b
    move-object/from16 v6, v52

    goto :goto_18

    :cond_2c
    move-object/from16 v6, v52

    goto :goto_19

    :goto_18
    invoke-static {v2, v13, v2, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :goto_19
    invoke-static {v14, v13, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v0, "Lyrics"

    const/4 v4, 0x6

    const/4 v5, 0x6

    move-object/from16 v3, p2

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x2

    int-to-float v0, v0

    invoke-static {v12, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v13, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v53 .. v53}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v0, v57

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v5, v55

    iget-object v0, v5, LW1/b;->k:LD0/J;

    sget-object v22, LI0/y;->i:LI0/y;

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v18, 0x0

    const-wide/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const v31, 0xfffffb

    move-object/from16 v17, v0

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v36

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v17, 0x0

    move-object/from16 v4, v51

    iget-wide v0, v4, LW1/a;->c:J

    move-wide/from16 v18, v0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x2

    const/16 v32, 0x0

    const/16 v33, 0x1

    const/16 v34, 0x0

    const/16 v39, 0xc30

    const v40, 0xd7fa

    move-object/from16 v37, p2

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const/16 v0, 0x8

    int-to-float v1, v0

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v13, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v43 .. v43}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Style \u00b7 "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const v2, 0x42737f4d

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v3, v64

    if-ne v2, v3, :cond_2d

    new-instance v2, LV1/m;

    move-object/from16 v67, v12

    move-object/from16 v12, v59

    invoke-direct {v2, v12, v0}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_1a

    :cond_2d
    move-object/from16 v67, v12

    move-object/from16 v12, v59

    :goto_1a
    check-cast v2, LD2/a;

    invoke-virtual {v13, v9}, LJ/p;->q(Z)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v16

    invoke-static {v12}, La/a;->J(LJ/c0;)Z

    move-result v17

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const v24, 0x30000030

    const/16 v25, 0x1b4

    move-object v0, v1

    move-object v1, v2

    move-object/from16 v2, v20

    move-object/from16 v68, v3

    move-object/from16 v3, v16

    move-object/from16 v16, v4

    move-object/from16 v4, v21

    move-object/from16 v20, v5

    move/from16 v5, v22

    move-object/from16 v69, v6

    move/from16 v6, v17

    move-object/from16 v70, v7

    move/from16 v7, v23

    move-object/from16 v71, v8

    move/from16 v8, v18

    move/from16 v9, v19

    move-object/from16 v72, v10

    move-object/from16 v10, p2

    move-object/from16 v73, v11

    move/from16 v11, v24

    move-object/from16 v17, v12

    move-object/from16 v18, v14

    move-object/from16 v14, v67

    move/from16 v12, v25

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const v0, -0x5428471b

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-interface/range {v17 .. v17}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2e

    const/16 v12, 0xa

    int-to-float v0, v12

    move/from16 v9, v62

    invoke-static {v14, v0, v13, v14, v9}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v0

    const/16 v1, 0x2f8

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v0

    new-instance v1, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object v6

    const/16 v0, 0x1c

    int-to-float v7, v0

    const/16 v0, 0x10

    int-to-float v0, v0

    new-instance v8, Lt/Z;

    invoke-direct {v8, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/16 v10, 0x12

    int-to-float v11, v10

    new-instance v5, LV1/O0;

    move-object v0, v5

    move-object/from16 v1, v16

    move-object/from16 v2, v20

    move-object/from16 v3, v17

    move-object/from16 v4, v43

    move-object v9, v5

    move-object/from16 v5, p1

    invoke-direct/range {v0 .. v5}, LV1/O0;-><init>(LW1/a;LW1/b;LJ/c0;Ljava/lang/String;LV1/S2;)V

    const v0, -0x616f78c8

    invoke-static {v0, v9, v13}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v9, 0x10

    const/4 v4, 0x0

    const v16, 0x30db0

    move-object v0, v6

    move v1, v7

    move-object v2, v8

    move v3, v11

    move-object/from16 v6, p2

    move/from16 v7, v16

    move v8, v9

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_1b
    const/4 v11, 0x0

    goto :goto_1c

    :cond_2e
    const/16 v10, 0x12

    const/16 v12, 0xa

    goto :goto_1b

    :goto_1c
    invoke-virtual {v13, v11}, LJ/p;->q(Z)V

    int-to-float v8, v12

    invoke-static {v14, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v13, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v9, 0xe000000

    const/high16 v16, 0x1c00000

    const v0, 0xe000

    const/high16 v1, 0x30000

    if-eqz v42, :cond_37

    const v2, -0x30c568c4

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    int-to-float v2, v10

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    sget-object v3, LV/b;->m:LV/h;

    const/4 v4, 0x6

    invoke-static {v2, v3, v13, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v4

    move-object/from16 v5, v61

    invoke-static {v13, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v6, v13, LJ/p;->O:Z

    if-eqz v6, :cond_2f

    invoke-virtual {v13, v15}, LJ/p;->m(LD2/a;)V

    :goto_1d
    move-object/from16 v6, v71

    goto :goto_1e

    :cond_2f
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    goto :goto_1d

    :goto_1e
    invoke-static {v6, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v70

    invoke-static {v2, v13, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v13, LJ/p;->O:Z

    if-nez v4, :cond_30

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_31

    :cond_30
    move-object/from16 v4, v69

    goto :goto_1f

    :cond_31
    move-object/from16 v3, v18

    move-object/from16 v4, v69

    goto :goto_20

    :goto_1f
    invoke-static {v3, v13, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v3, v18

    :goto_20
    invoke-static {v3, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x14a

    int-to-float v5, v5

    invoke-static {v14, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v5, v7}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v5

    move-object/from16 v10, v72

    move-object/from16 v7, v73

    invoke-static {v7, v10, v13, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v7

    iget v8, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v13, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v14, v13, LJ/p;->O:Z

    if-eqz v14, :cond_32

    invoke-virtual {v13, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_21

    :cond_32
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_21
    invoke-static {v6, v13, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v13, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v13, LJ/p;->O:Z

    if-nez v2, :cond_33

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_34

    :cond_33
    invoke-static {v8, v13, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_34
    invoke-static {v3, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget v2, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shl-int/lit8 v8, v2, 0x3

    or-int/2addr v1, v8

    shl-int/lit8 v2, v41, 0x9

    and-int/lit16 v3, v2, 0x1c00

    or-int/2addr v1, v3

    and-int/2addr v0, v2

    or-int v7, v1, v0

    const/4 v5, 0x0

    move-object/from16 v0, v53

    move-object/from16 v1, v44

    move-object/from16 v2, v43

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v6, p2

    invoke-static/range {v0 .. v7}, La/a;->K(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZLJ/p;I)V

    const/4 v14, 0x1

    invoke-virtual {v13, v14}, LJ/p;->q(Z)V

    invoke-interface/range {v17 .. v17}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v15

    const v0, 0x4274b56f

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    move-object/from16 v0, v66

    invoke-virtual {v13, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_35

    move-object/from16 v1, v68

    if-ne v2, v1, :cond_36

    :cond_35
    new-instance v2, LV1/J1;

    invoke-direct {v2, v0, v11}, LV1/J1;-><init>(Lv0/W;I)V

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_36
    move-object/from16 v17, v2

    check-cast v17, LD2/c;

    invoke-virtual {v13, v11}, LJ/p;->q(Z)V

    shl-int/lit8 v0, v41, 0x15

    and-int v1, v0, v16

    or-int/2addr v1, v8

    and-int/2addr v0, v9

    or-int v16, v1, v0

    const/16 v18, 0x0

    move-object/from16 v0, v53

    move-object/from16 v1, v44

    move/from16 v2, v45

    move-object/from16 v3, v46

    move-object/from16 v4, v43

    move-object/from16 v5, v48

    move-object/from16 v6, v47

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move v9, v10

    move-object v10, v15

    move v15, v11

    move-object/from16 v11, v17

    move-object/from16 v12, p2

    move-object v15, v13

    move/from16 v13, v16

    move/from16 v14, v18

    invoke-static/range {v0 .. v14}, La/a;->M(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;LJ/p;II)V

    const/4 v13, 0x1

    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    move v0, v13

    goto/16 :goto_25

    :cond_37
    move-object v9, v15

    move-object/from16 v3, v18

    move-object/from16 v5, v61

    move-object/from16 v12, v68

    move-object/from16 v4, v69

    move-object/from16 v2, v70

    move-object/from16 v6, v71

    move-object/from16 v10, v72

    move-object/from16 v7, v73

    move-object v15, v13

    move v13, v11

    move-object/from16 v11, v66

    const v0, -0x30bcd3a4

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-static {v7, v10, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    iget v7, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_38

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_22

    :cond_38
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_22
    invoke-static {v6, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_39

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3a

    :cond_39
    invoke-static {v7, v15, v7, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3a
    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget v0, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shl-int/lit8 v9, v0, 0x3

    or-int v0, v9, v1

    shl-int/lit8 v1, v41, 0x9

    and-int/lit16 v2, v1, 0x1c00

    or-int/2addr v0, v2

    const v2, 0xe000

    and-int/2addr v1, v2

    or-int v7, v0, v1

    const/4 v5, 0x1

    move-object/from16 v0, v53

    move-object/from16 v1, v44

    move-object/from16 v2, v43

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v6, p2

    invoke-static/range {v0 .. v7}, La/a;->K(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZLJ/p;I)V

    invoke-static {v14, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v15, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {v17 .. v17}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v0}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v13

    const v0, 0x4274f0af

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_3c

    if-ne v1, v12, :cond_3b

    goto :goto_23

    :cond_3b
    const/4 v14, 0x1

    goto :goto_24

    :cond_3c
    :goto_23
    new-instance v1, LV1/J1;

    const/4 v14, 0x1

    invoke-direct {v1, v11, v14}, LV1/J1;-><init>(Lv0/W;I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_24
    move-object v11, v1

    check-cast v11, LD2/c;

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    shl-int/lit8 v0, v41, 0x15

    and-int v1, v0, v16

    or-int/2addr v1, v9

    const/high16 v2, 0xe000000

    and-int/2addr v0, v2

    or-int v16, v1, v0

    const/16 v17, 0x0

    move-object/from16 v0, v53

    move-object/from16 v1, v44

    move/from16 v2, v45

    move-object/from16 v3, v46

    move-object/from16 v4, v43

    move-object/from16 v5, v48

    move-object/from16 v6, v47

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move v9, v10

    move-object v10, v13

    move v13, v12

    move-object/from16 v12, p2

    move/from16 v13, v16

    move/from16 v14, v17

    invoke-static/range {v0 .. v14}, La/a;->M(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;LJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    :goto_25
    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    :goto_26
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_3d

    new-instance v1, LV1/g;

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move/from16 v4, p3

    const/16 v5, 0xa

    invoke-direct {v1, v2, v3, v4, v5}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_3d
    return-void
.end method

.method public static final J(LJ/c0;)Z
    .locals 0

    invoke-interface {p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public static final K(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZLJ/p;I)V
    .locals 21

    move-object/from16 v11, p1

    move-object/from16 v12, p3

    move/from16 v13, p5

    move-object/from16 v14, p6

    move/from16 v15, p7

    const v0, -0x4850017d

    invoke-virtual {v14, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v15, 0x6

    move-object/from16 v10, p0

    if-nez v0, :cond_1

    invoke-virtual {v14, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v15

    goto :goto_1

    :cond_1
    move v0, v15

    :goto_1
    and-int/lit8 v1, v15, 0x30

    if-nez v1, :cond_4

    and-int/lit8 v1, v15, 0x40

    if-nez v1, :cond_2

    invoke-virtual {v14, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_2

    :cond_2
    invoke-virtual {v14, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_2
    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit16 v1, v15, 0x180

    move-object/from16 v9, p2

    if-nez v1, :cond_6

    invoke-virtual {v14, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr v0, v1

    :cond_6
    and-int/lit16 v1, v15, 0xc00

    if-nez v1, :cond_8

    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    const/16 v1, 0x800

    goto :goto_5

    :cond_7
    const/16 v1, 0x400

    :goto_5
    or-int/2addr v0, v1

    :cond_8
    and-int/lit16 v1, v15, 0x6000

    move-object/from16 v8, p4

    if-nez v1, :cond_a

    invoke-virtual {v14, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    const/16 v1, 0x4000

    goto :goto_6

    :cond_9
    const/16 v1, 0x2000

    :goto_6
    or-int/2addr v0, v1

    :cond_a
    const/high16 v1, 0x30000

    and-int/2addr v1, v15

    if-nez v1, :cond_c

    invoke-virtual {v14, v13}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_b

    const/high16 v1, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v1, 0x10000

    :goto_7
    or-int/2addr v0, v1

    :cond_c
    const v1, 0x12493

    and-int/2addr v0, v1

    const v1, 0x12492

    if-ne v0, v1, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_e
    :goto_8
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_f

    const-string v0, "Single"

    :cond_f
    move-object v6, v0

    iget-object v2, v12, LV1/j4;->P:Ljava/lang/String;

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v17

    if-eqz v13, :cond_10

    const/16 v0, 0x1a

    :goto_9
    int-to-float v0, v0

    move/from16 v18, v0

    goto :goto_a

    :cond_10
    const/16 v0, 0x22

    goto :goto_9

    :goto_a
    if-eqz v13, :cond_11

    const/16 v0, 0xd

    :goto_b
    int-to-float v0, v0

    goto :goto_c

    :cond_11
    const/16 v0, 0x14

    goto :goto_b

    :goto_c
    new-instance v5, Lt/Z;

    invoke-direct {v5, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/16 v0, 0xc

    int-to-float v4, v0

    new-instance v3, LV1/R1;

    move-object v0, v3

    move/from16 v1, p5

    move-object v11, v3

    move-object/from16 v3, p3

    move/from16 v19, v4

    move-object/from16 v4, p4

    move-object/from16 v20, v5

    move-object/from16 v5, p0

    move-object/from16 v8, v16

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    invoke-direct/range {v0 .. v10}, LV1/R1;-><init>(ZLjava/lang/String;LV1/j4;LV1/S2;Lcom/ar/music/app/data/Track;Ljava/lang/String;LW1/b;LW1/a;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;)V

    const v0, 0x5bf2f514

    invoke-static {v0, v11, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30c06

    move-object/from16 v0, v17

    move/from16 v1, v18

    move-object/from16 v2, v20

    move/from16 v3, v19

    move-object/from16 v6, p6

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_12

    new-instance v9, LV1/L1;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/L1;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;LV1/j4;LV1/S2;ZI)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method

.method public static final L(ZLV/q;LJ/p;I)V
    .locals 28

    move/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const/4 v13, 0x1

    const v2, -0xcb4cb8e

    invoke-virtual {v15, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v14, 0x6

    const/4 v3, 0x2

    const/4 v9, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v15, v0}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v9

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int/2addr v2, v14

    goto :goto_1

    :cond_1
    move v2, v14

    :goto_1
    and-int/lit8 v4, v14, 0x30

    const/16 v10, 0x10

    if-nez v4, :cond_3

    invoke-virtual {v15, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    move v4, v10

    :goto_2
    or-int/2addr v2, v4

    :cond_3
    and-int/lit8 v2, v2, 0x13

    const/16 v11, 0x12

    if-ne v2, v11, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v3, v13

    move-object v2, v15

    goto/16 :goto_b

    :cond_5
    :goto_3
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, LW1/a;

    const-string v2, "lyricsSkeleton"

    invoke-static {v2, v15}, Lo/e;->k(Ljava/lang/String;LJ/p;)Lo/H;

    move-result-object v2

    sget-object v4, Lo/y;->a:Lo/u;

    const/16 v5, 0x352

    const/4 v8, 0x0

    invoke-static {v5, v8, v4, v3}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v4

    invoke-static {v4, v3}, Lo/e;->j(Lo/m0;I)Lo/D;

    move-result-object v5

    const v4, 0x3f666666    # 0.9f

    const-string v6, "pulse"

    const v3, 0x3eb33333    # 0.35f

    const/16 v16, 0x71b8

    move-object/from16 v7, p2

    move v14, v8

    move/from16 v8, v16

    invoke-static/range {v2 .. v8}, Lo/e;->d(Lo/H;FFLo/D;Ljava/lang/String;LJ/p;I)Lo/E;

    move-result-object v2

    const v3, 0x3f1eb852    # 0.62f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v16

    const v3, 0x3f570a3d    # 0.84f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v17

    const v3, 0x3ef5c28f    # 0.48f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v18

    const v3, 0x3f3d70a4    # 0.74f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v19

    const v3, 0x3f0f5c29    # 0.56f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v20

    const v3, 0x3f4ccccd    # 0.8f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v21

    const v3, 0x3ed70a3d    # 0.42f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v22

    filled-new-array/range {v16 .. v22}, [Ljava/lang/Float;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    sget-object v4, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v1, v4}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    const/16 v5, 0xa

    if-eqz v0, :cond_6

    int-to-float v6, v5

    goto :goto_4

    :cond_6
    const/16 v6, 0x16

    int-to-float v6, v6

    :goto_4
    if-eqz v0, :cond_7

    int-to-float v7, v5

    goto :goto_5

    :cond_7
    const/16 v7, 0x1a

    int-to-float v7, v7

    :goto_5
    invoke-static {v4, v6, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    sget-object v6, Lt/i;->a:Lt/g0;

    if-eqz v0, :cond_8

    int-to-float v5, v5

    goto :goto_6

    :cond_8
    int-to-float v5, v10

    :goto_6
    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    sget-object v6, LV/b;->p:LV/g;

    invoke-static {v5, v6, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v10, v15, LJ/p;->O:Z

    if-eqz v10, :cond_9

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_9
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_7
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v15, LJ/p;->O:Z

    if-nez v7, :cond_a

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_b

    :cond_a
    invoke-static {v6, v15, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, -0x6fffb448

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    if-eqz v0, :cond_c

    invoke-static {v3, v9}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v3

    :cond_c
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    sget-object v5, LV/n;->a:LV/n;

    if-eqz v4, :cond_e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    if-eqz v0, :cond_d

    const/16 v5, 0xc

    int-to-float v5, v5

    goto :goto_9

    :cond_d
    int-to-float v5, v11

    :goto_9
    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    sget-object v5, Lx/e;->a:Lx/d;

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    iget-wide v5, v12, LW1/a;->d:J

    iget-object v7, v2, Lo/E;->f:LJ/j0;

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v8, 0x3e6147ae    # 0.22f

    mul-float/2addr v7, v8

    const v8, 0x3df5c28f    # 0.12f

    add-float/2addr v7, v8

    invoke-static {v7, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    sget-object v7, Lc0/p;->a:LI0/E;

    invoke-static {v4, v5, v6, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v4

    invoke-static {v4, v15, v14}, Lt/n;->a(LV/q;LJ/p;I)V

    goto :goto_8

    :cond_e
    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const v2, -0x6fff8f27

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    if-nez v0, :cond_f

    int-to-float v2, v9

    invoke-static {v5, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    iget-object v4, v2, LW1/b;->k:LD0/J;

    iget-wide v11, v12, LW1/a;->d:J

    const/16 v21, 0x0

    const/16 v24, 0x6

    const-string v2, "Finding lyrics on LRCLIB\u2026"

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v22, v11

    move-wide/from16 v11, v16

    const/4 v5, 0x0

    move-object v13, v5

    move-object v14, v5

    move-object v5, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v27, v4

    move-wide/from16 v4, v22

    move-object/from16 v22, v27

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p2

    const/4 v3, 0x0

    goto :goto_a

    :cond_f
    move-object/from16 v2, p2

    move v3, v14

    :goto_a
    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_10

    new-instance v4, LV1/u;

    move/from16 v5, p3

    invoke-direct {v4, v0, v1, v5, v3}, LV1/u;-><init>(ZLjava/lang/Object;II)V

    iput-object v4, v2, LJ/s0;->d:LD2/e;

    :cond_10
    return-void
.end method

.method public static final M(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;LJ/p;II)V
    .locals 23

    move-object/from16 v14, p1

    move-object/from16 v15, p8

    move-object/from16 v13, p12

    move/from16 v12, p13

    const v0, 0x16e957a3

    invoke-virtual {v13, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    const/4 v1, 0x2

    const/4 v2, 0x4

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v13, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, v12

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    and-int/lit8 v3, v12, 0x30

    const/16 v4, 0x10

    const/16 v5, 0x20

    if-nez v3, :cond_4

    and-int/lit8 v3, v12, 0x40

    if-nez v3, :cond_2

    invoke-virtual {v13, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_2

    :cond_2
    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    :goto_2
    if-eqz v3, :cond_3

    move v3, v5

    goto :goto_3

    :cond_3
    move v3, v4

    :goto_3
    or-int/2addr v0, v3

    :cond_4
    and-int/lit16 v3, v12, 0x180

    move/from16 v10, p2

    if-nez v3, :cond_6

    invoke-virtual {v13, v10}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x100

    goto :goto_4

    :cond_5
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v0, v3

    :cond_6
    and-int/lit16 v3, v12, 0xc00

    move-object/from16 v9, p3

    if-nez v3, :cond_8

    invoke-virtual {v13, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x800

    goto :goto_5

    :cond_7
    const/16 v3, 0x400

    :goto_5
    or-int/2addr v0, v3

    :cond_8
    and-int/lit16 v3, v12, 0x6000

    move-object/from16 v8, p4

    if-nez v3, :cond_a

    invoke-virtual {v13, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    const/16 v3, 0x4000

    goto :goto_6

    :cond_9
    const/16 v3, 0x2000

    :goto_6
    or-int/2addr v0, v3

    :cond_a
    const/high16 v3, 0x30000

    and-int/2addr v3, v12

    move-object/from16 v7, p5

    if-nez v3, :cond_c

    invoke-virtual {v13, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    const/high16 v3, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v3, 0x10000

    :goto_7
    or-int/2addr v0, v3

    :cond_c
    const/high16 v3, 0x180000

    and-int/2addr v3, v12

    move-object/from16 v6, p6

    if-nez v3, :cond_e

    invoke-virtual {v13, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    const/high16 v3, 0x100000

    goto :goto_8

    :cond_d
    const/high16 v3, 0x80000

    :goto_8
    or-int/2addr v0, v3

    :cond_e
    const/high16 v3, 0xc00000

    and-int/2addr v3, v12

    if-nez v3, :cond_10

    move-object/from16 v3, p7

    invoke-virtual {v13, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x800000

    goto :goto_9

    :cond_f
    const/high16 v16, 0x400000

    :goto_9
    or-int v0, v0, v16

    goto :goto_a

    :cond_10
    move-object/from16 v3, p7

    :goto_a
    const/high16 v16, 0x6000000

    and-int v16, v12, v16

    if-nez v16, :cond_12

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x4000000

    goto :goto_b

    :cond_11
    const/high16 v16, 0x2000000

    :goto_b
    or-int v0, v0, v16

    :cond_12
    and-int/lit8 v16, p14, 0x6

    move-object/from16 v14, p10

    if-nez v16, :cond_14

    invoke-virtual {v13, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_13

    move v1, v2

    :cond_13
    or-int v1, p14, v1

    goto :goto_c

    :cond_14
    move/from16 v1, p14

    :goto_c
    and-int/lit8 v2, p14, 0x30

    if-nez v2, :cond_16

    move-object/from16 v2, p11

    invoke-virtual {v13, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_15

    move v4, v5

    :cond_15
    or-int/2addr v1, v4

    :goto_d
    move/from16 v16, v1

    goto :goto_e

    :cond_16
    move-object/from16 v2, p11

    goto :goto_d

    :goto_e
    const v1, 0x2492493

    and-int/2addr v0, v1

    const v1, 0x2492492

    if-ne v0, v1, :cond_18

    and-int/lit8 v0, v16, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_18

    invoke-virtual/range {p12 .. p12}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_f

    :cond_17
    invoke-virtual/range {p12 .. p12}, LJ/p;->Q()V

    move-object v14, v13

    goto/16 :goto_10

    :cond_18
    :goto_f
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v13, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v13, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LW1/b;

    iget-object v0, v15, LV1/S2;->p:LT2/A;

    invoke-static {v0, v13}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v17

    const/16 v0, 0x22

    int-to-float v1, v0

    const/4 v0, 0x0

    int-to-float v0, v0

    new-instance v14, Lt/Z;

    invoke-direct {v14, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/16 v0, 0xe

    int-to-float v15, v0

    move/from16 v18, v15

    new-instance v15, LV1/T1;

    move/from16 v19, v0

    move-object v0, v15

    move/from16 v20, v1

    move-object/from16 v1, p6

    move-object/from16 v2, p11

    move-object v3, v5

    move-object/from16 v5, p5

    move-object/from16 v6, p4

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move/from16 v9, p2

    move-object/from16 v10, p3

    move-object/from16 v11, p7

    move-object/from16 v12, p8

    move-object/from16 v21, v14

    move-object v14, v13

    move-object/from16 v13, v17

    invoke-direct/range {v0 .. v13}, LV1/T1;-><init>(Ljava/lang/String;LD2/c;LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;LV1/j4;LV1/S2;LJ/c0;)V

    const v0, 0x570ea7f4

    invoke-static {v0, v15, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const v0, 0x30db0

    and-int/lit8 v1, v16, 0xe

    or-int v7, v1, v0

    const/16 v8, 0x10

    const/4 v4, 0x0

    move-object/from16 v0, p10

    move/from16 v1, v20

    move-object/from16 v2, v21

    move/from16 v3, v18

    move-object/from16 v6, p12

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_10
    invoke-virtual/range {p12 .. p12}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_19

    new-instance v14, LV1/K1;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p13

    move-object/from16 v22, v14

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, LV1/K1;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;II)V

    move-object/from16 v0, v22

    iput-object v0, v15, LJ/s0;->d:LD2/e;

    :cond_19
    return-void
.end method

.method public static final N(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;LJ/p;I)V
    .locals 54

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v8, p7

    move/from16 v7, p8

    const/16 v15, 0x30

    const/4 v14, 0x6

    const v0, 0x390098f0

    invoke-virtual {v8, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v7, 0x6

    move-object/from16 v5, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v7

    goto :goto_1

    :cond_1
    move v0, v7

    :goto_1
    and-int/lit8 v1, v7, 0x30

    move-object/from16 v3, p1

    if-nez v1, :cond_3

    invoke-virtual {v8, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v7, 0x180

    move-object/from16 v4, p2

    if-nez v1, :cond_5

    invoke-virtual {v8, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v7, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {v8, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v7, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {v8, v10}, LJ/p;->i(Ljava/lang/Object;)Z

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

    and-int/2addr v1, v7

    if-nez v1, :cond_b

    invoke-virtual {v8, v11}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_a

    const/high16 v1, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v1, 0x10000

    :goto_6
    or-int/2addr v0, v1

    :cond_b
    const/high16 v1, 0x180000

    and-int/2addr v1, v7

    if-nez v1, :cond_d

    invoke-virtual {v8, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    const/high16 v1, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v1, 0x80000

    :goto_7
    or-int/2addr v0, v1

    :cond_d
    move/from16 v38, v0

    const v0, 0x92493

    and-int v0, v38, v0

    const v1, 0x92492

    if-ne v0, v1, :cond_f

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-object v14, v8

    goto/16 :goto_1d

    :cond_f
    :goto_8
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v8, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v8, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/b;

    sget-object v6, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v12, v6}, LV/q;->c(LV/q;)LV/q;

    move-result-object v6

    sget-object v13, LV/b;->h:LV/i;

    const/4 v15, 0x0

    invoke-static {v13, v15}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v15, v8, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v8, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v21, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v21, v0

    sget-object v0, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v3, v8, LJ/p;->O:Z

    if-eqz v3, :cond_10

    invoke-virtual {v8, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_10
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_9
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v8, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v14, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v8, LJ/p;->O:Z

    if-nez v4, :cond_11

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_12

    :cond_11
    invoke-static {v15, v8, v15, v14}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_12
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v8, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, LV/n;->a:LV/n;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v15, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    if-eqz v11, :cond_13

    const/16 v6, 0x8

    int-to-float v6, v6

    goto :goto_a

    :cond_13
    const/16 v6, 0x18

    int-to-float v7, v6

    move v6, v7

    :goto_a
    if-eqz v11, :cond_14

    const/4 v7, 0x6

    :goto_b
    int-to-float v12, v7

    goto :goto_c

    :cond_14
    const/16 v7, 0x10

    goto :goto_b

    :goto_c
    invoke-static {v5, v6, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    sget-object v6, LV/b;->q:LV/g;

    sget-object v7, Lt/i;->c:Lt/c;

    const/16 v12, 0x30

    invoke-static {v7, v6, v8, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v8, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v8, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v10, v8, LJ/p;->O:Z

    if-eqz v10, :cond_15

    invoke-virtual {v8, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_15
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_d
    invoke-static {v3, v8, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v8, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v8, LJ/p;->O:Z

    if-nez v6, :cond_16

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_17

    :cond_16
    invoke-static {v7, v8, v7, v14}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    invoke-static {v4, v8, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v11, :cond_18

    const/16 v5, 0x22

    :goto_e
    int-to-float v5, v5

    goto :goto_f

    :cond_18
    const/16 v5, 0x34

    goto :goto_e

    :goto_f
    invoke-static {v15, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v6, Lx/e;->a:Lx/d;

    invoke-static {v5, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    iget-wide v6, v1, LW1/a;->j:J

    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v5, v6, v7, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v7, 0x0

    invoke-static {v13, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v10, v8, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v8, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v13, v8, LJ/p;->O:Z

    if-eqz v13, :cond_19

    invoke-virtual {v8, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_19
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_10
    invoke-static {v3, v8, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v8, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v8, LJ/p;->O:Z

    if-nez v0, :cond_1a

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    :cond_1a
    invoke-static {v10, v8, v10, v14}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    invoke-static {v4, v8, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v11, :cond_1c

    const/16 v0, 0x11

    :goto_11
    int-to-float v0, v0

    goto :goto_12

    :cond_1c
    const/16 v0, 0x18

    goto :goto_11

    :goto_12
    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    and-int/lit8 v0, v38, 0xe

    const/16 v10, 0x30

    or-int/lit8 v6, v0, 0x30

    const/4 v3, 0x0

    iget-wide v4, v1, LW1/a;->h:J

    move-object/from16 v12, v21

    move-object/from16 v0, p0

    move-object v13, v1

    move-object v1, v3

    move-wide v3, v4

    move-object/from16 v5, p7

    const/4 v14, 0x4

    invoke-static/range {v0 .. v6}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v6, 0x1

    invoke-virtual {v8, v6}, LJ/p;->q(Z)V

    const/16 v0, 0xc

    if-eqz v11, :cond_1d

    const/4 v1, 0x6

    int-to-float v2, v1

    goto :goto_13

    :cond_1d
    const/4 v1, 0x6

    int-to-float v2, v0

    :goto_13
    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v8, v2}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v11, :cond_1e

    iget-object v2, v12, LW1/b;->j:LD0/J;

    sget-object v44, LI0/y;->j:LI0/y;

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v47, 0x0

    const-wide/16 v49, 0x0

    const v53, 0xfffffb

    :goto_14
    move-object/from16 v39, v2

    invoke-static/range {v39 .. v53}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v2

    move-object/from16 v33, v2

    goto :goto_15

    :cond_1e
    iget-object v2, v12, LW1/b;->i:LD0/J;

    const/16 v3, 0x14

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v42

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v40, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v47, 0x0

    const-wide/16 v49, 0x0

    const v53, 0xfffffd

    goto :goto_14

    :goto_15
    new-instance v2, LO0/g;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, LO0/g;-><init>(I)V

    shr-int/lit8 v4, v38, 0x3

    and-int/lit8 v35, v4, 0xe

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/4 v4, 0x0

    move v5, v1

    move v1, v14

    move-object v14, v4

    iget-wide v3, v13, LW1/a;->b:J

    move/from16 v39, v10

    move v10, v7

    move-object v7, v15

    move-wide v15, v3

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v36, 0x0

    const v37, 0xfdfa

    move-object v3, v13

    const/4 v4, 0x3

    move-object/from16 v13, p1

    move-object/from16 v25, v2

    move-object/from16 v34, p7

    invoke-static/range {v13 .. v37}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    int-to-float v1, v1

    invoke-static {v7, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v8, v2}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v11, :cond_1f

    iget-object v13, v12, LW1/b;->k:LD0/J;

    const-wide/high16 v14, 0x4027000000000000L    # 11.5

    invoke-static {v14, v15}, Lp3/l;->L(D)J

    move-result-wide v16

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xfffffd

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v2

    :goto_16
    move-object/from16 v33, v2

    goto :goto_17

    :cond_1f
    iget-object v2, v12, LW1/b;->j:LD0/J;

    goto :goto_16

    :goto_17
    if-eqz v11, :cond_20

    move/from16 v30, v4

    goto :goto_18

    :cond_20
    move/from16 v30, v5

    :goto_18
    const/16 v2, 0x1a4

    int-to-float v2, v2

    invoke-static {v7, v2}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v14

    new-instance v2, LO0/g;

    invoke-direct {v2, v4}, LO0/g;-><init>(I)V

    shr-int/lit8 v4, v38, 0x6

    and-int/lit8 v4, v4, 0xe

    or-int/lit8 v35, v4, 0x30

    const/16 v31, 0x0

    const/16 v32, 0x0

    iget-wide v3, v3, LW1/a;->c:J

    move-wide v15, v3

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x2

    const/16 v29, 0x0

    const/16 v36, 0x30

    const v37, 0xd5f8

    move-object/from16 v13, p2

    move-object/from16 v25, v2

    move-object/from16 v34, p7

    invoke-static/range {v13 .. v37}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x5bf01211

    invoke-virtual {v8, v2}, LJ/p;->V(I)V

    if-eqz v9, :cond_23

    if-eqz p4, :cond_23

    if-eqz v11, :cond_21

    goto :goto_19

    :cond_21
    int-to-float v1, v0

    :goto_19
    invoke-static {v7, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v8, v0}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v0, Lp3/l;->l:Li0/f;

    if-eqz v0, :cond_22

    :goto_1a
    move-object v3, v0

    goto/16 :goto_1b

    :cond_22
    new-instance v0, Li0/e;

    const-wide/16 v18, 0x0

    const/16 v22, 0x60

    const-string v13, "Rounded.Refresh"

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v16, 0x41c00000    # 24.0f

    const/high16 v17, 0x41c00000    # 24.0f

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object v12, v0

    invoke-direct/range {v12 .. v22}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const v2, 0x418d3333    # 17.65f

    const v3, 0x40cb3333    # 6.35f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const v13, -0x402f5c29    # -1.63f

    const v14, -0x402f5c29    # -1.63f

    const v15, -0x3f83d70a    # -3.94f

    const v16, -0x3fdb851f    # -2.57f

    const v17, -0x3f30a3d7    # -6.48f

    const v18, -0x3fec28f6    # -2.31f

    move-object v12, v2

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, -0x3f951eb8    # -3.67f

    const v14, 0x3ebd70a4    # 0.37f

    const v15, -0x3f29eb85    # -6.69f

    const v16, 0x40566666    # 3.35f

    const v17, -0x3f1ccccd    # -7.1f

    const v18, 0x40e0a3d7    # 7.02f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, 0x406147ae    # 3.52f

    const v14, 0x417e8f5c    # 15.91f

    const v15, 0x40e8a3d7    # 7.27f

    const/high16 v16, 0x41a00000    # 20.0f

    const/high16 v17, 0x41400000    # 12.0f

    const/high16 v18, 0x41a00000    # 20.0f

    invoke-virtual/range {v12 .. v18}, LE2/z;->g(FFFFFF)V

    const v13, 0x404c28f6    # 3.19f

    const/4 v14, 0x0

    const v15, 0x40bdc28f    # 5.93f

    const v16, -0x4010a3d7    # -1.87f

    const v17, 0x40e6b852    # 7.21f

    const v18, -0x3f6e147b    # -4.56f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, 0x3ea3d70a    # 0.32f

    const v14, -0x40d47ae1    # -0.67f

    const v15, -0x41dc28f6    # -0.16f

    const v16, -0x4047ae14    # -1.44f

    const v17, -0x4099999a    # -0.9f

    const v18, -0x4047ae14    # -1.44f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, -0x41428f5c    # -0.37f

    const/4 v14, 0x0

    const v15, -0x40c7ae14    # -0.72f

    const v16, 0x3e4ccccd    # 0.2f

    const v17, -0x409eb852    # -0.88f

    const v18, 0x3f07ae14    # 0.53f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, -0x406f5c29    # -1.13f

    const v14, 0x401b851f    # 2.43f

    const v15, -0x3f8a3d71    # -3.84f

    const v16, 0x407e147b    # 3.97f

    const v17, -0x3f266666    # -6.8f

    const v18, 0x4053d70a    # 3.31f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, -0x3ff1eb85    # -2.22f

    const v14, -0x41051eb8    # -0.49f

    const v15, -0x3f7fae14    # -4.01f

    const v16, -0x3feccccd    # -2.3f

    const v17, -0x3f70a3d7    # -4.48f

    const v18, -0x3f6f5c29    # -4.52f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v13, 0x40a9eb85    # 5.31f

    const v14, 0x41170a3d    # 9.44f

    const v15, 0x410428f6    # 8.26f

    const/high16 v16, 0x40c00000    # 6.0f

    const/high16 v17, 0x41400000    # 12.0f

    const/high16 v18, 0x40c00000    # 6.0f

    invoke-virtual/range {v12 .. v18}, LE2/z;->g(FFFFFF)V

    const v13, 0x3fd47ae1    # 1.66f

    const/4 v14, 0x0

    const v15, 0x4048f5c3    # 3.14f

    const v16, 0x3f30a3d7    # 0.69f

    const v17, 0x40870a3d    # 4.22f

    const v18, 0x3fe3d70a    # 1.78f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, -0x403eb852    # -1.51f

    const v4, 0x3fc147ae    # 1.51f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    const v13, -0x40deb852    # -0.63f

    const v14, 0x3f2147ae    # 0.63f

    const v15, -0x41bd70a4    # -0.19f

    const v16, 0x3fdae148    # 1.71f

    const v17, 0x3f333333    # 0.7f

    const v18, 0x3fdae148    # 1.71f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41980000    # 19.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const v13, 0x3f0ccccd    # 0.55f

    const/4 v14, 0x0

    const/high16 v15, 0x3f800000    # 1.0f

    const v16, -0x4119999a    # -0.45f

    const/high16 v17, 0x3f800000    # 1.0f

    const/high16 v18, -0x40800000    # -1.0f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, 0x40cd1eb8    # 6.41f

    invoke-virtual {v2, v3}, LE2/z;->q(F)V

    const/4 v13, 0x0

    const v14, -0x409c28f6    # -0.89f

    const v15, -0x4075c28f    # -1.08f

    const v16, -0x40547ae1    # -1.34f

    const v17, -0x40251eb8    # -1.71f

    const v18, -0x40ca3d71    # -0.71f

    invoke-virtual/range {v12 .. v18}, LE2/z;->h(FFFFFF)V

    const v3, -0x40dc28f6    # -0.64f

    const v4, 0x3f266666    # 0.65f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->l:Li0/f;

    goto/16 :goto_1a

    :goto_1b
    shr-int/lit8 v0, v38, 0x9

    and-int/lit8 v7, v0, 0x7e

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/16 v12, 0x34

    move-object/from16 v0, p3

    move-object/from16 v1, p4

    move v13, v6

    move-object/from16 v6, p7

    move-object v14, v8

    move v8, v12

    invoke-static/range {v0 .. v8}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    goto :goto_1c

    :cond_23
    move v13, v6

    move-object v14, v8

    :goto_1c
    invoke-virtual {v14, v10}, LJ/p;->q(Z)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    :goto_1d
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_24

    new-instance v12, LV1/I0;

    move-object v0, v12

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/I0;-><init>(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;I)V

    iput-object v12, v10, LJ/s0;->d:LD2/e;

    :cond_24
    return-void
.end method

.method public static final O(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;LJ/p;II)V
    .locals 20

    move-object/from16 v12, p1

    move/from16 v13, p2

    move-object/from16 v14, p3

    move-object/from16 v15, p4

    move-object/from16 v11, p8

    move-object/from16 v10, p10

    move-object/from16 v9, p11

    move-object/from16 v8, p12

    move/from16 v7, p13

    const-string v0, "style"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onSeek"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x57222698

    invoke-virtual {v8, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v7, 0x6

    const/4 v1, 0x4

    move-object/from16 v6, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v7

    goto :goto_1

    :cond_1
    move v0, v7

    :goto_1
    and-int/lit8 v3, v7, 0x30

    if-nez v3, :cond_4

    and-int/lit8 v3, v7, 0x40

    if-nez v3, :cond_2

    invoke-virtual {v8, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_2

    :cond_2
    invoke-virtual {v8, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    :goto_2
    if-eqz v3, :cond_3

    const/16 v3, 0x20

    goto :goto_3

    :cond_3
    const/16 v3, 0x10

    :goto_3
    or-int/2addr v0, v3

    :cond_4
    and-int/lit16 v3, v7, 0x180

    if-nez v3, :cond_6

    invoke-virtual {v8, v13}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x100

    goto :goto_4

    :cond_5
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v0, v3

    :cond_6
    and-int/lit16 v3, v7, 0xc00

    if-nez v3, :cond_8

    invoke-virtual {v8, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x800

    goto :goto_5

    :cond_7
    const/16 v3, 0x400

    :goto_5
    or-int/2addr v0, v3

    :cond_8
    and-int/lit16 v3, v7, 0x6000

    if-nez v3, :cond_a

    invoke-virtual {v8, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    const/16 v3, 0x4000

    goto :goto_6

    :cond_9
    const/16 v3, 0x2000

    :goto_6
    or-int/2addr v0, v3

    :cond_a
    const/high16 v3, 0x30000

    and-int/2addr v3, v7

    move-wide/from16 v4, p5

    if-nez v3, :cond_c

    invoke-virtual {v8, v4, v5}, LJ/p;->c(D)Z

    move-result v3

    if-eqz v3, :cond_b

    const/high16 v3, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v3, 0x10000

    :goto_7
    or-int/2addr v0, v3

    :cond_c
    const/high16 v3, 0x180000

    and-int/2addr v3, v7

    if-nez v3, :cond_e

    move/from16 v3, p7

    invoke-virtual {v8, v3}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_d

    const/high16 v16, 0x100000

    goto :goto_8

    :cond_d
    const/high16 v16, 0x80000

    :goto_8
    or-int v0, v0, v16

    goto :goto_9

    :cond_e
    move/from16 v3, p7

    :goto_9
    const/high16 v16, 0xc00000

    and-int v16, v7, v16

    if-nez v16, :cond_10

    invoke-virtual {v8, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x800000

    goto :goto_a

    :cond_f
    const/high16 v16, 0x400000

    :goto_a
    or-int v0, v0, v16

    :cond_10
    const/high16 v16, 0x6000000

    and-int v16, v7, v16

    move-object/from16 v2, p9

    if-nez v16, :cond_12

    invoke-virtual {v8, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_11

    const/high16 v17, 0x4000000

    goto :goto_b

    :cond_11
    const/high16 v17, 0x2000000

    :goto_b
    or-int v0, v0, v17

    :cond_12
    const/high16 v17, 0x30000000

    and-int v17, v7, v17

    if-nez v17, :cond_14

    invoke-virtual {v8, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_13

    const/high16 v17, 0x20000000

    goto :goto_c

    :cond_13
    const/high16 v17, 0x10000000

    :goto_c
    or-int v0, v0, v17

    :cond_14
    and-int/lit8 v17, p14, 0x6

    if-nez v17, :cond_16

    invoke-virtual {v8, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_15

    goto :goto_d

    :cond_15
    const/4 v1, 0x2

    :goto_d
    or-int v1, p14, v1

    goto :goto_e

    :cond_16
    move/from16 v1, p14

    :goto_e
    const v17, 0x12492493

    and-int v2, v0, v17

    const v3, 0x12492492

    if-ne v2, v3, :cond_18

    and-int/lit8 v2, v1, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_18

    invoke-virtual/range {p12 .. p12}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_17

    goto :goto_10

    :cond_17
    invoke-virtual/range {p12 .. p12}, LJ/p;->Q()V

    move-object v14, v8

    :goto_f
    move-object v11, v9

    goto/16 :goto_14

    :cond_18
    :goto_10
    const-string v2, "compact"

    invoke-static {v10, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v13, :cond_19

    if-nez v12, :cond_1a

    if-nez v14, :cond_1a

    :cond_19
    move v5, v3

    move-object v14, v8

    move-object v11, v9

    const/4 v13, 0x0

    goto/16 :goto_13

    :cond_1a
    const v16, 0xe000

    const/high16 v17, 0x380000

    if-eqz v14, :cond_1b

    const v2, 0x1b0a52c2

    invoke-virtual {v8, v2}, LJ/p;->V(I)V

    invoke-static {}, Lp3/l;->G()Li0/f;

    move-result-object v2

    move/from16 v18, v3

    shr-int/lit8 v3, v0, 0x3

    and-int/lit16 v3, v3, 0x380

    or-int/lit16 v3, v3, 0xc30

    shr-int/lit8 v0, v0, 0xc

    and-int v0, v0, v16

    or-int/2addr v0, v3

    shl-int/lit8 v1, v1, 0x12

    and-int v1, v1, v17

    or-int v16, v0, v1

    const-string v1, "Lyrics couldn\u2019t be loaded"

    const-string v3, "Try again"

    move-object v0, v2

    const/4 v13, 0x0

    move-object/from16 v2, p3

    move-object/from16 v4, p9

    move/from16 v5, v18

    move-object/from16 v6, p11

    move-object/from16 v7, p12

    move-object v14, v8

    move/from16 v8, v16

    invoke-static/range {v0 .. v8}, La/a;->N(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    goto :goto_f

    :cond_1b
    move/from16 v18, v3

    move-object v14, v8

    const/4 v13, 0x0

    if-eqz v12, :cond_1c

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, "not_found"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1d

    :cond_1c
    move-object v11, v9

    move/from16 v5, v18

    goto/16 :goto_12

    :cond_1d
    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, "instrumental"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1e

    const v0, 0x1b0aae9a

    invoke-virtual {v14, v0}, LJ/p;->V(I)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v0

    shl-int/lit8 v1, v1, 0x12

    and-int v1, v1, v17

    or-int/lit16 v8, v1, 0x6db0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v1, "Instrumental"

    const-string v2, "This track has no words \u2014 let the music speak."

    move/from16 v5, v18

    move-object/from16 v6, p11

    move-object/from16 v7, p12

    invoke-static/range {v0 .. v8}, La/a;->N(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    goto/16 :goto_f

    :cond_1e
    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, "plain"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getLines()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1f

    goto :goto_11

    :cond_1f
    const v2, 0x1b0ae10e

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getLines()Ljava/util/List;

    move-result-object v2

    and-int/lit8 v3, v0, 0xe

    sget v4, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shl-int/lit8 v4, v4, 0x3

    or-int/2addr v3, v4

    and-int/lit8 v4, v0, 0x70

    or-int/2addr v3, v4

    shr-int/lit8 v0, v0, 0x3

    and-int/lit16 v4, v0, 0x1c00

    or-int/2addr v3, v4

    and-int v4, v0, v16

    or-int/2addr v3, v4

    const/high16 v4, 0x70000

    and-int/2addr v4, v0

    or-int/2addr v3, v4

    and-int v0, v0, v17

    or-int/2addr v0, v3

    shl-int/lit8 v1, v1, 0x18

    const/high16 v3, 0xe000000

    and-int/2addr v1, v3

    or-int v16, v0, v1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v3, p4

    move-wide/from16 v4, p5

    move/from16 v6, p7

    move-object/from16 v7, p8

    move/from16 v8, v18

    move-object/from16 v9, p11

    move-object/from16 v10, p12

    move/from16 v11, v16

    invoke-static/range {v0 .. v11}, La/a;->R(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/util/List;Ljava/lang/String;DZLD2/c;ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    move-object/from16 v11, p11

    goto :goto_14

    :cond_20
    :goto_11
    const v2, 0x1b0ada50

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    sget v2, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/2addr v0, v2

    shl-int/lit8 v1, v1, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    move-object/from16 v11, p11

    move/from16 v5, v18

    invoke-static {v12, v5, v11, v14, v0}, La/a;->Q(Lcom/ar/music/app/data/LyricsDoc;ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    goto :goto_14

    :goto_12
    const v2, 0x1b0a7c58

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-static {}, Lp3/l;->G()Li0/f;

    move-result-object v2

    if-eqz v12, :cond_21

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/LyricsDoc;->getMessage()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_22

    :cond_21
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v3

    const-string v4, "We couldn\u2019t find a match for \u201c"

    const-string v6, "\u201d in the lyrics library."

    invoke-static {v4, v3, v6}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_22
    shr-int/lit8 v0, v0, 0xc

    and-int v0, v0, v16

    or-int/lit16 v0, v0, 0xc30

    shl-int/lit8 v1, v1, 0x12

    and-int v1, v1, v17

    or-int v8, v0, v1

    const-string v1, "No lyrics for this track yet"

    const-string v4, "Check again"

    move-object v0, v2

    move-object v2, v3

    move-object v3, v4

    move-object/from16 v4, p9

    move-object/from16 v6, p11

    move-object/from16 v7, p12

    invoke-static/range {v0 .. v8}, La/a;->N(Li0/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    goto :goto_14

    :goto_13
    const v0, 0x1b0a4a6e

    invoke-virtual {v14, v0}, LJ/p;->V(I)V

    shl-int/lit8 v0, v1, 0x3

    and-int/lit8 v0, v0, 0x70

    invoke-static {v5, v11, v14, v0}, La/a;->L(ZLV/q;LJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    :goto_14
    invoke-virtual/range {p12 .. p12}, LJ/p;->u()LJ/s0;

    move-result-object v14

    if-eqz v14, :cond_23

    new-instance v13, LV1/D1;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object v15, v13

    move/from16 v13, p13

    move-object/from16 v19, v14

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, LV1/D1;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;II)V

    move-object/from16 v0, v19

    iput-object v15, v0, LJ/s0;->d:LD2/e;

    :cond_23
    return-void
.end method

.method public static final P(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final Q(Lcom/ar/music/app/data/LyricsDoc;ZLV/q;LJ/p;I)V
    .locals 45

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v15, p4

    const v4, -0x1f08fb67

    invoke-virtual {v3, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    const/4 v14, 0x2

    const/4 v5, 0x4

    if-nez v4, :cond_2

    and-int/lit8 v4, v15, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v3, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    move v4, v5

    goto :goto_1

    :cond_1
    move v4, v14

    :goto_1
    or-int/2addr v4, v15

    goto :goto_2

    :cond_2
    move v4, v15

    :goto_2
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_4

    invoke-virtual {v3, v1}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_3

    const/16 v6, 0x20

    goto :goto_3

    :cond_3
    const/16 v6, 0x10

    :goto_3
    or-int/2addr v4, v6

    :cond_4
    and-int/lit16 v6, v15, 0x180

    if-nez v6, :cond_6

    invoke-virtual {v3, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    const/16 v6, 0x100

    goto :goto_4

    :cond_5
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v4, v6

    :cond_6
    and-int/lit16 v4, v4, 0x93

    const/16 v6, 0x92

    if-ne v4, v6, :cond_8

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_8
    :goto_5
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v3, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v3, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, LW1/b;

    sget-object v4, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v2, v4}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v6

    invoke-static {v4, v6}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v4

    const/16 v11, 0x8

    if-eqz v1, :cond_9

    int-to-float v6, v11

    goto :goto_6

    :cond_9
    const/16 v6, 0x16

    int-to-float v6, v6

    :goto_6
    if-eqz v1, :cond_a

    :goto_7
    int-to-float v5, v5

    goto :goto_8

    :cond_a
    const/16 v5, 0xe

    goto :goto_7

    :goto_8
    invoke-static {v4, v6, v5}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v6, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v5, v6, v3, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v3, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v3, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_b

    invoke-virtual {v3, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_b
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_9
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v3, LJ/p;->O:Z

    if-nez v7, :cond_c

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_d

    :cond_c
    invoke-static {v6, v3, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v3, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, -0x2fb98f1e

    invoke-virtual {v3, v4}, LJ/p;->V(I)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/LyricsDoc;->getPlain()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v28

    :goto_a
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    sget-object v5, LV/n;->a:LV/n;

    const/4 v6, 0x1

    if-eqz v4, :cond_14

    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v23, v4

    check-cast v23, Ljava/lang/String;

    invoke-static/range {v23 .. v23}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_e

    move v4, v6

    goto :goto_b

    :cond_e
    move v4, v10

    :goto_b
    if-eqz v4, :cond_10

    const v4, 0x62fee565

    invoke-virtual {v3, v4}, LJ/p;->V(I)V

    if-eqz v1, :cond_f

    const/4 v4, 0x6

    :goto_c
    int-to-float v4, v4

    goto :goto_d

    :cond_f
    const/16 v4, 0xc

    goto :goto_c

    :goto_d
    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v3, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    move-object v15, v3

    move v3, v10

    move-object/from16 v43, v12

    move-object/from16 v44, v13

    move/from16 v29, v14

    goto/16 :goto_13

    :cond_10
    const v4, 0x6300791f

    invoke-virtual {v3, v4}, LJ/p;->V(I)V

    iget-object v4, v13, LW1/b;->a:LI0/o;

    if-eqz v1, :cond_11

    const/16 v7, 0x11

    :goto_e
    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v7

    move-wide/from16 v32, v7

    goto :goto_f

    :cond_11
    const/16 v7, 0x1a

    goto :goto_e

    :goto_f
    if-eqz v1, :cond_12

    const/16 v7, 0x17

    :goto_10
    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v7

    move-wide/from16 v40, v7

    goto :goto_11

    :cond_12
    const/16 v7, 0x22

    goto :goto_10

    :goto_11
    sget-object v34, LI0/y;->h:LI0/y;

    iget-wide v7, v12, LW1/a;->b:J

    new-instance v24, LD0/J;

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    const/16 v35, 0x0

    const v42, 0xfdffd8

    move-object/from16 v29, v24

    move-wide/from16 v30, v7

    move-object/from16 v36, v4

    invoke-direct/range {v29 .. v42}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    if-eqz v1, :cond_13

    int-to-float v4, v14

    goto :goto_12

    :cond_13
    const/4 v4, 0x5

    int-to-float v4, v4

    :goto_12
    const/4 v7, 0x0

    invoke-static {v5, v7, v4, v6}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v4

    const/16 v22, 0x0

    const/16 v25, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move-object/from16 v10, v16

    move-object/from16 v11, v16

    const-wide/16 v16, 0x0

    move-object/from16 v43, v12

    move-object/from16 v44, v13

    move-wide/from16 v12, v16

    const/16 v16, 0x0

    move/from16 v29, v14

    move-object/from16 v14, v16

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const v27, 0xfffc

    move-object/from16 v3, v23

    move-object/from16 v23, v24

    move-object/from16 v24, p3

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p3

    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    :goto_13
    move v10, v3

    move-object v3, v15

    move/from16 v14, v29

    move-object/from16 v12, v43

    move-object/from16 v13, v44

    const/16 v11, 0x8

    move/from16 v15, p4

    goto/16 :goto_a

    :cond_14
    move-object v15, v3

    move v3, v10

    move-object/from16 v43, v12

    move-object/from16 v44, v13

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-static {v5, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v4, v44

    iget-object v3, v4, LW1/b;->e:LD0/J;

    const/16 v4, 0x9

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v19

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    move-object/from16 v4, v43

    iget-wide v12, v4, LW1/a;->d:J

    const/16 v22, 0x0

    const/16 v25, 0x6

    const-string v3, "Plain lyrics \u00b7 not time-synced"

    const/4 v4, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v28, v12

    move-wide/from16 v12, v16

    const/4 v14, 0x0

    const/4 v5, 0x0

    move-object v15, v5

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const v27, 0xfffa

    move-wide/from16 v5, v28

    move-object/from16 v24, p3

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, p3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    :goto_14
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v3

    if-eqz v3, :cond_15

    new-instance v4, LV1/j0;

    move/from16 v5, p4

    invoke-direct {v4, v0, v1, v2, v5}, LV1/j0;-><init>(Lcom/ar/music/app/data/LyricsDoc;ZLV/q;I)V

    iput-object v4, v3, LJ/s0;->d:LD2/e;

    :cond_15
    return-void
.end method

.method public static final R(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/util/List;Ljava/lang/String;DZLD2/c;ZLV/q;LJ/p;I)V
    .locals 31

    move-object/from16 v6, p0

    move-object/from16 v15, p2

    move-object/from16 v14, p3

    move-wide/from16 v12, p4

    move/from16 v11, p8

    move-object/from16 v10, p9

    move-object/from16 v9, p10

    move/from16 v8, p11

    const v0, 0x428a1f69

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v9, v6}, LJ/p;->i(Ljava/lang/Object;)Z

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
    and-int/lit16 v1, v8, 0x180

    if-nez v1, :cond_3

    invoke-virtual {v9, v15}, LJ/p;->i(Ljava/lang/Object;)Z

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

    if-nez v1, :cond_5

    invoke-virtual {v9, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x800

    goto :goto_3

    :cond_4
    const/16 v1, 0x400

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v8, 0x6000

    if-nez v1, :cond_7

    invoke-virtual {v9, v12, v13}, LJ/p;->c(D)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x4000

    goto :goto_4

    :cond_6
    const/16 v1, 0x2000

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    const/high16 v1, 0x30000

    and-int/2addr v1, v8

    if-nez v1, :cond_9

    move/from16 v1, p6

    invoke-virtual {v9, v1}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_8

    const/high16 v16, 0x20000

    goto :goto_5

    :cond_8
    const/high16 v16, 0x10000

    :goto_5
    or-int v0, v0, v16

    goto :goto_6

    :cond_9
    move/from16 v1, p6

    :goto_6
    const/high16 v16, 0x180000

    and-int v16, v8, v16

    move-object/from16 v14, p7

    if-nez v16, :cond_b

    invoke-virtual {v9, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_a

    const/high16 v17, 0x100000

    goto :goto_7

    :cond_a
    const/high16 v17, 0x80000

    :goto_7
    or-int v0, v0, v17

    :cond_b
    const/high16 v17, 0xc00000

    and-int v17, v8, v17

    if-nez v17, :cond_d

    invoke-virtual {v9, v11}, LJ/p;->h(Z)Z

    move-result v17

    if-eqz v17, :cond_c

    const/high16 v17, 0x800000

    goto :goto_8

    :cond_c
    const/high16 v17, 0x400000

    :goto_8
    or-int v0, v0, v17

    :cond_d
    const/high16 v17, 0x6000000

    and-int v17, v8, v17

    if-nez v17, :cond_f

    invoke-virtual {v9, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x4000000

    goto :goto_9

    :cond_e
    const/high16 v17, 0x2000000

    :goto_9
    or-int v0, v0, v17

    :cond_f
    const v17, 0x2492483

    and-int v2, v0, v17

    const v3, 0x2492482

    if-ne v2, v3, :cond_11

    invoke-virtual/range {p10 .. p10}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_a

    :cond_10
    invoke-virtual/range {p10 .. p10}, LJ/p;->Q()V

    move-object/from16 v4, p3

    move-object v5, v9

    move-object v3, v10

    goto/16 :goto_20

    :cond_11
    :goto_a
    const-wide v2, 0x408f400000000000L    # 1000.0

    mul-double/2addr v2, v12

    const-wide/16 v19, 0x0

    cmpg-double v21, v2, v19

    if-gez v21, :cond_12

    move-wide/from16 v2, v19

    :cond_12
    const v4, 0x7118c728

    invoke-virtual {v9, v4}, LJ/p;->V(I)V

    invoke-virtual {v9, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v9, v2, v3}, LJ/p;->c(D)Z

    move-result v20

    or-int v4, v4, v20

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v4, :cond_14

    if-ne v5, v14, :cond_13

    goto :goto_b

    :cond_13
    move/from16 v24, v0

    const/16 v22, 0x1

    goto :goto_f

    :cond_14
    :goto_b
    const-string v4, "lines"

    invoke-static {v4, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    move-result v4

    const/4 v5, -0x1

    if-eqz v4, :cond_15

    move/from16 v24, v0

    :goto_c
    const/16 v22, 0x1

    goto :goto_e

    :cond_15
    invoke-static/range {p2 .. p2}, Lr2/m;->t(Ljava/util/List;)I

    move-result v4

    const/4 v7, 0x0

    :goto_d
    if-gt v7, v4, :cond_17

    add-int v23, v7, v4

    move/from16 v24, v0

    const/16 v22, 0x1

    ushr-int/lit8 v0, v23, 0x1

    invoke-interface {v15, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lcom/ar/music/app/data/LyricCue;

    invoke-virtual/range {v23 .. v23}, Lcom/ar/music/app/data/LyricCue;->getStartMs()I

    move-result v1

    move/from16 v23, v4

    move/from16 v25, v5

    int-to-double v4, v1

    const-wide/high16 v26, 0x405e000000000000L    # 120.0

    add-double v26, v2, v26

    cmpg-double v1, v4, v26

    if-gtz v1, :cond_16

    add-int/lit8 v7, v0, 0x1

    move/from16 v1, p6

    move v5, v0

    move/from16 v4, v23

    move/from16 v0, v24

    goto :goto_d

    :cond_16
    add-int/lit8 v4, v0, -0x1

    move/from16 v1, p6

    move/from16 v0, v24

    move/from16 v5, v25

    goto :goto_d

    :cond_17
    move/from16 v24, v0

    move/from16 v25, v5

    goto :goto_c

    :goto_e
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v9, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_f
    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v7

    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    invoke-static/range {p10 .. p10}, Lu/z;->a(LJ/p;)Lu/w;

    move-result-object v5

    const v0, 0x7118d8a5

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v14, :cond_18

    sget v0, LJ/b;->b:I

    new-instance v0, LJ/h0;

    move-wide/from16 v25, v2

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LJ/h0;-><init>(J)V

    invoke-virtual {v9, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_10

    :cond_18
    move-wide/from16 v25, v2

    :goto_10
    move-object v4, v0

    check-cast v4, LJ/h0;

    const v0, 0x7118e007    # 7.570009E29f

    const/4 v1, 0x0

    invoke-static {v9, v1, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v14, :cond_19

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {v9, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object v2, v0

    check-cast v2, LJ/c0;

    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    const v0, 0x7118e913

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    invoke-virtual {v9, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v9, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1b

    if-ne v1, v14, :cond_1a

    goto :goto_11

    :cond_1a
    move-object v12, v3

    move-object/from16 v18, v4

    move-object v13, v5

    move/from16 v6, v24

    move-wide/from16 v28, v25

    goto :goto_12

    :cond_1b
    :goto_11
    new-instance v1, LV1/U1;

    const/16 v23, 0x0

    move/from16 v6, v24

    move-object v0, v1

    move-object v8, v1

    move-object/from16 v1, p0

    move-wide/from16 v28, v25

    const/high16 v13, 0x20000

    move-object v12, v3

    move-object v3, v4

    move-object/from16 v18, v4

    move-object v4, v5

    move-object v13, v5

    move-object/from16 v5, v23

    invoke-direct/range {v0 .. v5}, LV1/U1;-><init>(Lcom/ar/music/app/data/Track;LJ/c0;LJ/h0;Lu/w;Lu2/d;)V

    invoke-virtual {v9, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v8

    :goto_12
    check-cast v1, LD2/e;

    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    invoke-static {v1, v9, v12}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static/range {p8 .. p8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const v3, 0x7119109f

    invoke-virtual {v9, v3}, LJ/p;->V(I)V

    invoke-virtual {v9, v7}, LJ/p;->e(I)Z

    move-result v3

    invoke-virtual {v9, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v9, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    const/high16 v4, 0x1c00000

    and-int/2addr v4, v6

    const/high16 v5, 0x800000

    if-ne v4, v5, :cond_1c

    move/from16 v8, v22

    goto :goto_13

    :cond_1c
    move v8, v0

    :goto_13
    or-int/2addr v3, v8

    const/high16 v8, 0x70000

    and-int v12, v6, v8

    const/high16 v8, 0x20000

    if-ne v12, v8, :cond_1d

    move/from16 v19, v22

    goto :goto_14

    :cond_1d
    move/from16 v19, v0

    :goto_14
    or-int v3, v3, v19

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v3, :cond_1f

    if-ne v0, v14, :cond_1e

    goto :goto_15

    :cond_1e
    move/from16 v20, v4

    move/from16 v24, v6

    move/from16 v19, v7

    move-object v5, v9

    move/from16 v30, v12

    move-object/from16 v17, v13

    move-object v6, v14

    move-object/from16 v4, p3

    goto :goto_16

    :cond_1f
    :goto_15
    new-instance v0, LV1/V1;

    const/4 v3, 0x0

    move/from16 v19, v7

    const/4 v5, 0x0

    move-object v7, v0

    move/from16 v20, v8

    move/from16 v8, v19

    move-object v5, v9

    move-object/from16 v9, p2

    move-object v10, v13

    move/from16 v11, p8

    move/from16 v30, v12

    move-object/from16 v12, v18

    move-object/from16 v17, v13

    move/from16 v13, p6

    move/from16 v20, v4

    move/from16 v24, v6

    move-object v6, v14

    move-object/from16 v4, p3

    move-object v14, v3

    invoke-direct/range {v7 .. v14}, LV1/V1;-><init>(ILjava/util/List;Lu/w;ZLJ/h0;ZLu2/d;)V

    invoke-virtual {v5, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_16
    check-cast v0, LD2/e;

    const/4 v3, 0x0

    invoke-virtual {v5, v3}, LJ/p;->q(Z)V

    invoke-static {v1, v4, v2, v0, v5}, LJ/d;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    const v1, 0x711951be

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_20

    new-instance v1, LV1/X1;

    const/4 v2, 0x0

    move-object/from16 v3, v18

    invoke-direct {v1, v3, v2}, LV1/X1;-><init>(LJ/h0;Lu2/d;)V

    invoke-virtual {v5, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    check-cast v1, LD2/e;

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, LJ/p;->q(Z)V

    move-object/from16 v3, p9

    invoke-static {v3, v0, v1}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->d:LV/i;

    invoke-static {v1, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v2, v5, LJ/p;->P:I

    invoke-virtual/range {p10 .. p10}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v5, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p10 .. p10}, LJ/p;->Z()V

    iget-boolean v9, v5, LJ/p;->O:Z

    if-eqz v9, :cond_21

    invoke-virtual {v5, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_21
    invoke-virtual/range {p10 .. p10}, LJ/p;->i0()V

    :goto_17
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v5, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v5, LJ/p;->O:Z

    if-nez v7, :cond_22

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_23

    :cond_22
    invoke-static {v2, v5, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v5, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz p8, :cond_24

    const/16 v0, 0x28

    :goto_18
    int-to-float v0, v0

    goto :goto_19

    :cond_24
    const/16 v0, 0x5a

    goto :goto_18

    :goto_19
    if-eqz p8, :cond_25

    const/4 v1, 0x2

    :goto_1a
    int-to-float v1, v1

    goto :goto_1b

    :cond_25
    const/4 v1, 0x4

    goto :goto_1a

    :goto_1b
    new-instance v2, Lt/Z;

    invoke-direct {v2, v1, v0, v1, v0}, Lt/Z;-><init>(FFFF)V

    const v0, 0x7dc62f7d

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    invoke-virtual {v5, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v1, v19

    invoke-virtual {v5, v1}, LJ/p;->e(I)Z

    move-result v7

    or-int/2addr v0, v7

    move-wide/from16 v10, v28

    invoke-virtual {v5, v10, v11}, LJ/p;->c(D)Z

    move-result v7

    or-int/2addr v0, v7

    move/from16 v7, v24

    and-int/lit16 v8, v7, 0x1c00

    const/16 v9, 0x800

    if-ne v8, v9, :cond_26

    const/4 v8, 0x1

    goto :goto_1c

    :cond_26
    const/4 v8, 0x0

    :goto_1c
    or-int/2addr v0, v8

    move/from16 v9, v20

    const/high16 v8, 0x800000

    if-ne v9, v8, :cond_27

    const/4 v8, 0x1

    goto :goto_1d

    :cond_27
    const/4 v8, 0x0

    :goto_1d
    or-int/2addr v0, v8

    move/from16 v9, v30

    const/high16 v8, 0x20000

    if-ne v9, v8, :cond_28

    const/4 v8, 0x1

    goto :goto_1e

    :cond_28
    const/4 v8, 0x0

    :goto_1e
    or-int/2addr v0, v8

    const/high16 v8, 0x380000

    and-int/2addr v7, v8

    const/high16 v8, 0x100000

    if-ne v7, v8, :cond_29

    const/4 v7, 0x1

    goto :goto_1f

    :cond_29
    const/4 v7, 0x0

    :goto_1f
    or-int/2addr v0, v7

    invoke-virtual/range {p10 .. p10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_2a

    if-ne v7, v6, :cond_2b

    :cond_2a
    new-instance v0, LV1/E1;

    move-object v7, v0

    move-object/from16 v8, p2

    move v9, v1

    move-object/from16 v12, p3

    move/from16 v13, p8

    move/from16 v14, p6

    move-object/from16 v15, p7

    invoke-direct/range {v7 .. v15}, LV1/E1;-><init>(Ljava/util/List;IDLjava/lang/String;ZZLD2/c;)V

    invoke-virtual {v5, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2b
    move-object v15, v7

    check-cast v15, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {v5, v0}, LJ/p;->q(Z)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    sget-object v7, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v0, 0x6

    move-object/from16 v8, v17

    move-object v9, v2

    move-object/from16 v16, p10

    move/from16 v17, v0

    invoke-static/range {v7 .. v17}, Le1/f;->b(LV/q;Lu/w;Lt/Z;ZLt/g;LV/c;Lr/m;ZLD2/c;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v5, v0}, LJ/p;->q(Z)V

    :goto_20
    invoke-virtual/range {p10 .. p10}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_2c

    new-instance v13, LV1/F1;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-wide/from16 v5, p4

    move/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, LV1/F1;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/util/List;Ljava/lang/String;DZLD2/c;ZLV/q;I)V

    iput-object v13, v12, LJ/s0;->d:LD2/e;

    :cond_2c
    return-void
.end method

.method public static final S([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    array-length v0, p0

    add-int/lit8 v0, v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v1, p1, v2, p0, v0}, Lr2/k;->C(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    add-int/lit8 v1, p1, 0x2

    array-length v2, p0

    invoke-static {v1, p1, v2, p0, v0}, Lr2/k;->y(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    aput-object p2, v0, p1

    add-int/lit8 p1, p1, 0x1

    aput-object p3, v0, p1

    return-object v0
.end method

.method public static final T([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    array-length v0, p0

    add-int/lit8 v0, v0, -0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v1, p1, v2, p0, v0}, Lr2/k;->C(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    add-int/lit8 v1, p1, 0x2

    array-length v2, p0

    invoke-static {p1, v1, v2, p0, v0}, Lr2/k;->y(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final U([Ljava/lang/Object;I)[Ljava/lang/Object;
    .locals 3

    array-length v0, p0

    add-int/lit8 v0, v0, -0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v1, p1, v2, p0, v0}, Lr2/k;->C(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    add-int/lit8 v1, p1, 0x1

    array-length v2, p0

    invoke-static {p1, v1, v2, p0, v0}, Lr2/k;->y(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final V(LJ0/w;)Landroid/view/inputmethod/ExtractedText;
    .locals 4

    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    iget-object v1, p0, LJ0/w;->a:LD0/g;

    iget-object v1, v1, LD0/g;->a:Ljava/lang/String;

    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    const/4 v2, 0x0

    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    const/4 v1, -0x1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    iget-wide v1, p0, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result v3

    iput v3, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    iget-object p0, p0, LJ0/w;->a:LD0/g;

    iget-object p0, p0, LD0/g;->a:Ljava/lang/String;

    const/16 v1, 0xa

    invoke-static {p0, v1}, LN2/o;->w0(Ljava/lang/CharSequence;C)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    return-object v0
.end method

.method public static final W(II)V
    .locals 3

    if-ltz p0, :cond_0

    if-ge p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index: "

    const-string v2, ", size: "

    invoke-static {p0, p1, v1, v2}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static X(Ljava/lang/String;J)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " ("

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ") must be >= 0"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final Y(II)V
    .locals 3

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index: "

    const-string v2, ", size: "

    invoke-static {p0, p1, v1, v2}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final Z(III)V
    .locals 3

    const-string v0, "fromIndex: "

    if-ltz p0, :cond_1

    if-gt p1, p2, :cond_1

    if-gt p0, p1, :cond_0

    return-void

    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v1, " > toIndex: "

    invoke-static {p0, p1, v0, v1}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ", toIndex: "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ", size: "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static a0(Landroid/content/Context;Ljava/lang/String;)I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_1

    const-string v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p1, Landroidx/core/app/C;

    invoke-direct {p1, p0}, Landroidx/core/app/C;-><init>(Landroid/content/Context;)V

    iget-object p0, p1, Landroidx/core/app/C;->b:Landroid/app/NotificationManager;

    invoke-virtual {p0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    const/4 p0, -0x1

    :goto_0
    return p0

    :cond_1
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    move-result p0

    return p0
.end method

.method public static b0(Lh3/m;Lh3/m;)Lh3/m;
    .locals 10

    new-instance v0, LE2/z;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LE2/z;-><init>(IZ)V

    invoke-virtual {p0}, Lh3/m;->size()I

    move-result v1

    move v3, v2

    :goto_0
    const-string v4, "Content-Type"

    const-string v5, "Content-Encoding"

    const-string v6, "Content-Length"

    if-ge v3, v1, :cond_4

    invoke-virtual {p0, v3}, Lh3/m;->g(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v3}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v8

    const-string v9, "Warning"

    invoke-virtual {v9, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_0

    const-string v9, "1"

    invoke-static {v8, v2, v9}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v5, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v4, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v7}, La/a;->r0(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {p1, v7}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3

    :cond_2
    :goto_1
    invoke-virtual {v0, v7, v8}, LE2/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Lh3/m;->size()I

    move-result p0

    :goto_3
    if-ge v2, p0, :cond_7

    invoke-virtual {p1, v2}, Lh3/m;->g(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v5, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v4, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    invoke-static {v1}, La/a;->r0(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-virtual {p1, v2}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, LE2/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    :goto_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_7
    invoke-virtual {v0}, LE2/z;->e()Lh3/m;

    move-result-object p0

    return-object p0
.end method

.method public static final c0(Ljava/io/FileInputStream;Ljava/io/OutputStream;I)J
    .locals 5

    new-array p2, p2, [B

    invoke-virtual {p0, p2}, Ljava/io/InputStream;->read([B)I

    move-result v0

    const-wide/16 v1, 0x0

    :goto_0
    if-ltz v0, :cond_0

    const/4 v3, 0x0

    invoke-virtual {p1, p2, v3, v0}, Ljava/io/OutputStream;->write([BII)V

    int-to-long v3, v0

    add-long/2addr v1, v3

    invoke-virtual {p0, p2}, Ljava/io/InputStream;->read([B)I

    move-result v0

    goto :goto_0

    :cond_0
    return-wide v1
.end method

.method public static final d0(Landroid/content/Context;)LI0/m;
    .locals 4

    new-instance v0, LI0/m;

    new-instance v1, LI0/b;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LI0/b;-><init>(Landroid/content/Context;I)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_0

    sget-object v2, LI0/z;->a:LI0/z;

    invoke-virtual {v2, p0}, LI0/z;->a(Landroid/content/Context;)I

    move-result p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    new-instance v2, LI0/c;

    invoke-direct {v2, p0}, LI0/c;-><init>(I)V

    invoke-direct {v0, v1, v2}, LI0/m;-><init>(LI0/b;LI0/c;)V

    return-object v0
.end method

.method public static f0(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    if-eq p0, p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static final g0(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final h0(ILjava/util/List;)I
    .locals 7

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-gt v3, v0, :cond_3

    add-int v4, v3, v0

    ushr-int/2addr v4, v1

    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/q;

    iget v6, v5, LD0/q;->b:I

    if-le v6, p0, :cond_0

    move v5, v1

    goto :goto_1

    :cond_0
    iget v5, v5, LD0/q;->c:I

    if-gt v5, p0, :cond_1

    const/4 v5, -0x1

    goto :goto_1

    :cond_1
    move v5, v2

    :goto_1
    if-gez v5, :cond_2

    add-int/lit8 v3, v4, 0x1

    goto :goto_0

    :cond_2
    if-lez v5, :cond_4

    add-int/lit8 v0, v4, -0x1

    goto :goto_0

    :cond_3
    add-int/2addr v3, v1

    neg-int v4, v3

    :cond_4
    return v4
.end method

.method public static final i0(ILjava/util/ArrayList;)I
    .locals 7

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-gt v3, v0, :cond_3

    add-int v4, v3, v0

    ushr-int/2addr v4, v1

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/q;

    iget v6, v5, LD0/q;->d:I

    if-le v6, p0, :cond_0

    move v5, v1

    goto :goto_1

    :cond_0
    iget v5, v5, LD0/q;->e:I

    if-gt v5, p0, :cond_1

    const/4 v5, -0x1

    goto :goto_1

    :cond_1
    move v5, v2

    :goto_1
    if-gez v5, :cond_2

    add-int/lit8 v3, v4, 0x1

    goto :goto_0

    :cond_2
    if-lez v5, :cond_4

    add-int/lit8 v0, v4, -0x1

    goto :goto_0

    :cond_3
    add-int/2addr v3, v1

    neg-int v4, v3

    :cond_4
    return v4
.end method

.method public static final j0(Ljava/util/ArrayList;F)I
    .locals 7

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    const/4 v1, 0x0

    if-gtz v0, :cond_0

    return v1

    :cond_0
    invoke-static {p0}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD0/q;

    iget v0, v0, LD0/q;->g:F

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_1

    invoke-static {p0}, Lr2/m;->t(Ljava/util/List;)I

    move-result p0

    return p0

    :cond_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x1

    sub-int/2addr v0, v2

    move v3, v1

    :goto_0
    if-gt v3, v0, :cond_5

    add-int v4, v3, v0

    ushr-int/2addr v4, v2

    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/q;

    iget v6, v5, LD0/q;->f:F

    cmpl-float v6, v6, p1

    if-lez v6, :cond_2

    move v5, v2

    goto :goto_1

    :cond_2
    iget v5, v5, LD0/q;->g:F

    cmpg-float v5, v5, p1

    if-gtz v5, :cond_3

    const/4 v5, -0x1

    goto :goto_1

    :cond_3
    move v5, v1

    :goto_1
    if-gez v5, :cond_4

    add-int/lit8 v3, v4, 0x1

    goto :goto_0

    :cond_4
    if-lez v5, :cond_6

    add-int/lit8 v0, v4, -0x1

    goto :goto_0

    :cond_5
    add-int/2addr v3, v2

    neg-int v4, v3

    :cond_6
    return v4
.end method

.method public static final k0(Ljava/util/ArrayList;JLD2/c;)V
    .locals 5

    invoke-static {p1, p2}, LD0/I;->e(J)I

    move-result v0

    invoke-static {v0, p0}, La/a;->h0(ILjava/util/List;)I

    move-result v0

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_1

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD0/q;

    iget v3, v2, LD0/q;->b:I

    invoke-static {p1, p2}, LD0/I;->d(J)I

    move-result v4

    if-ge v3, v4, :cond_1

    iget v3, v2, LD0/q;->b:I

    iget v4, v2, LD0/q;->c:I

    if-eq v3, v4, :cond_0

    invoke-interface {p3, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final l0()Li0/f;
    .locals 25

    const/high16 v2, 0x41100000    # 9.0f

    const/high16 v3, 0x40e00000    # 7.0f

    const/high16 v4, 0x41880000    # 17.0f

    const/high16 v5, 0x41500000    # 13.0f

    const/high16 v6, 0x41400000    # 12.0f

    const/high16 v7, 0x40800000    # 4.0f

    const/high16 v8, 0x41000000    # 8.0f

    const v9, -0x4119999a    # -0.45f

    const v10, 0x3ee66666    # 0.45f

    const/high16 v11, 0x3f800000    # 1.0f

    const/high16 v12, -0x40800000    # -1.0f

    sget-object v13, La/a;->g:Li0/f;

    if-eqz v13, :cond_0

    return-object v13

    :cond_0
    new-instance v13, Li0/e;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-string v15, "Rounded.List"

    const/high16 v16, 0x41c00000    # 24.0f

    const/high16 v17, 0x41c00000    # 24.0f

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const-wide/16 v20, 0x0

    const/16 v24, 0x60

    move-object v14, v13

    invoke-direct/range {v14 .. v24}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v14, Li0/G;->a:I

    new-instance v14, Lc0/S;

    sget-wide v0, Lc0/u;->b:J

    invoke-direct {v14, v0, v1}, Lc0/S;-><init>(J)V

    invoke-static {v7, v5}, LB/j;->d(FF)LE2/z;

    move-result-object v0

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v22, 0x3f800000    # 1.0f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    const/16 v19, 0x0

    move-object/from16 v17, v0

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v7, v4}, LE2/z;->m(FF)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v7, v2}, LE2/z;->m(FF)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v8, v5}, LE2/z;->m(FF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    const/high16 v1, 0x41300000    # 11.0f

    invoke-virtual {v0, v8, v1}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v8, v4}, LE2/z;->m(FF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v22, 0x3f800000    # 1.0f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    const/high16 v1, 0x41700000    # 15.0f

    invoke-virtual {v0, v8, v1}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v3, v8}, LE2/z;->m(FF)V

    const v20, 0x3ee66666    # 0.45f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const/16 v18, 0x0

    const v19, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    const/16 v19, 0x0

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v8, v3}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v7, v5}, LE2/z;->m(FF)V

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v22, 0x3f800000    # 1.0f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v7, v4}, LE2/z;->m(FF)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v7, v2}, LE2/z;->m(FF)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v12, v10, v12, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v8, v5}, LE2/z;->m(FF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    const/high16 v1, 0x41300000    # 11.0f

    invoke-virtual {v0, v8, v1}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v8, v4}, LE2/z;->m(FF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v22, 0x3f800000    # 1.0f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    const/high16 v1, 0x41700000    # 15.0f

    invoke-virtual {v0, v8, v1}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v3, v8}, LE2/z;->m(FF)V

    const v20, 0x3ee66666    # 0.45f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const/16 v18, 0x0

    const v19, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v6}, LE2/z;->j(F)V

    const/high16 v20, 0x3f800000    # 1.0f

    const v21, -0x4119999a    # -0.45f

    const/high16 v23, -0x40800000    # -1.0f

    const v18, 0x3f0ccccd    # 0.55f

    const/16 v19, 0x0

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v8, v3}, LE2/z;->k(FF)V

    const/high16 v20, -0x40800000    # -1.0f

    const v21, 0x3ee66666    # 0.45f

    const/high16 v22, -0x40800000    # -1.0f

    const/high16 v23, 0x3f800000    # 1.0f

    const v18, -0x40f33333    # -0.55f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    iget-object v0, v0, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v13, v0, v14}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v13}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, La/a;->g:Li0/f;

    return-object v0
.end method

.method public static final m0()Li0/f;
    .locals 12

    sget-object v0, La/a;->h:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.NorthEast"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const/high16 v3, 0x41100000    # 9.0f

    const/high16 v11, 0x40c00000    # 6.0f

    invoke-virtual {v2, v3, v11}, LE2/z;->m(FF)V

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0f5c29    # 0.56f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x40b2e148    # 5.59f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const v3, 0x40966666    # 4.7f

    const v4, 0x418f1eb8    # 17.89f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v5, -0x413851ec    # -0.39f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41880000    # 17.0f

    const v4, 0x41068f5c    # 8.41f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const/high16 v3, 0x41600000    # 14.0f

    invoke-virtual {v2, v3}, LE2/z;->q(F)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41900000    # 18.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v10, -0x40800000    # -1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11}, LE2/z;->q(F)V

    const v7, -0x4119999a    # -0.45f

    const/high16 v8, -0x40800000    # -1.0f

    const/4 v5, 0x0

    const v6, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41200000    # 10.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v7, 0x41100000    # 9.0f

    const v8, 0x40ae6666    # 5.45f

    const v5, 0x41173333    # 9.45f

    const/high16 v6, 0x40a00000    # 5.0f

    const/high16 v9, 0x41100000    # 9.0f

    const/high16 v10, 0x40c00000    # 6.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, La/a;->h:Li0/f;

    return-object v0
.end method

.method public static final n0()Li0/f;
    .locals 13

    sget-object v0, La/a;->i:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.PlayArrow"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0x20

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v3, Li0/n;

    const/high16 v4, 0x41000000    # 8.0f

    const v5, 0x40da3d71    # 6.82f

    invoke-direct {v3, v4, v5}, Li0/n;-><init>(FF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/z;

    const v4, 0x4125c28f    # 10.36f

    invoke-direct {v3, v4}, Li0/z;-><init>(F)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/s;

    const v10, 0x3fc51eb8    # 1.54f

    const v11, 0x3f570a3d    # 0.84f

    const/4 v6, 0x0

    const v7, 0x3f4a3d71    # 0.79f

    const v8, 0x3f5eb852    # 0.87f

    const v9, 0x3fa28f5c    # 1.27f

    move-object v5, v3

    invoke-direct/range {v5 .. v11}, Li0/s;-><init>(FFFFFF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/u;

    const v4, 0x41023d71    # 8.14f

    const v5, -0x3f5a3d71    # -5.18f

    invoke-direct {v3, v4, v5}, Li0/u;-><init>(FF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/s;

    const/4 v11, 0x0

    const v12, -0x4027ae14    # -1.69f

    const v7, 0x3f1eb852    # 0.62f

    const v8, -0x413851ec    # -0.39f

    const v9, 0x3f1eb852    # 0.62f

    const v10, -0x405ae148    # -1.29f

    move-object v6, v3

    invoke-direct/range {v6 .. v12}, Li0/s;-><init>(FFFFFF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/m;

    const v4, 0x4118a3d7    # 9.54f

    const v5, 0x40bf5c29    # 5.98f

    invoke-direct {v3, v4, v5}, Li0/m;-><init>(FF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Li0/k;

    const/high16 v11, 0x41000000    # 8.0f

    const v12, 0x40da3d71    # 6.82f

    const v7, 0x410deb85    # 8.87f

    const v8, 0x40b1999a    # 5.55f

    const/high16 v9, 0x41000000    # 8.0f

    const v10, 0x40c0f5c3    # 6.03f

    move-object v6, v3

    invoke-direct/range {v6 .. v12}, Li0/k;-><init>(FFFFFF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Li0/j;->c:Li0/j;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, La/a;->i:Li0/f;

    return-object v0
.end method

.method public static final o0(LD0/G;I)LO0/f;
    .locals 3

    iget-object v0, p0, LD0/G;->a:LD0/F;

    iget-object v1, v0, LD0/F;->a:LD0/g;

    iget-object v1, v1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, LD0/G;->e(I)I

    move-result v1

    if-eqz p1, :cond_1

    add-int/lit8 v2, p1, -0x1

    invoke-virtual {p0, v2}, LD0/G;->e(I)I

    move-result v2

    if-eq v1, v2, :cond_2

    :cond_1
    iget-object v0, v0, LD0/F;->a:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-eq p1, v0, :cond_3

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {p0, v0}, LD0/G;->e(I)I

    move-result v0

    if-eq v1, v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p1}, LD0/G;->a(I)LO0/f;

    move-result-object p0

    goto :goto_1

    :cond_3
    :goto_0
    invoke-virtual {p0, p1}, LD0/G;->i(I)LO0/f;

    move-result-object p0

    :goto_1
    return-object p0
.end method

.method public static final p0(F)Lc0/C;
    .locals 11

    const/high16 v0, 0x430c0000    # 140.0f

    mul-float/2addr p0, v0

    const/high16 v0, 0x44610000    # 900.0f

    rem-float/2addr p0, v0

    const-wide v0, 0xffff7a59L

    invoke-static {v0, v1}, Lc0/p;->d(J)J

    move-result-wide v0

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    const-wide v0, 0xffffbf6bL

    invoke-static {v0, v1}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff62e0d2L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff7aa7ffL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffd68cffL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v8, Lc0/u;

    invoke-direct {v8, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffff8fb8L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v9, Lc0/u;

    invoke-direct {v9, v3, v4}, Lc0/u;-><init>(J)V

    invoke-static {v0, v1}, Lc0/p;->d(J)J

    move-result-wide v0

    new-instance v10, Lc0/u;

    invoke-direct {v10, v0, v1}, Lc0/u;-><init>(J)V

    move-object v3, v5

    move-object v4, v6

    move-object v5, v7

    move-object v6, v8

    move-object v7, v9

    move-object v8, v10

    filled-new-array/range {v2 .. v8}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const/high16 v0, -0x3c4c0000    # -360.0f

    sub-float/2addr v0, p0

    const/4 v1, 0x0

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v4

    const/high16 v0, 0x44250000    # 660.0f

    sub-float/2addr v0, p0

    const/high16 p0, 0x42f00000    # 120.0f

    invoke-static {v0, p0}, La/a;->P(FF)J

    move-result-wide v6

    new-instance p0, Lc0/C;

    const/4 v3, 0x0

    const/4 v8, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v8}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    return-object p0
.end method

.method public static final q0(II)I
    .locals 0

    shr-int/2addr p0, p1

    and-int/lit8 p0, p0, 0x1f

    return p0
.end method

.method public static r0(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "Connection"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Keep-Alive"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Proxy-Authenticate"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Proxy-Authorization"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "TE"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Trailers"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Transfer-Encoding"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Upgrade"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final s0(J)Z
    .locals 2

    const-wide v0, 0x7f8000007f800000L    # 1.404448428688076E306

    and-long/2addr p0, v0

    xor-long/2addr p0, v0

    const-wide v0, 0x100000001L

    sub-long v0, p0, v0

    not-long p0, p0

    and-long/2addr p0, v0

    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    and-long/2addr p0, v0

    const-wide/16 v0, 0x0

    cmp-long p0, p0, v0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final t0(J)Z
    .locals 2

    const-wide v0, 0x7fffffff7fffffffL

    and-long/2addr p0, v0

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p0, p0, v0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final u0(J)Z
    .locals 2

    const-wide v0, 0x7fffffff7fffffffL

    and-long/2addr p0, v0

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p0, p0, v0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final x0(Landroid/text/Spannable;JII)V
    .locals 2

    const-wide/16 v0, 0x10

    cmp-long v0, p1, v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/text/style/ForegroundColorSpan;

    invoke-static {p1, p2}, Lc0/p;->F(J)I

    move-result p1

    invoke-direct {v0, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    const/16 p1, 0x21

    invoke-interface {p0, v0, p3, p4, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_0
    return-void
.end method

.method public static final y0(Landroid/text/Spannable;JLP0/b;II)V
    .locals 6

    invoke-static {p1, p2}, LP0/m;->b(J)J

    move-result-wide v0

    const-wide v2, 0x100000000L

    invoke-static {v0, v1, v2, v3}, LP0/n;->a(JJ)Z

    move-result v2

    const/16 v3, 0x21

    if-eqz v2, :cond_0

    new-instance v0, Landroid/text/style/AbsoluteSizeSpan;

    invoke-interface {p3, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    invoke-static {p1}, LG2/a;->H(F)I

    move-result p1

    const/4 p2, 0x0

    invoke-direct {v0, p1, p2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    invoke-interface {p0, v0, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_0

    :cond_0
    const-wide v4, 0x200000000L

    invoke-static {v0, v1, v4, v5}, LP0/n;->a(JJ)Z

    move-result p3

    if-eqz p3, :cond_1

    new-instance p3, Landroid/text/style/RelativeSizeSpan;

    invoke-static {p1, p2}, LP0/m;->c(J)F

    move-result p1

    invoke-direct {p3, p1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    invoke-interface {p0, p3, p4, p5, v3}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static z0(LV/q;FLx/d;I)LV/q;
    .locals 9

    and-int/lit8 p3, p3, 0x4

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    int-to-float p3, v0

    invoke-static {p1, p3}, Ljava/lang/Float;->compare(FF)I

    move-result p3

    if-lez p3, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    move p3, v0

    :goto_0
    move v4, p3

    goto :goto_1

    :cond_1
    move v4, v0

    :goto_1
    sget-wide v7, Lc0/A;->a:J

    int-to-float p3, v0

    invoke-static {p1, p3}, Ljava/lang/Float;->compare(FF)I

    move-result p3

    if-gtz p3, :cond_2

    if-eqz v4, :cond_3

    :cond_2
    new-instance p3, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;

    move-object v1, p3

    move v2, p1

    move-object v3, p2

    move-wide v5, v7

    invoke-direct/range {v1 .. v8}, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;-><init>(FLc0/P;ZJJ)V

    invoke-interface {p0, p3}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    :cond_3
    return-object p0
.end method


# virtual methods
.method public A()F
    .locals 1

    invoke-virtual {p0}, La/a;->e0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public B(Ld3/Q;I)C
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->k()C

    move-result p1

    return p1
.end method

.method public C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->A()F

    move-result p1

    return p1
.end method

.method public D(I)I
    .locals 2

    invoke-virtual {p0, p1}, La/a;->v0(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0, p1}, La/a;->v0(I)I

    move-result v1

    if-ne v1, v0, :cond_1

    move p1, v0

    :cond_1
    return p1
.end method

.method public E()D
    .locals 1

    invoke-virtual {p0}, La/a;->e0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public F(I)I
    .locals 2

    invoke-virtual {p0, p1}, La/a;->w0(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0, p1}, La/a;->w0(I)I

    move-result v1

    if-ne v1, v0, :cond_1

    move p1, v0

    :cond_1
    return p1
.end method

.method public a(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lc3/a;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public b(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public abstract d()J
.end method

.method public e(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->g()Z

    move-result p1

    return p1
.end method

.method public e0()V
    .locals 3

    new-instance v0, LZ2/c;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " can\'t retrieve untyped values"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public f(Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;
    .locals 1

    const-string v0, "deserializer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1, p0}, Lkotlinx/serialization/KSerializer;->deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public g()Z
    .locals 1

    invoke-virtual {p0}, La/a;->e0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public h(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->z()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public i()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public j(Ld3/Q;I)D
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->E()D

    move-result-wide p1

    return-wide p1
.end method

.method public k()C
    .locals 1

    invoke-virtual {p0}, La/a;->e0()V

    const/4 v0, 0x0

    throw v0
.end method

.method public l(Ld3/Q;I)Lkotlinx/serialization/encoding/Decoder;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, Ld3/E;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    invoke-virtual {p0, p1}, La/a;->r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;

    move-result-object p1

    return-object p1
.end method

.method public n(I)I
    .locals 0

    invoke-virtual {p0, p1}, La/a;->w0(I)I

    move-result p1

    return p1
.end method

.method public o(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->d()J

    move-result-wide p1

    return-wide p1
.end method

.method public p(I)I
    .locals 0

    invoke-virtual {p0, p1}, La/a;->v0(I)I

    move-result p1

    return p1
.end method

.method public q(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "deserializer"

    invoke-static {p1, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p3}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-interface {p0}, Lkotlinx/serialization/encoding/Decoder;->i()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {p0, p3}, La/a;->f(Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public r(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public s(Ld3/Q;I)S
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->y()S

    move-result p1

    return p1
.end method

.method public t(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "deserializer"

    invoke-static {p1, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p3}, La/a;->f(Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public abstract u()I
.end method

.method public v(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->u()I

    move-result p1

    return p1
.end method

.method public abstract v0(I)I
.end method

.method public abstract w()B
.end method

.method public abstract w0(I)I
.end method

.method public x(Ld3/Q;I)B
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, La/a;->w()B

    move-result p1

    return p1
.end method

.method public abstract y()S
.end method

.method public z()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, La/a;->e0()V

    const/4 v0, 0x0

    throw v0
.end method
