.class public final LV1/P3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/a;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:LW1/b;

.field public final synthetic h:LV1/j4;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV1/S2;LV1/j4;LW1/a;LW1/b;Ld/i;Ld/i;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/P3;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LV1/P3;->h:LV1/j4;

    iput-object p4, p0, LV1/P3;->g:LW1/b;

    iput-object p3, p0, LV1/P3;->e:LW1/a;

    iput-object p1, p0, LV1/P3;->f:LV1/S2;

    iput-object p5, p0, LV1/P3;->i:Ljava/lang/Object;

    iput-object p6, p0, LV1/P3;->j:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW1/a;Lcom/ar/music/app/data/Settings;LV1/S2;LW1/b;LV1/j4;LJ/c0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/P3;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/P3;->e:LW1/a;

    iput-object p2, p0, LV1/P3;->i:Ljava/lang/Object;

    iput-object p3, p0, LV1/P3;->f:LV1/S2;

    iput-object p4, p0, LV1/P3;->g:LW1/b;

    iput-object p5, p0, LV1/P3;->h:LV1/j4;

    iput-object p6, p0, LV1/P3;->j:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v0, p0

    sget-object v1, Lq2/y;->a:Lq2/y;

    iget-object v2, v0, LV1/P3;->j:Ljava/lang/Object;

    iget-object v3, v0, LV1/P3;->i:Ljava/lang/Object;

    sget-object v8, LV/n;->a:LV/n;

    const/4 v9, 0x2

    const/4 v10, 0x3

    iget v11, v0, LV1/P3;->d:I

    packed-switch v11, :pswitch_data_0

    move-object/from16 v11, p1

    check-cast v11, LJ/p;

    move-object/from16 v12, p2

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    and-int/2addr v12, v10

    if-ne v12, v9, :cond_1

    invoke-virtual {v11}, LJ/p;->C()Z

    move-result v12

    if-nez v12, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v11}, LJ/p;->Q()V

    move-object v2, v0

    move-object/from16 v40, v1

    goto/16 :goto_15

    :cond_1
    :goto_0
    new-instance v12, Lq2/o;

    const-string v13, "auto"

    const-string v14, "Automatic"

    const-string v15, "Adapts to the display, Battery Saver and thermal state automatically."

    invoke-direct {v12, v13, v14, v15}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lq2/o;

    const-string v14, "balanced"

    const-string v15, "Balanced"

    const-string v10, "Full glass styling with a moderate render cost."

    invoke-direct {v13, v14, v15, v10}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, Lq2/o;

    const-string v14, "high"

    const-string v15, "High performance"

    const-string v6, "Full glass effects and requests the highest supported refresh rate up to 120 Hz."

    invoke-direct {v10, v14, v15, v6}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lq2/o;

    const-string v14, "battery"

    const-string v15, "Battery saver"

    const-string v5, "Removes shadows, simplifies glass and caps the refresh request at 60 Hz. Audio is unaffected."

    invoke-direct {v6, v14, v15, v5}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v12, v13, v10, v6}, [Lq2/o;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    sget-object v14, LV/b;->p:LV/g;

    const/4 v15, 0x6

    invoke-static {v10, v14, v11, v15}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v10

    iget v12, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v11, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual {v11}, LJ/p;->Z()V

    iget-boolean v7, v11, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v11, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_1
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v11, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v11, LJ/p;->O:Z

    if-nez v10, :cond_3

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v10, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4

    :cond_3
    invoke-static {v12, v11, v12, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, 0xf9267a2

    invoke-virtual {v11, v4}, LJ/p;->V(I)V

    invoke-static {v9, v5}, Lr2/l;->C(ILjava/util/List;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    sget-object v7, LV/b;->n:LV/h;

    iget-object v10, v0, LV1/P3;->e:LW1/a;

    sget-object v12, Lc0/p;->a:LI0/E;

    const-wide/high16 v38, 0x4027000000000000L    # 11.5

    iget-object v9, v0, LV1/P3;->g:LW1/b;

    move-object/from16 v40, v1

    move-object/from16 v41, v2

    iget-wide v1, v10, LW1/a;->f:J

    iget-boolean v15, v10, LW1/a;->a:Z

    move-wide/from16 v42, v1

    iget-wide v1, v10, LW1/a;->h:J

    if-eqz v5, :cond_17

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    move-object/from16 v44, v4

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v8, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v13

    move/from16 v45, v6

    sget-object v6, LV/b;->m:LV/h;

    move-object/from16 v46, v9

    const/4 v9, 0x6

    invoke-static {v13, v6, v11, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v9, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v11, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v17, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v47, v8

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v11}, LJ/p;->Z()V

    move-object/from16 v48, v7

    iget-boolean v7, v11, LJ/p;->O:Z

    if-eqz v7, :cond_5

    invoke-virtual {v11, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_5
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_3
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v11, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v11, LJ/p;->O:Z

    if-nez v7, :cond_6

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    :cond_6
    invoke-static {v9, v11, v9, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, 0xbda9155

    invoke-virtual {v11, v4}, LJ/p;->V(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lq2/o;

    iget-object v7, v6, Lq2/o;->d:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v8, v6, Lq2/o;->e:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v6, v6, Lq2/o;->f:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    move-object v9, v3

    check-cast v9, Lcom/ar/music/app/data/Settings;

    invoke-virtual {v9}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v49, v4

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v13}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    move-object/from16 v50, v3

    const/16 v13, 0x12

    int-to-float v3, v13

    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v13

    invoke-static {v4, v13}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    move-object/from16 v51, v5

    move-object/from16 v52, v6

    if-eqz v9, :cond_8

    iget-wide v5, v10, LW1/a;->j:J

    goto :goto_6

    :cond_8
    if-eqz v15, :cond_9

    sget-wide v5, Lc0/u;->d:J

    const v13, 0x3d4ccccd    # 0.05f

    :goto_5
    invoke-static {v13, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    goto :goto_6

    :cond_9
    sget-wide v5, Lc0/u;->d:J

    const v13, 0x3f051eb8    # 0.52f

    goto :goto_5

    :goto_6
    invoke-static {v4, v5, v6, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v4

    const/4 v5, 0x1

    int-to-float v6, v5

    const v5, 0x3ee66666    # 0.45f

    if-eqz v9, :cond_a

    invoke-static {v5, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v17

    move-wide/from16 v53, v1

    move-wide/from16 v1, v17

    goto :goto_7

    :cond_a
    move-wide/from16 v53, v1

    move-wide/from16 v1, v42

    :goto_7
    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v4, v6, v1, v2, v3}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v17

    const v1, -0x6f743944

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    iget-object v1, v0, LV1/P3;->f:LV1/S2;

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_b

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_c

    :cond_b
    new-instance v3, LV1/P1;

    const/4 v2, 0x2

    invoke-direct {v3, v1, v7, v2}, LV1/P1;-><init>(LV1/S2;Ljava/lang/String;I)V

    invoke-virtual {v11, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object/from16 v21, v3

    check-cast v21, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v22, 0x7

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v17 .. v22}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    const/16 v2, 0xc

    int-to-float v3, v2

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v1

    sget-object v2, Lt/i;->c:Lt/c;

    const/4 v3, 0x0

    invoke-static {v2, v14, v11, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v11}, LJ/p;->Z()V

    iget-boolean v7, v11, LJ/p;->O:Z

    if-eqz v7, :cond_d

    invoke-virtual {v11, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_d
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_8
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v11, LJ/p;->O:Z

    if-nez v13, :cond_e

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v13, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_f

    :cond_e
    invoke-static {v3, v11, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x6

    int-to-float v5, v1

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    move-object/from16 v13, v48

    const/16 v1, 0x36

    invoke-static {v5, v13, v11, v1}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v1, v11, LJ/p;->P:I

    move-object/from16 v33, v12

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v12

    move-object/from16 v48, v13

    move-object/from16 v0, v47

    invoke-static {v11, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual {v11}, LJ/p;->Z()V

    move-object/from16 v47, v14

    iget-boolean v14, v11, LJ/p;->O:Z

    if-eqz v14, :cond_10

    invoke-virtual {v11, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_10
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_9
    invoke-static {v7, v11, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_11

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_12

    :cond_11
    invoke-static {v1, v11, v1, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_12
    invoke-static {v3, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, v46

    iget-object v2, v1, LW1/b;->k:LD0/J;

    sget-object v22, LI0/y;->j:LI0/y;

    const/16 v30, 0x0

    const v31, 0xfffffb

    const-wide/16 v18, 0x0

    const-wide/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    move-object/from16 v17, v2

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v2

    if-eqz v9, :cond_13

    move-wide/from16 v3, v53

    :goto_a
    const/high16 v5, 0x3f800000    # 1.0f

    goto :goto_b

    :cond_13
    iget-wide v3, v10, LW1/a;->b:J

    goto :goto_a

    :goto_b
    invoke-static {v5}, Lt/f0;->c(F)LV/q;

    move-result-object v13

    move-object/from16 v5, v48

    const/4 v6, 0x4

    const/16 v35, 0x0

    const v36, 0xfff8

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    move-object/from16 v7, v33

    move-object v12, v8

    move/from16 v46, v15

    move-object/from16 v8, v47

    move-wide v14, v3

    move-object/from16 v32, v2

    move-object/from16 v33, v11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x2e0bc7d5

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    if-eqz v9, :cond_14

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v12

    const/16 v2, 0xf

    int-to-float v2, v2

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v14

    const/4 v13, 0x0

    const/16 v18, 0x1b0

    iget-wide v2, v10, LW1/a;->h:J

    move-wide v15, v2

    move-object/from16 v17, v11

    invoke-static/range {v12 .. v18}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :cond_14
    const/4 v2, 0x0

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    int-to-float v2, v6

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v11, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v38 .. v39}, Lp3/l;->L(D)J

    move-result-wide v15

    const/16 v2, 0x10

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v22

    const/16 v25, 0x0

    const v26, 0xfdfffd

    iget-object v12, v1, LW1/b;->k:LD0/J;

    const-wide/16 v13, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v24, 0x0

    invoke-static/range {v12 .. v26}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v35, 0x0

    const v36, 0xfffa

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->c:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    move-object/from16 v12, v52

    move-object/from16 v33, v11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    move-object/from16 v47, v0

    move-object/from16 v48, v5

    move-object v12, v7

    move-object v14, v8

    move/from16 v15, v46

    move-object/from16 v4, v49

    move-object/from16 v3, v50

    move-object/from16 v5, v51

    move-object/from16 v0, p0

    move-object/from16 v46, v1

    move-wide/from16 v1, v53

    goto/16 :goto_4

    :cond_15
    move-object/from16 v50, v3

    move-object/from16 v51, v5

    move-object v8, v14

    move-object/from16 v0, v47

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const v1, 0xbdb6403

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    invoke-interface/range {v51 .. v51}, Ljava/util/List;->size()I

    move-result v1

    if-ne v1, v2, :cond_16

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    invoke-static {v11, v4}, Lt/b;->b(LJ/p;LV/q;)V

    :cond_16
    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    move-object v14, v8

    move-object/from16 v1, v40

    move-object/from16 v2, v41

    move-object/from16 v4, v44

    move/from16 v6, v45

    move-object/from16 v3, v50

    const/4 v9, 0x2

    move-object v8, v0

    move-object/from16 v0, p0

    goto/16 :goto_2

    :cond_17
    move-wide/from16 v53, v1

    move-object v5, v7

    move-object v0, v8

    move-object v1, v9

    move-object v7, v12

    move-object v8, v14

    move/from16 v46, v15

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x4

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    int-to-float v2, v6

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v2, v11, v0, v3}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v3

    const/16 v4, 0x12

    int-to-float v4, v4

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v6

    invoke-static {v3, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    if-eqz v46, :cond_18

    sget-wide v12, Lc0/u;->d:J

    const v6, 0x3d23d70a    # 0.04f

    :goto_c
    invoke-static {v6, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    goto :goto_d

    :cond_18
    sget-wide v12, Lc0/u;->d:J

    const v6, 0x3ee66666    # 0.45f

    goto :goto_c

    :goto_d
    invoke-static {v3, v12, v13, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v6, 0x1

    int-to-float v9, v6

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    move-wide/from16 v12, v42

    invoke-static {v3, v9, v12, v13, v4}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v3

    const/16 v4, 0xc

    int-to-float v4, v4

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/4 v4, 0x6

    invoke-static {v2, v8, v11, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v6, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v11, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v11}, LJ/p;->Z()V

    iget-boolean v12, v11, LJ/p;->O:Z

    if-eqz v12, :cond_19

    invoke-virtual {v11, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_19
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_e
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v11, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v11, LJ/p;->O:Z

    if-nez v13, :cond_1a

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_1b

    :cond_1a
    invoke-static {v6, v11, v6, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v11, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    int-to-float v3, v4

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v13, 0x36

    invoke-static {v4, v5, v11, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v11, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v14

    invoke-virtual {v11}, LJ/p;->Z()V

    iget-boolean v15, v11, LJ/p;->O:Z

    if-eqz v15, :cond_1c

    invoke-virtual {v11, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_1c
    invoke-virtual {v11}, LJ/p;->i0()V

    :goto_f
    invoke-static {v12, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_1d

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1e

    :cond_1d
    invoke-static {v5, v11, v5, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1e
    invoke-static {v6, v11, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    sget-object v2, Lx/e;->a:Lx/d;

    invoke-static {v0, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    move-object/from16 v2, p0

    iget-object v3, v2, LV1/P3;->h:LV1/j4;

    iget-object v4, v3, LV1/j4;->V:LU1/n;

    iget-object v4, v4, LU1/n;->b:LU1/o;

    sget-object v5, LU1/o;->e:LU1/o;

    if-ne v4, v5, :cond_1f

    iget-wide v4, v10, LW1/a;->k:J

    goto :goto_10

    :cond_1f
    move-wide/from16 v4, v53

    :goto_10
    invoke-static {v0, v4, v5, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    const/4 v4, 0x0

    invoke-static {v0, v11, v4}, Lt/n;->a(LV/q;LJ/p;I)V

    iget-object v0, v3, LV1/j4;->V:LU1/n;

    iget-object v3, v0, LU1/n;->b:LU1/o;

    iget-object v3, v3, LU1/o;->d:Ljava/lang/String;

    iget v4, v0, LU1/n;->c:I

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Now: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " \u00b7 target "

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " Hz"

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    iget-object v13, v1, LW1/b;->k:LD0/J;

    sget-object v18, LI0/y;->j:LI0/y;

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xfffffb

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->b:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const v36, 0xfffa

    move-object/from16 v33, v11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x1

    invoke-virtual {v11, v4}, LJ/p;->q(Z)V

    iget-object v12, v0, LU1/n;->e:Ljava/lang/String;

    invoke-static/range {v38 .. v39}, Lp3/l;->L(D)J

    move-result-wide v16

    const/16 v25, 0x0

    const/16 v26, 0x0

    iget-object v13, v1, LW1/b;->k:LD0/J;

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xfffffd

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->c:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const v36, 0xfffa

    move-object/from16 v33, v11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    iget-object v4, v0, LU1/n;->d:LU1/a;

    new-instance v5, LG1/c;

    const/4 v6, 0x3

    invoke-direct {v5, v6}, LG1/c;-><init>(I)V

    iget-object v12, v4, LU1/a;->c:Ljava/util/List;

    const-string v13, "/"

    const/16 v17, 0x1e

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v16, v5

    invoke-static/range {v12 .. v17}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, LU1/n;->d:LU1/a;

    iget v4, v4, LU1/a;->a:F

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x1

    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const-string v5, "%.0f"

    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    sget-object v6, LU1/l;->Companion:LU1/i;

    iget-object v7, v0, LU1/n;->d:LU1/a;

    iget v7, v7, LU1/a;->d:I

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, LU1/i;->a(I)Ljava/lang/String;

    move-result-object v6

    iget-object v0, v0, LU1/n;->d:LU1/a;

    iget-boolean v0, v0, LU1/a;->e:Z

    if-eqz v0, :cond_20

    const-string v0, "on"

    goto :goto_11

    :cond_20
    const-string v0, "off"

    :goto_11
    const-string v7, "Display: "

    const-string v8, " (now "

    const-string v9, " Hz) \u00b7 Thermal: "

    invoke-static {v7, v3, v8, v4, v9}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " \u00b7 Power save: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    const/16 v0, 0xb

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v16

    const/16 v26, 0x0

    const v27, 0xfffffd

    iget-object v13, v1, LW1/b;->k:LD0/J;

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v35, 0x0

    const v36, 0xfffa

    const/4 v13, 0x0

    iget-wide v14, v10, LW1/a;->d:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    move-object/from16 v33, v11

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v3, LV1/g4;->a:Ljava/util/List;

    move-object/from16 v3, v41

    check-cast v3, LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LU1/c;

    iget-wide v6, v4, LU1/c;->a:J

    const-wide/16 v8, 0x0

    cmp-long v4, v6, v8

    if-lez v4, :cond_22

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LU1/c;

    iget-object v4, v4, LU1/c;->i:LU1/b;

    iget-object v4, v4, LU1/b;->d:Ljava/lang/String;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LU1/c;

    iget v6, v6, LU1/c;->d:F

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const/4 v7, 0x1

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v6

    const-string v12, "%.1f"

    invoke-static {v12, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LU1/c;

    iget v13, v13, LU1/c;->g:F

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    filled-new-array {v13}, [Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v13

    invoke-static {v5, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LU1/c;

    iget-wide v13, v7, LU1/c;->b:J

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LU1/c;

    move-object/from16 v46, v1

    iget-wide v0, v7, LU1/c;->a:J

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LU1/c;

    move-object v15, v10

    move-object/from16 v37, v11

    iget-wide v10, v7, LU1/c;->a:J

    cmp-long v8, v10, v8

    if-lez v8, :cond_21

    iget-wide v7, v7, LU1/c;->b:J

    long-to-float v7, v7

    const/high16 v8, 0x42c80000    # 100.0f

    mul-float/2addr v7, v8

    long-to-float v8, v10

    div-float/2addr v7, v8

    goto :goto_12

    :cond_21
    const/4 v7, 0x0

    :goto_12
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const/4 v8, 0x1

    invoke-static {v7, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v7

    invoke-static {v12, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LU1/c;

    iget v9, v9, LU1/c;->e:F

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v9

    invoke-static {v12, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LU1/c;

    iget v3, v3, LU1/c;->f:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    invoke-static {v12, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v8, "Measured window ("

    const-string v10, "): "

    const-string v11, " fps against a "

    invoke-static {v8, v4, v10, v6, v11}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " Hz budget \u00b7 "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, "/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " frames over 1.15\u00d7 budget ("

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "%) \u00b7 p95 "

    const-string v1, " ms \u00b7 worst "

    invoke-static {v4, v7, v0, v9, v1}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, " ms"

    invoke-static {v4, v3, v0}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_13
    move-object v12, v0

    const/16 v0, 0xb

    goto :goto_14

    :cond_22
    move-object/from16 v46, v1

    move-object v15, v10

    move-object/from16 v37, v11

    const-string v0, "Measured frame timing: waiting for the first real frames from the Activity window\u2026"

    goto :goto_13

    :goto_14
    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    move-object/from16 v0, v46

    iget-object v0, v0, LW1/b;->k:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v0

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v32

    const/16 v35, 0x0

    const v36, 0xfffa

    const/4 v13, 0x0

    move-object v0, v15

    iget-wide v14, v0, LW1/a;->c:J

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x0

    move-object/from16 v33, v37

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, v37

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_15
    return-object v40

    :pswitch_0
    move-object/from16 v40, v1

    move-object/from16 v41, v2

    move-object/from16 v50, v3

    move-object v2, v0

    move-object v0, v8

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const/4 v4, 0x3

    and-int/2addr v3, v4

    const/4 v4, 0x2

    if-ne v3, v4, :cond_24

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_23

    goto :goto_16

    :cond_23
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_18

    :cond_24
    :goto_16
    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v5, 0x0

    invoke-static {v3, v4, v1, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v8, v1, LJ/p;->O:Z

    if-eqz v8, :cond_25

    invoke-virtual {v1, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_25
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_17
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v1, LJ/p;->O:Z

    if-nez v5, :cond_26

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_27

    :cond_26
    invoke-static {v4, v1, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_27
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v9, 0x36

    const/16 v10, 0x1c

    const-string v3, "Streaming"

    const-string v4, "Playback source"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v1

    invoke-static/range {v3 .. v10}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v3, 0x1c

    int-to-float v12, v3

    const/16 v3, 0x12

    int-to-float v13, v3

    new-instance v5, Lt/Z;

    invoke-direct {v5, v13, v13, v13, v13}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/s3;

    iget-object v15, v2, LV1/P3;->h:LV1/j4;

    iget-object v14, v2, LV1/P3;->g:LW1/b;

    iget-object v11, v2, LV1/P3;->e:LW1/a;

    iget-object v10, v2, LV1/P3;->f:LV1/S2;

    const/16 v16, 0x1

    move-object v6, v3

    move-object v7, v15

    move-object v8, v14

    move-object v9, v11

    move-object/from16 v17, v10

    move-object/from16 v18, v11

    move/from16 v11, v16

    invoke-direct/range {v6 .. v11}, LV1/s3;-><init>(LV1/j4;LW1/b;LW1/a;LV1/S2;I)V

    const v6, -0x55934267

    invoke-static {v6, v3, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x301b6

    const/16 v11, 0x18

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, v4

    move v4, v12

    move-object v9, v1

    invoke-static/range {v3 .. v11}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/16 v3, 0x14

    int-to-float v3, v3

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v1, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v9, 0x36

    const/16 v10, 0x1c

    const-string v3, "Local-first"

    const-string v4, "Your data"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v1

    invoke-static/range {v3 .. v10}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    new-instance v5, Lt/Z;

    invoke-direct {v5, v13, v13, v13, v13}, Lt/Z;-><init>(FFFF)V

    new-instance v0, LV1/y3;

    move-object/from16 v19, v50

    check-cast v19, Ld/i;

    move-object/from16 v20, v41

    check-cast v20, Ld/i;

    move-object v4, v14

    move-object v14, v0

    move-object v6, v15

    move-object/from16 v15, v17

    move-object/from16 v16, v6

    move-object/from16 v17, v18

    move-object/from16 v18, v4

    invoke-direct/range {v14 .. v20}, LV1/y3;-><init>(LV1/S2;LV1/j4;LW1/a;LW1/b;Ld/i;Ld/i;)V

    const v4, 0x33fcbad0

    invoke-static {v4, v0, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x301b6

    const/16 v11, 0x18

    const/4 v6, 0x0

    const/4 v7, 0x0

    move v4, v12

    move-object v9, v1

    invoke-static/range {v3 .. v11}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_18
    return-object v40

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
