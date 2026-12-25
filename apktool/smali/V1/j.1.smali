.class public final LV1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LV1/j4;LV1/S2;ZI)V
    .locals 0

    .line 1
    iput p5, p0, LV1/j;->d:I

    iput-object p1, p0, LV1/j;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/j;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/j;->h:Ljava/lang/Object;

    iput-boolean p4, p0, LV1/j;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ZLD2/a;LW1/b;LW1/a;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/j;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/j;->e:Z

    iput-object p2, p0, LV1/j;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/j;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/j;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v0, p0

    iget v1, v0, LV1/j;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v10, p2

    check-cast v10, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, v0, LV1/j;->f:Ljava/lang/Object;

    check-cast v1, LV1/Q3;

    iget-boolean v7, v0, LV1/j;->e:Z

    const/16 v11, 0x6240

    iget-object v5, v1, LV1/Q3;->b:Ljava/util/List;

    iget-object v1, v0, LV1/j;->g:Ljava/lang/Object;

    move-object v3, v1

    check-cast v3, LV1/j4;

    iget-object v1, v0, LV1/j;->h:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, LV1/S2;

    const/4 v6, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, v5

    invoke-static/range {v2 .. v11}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v10, p2

    check-cast v10, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_3

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_5

    :cond_3
    :goto_2
    new-instance v2, Ljava/util/ArrayList;

    iget-object v1, v0, LV1/j;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_4
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_5
    iget-boolean v7, v0, LV1/j;->e:Z

    const/16 v11, 0x6240

    iget-object v1, v0, LV1/j;->g:Ljava/lang/Object;

    move-object v3, v1

    check-cast v3, LV1/j4;

    iget-object v1, v0, LV1/j;->h:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, LV1/S2;

    const/4 v6, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v2 .. v11}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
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

    if-ne v1, v2, :cond_7

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_18

    :cond_7
    :goto_6
    sget-object v1, LV/n;->a:LV/n;

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v14, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v3, v14, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    sget-object v7, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v15, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_8

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_7
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    :cond_9
    invoke-static {v5, v15, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/16 v6, 0x12

    const/16 v5, 0x1c

    iget-boolean v13, v0, LV1/j;->e:Z

    if-eqz v13, :cond_b

    int-to-float v7, v6

    goto :goto_8

    :cond_b
    int-to-float v7, v5

    :goto_8
    const/16 v5, 0xc

    if-eqz v13, :cond_c

    int-to-float v6, v5

    goto :goto_9

    :cond_c
    const/16 v6, 0x14

    int-to-float v6, v6

    :goto_9
    const/16 v5, 0x18

    if-eqz v13, :cond_d

    int-to-float v2, v2

    :goto_a
    const/16 v5, 0xc

    goto :goto_b

    :cond_d
    int-to-float v2, v5

    goto :goto_a

    :goto_b
    int-to-float v5, v5

    invoke-static {v4, v7, v2, v6, v5}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v2

    sget-object v4, LV/b;->m:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v4, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_e

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_c
    invoke-static {v12, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10

    :cond_f
    invoke-static {v5, v15, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    invoke-static {v8, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/4 v6, 0x0

    invoke-static {v3, v14, v15, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_11

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_11
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_d
    invoke-static {v12, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_12

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_13

    :cond_12
    invoke-static {v4, v15, v4, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    invoke-static {v8, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/16 v18, 0x6

    const-string v2, "About the Creator"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 p2, 0x1c

    move-object v5, v15

    const/16 v16, 0x0

    move/from16 v7, v18

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v6, v2

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v0, LV1/j;->g:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, LW1/b;

    iget-object v2, v7, LW1/b;->g:LD0/J;

    if-eqz v13, :cond_14

    invoke-static/range {p2 .. p2}, Lp3/l;->M(I)J

    move-result-wide v3

    :goto_e
    move-wide/from16 v30, v3

    goto :goto_f

    :cond_14
    const/16 v3, 0x24

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v3

    goto :goto_e

    :goto_f
    const/16 v40, 0x0

    const v41, 0xfffffd

    const-wide/16 v28, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    move-object/from16 v27, v2

    invoke-static/range {v27 .. v41}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v2, v0, LV1/j;->h:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "The person behind AR MUSIC"

    const/4 v3, 0x0

    move/from16 v17, v6

    iget-wide v5, v4, LW1/a;->b:J

    move-object/from16 v42, v4

    move-wide v4, v5

    const-wide/16 v18, 0x0

    move-object/from16 v44, v7

    move/from16 v43, v17

    move-wide/from16 v6, v18

    const/16 v17, 0x0

    move-object/from16 v45, v8

    move-object/from16 v8, v17

    move-object/from16 v46, v9

    move-object/from16 v9, v17

    move-object/from16 v47, v10

    move-object/from16 v10, v17

    const-wide/16 v17, 0x0

    move-object/from16 v48, v11

    move-object/from16 v49, v12

    move-wide/from16 v11, v17

    const/16 v17, 0x0

    move/from16 v50, v13

    move-object/from16 v13, v17

    const/16 v16, 0x0

    move-object/from16 v51, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x6

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v15, v43

    invoke-static {v1, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p1

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "The story, vision and message from the founder of AR MUSIC."

    const/4 v3, 0x0

    move-object/from16 v13, v42

    iget-wide v4, v13, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v52, v13

    move-object/from16 v13, v16

    move-object/from16 p1, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move/from16 v27, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v44

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, p1

    move-object/from16 v53, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    move-object/from16 v14, p1

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v2

    const/16 v3, 0x26

    int-to-float v8, v3

    const/16 v3, 0x12

    int-to-float v13, v3

    const v16, 0xd80c00

    const/16 v17, 0x334

    iget-object v3, v0, LV1/j;->f:Ljava/lang/Object;

    check-cast v3, LD2/a;

    const/4 v4, 0x0

    const-string v5, "Close About the Creator"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move v9, v13

    move-object v12, v14

    move/from16 v54, v13

    move/from16 v13, v16

    move-object v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v3, v15, v0, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v1}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v0}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v3

    invoke-static {v2, v3}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    const/16 v11, 0x1a

    const/16 v3, 0xe

    move/from16 v4, v50

    if-eqz v4, :cond_15

    int-to-float v5, v3

    :goto_10
    move/from16 v12, v54

    goto :goto_11

    :cond_15
    int-to-float v5, v11

    goto :goto_10

    :goto_11
    invoke-static {v2, v5, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/4 v13, 0x6

    move-object/from16 v5, v51

    invoke-static {v3, v5, v0, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v5, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_16

    move-object/from16 v7, v48

    invoke-virtual {v0, v7}, LJ/p;->m(LD2/a;)V

    :goto_12
    move-object/from16 v7, v49

    goto :goto_13

    :cond_16
    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_12

    :goto_13
    invoke-static {v7, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v47

    invoke-static {v3, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_17

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    :cond_17
    move-object/from16 v3, v46

    goto :goto_15

    :cond_18
    :goto_14
    move-object/from16 v3, v45

    goto :goto_16

    :goto_15
    invoke-static {v5, v0, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_14

    :goto_16
    invoke-static {v3, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v1, v14}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    move/from16 v3, p2

    int-to-float v3, v3

    if-eqz v4, :cond_19

    move v5, v12

    goto :goto_17

    :cond_19
    const/16 v5, 0x18

    int-to-float v5, v5

    :goto_17
    new-instance v6, Lt/Z;

    invoke-direct {v6, v5, v5, v5, v5}, Lt/Z;-><init>(FFFF)V

    const/16 v5, 0x8

    int-to-float v5, v5

    new-instance v7, LV1/h;

    move-object/from16 v9, v52

    move-object/from16 v10, v53

    invoke-direct {v7, v4, v10, v9}, LV1/h;-><init>(ZLW1/b;LW1/a;)V

    const v4, 0x5d83d5c5

    invoke-static {v4, v7, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const v8, 0x3f933333    # 1.15f

    const v16, 0x36c36

    const/16 v17, 0x0

    move-object v4, v6

    move v6, v8

    move-object v8, v0

    move-object v15, v9

    move/from16 v9, v16

    move-object v13, v10

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v2

    const-string v4, "AR MUSIC was created by Nishant, an independent young developer who started building this project at just 17 years old.\n\nDriven by a passion for music, technology and beautiful user experiences, Nishant set out to create a music platform that combines immersive Liquid Glass design, smooth animations and a powerful music-listening experience.\n\nAR MUSIC represents his vision of making music feel more personal, beautiful and enjoyable.\n\nWhat started as an idea became a project built through experimentation, learning, creativity and continuous improvement."

    const/4 v5, 0x0

    const-string v3, "Developer story"

    const/16 v7, 0x1b0

    const/16 v8, 0x8

    move-object v6, v0

    invoke-static/range {v2 .. v8}, LV1/q;->d(Li0/f;Ljava/lang/String;Ljava/lang/String;ZLJ/p;II)V

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v2

    const-string v4, "To build a premium music experience that brings beautiful design, powerful technology and the joy of music together."

    const/4 v5, 0x1

    const-string v3, "Vision"

    const/16 v7, 0xdb0

    const/4 v8, 0x0

    move-object v6, v0

    invoke-static/range {v2 .. v8}, LV1/q;->d(Li0/f;Ljava/lang/String;Ljava/lang/String;ZLJ/p;II)V

    invoke-static {}, Lp3/d;->D()Li0/f;

    move-result-object v2

    const-string v4, "\u201cThank you for being part of the AR MUSIC journey. Every listener and every bit of feedback helps this project grow.\u201d"

    const/4 v5, 0x1

    const-string v3, "A message from the developer"

    const/16 v7, 0xc30

    const/4 v8, 0x0

    move-object v6, v0

    invoke-static/range {v2 .. v8}, LV1/q;->d(Li0/f;Ljava/lang/String;Ljava/lang/String;ZLJ/p;II)V

    invoke-static {v1, v14}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    int-to-float v3, v11

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v5, LV1/i;

    const/4 v6, 0x0

    invoke-direct {v5, v13, v15, v6}, LV1/i;-><init>(LW1/b;LW1/a;I)V

    const v6, -0x70059a12

    invoke-static {v6, v5, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v9, 0x30db6

    const/16 v10, 0x10

    move/from16 v5, v27

    move-object v8, v0

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_18
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
