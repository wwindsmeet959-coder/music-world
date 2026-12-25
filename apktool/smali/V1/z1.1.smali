.class public final LV1/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/a;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LW1/b;


# direct methods
.method public constructor <init>(LW1/a;LJ/c0;LJ/c0;LW1/b;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/z1;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/z1;->e:LW1/a;

    iput-object p2, p0, LV1/z1;->f:LJ/c0;

    iput-object p3, p0, LV1/z1;->g:LJ/c0;

    iput-object p4, p0, LV1/z1;->h:LW1/b;

    return-void
.end method

.method public synthetic constructor <init>(LW1/b;LW1/a;LJ/c0;LJ/c0;I)V
    .locals 0

    .line 2
    iput p5, p0, LV1/z1;->d:I

    iput-object p1, p0, LV1/z1;->h:LW1/b;

    iput-object p2, p0, LV1/z1;->e:LW1/a;

    iput-object p3, p0, LV1/z1;->f:LJ/c0;

    iput-object p4, p0, LV1/z1;->g:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 41

    move-object/from16 v0, p0

    iget v1, v0, LV1/z1;->d:I

    packed-switch v1, :pswitch_data_0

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

    goto/16 :goto_3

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

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v15, LJ/p;->O:Z

    if-nez v8, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, LV/b;->n:LV/h;

    sget-object v8, Lt/i;->f:Lt/d;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    const/16 v10, 0x36

    invoke-static {v8, v5, v15, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_5

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v8, v15, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v3, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Favourite genres"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    iget-object v2, v0, LV1/z1;->f:LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Set;

    invoke-interface {v3}, Ljava/util/Set;->size()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "/6"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    iget-object v14, v0, LV1/z1;->h:LW1/b;

    iget-object v3, v14, LW1/b;->e:LD0/J;

    const-wide/high16 v4, 0x4023000000000000L    # 9.5

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v26

    const/16 v36, 0x0

    const v37, 0xfffffd

    const-wide/16 v24, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    move-object/from16 v23, v3

    invoke-static/range {v23 .. v37}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    iget-object v13, v0, LV1/z1;->e:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v13, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v38, v13

    move-object/from16 v13, v16

    move-object/from16 v39, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v40, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v12, 0x1

    move-object/from16 v13, p1

    invoke-virtual {v13, v12}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v13, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v1, 0x7

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v1, LV1/z1;

    iget-object v2, v0, LV1/z1;->g:LJ/c0;

    move-object/from16 v7, v38

    move-object/from16 v6, v39

    move-object/from16 v5, v40

    invoke-direct {v1, v7, v5, v2, v6}, LV1/z1;-><init>(LW1/a;LJ/c0;LJ/c0;LW1/b;)V

    const v2, -0x23b722a7

    invoke-static {v2, v1, v13}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v13

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual {v13, v12}, LJ/p;->q(Z)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/P;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$FlowRow"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_9

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_9
    :goto_4
    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->getPROFILE_GENRES()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_14

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v8, v0, LV1/z1;->f:LJ/c0;

    invoke-interface {v8}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    sget-object v5, LV/n;->a:LV/n;

    sget-object v6, Lx/e;->a:Lx/d;

    invoke-static {v5, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    iget-object v11, v0, LV1/z1;->e:LW1/a;

    if-eqz v3, :cond_a

    iget-wide v9, v11, LW1/a;->j:J

    goto :goto_7

    :cond_a
    iget-boolean v7, v11, LW1/a;->a:Z

    if-eqz v7, :cond_b

    sget-wide v9, Lc0/u;->d:J

    const v7, 0x3d4ccccd    # 0.05f

    :goto_6
    invoke-static {v7, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_7

    :cond_b
    sget-wide v9, Lc0/u;->d:J

    const/high16 v7, 0x3f000000    # 0.5f

    goto :goto_6

    :goto_7
    sget-object v7, Lc0/p;->a:LI0/E;

    invoke-static {v5, v9, v10, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v15, 0x1

    int-to-float v7, v15

    iget-wide v12, v11, LW1/a;->h:J

    if-eqz v3, :cond_c

    const v9, 0x3f0ccccd    # 0.55f

    invoke-static {v9, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_8

    :cond_c
    iget-wide v9, v11, LW1/a;->f:J

    :goto_8
    invoke-static {v5, v7, v9, v10, v6}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v16

    const v5, 0x458f9f9b

    invoke-virtual {v4, v5}, LJ/p;->V(I)V

    invoke-virtual {v4, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v4, v3}, LJ/p;->h(Z)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v4, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    iget-object v9, v0, LV1/z1;->g:LJ/c0;

    invoke-virtual {v4, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_d

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v6, v5, :cond_e

    :cond_d
    new-instance v14, LV1/Z;

    const/4 v10, 0x1

    move-object v5, v14

    move v6, v3

    move-object v7, v2

    invoke-direct/range {v5 .. v10}, LV1/Z;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v4, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v6, v14

    :cond_e
    move-object/from16 v20, v6

    check-cast v20, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v6

    const/16 v7, 0xc

    int-to-float v7, v7

    const/4 v8, 0x7

    int-to-float v8, v8

    invoke-static {v6, v7, v8}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v6

    sget-object v7, LV/b;->d:LV/i;

    invoke-static {v7, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v7, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v4, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v10, v4, LJ/p;->O:Z

    if-eqz v10, :cond_f

    invoke-virtual {v4, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_f
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_9
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v4, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v4, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v4, LJ/p;->O:Z

    if-nez v8, :cond_10

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_11

    :cond_10
    invoke-static {v7, v4, v7, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_11
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v5, v0, LV1/z1;->h:LW1/b;

    iget-object v5, v5, LW1/b;->k:LD0/J;

    const-wide/high16 v6, 0x4029000000000000L    # 12.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v19

    if-eqz v3, :cond_12

    sget-object v6, LI0/y;->j:LI0/y;

    :goto_a
    move-object/from16 v21, v6

    goto :goto_b

    :cond_12
    sget-object v6, LI0/y;->h:LI0/y;

    goto :goto_a

    :goto_b
    const/16 v29, 0x0

    const v30, 0xfffff9

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v5

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    if-eqz v3, :cond_13

    move-wide/from16 v27, v12

    goto :goto_c

    :cond_13
    iget-wide v5, v11, LW1/a;->c:J

    move-wide/from16 v27, v5

    :goto_c
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move v5, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v4

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object v4, v2

    goto/16 :goto_5

    :cond_14
    :goto_d
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lt/x;

    move-object/from16 v13, p2

    check-cast v13, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$DropdownMenu"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_16

    invoke-virtual {v13}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_15

    goto :goto_e

    :cond_15
    invoke-virtual {v13}, LJ/p;->Q()V

    goto :goto_10

    :cond_16
    :goto_e
    sget-object v1, LV1/B1;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/i;

    iget-object v3, v2, Lq2/i;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    new-instance v2, LV1/y1;

    iget-object v5, v0, LV1/z1;->h:LW1/b;

    iget-object v7, v0, LV1/z1;->e:LW1/a;

    iget-object v10, v0, LV1/z1;->f:LJ/c0;

    move-object v4, v2

    move-object v6, v3

    move-object v9, v10

    invoke-direct/range {v4 .. v9}, LV1/y1;-><init>(LW1/b;Ljava/lang/String;LW1/a;Ljava/lang/String;LJ/c0;)V

    const v4, -0x4104bb7b

    invoke-static {v4, v2, v13}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const v4, 0x63c46698

    invoke-virtual {v13, v4}, LJ/p;->V(I)V

    invoke-virtual {v13, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_17

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_18

    :cond_17
    new-instance v5, LV1/P0;

    iget-object v4, v0, LV1/z1;->g:LJ/c0;

    const/4 v6, 0x2

    invoke-direct {v5, v3, v10, v4, v6}, LV1/P0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v13, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    move-object v3, v5

    check-cast v3, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v13, v4}, LJ/p;->q(Z)V

    const/4 v8, 0x0

    const/4 v12, 0x6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v11, v13

    invoke-static/range {v2 .. v12}, LG/e;->b(LR/a;LD2/a;LV/q;LD2/e;LD2/e;ZLG/s;Lt/Z;Ls/i;LJ/p;I)V

    goto :goto_f

    :cond_19
    :goto_10
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
