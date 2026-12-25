.class public final LV1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;


# direct methods
.method public constructor <init>(ZLW1/b;LW1/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/h;->d:Z

    iput-object p2, p0, LV1/h;->e:LW1/b;

    iput-object p3, p0, LV1/h;->f:LW1/a;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 53

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    check-cast v2, Lt/r;

    move-object/from16 v5, p2

    check-cast v5, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "$this$GlassPanel"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v3, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_1

    invoke-virtual {v5}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v5}, LJ/p;->Q()V

    goto/16 :goto_12

    :cond_1
    :goto_0
    sget-object v2, LV/b;->q:LV/g;

    sget-object v6, LV/n;->a:LV/n;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v6, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    sget-object v4, Lt/i;->c:Lt/c;

    const/16 v7, 0x30

    invoke-static {v4, v2, v5, v7}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v5, LJ/p;->P:I

    invoke-virtual {v5}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v5, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual {v5}, LJ/p;->Z()V

    iget-boolean v9, v5, LJ/p;->O:Z

    if-eqz v9, :cond_2

    invoke-virtual {v5, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v5}, LJ/p;->i0()V

    :goto_1
    sget-object v14, Lu0/j;->f:Lu0/h;

    invoke-static {v14, v5, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v5, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v5, LJ/p;->O:Z

    if-nez v8, :cond_3

    invoke-virtual {v5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    :cond_3
    invoke-static {v4, v5, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v13, Lu0/j;->d:Lu0/h;

    invoke-static {v13, v5, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v11, v0, LV1/h;->d:Z

    if-eqz v11, :cond_5

    const/16 v3, 0x60

    :goto_2
    int-to-float v3, v3

    goto :goto_3

    :cond_5
    const/16 v3, 0x74

    goto :goto_2

    :goto_3
    invoke-static {v6, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    sget-object v10, Lx/e;->a:Lx/d;

    invoke-static {v3, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    const-wide v8, 0xffe0653bL

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    new-instance v4, Lc0/u;

    invoke-direct {v4, v8, v9}, Lc0/u;-><init>(J)V

    const-wide v8, 0xffa53f1cL

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    new-instance v7, Lc0/u;

    invoke-direct {v7, v8, v9}, Lc0/u;-><init>(J)V

    const-wide v8, 0xff5b2233L

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    new-instance v1, Lc0/u;

    invoke-direct {v1, v8, v9}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v7, v1}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v17

    new-instance v1, Lc0/C;

    const/16 v18, 0x0

    const-wide v21, 0x7f8000007f800000L    # 1.404448428688076E306

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    move-object/from16 v16, v1

    invoke-direct/range {v16 .. v23}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v3, v1}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v1

    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    double-to-float v3, v3

    sget-wide v7, Lc0/u;->d:J

    const v4, 0x3eb33333    # 0.35f

    move/from16 v16, v11

    move-object/from16 p2, v12

    invoke-static {v4, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v11

    invoke-static {v1, v3, v11, v12, v10}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v5, LJ/p;->P:I

    invoke-virtual {v5}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v5, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v5}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_6

    invoke-virtual {v5, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual {v5}, LJ/p;->i0()V

    :goto_4
    invoke-static {v14, v5, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v5, LJ/p;->O:Z

    if-nez v3, :cond_7

    invoke-virtual {v5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v3, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    :cond_7
    move-object/from16 v12, p2

    goto :goto_5

    :cond_8
    move-object/from16 v12, p2

    goto :goto_6

    :goto_5
    invoke-static {v4, v5, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :goto_6
    invoke-static {v13, v5, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/h;->e:LW1/b;

    iget-object v3, v1, LW1/b;->g:LD0/J;

    if-eqz v16, :cond_9

    const/16 v4, 0x28

    :goto_7
    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v17

    move-wide/from16 v32, v17

    goto :goto_8

    :cond_9
    const/16 v4, 0x30

    goto :goto_7

    :goto_8
    new-instance v4, LI0/s;

    const/4 v11, 0x1

    invoke-direct {v4, v11}, LI0/s;-><init>(I)V

    const/16 v42, 0x0

    const v43, 0xfffff5

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v3

    move-object/from16 v35, v4

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v26, 0x0

    const v27, 0xfffa

    const-string v3, "N"

    const/4 v4, 0x0

    const-wide/16 v17, 0x0

    move-wide/from16 v29, v7

    move-wide/from16 v7, v17

    const/4 v9, 0x0

    const/16 v17, 0x0

    move-object/from16 v44, v10

    move-object/from16 v10, v17

    move/from16 v31, v16

    move-object/from16 v11, v17

    const-wide/16 v16, 0x0

    move-object/from16 v45, v12

    move-object/from16 v46, v13

    move-wide/from16 v12, v16

    const/16 v16, 0x0

    move-object/from16 v47, v14

    move-object/from16 v14, v16

    move-object/from16 v48, v15

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x186

    move-object/from16 p1, v5

    move-object/from16 v49, v6

    move-wide/from16 v5, v29

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/16 v3, 0xe

    int-to-float v12, v3

    move-object/from16 v13, v49

    invoke-static {v13, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v31, :cond_a

    const/16 v3, 0x1c

    :goto_9
    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v3

    move-wide/from16 v32, v3

    goto :goto_a

    :cond_a
    const/16 v3, 0x22

    goto :goto_9

    :goto_a
    const/16 v42, 0x0

    const v43, 0xfffffd

    iget-object v3, v1, LW1/b;->g:LD0/J;

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v3

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    iget-object v11, v0, LV1/h;->f:LW1/a;

    const/16 v26, 0x0

    const v27, 0xfffa

    const-string v3, "Nishant"

    const/4 v4, 0x0

    iget-wide v5, v11, LW1/a;->b:J

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v16, 0x0

    move-object/from16 v50, v11

    move-object/from16 v11, v16

    const-wide/16 v16, 0x0

    move/from16 v52, v12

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

    const/16 v25, 0x6

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v3, 0x4

    int-to-float v3, v3

    move-object/from16 v4, v51

    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v15, p1

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v3, v44

    invoke-static {v4, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    sget-object v5, Lc0/p;->a:LI0/E;

    move-object/from16 v10, v50

    iget-wide v6, v10, LW1/a;->j:J

    invoke-static {v3, v6, v7, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/16 v5, 0xc

    int-to-float v5, v5

    const/4 v6, 0x5

    int-to-float v6, v6

    invoke-static {v3, v5, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v5, LV/b;->n:LV/h;

    const/4 v6, 0x6

    int-to-float v6, v6

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    const/16 v7, 0x36

    invoke-static {v6, v5, v15, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_b

    move-object/from16 v8, v48

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    :goto_b
    move-object/from16 v8, v47

    goto :goto_c

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_b

    :goto_c
    invoke-static {v8, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    move-object/from16 v2, v45

    goto :goto_e

    :cond_d
    :goto_d
    move-object/from16 v2, v46

    goto :goto_f

    :goto_e
    invoke-static {v6, v15, v6, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_d

    :goto_f
    invoke-static {v2, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, La/a;->k:Li0/f;

    if-eqz v2, :cond_e

    :goto_10
    move-object v3, v2

    move/from16 v2, v52

    goto/16 :goto_11

    :cond_e
    new-instance v2, Li0/e;

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-string v17, "Rounded.Star"

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const/high16 v20, 0x41c00000    # 24.0f

    const/high16 v21, 0x41c00000    # 24.0f

    const-wide/16 v22, 0x0

    const/16 v26, 0x60

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v26}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v5, Lc0/u;->b:J

    invoke-direct {v3, v5, v6}, Lc0/S;-><init>(J)V

    new-instance v5, LE2/z;

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-direct {v5, v6, v7}, LE2/z;-><init>(IZ)V

    const/high16 v6, 0x41400000    # 12.0f

    const v7, 0x418a28f6    # 17.27f

    invoke-virtual {v5, v6, v7}, LE2/z;->m(FF)V

    const v8, 0x4084cccd    # 4.15f

    const v9, 0x4020a3d7    # 2.51f

    invoke-virtual {v5, v8, v9}, LE2/z;->l(FF)V

    const v19, 0x3fd851ec    # 1.69f

    const v20, -0x419eb852    # -0.22f

    const v17, 0x3f428f5c    # 0.76f

    const v18, 0x3eeb851f    # 0.46f

    const v21, 0x3fbeb852    # 1.49f

    const v22, -0x4075c28f    # -1.08f

    move-object/from16 v16, v5

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    const v8, -0x40733333    # -1.1f

    const v9, -0x3f68f5c3    # -4.72f

    invoke-virtual {v5, v8, v9}, LE2/z;->l(FF)V

    const v9, 0x406ae148    # 3.67f

    const v11, -0x3fb47ae1    # -3.18f

    invoke-virtual {v5, v9, v11}, LE2/z;->l(FF)V

    const v19, 0x3e9eb852    # 0.31f

    const v20, -0x4028f5c3    # -1.68f

    const v17, 0x3f2b851f    # 0.67f

    const v18, -0x40eb851f    # -0.58f

    const v21, -0x40ee147b    # -0.57f

    const/high16 v22, -0x40200000    # -1.75f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    const v11, -0x3f6570a4    # -4.83f

    const v12, -0x412e147b    # -0.41f

    invoke-virtual {v5, v11, v12}, LE2/z;->l(FF)V

    const v11, -0x400e147b    # -1.89f

    const v12, -0x3f7147ae    # -4.46f

    invoke-virtual {v5, v11, v12}, LE2/z;->l(FF)V

    const/high16 v19, -0x40400000    # -1.5f

    const v20, -0x40b0a3d7    # -0.81f

    const v17, -0x4151eb85    # -0.34f

    const v18, -0x40b0a3d7    # -0.81f

    const v21, -0x40147ae1    # -1.84f

    const/16 v22, 0x0

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    const v11, 0x41130a3d    # 9.19f

    const v12, 0x410a147b    # 8.63f

    invoke-virtual {v5, v11, v12}, LE2/z;->k(FF)V

    const v11, 0x408b851f    # 4.36f

    const v12, 0x4110a3d7    # 9.04f

    invoke-virtual {v5, v11, v12}, LE2/z;->k(FF)V

    const v19, -0x406147ae    # -1.24f

    const v20, 0x3f95c28f    # 1.17f

    const v17, -0x409eb852    # -0.88f

    const v18, 0x3d8f5c29    # 0.07f

    const v21, -0x40ee147b    # -0.57f

    const/high16 v22, 0x3fe00000    # 1.75f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    const v11, 0x404b851f    # 3.18f

    invoke-virtual {v5, v9, v11}, LE2/z;->l(FF)V

    const v9, 0x40970a3d    # 4.72f

    invoke-virtual {v5, v8, v9}, LE2/z;->l(FF)V

    const v19, 0x3f3ae148    # 0.73f

    const v20, 0x3fc51eb8    # 1.54f

    const v17, -0x41b33333    # -0.2f

    const v18, 0x3f5c28f6    # 0.86f

    const v21, 0x3fbeb852    # 1.49f

    const v22, 0x3f8a3d71    # 1.08f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v5, v6, v7}, LE2/z;->k(FF)V

    invoke-virtual {v5}, LE2/z;->f()V

    iget-object v5, v5, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v5, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v2

    sput-object v2, La/a;->k:Li0/f;

    goto/16 :goto_10

    :goto_11
    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    iget-wide v6, v10, LW1/a;->h:J

    const/16 v9, 0x1b0

    const/4 v4, 0x0

    move-object v8, v15

    invoke-static/range {v3 .. v9}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/16 v2, 0xa

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v2, 0x3fe6666666666666L    # 0.7

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v29, 0x0

    const v30, 0xffff7d

    iget-object v1, v1, LW1/b;->e:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v26, 0x0

    const v27, 0xfffa

    const-string v3, "Founder & Creator of AR MUSIC"

    const/4 v4, 0x0

    iget-wide v5, v10, LW1/a;->h:J

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v1, 0x0

    move-object v2, v15

    move-object v15, v1

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x6

    move-object/from16 v24, v2

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_12
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
