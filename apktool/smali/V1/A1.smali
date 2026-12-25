.class public final LV1/A1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:LW1/a;

.field public final synthetic g:LW1/b;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Track;LW1/a;LW1/b;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/A1;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/A1;->e:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/A1;->f:LW1/a;

    iput-object p3, p0, LV1/A1;->g:LW1/b;

    return-void
.end method

.method public constructor <init>(Lcom/ar/music/app/data/Track;LW1/b;LW1/a;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/A1;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/A1;->e:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/A1;->g:LW1/b;

    iput-object p3, p0, LV1/A1;->f:LW1/a;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v0, p0

    iget v1, v0, LV1/A1;->d:I

    packed-switch v1, :pswitch_data_0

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

    goto/16 :goto_3

    :cond_1
    :goto_0
    sget-object v1, LV/b;->n:LV/h;

    sget-object v5, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->a:Lt/g0;

    const/16 v3, 0x30

    invoke-static {v2, v1, v4, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v4, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v8, v4, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v4, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_1
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v4, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v4, LJ/p;->O:Z

    if-nez v9, :cond_3

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    :cond_3
    invoke-static {v2, v4, v2, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v6, 0x2e

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/16 v9, 0xc

    int-to-float v9, v9

    sget v10, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v10, v10, 0x1b0

    iget-object v15, v0, LV1/A1;->e:Lcom/ar/music/app/data/Track;

    invoke-static {v15, v6, v9, v4, v10}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v6, 0xb

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v4, v6}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v6

    sget-object v9, Lt/i;->c:Lt/c;

    sget-object v10, LV/b;->p:LV/g;

    const/4 v11, 0x0

    invoke-static {v9, v10, v4, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v9

    iget v10, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v4, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v12, v4, LJ/p;->O:Z

    if-eqz v12, :cond_5

    invoke-virtual {v4, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_2
    invoke-static {v8, v4, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v4, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v4, LJ/p;->O:Z

    if-nez v1, :cond_6

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    :cond_6
    invoke-static {v10, v4, v10, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v2, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v15}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v0, LV1/A1;->g:LW1/b;

    iget-object v3, v1, LW1/b;->k:LD0/J;

    sget-object v21, LI0/y;->j:LI0/y;

    const/16 v29, 0x0

    const v30, 0xfffffb

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v14, v0, LV1/A1;->f:LW1/a;

    iget-wide v11, v14, LW1/a;->b:J

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v11

    move-wide/from16 v11, v16

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v31, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v29, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v4

    move-object/from16 v32, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v29 .. v29}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v8

    const/16 v18, 0x0

    const v19, 0xfffffd

    iget-object v5, v1, LW1/b;->k:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v1, v31

    iget-wide v4, v1, LW1/a;->d:J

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

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v9, 0x1

    move-object/from16 v10, p1

    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v2

    const/16 v3, 0xf

    int-to-float v3, v3

    move-object/from16 v11, v32

    invoke-static {v11, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-wide v5, v1, LW1/a;->h:J

    const/16 v8, 0x1b0

    const/4 v3, 0x0

    move-object v7, v10

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v1, 0x6

    int-to-float v1, v1

    invoke-static {v11, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v2, p2

    check-cast v2, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "$this$GlassPanel"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v3, 0x11

    const/16 v3, 0x10

    if-ne v1, v3, :cond_9

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v2}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_9
    :goto_4
    sget-object v1, LV/b;->n:LV/h;

    sget-object v3, LV/n;->a:LV/n;

    sget-object v4, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v4, v1, v2, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v4, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v2, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v9, v2, LJ/p;->O:Z

    if-eqz v9, :cond_a

    invoke-virtual {v2, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_a
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_5
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v2, LJ/p;->O:Z

    if-nez v10, :cond_b

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_c

    :cond_b
    invoke-static {v4, v2, v4, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v2, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    int-to-float v5, v5

    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    const/16 v7, 0xc

    int-to-float v7, v7

    sget v10, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v10, v10, 0x1b0

    iget-object v15, v0, LV1/A1;->e:Lcom/ar/music/app/data/Track;

    invoke-static {v15, v5, v7, v2, v10}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v5, 0xa

    int-to-float v5, v5

    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v7, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v5, v7, v2, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v7, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v2, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v11, v2, LJ/p;->O:Z

    if-eqz v11, :cond_d

    invoke-virtual {v2, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_d
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_6
    invoke-static {v9, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v2, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v2, LJ/p;->O:Z

    if-nez v1, :cond_e

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    :cond_e
    invoke-static {v7, v2, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    invoke-static {v4, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v15}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v1

    iget-object v14, v0, LV1/A1;->g:LW1/b;

    sget-object v21, LI0/y;->j:LI0/y;

    const/16 v29, 0x0

    const v30, 0xfffffb

    iget-object v3, v14, LW1/b;->k:LD0/J;

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v13, v0, LV1/A1;->f:LW1/a;

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    iget-wide v4, v13, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v33, v13

    move-object/from16 v13, v16

    move-object/from16 v34, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v27, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object v2, v1

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v27 .. v27}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v8

    const/16 v18, 0x0

    const v19, 0xfffffd

    move-object/from16 v1, v34

    iget-object v5, v1, LW1/b;->k:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v1, v33

    iget-wide v4, v1, LW1/a;->c:J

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

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    move-object/from16 v2, p1

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_7
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
