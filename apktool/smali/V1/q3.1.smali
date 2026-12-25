.class public final LV1/q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:LW1/a;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Lcom/ar/music/app/data/Track;

.field public final synthetic h:LW1/b;

.field public final synthetic i:Z

.field public final synthetic j:Lcom/ar/music/app/data/Settings;

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:I


# direct methods
.method public constructor <init>(LV1/j4;LW1/a;LV1/S2;Lcom/ar/music/app/data/Track;LW1/b;ZLcom/ar/music/app/data/Settings;ZZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/q3;->d:LV1/j4;

    iput-object p2, p0, LV1/q3;->e:LW1/a;

    iput-object p3, p0, LV1/q3;->f:LV1/S2;

    iput-object p4, p0, LV1/q3;->g:Lcom/ar/music/app/data/Track;

    iput-object p5, p0, LV1/q3;->h:LW1/b;

    iput-boolean p6, p0, LV1/q3;->i:Z

    iput-object p7, p0, LV1/q3;->j:Lcom/ar/music/app/data/Settings;

    iput-boolean p8, p0, LV1/q3;->k:Z

    iput-boolean p9, p0, LV1/q3;->l:Z

    iput p10, p0, LV1/q3;->m:I

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 112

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

    const/16 v14, 0x10

    if-ne v1, v14, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_30

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v2, v3, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    :cond_3
    invoke-static {v5, v15, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    sget-object v5, LV/b;->m:LV/h;

    sget-object v6, Lt/i;->a:Lt/g0;

    const/16 v14, 0x30

    invoke-static {v6, v5, v15, v14}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v14, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_5

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v12, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    :cond_6
    invoke-static {v14, v15, v14, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v8, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v14, Lt/g0;->b:Lt/g0;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    const/4 v13, 0x0

    invoke-static {v2, v3, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_8

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    :cond_9
    invoke-static {v3, v15, v3, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v8, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v7, v0, LV1/q3;->g:Lcom/ar/music/app/data/Track;

    invoke-virtual {v7}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v27, "Single"

    if-eqz v3, :cond_b

    move-object/from16 v2, v27

    :cond_b
    invoke-static {v7}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " \u00b7 "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v17, 0x0

    const/16 v18, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    move-object/from16 v28, v6

    move/from16 v6, v17

    move-object/from16 p3, v7

    move/from16 v7, v18

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x5

    int-to-float v4, v2

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    iget-object v5, v0, LV1/q3;->h:LW1/b;

    iget-object v3, v5, LW1/b;->g:LD0/J;

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v6

    if-eqz v6, :cond_c

    const/16 v6, 0x1b

    :goto_4
    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v6

    move-wide/from16 v33, v6

    goto :goto_5

    :cond_c
    const/16 v6, 0x20

    goto :goto_4

    :goto_5
    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v6

    if-eqz v6, :cond_d

    const/16 v6, 0x1e

    :goto_6
    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v6

    move-wide/from16 v40, v6

    goto :goto_7

    :cond_d
    const/16 v6, 0x23

    goto :goto_6

    :goto_7
    const/16 v43, 0x0

    const v44, 0xfdfffd

    const-wide/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v6, v0, LV1/q3;->e:LW1/a;

    move-object/from16 v17, v14

    move-object/from16 v16, v15

    iget-wide v14, v6, LW1/a;->b:J

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    const-wide/16 v18, 0x0

    move-object/from16 v45, v6

    move-wide/from16 v6, v18

    const/16 v18, 0x0

    move-object/from16 v46, v8

    move-object/from16 v8, v18

    move-object/from16 v47, v9

    move-object/from16 v9, v18

    move-object/from16 v48, v10

    move-object/from16 v10, v18

    const-wide/16 v18, 0x0

    move-object/from16 v49, v11

    move-object/from16 v50, v12

    move-wide/from16 v11, v18

    const/16 v18, 0x0

    move-object/from16 v13, v18

    move-wide/from16 v30, v14

    move-object/from16 v51, v17

    const/16 v15, 0x10

    move-object/from16 v14, v18

    const-wide/16 v17, 0x0

    move-object/from16 p1, v16

    move-wide/from16 v15, v17

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move/from16 v52, v4

    move-object/from16 v53, v5

    move-wide/from16 v4, v30

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v2, v52

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v15, p1

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v2, LV/b;->n:LV/h;

    const/4 v3, 0x6

    int-to-float v14, v3

    invoke-static {v14}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/16 v13, 0x36

    invoke-static {v3, v2, v15, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_e

    move-object/from16 v11, v49

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    :goto_8
    move-object/from16 v12, v50

    goto :goto_9

    :cond_e
    move-object/from16 v11, v49

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_8

    :goto_9
    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v10, v48

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_10

    :cond_f
    move-object/from16 v9, v47

    goto :goto_a

    :cond_10
    move-object/from16 v8, v46

    move-object/from16 v9, v47

    goto :goto_b

    :goto_a
    invoke-static {v4, v15, v4, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v8, v46

    :goto_b
    invoke-static {v8, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v22

    sget-object v35, LI0/y;->j:LI0/y;

    const/16 v43, 0x0

    const v44, 0xfffffb

    move-object/from16 v6, v53

    iget-object v3, v6, LW1/b;->k:LD0/J;

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    move-object/from16 v5, v51

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    invoke-virtual {v5, v4, v7}, Lt/g0;->g(FZ)LV/q;

    move-result-object v3

    invoke-static {v14}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v16

    const v3, 0x34a680ab

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v4, v0, LV1/q3;->f:LV1/S2;

    invoke-virtual {v15, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move/from16 v24, v14

    move-object/from16 v14, p3

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    or-int v3, v3, v17

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v49, v11

    sget-object v11, LJ/l;->a:LJ/W;

    if-nez v3, :cond_11

    if-ne v13, v11, :cond_12

    :cond_11
    new-instance v13, LV1/P;

    const/16 v3, 0xa

    invoke-direct {v13, v4, v14, v3}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object/from16 v20, v13

    check-cast v20, LD2/a;

    invoke-virtual {v15, v7}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/4 v13, 0x2

    move-object/from16 v16, v15

    int-to-float v15, v13

    move-object/from16 p3, v14

    const/4 v14, 0x0

    const/4 v13, 0x1

    invoke-static {v3, v14, v15, v13}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v46, v8

    move/from16 v17, v15

    move-object/from16 v15, v45

    iget-wide v7, v15, LW1/a;->h:J

    move-object/from16 v55, v4

    move-object/from16 v54, v5

    move-wide v4, v7

    const-wide/16 v7, 0x0

    move-object/from16 v56, v6

    move-wide v6, v7

    const/4 v8, 0x0

    move-object/from16 v57, v46

    move-object/from16 v58, v9

    move-object/from16 v9, v18

    move-object/from16 v59, v10

    move-object/from16 v10, v18

    const-wide/16 v18, 0x0

    move-object/from16 v62, v11

    move-object/from16 v61, v12

    move-object/from16 v60, v49

    move-wide/from16 v11, v18

    const/16 v18, 0x0

    move-object/from16 v13, v18

    move/from16 p1, v24

    move-object/from16 v14, v18

    const-wide/16 v18, 0x0

    move-object/from16 v63, v15

    move-object/from16 p2, v16

    move/from16 v64, v17

    move-wide/from16 v15, v18

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v65, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "\u00b7"

    const/4 v3, 0x0

    move-object/from16 v15, v63

    iget-wide v4, v15, LW1/a;->e:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v66, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v56

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, p2

    move-object v0, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_13

    move-object/from16 v2, v27

    :cond_13
    move-object/from16 v3, v54

    const/high16 v14, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    invoke-virtual {v3, v14, v15}, Lt/g0;->g(FZ)LV/q;

    move-result-object v3

    invoke-static/range {p1 .. p1}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    const v3, 0x34a6c7c9

    move-object/from16 v13, p2

    invoke-virtual {v13, v3}, LJ/p;->V(I)V

    move-object/from16 v11, v55

    invoke-virtual {v13, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v12, p3

    invoke-virtual {v13, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_14

    move-object/from16 v3, v62

    if-ne v4, v3, :cond_15

    goto :goto_c

    :cond_14
    move-object/from16 v3, v62

    :goto_c
    new-instance v4, LV1/P;

    const/16 v6, 0xb

    invoke-direct {v4, v11, v12, v6}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v13, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    move-object v9, v4

    check-cast v9, LD2/a;

    invoke-virtual {v13, v15}, LJ/p;->q(Z)V

    const/4 v6, 0x0

    const/4 v10, 0x7

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    move/from16 v10, v64

    const/4 v8, 0x1

    const/4 v9, 0x0

    invoke-static {v4, v9, v10, v8}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v4

    move-object v6, v3

    move-object v3, v4

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v7, v66

    iget-wide v4, v7, LW1/a;->c:J

    const-wide/16 v16, 0x0

    move-object/from16 v68, v6

    move-object/from16 v67, v7

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v8, v16

    move-object/from16 v9, v16

    move/from16 v69, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v71, v11

    move-object/from16 v70, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 p2, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v6, v0, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move-object/from16 v23, p2

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p2

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/16 v2, 0x8

    int-to-float v13, v2

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v12, v28

    move-object/from16 v10, v65

    const/16 v11, 0x30

    invoke-static {v12, v10, v15, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_16

    move-object/from16 v9, v60

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    :goto_d
    move-object/from16 v8, v61

    goto :goto_e

    :cond_16
    move-object/from16 v9, v60

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_d

    :goto_e
    invoke-static {v8, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v7, v59

    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_17

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    :cond_17
    move-object/from16 v6, v58

    goto :goto_f

    :cond_18
    move-object/from16 v4, v57

    move-object/from16 v6, v58

    goto :goto_10

    :goto_f
    invoke-static {v3, v15, v3, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v4, v57

    :goto_10
    invoke-static {v4, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object v5, v0

    move-object/from16 v0, p0

    iget-boolean v2, v0, LV1/q3;->i:Z

    if-eqz v2, :cond_19

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v3

    goto :goto_11

    :cond_19
    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v3

    :goto_11
    const/16 v11, 0x28

    int-to-float v11, v11

    const/16 v14, 0x13

    int-to-float v14, v14

    move-object/from16 v48, v7

    move-object/from16 v50, v8

    move/from16 v16, v13

    move-object/from16 v13, v67

    iget-wide v7, v13, LW1/a;->h:J

    move-object/from16 v46, v4

    move-object/from16 v53, v5

    if-eqz v2, :cond_1a

    move-wide v4, v7

    goto :goto_12

    :cond_1a
    iget-wide v4, v13, LW1/a;->b:J

    :goto_12
    if-eqz v2, :cond_1b

    const-string v2, "Remove from Liked Songs"

    :goto_13
    move-object/from16 v17, v2

    goto :goto_14

    :cond_1b
    const-string v2, "Add to Liked Songs"

    goto :goto_13

    :goto_14
    const v2, -0x1bb8ec44

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    move-object/from16 v2, v71

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v18

    move-object/from16 v45, v13

    move-object/from16 v13, v70

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    or-int v18, v18, v19

    move-object/from16 v47, v6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v18, :cond_1c

    move-wide/from16 v18, v7

    move-object/from16 v7, v68

    if-ne v6, v7, :cond_1d

    goto :goto_15

    :cond_1c
    move-wide/from16 v18, v7

    move-object/from16 v7, v68

    :goto_15
    new-instance v6, LV1/P;

    const/16 v8, 0xc

    invoke-direct {v6, v2, v13, v8}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v6, LD2/a;

    const/4 v8, 0x0

    invoke-virtual {v15, v8}, LJ/p;->q(Z)V

    move-object/from16 v62, v7

    new-instance v7, Lc0/u;

    invoke-direct {v7, v4, v5}, Lc0/u;-><init>(J)V

    const/high16 v20, 0xd80000

    const/16 v21, 0x234

    const/4 v4, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object v5, v2

    move-object v2, v3

    move-object v3, v6

    move-object/from16 v6, v46

    move-object/from16 v73, v5

    move-object/from16 v72, v53

    move-object/from16 v5, v17

    move-object/from16 v75, v6

    move-object/from16 v74, v47

    move/from16 v6, v22

    move-object/from16 v17, v7

    move-wide/from16 v27, v18

    move-object/from16 v76, v48

    move-object/from16 v77, v62

    move/from16 v7, v23

    move-object/from16 v78, v50

    move v8, v11

    move-object/from16 v79, v9

    move v9, v14

    move-object v14, v10

    move-object/from16 v10, v17

    move/from16 v17, v11

    move/from16 v11, v24

    move-object/from16 v80, v12

    move-object v12, v15

    move-object/from16 p3, v13

    move/from16 v82, v16

    move-object/from16 v81, v45

    move/from16 v13, v20

    move-object/from16 v83, v14

    const/4 v0, 0x1

    move/from16 v14, v21

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    move/from16 v2, v82

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, LE1/b;->N()Li0/f;

    move-result-object v2

    const/16 v3, 0x14

    int-to-float v9, v3

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "More options for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v3, -0x1bb8b061

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    move-object/from16 v14, v73

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v13, p3

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v12, v77

    if-nez v3, :cond_1e

    if-ne v4, v12, :cond_1f

    :cond_1e
    new-instance v4, LV1/P;

    const/16 v3, 0xd

    invoke-direct {v4, v14, v13, v3}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v11, 0x0

    invoke-virtual {v15, v11}, LJ/p;->q(Z)V

    const/high16 v16, 0xd80000

    const/16 v18, 0x334

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/16 v19, 0x0

    move/from16 v8, v17

    move/from16 v11, v19

    move-object/from16 v84, v12

    move-object v12, v15

    move-object/from16 v85, v13

    move/from16 v13, v16

    move-object/from16 v86, v14

    move/from16 v14, v18

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const v2, 0x25bd5851

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    move v14, v0

    move-object/from16 v0, p0

    iget-object v13, v0, LV1/q3;->d:LV1/j4;

    iget-object v2, v13, LV1/j4;->P:Ljava/lang/String;

    const/16 v11, 0xc

    if-eqz v2, :cond_25

    int-to-float v2, v11

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v1, v2, v15, v1, v12}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v3

    const/16 v4, 0x10

    int-to-float v4, v4

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v3, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    const v5, 0x3df5c28f    # 0.12f

    move-object/from16 v10, v81

    iget-wide v6, v10, LW1/a;->l:J

    invoke-static {v5, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v8

    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v3, v8, v9, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    int-to-float v5, v14

    const v8, 0x3e8f5c29    # 0.28f

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v6

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v5, v6, v7, v4}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v3

    const/16 v4, 0x9

    int-to-float v4, v4

    invoke-static {v3, v2, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    move-object/from16 v9, v80

    move-object/from16 v6, v83

    const/16 v8, 0x30

    invoke-static {v9, v6, v15, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_20

    move-object/from16 v7, v79

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    :goto_16
    move-object/from16 v14, v78

    goto :goto_17

    :cond_20
    move-object/from16 v7, v79

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_16

    :goto_17
    invoke-static {v14, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v76

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_21

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v5, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_22

    :cond_21
    move-object/from16 v8, v74

    goto :goto_19

    :cond_22
    move-object/from16 v8, v74

    :goto_18
    move-object/from16 v4, v75

    goto :goto_1a

    :goto_19
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_18

    :goto_1a
    invoke-static {v4, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    move-object v5, v3

    move-object v3, v2

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-object v2, v13, LV1/j4;->P:Ljava/lang/String;

    iget-wide v11, v10, LW1/a;->b:J

    move-object/from16 v88, v4

    move-object/from16 v87, v5

    move-wide v4, v11

    const-wide/16 v11, 0x0

    move-object/from16 v90, v6

    move-object/from16 v89, v7

    move-wide v6, v11

    const/4 v11, 0x0

    move-object v12, v8

    move-object v8, v11

    move-object/from16 v91, v9

    move-object v9, v11

    move-object/from16 v92, v10

    move-object v10, v11

    const-wide/16 v16, 0x0

    move-object/from16 v93, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v94, v13

    move-object/from16 v13, v16

    move-object/from16 v95, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v72

    iget-object v7, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v7

    const/16 v24, 0x0

    move-object/from16 v23, p2

    move-object/from16 v96, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x23b661b9

    move-object/from16 v15, p2

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    move-object/from16 v14, v86

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v13, v84

    if-nez v2, :cond_23

    if-ne v3, v13, :cond_24

    :cond_23
    new-instance v3, LV1/h3;

    const/4 v2, 0x6

    invoke-direct {v3, v14, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v3, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Retry"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v15

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v11, 0x1

    invoke-virtual {v15, v11}, LJ/p;->q(Z)V

    goto :goto_1b

    :cond_25
    move-object/from16 v94, v13

    move v11, v14

    move-object/from16 v96, v72

    move-object/from16 v93, v74

    move-object/from16 v88, v75

    move-object/from16 v87, v76

    move-object/from16 v95, v78

    move-object/from16 v89, v79

    move-object/from16 v91, v80

    move-object/from16 v92, v81

    move-object/from16 v90, v83

    move-object/from16 v13, v84

    move-object/from16 v14, v86

    const/4 v12, 0x0

    :goto_1b
    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/16 v2, 0xc

    int-to-float v10, v2

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v1, v10, v15, v1, v9}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v2

    const/16 v3, 0x180

    move-object/from16 v8, v94

    invoke-static {v8, v14, v2, v15, v3}, Lm0/d;->k(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const/4 v2, 0x4

    int-to-float v7, v2

    invoke-static {v1, v7, v15, v1, v9}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v4

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    const/16 v16, 0x180

    move-object v2, v8

    move-object v3, v14

    move-object v6, v15

    move/from16 v97, v7

    move/from16 v7, v16

    invoke-static/range {v2 .. v7}, Lm0/d;->s(LV1/j4;LV1/S2;LV/q;ZLJ/p;I)V

    move/from16 v2, v69

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    move/from16 v7, p1

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v5, v90

    move-object/from16 v3, v91

    const/16 v6, 0x30

    invoke-static {v3, v5, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_26

    move-object/from16 v9, v89

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    :goto_1c
    move-object/from16 v11, v95

    goto :goto_1d

    :cond_26
    move-object/from16 v9, v89

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_1c

    :goto_1d
    invoke-static {v11, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v87

    invoke-static {v3, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-nez v6, :cond_27

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v6, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_28

    :cond_27
    move-object/from16 v12, v93

    goto :goto_1e

    :cond_28
    move-object/from16 v6, v88

    move-object/from16 v12, v93

    goto :goto_1f

    :goto_1e
    invoke-static {v4, v15, v4, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v6, v88

    :goto_1f
    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v4, v0, LV1/q3;->j:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-nez v2, :cond_2a

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v2

    const v16, 0x3a83126f    # 0.001f

    cmpg-float v2, v2, v16

    if-gtz v2, :cond_29

    goto :goto_21

    :cond_29
    invoke-static {}, LE1/b;->T()Li0/f;

    move-result-object v2

    :goto_20
    move-object/from16 v48, v3

    goto :goto_22

    :cond_2a
    :goto_21
    invoke-static {}, Lp3/l;->P()Li0/f;

    move-result-object v2

    goto :goto_20

    :goto_22
    const/16 v3, 0x22

    int-to-float v3, v3

    move/from16 v16, v3

    const/16 v3, 0x12

    int-to-float v3, v3

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v17

    move-object/from16 v65, v5

    move-object/from16 v46, v6

    move-object/from16 v50, v11

    if-eqz v17, :cond_2b

    move-wide/from16 v5, v27

    move-object/from16 v11, v92

    goto :goto_23

    :cond_2b
    move-object/from16 v11, v92

    iget-wide v5, v11, LW1/a;->c:J

    :goto_23
    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v17

    if-eqz v17, :cond_2c

    const-string v17, "Unmute"

    :goto_24
    move/from16 v18, v3

    goto :goto_25

    :cond_2c
    const-string v17, "Mute"

    goto :goto_24

    :goto_25
    const v3, 0x23b6c875

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v19, v4

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_2d

    if-ne v4, v13, :cond_2e

    :cond_2d
    new-instance v4, LV1/h3;

    const/4 v3, 0x7

    invoke-direct {v4, v14, v3}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2e
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    move/from16 p1, v7

    new-instance v7, Lc0/u;

    invoke-direct {v7, v5, v6}, Lc0/u;-><init>(J)V

    const/high16 v20, 0x30d80000

    const/16 v21, 0x34

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v98, v48

    move-object/from16 p2, v19

    move/from16 v19, v4

    move-object v4, v5

    move-object/from16 v99, v65

    move-object/from16 v5, v17

    move-object/from16 v100, v46

    move/from16 v30, p1

    move-object/from16 v17, v7

    move/from16 v7, v22

    move-object/from16 v101, v8

    move/from16 v8, v16

    move-object/from16 v102, v9

    const/high16 v29, 0x3f800000    # 1.0f

    move/from16 v9, v18

    move/from16 v103, v10

    move-object/from16 v10, v17

    move-object/from16 v105, v11

    move-object/from16 v104, v50

    move/from16 v11, v23

    move-object/from16 v106, v12

    move-object v12, v15

    move-object/from16 v107, v13

    move/from16 v13, v20

    move-object v0, v14

    move/from16 v14, v21

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-eqz v2, :cond_2f

    const/4 v2, 0x0

    goto :goto_26

    :cond_2f
    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v2

    :goto_26
    const v3, 0x23b6ff76

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v14, v107

    if-nez v3, :cond_30

    if-ne v4, v14, :cond_31

    :cond_30
    new-instance v4, LV1/A;

    const/4 v3, 0x4

    invoke-direct {v4, v0, v3}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_31
    move-object v3, v4

    check-cast v3, LD2/c;

    const/4 v13, 0x0

    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    invoke-static/range {v29 .. v29}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    move/from16 v12, v97

    const/4 v5, 0x2

    const/4 v11, 0x0

    invoke-static {v4, v12, v11, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v4

    const/16 v5, 0x1a

    int-to-float v7, v5

    const/high16 v9, 0x30000

    const/16 v10, 0x18

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v8, v15

    invoke-static/range {v2 .. v10}, LV1/C0;->m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-eqz v2, :cond_32

    move v2, v11

    goto :goto_27

    :cond_32
    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v2

    :goto_27
    const/16 v3, 0x64

    int-to-float v3, v3

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "%"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    const-wide/high16 v3, 0x4023000000000000L    # 9.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v34

    const-wide v3, 0x3fd3333333333333L    # 0.3

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v39

    const/16 v44, 0x0

    const v45, 0xffff7d

    move-object/from16 v3, v96

    iget-object v3, v3, LW1/b;->e:LD0/J;

    const-wide/16 v32, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    move-object/from16 v31, v3

    invoke-static/range {v31 .. v45}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    move/from16 v3, v16

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 v11, v105

    iget-wide v4, v11, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v108, v11

    move/from16 v109, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v110, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x30

    move-object/from16 v111, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v12, p1

    const/4 v13, 0x1

    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    move/from16 v2, v109

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v12, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v30 .. v30}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static/range {v30 .. v30}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v2, LV1/G3;

    const/4 v5, 0x3

    move-object/from16 v14, p2

    invoke-direct {v2, v5, v14}, LV1/G3;-><init>(ILjava/lang/Object;)V

    const v5, 0x6d27a5a5

    invoke-static {v5, v2, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v12

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    move/from16 v2, v103

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v12, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v3, v13, v12, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/16 v4, 0xa

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v12, v5}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v5, v101

    invoke-static {v5, v0, v12, v3}, La/a;->H(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v12, v5}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v3, v13, v12, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    move/from16 v2, v29

    invoke-static {v1, v4, v12, v1, v2}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v1

    sget-object v2, Lt/i;->f:Lt/d;

    move-object/from16 v4, v99

    const/16 v5, 0x36

    invoke-static {v2, v4, v12, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v4, v12, LJ/p;->P:I

    invoke-virtual {v12}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v12, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v12}, LJ/p;->Z()V

    iget-boolean v6, v12, LJ/p;->O:Z

    if-eqz v6, :cond_33

    move-object/from16 v6, v102

    invoke-virtual {v12, v6}, LJ/p;->m(LD2/a;)V

    :goto_28
    move-object/from16 v6, v104

    goto :goto_29

    :cond_33
    invoke-virtual {v12}, LJ/p;->i0()V

    goto :goto_28

    :goto_29
    invoke-static {v6, v12, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v98

    invoke-static {v2, v12, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v12, LJ/p;->O:Z

    if-nez v2, :cond_34

    invoke-virtual {v12}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_35

    :cond_34
    move-object/from16 v2, v106

    goto :goto_2b

    :cond_35
    :goto_2a
    move-object/from16 v2, v100

    goto :goto_2c

    :goto_2b
    invoke-static {v4, v12, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_2a

    :goto_2c
    invoke-static {v2, v12, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v14}, Lcom/ar/music/app/data/Settings;->getPlaybackSpeed()F

    move-result v1

    const v2, 0x23b7cdbf

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    invoke-virtual {v12, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v12}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_36

    move-object/from16 v2, v110

    if-ne v4, v2, :cond_37

    goto :goto_2d

    :cond_36
    move-object/from16 v2, v110

    :goto_2d
    new-instance v4, LV1/A;

    const/4 v5, 0x5

    invoke-direct {v4, v0, v5}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v12, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_37
    check-cast v4, LD2/c;

    invoke-virtual {v12, v3}, LJ/p;->q(Z)V

    const/16 v5, 0x30

    invoke-static {v1, v13, v4, v12, v5}, LV1/g4;->i(FZLD2/c;LJ/p;I)V

    move-object v1, v0

    move-object/from16 v0, p0

    iget-boolean v4, v0, LV1/q3;->k:Z

    iget-boolean v5, v0, LV1/q3;->l:Z

    if-eqz v4, :cond_38

    const-string v6, "Downloaded"

    goto :goto_2e

    :cond_38
    if-eqz v5, :cond_39

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Downloading\u2026 "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, v0, LV1/q3;->m:I

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v7, v111

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    goto :goto_2e

    :cond_39
    const-string v6, "Download"

    :goto_2e
    invoke-static {}, LG2/a;->y()Li0/f;

    move-result-object v7

    xor-int/lit8 v8, v5, 0x1

    if-eqz v4, :cond_3a

    move-object/from16 v4, v108

    iget-wide v4, v4, LW1/a;->k:J

    goto :goto_2f

    :cond_3a
    move-wide/from16 v4, v27

    :goto_2f
    const v9, 0x23b80741

    invoke-virtual {v12, v9}, LJ/p;->V(I)V

    invoke-virtual {v12, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v10, v85

    invoke-virtual {v12, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v9, v11

    invoke-virtual {v12}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_3b

    if-ne v11, v2, :cond_3c

    :cond_3b
    new-instance v11, LV1/P;

    const/16 v2, 0xe

    invoke-direct {v11, v1, v10, v2}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v12, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3c
    move-object v1, v11

    check-cast v1, LD2/a;

    invoke-virtual {v12, v3}, LJ/p;->q(Z)V

    new-instance v9, Lc0/u;

    invoke-direct {v9, v4, v5}, Lc0/u;-><init>(J)V

    const/4 v4, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x4

    move-object v2, v6

    move-object v3, v1

    move-object v5, v7

    move-object v6, v9

    move v7, v8

    move-object v8, v12

    move v9, v10

    move v10, v11

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    :goto_30
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
