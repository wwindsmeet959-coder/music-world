.class public final LV1/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:Ljava/lang/Integer;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:LV1/S2;

.field public final synthetic l:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Track;LW1/b;LW1/a;Ljava/lang/Integer;Ljava/lang/String;ZZLV1/S2;Ljava/util/ArrayList;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/a0;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/a0;->e:LW1/b;

    iput-object p3, p0, LV1/a0;->f:LW1/a;

    iput-object p4, p0, LV1/a0;->g:Ljava/lang/Integer;

    iput-object p5, p0, LV1/a0;->h:Ljava/lang/String;

    iput-boolean p6, p0, LV1/a0;->i:Z

    iput-boolean p7, p0, LV1/a0;->j:Z

    iput-object p8, p0, LV1/a0;->k:LV1/S2;

    iput-object p9, p0, LV1/a0;->l:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 54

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

    goto/16 :goto_9

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v4, 0x0

    invoke-static {v2, v3, v15, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v13, Lu0/j;->f:Lu0/h;

    invoke-static {v13, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->e:Lu0/h;

    invoke-static {v11, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v2}, Landroidx/compose/foundation/layout/a;->d(LV/q;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->d:LV/i;

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_5

    invoke-virtual {v15, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v13, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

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
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v5}, Landroidx/compose/foundation/layout/a;->d(LV/q;)LV/q;

    move-result-object v5

    const/16 v6, 0x12

    int-to-float v6, v6

    sget v7, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v7, v7, 0x1b0

    iget-object v8, v0, LV1/a0;->d:Lcom/ar/music/app/data/Track;

    invoke-static {v8, v5, v6, v15, v7}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const v5, -0x16ff4c6d

    invoke-virtual {v15, v5}, LJ/p;->V(I)V

    const/4 v7, 0x2

    const/16 v5, 0x8

    iget-object v6, v0, LV1/a0;->g:Ljava/lang/Integer;

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v7, v6}, LN2/o;->L0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v1, v3}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v3

    int-to-float v7, v5

    invoke-static {v3, v7}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v6, v3, v15, v4}, Lp3/d;->c(Ljava/lang/String;LV/q;LJ/p;I)V

    :cond_8
    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const v3, -0x16ff3bb7

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/a0;->h:Ljava/lang/String;

    if-nez v3, :cond_9

    goto :goto_3

    :cond_9
    sget-object v6, LV/b;->f:LV/i;

    invoke-virtual {v2, v1, v6}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v6

    int-to-float v7, v5

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v3, v6, v15, v4}, Lp3/d;->c(Ljava/lang/String;LV/q;LJ/p;I)V

    :goto_3
    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const v3, -0x16ff2750

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-boolean v3, v0, LV1/a0;->j:Z

    invoke-virtual {v15, v3}, LJ/p;->h(Z)Z

    move-result v6

    iget-object v7, v0, LV1/a0;->k:LV1/S2;

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    iget-object v9, v0, LV1/a0;->l:Ljava/util/ArrayList;

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    or-int v6, v6, v16

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v6, :cond_a

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v5, v6, :cond_b

    :cond_a
    new-instance v5, LV1/Z;

    const/16 v21, 0x0

    move-object/from16 v16, v5

    move/from16 v17, v3

    move-object/from16 v18, v7

    move-object/from16 v19, v8

    move-object/from16 v20, v9

    invoke-direct/range {v16 .. v21}, LV1/Z;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    move-object v3, v5

    check-cast v3, LD2/a;

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    sget-object v4, LV/b;->l:LV/i;

    invoke-virtual {v2, v1, v4}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v2

    const/16 v4, 0x8

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v4

    const/4 v9, 0x0

    const/16 v16, 0x38

    iget-boolean v2, v0, LV1/a0;->i:Z

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 p3, v14

    const/4 v14, 0x2

    move-object/from16 v27, v8

    move-object v8, v15

    const/high16 v28, 0x3f800000    # 1.0f

    move-object/from16 v29, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, Lp3/d;->h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V

    const/4 v4, 0x1

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    iget-object v5, v0, LV1/a0;->e:LW1/b;

    iget-object v3, v5, LW1/b;->j:LD0/J;

    sget-object v35, LI0/y;->j:LI0/y;

    const-wide/high16 v6, 0x402d000000000000L    # 14.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v33

    const/16 v43, 0x0

    const v44, 0xfffff9

    const-wide/16 v31, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v10, v0, LV1/a0;->f:LW1/a;

    iget-wide v8, v10, LW1/a;->b:J

    const/4 v3, 0x4

    int-to-float v6, v3

    const/4 v7, 0x0

    invoke-static {v1, v6, v7, v14}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    const-wide/16 v16, 0x0

    move/from16 v45, v6

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-wide/from16 v30, v8

    move-object/from16 v8, v16

    const/4 v9, 0x0

    move-object/from16 v46, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v47, v11

    move-object/from16 v48, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v49, v13

    move-object/from16 v13, v16

    move-object/from16 v50, p3

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x30

    move-object/from16 v51, v5

    move-wide/from16 v4, v30

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x2

    int-to-float v3, v2

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    move-object/from16 v15, p1

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v23

    move/from16 v14, v45

    const/4 v13, 0x0

    invoke-static {v1, v14, v13, v2}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v11, v46

    iget-wide v4, v11, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v52, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move/from16 v53, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v2, v51

    iget-object v2, v2, LW1/b;->k:LD0/J;

    move-object/from16 v22, v2

    const/16 v24, 0x30

    move-object/from16 v2, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v8, p1

    invoke-static {v8, v2}, Lt/b;->b(LJ/p;LV/q;)V

    move/from16 v3, v53

    const/4 v2, 0x2

    const/4 v4, 0x0

    invoke-static {v1, v3, v4, v2}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v16

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v20, v3

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v2, v8, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v8, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v8}, LJ/p;->Z()V

    iget-boolean v5, v8, LJ/p;->O:Z

    if-eqz v5, :cond_c

    move-object/from16 v5, v50

    invoke-virtual {v8, v5}, LJ/p;->m(LD2/a;)V

    :goto_4
    move-object/from16 v5, v49

    goto :goto_5

    :cond_c
    invoke-virtual {v8}, LJ/p;->i0()V

    goto :goto_4

    :goto_5
    invoke-static {v5, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v47

    invoke-static {v2, v8, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v8, LJ/p;->O:Z

    if-nez v2, :cond_d

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    :cond_d
    move-object/from16 v2, v48

    goto :goto_7

    :cond_e
    :goto_6
    move-object/from16 v2, v29

    goto :goto_8

    :goto_7
    invoke-static {v3, v8, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_6

    :goto_8
    invoke-static {v2, v8, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static/range {v28 .. v28}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x4

    move-object v5, v8

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    new-instance v4, Lc0/u;

    move-object/from16 v1, v52

    iget-wide v1, v1, LW1/a;->h:J

    invoke-direct {v4, v1, v2}, Lc0/u;-><init>(J)V

    const/4 v6, 0x6

    const/4 v7, 0x2

    const-string v2, "AR STREAM"

    const/4 v3, 0x0

    move-object v5, v8

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    :goto_9
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
