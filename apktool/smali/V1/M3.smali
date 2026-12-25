.class public final LV1/M3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(Ljava/util/List;LW1/b;LW1/a;LV1/S2;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/M3;->d:Ljava/util/List;

    iput-object p2, p0, LV1/M3;->e:LW1/b;

    iput-object p3, p0, LV1/M3;->f:LW1/a;

    iput-object p4, p0, LV1/M3;->g:LV1/S2;

    iput-wide p5, p0, LV1/M3;->h:J

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 61

    move-object/from16 v0, p0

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

    goto/16 :goto_e

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v14, 0x0

    invoke-static {v2, v3, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v15, LJ/p;->O:Z

    if-nez v8, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    sget-object v8, Lt/i;->f:Lt/d;

    sget-object v9, LV/b;->o:LV/h;

    const/16 v10, 0x36

    invoke-static {v8, v9, v15, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v9, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_5

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v7, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v9, v15, v9, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Most played artists"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    iget-object v4, v0, LV1/M3;->e:LW1/b;

    iget-object v2, v4, LW1/b;->k:LD0/J;

    const/16 v3, 0xb

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v5, v0, LV1/M3;->f:LW1/a;

    iget-wide v11, v5, LW1/a;->d:J

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "by minutes in your library"

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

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

    move-object/from16 v33, v4

    move-object/from16 v34, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    move-object/from16 v14, p1

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    const/16 v2, 0xc

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v0, LV1/M3;->d:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_8

    const v1, -0x178bf079

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Play and like a few songs to see your top artists here."

    const/4 v3, 0x0

    move-object/from16 v13, v34

    iget-wide v4, v13, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x0

    move-object/from16 p1, v14

    move-object v14, v1

    const-wide/16 v16, 0x0

    move v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v33

    iget-object v3, v3, LW1/b;->j:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x6

    move-object/from16 v23, p1

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v14, 0x0

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    move v3, v1

    move-object v2, v15

    goto/16 :goto_d

    :cond_8
    move v12, v15

    move-object/from16 v11, v33

    move-object/from16 v13, v34

    move-object v15, v14

    const/4 v14, 0x0

    const v3, -0x1788a226

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v27

    move v2, v14

    :goto_3
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v10, v2, 0x1

    if-ltz v2, :cond_12

    check-cast v3, Lq2/o;

    iget-object v2, v3, Lq2/o;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v4, v3, Lq2/o;->e:Ljava/lang/Object;

    move-object/from16 v28, v4

    check-cast v28, Ljava/lang/String;

    iget-object v3, v3, Lq2/o;->f:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v4, 0xa

    int-to-float v7, v4

    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v16

    const v3, 0x761e620

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/M3;->g:LV1/S2;

    invoke-virtual {v15, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_9

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_a

    :cond_9
    new-instance v5, LV1/P1;

    const/4 v4, 0x1

    invoke-direct {v5, v3, v2, v4}, LV1/P1;-><init>(LV1/S2;Ljava/lang/String;I)V

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    move-object/from16 v20, v5

    check-cast v20, LD2/a;

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v2

    const/4 v3, 0x7

    int-to-float v4, v3

    const/4 v3, 0x0

    invoke-static {v2, v3, v4, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v3, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_b

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_4
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    move-object/from16 p1, v3

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move/from16 v17, v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_5

    :cond_c
    move/from16 v17, v4

    :goto_5
    invoke-static {v5, v15, v5, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "0"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v29, 0x4023000000000000L    # 9.5

    invoke-static/range {v29 .. v30}, Lp3/l;->L(D)J

    move-result-wide v36

    const/16 v46, 0x0

    const v47, 0xfffffd

    iget-object v3, v11, LW1/b;->e:LD0/J;

    const-wide/16 v34, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const-wide/16 v43, 0x0

    const/16 v45, 0x0

    move-object/from16 v33, v3

    invoke-static/range {v33 .. v47}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v3, 0x18

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v5, p1

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 p1, v4

    move-object/from16 p2, v5

    iget-wide v4, v13, LW1/a;->d:J

    move-object/from16 v50, p1

    move-object/from16 v49, p2

    move/from16 v48, v17

    const-wide/16 v17, 0x0

    move-object/from16 v52, v6

    move/from16 v51, v7

    const/high16 p1, 0x3f800000    # 1.0f

    move-wide/from16 v6, v17

    const/16 v17, 0x0

    move-wide/from16 v53, v8

    move-object/from16 v8, v17

    const/4 v9, 0x0

    move/from16 v31, v10

    move-object/from16 v10, v17

    const-wide/16 v17, 0x0

    move-object/from16 v55, v11

    move-object/from16 v56, v12

    move-wide/from16 v11, v17

    const/16 v16, 0x0

    move-object/from16 v57, v13

    move-object/from16 v13, v16

    move-object/from16 v58, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x30

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v37, LI0/y;->i:LI0/y;

    const/16 v45, 0x0

    const v46, 0xfffffb

    move-object/from16 v2, v55

    iget-object v3, v2, LW1/b;->k:LD0/J;

    const-wide/16 v33, 0x0

    const-wide/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    move-object/from16 v32, v3

    invoke-static/range {v32 .. v46}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_e

    const/16 v3, 0x5c

    :goto_6
    int-to-float v3, v3

    goto :goto_7

    :cond_e
    const/16 v3, 0x96

    goto :goto_6

    :goto_7
    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v15, v57

    iget-wide v4, v15, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v59, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v60, v2

    move-object/from16 v2, v28

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static/range {p1 .. p1}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    move/from16 v3, v48

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    sget-object v4, Lx/e;->a:Lx/d;

    invoke-static {v2, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    sget-object v5, Lc0/p;->a:LI0/E;

    move-object/from16 v14, v59

    iget-wide v6, v14, LW1/a;->f:J

    invoke-static {v2, v6, v7, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    sget-object v5, LV/b;->d:LV/i;

    const/4 v15, 0x0

    invoke-static {v5, v15}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    move-object/from16 v13, p2

    iget v6, v13, LJ/p;->P:I

    invoke-virtual {v13}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v13, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v13}, LJ/p;->Z()V

    iget-boolean v8, v13, LJ/p;->O:Z

    if-eqz v8, :cond_f

    move-object/from16 v8, v58

    invoke-virtual {v13, v8}, LJ/p;->m(LD2/a;)V

    :goto_8
    move-object/from16 v8, v56

    goto :goto_9

    :cond_f
    invoke-virtual {v13}, LJ/p;->i0()V

    goto :goto_8

    :goto_9
    invoke-static {v8, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v5, v49

    invoke-static {v5, v13, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v13, LJ/p;->O:Z

    if-nez v5, :cond_10

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    :cond_10
    move-object/from16 v5, v52

    goto :goto_b

    :cond_11
    :goto_a
    move-object/from16 v5, v50

    goto :goto_c

    :goto_b
    invoke-static {v6, v13, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_a

    :goto_c
    invoke-static {v5, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-wide/from16 v5, v53

    long-to-float v2, v5

    iget-wide v7, v0, LV1/M3;->h:J

    long-to-float v7, v7

    div-float/2addr v2, v7

    const v7, 0x3da3d70a    # 0.08f

    move/from16 v11, p1

    invoke-static {v2, v7, v11}, LE1/b;->B(FFF)F

    move-result v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v2, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    new-instance v3, Lc0/u;

    iget-wide v7, v14, LW1/a;->h:J

    invoke-direct {v3, v7, v8}, Lc0/u;-><init>(J)V

    new-instance v4, Lc0/u;

    iget-wide v7, v14, LW1/a;->i:J

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v4}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, LI0/E;->m(Ljava/util/List;)Lc0/C;

    move-result-object v3

    invoke-static {v2, v3}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v2

    invoke-static {v2, v13, v15}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v3, 0x1

    invoke-virtual {v13, v3}, LJ/p;->q(Z)V

    move/from16 v2, v51

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v13, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {v2}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v2

    invoke-static/range {v29 .. v30}, Lp3/l;->L(D)J

    move-result-wide v35

    const/16 v45, 0x0

    const v46, 0xfffffd

    move-object/from16 v12, v60

    iget-object v4, v12, LW1/b;->e:LD0/J;

    const-wide/16 v33, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    move-object/from16 v32, v4

    invoke-static/range {v32 .. v46}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v4, 0x26

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v23

    new-instance v10, LO0/g;

    const/4 v4, 0x6

    invoke-direct {v10, v4}, LO0/g;-><init>(I)V

    const/16 v25, 0x0

    const v26, 0xfdf8

    iget-wide v4, v14, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move-object/from16 v28, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move/from16 v29, v11

    move-object/from16 v30, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 p1, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x30

    move-object/from16 v3, v23

    move-object/from16 v32, v14

    move-object/from16 v14, v28

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object v15, v2

    move v12, v3

    move-object/from16 v11, v30

    move/from16 v2, v31

    move-object/from16 v13, v32

    const/4 v14, 0x0

    goto/16 :goto_3

    :cond_12
    invoke-static {}, Lr2/m;->x()V

    const/4 v1, 0x0

    throw v1

    :cond_13
    move v3, v12

    move v1, v14

    move-object v2, v15

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_e
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
