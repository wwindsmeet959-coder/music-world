.class public final LV1/o3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LW1/a;

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:Z

.field public final synthetic g:LV1/S2;

.field public final synthetic h:LV1/j4;

.field public final synthetic i:LW1/b;

.field public final synthetic j:F


# direct methods
.method public constructor <init>(LW1/a;Lcom/ar/music/app/data/Track;ZLV1/S2;LV1/j4;LW1/b;F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/o3;->d:LW1/a;

    iput-object p2, p0, LV1/o3;->e:Lcom/ar/music/app/data/Track;

    iput-boolean p3, p0, LV1/o3;->f:Z

    iput-object p4, p0, LV1/o3;->g:LV1/S2;

    iput-object p5, p0, LV1/o3;->h:LV1/j4;

    iput-object p6, p0, LV1/o3;->i:LW1/b;

    iput p7, p0, LV1/o3;->j:F

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 48

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v1, 0x11

    and-int/2addr v2, v1

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, LJ/p;->Q()V

    move-object v1, v0

    goto/16 :goto_14

    :cond_1
    :goto_0
    sget-object v5, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v15, 0x0

    invoke-static {v2, v3, v4, v15}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v4, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v10, Lu0/k;->c:Lu0/j;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v10, v4, LJ/p;->O:Z

    if-eqz v10, :cond_2

    invoke-virtual {v4, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_1
    sget-object v13, Lu0/j;->f:Lu0/h;

    invoke-static {v13, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->e:Lu0/h;

    invoke-static {v11, v4, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v4, LJ/p;->O:Z

    if-nez v6, :cond_3

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    :cond_3
    invoke-static {v7, v4, v7, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v4, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v5, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    const/16 v7, 0xa

    int-to-float v7, v7

    const/4 v8, 0x6

    int-to-float v8, v8

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v6, v7, v1, v8, v1}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v1

    sget-object v6, LV/b;->n:LV/h;

    sget-object v7, Lt/i;->a:Lt/g0;

    const/16 v15, 0x30

    invoke-static {v7, v6, v4, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v15, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v4, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v4}, LJ/p;->Z()V

    move-object/from16 v16, v6

    iget-boolean v6, v4, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v4, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_2
    invoke-static {v13, v4, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v4, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v4, LJ/p;->O:Z

    if-nez v6, :cond_6

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7

    :cond_6
    invoke-static {v15, v4, v15, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v10, v4, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lt/g0;->b:Lt/g0;

    const/16 v6, 0x2e

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/16 v7, 0xd

    int-to-float v7, v7

    iget-object v15, v0, LV1/o3;->e:Lcom/ar/music/app/data/Track;

    const/16 v9, 0x1b0

    invoke-static {v15, v6, v7, v4, v9}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v6, 0xb

    int-to-float v9, v6

    invoke-static {v5, v9}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v4, v6}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v7

    const/4 v6, 0x0

    invoke-static {v2, v3, v4, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v4, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual {v4}, LJ/p;->Z()V

    move/from16 v17, v9

    iget-boolean v9, v4, LJ/p;->O:Z

    if-eqz v9, :cond_8

    invoke-virtual {v4, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_3
    invoke-static {v13, v4, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v4, LJ/p;->O:Z

    if-nez v2, :cond_9

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    :cond_9
    invoke-static {v3, v4, v3, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v10, v4, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/16 v3, 0x36

    move-object/from16 v6, v16

    invoke-static {v2, v6, v4, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v4, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v8, v4, LJ/p;->O:Z

    if-eqz v8, :cond_b

    invoke-virtual {v4, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_b
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_4
    invoke-static {v13, v4, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v4, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    invoke-static {v3, v4, v3, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v10, v4, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v15}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    iget-object v9, v0, LV1/o3;->i:LW1/b;

    iget-object v3, v9, LW1/b;->j:LD0/J;

    sget-object v23, LI0/y;->j:LI0/y;

    const/16 v6, 0xe

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v21

    const/16 v31, 0x0

    const v32, 0xfffff9

    const-wide/16 v19, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    move-object/from16 v18, v3

    invoke-static/range {v18 .. v32}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v8, v0, LV1/o3;->d:LW1/a;

    iget-wide v6, v8, LW1/a;->b:J

    move-object/from16 v16, v8

    const/4 v3, 0x0

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-virtual {v1, v8, v3}, Lt/g0;->g(FZ)LV/q;

    move-result-object v1

    move/from16 v18, v3

    move-object v3, v1

    const/16 v25, 0xc30

    const v26, 0xd7f8

    const-wide/16 v19, 0x0

    move-wide/from16 v27, v6

    move-wide/from16 v6, v19

    const/4 v1, 0x0

    move-object/from16 v33, v16

    move/from16 v16, v8

    move-object v8, v1

    move-object/from16 v34, v9

    move/from16 v29, v17

    move-object v9, v1

    move-object/from16 v35, v10

    move-object v10, v1

    const-wide/16 v16, 0x0

    move-object v1, v11

    move-object/from16 v36, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v37, v13

    move-object/from16 v13, v16

    move-object/from16 v38, v14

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

    move-object/from16 p3, v4

    move-object/from16 v39, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p3

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    iget-object v15, v0, LV1/o3;->h:LV1/j4;

    iget-boolean v2, v15, LV1/j4;->F:Z

    if-eqz v2, :cond_e

    const v2, -0x4c3417c5

    move-object/from16 v14, p3

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    const/4 v2, 0x2

    int-to-float v7, v2

    const v10, 0x36c06

    const/4 v11, 0x6

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x3

    move/from16 v8, v29

    move-object v9, v14

    invoke-static/range {v2 .. v11}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    const/4 v13, 0x0

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    move-object/from16 v12, v33

    move-object/from16 v11, v39

    goto :goto_5

    :cond_e
    move-object/from16 v14, p3

    const/4 v13, 0x0

    const v2, -0x4c320fac

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-static {}, Lp3/d;->G()Li0/f;

    move-result-object v2

    const/16 v3, 0xc

    int-to-float v3, v3

    move-object/from16 v11, v39

    invoke-static {v11, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    move-object/from16 v12, v33

    iget-wide v5, v12, LW1/a;->d:J

    const/16 v8, 0x1b0

    const/4 v3, 0x0

    move-object v7, v14

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    :goto_5
    const/4 v4, 0x1

    invoke-virtual {v14, v4}, LJ/p;->q(Z)V

    iget-object v2, v15, LV1/j4;->P:Ljava/lang/String;

    if-nez v2, :cond_f

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v3

    move-object v5, v3

    goto :goto_6

    :cond_f
    move-object v5, v2

    :goto_6
    const-wide/high16 v6, 0x4027000000000000L    # 11.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    move-object/from16 v3, v34

    iget-object v3, v3, LW1/b;->k:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    if-eqz v2, :cond_10

    iget-wide v2, v12, LW1/a;->l:J

    :goto_7
    move-wide/from16 v27, v2

    goto :goto_8

    :cond_10
    iget-wide v2, v12, LW1/a;->c:J

    goto :goto_7

    :goto_8
    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object v2, v11

    move-object/from16 v40, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 p3, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v41, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v42, v2

    move-object v2, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p3

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p3

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    iget-boolean v2, v0, LV1/o3;->f:Z

    if-eqz v2, :cond_11

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v3

    goto :goto_9

    :cond_11
    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v3

    :goto_9
    const/16 v4, 0x22

    int-to-float v8, v4

    const/16 v4, 0x11

    int-to-float v9, v4

    move-object/from16 v13, v40

    iget-wide v11, v13, LW1/a;->h:J

    if-eqz v2, :cond_12

    move-wide v4, v11

    goto :goto_a

    :cond_12
    iget-wide v4, v13, LW1/a;->d:J

    :goto_a
    if-eqz v2, :cond_13

    const-string v2, "Remove from Liked Songs"

    :goto_b
    move-object v6, v2

    goto :goto_c

    :cond_13
    const-string v2, "Add to Liked Songs"

    goto :goto_b

    :goto_c
    const v2, 0x18606264    # 2.9000996E-24f

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v10, v0, LV1/o3;->g:LV1/S2;

    invoke-virtual {v15, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    move-object/from16 v7, p2

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    or-int v2, v2, v16

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v33, v13

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v2, :cond_14

    if-ne v14, v13, :cond_15

    :cond_14
    new-instance v14, LV1/P;

    const/16 v2, 0x9

    invoke-direct {v14, v10, v7, v2}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    move-object v7, v14

    check-cast v7, LD2/a;

    const/4 v14, 0x0

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    new-instance v2, Lc0/u;

    invoke-direct {v2, v4, v5}, Lc0/u;-><init>(J)V

    const/high16 v16, 0x30d80000

    const/16 v17, 0x34

    const/4 v4, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v21, v2

    move-object v2, v3

    move-object v3, v7

    move-object v5, v6

    move/from16 v6, v18

    move/from16 v7, v19

    move-object/from16 v43, v10

    move-object/from16 v10, v21

    move-wide/from16 v44, v11

    move/from16 v11, v20

    move-object v12, v15

    move-object/from16 v47, v13

    move-object/from16 v46, v33

    move/from16 v13, v16

    move v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const v2, 0x186092fc

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    move-object/from16 v11, v43

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v12, v47

    if-nez v2, :cond_16

    if-ne v3, v12, :cond_17

    :cond_16
    new-instance v3, LV1/h3;

    const/4 v2, 0x4

    invoke-direct {v3, v11, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, LD2/a;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v2, 0x28

    int-to-float v5, v2

    move-object/from16 v2, v41

    iget-boolean v2, v2, LV1/j4;->F:Z

    if-eqz v2, :cond_18

    const-string v4, "Pause"

    :goto_d
    move-object v7, v4

    goto :goto_e

    :cond_18
    const-string v4, "Play"

    goto :goto_d

    :goto_e
    const/16 v9, 0xc00

    const/16 v10, 0x14

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v8, v15

    invoke-static/range {v2 .. v10}, Lp3/d;->h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V

    invoke-static {}, Lp3/l;->K()Li0/f;

    move-result-object v2

    const/16 v3, 0x26

    int-to-float v8, v3

    const/16 v3, 0x16

    int-to-float v9, v3

    const v3, 0x1860ad76

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_19

    if-ne v4, v12, :cond_1a

    :cond_19
    new-instance v4, LV1/h3;

    const/4 v3, 0x5

    invoke-direct {v4, v11, v3}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object v3, v4

    check-cast v3, LD2/a;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    new-instance v10, Lc0/u;

    move-object/from16 v14, v46

    iget-wide v4, v14, LW1/a;->b:J

    invoke-direct {v10, v4, v5}, Lc0/u;-><init>(J)V

    const v13, 0x30d80c00

    const/16 v16, 0x34

    const/4 v4, 0x0

    const-string v5, "Next track"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v11, 0x0

    move-object v12, v15

    move-object v0, v14

    move/from16 v14, v16

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    move-object/from16 v3, v42

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const-wide/high16 v5, 0x4004000000000000L    # 2.5

    double-to-float v5, v5

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    sget-object v6, Lc0/p;->a:LI0/E;

    iget-wide v7, v0, LW1/a;->f:J

    invoke-static {v4, v7, v8, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->d:LV/i;

    const/4 v7, 0x0

    invoke-static {v6, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v10, v15, LJ/p;->O:Z

    if-eqz v10, :cond_1b

    move-object/from16 v10, v38

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    :goto_f
    move-object/from16 v10, v37

    goto :goto_10

    :cond_1b
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_f

    :goto_10
    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_1c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    :cond_1c
    move-object/from16 v1, v36

    goto :goto_12

    :cond_1d
    :goto_11
    move-object/from16 v1, v35

    goto :goto_13

    :goto_12
    invoke-static {v8, v15, v8, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_11

    :goto_13
    invoke-static {v1, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, p0

    move v4, v7

    iget v6, v1, LV1/o3;->j:F

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    new-instance v5, Lc0/u;

    move-wide/from16 v6, v44

    invoke-direct {v5, v6, v7}, Lc0/u;-><init>(J)V

    new-instance v6, Lc0/u;

    iget-wide v7, v0, LW1/a;->i:J

    invoke-direct {v6, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LI0/E;->m(Ljava/util/List;)Lc0/C;

    move-result-object v0

    invoke-static {v3, v0}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v0

    invoke-static {v0, v15, v4}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    :goto_14
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
