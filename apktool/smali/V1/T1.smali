.class public final LV1/T1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LD2/c;

.field public final synthetic f:LW1/b;

.field public final synthetic g:LW1/a;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/ar/music/app/data/Track;

.field public final synthetic k:Lcom/ar/music/app/data/LyricsDoc;

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LV1/j4;

.field public final synthetic o:LV1/S2;

.field public final synthetic p:LJ/c0;


# direct methods
.method public constructor <init>(Ljava/lang/String;LD2/c;LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;LV1/j4;LV1/S2;LJ/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/T1;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/T1;->e:LD2/c;

    iput-object p3, p0, LV1/T1;->f:LW1/b;

    iput-object p4, p0, LV1/T1;->g:LW1/a;

    iput-object p5, p0, LV1/T1;->h:Ljava/lang/String;

    iput-object p6, p0, LV1/T1;->i:Ljava/lang/String;

    iput-object p7, p0, LV1/T1;->j:Lcom/ar/music/app/data/Track;

    iput-object p8, p0, LV1/T1;->k:Lcom/ar/music/app/data/LyricsDoc;

    iput-boolean p9, p0, LV1/T1;->l:Z

    iput-object p10, p0, LV1/T1;->m:Ljava/lang/String;

    iput-object p11, p0, LV1/T1;->n:LV1/j4;

    iput-object p12, p0, LV1/T1;->o:LV1/S2;

    iput-object p13, p0, LV1/T1;->p:LJ/c0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 94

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

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_1f

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v5, LV/b;->p:LV/g;

    const/4 v15, 0x0

    invoke-static {v3, v5, v4, v15}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v5, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v6

    sget-object v14, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v4, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v8, v4, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v4, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_1
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->e:Lu0/h;

    invoke-static {v12, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v4, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v5, v4, v5, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v4, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v6, 0x14

    int-to-float v8, v6

    const/16 v6, 0x12

    int-to-float v6, v6

    int-to-float v7, v2

    const/16 v9, 0x8

    int-to-float v9, v9

    invoke-static {v3, v8, v7, v6, v9}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v3

    sget-object v7, LV/b;->n:LV/h;

    move-object/from16 p2, v14

    sget-object v14, Lt/i;->f:Lt/d;

    move/from16 v16, v8

    const/16 v8, 0x36

    invoke-static {v14, v7, v4, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v15, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v4, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v4}, LJ/p;->Z()V

    move/from16 v19, v6

    iget-boolean v6, v4, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v4, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_2
    invoke-static {v11, v4, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v4, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v4, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v15, v4, v15, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v5, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/16 v8, 0x36

    invoke-static {v2, v7, v4, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v4, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v15

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v8, v4, LJ/p;->O:Z

    if-eqz v8, :cond_8

    invoke-virtual {v4, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_3
    invoke-static {v11, v4, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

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
    invoke-static {v3, v4, v3, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v5, v4, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    sget-object v15, Lx/e;->a:Lx/d;

    invoke-static {v2, v15}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    iget-object v8, v0, LV1/T1;->i:Ljava/lang/String;

    const-string v6, "classic"

    invoke-static {v8, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v20, v15

    const-string v15, "apple"

    move-object/from16 v21, v14

    iget-object v14, v0, LV1/T1;->g:LW1/a;

    move/from16 v23, v9

    move-object/from16 v22, v10

    if-eqz v3, :cond_c

    :cond_b
    iget-wide v9, v14, LW1/a;->h:J

    goto :goto_4

    :cond_c
    invoke-static {v8, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    iget-wide v9, v14, LW1/a;->b:J

    :goto_4
    sget-object v3, Lc0/p;->a:LI0/E;

    invoke-static {v2, v9, v10, v3}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v10, 0x0

    invoke-static {v2, v4, v10}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-static {v8}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v8, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v17, v15

    iget-object v15, v0, LV1/T1;->f:LW1/b;

    if-eqz v9, :cond_d

    iget-object v9, v15, LW1/b;->i:LD0/J;

    sget-object v29, LI0/y;->h:LI0/y;

    const/16 v24, 0x10

    invoke-static/range {v24 .. v24}, Lp3/l;->M(I)J

    move-result-wide v27

    const/16 v37, 0x0

    const v38, 0xfffff9

    const-wide/16 v25, 0x0

    :goto_5
    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    move-object/from16 v24, v9

    invoke-static/range {v24 .. v38}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v9

    move-object/from16 v27, v9

    move-object/from16 p3, v11

    move-object/from16 v24, v12

    goto :goto_6

    :cond_d
    iget-object v9, v15, LW1/b;->k:LD0/J;

    sget-object v29, LI0/y;->j:LI0/y;

    const/16 v37, 0x0

    const v38, 0xfffffb

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    goto :goto_5

    :goto_6
    iget-wide v11, v14, LW1/a;->b:J

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v9, 0x0

    move-object/from16 v39, v3

    move-object v3, v9

    const-wide/16 v28, 0x0

    move-object/from16 v41, v6

    move-object/from16 v40, v7

    move/from16 v9, v19

    move-wide/from16 v6, v28

    const/16 v19, 0x0

    move-object/from16 v28, v8

    move/from16 v42, v16

    move-object/from16 v8, v19

    const/16 v16, 0x0

    move/from16 v45, v9

    move/from16 v46, v23

    move-object/from16 v9, v16

    move/from16 v18, v10

    move-object/from16 v47, v22

    move-object/from16 v10, v16

    const-wide/16 v22, 0x0

    move-object/from16 v48, p3

    move-wide/from16 v29, v11

    move-object/from16 v49, v24

    move-wide/from16 v11, v22

    move-object/from16 v50, v13

    move-object/from16 v13, v16

    move-object/from16 v31, p2

    move-object/from16 v52, v14

    move-object/from16 v51, v21

    move-object/from16 v14, v16

    const-wide/16 v21, 0x0

    move-object/from16 v56, v15

    move-object/from16 v55, v17

    move-object/from16 v54, v20

    move-wide/from16 v15, v21

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v4

    move-object/from16 v57, v5

    move-wide/from16 v4, v29

    move-object/from16 v22, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v28 .. v28}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    move-object/from16 v15, v28

    goto :goto_7

    :sswitch_0
    const-string v2, "minimal"

    move-object/from16 v15, v28

    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_7

    :cond_e
    const-string v2, "Mono"

    goto :goto_8

    :sswitch_1
    move-object/from16 v15, v28

    move-object/from16 v2, v41

    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_7

    :cond_f
    const-string v2, "Editorial"

    goto :goto_8

    :sswitch_2
    move-object/from16 v15, v28

    move-object/from16 v2, v55

    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_7

    :cond_10
    const-string v2, "Soft focus"

    goto :goto_8

    :sswitch_3
    move-object/from16 v15, v28

    const-string v2, "holo"

    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    :goto_7
    const-string v2, "Word fill"

    goto :goto_8

    :cond_11
    const-string v2, "Iridescent"

    :goto_8
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "toUpperCase(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v14, v56

    iget-object v3, v14, LW1/b;->e:LD0/J;

    const-wide/high16 v32, 0x4021000000000000L    # 8.5

    invoke-static/range {v32 .. v33}, Lp3/l;->L(D)J

    move-result-wide v19

    const/4 v13, 0x1

    invoke-static {v13}, Lp3/l;->M(I)J

    move-result-wide v24

    const/16 v29, 0x0

    const v30, 0xffff7d

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    move-object/from16 v3, v54

    invoke-static {v1, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    move-object/from16 v11, v52

    iget-boolean v4, v11, LW1/a;->a:Z

    if-eqz v4, :cond_12

    sget-wide v4, Lc0/u;->d:J

    const v6, 0x3d8f5c29    # 0.07f

    :goto_9
    invoke-static {v6, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    move-object/from16 v6, v39

    goto :goto_a

    :cond_12
    sget-wide v4, Lc0/u;->b:J

    const v6, 0x3d4ccccd    # 0.05f

    goto :goto_9

    :goto_a
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v12, 0x3

    int-to-float v4, v12

    move/from16 v10, v46

    invoke-static {v3, v10, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-wide v4, v11, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move/from16 v58, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v59, v11

    move/from16 v27, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v61, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v28, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, p1

    const/4 v2, 0x1

    invoke-virtual {v3, v2}, LJ/p;->q(Z)V

    move/from16 v4, v58

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v3, v5}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v15, LJ/l;->a:LJ/W;

    const/4 v14, 0x4

    const-wide/high16 v29, 0x4027000000000000L    # 11.5

    iget-object v5, v0, LV1/T1;->d:Ljava/lang/String;

    iget-object v13, v0, LV1/T1;->h:Ljava/lang/String;

    if-eqz v5, :cond_19

    const v6, 0x342133c6

    invoke-virtual {v3, v6}, LJ/p;->V(I)V

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v1, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    const v4, 0x64c74dc8

    invoke-virtual {v3, v4}, LJ/p;->V(I)V

    iget-object v4, v0, LV1/T1;->e:LD2/c;

    invoke-virtual {v3, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v3, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_13

    if-ne v8, v15, :cond_14

    :cond_13
    new-instance v8, LV1/S1;

    const/4 v7, 0x0

    invoke-direct {v8, v7, v5, v4}, LV1/S1;-><init>(ILjava/lang/String;LD2/c;)V

    invoke-virtual {v3, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v10, v8

    check-cast v10, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v3, v12}, LJ/p;->q(Z)V

    const/4 v7, 0x0

    const/4 v11, 0x7

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v6 .. v11}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    int-to-float v5, v14

    invoke-static {v4, v5, v5}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    move-object/from16 v11, v40

    const/16 v10, 0x36

    invoke-static {v5, v11, v3, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v3, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v8, v3, LJ/p;->O:Z

    if-eqz v8, :cond_15

    move-object/from16 v9, v50

    invoke-virtual {v3, v9}, LJ/p;->m(LD2/a;)V

    :goto_b
    move-object/from16 v8, v48

    goto :goto_c

    :cond_15
    move-object/from16 v9, v50

    invoke-virtual {v3}, LJ/p;->i0()V

    goto :goto_b

    :goto_c
    invoke-static {v8, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v5, v49

    invoke-static {v5, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v7, v3, LJ/p;->O:Z

    if-nez v7, :cond_16

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v7, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17

    :cond_16
    move-object/from16 v2, v47

    goto :goto_e

    :cond_17
    move-object/from16 v2, v47

    :goto_d
    move-object/from16 v6, v57

    goto :goto_f

    :goto_e
    invoke-static {v6, v3, v6, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_d

    :goto_f
    invoke-static {v6, v3, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v29 .. v30}, Lp3/l;->L(D)J

    move-result-wide v65

    const/16 v75, 0x0

    const v76, 0xfffffd

    move-object/from16 v7, v61

    iget-object v4, v7, LW1/b;->k:LD0/J;

    const-wide/16 v63, 0x0

    const/16 v67, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    const-wide/16 v70, 0x0

    const-wide/16 v72, 0x0

    const/16 v74, 0x0

    move-object/from16 v62, v4

    invoke-static/range {v62 .. v76}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    move-object/from16 v40, v11

    const/high16 v4, 0x3f800000    # 1.0f

    float-to-double v10, v4

    const-wide/16 v16, 0x0

    cmpl-double v10, v10, v16

    if-lez v10, :cond_18

    new-instance v11, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const v10, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {v4, v10}, LE1/b;->z(FF)F

    move-result v10

    invoke-direct {v11, v10, v12}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v49, v5

    move-object/from16 v10, v59

    iget-wide v4, v10, LW1/a;->d:J

    move-object/from16 v77, v49

    const-wide/16 v16, 0x0

    move-object/from16 v78, v6

    move-object/from16 v79, v7

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v80, v8

    move-object/from16 v8, v16

    move-object/from16 v81, v9

    move-object/from16 v9, v16

    move-object/from16 v82, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v23, v11

    move-object/from16 v83, v40

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v34, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v84, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v85, v2

    move-object/from16 v2, v34

    move-object/from16 p1, v3

    move-object/from16 v3, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {}, Landroid/support/v4/media/session/b;->O()Li0/f;

    move-result-object v2

    const/16 v3, 0xc

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    const/16 v8, 0x1b0

    move-object/from16 v15, v82

    iget-wide v5, v15, LW1/a;->d:J

    move-object/from16 v7, p1

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    move-object/from16 v2, p1

    const/4 v14, 0x1

    invoke-virtual {v2, v14}, LJ/p;->q(Z)V

    const/4 v13, 0x0

    invoke-virtual {v2, v13}, LJ/p;->q(Z)V

    move-object/from16 v87, v15

    move-object/from16 v86, v79

    move-object v15, v2

    move/from16 v93, v14

    move v14, v13

    move/from16 v13, v93

    goto/16 :goto_10

    :cond_18
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "invalid weight 1.0; must be greater than zero"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_19
    move v14, v2

    move-object v2, v3

    move-object/from16 v34, v13

    move-object/from16 v84, v15

    move-object/from16 v83, v40

    move-object/from16 v85, v47

    move-object/from16 v80, v48

    move-object/from16 v77, v49

    move-object/from16 v81, v50

    move-object/from16 v78, v57

    move-object/from16 v15, v59

    move-object/from16 v79, v61

    const/4 v13, 0x0

    const v3, 0x342b7934

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    invoke-static/range {v29 .. v30}, Lp3/l;->L(D)J

    move-result-wide v55

    const/16 v65, 0x0

    const v66, 0xfffffd

    move-object/from16 v11, v79

    iget-object v3, v11, LW1/b;->k:LD0/J;

    const-wide/16 v53, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const-wide/16 v62, 0x0

    const/16 v64, 0x0

    move-object/from16 v52, v3

    invoke-static/range {v52 .. v66}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    iget-wide v4, v15, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v86, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v87, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v34

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    const/4 v14, 0x0

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v13, 0x1

    :goto_10
    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    const/4 v12, 0x0

    const/4 v11, 0x2

    move/from16 v10, v45

    invoke-static {v1, v10, v12, v11}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    const/4 v9, 0x6

    invoke-static {v9, v14, v15, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v2}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_1a

    int-to-float v3, v9

    :goto_11
    const/4 v4, 0x4

    goto :goto_12

    :cond_1a
    const/16 v3, 0xe

    int-to-float v3, v3

    goto :goto_11

    :goto_12
    int-to-float v4, v4

    invoke-static {v2, v3, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->d:LV/i;

    invoke-static {v3, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_1b

    move-object/from16 v8, v81

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    :goto_13
    move-object/from16 v6, v80

    goto :goto_14

    :cond_1b
    move-object/from16 v8, v81

    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_13

    :goto_14
    invoke-static {v6, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v77

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_1c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1d

    :cond_1c
    move-object/from16 v7, v85

    goto :goto_15

    :cond_1d
    move-object/from16 v5, v78

    move-object/from16 v7, v85

    goto :goto_16

    :goto_15
    invoke-static {v4, v15, v4, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v5, v78

    :goto_16
    invoke-static {v5, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v2, v0, LV1/T1;->p:LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/X2;

    move/from16 v19, v10

    iget-wide v9, v2, LV1/X2;->a:D

    iget-object v2, v0, LV1/T1;->n:LV1/j4;

    iget-object v2, v2, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v16

    const v2, 0x64c7f2dc

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/T1;->o:LV1/S2;

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v4, :cond_1e

    move-object/from16 v4, v84

    if-ne v11, v4, :cond_1f

    goto :goto_17

    :cond_1e
    move-object/from16 v4, v84

    :goto_17
    new-instance v11, LV1/A;

    const/4 v12, 0x3

    invoke-direct {v11, v2, v12}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    check-cast v11, LD2/c;

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const v12, 0x64c7f8ff

    invoke-virtual {v15, v12}, LJ/p;->V(I)V

    invoke-virtual {v15, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_20

    if-ne v13, v4, :cond_21

    :cond_20
    new-instance v13, LV1/c1;

    const/16 v4, 0x10

    invoke-direct {v13, v2, v4}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_21
    move-object v12, v13

    check-cast v12, LD2/a;

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    sget v2, Lcom/ar/music/app/data/LyricsDoc;->$stable:I

    shl-int/lit8 v2, v2, 0x3

    const/high16 v4, 0x30000000

    or-int v17, v2, v4

    iget-object v2, v0, LV1/T1;->j:Lcom/ar/music/app/data/Track;

    iget-boolean v4, v0, LV1/T1;->l:Z

    const/16 v18, 0x6

    iget-object v13, v0, LV1/T1;->k:Lcom/ar/music/app/data/LyricsDoc;

    iget-object v14, v0, LV1/T1;->m:Ljava/lang/String;

    const-string v20, "full"

    move-object v0, v3

    move-object v3, v13

    move-object/from16 v88, v5

    move-object v5, v14

    move-object v14, v6

    move-object/from16 v6, v28

    move-object/from16 v49, v0

    move-object/from16 v89, v7

    move-object/from16 v50, v8

    const/high16 v0, 0x3f800000    # 1.0f

    move-wide v7, v9

    const/4 v10, 0x6

    move/from16 v9, v16

    move/from16 v0, v19

    move-object v10, v11

    move-object v11, v12

    move-object/from16 v12, v20

    move-object/from16 v27, v13

    const/4 v0, 0x1

    move-object/from16 v13, v31

    move-object/from16 v90, v14

    move-object v14, v15

    move-object/from16 p1, v1

    move-object v1, v15

    move/from16 v15, v17

    move/from16 v16, v18

    invoke-static/range {v2 .. v16}, La/a;->O(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;LJ/p;II)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    move-object/from16 v2, p1

    move/from16 v3, v19

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/4 v4, 0x6

    const/4 v15, 0x0

    invoke-static {v4, v15, v1, v3}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0xa

    int-to-float v3, v3

    move/from16 v4, v42

    invoke-static {v2, v4, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    move-object/from16 v4, v51

    move-object/from16 v3, v83

    const/16 v5, 0x36

    invoke-static {v4, v3, v1, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v6, v1, LJ/p;->O:Z

    if-eqz v6, :cond_22

    move-object/from16 v6, v50

    invoke-virtual {v1, v6}, LJ/p;->m(LD2/a;)V

    :goto_18
    move-object/from16 v6, v90

    goto :goto_19

    :cond_22
    invoke-virtual {v1}, LJ/p;->i0()V

    goto :goto_18

    :goto_19
    invoke-static {v6, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v49

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v1, LJ/p;->O:Z

    if-nez v3, :cond_23

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_24

    :cond_23
    move-object/from16 v3, v89

    goto :goto_1b

    :cond_24
    :goto_1a
    move-object/from16 v3, v88

    goto :goto_1c

    :goto_1b
    invoke-static {v4, v1, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_1a

    :goto_1c
    invoke-static {v3, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v28, 0x0

    if-eqz v27, :cond_25

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v2

    goto :goto_1d

    :cond_25
    move-object/from16 v2, v28

    :goto_1d
    const-string v14, "synced"

    invoke-static {v2, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_26

    const-string v2, "Tap any line to jump there"

    goto :goto_1e

    :cond_26
    const-string v3, "plain"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_27

    const-string v2, "Plain lyrics \u00b7 not time-synced"

    goto :goto_1e

    :cond_27
    const-string v2, "Lyrics via LRCLIB"

    :goto_1e
    invoke-static/range {v29 .. v30}, Lp3/l;->L(D)J

    move-result-wide v37

    const/16 v47, 0x0

    const v48, 0xfffffd

    move-object/from16 v13, v86

    iget-object v3, v13, LW1/b;->k:LD0/J;

    const-wide/16 v35, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v42, 0x0

    const-wide/16 v44, 0x0

    const/16 v46, 0x0

    move-object/from16 v34, v3

    invoke-static/range {v34 .. v48}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v11, v87

    iget-wide v4, v11, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object v0, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v91, v13

    move-object/from16 v13, v16

    move-object/from16 v92, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x64c8664b

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    if-eqz v27, :cond_28

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v28

    :cond_28
    move-object/from16 v2, v28

    move-object/from16 v3, v92

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_29

    invoke-static/range {v32 .. v33}, Lp3/l;->L(D)J

    move-result-wide v6

    const-wide v2, 0x3fe3333333333333L    # 0.6

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v11

    const/16 v16, 0x0

    const v17, 0xffff7d

    move-object/from16 v2, v91

    iget-object v3, v2, LW1/b;->e:LD0/J;

    const-wide/16 v4, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    invoke-static/range {v3 .. v17}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const-string v2, "Matched by title, artist & duration"

    const/4 v3, 0x0

    iget-wide v4, v0, LW1/a;->e:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x6

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_29
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_1f
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        0x30f4ca -> :sswitch_3
        0x58b835a -> :sswitch_2
        0x32e13892 -> :sswitch_1
        0x3f738da1 -> :sswitch_0
    .end sparse-switch
.end method
