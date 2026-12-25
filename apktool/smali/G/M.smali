.class public abstract LG/M;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LJ/W;->i:LJ/W;

    sget-object v1, LG/g;->n:LG/g;

    new-instance v2, LJ/z;

    invoke-direct {v2, v0, v1}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, LG/M;->a:LJ/z;

    return-void
.end method

.method public static final a(LD0/J;LR/a;LJ/p;I)V
    .locals 6

    const v0, -0x1b6f9f5f

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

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

    goto :goto_5

    :cond_5
    :goto_3
    sget-object v1, LG/M;->a:LJ/z;

    invoke-virtual {p2, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD0/J;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p0, :cond_7

    sget-object v3, LD0/J;->d:LD0/J;

    invoke-virtual {p0, v3}, LD0/J;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_4

    :cond_6
    new-instance v3, LD0/J;

    iget-object v4, v2, LD0/J;->a:LD0/B;

    iget-object v5, p0, LD0/J;->a:LD0/B;

    invoke-virtual {v4, v5}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v4

    iget-object v2, v2, LD0/J;->b:LD0/t;

    iget-object v5, p0, LD0/J;->b:LD0/t;

    invoke-virtual {v2, v5}, LD0/t;->a(LD0/t;)LD0/t;

    move-result-object v2

    invoke-direct {v3, v4, v2}, LD0/J;-><init>(LD0/B;LD0/t;)V

    move-object v2, v3

    :cond_7
    :goto_4
    invoke-virtual {v1, v2}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v1

    and-int/lit8 v0, v0, 0x70

    const/16 v2, 0x8

    or-int/2addr v0, v2

    invoke-static {v1, p1, p2, v0}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :goto_5
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, LC/Q;

    const/4 v1, 0x1

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V
    .locals 33

    move-object/from16 v0, p21

    move/from16 v14, p22

    move/from16 v15, p23

    move/from16 v13, p24

    const v1, -0x7a7e7926

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v14, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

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
    move-object/from16 v1, p0

    move v2, v14

    :goto_1
    and-int/lit8 v3, v13, 0x2

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x30

    :cond_2
    move-object/from16 v6, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v6, v14, 0x30

    if-nez v6, :cond_2

    move-object/from16 v6, p1

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x20

    goto :goto_2

    :cond_4
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v2, v7

    :goto_3
    and-int/lit8 v7, v13, 0x4

    if-eqz v7, :cond_6

    or-int/lit16 v2, v2, 0x180

    :cond_5
    move-wide/from16 v8, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v8, v14, 0x180

    if-nez v8, :cond_5

    move-wide/from16 v8, p2

    invoke-virtual {v0, v8, v9}, LJ/p;->f(J)Z

    move-result v10

    if-eqz v10, :cond_7

    const/16 v10, 0x100

    goto :goto_4

    :cond_7
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v2, v10

    :goto_5
    and-int/lit8 v10, v13, 0x8

    if-eqz v10, :cond_8

    or-int/lit16 v2, v2, 0xc00

    move-wide/from16 v5, p4

    goto :goto_7

    :cond_8
    and-int/lit16 v4, v14, 0xc00

    move-wide/from16 v5, p4

    if-nez v4, :cond_a

    invoke-virtual {v0, v5, v6}, LJ/p;->f(J)Z

    move-result v17

    if-eqz v17, :cond_9

    const/16 v17, 0x800

    goto :goto_6

    :cond_9
    const/16 v17, 0x400

    :goto_6
    or-int v2, v2, v17

    :cond_a
    :goto_7
    or-int/lit16 v4, v2, 0x6000

    and-int/lit8 v18, v13, 0x20

    const v19, 0x36000

    const/high16 v20, 0x10000

    if-eqz v18, :cond_c

    or-int v4, v2, v19

    :cond_b
    move-object/from16 v2, p7

    goto :goto_9

    :cond_c
    const/high16 v2, 0x30000

    and-int/2addr v2, v14

    if-nez v2, :cond_b

    move-object/from16 v2, p7

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_d

    const/high16 v21, 0x20000

    goto :goto_8

    :cond_d
    move/from16 v21, v20

    :goto_8
    or-int v4, v4, v21

    :goto_9
    const/high16 v21, 0x180000

    or-int v22, v4, v21

    and-int/lit16 v11, v13, 0x80

    if-eqz v11, :cond_e

    const/high16 v22, 0xd80000

    or-int v22, v4, v22

    move-wide/from16 v12, p9

    goto :goto_b

    :cond_e
    const/high16 v4, 0xc00000

    and-int/2addr v4, v14

    move-wide/from16 v12, p9

    if-nez v4, :cond_10

    invoke-virtual {v0, v12, v13}, LJ/p;->f(J)Z

    move-result v24

    if-eqz v24, :cond_f

    const/high16 v24, 0x800000

    goto :goto_a

    :cond_f
    const/high16 v24, 0x400000

    :goto_a
    or-int v22, v22, v24

    :cond_10
    :goto_b
    const/high16 v24, 0x6000000

    or-int v24, v22, v24

    move/from16 v13, p24

    and-int/lit16 v12, v13, 0x200

    if-eqz v12, :cond_11

    const/high16 v24, 0x36000000

    or-int v24, v22, v24

    move-object/from16 v4, p12

    goto :goto_d

    :cond_11
    const/high16 v22, 0x30000000

    and-int v22, v14, v22

    move-object/from16 v4, p12

    if-nez v22, :cond_13

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_12

    const/high16 v25, 0x20000000

    goto :goto_c

    :cond_12
    const/high16 v25, 0x10000000

    :goto_c
    or-int v24, v24, v25

    :cond_13
    :goto_d
    or-int/lit8 v25, v15, 0x6

    and-int/lit16 v1, v13, 0x800

    if-eqz v1, :cond_15

    or-int/lit8 v25, v15, 0x36

    :cond_14
    :goto_e
    move/from16 v2, v25

    goto :goto_10

    :cond_15
    and-int/lit8 v26, v15, 0x30

    move/from16 v2, p15

    if-nez v26, :cond_14

    invoke-virtual {v0, v2}, LJ/p;->e(I)Z

    move-result v26

    if-eqz v26, :cond_16

    const/16 v16, 0x20

    goto :goto_f

    :cond_16
    const/16 v16, 0x10

    :goto_f
    or-int v25, v25, v16

    goto :goto_e

    :goto_10
    or-int/lit16 v4, v2, 0x180

    and-int/lit16 v5, v13, 0x2000

    if-eqz v5, :cond_18

    or-int/lit16 v4, v2, 0xd80

    :cond_17
    move/from16 v2, p17

    goto :goto_12

    :cond_18
    and-int/lit16 v2, v15, 0xc00

    if-nez v2, :cond_17

    move/from16 v2, p17

    invoke-virtual {v0, v2}, LJ/p;->e(I)Z

    move-result v6

    if-eqz v6, :cond_19

    const/16 v23, 0x800

    goto :goto_11

    :cond_19
    const/16 v23, 0x400

    :goto_11
    or-int v4, v4, v23

    :goto_12
    or-int v4, v4, v19

    and-int v6, v15, v21

    if-nez v6, :cond_1c

    and-int v6, v13, v20

    if-nez v6, :cond_1a

    move-object/from16 v6, p20

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_1b

    const/high16 v16, 0x100000

    goto :goto_13

    :cond_1a
    move-object/from16 v6, p20

    :cond_1b
    const/high16 v16, 0x80000

    :goto_13
    or-int v4, v4, v16

    goto :goto_14

    :cond_1c
    move-object/from16 v6, p20

    :goto_14
    const v16, 0x12492493

    and-int v2, v24, v16

    const v6, 0x12492492

    if-ne v2, v6, :cond_1e

    const v2, 0x92493

    and-int/2addr v2, v4

    const v6, 0x92492

    if-ne v2, v6, :cond_1e

    invoke-virtual/range {p21 .. p21}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_1d

    goto :goto_15

    :cond_1d
    invoke-virtual/range {p21 .. p21}, LJ/p;->Q()V

    move-object/from16 v2, p1

    move-wide/from16 v5, p4

    move-object/from16 v7, p6

    move-wide/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-wide/from16 v21, p13

    move/from16 v16, p15

    move/from16 v17, p16

    move/from16 v18, p17

    move/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v23, p20

    move-wide v3, v8

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    goto/16 :goto_25

    :cond_1e
    :goto_15
    invoke-virtual/range {p21 .. p21}, LJ/p;->S()V

    and-int/lit8 v2, v14, 0x1

    const v6, -0x380001

    if-eqz v2, :cond_21

    invoke-virtual/range {p21 .. p21}, LJ/p;->A()Z

    move-result v2

    if-eqz v2, :cond_1f

    goto :goto_16

    :cond_1f
    invoke-virtual/range {p21 .. p21}, LJ/p;->Q()V

    and-int v1, v13, v20

    if-eqz v1, :cond_20

    and-int/2addr v4, v6

    :cond_20
    move-object/from16 v2, p1

    move-object/from16 v1, p6

    move-object/from16 v16, p7

    move-object/from16 v3, p8

    move-wide/from16 v17, p9

    move-object/from16 v11, p12

    move-wide/from16 v21, p13

    move/from16 v5, p15

    move/from16 v12, p16

    move/from16 v6, p17

    move/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v23, p20

    move/from16 v25, v4

    move-wide v7, v8

    move-wide/from16 v9, p4

    move-object/from16 v4, p11

    goto/16 :goto_20

    :cond_21
    :goto_16
    if-eqz v3, :cond_22

    sget-object v2, LV/n;->a:LV/n;

    goto :goto_17

    :cond_22
    move-object/from16 v2, p1

    :goto_17
    if-eqz v7, :cond_23

    sget-wide v7, Lc0/u;->h:J

    goto :goto_18

    :cond_23
    move-wide v7, v8

    :goto_18
    if-eqz v10, :cond_24

    sget-wide v9, LP0/m;->c:J

    goto :goto_19

    :cond_24
    move-wide/from16 v9, p4

    :goto_19
    if-eqz v18, :cond_25

    const/16 v16, 0x0

    goto :goto_1a

    :cond_25
    move-object/from16 v16, p7

    :goto_1a
    if-eqz v11, :cond_26

    sget-wide v17, LP0/m;->c:J

    goto :goto_1b

    :cond_26
    move-wide/from16 v17, p9

    :goto_1b
    if-eqz v12, :cond_27

    const/4 v11, 0x0

    goto :goto_1c

    :cond_27
    move-object/from16 v11, p12

    :goto_1c
    sget-wide v21, LP0/m;->c:J

    const/4 v12, 0x1

    if-eqz v1, :cond_28

    move v1, v12

    goto :goto_1d

    :cond_28
    move/from16 v1, p15

    :goto_1d
    if-eqz v5, :cond_29

    const v5, 0x7fffffff

    goto :goto_1e

    :cond_29
    move/from16 v5, p17

    :goto_1e
    and-int v19, v13, v20

    if-eqz v19, :cond_2a

    sget-object v3, LG/M;->a:LJ/z;

    invoke-virtual {v0, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD0/J;

    and-int/2addr v4, v6

    move-object/from16 v23, v3

    :goto_1f
    move/from16 v25, v4

    move v6, v5

    move/from16 v19, v12

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v20, 0x0

    move v5, v1

    const/4 v1, 0x0

    goto :goto_20

    :cond_2a
    move-object/from16 v23, p20

    goto :goto_1f

    :goto_20
    invoke-virtual/range {p21 .. p21}, LJ/p;->r()V

    const v13, -0x6cf36ecd

    invoke-virtual {v0, v13}, LJ/p;->V(I)V

    const-wide/16 v26, 0x10

    cmp-long v13, v7, v26

    move-wide/from16 p16, v7

    if-eqz v13, :cond_2b

    move-wide/from16 v28, p16

    const/4 v7, 0x0

    goto :goto_23

    :cond_2b
    const v8, -0x6cf36bc8

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual/range {v23 .. v23}, LD0/J;->c()J

    move-result-wide v28

    cmp-long v8, v28, v26

    if-eqz v8, :cond_2c

    :goto_21
    const/4 v7, 0x0

    goto :goto_22

    :cond_2c
    sget-object v8, LG/j;->a:LJ/z;

    invoke-virtual {v0, v8}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lc0/u;

    iget-wide v7, v8, Lc0/u;->a:J

    move-wide/from16 v28, v7

    goto :goto_21

    :goto_22
    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    :goto_23
    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    if-eqz v11, :cond_2d

    iget v7, v11, LO0/g;->a:I

    goto :goto_24

    :cond_2d
    const/high16 v7, -0x80000000

    :goto_24
    const v8, 0xfd6f50

    move-object/from16 p1, v23

    move-wide/from16 p2, v28

    move-wide/from16 p4, v9

    move-object/from16 p6, v16

    move-object/from16 p7, v1

    move-object/from16 p8, v3

    move-wide/from16 p9, v17

    move-object/from16 p11, v4

    move/from16 p12, v7

    move-wide/from16 p13, v21

    move/from16 p15, v8

    invoke-static/range {p1 .. p15}, LD0/J;->e(LD0/J;JJLI0/y;LI0/s;LI0/l;JLO0/h;IJI)LD0/J;

    move-result-object v7

    and-int/lit8 v8, v24, 0x7e

    shr-int/lit8 v13, v25, 0x6

    and-int/lit16 v13, v13, 0x1c00

    or-int/2addr v8, v13

    shl-int/lit8 v13, v25, 0x9

    const v24, 0xe000

    and-int v24, v13, v24

    or-int v8, v8, v24

    const/high16 v24, 0x70000

    and-int v24, v13, v24

    or-int v8, v8, v24

    const/high16 v24, 0x380000

    and-int v24, v13, v24

    or-int v8, v8, v24

    const/high16 v24, 0x1c00000

    and-int v13, v13, v24

    or-int/2addr v8, v13

    const/16 v13, 0x100

    const/16 v24, 0x0

    move-object/from16 p1, p0

    move-object/from16 p2, v2

    move-object/from16 p3, v7

    move-object/from16 p4, v20

    move/from16 p5, v5

    move/from16 p6, v12

    move/from16 p7, v6

    move/from16 p8, v19

    move-object/from16 p9, v24

    move-object/from16 p10, p21

    move/from16 p11, v8

    move/from16 p12, v13

    invoke-static/range {p1 .. p12}, Ly/X;->b(Ljava/lang/String;LV/q;LD0/J;LD2/c;IZIILA/G;LJ/p;II)V

    move-object v7, v1

    move-object v13, v11

    move-object/from16 v8, v16

    move/from16 v16, v5

    move-wide/from16 v31, v9

    move-object v9, v3

    move-wide/from16 v10, v17

    move/from16 v18, v6

    move-wide/from16 v5, v31

    move/from16 v17, v12

    move-object v12, v4

    move-wide/from16 v3, p16

    :goto_25
    invoke-virtual/range {p21 .. p21}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_2e

    new-instance v0, LG/K;

    move-object/from16 p1, v0

    move-object/from16 v30, v1

    move-object/from16 v1, p0

    move-wide/from16 v14, v21

    move-object/from16 v21, v23

    move/from16 v22, p22

    move/from16 v23, p23

    move/from16 v24, p24

    invoke-direct/range {v0 .. v24}, LG/K;-><init>(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;III)V

    move-object/from16 v1, p1

    move-object/from16 v0, v30

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_2e
    return-void
.end method

.method public static final c(LD0/g;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILjava/util/Map;LD2/c;LD0/J;LJ/p;II)V
    .locals 32

    move-wide/from16 v3, p2

    move-object/from16 v0, p22

    move/from16 v14, p23

    const v1, 0x78d1974c

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v14, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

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
    move-object/from16 v1, p0

    move v2, v14

    :goto_1
    or-int/lit8 v2, v2, 0x30

    and-int/lit16 v5, v14, 0x180

    if-nez v5, :cond_3

    invoke-virtual {v0, v3, v4}, LJ/p;->f(J)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v2, v5

    :cond_3
    const v5, 0x36db6c00

    or-int/2addr v2, v5

    const v5, 0x1b6db6

    or-int v5, p24, v5

    const/high16 v6, 0xc00000

    and-int v6, p24, v6

    move-object/from16 v15, p21

    if-nez v6, :cond_5

    invoke-virtual {v0, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/high16 v6, 0x800000

    goto :goto_3

    :cond_4
    const/high16 v6, 0x400000

    :goto_3
    or-int/2addr v5, v6

    :cond_5
    const v6, 0x12492493

    and-int/2addr v6, v2

    const v7, 0x12492492

    if-ne v6, v7, :cond_7

    const v6, 0x492493

    and-int/2addr v6, v5

    const v7, 0x492492

    if-ne v6, v7, :cond_7

    invoke-virtual/range {p22 .. p22}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p22 .. p22}, LJ/p;->Q()V

    move-object/from16 v2, p1

    move-wide/from16 v5, p4

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-wide/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-wide/from16 v18, p13

    move/from16 v16, p15

    move/from16 v17, p16

    move/from16 v22, p17

    move/from16 v23, p18

    move-object/from16 v20, p19

    move-object/from16 v21, p20

    goto/16 :goto_b

    :cond_7
    :goto_4
    invoke-virtual/range {p22 .. p22}, LJ/p;->S()V

    and-int/lit8 v6, v14, 0x1

    if-eqz v6, :cond_9

    invoke-virtual/range {p22 .. p22}, LJ/p;->A()Z

    move-result v6

    if-eqz v6, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p22 .. p22}, LJ/p;->Q()V

    move-object/from16 v6, p1

    move-wide/from16 v7, p4

    move-object/from16 v12, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-wide/from16 v16, p9

    move-object/from16 v11, p11

    move-object/from16 v13, p12

    move-wide/from16 v18, p13

    move/from16 v20, p15

    move/from16 v21, p16

    move/from16 v22, p17

    move/from16 v23, p18

    move-object/from16 v24, p19

    move-object/from16 v25, p20

    goto :goto_6

    :cond_9
    :goto_5
    sget-object v6, LV/n;->a:LV/n;

    sget-wide v7, LP0/m;->c:J

    sget-object v9, Lr2/u;->d:Lr2/u;

    sget-object v10, LG/G;->g:LG/G;

    const/4 v11, 0x1

    const/4 v12, 0x0

    const v13, 0x7fffffff

    move-wide/from16 v16, v7

    move-wide/from16 v18, v16

    move-object/from16 v24, v9

    move-object/from16 v25, v10

    move/from16 v20, v11

    move/from16 v21, v20

    move/from16 v23, v21

    move-object v9, v12

    move-object v10, v9

    move-object v11, v10

    move/from16 v22, v13

    move-object v13, v11

    :goto_6
    invoke-virtual/range {p22 .. p22}, LJ/p;->r()V

    const v1, -0x6cf073ad

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const-wide/16 v26, 0x10

    cmp-long v1, v3, v26

    if-eqz v1, :cond_a

    move-wide/from16 v28, p2

    const/4 v1, 0x0

    goto :goto_9

    :cond_a
    const v1, -0x6cf070a8

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p21 .. p21}, LD0/J;->c()J

    move-result-wide v28

    cmp-long v1, v28, v26

    if-eqz v1, :cond_b

    :goto_7
    const/4 v1, 0x0

    goto :goto_8

    :cond_b
    sget-object v1, LG/j;->a:LJ/z;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc0/u;

    iget-wide v3, v1, Lc0/u;->a:J

    move-wide/from16 v28, v3

    goto :goto_7

    :goto_8
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_9
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    if-eqz v13, :cond_c

    iget v1, v13, LO0/g;->a:I

    goto :goto_a

    :cond_c
    const/high16 v1, -0x80000000

    :goto_a
    const v3, 0xfd6f50

    move-object/from16 p4, p21

    move-wide/from16 p5, v28

    move-wide/from16 p7, v7

    move-object/from16 p9, v9

    move-object/from16 p10, v12

    move-object/from16 p11, v10

    move-wide/from16 p12, v16

    move-object/from16 p14, v11

    move/from16 p15, v1

    move-wide/from16 p16, v18

    move/from16 p18, v3

    invoke-static/range {p4 .. p18}, LD0/J;->e(LD0/J;JJLI0/y;LI0/s;LI0/l;JLO0/h;IJI)LD0/J;

    move-result-object v1

    and-int/lit8 v2, v2, 0x7e

    shr-int/lit8 v3, v5, 0x9

    and-int/lit16 v3, v3, 0x1c00

    or-int/2addr v2, v3

    shl-int/lit8 v3, v5, 0x9

    const v4, 0xe000

    and-int/2addr v4, v3

    or-int/2addr v2, v4

    const/high16 v4, 0x70000

    and-int/2addr v4, v3

    or-int/2addr v2, v4

    const/high16 v4, 0x380000

    and-int/2addr v4, v3

    or-int/2addr v2, v4

    const/high16 v4, 0x1c00000

    and-int/2addr v4, v3

    or-int/2addr v2, v4

    const/high16 v4, 0xe000000

    and-int/2addr v3, v4

    or-int/2addr v2, v3

    const/4 v3, 0x0

    move-object/from16 p4, p0

    move-object/from16 p5, v6

    move-object/from16 p6, v1

    move-object/from16 p7, v25

    move/from16 p8, v20

    move/from16 p9, v21

    move/from16 p10, v22

    move/from16 p11, v23

    move-object/from16 p12, v24

    move-object/from16 p13, v3

    move-object/from16 p14, p22

    move/from16 p15, v2

    invoke-static/range {p4 .. p15}, Ly/X;->a(LD0/g;LV/q;LD0/J;LD2/c;IZIILjava/util/Map;LA/G;LJ/p;I)V

    move-object v2, v6

    move-wide v5, v7

    move-object v8, v9

    move-object v9, v10

    move-object v7, v12

    move-object v12, v11

    move-wide/from16 v10, v16

    move/from16 v16, v20

    move/from16 v17, v21

    move-object/from16 v20, v24

    move-object/from16 v21, v25

    :goto_b
    invoke-virtual/range {p22 .. p22}, LJ/p;->u()LJ/s0;

    move-result-object v3

    if-eqz v3, :cond_d

    new-instance v4, LG/L;

    move-object v0, v4

    move-object/from16 v1, p0

    move-object/from16 v30, v3

    move-object/from16 v31, v4

    move-wide/from16 v3, p2

    move-wide/from16 v14, v18

    move/from16 v18, v22

    move/from16 v19, v23

    move-object/from16 v22, p21

    move/from16 v23, p23

    move/from16 v24, p24

    invoke-direct/range {v0 .. v24}, LG/L;-><init>(LD0/g;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILjava/util/Map;LD2/c;LD0/J;II)V

    move-object/from16 v0, v30

    move-object/from16 v1, v31

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_d
    return-void
.end method
