.class public abstract LG/q;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LG/g;->i:LG/g;

    new-instance v1, LJ/U;

    invoke-direct {v1, v0}, LJ/U;-><init>(LD2/a;)V

    return-void
.end method

.method public static final a(LG/f;LG/E;LG/N;LR/a;LJ/p;I)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p4

    move/from16 v5, p5

    const v2, -0x7ec9fb7e

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v5, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v5

    goto :goto_1

    :cond_1
    move v2, v5

    :goto_1
    and-int/lit8 v6, v5, 0x30

    if-nez v6, :cond_2

    or-int/lit8 v2, v2, 0x10

    :cond_2
    and-int/lit16 v6, v5, 0x180

    if-nez v6, :cond_4

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    const/16 v6, 0x100

    goto :goto_2

    :cond_3
    const/16 v6, 0x80

    :goto_2
    or-int/2addr v2, v6

    :cond_4
    and-int/lit16 v6, v5, 0xc00

    if-nez v6, :cond_6

    invoke-virtual {v0, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    const/16 v6, 0x800

    goto :goto_3

    :cond_5
    const/16 v6, 0x400

    :goto_3
    or-int/2addr v2, v6

    :cond_6
    and-int/lit16 v2, v2, 0x493

    const/16 v6, 0x492

    if-ne v2, v6, :cond_8

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    move-object/from16 v2, p1

    goto/16 :goto_7

    :cond_8
    :goto_4
    invoke-virtual/range {p4 .. p4}, LJ/p;->S()V

    and-int/lit8 v2, v5, 0x1

    if-eqz v2, :cond_a

    invoke-virtual/range {p4 .. p4}, LJ/p;->A()Z

    move-result v2

    if-eqz v2, :cond_9

    goto :goto_5

    :cond_9
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    move-object/from16 v2, p1

    goto :goto_6

    :cond_a
    :goto_5
    sget-object v2, LG/F;->a:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/E;

    :goto_6
    invoke-virtual/range {p4 .. p4}, LJ/p;->r()V

    const/4 v6, 0x7

    const/4 v7, 0x0

    invoke-static {v7, v6, v0, v7}, LG/B;->a(IILJ/p;Z)Lp/Z;

    move-result-object v6

    iget-wide v7, v1, LG/f;->a:J

    invoke-virtual {v0, v7, v8}, LJ/p;->f(J)Z

    move-result v9

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_b

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v10, v9, :cond_c

    :cond_b
    new-instance v10, LC/h0;

    const v9, 0x3ecccccd    # 0.4f

    invoke-static {v9, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v11

    invoke-direct {v10, v7, v8, v11, v12}, LC/h0;-><init>(JJ)V

    invoke-virtual {v0, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v10, LC/h0;

    sget-object v7, LG/h;->a:LJ/Y0;

    invoke-virtual {v7, v1}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v11

    sget-object v7, Landroidx/compose/foundation/d;->a:LJ/Y0;

    invoke-virtual {v7, v6}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v12

    sget-object v6, LF/B;->a:LJ/Y0;

    sget-object v7, LG/i;->a:LG/i;

    invoke-virtual {v6, v7}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v13

    sget-object v6, LG/F;->a:LJ/Y0;

    invoke-virtual {v6, v2}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v14

    sget-object v6, LC/i0;->a:LJ/z;

    invoke-virtual {v6, v10}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v15

    sget-object v6, LG/O;->a:LJ/Y0;

    invoke-virtual {v6, v3}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v16

    filled-new-array/range {v11 .. v16}, [LJ/q0;

    move-result-object v6

    new-instance v7, LG/o;

    const/4 v8, 0x0

    invoke-direct {v7, v3, v4, v8}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v8, -0x3f9276be

    invoke-static {v8, v7, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/16 v8, 0x38

    invoke-static {v6, v7, v0, v8}, LJ/d;->b([LJ/q0;LR/a;LJ/p;I)V

    :goto_7
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_d

    new-instance v8, LG/p;

    const/4 v6, 0x0

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LG/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_d
    return-void
.end method
