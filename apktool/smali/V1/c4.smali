.class public final LV1/c4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Settings;

.field public final synthetic e:LW1/a;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LW1/b;


# direct methods
.method public constructor <init>(LV1/S2;LW1/a;LW1/b;Lcom/ar/music/app/data/Settings;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LV1/c4;->d:Lcom/ar/music/app/data/Settings;

    iput-object p2, p0, LV1/c4;->e:LW1/a;

    iput-object p1, p0, LV1/c4;->f:LV1/S2;

    iput-object p3, p0, LV1/c4;->g:LW1/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 48

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    check-cast v3, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual {v3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_1
    :goto_0
    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    sget-object v4, LV/n;->a:LV/n;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v2, 0x6

    invoke-static {v1, v14, v3, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v3, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v8, v3, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v3, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_1
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v3, LJ/p;->O:Z

    if-nez v5, :cond_3

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    :cond_3
    invoke-static {v2, v3, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0xf9560d5

    invoke-virtual {v3, v1}, LJ/p;->V(I)V

    sget-object v1, LV1/g4;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v26

    :goto_2
    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v15, 0x0

    const/4 v13, 0x1

    if-eqz v1, :cond_12

    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq2/o;

    iget-object v2, v1, Lq2/o;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v5, v1, Lq2/o;->e:Ljava/lang/Object;

    move-object/from16 v21, v5

    check-cast v21, Ljava/lang/String;

    iget-object v1, v1, Lq2/o;->f:Ljava/lang/Object;

    move-object/from16 v27, v1

    check-cast v27, Ljava/lang/String;

    iget-object v1, v0, LV1/c4;->d:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getArtworkTransition()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v28

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v4, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    const/16 v6, 0x12

    int-to-float v6, v6

    invoke-static {v6}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    invoke-static {v5, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    iget-object v12, v0, LV1/c4;->e:LW1/a;

    if-eqz v28, :cond_5

    iget-wide v7, v12, LW1/a;->j:J

    goto :goto_4

    :cond_5
    iget-boolean v7, v12, LW1/a;->a:Z

    if-eqz v7, :cond_6

    sget-wide v7, Lc0/u;->d:J

    const v9, 0x3d23d70a    # 0.04f

    :goto_3
    invoke-static {v9, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v7

    goto :goto_4

    :cond_6
    sget-wide v7, Lc0/u;->d:J

    const v9, 0x3eeb851f    # 0.46f

    goto :goto_3

    :goto_4
    sget-object v9, Lc0/p;->a:LI0/E;

    invoke-static {v5, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    int-to-float v7, v13

    iget-wide v8, v12, LW1/a;->h:J

    if-eqz v28, :cond_7

    const v10, 0x3ee66666    # 0.45f

    invoke-static {v10, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v10

    goto :goto_5

    :cond_7
    iget-wide v10, v12, LW1/a;->f:J

    :goto_5
    invoke-static {v6}, Lx/e;->a(F)Lx/d;

    move-result-object v6

    invoke-static {v5, v7, v10, v11, v6}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v29

    const v5, 0x1f475c45

    invoke-virtual {v3, v5}, LJ/p;->V(I)V

    iget-object v5, v0, LV1/c4;->f:LV1/S2;

    invoke-virtual {v3, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v3, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_8

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v7, v6, :cond_9

    :cond_8
    new-instance v7, LV1/P1;

    const/4 v6, 0x4

    invoke-direct {v7, v5, v2, v6}, LV1/P1;-><init>(LV1/S2;Ljava/lang/String;I)V

    invoke-virtual {v3, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object/from16 v33, v7

    check-cast v33, LD2/a;

    invoke-virtual {v3, v15}, LJ/p;->q(Z)V

    const/16 v30, 0x0

    const/16 v34, 0x7

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v29 .. v34}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v5

    const/16 v6, 0xc

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v5

    sget-object v7, LV/b;->n:LV/h;

    sget-object v10, Lt/i;->a:Lt/g0;

    const/16 v11, 0x30

    invoke-static {v10, v7, v3, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v10, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v3, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v1, v3, LJ/p;->O:Z

    if-eqz v1, :cond_a

    invoke-virtual {v3, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_6
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v3, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v13, Lu0/j;->g:Lu0/h;

    iget-boolean v11, v3, LJ/p;->O:Z

    if-nez v11, :cond_b

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    move-wide/from16 v18, v8

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v11, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c

    goto :goto_7

    :cond_b
    move-wide/from16 v18, v8

    :goto_7
    invoke-static {v10, v3, v10, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x2c

    int-to-float v5, v5

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    const/16 v9, 0x30

    invoke-static {v2, v5, v3, v9}, LV1/g4;->j(Ljava/lang/String;LV/q;LJ/p;I)V

    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v3, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    sget-object v5, Lt/i;->c:Lt/c;

    const/4 v10, 0x0

    invoke-static {v5, v14, v3, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v3, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v11, v3, LJ/p;->O:Z

    if-eqz v11, :cond_d

    invoke-virtual {v3, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_d
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_8
    invoke-static {v1, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v3, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v3, LJ/p;->O:Z

    if-nez v1, :cond_e

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    :cond_e
    invoke-static {v6, v3, v6, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    invoke-static {v8, v3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/c4;->g:LW1/b;

    iget-object v2, v1, LW1/b;->j:LD0/J;

    sget-object v34, LI0/y;->j:LI0/y;

    const/16 v42, 0x0

    const v43, 0xfffffb

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v2

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    if-eqz v28, :cond_10

    move-wide/from16 v29, v18

    goto :goto_9

    :cond_10
    iget-wide v5, v12, LW1/a;->b:J

    move-wide/from16 v29, v5

    :goto_9
    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v2, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v15, 0x0

    move/from16 v17, v10

    move-wide v10, v15

    const/4 v13, 0x0

    move-object v15, v12

    move-object v12, v13

    const-wide/16 v18, 0x0

    move-object/from16 v31, v14

    move-object/from16 v44, v15

    move-wide/from16 v14, v18

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 v45, v1

    move-object/from16 v1, v21

    move-object/from16 p1, v3

    move-object/from16 v46, v4

    move-wide/from16 v3, v29

    move-object/from16 v21, v22

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const-wide/high16 v1, 0x4027000000000000L    # 11.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v6

    const/16 v16, 0x0

    const v17, 0xfffffd

    move-object/from16 v1, v45

    iget-object v3, v1, LW1/b;->k:LD0/J;

    const-wide/16 v4, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    invoke-static/range {v3 .. v17}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v2, 0x0

    move-object/from16 v1, v44

    iget-wide v3, v1, LW1/a;->c:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 v47, v1

    move-object/from16 v1, v27

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v8, p1

    const/4 v9, 0x1

    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    const v1, 0xbde240e

    invoke-virtual {v8, v1}, LJ/p;->V(I)V

    if-eqz v28, :cond_11

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v1

    const/16 v2, 0x11

    int-to-float v2, v2

    move-object/from16 v10, v46

    invoke-static {v10, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v2, v47

    iget-wide v4, v2, LW1/a;->h:J

    const/16 v7, 0x1b0

    const/4 v2, 0x0

    move-object v6, v8

    invoke-static/range {v1 .. v7}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :goto_a
    const/4 v1, 0x0

    goto :goto_b

    :cond_11
    move-object/from16 v10, v46

    goto :goto_a

    :goto_b
    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    move-object v3, v8

    move-object v4, v10

    move-object/from16 v14, v31

    goto/16 :goto_2

    :cond_12
    move-object v8, v3

    move v9, v13

    move v1, v15

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    :goto_c
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
