.class public final LV1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/a;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:LW1/b;


# direct methods
.method public constructor <init>(LJ/c0;LW1/a;LW1/b;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LV1/n;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/n;->f:LJ/c0;

    iput-object p2, p0, LV1/n;->e:LW1/a;

    iput-object p3, p0, LV1/n;->g:LW1/b;

    return-void
.end method

.method public constructor <init>(LW1/a;LJ/c0;LW1/b;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/n;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/n;->e:LW1/a;

    iput-object p2, p0, LV1/n;->f:LJ/c0;

    iput-object p3, p0, LV1/n;->g:LW1/b;

    return-void
.end method

.method public synthetic constructor <init>(LW1/b;LW1/a;LJ/c0;I)V
    .locals 0

    .line 3
    iput p4, p0, LV1/n;->d:I

    iput-object p1, p0, LV1/n;->g:LW1/b;

    iput-object p2, p0, LV1/n;->e:LW1/a;

    iput-object p3, p0, LV1/n;->f:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 51

    move-object/from16 v0, p0

    const-string v2, "$this$GlassPanel"

    sget-object v9, LJ/l;->a:LJ/W;

    const-string v10, "$this$FlowRow"

    sget-object v12, Lq2/y;->a:Lq2/y;

    iget-object v13, v0, LV1/n;->g:LW1/b;

    const/4 v14, 0x0

    iget-object v15, v0, LV1/n;->e:LW1/a;

    sget-object v1, LV/n;->a:LV/n;

    iget-object v3, v0, LV1/n;->f:LJ/c0;

    const/16 v4, 0x10

    const/4 v5, 0x1

    iget v6, v0, LV1/n;->d:I

    packed-switch v6, :pswitch_data_0

    move-object/from16 v2, p1

    check-cast v2, Lt/P;

    move-object/from16 v6, p2

    check-cast v6, LJ/p;

    move-object/from16 v16, p3

    check-cast v16, Ljava/lang/Number;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v16

    invoke-static {v10, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v16, 0x11

    if-ne v2, v4, :cond_1

    invoke-virtual {v6}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v6}, LJ/p;->Q()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    sget-object v10, Lx/e;->a:Lx/d;

    invoke-static {v1, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    sget-object v11, Lc0/p;->a:LI0/E;

    move-object/from16 v47, v9

    iget-wide v8, v15, LW1/a;->j:J

    invoke-static {v7, v8, v9, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v7

    int-to-float v8, v5

    move-object/from16 p1, v6

    iget-wide v5, v15, LW1/a;->h:J

    const v11, 0x3ecccccd    # 0.4f

    invoke-static {v11, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    invoke-static {v7, v8, v5, v6, v10}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v21

    const v5, 0x45916584

    move-object/from16 v6, p1

    invoke-virtual {v6, v5}, LJ/p;->V(I)V

    invoke-virtual {v6, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v6, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_2

    move-object/from16 v5, v47

    if-ne v7, v5, :cond_3

    goto :goto_2

    :cond_2
    move-object/from16 v5, v47

    :goto_2
    new-instance v7, LV1/x3;

    const/4 v8, 0x1

    invoke-direct {v7, v4, v3, v8}, LV1/x3;-><init>(Ljava/lang/String;LJ/c0;I)V

    invoke-virtual {v6, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    move-object/from16 v25, v7

    check-cast v25, LD2/a;

    invoke-virtual {v6, v14}, LJ/p;->q(Z)V

    const/16 v22, 0x0

    const/16 v26, 0x7

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v7

    const/16 v8, 0xc

    int-to-float v10, v8

    const/16 v8, 0x8

    int-to-float v11, v8

    const/4 v8, 0x7

    int-to-float v9, v8

    invoke-static {v7, v10, v9, v11, v9}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v7

    sget-object v8, LV/b;->n:LV/h;

    const/4 v9, 0x5

    int-to-float v9, v9

    invoke-static {v9}, Lt/i;->h(F)Lt/f;

    move-result-object v9

    const/16 v10, 0x36

    invoke-static {v9, v8, v6, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v9, v6, LJ/p;->P:I

    invoke-virtual {v6}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v6, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v6}, LJ/p;->Z()V

    iget-boolean v14, v6, LJ/p;->O:Z

    if-eqz v14, :cond_4

    invoke-virtual {v6, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v6}, LJ/p;->i0()V

    :goto_3
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v6, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v6, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v6, LJ/p;->O:Z

    if-nez v10, :cond_5

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_6

    :cond_5
    invoke-static {v9, v6, v9, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_6
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v6, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v7, v13, LW1/b;->k:LD0/J;

    const-wide/high16 v8, 0x4029000000000000L    # 12.5

    invoke-static {v8, v9}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v34, 0x0

    const v35, 0xfffffd

    const-wide/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    move-object/from16 v21, v7

    invoke-static/range {v21 .. v35}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v41

    const/16 v44, 0xc00

    const v45, 0xdffa

    const/16 v22, 0x0

    iget-wide v7, v15, LW1/a;->h:J

    move-wide/from16 v23, v7

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x1

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v43, 0x0

    move-object/from16 v21, v4

    move-object/from16 v42, v6

    invoke-static/range {v21 .. v45}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v21

    const-string v7, "Remove "

    invoke-static {v7, v4}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v22

    const/16 v4, 0xd

    int-to-float v7, v4

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v23

    iget-wide v7, v15, LW1/a;->h:J

    const/16 v27, 0x180

    move-wide/from16 v24, v7

    move-object/from16 v26, v6

    invoke-static/range {v21 .. v27}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v4, 0x1

    invoke-virtual {v6, v4}, LJ/p;->q(Z)V

    move-object v9, v5

    const/4 v5, 0x1

    const/4 v14, 0x0

    goto/16 :goto_1

    :cond_7
    :goto_4
    return-object v12

    :pswitch_0
    move-object/from16 v5, p1

    check-cast v5, Lt/r;

    move-object/from16 v6, p2

    check-cast v6, LJ/p;

    move-object/from16 v7, p3

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    invoke-static {v2, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v7, 0x11

    if-ne v2, v4, :cond_9

    invoke-virtual {v6}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v6}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_9
    :goto_5
    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v5, 0x0

    invoke-static {v2, v4, v6, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v6, LJ/p;->P:I

    invoke-virtual {v6}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v6, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v6}, LJ/p;->Z()V

    iget-boolean v10, v6, LJ/p;->O:Z

    if-eqz v10, :cond_a

    invoke-virtual {v6, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v6}, LJ/p;->i0()V

    :goto_6
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v6, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v6, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v6, LJ/p;->O:Z

    if-nez v5, :cond_b

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v5, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    :cond_b
    invoke-static {v4, v6, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v6, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v21, 0x6

    const/16 v22, 0x6

    const-string v17, "Profile theme"

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v20, v6

    invoke-static/range {v17 .. v22}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v6, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v13, LW1/b;->k:LD0/J;

    const/16 v4, 0xc

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v37

    const/16 v40, 0x0

    const v41, 0xfffa

    const-string v17, "Tints your avatar monogram and profile identity. Preview updates instantly."

    const/16 v18, 0x0

    iget-wide v4, v15, LW1/a;->d:J

    move-wide/from16 v19, v4

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x6

    move-object/from16 v38, v6

    invoke-static/range {v17 .. v41}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v6, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v18

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v19

    new-instance v1, LV1/n;

    invoke-direct {v1, v15, v3, v13}, LV1/n;-><init>(LW1/a;LJ/c0;LW1/b;)V

    const v2, 0x48432fba

    invoke-static {v2, v1, v6}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const v25, 0x1801b0

    const/16 v26, 0x39

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v24, v6

    invoke-static/range {v17 .. v26}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v6, v1}, LJ/p;->q(Z)V

    :goto_7
    return-object v12

    :pswitch_1
    move-object v5, v9

    move-object/from16 v2, p1

    check-cast v2, Lt/P;

    move-object/from16 v6, p2

    check-cast v6, LJ/p;

    move-object/from16 v7, p3

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    invoke-static {v10, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v7, 0x11

    if-ne v2, v4, :cond_f

    invoke-virtual {v6}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual {v6}, LJ/p;->Q()V

    :cond_e
    move-object/from16 v49, v12

    goto/16 :goto_16

    :cond_f
    :goto_8
    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->getPROFILE_THEMES()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v4}, Lcom/ar/music/app/data/ProfileTheme;->getKey()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const/16 v8, 0xe

    int-to-float v8, v8

    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v10

    invoke-static {v1, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v10

    if-eqz v7, :cond_10

    move-object/from16 p1, v10

    iget-wide v9, v15, LW1/a;->j:J

    goto :goto_a

    :cond_10
    move-object/from16 p1, v10

    sget-wide v9, Lc0/u;->g:J

    :goto_a
    sget-object v14, Lc0/p;->a:LI0/E;

    move-object/from16 v11, p1

    invoke-static {v11, v9, v10, v14}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v10

    const/4 v9, 0x1

    int-to-float v11, v9

    move-object/from16 p1, v10

    iget-wide v9, v15, LW1/a;->h:J

    if-eqz v7, :cond_11

    const v14, 0x3f19999a    # 0.6f

    invoke-static {v14, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v21

    move-wide/from16 v28, v9

    move-wide/from16 v9, v21

    goto :goto_b

    :cond_11
    move-wide/from16 v28, v9

    iget-wide v9, v15, LW1/a;->f:J

    :goto_b
    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    move-object/from16 v14, p1

    invoke-static {v14, v11, v9, v10, v8}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v21

    const v8, 0x458e37fe    # 4550.999f

    invoke-virtual {v6, v8}, LJ/p;->V(I)V

    invoke-virtual {v6, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v6, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v8, v9

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v8, :cond_13

    if-ne v9, v5, :cond_12

    goto :goto_c

    :cond_12
    const/4 v8, 0x7

    goto :goto_d

    :cond_13
    :goto_c
    new-instance v9, LV1/Y0;

    const/4 v8, 0x7

    invoke-direct {v9, v4, v3, v8}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v6, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_d
    move-object/from16 v25, v9

    check-cast v25, LD2/a;

    const/4 v9, 0x0

    invoke-virtual {v6, v9}, LJ/p;->q(Z)V

    const/16 v22, 0x0

    const/16 v26, 0x7

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v9

    const/16 v10, 0x8

    int-to-float v14, v10

    const/4 v8, 0x6

    int-to-float v8, v8

    invoke-static {v9, v14, v8}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    sget-object v14, LV/b;->n:LV/h;

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    const/16 v10, 0x36

    invoke-static {v8, v14, v6, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v14, v6, LJ/p;->P:I

    invoke-virtual {v6}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v6, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lu0/j;->b:Lu0/i;

    invoke-virtual {v6}, LJ/p;->Z()V

    move-object/from16 p1, v2

    iget-boolean v2, v6, LJ/p;->O:Z

    if-eqz v2, :cond_14

    invoke-virtual {v6, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_14
    invoke-virtual {v6}, LJ/p;->i0()V

    :goto_e
    sget-object v2, Lu0/j;->f:Lu0/h;

    invoke-static {v2, v6, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v6, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    move-object/from16 v16, v5

    iget-boolean v5, v6, LJ/p;->O:Z

    if-nez v5, :cond_15

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v46, v3

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_16

    goto :goto_f

    :cond_15
    move-object/from16 v46, v3

    :goto_f
    invoke-static {v14, v6, v14, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v6, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x16

    int-to-float v5, v5

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v9, Lx/e;->a:Lx/d;

    invoke-static {v5, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    invoke-virtual {v4}, Lcom/ar/music/app/data/ProfileTheme;->getC1()J

    move-result-wide v21

    move-object/from16 v48, v15

    invoke-static/range {v21 .. v22}, Lc0/p;->d(J)J

    move-result-wide v14

    move-object/from16 v49, v12

    new-instance v12, Lc0/u;

    invoke-direct {v12, v14, v15}, Lc0/u;-><init>(J)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/ProfileTheme;->getC2()J

    move-result-wide v14

    invoke-static {v14, v15}, Lc0/p;->d(J)J

    move-result-wide v14

    move-object/from16 v50, v13

    new-instance v13, Lc0/u;

    invoke-direct {v13, v14, v15}, Lc0/u;-><init>(J)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/ProfileTheme;->getC3()J

    move-result-wide v14

    invoke-static {v14, v15}, Lc0/p;->d(J)J

    move-result-wide v14

    move-object/from16 p3, v4

    new-instance v4, Lc0/u;

    invoke-direct {v4, v14, v15}, Lc0/u;-><init>(J)V

    filled-new-array {v12, v13, v4}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v31

    new-instance v4, Lc0/C;

    const/16 v32, 0x0

    const-wide v35, 0x7f8000007f800000L    # 1.404448428688076E306

    const-wide/16 v33, 0x0

    const/16 v37, 0x0

    move-object/from16 v30, v4

    invoke-direct/range {v30 .. v37}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v5, v4}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v4

    sget-wide v12, Lc0/u;->d:J

    const v5, 0x3eb33333    # 0.35f

    invoke-static {v5, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v14

    invoke-static {v4, v11, v14, v15, v9}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v4

    sget-object v5, LV/b;->h:LV/i;

    const/4 v9, 0x0

    invoke-static {v5, v9}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v9, v6, LJ/p;->P:I

    invoke-virtual {v6}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v6, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v6}, LJ/p;->Z()V

    iget-boolean v14, v6, LJ/p;->O:Z

    if-eqz v14, :cond_17

    invoke-virtual {v6, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_17
    invoke-virtual {v6}, LJ/p;->i0()V

    :goto_10
    invoke-static {v2, v6, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v6, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v6, LJ/p;->O:Z

    if-nez v0, :cond_18

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    invoke-static {v9, v6, v9, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v3, v6, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, 0x3666d206

    invoke-virtual {v6, v0}, LJ/p;->V(I)V

    if-eqz v7, :cond_1a

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v21

    const/16 v0, 0xd

    int-to-float v2, v0

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v23

    const/16 v22, 0x0

    const/16 v27, 0xdb0

    move-wide/from16 v24, v12

    move-object/from16 v26, v6

    invoke-static/range {v21 .. v27}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :goto_11
    const/4 v2, 0x0

    goto :goto_12

    :cond_1a
    const/16 v0, 0xd

    goto :goto_11

    :goto_12
    invoke-virtual {v6, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v6, v2}, LJ/p;->q(Z)V

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/ProfileTheme;->getLabel()Ljava/lang/String;

    move-result-object v21

    move-object/from16 v3, v50

    iget-object v4, v3, LW1/b;->k:LD0/J;

    if-eqz v7, :cond_1b

    sget-object v5, LI0/y;->j:LI0/y;

    :goto_13
    move-object/from16 v35, v5

    const-wide/high16 v10, 0x4029000000000000L    # 12.5

    goto :goto_14

    :cond_1b
    sget-object v5, LI0/y;->h:LI0/y;

    goto :goto_13

    :goto_14
    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v33

    const/16 v43, 0x0

    const v44, 0xfffff9

    const-wide/16 v31, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v4

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v41

    if-eqz v7, :cond_1c

    move-wide/from16 v23, v28

    move-object/from16 v5, v48

    goto :goto_15

    :cond_1c
    move-object/from16 v5, v48

    iget-wide v7, v5, LW1/a;->b:J

    move-wide/from16 v23, v7

    :goto_15
    const/16 v44, 0x0

    const v45, 0xfffa

    const/16 v22, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v43, 0x0

    move-object/from16 v42, v6

    invoke-static/range {v21 .. v45}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v6, v2}, LJ/p;->q(Z)V

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object v13, v3

    move-object v15, v5

    move-object/from16 v5, v16

    move-object/from16 v3, v46

    move-object/from16 v12, v49

    goto/16 :goto_9

    :goto_16
    return-object v49

    :pswitch_2
    move-object/from16 v46, v3

    move-object/from16 v49, v12

    move-object v3, v13

    move-object v5, v15

    move-object/from16 v0, p1

    check-cast v0, Lt/r;

    move-object/from16 v6, p2

    check-cast v6, LJ/p;

    move-object/from16 v7, p3

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v0, v7, 0x11

    if-ne v0, v4, :cond_1e

    invoke-virtual {v6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_1d

    goto :goto_17

    :cond_1d
    invoke-virtual {v6}, LJ/p;->Q()V

    goto/16 :goto_19

    :cond_1e
    :goto_17
    sget-object v0, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    const/4 v4, 0x0

    invoke-static {v0, v2, v6, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    iget v2, v6, LJ/p;->P:I

    invoke-virtual {v6}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v6, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v6}, LJ/p;->Z()V

    iget-boolean v10, v6, LJ/p;->O:Z

    if-eqz v10, :cond_1f

    invoke-virtual {v6, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_18

    :cond_1f
    invoke-virtual {v6}, LJ/p;->i0()V

    :goto_18
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v6, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v6, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v6, LJ/p;->O:Z

    if-nez v4, :cond_20

    invoke-virtual {v6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v4, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_21

    :cond_20
    invoke-static {v2, v6, v2, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_21
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v6, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, LV1/q;->a:Ljava/util/List;

    invoke-interface/range {v46 .. v46}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "No guide section matches \u201c"

    const-string v4, "\u201d."

    invoke-static {v2, v0, v4}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    iget-object v0, v3, LW1/b;->j:LD0/J;

    sget-object v23, LI0/y;->j:LI0/y;

    const/16 v31, 0x0

    const v32, 0xfffffb

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    move-object/from16 v18, v0

    invoke-static/range {v18 .. v32}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v37

    const/16 v40, 0x0

    const v41, 0xfffa

    const/16 v18, 0x0

    iget-wide v7, v5, LW1/a;->b:J

    move-wide/from16 v19, v7

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x0

    move-object/from16 v38, v6

    invoke-static/range {v17 .. v41}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x4

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v6, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v40, 0x0

    const v41, 0xfffa

    const-string v17, "Try a shorter word like play, lyrics, profile, launch, downloads or privacy."

    const/16 v18, 0x0

    iget-wide v0, v5, LW1/a;->c:J

    move-wide/from16 v19, v0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    iget-object v0, v3, LW1/b;->k:LD0/J;

    move-object/from16 v37, v0

    const/16 v39, 0x6

    move-object/from16 v38, v6

    invoke-static/range {v17 .. v41}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v6, v0}, LJ/p;->q(Z)V

    :goto_19
    return-object v49

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
