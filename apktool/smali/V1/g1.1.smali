.class public final LV1/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LW1/a;

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LW1/b;

.field public final synthetic h:Z

.field public final synthetic i:F


# direct methods
.method public constructor <init>(LW1/a;Lcom/ar/music/app/data/Track;LV1/S2;LW1/b;ZF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/g1;->d:LW1/a;

    iput-object p2, p0, LV1/g1;->e:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/g1;->f:LV1/S2;

    iput-object p4, p0, LV1/g1;->g:LW1/b;

    iput-boolean p5, p0, LV1/g1;->h:Z

    iput p6, p0, LV1/g1;->i:F

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 53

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

    goto/16 :goto_b

    :cond_1
    :goto_0
    sget-object v1, LV/b;->n:LV/h;

    sget-object v14, LV/n;->a:LV/n;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v1, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v3, 0x40

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    sget-object v9, LV/b;->d:LV/i;

    const/4 v8, 0x0

    invoke-static {v9, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_5

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v11, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    :cond_6
    invoke-static {v6, v15, v6, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v10, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    int-to-float v2, v2

    sget v5, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v5, v5, 0x1b0

    iget-object v8, v0, LV1/g1;->e:Lcom/ar/music/app/data/Track;

    invoke-static {v8, v3, v2, v15, v5}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v3, 0x1a

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    sget-object v5, LV/b;->h:LV/i;

    invoke-virtual {v4, v3, v5}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v3

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v3, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    move-object/from16 p2, v7

    sget-wide v6, Lc0/u;->b:J

    const v4, 0x3ed70a3d    # 0.42f

    invoke-static {v4, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v6

    sget-object v4, Lc0/p;->a:LI0/E;

    invoke-static {v3, v6, v7, v4}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v7, 0x0

    invoke-static {v5, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 p3, v4

    iget-boolean v4, v15, LJ/p;->O:Z

    if-eqz v4, :cond_8

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v11, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    :cond_9
    invoke-static {v6, v15, v6, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v10, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v3

    sget-wide v5, Lc0/u;->d:J

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v7, 0x0

    const/16 v16, 0xdb0

    move-object v2, v3

    move-object v3, v7

    move-object/from16 v7, p3

    move-object/from16 v27, p2

    move-object/from16 v28, v7

    const/16 v17, 0x0

    move-object v7, v15

    move-object/from16 p2, v8

    move-object/from16 p1, v9

    move/from16 v9, v17

    move/from16 v8, v16

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v4, 0x1

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const/16 v2, 0xb

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v6, LV/b;->p:LV/g;

    invoke-static {v3, v6, v15, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_b

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_4
    invoke-static {v11, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    :cond_c
    invoke-static {v6, v15, v6, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    iget-object v8, v0, LV1/g1;->g:LW1/b;

    iget-object v3, v8, LW1/b;->j:LD0/J;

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

    move-object/from16 v29, v3

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v6, v0, LV1/g1;->d:LW1/a;

    iget-wide v4, v6, LW1/a;->b:J

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v44, v6

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v45, v8

    move-object/from16 v8, v16

    move-object/from16 v46, p1

    move-object/from16 v9, v16

    move-object/from16 v47, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v48, v11

    move-object/from16 v49, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v50, v13

    move-object/from16 v13, v16

    move-object/from16 v51, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v15, v44

    iget-wide v4, v15, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v52, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v45

    iget-object v3, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x0

    move-object/from16 v23, p1

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x6425326f

    move-object/from16 v15, p1

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-boolean v2, v0, LV1/g1;->h:Z

    if-eqz v2, :cond_11

    const/4 v2, 0x7

    int-to-float v2, v2

    move-object/from16 v3, v51

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/4 v4, 0x3

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v5, v27

    invoke-static {v2, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    move-object/from16 v6, v52

    iget-wide v7, v6, LW1/a;->f:J

    move-object/from16 v9, v28

    invoke-static {v2, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    move-object/from16 v7, v46

    const/4 v8, 0x0

    invoke-static {v7, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v10, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_e

    move-object/from16 v12, v50

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    :goto_5
    move-object/from16 v12, v48

    goto :goto_6

    :cond_e
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_5

    :goto_6
    invoke-static {v12, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    :cond_f
    move-object/from16 v1, v49

    goto :goto_8

    :cond_10
    :goto_7
    move-object/from16 v1, v47

    goto :goto_9

    :goto_8
    invoke-static {v10, v15, v10, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_7

    :goto_9
    invoke-static {v1, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget v1, v0, LV1/g1;->i:F

    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v1, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LE1/b;->t(Ljava/lang/String;)J

    move-result-wide v2

    invoke-static {v1, v2, v3, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    invoke-static {v1, v15, v8}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    goto :goto_a

    :cond_11
    move-object/from16 v6, v52

    const/4 v1, 0x1

    const/4 v8, 0x0

    :goto_a
    invoke-virtual {v15, v8}, LJ/p;->q(Z)V

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->m0()Li0/f;

    move-result-object v2

    const/16 v3, 0x20

    int-to-float v9, v3

    const/16 v3, 0xf

    int-to-float v10, v3

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Open "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v3, -0x28ca2a5a    # -1.9992922E14f

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/g1;->f:LV1/S2;

    invoke-virtual {v15, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v7, p2

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v4, v11

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v4, :cond_12

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v11, v4, :cond_13

    :cond_12
    new-instance v11, LV1/P;

    const/4 v4, 0x5

    invoke-direct {v11, v3, v7, v4}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object v3, v11

    check-cast v3, LD2/a;

    invoke-virtual {v15, v8}, LJ/p;->q(Z)V

    new-instance v11, Lc0/u;

    iget-wide v6, v6, LW1/a;->d:J

    invoke-direct {v11, v6, v7}, Lc0/u;-><init>(J)V

    const/high16 v13, 0x30d80000

    const/16 v14, 0x34

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v12, 0x0

    move v8, v9

    move v9, v10

    move-object v10, v11

    move v11, v12

    move-object v12, v15

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    :goto_b
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
