.class public final LV1/N3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:LV1/S2;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(Ljava/util/List;LW1/b;LW1/a;Ljava/util/List;LV1/S2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/N3;->d:Ljava/util/List;

    iput-object p2, p0, LV1/N3;->e:LW1/b;

    iput-object p3, p0, LV1/N3;->f:LW1/a;

    iput-object p4, p0, LV1/N3;->g:Ljava/util/List;

    iput-object p5, p0, LV1/N3;->h:LV1/S2;

    iput p6, p0, LV1/N3;->i:I

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 70

    move-object/from16 v0, p0

    const/4 v1, 0x1

    move-object/from16 v2, p1

    check-cast v2, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "$this$GlassPanel"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v3, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_1
    :goto_0
    sget-object v2, LV/n;->a:LV/n;

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v14, 0x0

    invoke-static {v3, v4, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v13, Lu0/j;->f:Lu0/h;

    invoke-static {v13, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->e:Lu0/h;

    invoke-static {v11, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v4, v15, v4, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v9, Lu0/j;->d:Lu0/h;

    invoke-static {v9, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v2, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    sget-object v4, Lt/i;->f:Lt/d;

    sget-object v7, LV/b;->o:LV/h;

    const/16 v6, 0x36

    invoke-static {v4, v7, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_5

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v13, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    :cond_6
    invoke-static {v5, v15, v5, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v9, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v8, 0x6

    const/16 v16, 0x6

    const-string v3, "Moods in rotation"

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v6, v15

    move-object/from16 v29, v7

    move v7, v8

    move/from16 v8, v16

    invoke-static/range {v3 .. v8}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    iget-object v3, v0, LV1/N3;->g:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const-string v4, "across "

    const-string v5, " tracks"

    invoke-static {v4, v5, v3}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, LV1/N3;->e:LW1/b;

    iget-object v4, v5, LW1/b;->k:LD0/J;

    const/16 v46, 0xb

    invoke-static/range {v46 .. v46}, Lp3/l;->M(I)J

    move-result-wide v34

    const/16 v44, 0x0

    const v45, 0xfffffd

    const-wide/16 v32, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    move-object/from16 v31, v4

    invoke-static/range {v31 .. v45}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    iget-object v6, v0, LV1/N3;->f:LW1/a;

    iget-wide v7, v6, LW1/a;->d:J

    const/16 v26, 0x0

    const v27, 0xfffa

    const/4 v4, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v31, v7

    move-wide/from16 v7, v16

    const/16 v16, 0x0

    move-object/from16 v47, v9

    move-object/from16 v9, v16

    move-object/from16 v48, v10

    move-object/from16 v10, v16

    move-object/from16 v49, v11

    move-object/from16 v11, v16

    const-wide/16 v16, 0x0

    move-object/from16 v50, v12

    move-object/from16 v51, v13

    move-wide/from16 v12, v16

    const/16 v16, 0x0

    move-object/from16 v14, v16

    move-object/from16 p1, v15

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x0

    move-object/from16 v52, v5

    move-object/from16 v53, v6

    move-wide/from16 v5, v31

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v3, 0xc

    int-to-float v3, v3

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v3, v0, LV1/N3;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8

    const v2, -0x176246e6

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    const/16 v26, 0x0

    const v27, 0xfffa

    const-string v3, "Your mood mix appears as you listen."

    const/4 v4, 0x0

    move-object/from16 v14, v53

    iget-wide v5, v14, LW1/a;->c:J

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v2, 0x0

    move-object/from16 p1, v15

    move-object v15, v2

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v2, v52

    iget-object v2, v2, LW1/b;->j:LD0/J;

    move-object/from16 v23, v2

    const/16 v25, 0x6

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    move v4, v1

    move-object v3, v15

    goto/16 :goto_b

    :cond_8
    move-object/from16 v13, v52

    move-object/from16 v14, v53

    const/4 v12, 0x0

    const v4, -0x175f2f11

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v2, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v5, 0x70

    int-to-float v10, v5

    invoke-static {v4, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    sget-object v5, Lt/i;->e:Lt/d;

    move-object/from16 v6, v29

    const/16 v9, 0x36

    invoke-static {v5, v6, v15, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_9

    move-object/from16 v8, v50

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    :goto_3
    move-object/from16 v8, v51

    goto :goto_4

    :cond_9
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_3

    :goto_4
    invoke-static {v8, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v5, v49

    invoke-static {v5, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_a

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    :cond_a
    move-object/from16 v5, v48

    goto :goto_6

    :cond_b
    :goto_5
    move-object/from16 v5, v47

    goto :goto_7

    :goto_6
    invoke-static {v6, v15, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_5

    :goto_7
    invoke-static {v5, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, 0x7633ede

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v28

    move v3, v12

    :goto_8
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v29, v3, 0x1

    if-ltz v3, :cond_16

    check-cast v4, Lq2/i;

    iget-object v5, v4, Lq2/i;->d:Ljava/lang/Object;

    const-string v6, "component1(...)"

    invoke-static {v6, v5}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v5, Ljava/lang/String;

    const-string v6, "component2(...)"

    iget-object v4, v4, Lq2/i;->e:Ljava/lang/Object;

    invoke-static {v6, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v30, v4

    check-cast v30, Ljava/lang/Integer;

    invoke-static {v11}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    invoke-static {v4, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v16

    const v4, 0x4f5c8f78

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    iget-object v4, v0, LV1/N3;->h:LV1/S2;

    invoke-virtual {v15, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_c

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v7, v6, :cond_d

    :cond_c
    new-instance v7, LV1/h3;

    const/16 v6, 0x15

    invoke-direct {v7, v4, v6}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v20, v7

    check-cast v20, LD2/a;

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->q:LV/g;

    sget-object v7, Lt/i;->d:Lt/c;

    invoke-static {v7, v6, v15, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-eqz v1, :cond_e

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_9
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v15, LJ/p;->O:Z

    if-nez v12, :cond_f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v12, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_10

    :cond_f
    invoke-static {v7, v15, v7, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v4, 0x4a

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v4, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    sget-object v11, LV/b;->k:LV/i;

    const/4 v12, 0x0

    invoke-static {v11, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v11

    iget v12, v15, LJ/p;->P:I

    move/from16 v16, v10

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v52, v13

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_11

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_11
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_a
    invoke-static {v1, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_12

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    :cond_12
    invoke-static {v12, v15, v12, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0x16

    int-to-float v1, v1

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-float v4, v4

    iget v6, v0, LV1/N3;->i:I

    int-to-float v6, v6

    div-float/2addr v4, v6

    const v6, 0x3e0f5c29    # 0.14f

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v4, v6, v7}, LE1/b;->B(FFF)F

    move-result v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v1

    const/16 v4, 0x8

    int-to-float v4, v4

    const/4 v6, 0x0

    int-to-float v7, v6

    sget-object v6, Lx/e;->a:Lx/d;

    new-instance v6, Lx/d;

    new-instance v8, Lx/b;

    invoke-direct {v8, v4}, Lx/b;-><init>(F)V

    new-instance v9, Lx/b;

    invoke-direct {v9, v4}, Lx/b;-><init>(F)V

    new-instance v4, Lx/b;

    invoke-direct {v4, v7}, Lx/b;-><init>(F)V

    new-instance v10, Lx/b;

    invoke-direct {v10, v7}, Lx/b;-><init>(F)V

    invoke-direct {v6, v8, v9, v4, v10}, Lx/d;-><init>(Lx/a;Lx/a;Lx/a;Lx/a;)V

    invoke-static {v1, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    int-to-float v3, v3

    const v4, 0x3da3d70a    # 0.08f

    mul-float/2addr v3, v4

    const/high16 v11, 0x3f800000    # 1.0f

    sub-float v8, v11, v3

    const v3, 0x3ecccccd    # 0.4f

    invoke-static {v8, v3}, LE1/b;->y(FF)F

    move-result v3

    iget-wide v6, v14, LW1/a;->h:J

    invoke-static {v3, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v3

    new-instance v8, Lc0/u;

    invoke-direct {v8, v3, v4}, Lc0/u;-><init>(J)V

    const v3, 0x3eb33333    # 0.35f

    invoke-static {v3, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v6}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const/4 v4, 0x0

    const/16 v6, 0xe

    invoke-static {v3, v4, v6}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v1

    const/4 v3, 0x0

    invoke-static {v1, v15, v3}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x6

    int-to-float v1, v1

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getMOOD_DEFS()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/MoodDef;

    if-eqz v1, :cond_14

    invoke-virtual {v1}, Lcom/ar/music/app/data/MoodDef;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_15

    :cond_14
    move-object v1, v5

    :cond_15
    invoke-static/range {v46 .. v46}, Lp3/l;->M(I)J

    move-result-wide v56

    const/16 v66, 0x0

    const v67, 0xfffffd

    move-object/from16 v12, v52

    iget-object v4, v12, LW1/b;->k:LD0/J;

    const-wide/16 v54, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const-wide/16 v61, 0x0

    const-wide/16 v63, 0x0

    const/16 v65, 0x0

    move-object/from16 v53, v4

    invoke-static/range {v53 .. v67}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v26, 0xc30

    const v27, 0xd7fa

    const/4 v4, 0x0

    iget-wide v5, v14, LW1/a;->c:J

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/16 v32, 0x36

    const/4 v10, 0x0

    move/from16 v33, v16

    const/4 v13, 0x0

    move/from16 v34, v11

    move-object v11, v13

    const-wide/16 v16, 0x0

    move-object/from16 v68, v12

    move-wide/from16 v12, v16

    const/16 v16, 0x0

    move-object/from16 v69, v14

    move-object/from16 v14, v16

    move-object/from16 p1, v15

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x2

    const/16 v19, 0x0

    const/16 v20, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x0

    move-object v3, v1

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    const/16 v1, 0x9

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v7

    const/16 v17, 0x0

    const v18, 0xfffffd

    move-object/from16 v1, v68

    iget-object v4, v1, LW1/b;->e:LD0/J;

    const-wide/16 v5, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    invoke-static/range {v4 .. v18}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v26, 0x0

    const v27, 0xfffa

    const/4 v4, 0x0

    move-object/from16 v15, v69

    iget-wide v5, v15, LW1/a;->d:J

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v30, v15

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x0

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, p1

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    move-object v13, v1

    move-object v15, v3

    move v1, v4

    move/from16 v3, v29

    move-object/from16 v14, v30

    move/from16 v9, v32

    move/from16 v10, v33

    move/from16 v11, v34

    const/4 v12, 0x0

    goto/16 :goto_8

    :cond_16
    invoke-static {}, Lr2/m;->x()V

    const/4 v1, 0x0

    throw v1

    :cond_17
    move v4, v1

    move v1, v12

    move-object v3, v15

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    :goto_c
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
