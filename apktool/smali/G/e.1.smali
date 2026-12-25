.class public abstract LG/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LS0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LS0/x;

    const/16 v1, 0xe

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, LS0/x;-><init>(ZI)V

    sput-object v0, LG/e;->a:LS0/x;

    return-void
.end method

.method public static final a(ZLD2/a;LV/q;JLp/C0;LS0/x;Lc0/P;JFFLR/a;LJ/p;II)V
    .locals 28

    move-object/from16 v0, p13

    move/from16 v14, p14

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x6

    const v4, 0x55597dec

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v14, 0x6

    if-nez v4, :cond_1

    move/from16 v4, p0

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v14

    goto :goto_1

    :cond_1
    move/from16 v4, p0

    move v5, v14

    :goto_1
    and-int/lit8 v6, v14, 0x30

    const/16 v7, 0x20

    const/16 v8, 0x10

    if-nez v6, :cond_3

    move-object/from16 v6, p1

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2

    move v9, v7

    goto :goto_2

    :cond_2
    move v9, v8

    :goto_2
    or-int/2addr v5, v9

    goto :goto_3

    :cond_3
    move-object/from16 v6, p1

    :goto_3
    or-int/lit16 v9, v5, 0xd80

    and-int/lit16 v10, v14, 0x6000

    if-nez v10, :cond_4

    or-int/lit16 v9, v5, 0x2d80

    :cond_4
    const/high16 v5, 0x30000

    or-int/2addr v5, v9

    const/high16 v10, 0x180000

    and-int/2addr v10, v14

    if-nez v10, :cond_5

    const/high16 v5, 0xb0000

    or-int/2addr v5, v9

    :cond_5
    const/high16 v9, 0xc00000

    and-int/2addr v9, v14

    if-nez v9, :cond_6

    const/high16 v9, 0x400000

    or-int/2addr v5, v9

    :cond_6
    const/high16 v9, 0x36000000

    or-int/2addr v5, v9

    or-int/lit8 v9, p15, 0x6

    and-int/lit8 v10, p15, 0x30

    move-object/from16 v13, p12

    if-nez v10, :cond_8

    invoke-virtual {v0, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    move v8, v7

    :cond_7
    or-int/2addr v9, v8

    :cond_8
    const v8, 0x12492493

    and-int/2addr v8, v5

    const v10, 0x12492492

    if-ne v8, v10, :cond_a

    and-int/lit8 v8, v9, 0x13

    const/16 v9, 0x12

    if-ne v8, v9, :cond_a

    invoke-virtual/range {p13 .. p13}, LJ/p;->C()Z

    move-result v8

    if-nez v8, :cond_9

    goto :goto_4

    :cond_9
    invoke-virtual/range {p13 .. p13}, LJ/p;->Q()V

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move/from16 v12, p11

    goto/16 :goto_d

    :cond_a
    :goto_4
    invoke-virtual/range {p13 .. p13}, LJ/p;->S()V

    and-int/lit8 v8, v14, 0x1

    const v9, -0x1f8e001

    if-eqz v8, :cond_c

    invoke-virtual/range {p13 .. p13}, LJ/p;->A()Z

    move-result v8

    if-eqz v8, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual/range {p13 .. p13}, LJ/p;->Q()V

    and-int v3, v5, v9

    move-object/from16 v8, p2

    move-wide/from16 v1, p3

    move-object/from16 v7, p5

    move-object/from16 v5, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move/from16 v12, p11

    move v4, v3

    move-object/from16 v3, p6

    goto/16 :goto_8

    :cond_c
    :goto_5
    sget-object v8, LV/n;->a:LV/n;

    int-to-float v10, v1

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v11

    int-to-long v11, v11

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v1, v10

    shl-long v10, v11, v7

    const-wide v17, 0xffffffffL

    and-long v1, v1, v17

    or-long/2addr v1, v10

    invoke-static/range {p13 .. p13}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v7

    sget-object v10, LG/e;->a:LS0/x;

    sget v11, LG/r;->a:F

    sget v11, LI/f;->b:I

    sget-object v12, LG/F;->a:LJ/Y0;

    invoke-virtual {v0, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LG/E;

    invoke-static {v11}, Lo/j;->b(I)I

    move-result v11

    packed-switch v11, :pswitch_data_0

    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :pswitch_0
    iget-object v3, v12, LG/E;->b:Lx/d;

    :goto_6
    move-object/from16 p2, v10

    goto :goto_7

    :pswitch_1
    sget-object v3, Lc0/p;->a:LI0/E;

    goto :goto_6

    :pswitch_2
    iget-object v3, v12, LG/E;->c:Lx/d;

    goto :goto_6

    :pswitch_3
    iget-object v3, v12, LG/E;->d:Lx/d;

    invoke-static {v3}, LG/F;->a(Lx/d;)Lx/d;

    move-result-object v3

    goto :goto_6

    :pswitch_4
    iget-object v11, v12, LG/E;->d:Lx/d;

    move-object/from16 p2, v10

    const-wide/16 v9, 0x0

    double-to-float v9, v9

    new-instance v10, Lx/b;

    invoke-direct {v10, v9}, Lx/b;-><init>(F)V

    new-instance v12, Lx/b;

    invoke-direct {v12, v9}, Lx/b;-><init>(F)V

    const/4 v9, 0x0

    invoke-static {v11, v10, v9, v12, v3}, Lx/d;->a(Lx/d;Lx/b;Lx/b;Lx/b;I)Lx/d;

    move-result-object v3

    goto :goto_7

    :pswitch_5
    move-object/from16 p2, v10

    iget-object v3, v12, LG/E;->d:Lx/d;

    goto :goto_7

    :pswitch_6
    move-object/from16 p2, v10

    sget-object v3, Lx/e;->a:Lx/d;

    goto :goto_7

    :pswitch_7
    move-object/from16 p2, v10

    iget-object v3, v12, LG/E;->a:Lx/d;

    invoke-static {v3}, LG/F;->a(Lx/d;)Lx/d;

    move-result-object v3

    goto :goto_7

    :pswitch_8
    move-object/from16 p2, v10

    iget-object v3, v12, LG/E;->a:Lx/d;

    goto :goto_7

    :pswitch_9
    move-object/from16 p2, v10

    iget-object v3, v12, LG/E;->e:Lx/d;

    invoke-static {v3}, LG/F;->a(Lx/d;)Lx/d;

    move-result-object v3

    goto :goto_7

    :pswitch_a
    move-object/from16 p2, v10

    iget-object v3, v12, LG/E;->e:Lx/d;

    :goto_7
    sget-object v9, LG/h;->a:LJ/Y0;

    invoke-virtual {v0, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LG/f;

    const/16 v10, 0x25

    invoke-static {v9, v10}, LG/h;->a(LG/f;I)J

    move-result-wide v9

    const v11, -0x1f8e001

    and-int/2addr v5, v11

    sget v11, LG/r;->a:F

    sget v12, LG/r;->b:F

    move v4, v5

    move-object v5, v3

    move-object/from16 v3, p2

    :goto_8
    invoke-virtual/range {p13 .. p13}, LJ/p;->r()V

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v15, v6, :cond_d

    new-instance v15, Lo/M;

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v15, v13}, Lo/M;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v13, v15

    check-cast v13, Lo/M;

    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    iget-object v14, v13, Lo/M;->c:LJ/j0;

    invoke-virtual {v14, v15}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v14, v13, Lo/M;->b:LJ/j0;

    invoke-virtual {v14}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-nez v14, :cond_f

    iget-object v14, v13, Lo/M;->c:LJ/j0;

    invoke-virtual {v14}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-eqz v14, :cond_e

    goto :goto_9

    :cond_e
    move-object/from16 p9, v3

    goto/16 :goto_c

    :cond_f
    :goto_9
    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v6, :cond_10

    sget-wide v14, Lc0/U;->b:J

    move-object/from16 p9, v3

    new-instance v3, Lc0/U;

    invoke-direct {v3, v14, v15}, Lc0/U;-><init>(J)V

    sget-object v14, LJ/W;->i:LJ/W;

    invoke-static {v3, v14}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v14

    invoke-virtual {v0, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_a

    :cond_10
    move-object/from16 p9, v3

    :goto_a
    move-object v3, v14

    check-cast v3, LJ/c0;

    sget-object v14, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v0, v14}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LP0/b;

    and-int/lit16 v15, v4, 0x1c00

    move/from16 p3, v4

    const/16 v4, 0x800

    if-ne v15, v4, :cond_11

    const/16 v16, 0x1

    goto :goto_b

    :cond_11
    const/16 v16, 0x0

    :goto_b
    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int v4, v16, v4

    invoke-virtual/range {p13 .. p13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v4, :cond_12

    if-ne v15, v6, :cond_13

    :cond_12
    new-instance v15, LH/d;

    new-instance v4, LG/c;

    const/4 v6, 0x0

    invoke-direct {v4, v3, v6}, LG/c;-><init>(LJ/c0;I)V

    invoke-direct {v15, v1, v2, v14, v4}, LH/d;-><init>(JLP0/b;LG/c;)V

    invoke-virtual {v0, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object v4, v15

    check-cast v4, LH/d;

    new-instance v6, LG/a;

    move-object v15, v6

    move-object/from16 v16, v8

    move-object/from16 v17, v13

    move-object/from16 v18, v3

    move-object/from16 v19, v7

    move-object/from16 v20, v5

    move-wide/from16 v21, v9

    move/from16 v23, v11

    move/from16 v24, v12

    move-object/from16 v25, p12

    invoke-direct/range {v15 .. v25}, LG/a;-><init>(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;)V

    const v3, 0x7ec6f865

    invoke-static {v3, v6, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v3

    and-int/lit8 v6, p3, 0x70

    or-int/lit16 v6, v6, 0xc00

    shr-int/lit8 v13, p3, 0x9

    and-int/lit16 v13, v13, 0x380

    or-int/2addr v6, v13

    const/4 v13, 0x0

    move-object/from16 p2, v4

    move-object/from16 p3, p1

    move-object/from16 p4, p9

    move-object/from16 p5, v3

    move-object/from16 p6, p13

    move/from16 p7, v6

    move/from16 p8, v13

    invoke-static/range {p2 .. p8}, LS0/k;->a(LS0/w;LD2/a;LS0/x;LR/a;LJ/p;II)V

    :goto_c
    move-object v6, v7

    move-object v3, v8

    move-object/from16 v7, p9

    move-object v8, v5

    move-wide v4, v1

    :goto_d
    invoke-virtual/range {p13 .. p13}, LJ/p;->u()LJ/s0;

    move-result-object v15

    if-eqz v15, :cond_14

    new-instance v14, LG/b;

    move-object v0, v14

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v13, p12

    move-object/from16 v26, v14

    move/from16 v14, p14

    move-object/from16 v27, v15

    move/from16 v15, p15

    invoke-direct/range {v0 .. v15}, LG/b;-><init>(ZLD2/a;LV/q;JLp/C0;LS0/x;Lc0/P;JFFLR/a;II)V

    move-object/from16 v1, v26

    move-object/from16 v0, v27

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_14
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V
    .locals 27

    move-object/from16 v11, p9

    const/4 v0, 0x1

    const v1, 0x6cdbbe60

    invoke-virtual {v11, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, p10, 0x6

    move-object/from16 v12, p0

    if-nez v1, :cond_1

    invoke-virtual {v11, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int v1, p10, v1

    goto :goto_1

    :cond_1
    move/from16 v1, p10

    :goto_1
    and-int/lit8 v2, p10, 0x30

    move-object/from16 v13, p1

    if-nez v2, :cond_3

    invoke-virtual {v11, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    const v2, 0x36d80

    or-int/2addr v2, v1

    const/high16 v3, 0x180000

    and-int v3, p10, v3

    if-nez v3, :cond_4

    const v2, 0xb6d80

    or-int/2addr v2, v1

    :cond_4
    const/high16 v1, 0x6c00000

    or-int/2addr v1, v2

    const v2, 0x2492493

    and-int/2addr v2, v1

    const v3, 0x2492492

    if-ne v2, v3, :cond_6

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    goto/16 :goto_6

    :cond_6
    :goto_3
    invoke-virtual/range {p9 .. p9}, LJ/p;->S()V

    and-int/lit8 v2, p10, 0x1

    const v3, -0x380001

    if-eqz v2, :cond_8

    invoke-virtual/range {p9 .. p9}, LJ/p;->A()Z

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    and-int v0, v1, v3

    move-object/from16 v14, p2

    move-object/from16 v15, p3

    move-object/from16 v16, p4

    move/from16 v17, p5

    move-object/from16 v18, p6

    move-object/from16 v19, p7

    move-object/from16 v20, p8

    goto :goto_5

    :cond_8
    :goto_4
    sget-object v2, LV/n;->a:LV/n;

    sget v4, LG/r;->a:F

    sget-object v4, LG/h;->a:LJ/Y0;

    invoke-virtual {v11, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LG/f;

    iget-object v5, v4, LG/f;->K:LG/s;

    if-nez v5, :cond_9

    new-instance v5, LG/s;

    sget v6, LI/e;->i:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v15

    sget v6, LI/e;->j:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v17

    sget v6, LI/e;->k:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v19

    sget v6, LI/e;->f:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v6

    sget v8, LI/e;->a:F

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v21

    sget v6, LI/e;->g:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v6

    sget v8, LI/e;->b:F

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v23

    sget v6, LI/e;->h:I

    invoke-static {v4, v6}, LG/h;->a(LG/f;I)J

    move-result-wide v6

    sget v8, LI/e;->c:F

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v25

    move-object v14, v5

    invoke-direct/range {v14 .. v26}, LG/s;-><init>(JJJJJJ)V

    iput-object v5, v4, LG/f;->K:LG/s;

    :cond_9
    and-int/2addr v1, v3

    sget-object v3, LG/r;->c:Lt/Z;

    const/4 v4, 0x0

    move/from16 v17, v0

    move v0, v1

    move-object v14, v2

    move-object/from16 v19, v3

    move-object v15, v4

    move-object/from16 v16, v15

    move-object/from16 v20, v16

    move-object/from16 v18, v5

    :goto_5
    invoke-virtual/range {p9 .. p9}, LJ/p;->r()V

    const v1, 0xffffffe

    and-int v10, v0, v1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v2, v14

    move-object v3, v15

    move-object/from16 v4, v16

    move/from16 v5, v17

    move-object/from16 v6, v18

    move-object/from16 v7, v19

    move-object/from16 v8, v20

    move-object/from16 v9, p9

    invoke-static/range {v0 .. v10}, LG/y;->b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V

    move-object v3, v14

    move-object v4, v15

    move-object/from16 v5, v16

    move/from16 v6, v17

    move-object/from16 v7, v18

    move-object/from16 v8, v19

    move-object/from16 v9, v20

    :goto_6
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v14

    if-eqz v14, :cond_a

    new-instance v15, LG/d;

    const/4 v11, 0x0

    move-object v0, v15

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v10, p10

    invoke-direct/range {v0 .. v11}, LG/d;-><init>(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;II)V

    iput-object v15, v14, LJ/s0;->d:LD2/e;

    :cond_a
    return-void
.end method
