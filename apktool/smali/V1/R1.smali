.class public final LV1/R1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:Lcom/ar/music/app/data/Track;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LW1/b;

.field public final synthetic k:LW1/a;

.field public final synthetic l:Lcom/ar/music/app/data/LyricsDoc;

.field public final synthetic m:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLjava/lang/String;LV1/j4;LV1/S2;Lcom/ar/music/app/data/Track;Ljava/lang/String;LW1/b;LW1/a;Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/R1;->d:Z

    iput-object p2, p0, LV1/R1;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/R1;->f:LV1/j4;

    iput-object p4, p0, LV1/R1;->g:LV1/S2;

    iput-object p5, p0, LV1/R1;->h:Lcom/ar/music/app/data/Track;

    iput-object p6, p0, LV1/R1;->i:Ljava/lang/String;

    iput-object p7, p0, LV1/R1;->j:LW1/b;

    iput-object p8, p0, LV1/R1;->k:LW1/a;

    iput-object p9, p0, LV1/R1;->l:Lcom/ar/music/app/data/LyricsDoc;

    iput-object p10, p0, LV1/R1;->m:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 88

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

    goto/16 :goto_1c

    :cond_1
    :goto_0
    sget-object v1, LV/b;->d:LV/i;

    sget-object v14, LV/b;->n:LV/h;

    sget-object v10, LV/b;->p:LV/g;

    sget-object v13, LJ/l;->a:LJ/W;

    iget-object v11, v0, LV1/R1;->i:Ljava/lang/String;

    iget-object v8, v0, LV1/R1;->g:LV1/S2;

    iget-object v7, v0, LV1/R1;->h:Lcom/ar/music/app/data/Track;

    sget-object v6, LV/n;->a:LV/n;

    const/4 v5, 0x0

    move-object/from16 p1, v13

    iget-boolean v2, v0, LV1/R1;->d:Z

    const-string v12, " \u00b7 "

    const-string v16, "Paused"

    const-string v17, "Now playing"

    iget-object v9, v0, LV1/R1;->m:Ljava/lang/String;

    move-object/from16 v21, v9

    iget-object v9, v0, LV1/R1;->l:Lcom/ar/music/app/data/LyricsDoc;

    move-object/from16 v22, v9

    iget-object v9, v0, LV1/R1;->k:LW1/a;

    move-object/from16 v23, v8

    iget-object v8, v0, LV1/R1;->j:LW1/b;

    iget-object v13, v0, LV1/R1;->f:LV1/j4;

    iget-object v4, v0, LV1/R1;->e:Ljava/lang/String;

    move-object/from16 v20, v4

    if-eqz v2, :cond_17

    const v2, 0x3b09b73c

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    sget-object v2, Lt/i;->c:Lt/c;

    invoke-static {v2, v10, v15, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v28, v9

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v29, v8

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    move-object/from16 v30, v11

    iget-boolean v11, v15, LJ/p;->O:Z

    if-nez v11, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v31, v12

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    goto :goto_2

    :cond_3
    move-object/from16 v31, v12

    :goto_2
    invoke-static {v5, v15, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v11, Lu0/j;->d:Lu0/h;

    invoke-static {v11, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v0, v14, v15, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v12

    iget v5, v15, LJ/p;->P:I

    move-object/from16 v32, v14

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v14

    move-object/from16 v33, v0

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v34, v13

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_5

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v8, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-nez v12, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_7

    :cond_6
    invoke-static {v5, v15, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v11, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x4e

    int-to-float v0, v0

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    const/16 v12, 0x14

    int-to-float v12, v12

    invoke-static {v12}, Lx/e;->a(F)Lx/d;

    move-result-object v13

    invoke-static {v5, v13}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    const/4 v13, 0x0

    invoke-static {v1, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v13, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v18, v2

    iget-boolean v2, v15, LJ/p;->O:Z

    if-eqz v2, :cond_8

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_4
    invoke-static {v8, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    :cond_9
    invoke-static {v13, v15, v13, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v11, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    const/16 v1, 0x1b0

    invoke-static {v7, v0, v12, v15, v1}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v6, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    move-object/from16 v12, v18

    const/4 v5, 0x0

    invoke-static {v12, v10, v15, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v10

    iget v12, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v14, v15, LJ/p;->O:Z

    if-eqz v14, :cond_b

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_5
    invoke-static {v8, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v15, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v10, v15, LJ/p;->O:Z

    if-nez v10, :cond_c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v10, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_d

    :cond_c
    invoke-static {v12, v15, v12, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v11, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v13, v34

    iget-boolean v2, v13, LV1/j4;->F:Z

    if-eqz v2, :cond_e

    move-object/from16 v2, v17

    goto :goto_6

    :cond_e
    move-object/from16 v2, v16

    :goto_6
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v12, v31

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v14, v30

    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v10, 0x0

    const/4 v12, 0x6

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/4 v0, 0x4

    move-object v1, v3

    move-object v3, v14

    move-object/from16 v37, v4

    move-object/from16 v27, v20

    const/high16 v14, 0x3f800000    # 1.0f

    move-object/from16 v4, v16

    move v0, v5

    move-object v5, v15

    move-object v0, v6

    move v6, v10

    move-object v10, v7

    move v7, v12

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v7, 0x2

    int-to-float v4, v7

    invoke-static {v0, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v10}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v5, v29

    iget-object v3, v5, LW1/b;->h:LD0/J;

    const/16 v6, 0x16

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v41

    const/16 v6, 0x19

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v48

    const/16 v50, 0x0

    const/16 v51, 0x0

    const-wide/16 v39, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const-wide/16 v46, 0x0

    const v52, 0xfdfffd

    move-object/from16 v38, v3

    invoke-static/range {v38 .. v52}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    move-object/from16 v12, v28

    iget-wide v6, v12, LW1/a;->b:J

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/4 v3, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v30, v6

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v53, v5

    move-object/from16 v54, v8

    move-object/from16 v5, v23

    move-object/from16 v8, v16

    move-object/from16 v57, v9

    move-object/from16 v56, v12

    move-object/from16 v12, v21

    move-object/from16 v55, v22

    move-object/from16 v9, v16

    move-object/from16 v28, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v59, v11

    move-object/from16 v58, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v60, p1

    move-object/from16 v61, v13

    move-object/from16 v13, v16

    move-object/from16 v62, v32

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0xc30

    const v26, 0xd7fa

    move/from16 v32, v4

    move-object/from16 v63, v5

    move-wide/from16 v4, v30

    move-object/from16 v22, v29

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    sget-object v8, LI0/y;->j:LI0/y;

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v13, v53

    iget-object v3, v13, LW1/b;->k:LD0/J;

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v17, 0x0

    const v19, 0xfffffb

    move-object/from16 v64, v13

    move-wide/from16 v13, v17

    move/from16 v17, v19

    invoke-static/range {v3 .. v17}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const v3, 0x1d9619c3

    move-object/from16 v15, p1

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    move-object/from16 v14, v63

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v13, v28

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v11, v60

    if-nez v3, :cond_f

    if-ne v4, v11, :cond_10

    :cond_f
    new-instance v4, LV1/P;

    const/4 v3, 0x6

    invoke-direct {v4, v14, v13, v3}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v20, v4

    check-cast v20, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v16, v0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v13, v56

    iget-wide v4, v13, LW1/a;->h:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v65, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v66, v13

    move-object/from16 v13, v16

    move-object/from16 v67, v14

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

    const/4 v2, 0x4

    int-to-float v12, v2

    invoke-static {v0, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v15, p1

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v2, 0x5

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static {v12}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v2, LV1/Q1;

    const/4 v5, 0x0

    move-object/from16 v9, v55

    move-object/from16 v11, v58

    invoke-direct {v2, v9, v11, v5}, LV1/Q1;-><init>(Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;I)V

    const v5, -0x22b8b57c

    invoke-static {v5, v2, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v15

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    const/4 v8, 0x6

    int-to-float v3, v8

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const v3, -0x21cfa464

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    if-eqz v27, :cond_16

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v0, v14}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v8, 0x7

    const/4 v5, 0x0

    const/4 v6, 0x0

    move v7, v12

    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v3

    move-object/from16 v4, v33

    move-object/from16 v6, v62

    const/16 v5, 0x30

    invoke-static {v4, v6, v15, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_11

    move-object/from16 v7, v57

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    :goto_7
    move-object/from16 v7, v54

    goto :goto_8

    :cond_11
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_7

    :goto_8
    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_12

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    :cond_12
    move-object/from16 v1, v37

    goto :goto_a

    :cond_13
    :goto_9
    move-object/from16 v1, v59

    goto :goto_b

    :goto_a
    invoke-static {v5, v15, v5, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_9

    :goto_b
    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v14}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 v4, v66

    iget-wide v4, v4, LW1/a;->l:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x0

    move-object v14, v1

    const-wide/16 v16, 0x0

    move-object v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v64

    iget-object v6, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move v6, v2

    move-object/from16 v2, v27

    move-object/from16 v23, v1

    move-object/from16 v28, v0

    move v0, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x33dc095d    # -4.2982028E7f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    move-object/from16 v15, v67

    invoke-virtual {v1, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_14

    move-object/from16 v2, v65

    if-ne v3, v2, :cond_15

    :cond_14
    new-instance v3, LV1/c1;

    const/16 v2, 0xe

    invoke-direct {v3, v15, v2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Retry"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_c
    const/4 v2, 0x0

    goto :goto_d

    :cond_16
    move-object/from16 v28, v0

    move v0, v2

    move-object v1, v15

    move-object/from16 v15, v67

    goto :goto_c

    :goto_d
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    move-object/from16 v3, v28

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v38

    const/16 v39, 0x0

    const/16 v43, 0xd

    const/16 v41, 0x0

    const/16 v42, 0x0

    move/from16 v40, v32

    invoke-static/range {v38 .. v43}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v4

    move-object/from16 v6, v61

    const/16 v5, 0x180

    invoke-static {v6, v15, v4, v1, v5}, Lm0/d;->k(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/4 v5, 0x1

    const/16 v7, 0xd80

    move-object v2, v6

    move-object v3, v15

    move-object v6, v1

    invoke-static/range {v2 .. v7}, Lm0/d;->s(LV1/j4;LV1/S2;LV/q;ZLJ/p;I)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    goto/16 :goto_1c

    :cond_17
    move-object/from16 v2, p1

    move-object v3, v6

    move-object v4, v9

    move-object v0, v13

    move-object v6, v14

    move-object/from16 v27, v20

    move-object/from16 v55, v22

    const/16 v5, 0x30

    move-object v13, v7

    move-object v9, v8

    move-object v14, v11

    const/4 v8, 0x6

    const/high16 v11, 0x3f800000    # 1.0f

    const v7, 0x3b2f3b6c

    invoke-virtual {v15, v7}, LJ/p;->V(I)V

    sget-object v7, LV/b;->q:LV/g;

    sget-object v8, Lt/i;->c:Lt/c;

    invoke-static {v8, v7, v15, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v7

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v11

    move-object/from16 v60, v2

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v19, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 p1, v8

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v56, v4

    iget-boolean v4, v15, LJ/p;->O:Z

    if-eqz v4, :cond_18

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_18
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_e
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    move-object/from16 v62, v6

    iget-boolean v6, v15, LJ/p;->O:Z

    if-nez v6, :cond_19

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v53, v9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1a

    goto :goto_f

    :cond_19
    move-object/from16 v53, v9

    :goto_f
    invoke-static {v5, v15, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    sget-object v9, Lu0/j;->d:Lu0/h;

    invoke-static {v9, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    sget-object v2, LV/b;->h:LV/i;

    const/4 v6, 0x0

    invoke-static {v2, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v6, v15, LJ/p;->P:I

    move-object/from16 v30, v14

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 v31, v12

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_1b

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_1b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_10
    invoke-static {v4, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_1c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v2, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    :cond_1c
    invoke-static {v6, v15, v6, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0xe4

    int-to-float v2, v2

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    const/4 v5, 0x0

    invoke-static {v1, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_1e

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_1e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_11
    invoke-static {v4, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_1f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    :cond_1f
    invoke-static {v5, v15, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_20
    invoke-static {v9, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getArtworkTransition()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v5

    const/16 v2, 0x1c

    int-to-float v6, v2

    const/16 v12, 0x6c00

    sget-object v14, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v68, v60

    move-object v2, v13

    move-object/from16 v69, v3

    move-object v3, v1

    move-object/from16 v70, v4

    move-object/from16 v1, v56

    move v4, v5

    move-object v5, v14

    move-object/from16 v14, v62

    const/16 v22, 0x2

    move-object v14, v7

    move-object v7, v15

    move-object/from16 v28, v13

    move-object/from16 v1, p1

    move-object v13, v8

    move v8, v12

    invoke-static/range {v2 .. v8}, Lm0/d;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FLJ/p;I)V

    const/4 v2, 0x1

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    const/16 v2, 0x10

    int-to-float v2, v2

    move-object/from16 v12, v69

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v12, v2, v15, v12, v8}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v1, v10, v15, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_21

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    :goto_12
    move-object/from16 v10, v70

    goto :goto_13

    :cond_21
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_12

    :goto_13
    invoke-static {v10, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v14, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_22

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    :cond_22
    invoke-static {v3, v15, v3, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    invoke-static {v9, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LV1/j4;->F:Z

    if-eqz v1, :cond_24

    move-object/from16 v1, v17

    goto :goto_14

    :cond_24
    move-object/from16 v1, v16

    :goto_14
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v31

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v30

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v6, 0x0

    const/4 v7, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v1, 0x4

    int-to-float v1, v1

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v28 .. v28}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v4, v53

    iget-object v3, v4, LW1/b;->g:LD0/J;

    const/16 v5, 0x1e

    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v38

    const/16 v5, 0x21

    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v45

    const/16 v47, 0x0

    const/16 v48, 0x0

    const-wide/16 v36, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v43, 0x0

    const v49, 0xfdfffd

    move-object/from16 v35, v3

    invoke-static/range {v35 .. v49}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    move-object/from16 v5, v56

    iget-wide v6, v5, LW1/a;->b:J

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/4 v3, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v30, v6

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move/from16 v17, v8

    move-object/from16 v8, v16

    move-object/from16 v71, v4

    move-object/from16 v72, v9

    move-object/from16 v4, v55

    move-object/from16 v9, v16

    move-object/from16 v73, v10

    move-object/from16 v10, v16

    const-wide/16 v24, 0x0

    move-object/from16 v76, v11

    move-object/from16 v74, v12

    move-object/from16 v75, v21

    move-wide/from16 v11, v24

    move-object/from16 v77, v13

    move-object/from16 p1, v28

    move-object/from16 v13, v16

    move-object/from16 v79, v14

    move-object/from16 v78, v62

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-object/from16 v80, v23

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0xc30

    const v26, 0xd7fa

    move-object/from16 v81, v4

    move-object/from16 v82, v5

    move-wide/from16 v4, v30

    move-object/from16 v22, v29

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, v74

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    move-object/from16 v15, p2

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v1

    sget-object v40, LI0/y;->j:LI0/y;

    const/16 v47, 0x0

    const/16 v48, 0x0

    move-object/from16 v14, v71

    iget-object v3, v14, LW1/b;->j:LD0/J;

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v43, 0x0

    const-wide/16 v45, 0x0

    const v49, 0xfffffb

    move-object/from16 v35, v3

    invoke-static/range {v35 .. v49}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/4 v3, 0x6

    int-to-float v13, v3

    invoke-static {v13}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v2, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    const v3, -0x33db33e8    # -4.320061E7f

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    move-object/from16 v11, v80

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v5, p1

    invoke-virtual {v15, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v12, v68

    if-nez v3, :cond_25

    if-ne v6, v12, :cond_26

    :cond_25
    new-instance v6, LV1/P;

    const/4 v3, 0x7

    invoke-direct {v6, v11, v5, v3}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    move-object v8, v6

    check-cast v8, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const/4 v5, 0x0

    const/4 v9, 0x7

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/4 v4, 0x2

    int-to-float v4, v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v3, v5, v4, v6}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v10, v82

    iget-wide v4, v10, LW1/a;->h:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move-object/from16 v83, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v85, v11

    move-object/from16 v84, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move/from16 v28, v13

    move-object/from16 v13, v16

    move-object/from16 v86, v14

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

    move-object/from16 v87, v2

    move-object v2, v1

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v1, 0x8

    int-to-float v1, v1

    move-object/from16 v15, v87

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p1

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v28 .. v28}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static/range {v28 .. v28}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v2, LV1/Q1;

    const/4 v5, 0x1

    move-object/from16 v6, v75

    move-object/from16 v7, v81

    invoke-direct {v2, v7, v6, v5}, LV1/Q1;-><init>(Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;I)V

    const v5, 0x21dd81bf

    invoke-static {v5, v2, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v14

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v14, v2}, LJ/p;->q(Z)V

    const v2, -0x21ce4c0e

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    const/16 v2, 0xa

    if-eqz v27, :cond_2c

    int-to-float v3, v2

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v15, v3, v14, v15, v13}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v4

    const/16 v5, 0xe

    int-to-float v5, v5

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    const v5, 0x3df5c28f    # 0.12f

    move-object/from16 v6, v83

    iget-wide v7, v6, LW1/a;->l:J

    invoke-static {v5, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v7

    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v4, v7, v8, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v4

    invoke-static {v4, v3, v1}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v3, Lt/i;->a:Lt/g0;

    move-object/from16 v4, v78

    const/16 v5, 0x30

    invoke-static {v3, v4, v14, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v7, v14, LJ/p;->O:Z

    if-eqz v7, :cond_27

    move-object/from16 v7, v77

    invoke-virtual {v14, v7}, LJ/p;->m(LD2/a;)V

    :goto_15
    move-object/from16 v7, v73

    goto :goto_16

    :cond_27
    invoke-virtual {v14}, LJ/p;->i0()V

    goto :goto_15

    :goto_16
    invoke-static {v7, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v79

    invoke-static {v3, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_28

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_29

    :cond_28
    move-object/from16 v3, v76

    goto :goto_18

    :cond_29
    :goto_17
    move-object/from16 v3, v72

    goto :goto_19

    :goto_18
    invoke-static {v4, v14, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_17

    :goto_19
    invoke-static {v3, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v13}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-wide v4, v6, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v1, 0x0

    move-object v13, v1

    move-object/from16 p1, v14

    move-object v14, v1

    const-wide/16 v16, 0x0

    move-object v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v2, v86

    iget-object v2, v2, LW1/b;->k:LD0/J;

    move-object/from16 v22, v2

    const/16 v24, 0x0

    move-object/from16 v2, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x33da971d    # -4.3361164E7f

    move-object/from16 v11, p1

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    move-object/from16 v12, v85

    invoke-virtual {v11, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2a

    move-object/from16 v2, v84

    if-ne v3, v2, :cond_2b

    :cond_2a
    new-instance v3, LV1/c1;

    const/16 v2, 0xf

    invoke-direct {v3, v12, v2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v11, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2b
    check-cast v3, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Retry"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v11

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    :goto_1a
    const/4 v2, 0x0

    goto :goto_1b

    :cond_2c
    move-object v11, v14

    move-object v1, v15

    move-object/from16 v12, v85

    goto :goto_1a

    :goto_1b
    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v2, v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v2, v11, v1, v3}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v2

    const/16 v4, 0x180

    invoke-static {v0, v12, v2, v11, v4}, Lm0/d;->k(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/4 v5, 0x0

    const/16 v7, 0xd80

    move-object v2, v0

    move-object v3, v12

    move-object v6, v11

    invoke-static/range {v2 .. v7}, Lm0/d;->s(LV1/j4;LV1/S2;LV/q;ZLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_1c
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
