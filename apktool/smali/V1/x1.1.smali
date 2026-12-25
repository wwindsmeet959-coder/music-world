.class public final LV1/x1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LW1/b;

.field public final synthetic e:LW1/a;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:J

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:LV1/S2;


# direct methods
.method public constructor <init>(LW1/b;LW1/a;Ljava/util/List;JLjava/util/List;LV1/S2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/x1;->d:LW1/b;

    iput-object p2, p0, LV1/x1;->e:LW1/a;

    iput-object p3, p0, LV1/x1;->f:Ljava/util/List;

    iput-wide p4, p0, LV1/x1;->g:J

    iput-object p6, p0, LV1/x1;->h:Ljava/util/List;

    iput-object p7, p0, LV1/x1;->i:LV1/S2;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 42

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

    const/16 v9, 0x10

    if-ne v1, v9, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_f

    :cond_1
    :goto_0
    sget-object v1, LV/b;->n:LV/h;

    sget-object v14, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->a:Lt/g0;

    const/16 v3, 0x30

    invoke-static {v2, v1, v15, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v15, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v2, v15, v2, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/16 v2, 0x58

    :goto_2
    int-to-float v2, v2

    goto :goto_3

    :cond_5
    const/16 v2, 0x70

    goto :goto_2

    :goto_3
    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x18

    int-to-float v3, v3

    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v2, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    const-wide v3, 0xffe0653bL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff8d2f3fL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff3a1b2eL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v17

    new-instance v3, Lc0/C;

    const/16 v18, 0x0

    const-wide v21, 0x7f8000007f800000L    # 1.404448428688076E306

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    move-object/from16 v16, v3

    invoke-direct/range {v16 .. v23}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v2, v3}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    const/4 v8, 0x0

    invoke-static {v3, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_6

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_4
    invoke-static {v11, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_7

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    :cond_7
    invoke-static {v4, v15, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v2

    sget-wide v5, Lc0/u;->d:J

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    const/16 v7, 0x24

    if-eqz v3, :cond_9

    int-to-float v3, v7

    goto :goto_5

    :cond_9
    const/16 v3, 0x2c

    int-to-float v3, v3

    :goto_5
    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    const/16 v16, 0xc30

    move/from16 v17, v7

    move-object v7, v15

    move/from16 v8, v16

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v8, 0x1

    invoke-virtual {v15, v8}, LJ/p;->q(Z)V

    int-to-float v2, v9

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v9, 0x0

    invoke-static {v3, v4, v15, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_a

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_6
    invoke-static {v11, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_b

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    :cond_b
    invoke-static {v4, v15, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Your collection"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v4, v2

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v5, v0, LV1/x1;->d:LW1/b;

    iget-object v2, v5, LW1/b;->g:LD0/J;

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_d

    const/16 v3, 0x1d

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v6

    :goto_7
    move-wide/from16 v21, v6

    goto :goto_8

    :cond_d
    invoke-static/range {v17 .. v17}, Lp3/l;->M(I)J

    move-result-wide v6

    goto :goto_7

    :goto_8
    const/16 v31, 0x0

    const v32, 0xfffffd

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    move-object/from16 v18, v2

    invoke-static/range {v18 .. v32}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v6, v0, LV1/x1;->e:LW1/a;

    iget-wide v2, v6, LW1/a;->b:J

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v7, "Liked Songs"

    move-wide/from16 v27, v2

    move-object v2, v7

    const/4 v3, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v33, v6

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v8, v16

    move-object/from16 v9, v16

    move-object/from16 v34, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v35, v11

    move-object/from16 v36, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v37, v13

    move-object/from16 v13, v16

    move-object/from16 v38, v14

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

    move/from16 v39, v4

    move-object/from16 v40, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, v38

    move/from16 v3, v39

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v15, p1

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v3, v0, LV1/x1;->f:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const/4 v14, 0x1

    if-ne v3, v14, :cond_e

    const-string v3, "song"

    goto :goto_9

    :cond_e
    const-string v3, "songs"

    :goto_9
    iget-wide v5, v0, LV1/x1;->g:J

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-static {v5}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " \u00b7 "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v4, v33

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v40

    iget-object v3, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x0

    move-object v3, v2

    move-object/from16 v2, v23

    move-object/from16 v23, p1

    move-object v0, v3

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v2, 0xc

    int-to-float v2, v2

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v15, p1

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v2, 0x8

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    sget-object v3, LV/b;->m:LV/h;

    const/4 v4, 0x6

    invoke-static {v2, v3, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_f

    move-object/from16 v5, v37

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    :goto_a
    move-object/from16 v5, v35

    goto :goto_b

    :cond_f
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_a

    :goto_b
    invoke-static {v5, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_10

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    :cond_10
    move-object/from16 v1, v36

    goto :goto_d

    :cond_11
    :goto_c
    move-object/from16 v1, v34

    goto :goto_e

    :goto_d
    invoke-static {v3, v15, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_c

    :goto_e
    invoke-static {v1, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, 0x63c2ebff

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/x1;->h:Ljava/util/List;

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    iget-object v14, v0, LV1/x1;->i:LV1/S2;

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v2, :cond_12

    if-ne v3, v13, :cond_13

    :cond_12
    new-instance v3, LV1/U;

    const/16 v2, 0xa

    invoke-direct {v3, v1, v14, v2}, LV1/U;-><init>(Ljava/util/List;LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    check-cast v3, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v5

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v11

    const v16, 0x30006

    const/16 v17, 0x1d4

    const-string v2, "Play"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v12, v15

    move-object/from16 v41, v13

    move/from16 v13, v16

    move-object v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, 0x63c303f5

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v14, v41

    if-nez v2, :cond_14

    if-ne v3, v14, :cond_15

    :cond_14
    new-instance v3, LV1/U;

    const/16 v2, 0xb

    invoke-direct {v3, v0, v1, v2}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/d;->H()Li0/f;

    move-result-object v5

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v11

    const/4 v13, 0x6

    const/16 v16, 0x1f4

    const-string v2, "Shuffle"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v12, v15

    move-object v1, v14

    move/from16 v14, v16

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, 0x63c31208

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-nez v2, :cond_18

    const v2, 0x63c317d9

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_16

    if-ne v3, v1, :cond_17

    :cond_16
    new-instance v3, LV1/c1;

    const/16 v1, 0xa

    invoke-direct {v3, v0, v1}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v5

    const/4 v13, 0x6

    const/16 v14, 0x3f4

    const-string v2, "New playlist"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v12, v15

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :cond_18
    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    :goto_f
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
