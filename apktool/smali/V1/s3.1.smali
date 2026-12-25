.class public final LV1/s3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LW1/b;

.field public final synthetic g:LW1/a;

.field public final synthetic h:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/j4;LW1/b;LW1/a;LV1/S2;I)V
    .locals 0

    iput p5, p0, LV1/s3;->d:I

    iput-object p1, p0, LV1/s3;->e:LV1/j4;

    iput-object p2, p0, LV1/s3;->f:LW1/b;

    iput-object p3, p0, LV1/s3;->g:LW1/a;

    iput-object p4, p0, LV1/s3;->h:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 75

    move-object/from16 v0, p0

    iget v1, v0, LV1/s3;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_1a

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v9, Lt/i;->c:Lt/c;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v9, v14, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, LV/b;->n:LV/h;

    sget-object v2, Lt/i;->a:Lt/g0;

    const/16 v3, 0x30

    invoke-static {v2, v5, v15, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_5

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v7, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0x2a

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    sget-object v13, Lx/e;->a:Lx/d;

    invoke-static {v2, v13}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    iget-object v6, v0, LV1/s3;->g:LW1/a;

    iget-wide v3, v6, LW1/a;->j:J

    move-object/from16 p2, v13

    sget-object v13, Lc0/p;->a:LI0/E;

    invoke-static {v2, v3, v4, v13}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    move-object/from16 p3, v5

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v16, v13

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_8

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    :cond_9
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v2

    const/16 v3, 0x13

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    move-object v5, v4

    iget-wide v3, v6, LW1/a;->h:J

    const/16 v13, 0x1b0

    const/16 v17, 0x0

    move-wide/from16 v18, v3

    move-object/from16 v3, v17

    move-object v4, v5

    move-object/from16 v27, p3

    move-object/from16 v28, v6

    move-wide/from16 v5, v18

    move-object/from16 v29, v7

    move-object v7, v15

    move-object v0, v8

    move v8, v13

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v13, 0x1

    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    const/16 v2, 0xb

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/4 v8, 0x0

    invoke-static {v9, v14, v15, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_b

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_4
    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_d

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_6

    :cond_c
    :goto_5
    move-object/from16 v9, v29

    goto :goto_7

    :cond_d
    :goto_6
    invoke-static {v4, v15, v4, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_5

    :goto_7
    invoke-static {v9, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object v6, v0

    move-object/from16 v0, p0

    iget-object v7, v0, LV1/s3;->f:LW1/b;

    iget-object v4, v7, LW1/b;->i:LD0/J;

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "AR Stream"

    const/4 v3, 0x0

    move-object/from16 v29, v9

    move-object/from16 v5, v28

    iget-wide v8, v5, LW1/a;->b:J

    move-object/from16 v22, v4

    move-object/from16 v30, v5

    move-wide v4, v8

    const-wide/16 v8, 0x0

    move-object/from16 v31, v6

    move-object/from16 v32, v7

    move-wide v6, v8

    const/4 v8, 0x0

    const/16 v17, 0x0

    const/4 v9, 0x0

    move-object/from16 v33, v29

    const/16 v18, 0x0

    move-object/from16 v34, v10

    move-object/from16 v10, v18

    const-wide/16 v18, 0x0

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    move-wide/from16 v11, v18

    const/16 v18, 0x0

    move-object/from16 v38, p2

    move-object/from16 v39, v16

    move-object/from16 v13, v18

    const/16 v16, 0x0

    move-object/from16 v41, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x6

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "On-device streaming"

    const/4 v3, 0x0

    move-object/from16 v15, v30

    iget-wide v4, v15, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v42, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v32

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, p1

    move-object/from16 v43, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v4, p1

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, LJ/p;->q(Z)V

    iget-object v2, v0, LV1/s3;->e:LV1/j4;

    iget-object v3, v2, LV1/j4;->D:Ljava/lang/Boolean;

    move-object/from16 v6, v38

    invoke-static {v1, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    move-object/from16 v14, v42

    iget-wide v9, v14, LW1/a;->k:J

    iget-wide v11, v14, LW1/a;->l:J

    move-object/from16 v38, v6

    if-eqz v8, :cond_e

    move-wide v5, v11

    goto :goto_8

    :cond_e
    move-wide v5, v9

    :goto_8
    const v8, 0x3e051eb8    # 0.13f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    move-object/from16 v8, v39

    invoke-static {v7, v5, v6, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/16 v6, 0x9

    int-to-float v7, v6

    const/4 v13, 0x5

    int-to-float v13, v13

    invoke-static {v5, v7, v13}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    invoke-static {v13}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    const/16 v13, 0x36

    move-object/from16 v6, v27

    invoke-static {v7, v6, v4, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v4, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v4}, LJ/p;->Z()V

    move-object/from16 v22, v2

    iget-boolean v2, v4, LJ/p;->O:Z

    if-eqz v2, :cond_f

    move-object/from16 v2, v35

    invoke-virtual {v4, v2}, LJ/p;->m(LD2/a;)V

    :goto_9
    move-object/from16 v28, v14

    move-object/from16 v14, v36

    goto :goto_a

    :cond_f
    move-object/from16 v2, v35

    invoke-virtual {v4}, LJ/p;->i0()V

    goto :goto_9

    :goto_a
    invoke-static {v14, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v6, v34

    invoke-static {v6, v4, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v13, v4, LJ/p;->O:Z

    if-nez v13, :cond_11

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v35, v2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v13, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    :goto_b
    move-object/from16 v2, v31

    goto :goto_d

    :cond_10
    move-object/from16 v2, v31

    :goto_c
    move-object/from16 v13, v33

    goto :goto_e

    :cond_11
    move-object/from16 v35, v2

    goto :goto_b

    :goto_d
    invoke-static {v7, v4, v7, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_c

    :goto_e
    invoke-static {v13, v4, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v5, 0x6

    int-to-float v7, v5

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    move-object/from16 v31, v2

    move-object/from16 v2, v38

    invoke-static {v5, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    invoke-static {v3, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    move-object/from16 v34, v6

    if-eqz v5, :cond_12

    move-wide v5, v11

    goto :goto_f

    :cond_12
    move-wide v5, v9

    :goto_f
    invoke-static {v2, v5, v6, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v5, 0x0

    invoke-static {v2, v4, v5}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-static {v3, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13

    const-string v2, "Offline"

    :goto_10
    const/16 v6, 0x9

    goto :goto_11

    :cond_13
    if-nez v3, :cond_14

    const-string v2, "Checking"

    goto :goto_10

    :cond_14
    const-string v2, "Live"

    goto :goto_10

    :goto_11
    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v47

    const-wide/high16 v16, 0x3fe0000000000000L    # 0.5

    invoke-static/range {v16 .. v17}, Lp3/l;->L(D)J

    move-result-wide v52

    const/16 v57, 0x0

    const v58, 0xffff7d

    move-object/from16 v8, v43

    iget-object v6, v8, LW1/b;->e:LD0/J;

    const-wide/16 v45, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const-wide/16 v54, 0x0

    const/16 v56, 0x0

    move-object/from16 v44, v6

    invoke-static/range {v44 .. v58}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    invoke-static {v3, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_15

    move-wide/from16 v29, v11

    goto :goto_12

    :cond_15
    move-wide/from16 v29, v9

    :goto_12
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    const-wide/16 v9, 0x0

    move/from16 v27, v7

    move-object/from16 v11, v34

    move-wide v6, v9

    const/4 v9, 0x0

    move-object v12, v8

    move-object v8, v9

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v59, v11

    move-object/from16 v60, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v61, v13

    move-object/from16 v13, v16

    move-object/from16 v62, v14

    move-object/from16 v63, v28

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v64, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v67, v22

    move-object/from16 v66, v31

    move-object/from16 v65, v35

    move-object/from16 p1, v4

    move-wide/from16 v4, v29

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const/16 v3, 0xc

    int-to-float v14, v3

    invoke-static {v1, v14}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v3, v67

    iget-object v3, v3, LV1/j4;->D:Ljava/lang/Boolean;

    move-object/from16 v4, v64

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_16

    const-string v3, "AR Stream could not be reached yet. Your library is saved on this device and will be ready when the connection returns."

    :goto_13
    move-object/from16 v23, v3

    goto :goto_14

    :cond_16
    const-string v3, "Songs are searched, streamed and downloaded on this device through the built-in engine. Your library and downloads live on this device."

    goto :goto_13

    :goto_14
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v4, v63

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move/from16 v68, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v60

    iget-object v3, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x0

    move-object v3, v2

    move-object/from16 v2, v23

    move-object/from16 v23, v3

    move-object v0, v3

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v2, v68

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v0, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v27 .. v27}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    move-object/from16 v3, v41

    const/4 v4, 0x6

    invoke-static {v2, v3, v0, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_17

    move-object/from16 v7, v65

    invoke-virtual {v0, v7}, LJ/p;->m(LD2/a;)V

    :goto_15
    move-object/from16 v7, v62

    goto :goto_16

    :cond_17
    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_15

    :goto_16
    invoke-static {v7, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v59

    invoke-static {v2, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_18

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_19

    :cond_18
    move-object/from16 v2, v66

    goto :goto_18

    :cond_19
    :goto_17
    move-object/from16 v2, v61

    goto :goto_19

    :goto_18
    invoke-static {v3, v0, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_17

    :goto_19
    invoke-static {v2, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-string v2, "On-device catalogue and stream resolution"

    invoke-static {v2, v0, v4}, LE1/b;->c(Ljava/lang/String;LJ/p;I)V

    const-string v2, "Offline downloads"

    invoke-static {v2, v0, v4}, LE1/b;->c(Ljava/lang/String;LJ/p;I)V

    const-string v2, "Local-first library"

    invoke-static {v2, v0, v4}, LE1/b;->c(Ljava/lang/String;LJ/p;I)V

    const/4 v15, 0x1

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const/16 v2, 0xe

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const v1, -0x11414708

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    move-object v1, v0

    move-object/from16 v0, p0

    iget-object v2, v0, LV1/s3;->h:LV1/S2;

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_1a

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_1b

    :cond_1a
    new-instance v4, LV1/h3;

    const/16 v3, 0x16

    invoke-direct {v4, v2, v3}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->m0()Li0/f;

    move-result-object v6

    const/4 v13, 0x6

    const/16 v14, 0x3ec

    const-string v2, "Open playback settings"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v12, v1

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    invoke-virtual {v1, v15}, LJ/p;->q(Z)V

    :goto_1a
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1d

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_1b

    :cond_1c
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_27

    :cond_1d
    :goto_1b
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v2, v14, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_1e

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_1c

    :cond_1e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1c
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v15, LJ/p;->O:Z

    if-nez v9, :cond_1f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_20

    :cond_1f
    invoke-static {v4, v15, v4, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_20
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v1, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    sget-object v12, LV/b;->n:LV/h;

    sget-object v9, Lt/i;->f:Lt/d;

    const/16 v10, 0x36

    invoke-static {v9, v12, v15, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    iget v10, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_21

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_1d

    :cond_21
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1d
    invoke-static {v8, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-nez v9, :cond_22

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_23

    :cond_22
    invoke-static {v10, v15, v10, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    invoke-static {v4, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v13, 0x0

    invoke-static {v2, v14, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_24

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_1e

    :cond_24
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1e
    invoke-static {v8, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_25

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_26

    :cond_25
    invoke-static {v6, v15, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_26
    invoke-static {v4, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Up next"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    iget-object v2, v0, LV1/s3;->e:LV1/j4;

    iget-object v3, v2, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    iget-object v11, v2, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v4

    const/4 v10, 0x1

    if-ne v4, v10, :cond_27

    const-string v4, "track"

    goto :goto_1f

    :cond_27
    const-string v4, "tracks"

    :goto_1f
    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v5

    iget v9, v2, LV1/j4;->I:I

    sub-int/2addr v5, v9

    sub-int/2addr v5, v10

    if-gez v5, :cond_28

    move v5, v13

    :cond_28
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " \u00b7 "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " up next"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    iget-object v8, v0, LV1/s3;->f:LW1/b;

    iget-object v6, v8, LW1/b;->k:LD0/J;

    iget-object v7, v0, LV1/s3;->g:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v7, LW1/a;->c:J

    const-wide/16 v16, 0x0

    move-object/from16 v23, v6

    move-object/from16 v69, v7

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v70, v8

    move-object/from16 v8, v16

    move/from16 v27, v9

    move-object/from16 v9, v16

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v11

    move-object/from16 v71, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v72, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v73, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p2

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const v2, 0x7ac51e2e

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v13, v0, LV1/s3;->h:LV1/S2;

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v11, LJ/l;->a:LJ/W;

    if-nez v2, :cond_29

    if-ne v3, v11, :cond_2a

    :cond_29
    new-instance v3, LV1/h3;

    const/16 v2, 0x8

    invoke-direct {v3, v13, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2a
    check-cast v3, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "View queue"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v15

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    add-int/lit8 v9, v27, 0x1

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v9, v3}, LE1/b;->h0(II)LK2/d;

    move-result-object v3

    const/4 v4, 0x3

    invoke-static {v3, v4}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_20
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    move-object/from16 v10, p1

    invoke-static {v5, v10}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    move-object/from16 v6, v73

    if-eqz v5, :cond_2b

    iget-object v7, v6, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v7, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    goto :goto_21

    :cond_2b
    const/4 v5, 0x0

    :goto_21
    if-eqz v5, :cond_2c

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    move-object/from16 v73, v6

    move-object/from16 p1, v10

    goto :goto_20

    :cond_2d
    move-object/from16 v10, p1

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    const/4 v9, 0x0

    if-eqz v3, :cond_2e

    const v2, -0x3e540f80

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    const/16 v2, 0x8

    int-to-float v2, v2

    invoke-static {v1, v9, v2, v14}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    const-string v2, "End of queue \u2014 radio will keep it going when active."

    move-object/from16 v8, v69

    iget-wide v4, v8, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move v1, v12

    move-wide/from16 v11, v16

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v1, v70

    iget-object v1, v1, LW1/b;->k:LD0/J;

    move-object/from16 v22, v1

    const/16 v24, 0x36

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p2

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    move-object v2, v15

    const/4 v3, 0x1

    goto/16 :goto_26

    :cond_2e
    move-object v14, v1

    move-object/from16 v8, v69

    move-object/from16 v1, v70

    const v3, -0x3e5059a4

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v27

    :goto_22
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_37

    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lcom/ar/music/app/data/Track;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v10, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v3

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v14, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v5, 0xe

    int-to-float v5, v5

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v16

    const v4, 0x7ac5852e

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v15, v3}, LJ/p;->e(I)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_2f

    if-ne v5, v11, :cond_30

    :cond_2f
    new-instance v5, LV1/j3;

    const/4 v4, 0x3

    invoke-direct {v5, v13, v3, v4}, LV1/j3;-><init>(LV1/S2;II)V

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_30
    move-object/from16 v20, v5

    check-cast v20, LD2/a;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {v3, v9, v2, v4}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    move-object/from16 v16, v13

    move-object/from16 v13, v71

    invoke-static {v5, v13, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v17, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_31

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_23

    :cond_31
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_23
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_32

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    move/from16 v22, v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_33

    goto :goto_24

    :cond_32
    move/from16 v22, v2

    :goto_24
    invoke-static {v5, v15, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_33
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0x28

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0xb

    int-to-float v3, v3

    const/16 v5, 0x1b0

    invoke-static {v6, v2, v3, v15, v5}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    sget-object v5, Lt/i;->c:Lt/c;

    move-object/from16 v17, v14

    move-object/from16 v14, v72

    const/4 v2, 0x0

    invoke-static {v5, v14, v15, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v2, v15, LJ/p;->P:I

    move-object/from16 v18, v10

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 p2, v11

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_34

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_25

    :cond_34
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_25
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_35

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_36

    :cond_35
    invoke-static {v2, v15, v2, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_36
    invoke-static {v0, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    sget-object v33, LI0/y;->j:LI0/y;

    const/16 v41, 0x0

    const v42, 0xfffffb

    iget-object v0, v1, LW1/b;->k:LD0/J;

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    move-object/from16 v28, v0

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v0

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    iget-wide v4, v8, LW1/a;->b:J

    const/4 v11, 0x1

    const-wide/16 v9, 0x0

    move-object/from16 v29, v6

    const/high16 v28, 0x3f800000    # 1.0f

    move-wide v6, v9

    const/4 v9, 0x0

    move-object v12, v8

    move-object v8, v9

    const/16 v30, 0x0

    const/4 v10, 0x0

    move-object/from16 v31, v18

    const-wide/16 v18, 0x0

    move-object/from16 v32, p2

    move-object/from16 v74, v12

    move-wide/from16 v11, v18

    const/16 v18, 0x0

    move-object/from16 v33, v13

    move-object/from16 v34, v16

    move-object/from16 v13, v18

    const/16 v16, 0x0

    move-object/from16 v36, v14

    move-object/from16 v35, v17

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move/from16 v37, v22

    move-object/from16 v22, v0

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v29 .. v29}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v8

    const/16 v18, 0x0

    const v19, 0xfffffd

    iget-object v5, v1, LW1/b;->k:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v0, v74

    iget-wide v4, v0, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p2

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    invoke-virtual/range {v29 .. v29}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v22

    const-wide/high16 v3, 0x4023000000000000L    # 9.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v41

    const/16 v51, 0x0

    const v52, 0xfffffd

    iget-object v3, v1, LW1/b;->e:LD0/J;

    const-wide/16 v39, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const-wide/16 v46, 0x0

    const-wide/16 v48, 0x0

    const/16 v50, 0x0

    move-object/from16 v38, v3

    invoke-static/range {v38 .. v52}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v0, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p2, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object v8, v0

    move-object v15, v2

    move/from16 v9, v30

    move-object/from16 v10, v31

    move-object/from16 v11, v32

    move-object/from16 v71, v33

    move-object/from16 v13, v34

    move-object/from16 v14, v35

    move-object/from16 v72, v36

    move/from16 v2, v37

    const/4 v12, 0x0

    move-object/from16 v0, p0

    goto/16 :goto_22

    :cond_37
    move v4, v12

    move-object v2, v15

    const/4 v3, 0x1

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    :goto_26
    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_27
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
