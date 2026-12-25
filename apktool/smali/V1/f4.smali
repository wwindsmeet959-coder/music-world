.class public final LV1/f4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Settings;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LW1/b;

.field public final synthetic g:LW1/a;


# direct methods
.method public constructor <init>(LV1/S2;LW1/a;LW1/b;Lcom/ar/music/app/data/Settings;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LV1/f4;->d:Lcom/ar/music/app/data/Settings;

    iput-object p1, p0, LV1/f4;->e:LV1/S2;

    iput-object p3, p0, LV1/f4;->f:LW1/b;

    iput-object p2, p0, LV1/f4;->g:LW1/a;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 69

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_a

    :cond_1
    :goto_0
    new-instance v2, LV1/b4;

    iget-object v14, v0, LV1/f4;->d:Lcom/ar/music/app/data/Settings;

    iget-object v15, v0, LV1/f4;->e:LV1/S2;

    const/16 v4, 0xc

    invoke-direct {v2, v14, v15, v4}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v4, 0x7e7b1b7d

    invoke-static {v4, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/16 v4, 0x1b6

    const-string v5, "Enable equalizer"

    const-string v6, "Boost or cut five bands by up to \u00b112 dB."

    invoke-static {v5, v6, v2, v1, v4}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object v13, LV/n;->a:LV/n;

    invoke-virtual {v14}, Lcom/ar/music/app/data/Settings;->getEqualizerEnabled()Z

    move-result v2

    if-eqz v2, :cond_2

    const/high16 v2, 0x3f800000    # 1.0f

    goto :goto_1

    :cond_2
    const v2, 0x3ee66666    # 0.45f

    :goto_1
    invoke-static {v13, v2}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object v2

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    sget-object v10, LV/b;->p:LV/g;

    const/4 v11, 0x6

    invoke-static {v3, v10, v1, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v7, v1, LJ/p;->O:Z

    if-eqz v7, :cond_3

    invoke-virtual {v1, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_2
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v1, LJ/p;->O:Z

    if-nez v5, :cond_4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    :cond_4
    invoke-static {v4, v1, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_5
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0xf97daf4

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    sget-object v2, LV1/g4;->c:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v26

    const/4 v8, 0x0

    :goto_3
    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    sget-object v7, LJ/l;->a:LJ/W;

    if-eqz v2, :cond_11

    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v27, v8, 0x1

    if-ltz v8, :cond_10

    move-object/from16 v21, v2

    check-cast v21, Ljava/lang/String;

    invoke-virtual {v14}, Lcom/ar/music/app/data/Settings;->getEqualizer()Ljava/util/List;

    move-result-object v2

    if-ltz v8, :cond_6

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v8, v3, :cond_6

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    goto :goto_4

    :cond_6
    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    :goto_4
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v28

    const/16 v2, 0xc

    int-to-float v2, v2

    mul-float v2, v2, v28

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v6

    sget-object v2, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v2, v1, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v1, v13}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v12, v1, LJ/p;->O:Z

    if-eqz v12, :cond_7

    invoke-virtual {v1, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_5
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v1, LJ/p;->O:Z

    if-nez v9, :cond_8

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    move/from16 v18, v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v9, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_9

    goto :goto_6

    :cond_8
    move/from16 v18, v6

    :goto_6
    invoke-static {v3, v1, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_9
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x38

    int-to-float v5, v5

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    sget-object v6, Lt/i;->c:Lt/c;

    const/4 v9, 0x0

    invoke-static {v6, v10, v1, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v9, v1, LJ/p;->P:I

    move-object/from16 v19, v7

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v1, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v1}, LJ/p;->Z()V

    move/from16 v20, v8

    iget-boolean v8, v1, LJ/p;->O:Z

    if-eqz v8, :cond_a

    invoke-virtual {v1, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_a
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_7
    invoke-static {v12, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v1, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v1, LJ/p;->O:Z

    if-nez v2, :cond_b

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    :cond_b
    invoke-static {v9, v1, v9, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v12, v0, LV1/f4;->f:LW1/b;

    iget-object v2, v12, LW1/b;->e:LD0/J;

    const-wide/high16 v44, 0x4023000000000000L    # 9.5

    invoke-static/range {v44 .. v45}, Lp3/l;->L(D)J

    move-result-wide v32

    const-wide v3, 0x3fd999999999999aL    # 0.4

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v37

    const/16 v42, 0x0

    const v43, 0xffff7d

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v2

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v11, v0, LV1/f4;->g:LW1/a;

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v2, 0x0

    iget-wide v3, v11, LW1/a;->c:J

    const-wide/16 v5, 0x0

    move/from16 v8, v18

    const/4 v9, 0x1

    const/4 v7, 0x0

    move-object/from16 v46, v19

    const/16 v18, 0x0

    move/from16 v48, v8

    move/from16 v47, v20

    move-object/from16 v8, v18

    move-object/from16 v9, v18

    const-wide/16 v17, 0x0

    move-object/from16 v29, v10

    move-object/from16 v49, v11

    move-wide/from16 v10, v17

    const/16 v17, 0x0

    move-object/from16 v50, v12

    move-object/from16 v12, v17

    const/16 v16, 0x0

    move-object/from16 v51, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 v30, v14

    move-object/from16 v52, v15

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 p1, v1

    move-object/from16 v1, v21

    move-object/from16 v21, v22

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v14, p1

    const/4 v15, 0x1

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    new-instance v4, LK2/a;

    const/high16 v1, -0x40800000    # -1.0f

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-direct {v4, v1, v13}, LK2/a;-><init>(FF)V

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Settings;->getEqualizerEnabled()Z

    move-result v5

    invoke-static {v13}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const v1, 0xbe03c8f

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    move-object/from16 v12, v52

    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    move/from16 v9, v47

    invoke-virtual {v14, v9}, LJ/p;->e(I)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_d

    move-object/from16 v1, v46

    if-ne v2, v1, :cond_e

    :cond_d
    new-instance v2, LV1/e4;

    invoke-direct {v2, v12, v9}, LV1/e4;-><init>(LV1/S2;I)V

    invoke-virtual {v14, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v2, LD2/c;

    const/4 v10, 0x0

    invoke-virtual {v14, v10}, LJ/p;->q(Z)V

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x20

    move/from16 v1, v28

    move-object v7, v14

    invoke-static/range {v1 .. v9}, LV1/C0;->m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V

    const-string v1, " dB"

    move/from16 v2, v48

    if-lez v2, :cond_f

    const-string v3, "+"

    invoke-static {v3, v1, v2}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    goto :goto_8

    :cond_f
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_8
    invoke-static/range {v44 .. v45}, Lp3/l;->L(D)J

    move-result-wide v55

    const-wide v2, 0x3fc999999999999aL    # 0.2

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v60

    const/16 v65, 0x0

    const v66, 0xffff7d

    move-object/from16 v2, v50

    iget-object v2, v2, LW1/b;->e:LD0/J;

    const-wide/16 v53, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v62, 0x0

    const/16 v64, 0x0

    move-object/from16 v52, v2

    invoke-static/range {v52 .. v66}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    const/16 v2, 0x32

    int-to-float v2, v2

    move-object/from16 v11, v51

    invoke-static {v11, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    const/16 v24, 0x0

    const v25, 0xfff8

    move-object/from16 v3, v49

    iget-wide v3, v3, LW1/a;->d:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v67, v11

    move-wide/from16 v10, v16

    const/16 v16, 0x0

    move-object/from16 v68, v12

    move-object/from16 v12, v16

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x30

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object v1, v2

    move/from16 v8, v27

    move-object/from16 v10, v29

    move-object/from16 v14, v30

    move-object/from16 v13, v67

    move-object/from16 v15, v68

    const/4 v11, 0x6

    goto/16 :goto_3

    :cond_10
    invoke-static {}, Lr2/m;->x()V

    const/4 v1, 0x0

    throw v1

    :cond_11
    move-object v2, v1

    move-object v1, v7

    move-object/from16 v67, v13

    move-object/from16 v68, v15

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object/from16 v5, v67

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    const/4 v5, 0x4

    int-to-float v9, v5

    const/4 v8, 0x0

    const/16 v12, 0xd

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v5

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    sget-object v7, LV/b;->m:LV/h;

    const/4 v8, 0x6

    invoke-static {v6, v7, v2, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v10, v2, LJ/p;->O:Z

    if-eqz v10, :cond_12

    invoke-virtual {v2, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_9
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v2, LJ/p;->O:Z

    if-nez v8, :cond_13

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_14

    :cond_13
    invoke-static {v7, v2, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v5, 0xf9883c1

    invoke-virtual {v2, v5}, LJ/p;->V(I)V

    move-object/from16 v5, v68

    invoke-virtual {v2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_15

    if-ne v7, v1, :cond_16

    :cond_15
    new-instance v7, LV1/a4;

    const/4 v6, 0x5

    invoke-direct {v7, v5, v6}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    check-cast v7, LD2/a;

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    const-string v6, "Flat"

    const/16 v8, 0x36

    invoke-static {v6, v7, v2, v8}, LV1/g4;->c(Ljava/lang/String;LD2/a;LJ/p;I)V

    const v6, 0xf988f81

    invoke-virtual {v2, v6}, LJ/p;->V(I)V

    invoke-virtual {v2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_17

    if-ne v7, v1, :cond_18

    :cond_17
    new-instance v7, LV1/a4;

    const/4 v6, 0x6

    invoke-direct {v7, v5, v6}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    check-cast v7, LD2/a;

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    const-string v6, "Warm"

    invoke-static {v6, v7, v2, v8}, LV1/g4;->c(Ljava/lang/String;LD2/a;LJ/p;I)V

    const v6, 0xf989b83

    invoke-virtual {v2, v6}, LJ/p;->V(I)V

    invoke-virtual {v2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_19

    if-ne v7, v1, :cond_1a

    :cond_19
    new-instance v7, LV1/a4;

    const/4 v6, 0x7

    invoke-direct {v7, v5, v6}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v7, LD2/a;

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    const-string v6, "Bright"

    invoke-static {v6, v7, v2, v8}, LV1/g4;->c(Ljava/lang/String;LD2/a;LJ/p;I)V

    const v6, 0xf98a841

    invoke-virtual {v2, v6}, LJ/p;->V(I)V

    invoke-virtual {v2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_1b

    if-ne v7, v1, :cond_1c

    :cond_1b
    new-instance v7, LV1/a4;

    const/16 v1, 0x8

    invoke-direct {v7, v5, v1}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1c
    check-cast v7, LD2/a;

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    const-string v1, "Bass boost"

    invoke-static {v1, v7, v2, v8}, LV1/g4;->c(Ljava/lang/String;LD2/a;LJ/p;I)V

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_a
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
