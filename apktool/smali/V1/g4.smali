.class public abstract LV1/g4;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;

.field public static final c:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lq2/o;

    const-string v1, "Karaoke"

    const-string v2, "Word fill"

    const-string v3, "karaoke"

    invoke-direct {v0, v3, v1, v2}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/i;

    const-string v2, "Word-by-word fill sweeps across each line in sync with the song."

    invoke-direct {v1, v0, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/o;

    const-string v2, "Apple"

    const-string v3, "Soft focus"

    const-string v4, "apple"

    invoke-direct {v0, v4, v2, v3}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/i;

    const-string v3, "Bold focus line blooms and sharpens while neighbours soften away."

    invoke-direct {v2, v0, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/o;

    const-string v3, "Holo"

    const-string v4, "Iridescent"

    const-string v5, "holo"

    invoke-direct {v0, v5, v3, v4}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v4, "Iridescent chrome gradient with a travelling glass shimmer on the active words."

    invoke-direct {v3, v0, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/o;

    const-string v4, "Classic"

    const-string v5, "Editorial"

    const-string v6, "classic"

    invoke-direct {v0, v6, v4, v5}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v5, "Editorial serif lyric sheet with a warm ink highlight \u2014 quiet and refined."

    invoke-direct {v4, v0, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/o;

    const-string v5, "Minimal"

    const-string v6, "Mono"

    const-string v7, "minimal"

    invoke-direct {v0, v7, v5, v6}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lq2/i;

    const-string v6, "Monospaced centre column with a single accent marker on the current line."

    invoke-direct {v5, v0, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2, v3, v4, v5}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/g4;->a:Ljava/util/List;

    new-instance v0, Lq2/o;

    const-string v1, "Scatter"

    const-string v2, "Tiles burst apart and snap back together as the new cover."

    const-string v3, "scatter"

    invoke-direct {v0, v3, v1, v2}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/o;

    const-string v2, "Paper Crush"

    const-string v3, "The sleeve crumples into a paper ball, then unfolds."

    const-string v4, "paper-crush"

    invoke-direct {v1, v4, v2, v3}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/o;

    const-string v3, "Disappear"

    const-string v4, "A soft cross-dissolve with a gentle liquid drift."

    const-string v5, "disappear"

    invoke-direct {v2, v5, v3, v4}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/o;

    const-string v4, "Liquid Morph"

    const-string v5, "A fluid warp field dissolves one cover into the next."

    const-string v6, "liquid-morph"

    invoke-direct {v3, v6, v4, v5}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2, v3}, [Lq2/o;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/g4;->b:Ljava/util/List;

    const-string v0, "3.5 kHz"

    const-string v1, "9 kHz"

    const-string v2, "60 Hz"

    const-string v3, "240 Hz"

    const-string v4, "1 kHz"

    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/g4;->c:Ljava/util/List;

    return-void
.end method

.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLD2/a;LJ/p;I)V
    .locals 55

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move/from16 v2, p4

    move-object/from16 v15, p5

    move-object/from16 v14, p6

    move/from16 v13, p7

    const-string v3, "id"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "label"

    invoke-static {v3, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "tag"

    invoke-static {v3, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "blurb"

    invoke-static {v3, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "onSelect"

    invoke-static {v3, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v3, -0x13707e6e

    invoke-virtual {v14, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v13, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v14, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v13

    goto :goto_1

    :cond_1
    move v3, v13

    :goto_1
    and-int/lit8 v6, v13, 0x30

    if-nez v6, :cond_3

    invoke-virtual {v14, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v3, v6

    :cond_3
    and-int/lit16 v6, v13, 0x180

    if-nez v6, :cond_5

    invoke-virtual {v14, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v3, v6

    :cond_5
    and-int/lit16 v6, v13, 0xc00

    if-nez v6, :cond_7

    invoke-virtual {v14, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_4

    :cond_6
    const/16 v6, 0x400

    :goto_4
    or-int/2addr v3, v6

    :cond_7
    and-int/lit16 v6, v13, 0x6000

    if-nez v6, :cond_9

    invoke-virtual {v14, v2}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_8

    const/16 v6, 0x4000

    goto :goto_5

    :cond_8
    const/16 v6, 0x2000

    :goto_5
    or-int/2addr v3, v6

    :cond_9
    const/high16 v6, 0x30000

    and-int/2addr v6, v13

    if-nez v6, :cond_b

    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    const/high16 v6, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v6, 0x10000

    :goto_6
    or-int/2addr v3, v6

    :cond_b
    move/from16 v27, v3

    const v3, 0x12493

    and-int v3, v27, v3

    const v6, 0x12492

    if-ne v3, v6, :cond_d

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v1, v4

    move-object v9, v14

    goto/16 :goto_13

    :cond_d
    :goto_7
    sget-object v3, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/a;

    sget-object v6, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    move-object v11, v6

    check-cast v11, LW1/b;

    sget-object v10, LV/n;->a:LV/n;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v10, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    const/16 v7, 0x12

    int-to-float v7, v7

    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v6, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    if-eqz v2, :cond_e

    move-object/from16 v16, v10

    iget-wide v9, v3, LW1/a;->j:J

    goto :goto_9

    :cond_e
    move-object/from16 v16, v10

    iget-boolean v8, v3, LW1/a;->a:Z

    if-eqz v8, :cond_f

    sget-wide v8, Lc0/u;->d:J

    const v10, 0x3d23d70a    # 0.04f

    :goto_8
    invoke-static {v10, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_9

    :cond_f
    sget-wide v8, Lc0/u;->d:J

    const v10, 0x3eeb851f    # 0.46f

    goto :goto_8

    :goto_9
    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v6, v9, v10, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v6

    const/4 v10, 0x1

    int-to-float v9, v10

    if-eqz v2, :cond_10

    move-object/from16 v18, v11

    iget-wide v10, v3, LW1/a;->h:J

    const v12, 0x3ee66666    # 0.45f

    invoke-static {v12, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v10

    goto :goto_a

    :cond_10
    move-object/from16 v18, v11

    iget-wide v10, v3, LW1/a;->f:J

    :goto_a
    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    invoke-static {v6, v9, v10, v11, v7}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v6

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v11, 0x7

    move-object v12, v8

    move-object v8, v9

    const/high16 v17, 0x3f800000    # 1.0f

    move-object v9, v10

    move-object/from16 v15, v16

    move-object/from16 v10, p5

    move-object/from16 v13, v18

    invoke-static/range {v6 .. v11}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v6

    const/16 v7, 0xb

    int-to-float v7, v7

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v6

    sget-object v7, LV/b;->n:LV/h;

    sget-object v8, Lt/i;->a:Lt/g0;

    const/16 v9, 0x30

    invoke-static {v8, v7, v14, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v10, v14, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v14, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v12

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v9, v14, LJ/p;->O:Z

    if-eqz v9, :cond_11

    invoke-virtual {v14, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_11
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_b
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v14, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v14, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v0, v14, LJ/p;->O:Z

    if-nez v0, :cond_12

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v0, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    :cond_12
    invoke-static {v10, v14, v10, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v14, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v4, 0x3a

    int-to-float v4, v4

    const/16 v6, 0x2e

    int-to-float v6, v6

    invoke-static {v15, v4, v6}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v4

    and-int/lit8 v6, v27, 0xe

    const/16 v10, 0x30

    or-int/2addr v6, v10

    invoke-static {v1, v4, v14, v6}, LV1/g4;->b(Ljava/lang/String;LV/q;LJ/p;I)V

    const/16 v4, 0xc

    int-to-float v4, v4

    invoke-static {v15, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v14, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v17 .. v17}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    sget-object v6, Lt/i;->c:Lt/c;

    sget-object v10, LV/b;->p:LV/g;

    const/4 v1, 0x0

    invoke-static {v6, v10, v14, v1}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v10, v14, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v14, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v5, v14, LJ/p;->O:Z

    if-eqz v5, :cond_14

    invoke-virtual {v14, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_14
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_c
    invoke-static {v9, v14, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v14, LJ/p;->O:Z

    if-nez v1, :cond_15

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    :cond_15
    invoke-static {v10, v14, v10, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    invoke-static {v0, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x7

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v5, 0x36

    invoke-static {v4, v7, v14, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v14, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v14, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v10, v14, LJ/p;->O:Z

    if-eqz v10, :cond_17

    invoke-virtual {v14, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_17
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_d
    invoke-static {v9, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v14, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v14, LJ/p;->O:Z

    if-nez v4, :cond_18

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_19

    :cond_18
    invoke-static {v5, v14, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v0, v14, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v4, v13, LW1/b;->j:LD0/J;

    sget-object v33, LI0/y;->j:LI0/y;

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xfffffb

    move-object/from16 v28, v4

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    if-eqz v2, :cond_1a

    iget-wide v4, v3, LW1/a;->h:J

    goto :goto_e

    :cond_1a
    iget-wide v4, v3, LW1/a;->b:J

    :goto_e
    shr-int/lit8 v6, v27, 0x3

    and-int/lit8 v24, v6, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v6, 0x0

    move-object v10, v3

    move-object v3, v6

    const-wide/16 v6, 0x0

    const/16 v17, 0x0

    move-object/from16 v43, v8

    move-object/from16 v8, v17

    move-object/from16 v44, v9

    move-object/from16 v9, v17

    move-object/from16 v45, v10

    move-object/from16 v10, v17

    const-wide/16 v17, 0x0

    move-object/from16 v48, v11

    move-object/from16 v47, v12

    move-object/from16 v46, v16

    move-wide/from16 v11, v17

    const/16 v16, 0x0

    move-object/from16 v49, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v50, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v2, p1

    move-object/from16 v22, v23

    move-object/from16 v23, p6

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v2, Lx/e;->a:Lx/d;

    move-object/from16 v15, v50

    invoke-static {v15, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    move-object/from16 v14, v45

    iget-boolean v3, v14, LW1/a;->a:Z

    if-eqz v3, :cond_1b

    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3da3d70a    # 0.08f

    :goto_f
    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    move-object/from16 v5, v46

    goto :goto_10

    :cond_1b
    sget-wide v3, Lc0/u;->b:J

    const v5, 0x3d4ccccd    # 0.05f

    goto :goto_f

    :goto_10
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v3, 0x2

    int-to-float v13, v3

    invoke-static {v2, v1, v13}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->d:LV/i;

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    move-object/from16 v11, p6

    iget v3, v11, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v5, v11, LJ/p;->O:Z

    if-eqz v5, :cond_1c

    move-object/from16 v5, v47

    invoke-virtual {v11, v5}, LJ/p;->m(LD2/a;)V

    :goto_11
    move-object/from16 v5, v44

    goto :goto_12

    :cond_1c
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    goto :goto_11

    :goto_12
    invoke-static {v5, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v43

    invoke-static {v2, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_1d

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1e

    :cond_1d
    move-object/from16 v2, v48

    invoke-static {v3, v11, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1e
    invoke-static {v0, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v1, p2

    invoke-virtual {v1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    const-string v0, "toUpperCase(...)"

    invoke-static {v0, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x8

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v31

    const-wide v3, 0x3fe999999999999aL    # 0.8

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v36

    const/16 v40, 0x0

    const/16 v41, 0x0

    move-object/from16 v0, v49

    iget-object v3, v0, LW1/b;->e:LD0/J;

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xffff7d

    move-object/from16 v28, v3

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/4 v3, 0x0

    iget-wide v4, v14, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move/from16 v51, v13

    move-object/from16 v13, v16

    move-object/from16 v52, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v53, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v23, p6

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p6

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    move/from16 v3, v51

    move-object/from16 v14, v53

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v31

    const/16 v3, 0xf

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v38

    const/16 v40, 0x0

    const/16 v41, 0x0

    iget-object v0, v0, LW1/b;->k:LD0/J;

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const v42, 0xfdfffd

    move-object/from16 v28, v0

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    shr-int/lit8 v0, v27, 0x9

    and-int/lit8 v24, v0, 0xe

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v3, 0x0

    move-object/from16 v0, v52

    iget-wide v4, v0, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v54, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v2, p3

    move-object/from16 v23, p6

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v9, p6

    const/4 v10, 0x1

    invoke-virtual {v9, v10}, LJ/p;->q(Z)V

    const v2, 0x61b1415c

    invoke-virtual {v9, v2}, LJ/p;->V(I)V

    if-eqz p4, :cond_1f

    const/4 v2, 0x6

    int-to-float v2, v2

    move-object/from16 v3, v54

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v9, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v2

    const/16 v4, 0x11

    int-to-float v4, v4

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    iget-wide v5, v0, LW1/a;->h:J

    const/16 v8, 0x1b0

    move-object/from16 v7, p6

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :cond_1f
    const/4 v0, 0x0

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    invoke-virtual {v9, v10}, LJ/p;->q(Z)V

    :goto_13
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_20

    new-instance v9, LV1/L1;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/L1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLD2/a;I)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_20
    return-void
.end method

.method public static final b(Ljava/lang/String;LV/q;LJ/p;I)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    const-string v4, "style"

    invoke-static {v4, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, -0x112ab3ef

    invoke-virtual {v2, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v3, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v2, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v3

    goto :goto_1

    :cond_1
    move v4, v3

    :goto_1
    and-int/lit8 v5, v3, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit8 v4, v4, 0x13

    const/16 v5, 0x12

    if-ne v4, v5, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_12

    :cond_5
    :goto_3
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v2, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/a;

    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->hashCode()I

    move-result v5

    const/4 v6, 0x0

    const/16 v7, 0xe

    const-string v8, "holo"

    const-string v9, "apple"

    const-string v10, "classic"

    const-string v11, "minimal"

    sparse-switch v5, :sswitch_data_0

    goto/16 :goto_4

    :sswitch_0
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    goto/16 :goto_4

    :cond_6
    const-wide v12, 0xff151517L

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v14

    new-instance v5, Lc0/u;

    invoke-direct {v5, v14, v15}, Lc0/u;-><init>(J)V

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v14, Lc0/u;

    invoke-direct {v14, v12, v13}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v14}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v6, v7}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v5

    goto/16 :goto_5

    :sswitch_1
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto/16 :goto_4

    :cond_7
    const-wide v12, 0xfffff6e8L

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v5, Lc0/u;

    invoke-direct {v5, v12, v13}, Lc0/u;-><init>(J)V

    const-wide v12, 0xfff0e3ccL

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v14, Lc0/u;

    invoke-direct {v14, v12, v13}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v14}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v6, v7}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v5

    goto/16 :goto_5

    :sswitch_2
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_4

    :cond_8
    const-wide v12, 0xfff2f2f6L

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v5, Lc0/u;

    invoke-direct {v5, v12, v13}, Lc0/u;-><init>(J)V

    const-wide v12, 0xffdadae2L

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v14, Lc0/u;

    invoke-direct {v14, v12, v13}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v14}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v6, v7}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v5

    goto :goto_5

    :sswitch_3
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    const-wide v5, 0xff9cc7ffL

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    new-instance v12, Lc0/u;

    invoke-direct {v12, v5, v6}, Lc0/u;-><init>(J)V

    const-wide v5, 0xffe3b5ffL

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    new-instance v13, Lc0/u;

    invoke-direct {v13, v5, v6}, Lc0/u;-><init>(J)V

    const-wide v5, 0xffffd6a8L

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    new-instance v14, Lc0/u;

    invoke-direct {v14, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v12, v13, v14}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    new-instance v5, Lc0/C;

    const-wide/16 v15, 0x0

    const/16 v19, 0x0

    const/4 v14, 0x0

    const-wide v17, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object v12, v5

    invoke-direct/range {v12 .. v19}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    goto :goto_5

    :cond_9
    :goto_4
    iget-wide v12, v4, LW1/a;->h:J

    const v5, 0x3e6147ae    # 0.22f

    invoke-static {v5, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    new-instance v5, Lc0/u;

    invoke-direct {v5, v12, v13}, Lc0/u;-><init>(J)V

    iget-wide v12, v4, LW1/a;->h:J

    const v14, 0x3dcccccd    # 0.1f

    invoke-static {v14, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    new-instance v14, Lc0/u;

    invoke-direct {v14, v12, v13}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v14}, [Lc0/u;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v6, v7}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v5

    :goto_5
    int-to-float v6, v7

    invoke-static {v6}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    invoke-static {v1, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    invoke-static {v7, v5}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v5

    const/4 v7, 0x1

    int-to-float v12, v7

    iget-wide v13, v4, LW1/a;->f:J

    invoke-static {v6}, Lx/e;->a(F)Lx/d;

    move-result-object v6

    invoke-static {v5, v12, v13, v14, v6}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v5

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v5

    sget-object v6, LV/b;->h:LV/i;

    const/4 v12, 0x0

    invoke-static {v6, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v13, v2, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v15, Lu0/k;->c:Lu0/j;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v2, LJ/p;->O:Z

    if-eqz v12, :cond_a

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_6
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v2, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v14, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v2, LJ/p;->O:Z

    if-nez v7, :cond_b

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v7, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    :cond_b
    invoke-static {v13, v2, v13, v14}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v5, 0x5

    int-to-float v5, v5

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    sget-object v13, LV/b;->q:LV/g;

    move/from16 v18, v5

    sget-object v5, LV/n;->a:LV/n;

    const/16 v3, 0x36

    invoke-static {v7, v13, v2, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v7, v2, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v13

    move-object/from16 v19, v4

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v20, v5

    iget-boolean v5, v2, LJ/p;->O:Z

    if-eqz v5, :cond_d

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_d
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_7
    invoke-static {v12, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v2, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v2, LJ/p;->O:Z

    if-nez v3, :cond_e

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    :cond_e
    invoke-static {v7, v2, v7, v14}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    invoke-static {v1, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0x6a228728

    invoke-virtual {v2, v1}, LJ/p;->V(I)V

    const/4 v1, 0x0

    :goto_8
    const/4 v3, 0x3

    if-ge v1, v3, :cond_19

    const/4 v4, 0x1

    if-ne v1, v4, :cond_10

    const v4, 0x3f733333    # 0.95f

    goto :goto_9

    :cond_10
    const v4, 0x3f3851ec    # 0.72f

    :goto_9
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_1

    :cond_11
    :goto_a
    const/4 v5, 0x1

    goto :goto_d

    :sswitch_4
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto :goto_a

    :cond_12
    const-wide v5, 0xffe8e8ecL

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    :goto_b
    move-wide v12, v5

    move-object/from16 v6, v19

    move-object/from16 v7, v20

    const/4 v5, 0x1

    goto :goto_f

    :sswitch_5
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_13

    goto :goto_a

    :cond_13
    const-wide v5, 0xff4a3a28L

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    goto :goto_b

    :sswitch_6
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    goto :goto_a

    :cond_14
    const/4 v5, 0x1

    if-ne v1, v5, :cond_15

    const-wide v5, 0xff1c1c1eL

    :goto_c
    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    goto :goto_b

    :cond_15
    const-wide v5, 0xff8e8e93L

    goto :goto_c

    :sswitch_7
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_11

    const-wide v5, 0xff2a1a5eL    # 2.1150700015E-314

    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    goto :goto_b

    :goto_d
    move-object/from16 v6, v19

    if-ne v1, v5, :cond_16

    iget-wide v12, v6, LW1/a;->h:J

    :goto_e
    move-object/from16 v7, v20

    goto :goto_f

    :cond_16
    iget-wide v12, v6, LW1/a;->c:J

    const v7, 0x3ee66666    # 0.45f

    invoke-static {v7, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    goto :goto_e

    :goto_f
    invoke-static {v7, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    if-ne v1, v5, :cond_17

    move/from16 v3, v18

    goto :goto_10

    :cond_17
    int-to-float v3, v3

    :goto_10
    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    sget-object v4, Lx/e;->a:Lx/d;

    invoke-static {v3, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    if-ne v1, v5, :cond_18

    const/high16 v4, 0x3f800000    # 1.0f

    goto :goto_11

    :cond_18
    const v4, 0x3f0ccccd    # 0.55f

    :goto_11
    invoke-static {v4, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v4

    sget-object v12, Lc0/p;->a:LI0/E;

    invoke-static {v3, v4, v5, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v2, v4}, Lt/n;->a(LV/q;LJ/p;I)V

    add-int/lit8 v1, v1, 0x1

    move-object/from16 v19, v6

    move-object/from16 v20, v7

    goto/16 :goto_8

    :cond_19
    const/4 v4, 0x0

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_12
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_1a

    new-instance v2, LV1/T;

    const/4 v3, 0x2

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v2, v0, v4, v5, v3}, LV1/T;-><init>(Ljava/lang/String;LV/q;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_1a
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x30f4ca -> :sswitch_3
        0x58b835a -> :sswitch_2
        0x32e13892 -> :sswitch_1
        0x3f738da1 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        0x30f4ca -> :sswitch_7
        0x58b835a -> :sswitch_6
        0x32e13892 -> :sswitch_5
        0x3f738da1 -> :sswitch_4
    .end sparse-switch
.end method

.method public static final c(Ljava/lang/String;LD2/a;LJ/p;I)V
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v15, p1

    move-object/from16 v13, p2

    move/from16 v14, p3

    sget-object v1, Lt/g0;->b:Lt/g0;

    const v2, 0x30f493dc

    invoke-virtual {v13, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v14, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v13, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v14

    goto :goto_1

    :cond_1
    move v1, v14

    :goto_1
    and-int/lit8 v2, v14, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v13, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v14, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    move v7, v1

    and-int/lit16 v1, v7, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v0, v13

    goto/16 :goto_8

    :cond_7
    :goto_4
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v13, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v13, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LW1/b;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    sget-object v2, Lx/e;->a:Lx/d;

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    iget-boolean v3, v8, LW1/a;->a:Z

    if-eqz v3, :cond_8

    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3d8f5c29    # 0.07f

    :goto_5
    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    goto :goto_6

    :cond_8
    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3f19999a    # 0.6f

    goto :goto_5

    :goto_6
    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const/4 v12, 0x1

    int-to-float v3, v12

    iget-wide v4, v8, LW1/a;->f:J

    invoke-static {v1, v3, v4, v5, v2}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v2, 0x0

    const/4 v6, 0x7

    move-object/from16 v5, p1

    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    const/16 v2, 0x8

    int-to-float v2, v2

    const/4 v3, 0x0

    invoke-static {v1, v3, v2, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->h:LV/i;

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v3, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v13, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v6, v13, LJ/p;->O:Z

    if-eqz v6, :cond_9

    invoke-virtual {v13, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_9
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_7
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v13, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v13, LJ/p;->O:Z

    if-nez v4, :cond_a

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    :cond_a
    invoke-static {v3, v13, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v13, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v9, LW1/b;->l:LD0/J;

    const-wide/high16 v2, 0x4027000000000000L    # 11.5

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffffd

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v1, v7, 0x3

    and-int/lit8 v22, v1, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    iget-wide v2, v8, LW1/a;->b:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v12, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x1

    const/16 v23, 0xc00

    const v24, 0xdffa

    move-object/from16 v0, p0

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p2

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_8
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v1, LV1/e;

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move/from16 v4, p3

    invoke-direct {v1, v2, v3, v4}, LV1/e;-><init>(Ljava/lang/String;LD2/a;I)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final d(Ljava/util/List;Ljava/lang/String;LD2/c;LJ/p;I)V
    .locals 45

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move/from16 v1, p4

    const v4, 0x5c6597fb

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v1, 0x6

    const/4 v5, 0x2

    move-object/from16 v6, p0

    if-nez v4, :cond_1

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    or-int/2addr v4, v1

    goto :goto_1

    :cond_1
    move v4, v1

    :goto_1
    and-int/lit8 v7, v1, 0x30

    if-nez v7, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v4, v7

    :cond_3
    and-int/lit16 v7, v1, 0x180

    const/16 v15, 0x100

    if-nez v7, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    move v7, v15

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v4, v7

    :cond_5
    move v7, v4

    and-int/lit16 v4, v7, 0x93

    const/16 v8, 0x92

    if-ne v4, v8, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_f

    :cond_7
    :goto_4
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/a;

    sget-object v8, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v8}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LW1/b;

    sget-object v14, LV/n;->a:LV/n;

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v14, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v9

    iget-boolean v10, v4, LW1/a;->a:Z

    if-eqz v10, :cond_8

    sget-wide v10, Lc0/u;->d:J

    const v12, 0x3d75c28f    # 0.06f

    :goto_5
    invoke-static {v12, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v10

    goto :goto_6

    :cond_8
    sget-wide v10, Lc0/u;->d:J

    const v12, 0x3f0ccccd    # 0.55f

    goto :goto_5

    :goto_6
    sget-object v12, Lc0/p;->a:LI0/E;

    invoke-static {v9, v10, v11, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v9

    const/4 v11, 0x1

    int-to-float v10, v11

    move-object/from16 v16, v12

    iget-wide v11, v4, LW1/a;->f:J

    invoke-static {v9, v10, v11, v12, v8}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v8

    const/4 v9, 0x3

    int-to-float v9, v9

    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v8

    int-to-float v5, v5

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    sget-object v9, LV/b;->m:LV/h;

    const/4 v12, 0x6

    invoke-static {v5, v9, v0, v12}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v12, v0, LJ/p;->O:Z

    if-eqz v12, :cond_9

    invoke-virtual {v0, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_7
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v0, LJ/p;->O:Z

    if-nez v10, :cond_a

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_b

    :cond_a
    invoke-static {v9, v0, v9, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v5, 0x39803f2c

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v29

    :goto_8
    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-interface/range {v29 .. v29}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq2/i;

    iget-object v9, v5, Lq2/i;->d:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget-object v5, v5, Lq2/i;->e:Ljava/lang/Object;

    move-object/from16 v24, v5

    check-cast v24, Ljava/lang/String;

    invoke-static {v2, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    sget-object v10, Lx/e;->a:Lx/d;

    invoke-static {v14, v10}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v10

    if-eqz v5, :cond_c

    iget-wide v11, v4, LW1/a;->b:J

    :goto_9
    move-object/from16 v8, v16

    goto :goto_a

    :cond_c
    sget-wide v11, Lc0/u;->g:J

    goto :goto_9

    :goto_a
    invoke-static {v10, v11, v12, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v30

    const v10, 0x3111db8f

    invoke-virtual {v0, v10}, LJ/p;->V(I)V

    and-int/lit16 v10, v7, 0x380

    if-ne v10, v15, :cond_d

    const/4 v10, 0x1

    goto :goto_b

    :cond_d
    const/4 v10, 0x0

    :goto_b
    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v10, v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_e

    sget-object v10, LJ/l;->a:LJ/W;

    if-ne v11, v10, :cond_f

    :cond_e
    new-instance v11, LV1/S1;

    const/4 v10, 0x1

    invoke-direct {v11, v10, v9, v3}, LV1/S1;-><init>(ILjava/lang/String;LD2/c;)V

    invoke-virtual {v0, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    move-object/from16 v34, v11

    check-cast v34, LD2/a;

    const/4 v9, 0x0

    invoke-virtual {v0, v9}, LJ/p;->q(Z)V

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x7

    invoke-static/range {v30 .. v35}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v9

    const/16 v10, 0xb

    int-to-float v10, v10

    const/4 v12, 0x6

    int-to-float v11, v12

    invoke-static {v9, v10, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    sget-object v10, LV/b;->h:LV/i;

    const/4 v11, 0x0

    invoke-static {v10, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v11, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v0, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-eqz v1, :cond_10

    invoke-virtual {v0, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_10
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_c
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v0, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v0, LJ/p;->O:Z

    if-nez v10, :cond_11

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_12

    :cond_11
    invoke-static {v11, v0, v11, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_12
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v13, LW1/b;->l:LD0/J;

    const-wide/high16 v9, 0x4027000000000000L    # 11.5

    invoke-static {v9, v10}, Lp3/l;->L(D)J

    move-result-wide v33

    const/16 v42, 0x0

    const/16 v43, 0x0

    const-wide/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const v44, 0xfffffd

    move-object/from16 v30, v1

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v1

    if-eqz v5, :cond_14

    iget-boolean v5, v4, LW1/a;->a:Z

    if-eqz v5, :cond_13

    const-wide v9, 0xff141416L

    invoke-static {v9, v10}, Lc0/p;->d(J)J

    move-result-wide v9

    :goto_d
    move-wide/from16 v30, v9

    goto :goto_e

    :cond_13
    sget-wide v9, Lc0/u;->d:J

    goto :goto_d

    :cond_14
    iget-wide v9, v4, LW1/a;->c:J

    goto :goto_d

    :goto_e
    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v9, 0x0

    move-object v12, v8

    move-wide v8, v9

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v15, 0x1

    const/16 v17, 0x0

    move-object/from16 v32, v12

    const/16 v33, 0x6

    move-object/from16 v12, v17

    const-wide/16 v17, 0x0

    move-object/from16 v34, v13

    move-object/from16 v35, v14

    move-wide/from16 v13, v17

    const/16 v17, 0x0

    const/16 v36, 0x100

    move-object/from16 v15, v17

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object/from16 v37, v4

    move-object/from16 v4, v24

    move/from16 v38, v7

    move-wide/from16 v6, v30

    move-object/from16 v24, v1

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object/from16 v6, p0

    move/from16 v1, p4

    move-object/from16 v16, v32

    move-object/from16 v13, v34

    move-object/from16 v14, v35

    move/from16 v15, v36

    move-object/from16 v4, v37

    move/from16 v7, v38

    goto/16 :goto_8

    :cond_15
    const/4 v1, 0x1

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_f
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_16

    new-instance v7, LV1/R3;

    const/4 v5, 0x3

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/R3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V
    .locals 47

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move/from16 v2, p4

    const v1, -0x573583f8

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v2, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v2

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v4, v2

    :goto_1
    and-int/lit8 v5, v2, 0x30

    const/16 v29, 0x10

    move-object/from16 v7, p1

    if-nez v5, :cond_3

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    move/from16 v5, v29

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v5, v2, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v4, v5

    :cond_5
    and-int/lit16 v5, v4, 0x93

    const/16 v8, 0x92

    if-ne v5, v8, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_7
    :goto_4
    sget-object v5, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    move-object v15, v5

    check-cast v15, LW1/b;

    sget-object v5, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    move-object v13, v5

    check-cast v13, LW1/a;

    sget-object v14, LV/n;->a:LV/n;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v14, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v8

    const/4 v9, 0x7

    int-to-float v9, v9

    const/4 v10, 0x0

    const/4 v12, 0x1

    invoke-static {v8, v10, v9, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v8

    sget-object v9, LV/b;->n:LV/h;

    const/16 v10, 0xc

    int-to-float v10, v10

    invoke-static {v10}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    const/16 v11, 0x36

    invoke-static {v10, v9, v0, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    iget v10, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v0, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v12, v0, LJ/p;->O:Z

    if-eqz v12, :cond_8

    invoke-virtual {v0, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_5
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v5, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    :cond_9
    invoke-static {v10, v0, v10, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5}, Lt/f0;->c(F)LV/q;

    move-result-object v5

    sget-object v8, Lt/i;->c:Lt/c;

    sget-object v10, LV/b;->p:LV/g;

    const/4 v2, 0x0

    invoke-static {v8, v10, v0, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v8, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_b

    invoke-virtual {v0, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_b
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_6
    invoke-static {v12, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    invoke-static {v8, v0, v8, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v1, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v15, LW1/b;->j:LD0/J;

    sget-object v35, LI0/y;->j:LI0/y;

    const/16 v42, 0x0

    const/16 v43, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const v44, 0xfffffb

    move-object/from16 v30, v1

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v1

    iget-wide v6, v13, LW1/a;->b:J

    and-int/lit8 v26, v4, 0xe

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v2, 0x1

    const-wide/16 v16, 0x0

    move-object v2, v13

    move-object/from16 v45, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v46, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move/from16 v31, v4

    move-object/from16 v4, p0

    move-object/from16 v24, v1

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x2

    int-to-float v1, v1

    move-object/from16 v4, v45

    invoke-static {v4, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const-wide/high16 v4, 0x4027000000000000L    # 11.5

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v9

    invoke-static/range {v29 .. v29}, Lp3/l;->M(I)J

    move-result-wide v16

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v5, v46

    iget-object v6, v5, LW1/b;->k:LD0/J;

    const-wide/16 v7, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const v20, 0xfdfffd

    invoke-static/range {v6 .. v20}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    shr-int/lit8 v1, v31, 0x3

    and-int/lit8 v26, v1, 0xe

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/4 v5, 0x0

    iget-wide v6, v2, LW1/a;->c:J

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object/from16 v4, p1

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    shr-int/lit8 v2, v31, 0x6

    and-int/lit8 v2, v2, 0xe

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_7
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_e

    new-instance v7, LV1/R3;

    const/4 v5, 0x2

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/R3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final f(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 24

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const-string v0, "state"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x646730

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v2, v14

    move-object v3, v15

    goto/16 :goto_a

    :cond_5
    :goto_3
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/b;

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v1

    iget-object v0, v9, LV1/S2;->r:LT2/A;

    invoke-static {v0, v15}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v7

    const v0, 0x11a56c76

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v5, LJ/l;->a:LJ/W;

    if-nez v0, :cond_6

    if-ne v2, v5, :cond_7

    :cond_6
    new-instance v2, LV1/h3;

    const/16 v0, 0x1b

    invoke-direct {v2, v9, v0}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/4 v13, 0x1

    invoke-static {v0, v2, v15, v0, v13}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-object v2, LV/n;->a:LV/n;

    iget-wide v10, v4, LW1/a;->u:J

    sget-object v6, Lc0/p;->a:LI0/E;

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v12, v10, v11, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v16

    const v6, 0x11a58080

    invoke-virtual {v15, v6}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v5, :cond_8

    new-instance v6, Ls/i;

    invoke-direct {v6}, Ls/i;-><init>()V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v17, v6

    check-cast v17, Ls/i;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const v6, 0x11a587f6

    invoke-virtual {v15, v6}, LJ/p;->V(I)V

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v6, :cond_9

    if-ne v10, v5, :cond_a

    :cond_9
    new-instance v10, LV1/h3;

    const/16 v6, 0x1c

    invoke-direct {v10, v9, v6}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    move-object/from16 v20, v10

    check-cast v20, LD2/a;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x1c

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v6

    sget-object v10, LV/b;->h:LV/i;

    invoke-static {v10, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v11, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-eqz v0, :cond_b

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v15, LJ/p;->O:Z

    if-nez v10, :cond_c

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_d

    :cond_c
    invoke-static {v11, v15, v11, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x18

    if-eqz v1, :cond_e

    const/16 v6, 0x8

    int-to-float v6, v6

    goto :goto_5

    :cond_e
    int-to-float v6, v0

    :goto_5
    if-eqz v1, :cond_f

    const/16 v10, 0xa

    :goto_6
    int-to-float v10, v10

    goto :goto_7

    :cond_f
    const/16 v10, 0x1a

    goto :goto_6

    :goto_7
    invoke-static {v2, v6, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v6, 0x398

    int-to-float v6, v6

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v2

    const v6, 0x3f75c28f    # 0.96f

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v18

    const v2, 0x263ce3f

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v5, :cond_10

    new-instance v2, Ls/i;

    invoke-direct {v2}, Ls/i;-><init>()V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v19, v2

    check-cast v19, Ls/i;

    const v2, 0x263d59b

    const/4 v6, 0x0

    invoke-static {v15, v6, v2}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v5, :cond_11

    new-instance v2, LF1/e;

    const/4 v5, 0x6

    invoke-direct {v2, v5}, LF1/e;-><init>(I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object/from16 v22, v2

    check-cast v22, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v15, v2}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x1c

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v10

    if-eqz v1, :cond_12

    const/16 v2, 0x1c

    :goto_8
    int-to-float v2, v2

    move v11, v2

    const/4 v2, 0x0

    goto :goto_9

    :cond_12
    const/16 v2, 0x24

    goto :goto_8

    :goto_9
    int-to-float v2, v2

    new-instance v12, Lt/Z;

    invoke-direct {v12, v2, v2, v2, v2}, Lt/Z;-><init>(FFFF)V

    int-to-float v13, v0

    new-instance v6, LV1/o;

    iget-object v5, v8, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    move-object v0, v6

    move-object/from16 v2, p1

    move-object v14, v6

    move-object/from16 v6, p0

    invoke-direct/range {v0 .. v7}, LV1/o;-><init>(ZLV1/S2;LW1/b;LW1/a;Lcom/ar/music/app/data/Settings;LV1/j4;LJ/c0;)V

    const v0, 0x27f0d3b9

    invoke-static {v0, v14, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v18, 0x10

    const/4 v14, 0x0

    const v17, 0x30d80

    const/4 v1, 0x1

    move/from16 v2, p3

    move-object v3, v15

    move-object v15, v0

    move-object/from16 v16, p2

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    :goto_a
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v1, LV1/g;

    const/16 v3, 0x15

    invoke-direct {v1, v8, v9, v2, v3}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V
    .locals 18

    move-object/from16 v9, p4

    move/from16 v10, p5

    const v0, -0x6de544a6

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v10, 0x6

    const/4 v1, 0x4

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v9, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v2, v10, 0x30

    move-object/from16 v12, p1

    if-nez v2, :cond_3

    invoke-virtual {v9, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v10, 0x180

    move-object/from16 v13, p2

    if-nez v2, :cond_5

    invoke-virtual {v9, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v10, 0xc00

    move-object/from16 v14, p3

    if-nez v2, :cond_7

    invoke-virtual {v9, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v0, v0, 0x493

    const/16 v2, 0x492

    if-ne v0, v2, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto :goto_8

    :cond_9
    :goto_5
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/b;

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v2, 0x1a

    int-to-float v15, v2

    invoke-static/range {p4 .. p4}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_a

    const/16 v2, 0xe

    :goto_6
    int-to-float v2, v2

    goto :goto_7

    :cond_a
    const/16 v2, 0x12

    goto :goto_6

    :goto_7
    new-instance v8, Lt/Z;

    invoke-direct {v8, v2, v2, v2, v2}, Lt/Z;-><init>(FFFF)V

    int-to-float v1, v1

    new-instance v7, LV1/y3;

    move-object v2, v7

    move-object/from16 v5, p2

    move-object/from16 v6, p1

    move/from16 v16, v1

    move-object v1, v7

    move-object/from16 v7, p0

    move-object/from16 v17, v8

    move-object/from16 v8, p3

    invoke-direct/range {v2 .. v8}, LV1/y3;-><init>(LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Li0/f;LR/a;)V

    const v2, 0x4ad8b669    # 7101236.5f

    invoke-static {v2, v1, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30c36

    move/from16 v3, v16

    move v1, v15

    move-object/from16 v2, v17

    move-object/from16 v6, p4

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v7, LV1/L;

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LV1/L;-><init>(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;I)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_b
    return-void
.end method

.method public static final h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V
    .locals 49

    move-object/from16 v2, p6

    move/from16 v3, p7

    const v0, 0x178abf53

    invoke-virtual {v2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v3, 0x6

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v2, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v3

    goto :goto_1

    :cond_1
    move-object/from16 v0, p0

    move v1, v3

    :goto_1
    and-int/lit8 v4, v3, 0x30

    const/16 v25, 0x10

    move-object/from16 v13, p1

    if-nez v4, :cond_3

    invoke-virtual {v2, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    move/from16 v4, v25

    :goto_2
    or-int/2addr v1, v4

    :cond_3
    and-int/lit16 v4, v3, 0x180

    move/from16 v14, p2

    if-nez v4, :cond_5

    invoke-virtual {v2, v14}, LJ/p;->d(F)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v1, v4

    :cond_5
    and-int/lit16 v4, v3, 0xc00

    move-object/from16 v12, p3

    if-nez v4, :cond_7

    invoke-virtual {v2, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_4

    :cond_6
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v1, v4

    :cond_7
    and-int/lit16 v4, v3, 0x6000

    if-nez v4, :cond_a

    and-int/lit8 v4, p8, 0x10

    if-nez v4, :cond_8

    move-object/from16 v4, p4

    invoke-virtual {v2, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    const/16 v5, 0x4000

    goto :goto_5

    :cond_8
    move-object/from16 v4, p4

    :cond_9
    const/16 v5, 0x2000

    :goto_5
    or-int/2addr v1, v5

    goto :goto_6

    :cond_a
    move-object/from16 v4, p4

    :goto_6
    const/high16 v5, 0x30000

    and-int/2addr v5, v3

    move-object/from16 v11, p5

    if-nez v5, :cond_c

    invoke-virtual {v2, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    const/high16 v5, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v5, 0x10000

    :goto_7
    or-int/2addr v1, v5

    :cond_c
    const v5, 0x12493

    and-int/2addr v5, v1

    const v6, 0x12492

    if-ne v5, v6, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_8

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v9, v2

    move-object v5, v4

    goto/16 :goto_f

    :cond_e
    :goto_8
    invoke-virtual/range {p6 .. p6}, LJ/p;->S()V

    and-int/lit8 v5, v3, 0x1

    const/high16 v9, 0x3f800000    # 1.0f

    const v6, -0xe001

    const/4 v7, 0x0

    if-eqz v5, :cond_11

    invoke-virtual/range {p6 .. p6}, LJ/p;->A()Z

    move-result v5

    if-eqz v5, :cond_f

    goto :goto_a

    :cond_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    and-int/lit8 v5, p8, 0x10

    if-eqz v5, :cond_10

    :goto_9
    and-int/2addr v1, v6

    :cond_10
    move/from16 v27, v1

    move-object/from16 v26, v4

    goto :goto_b

    :cond_11
    :goto_a
    and-int/lit8 v5, p8, 0x10

    if-eqz v5, :cond_10

    new-instance v4, LK2/a;

    invoke-direct {v4, v7, v9}, LK2/a;-><init>(FF)V

    goto :goto_9

    :goto_b
    invoke-virtual/range {p6 .. p6}, LJ/p;->r()V

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v2, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v10, v1

    check-cast v10, LW1/b;

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v2, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, LW1/a;

    sget-object v6, LV/n;->a:LV/n;

    invoke-static {v6, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/4 v4, 0x5

    int-to-float v4, v4

    const/4 v5, 0x1

    invoke-static {v1, v7, v4, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    sget-object v4, Lt/i;->c:Lt/c;

    sget-object v7, LV/b;->p:LV/g;

    const/4 v5, 0x0

    invoke-static {v4, v7, v2, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v15

    iget v5, v2, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v2, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v3, v2, LJ/p;->O:Z

    if-eqz v3, :cond_12

    invoke-virtual {v2, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_12
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_c
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v2, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, Lu0/j;->e:Lu0/h;

    invoke-static {v15, v2, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v11, v2, LJ/p;->O:Z

    if-nez v11, :cond_13

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_14

    :cond_13
    invoke-static {v5, v2, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, LV/b;->o:LV/h;

    sget-object v11, Lt/i;->a:Lt/g0;

    const/16 v12, 0x30

    invoke-static {v11, v1, v2, v12}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v11, v2, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v2, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    move-object/from16 v21, v6

    iget-boolean v6, v2, LJ/p;->O:Z

    if-eqz v6, :cond_15

    invoke-virtual {v2, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_15
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_d
    invoke-static {v3, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15, v2, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v2, LJ/p;->O:Z

    if-nez v1, :cond_16

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v1, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    :cond_16
    invoke-static {v11, v2, v11, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    invoke-static {v5, v2, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v11}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    const/4 v6, 0x0

    invoke-static {v4, v7, v2, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v6, v2, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v2, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v12, v2, LJ/p;->O:Z

    if-eqz v12, :cond_18

    invoke-virtual {v2, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_18
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_e
    invoke-static {v3, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15, v2, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v2, LJ/p;->O:Z

    if-nez v0, :cond_19

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v0, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    :cond_19
    invoke-static {v6, v2, v6, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    invoke-static {v5, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v0, v10, LW1/b;->j:LD0/J;

    sget-object v33, LI0/y;->j:LI0/y;

    const/16 v40, 0x0

    const/16 v41, 0x0

    const-wide/16 v29, 0x0

    const-wide/16 v31, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xfffffb

    move-object/from16 v28, v0

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    iget-wide v12, v8, LW1/a;->b:J

    and-int/lit8 v22, v27, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    const-wide/16 v4, 0x0

    const/4 v3, 0x1

    const/4 v6, 0x0

    move-object/from16 v0, v21

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object v15, v8

    move-object v8, v9

    const-wide/16 v23, 0x0

    move-object/from16 v43, v10

    move-wide/from16 v9, v23

    const/16 v17, 0x0

    move-object/from16 v11, v17

    move-wide/from16 v28, v12

    move-object/from16 v12, v17

    move-wide/from16 v13, v23

    const/16 v17, 0x0

    move-object/from16 v44, v15

    move/from16 v15, v17

    const/16 v16, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v45, v0

    move-object/from16 v0, p0

    move-wide/from16 v2, v28

    move-object/from16 v21, p6

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const-wide/high16 v0, 0x4027000000000000L    # 11.5

    invoke-static {v0, v1}, Lp3/l;->L(D)J

    move-result-wide v5

    invoke-static/range {v25 .. v25}, Lp3/l;->M(I)J

    move-result-wide v12

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v0, v43

    iget-object v2, v0, LW1/b;->k:LD0/J;

    const-wide/16 v3, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const v16, 0xfdfffd

    invoke-static/range {v2 .. v16}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v15, v27, 0x3

    and-int/lit8 v22, v15, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    move-object/from16 v13, v44

    iget-wide v2, v13, LW1/a;->c:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v46, v13

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v47, v15

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v48, v0

    move-object/from16 v0, p1

    move-object/from16 v21, p6

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p6

    const/4 v15, 0x1

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const/16 v1, 0xa

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v31

    const-wide v1, 0x3fd999999999999aL    # 0.4

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v36

    const/16 v40, 0x0

    const/16 v41, 0x0

    move-object/from16 v1, v48

    iget-object v1, v1, LW1/b;->e:LD0/J;

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v38, 0x0

    const v42, 0xffff7d

    move-object/from16 v28, v1

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v1, v27, 0x9

    and-int/lit8 v22, v1, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    move-object/from16 v2, v46

    iget-wide v2, v2, LW1/a;->h:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v0, p3

    move-object/from16 v21, p6

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v9, p6

    const/4 v10, 0x1

    invoke-virtual {v9, v10}, LJ/p;->q(Z)V

    const/4 v0, 0x2

    int-to-float v0, v0

    move-object/from16 v2, v45

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v2, v0, v9, v2, v1}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v2

    shr-int/lit8 v0, v27, 0x6

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    shr-int/lit8 v1, v27, 0xc

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    move/from16 v1, v47

    and-int/lit16 v1, v1, 0x1c00

    or-int v7, v0, v1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0x30

    move/from16 v0, p2

    move-object/from16 v1, p5

    move-object/from16 v3, v26

    move-object/from16 v6, p6

    invoke-static/range {v0 .. v8}, LV1/C0;->m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V

    invoke-virtual {v9, v10}, LJ/p;->q(Z)V

    move-object/from16 v5, v26

    :goto_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1b

    new-instance v10, LV1/Z3;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/Z3;-><init>(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1b
    return-void
.end method

.method public static final i(FZLD2/c;LJ/p;I)V
    .locals 44

    move/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v5, p3

    move/from16 v6, p4

    const-string v3, "onSelect"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v3, -0x7063581b

    invoke-virtual {v5, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v6, 0x6

    const/4 v4, 0x2

    if-nez v3, :cond_1

    invoke-virtual {v5, v0}, LJ/p;->d(F)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    or-int/2addr v3, v6

    goto :goto_1

    :cond_1
    move v3, v6

    :goto_1
    and-int/lit8 v7, v6, 0x30

    if-nez v7, :cond_3

    invoke-virtual {v5, v1}, LJ/p;->h(Z)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v3, v7

    :cond_3
    and-int/lit16 v7, v6, 0x180

    const/16 v15, 0x100

    if-nez v7, :cond_5

    invoke-virtual {v5, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    move v7, v15

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v3, v7

    :cond_5
    and-int/lit16 v7, v3, 0x93

    const/16 v8, 0x92

    if-ne v7, v8, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v3, v5

    goto/16 :goto_17

    :cond_7
    :goto_4
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v5, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v14, v7

    check-cast v14, LW1/a;

    sget-object v7, LW1/c;->d:LJ/Y0;

    invoke-virtual {v5, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v12, v7

    check-cast v12, LW1/b;

    sget-object v13, LV/n;->a:LV/n;

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v13, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    iget-boolean v9, v14, LW1/a;->a:Z

    if-eqz v9, :cond_8

    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3d75c28f    # 0.06f

    :goto_5
    invoke-static {v11, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    goto :goto_6

    :cond_8
    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3f0ccccd    # 0.55f

    goto :goto_5

    :goto_6
    sget-object v11, Lc0/p;->a:LI0/E;

    invoke-static {v8, v9, v10, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v8

    const/4 v10, 0x1

    int-to-float v9, v10

    move-object/from16 v16, v11

    iget-wide v10, v14, LW1/a;->f:J

    invoke-static {v8, v9, v10, v11, v7}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v7

    const/4 v8, 0x3

    int-to-float v8, v8

    invoke-static {v7, v8}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v7

    int-to-float v4, v4

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    sget-object v8, LV/b;->m:LV/h;

    const/4 v9, 0x6

    invoke-static {v4, v8, v5, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v8, v5, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v5, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v10, Lu0/k;->c:Lu0/j;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_9

    invoke-virtual {v5, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_7
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v5, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v5, LJ/p;->O:Z

    if-nez v9, :cond_a

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_b

    :cond_a
    invoke-static {v8, v5, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, -0x13649e4d

    invoke-virtual {v5, v4}, LJ/p;->V(I)V

    sget-object v4, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings$Companion;->getSPEEDS()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v28

    :goto_8
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    sub-float v8, v0, v4

    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    const v9, 0x3c23d70a    # 0.01f

    cmpg-float v8, v8, v9

    if-gez v8, :cond_c

    const/4 v8, 0x1

    goto :goto_9

    :cond_c
    const/4 v8, 0x0

    :goto_9
    sget-object v9, Lx/e;->a:Lx/d;

    invoke-static {v13, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v9

    if-eqz v8, :cond_d

    iget-wide v10, v14, LW1/a;->b:J

    :goto_a
    move-object/from16 v7, v16

    goto :goto_b

    :cond_d
    sget-wide v10, Lc0/u;->g:J

    goto :goto_a

    :goto_b
    invoke-static {v9, v10, v11, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v18

    const v9, -0x7aaa976c

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    and-int/lit16 v9, v3, 0x380

    if-ne v9, v15, :cond_e

    const/4 v9, 0x1

    goto :goto_c

    :cond_e
    const/4 v9, 0x0

    :goto_c
    invoke-virtual {v5, v4}, LJ/p;->d(F)Z

    move-result v10

    or-int/2addr v9, v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_f

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v10, v9, :cond_10

    :cond_f
    new-instance v10, LV1/X3;

    invoke-direct {v10, v2, v4}, LV1/X3;-><init>(LD2/c;F)V

    invoke-virtual {v5, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v22, v10

    check-cast v22, LD2/a;

    const/4 v9, 0x0

    invoke-virtual {v5, v9}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x7

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v9

    if-eqz v1, :cond_11

    const/16 v10, 0x8

    :goto_d
    int-to-float v10, v10

    goto :goto_e

    :cond_11
    const/16 v10, 0xb

    goto :goto_d

    :goto_e
    if-eqz v1, :cond_12

    const/4 v11, 0x5

    :goto_f
    int-to-float v11, v11

    goto :goto_10

    :cond_12
    const/4 v11, 0x7

    goto :goto_f

    :goto_10
    invoke-static {v9, v10, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    sget-object v10, LV/b;->d:LV/i;

    const/4 v11, 0x0

    invoke-static {v10, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v11, v5, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v5, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v19, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v23, v3

    sget-object v3, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v6, v5, LJ/p;->O:Z

    if-eqz v6, :cond_13

    invoke-virtual {v5, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_13
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_11
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v5, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v5, LJ/p;->O:Z

    if-nez v6, :cond_14

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_15

    :cond_14
    invoke-static {v11, v5, v11, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    float-to-int v3, v4

    int-to-float v6, v3

    cmpg-float v6, v4, v6

    const-string v9, "\u00d7"

    if-nez v6, :cond_16

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_12

    :cond_16
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_12
    iget-object v4, v12, LW1/b;->e:LD0/J;

    if-eqz v1, :cond_17

    const-wide/high16 v9, 0x4023000000000000L    # 9.5

    :goto_13
    invoke-static {v9, v10}, Lp3/l;->L(D)J

    move-result-wide v9

    move-wide/from16 v32, v9

    const/4 v6, 0x0

    goto :goto_14

    :cond_17
    const-wide/high16 v9, 0x4025000000000000L    # 10.5

    goto :goto_13

    :goto_14
    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v37

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v39, 0x0

    const v43, 0xffff7d

    move-object/from16 v29, v4

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    if-eqz v8, :cond_19

    iget-boolean v4, v14, LW1/a;->a:Z

    if-eqz v4, :cond_18

    const-wide v8, 0xff141416L

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    :goto_15
    move-wide/from16 v29, v8

    goto :goto_16

    :cond_18
    sget-wide v8, Lc0/u;->d:J

    goto :goto_15

    :cond_19
    iget-wide v8, v14, LW1/a;->c:J

    goto :goto_15

    :goto_16
    const/16 v22, 0x0

    const/16 v25, 0x0

    const/4 v4, 0x0

    const-wide/16 v8, 0x0

    move-object v6, v7

    move-wide v7, v8

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v15, 0x1

    const/4 v11, 0x0

    move-object/from16 v31, v6

    const-wide/16 v16, 0x0

    move-object/from16 v32, v12

    move-object/from16 v33, v13

    move-wide/from16 v12, v16

    const/4 v6, 0x0

    move-object/from16 v34, v14

    move-object v14, v6

    const/16 v35, 0x100

    move-object v15, v6

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const v27, 0xfffa

    move/from16 v36, v23

    move-wide/from16 v5, v29

    move-object/from16 v23, v24

    move-object/from16 v24, p3

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, p3

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    move/from16 v6, p4

    move-object v5, v3

    move-object/from16 v16, v31

    move-object/from16 v12, v32

    move-object/from16 v13, v33

    move-object/from16 v14, v34

    move/from16 v15, v35

    move/from16 v3, v36

    goto/16 :goto_8

    :cond_1a
    move-object v3, v5

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v3, v5}, LJ/p;->q(Z)V

    invoke-virtual {v3, v4}, LJ/p;->q(Z)V

    :goto_17
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v3

    if-eqz v3, :cond_1b

    new-instance v4, LV1/Y3;

    move/from16 v5, p4

    invoke-direct {v4, v0, v1, v2, v5}, LV1/Y3;-><init>(FZLD2/c;I)V

    iput-object v4, v3, LJ/s0;->d:LD2/e;

    :cond_1b
    return-void
.end method

.method public static final j(Ljava/lang/String;LV/q;LJ/p;I)V
    .locals 11

    const v0, -0x58e557ac

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v2, p3, 0x30

    if-nez v2, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit8 v2, v0, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_8

    :cond_5
    :goto_3
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {p2, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, -0xa97d05d

    if-eq v3, v4, :cond_a

    const v4, 0x6ea27b3a

    if-eq v3, v4, :cond_8

    const v4, 0x71e9c6be

    if-eq v3, v4, :cond_6

    goto/16 :goto_4

    :cond_6
    const-string v3, "scatter"

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto/16 :goto_4

    :cond_7
    const-wide v3, 0xffe0653bL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xfff2c14eL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff2f6f8fL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto/16 :goto_5

    :cond_8
    const-string v3, "paper-crush"

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_4

    :cond_9
    const-wide v3, 0xfff3eee3L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffd6c9b4L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff9a8c76L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_5

    :cond_a
    const-string v3, "disappear"

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    :goto_4
    const-wide v3, 0xff47a9a2L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xff5e93d8L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffe0a14aL

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_5

    :cond_b
    const-wide v3, 0xff8fa8c8L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffc7a6c9L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    const-wide v3, 0xffe8d9c0L

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v7, Lc0/u;

    invoke-direct {v7, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v6, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :goto_5
    const/16 v4, 0xd

    int-to-float v4, v4

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {p1, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    const/4 v6, 0x0

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc0/u;

    iget-wide v7, v7, Lc0/u;->a:J

    const/high16 v9, 0x3e800000    # 0.25f

    invoke-static {v9, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v7

    sget-object v9, Lc0/p;->a:LI0/E;

    invoke-static {v5, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v7, 0x1

    int-to-float v8, v7

    iget-wide v9, v2, LW1/a;->f:J

    invoke-static {v4}, Lx/e;->a(F)Lx/d;

    move-result-object v2

    invoke-static {v5, v8, v9, v10, v2}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    const/4 v4, 0x7

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v2

    sget-object v4, LV/b;->d:LV/i;

    invoke-static {v4, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v5, p2, LJ/p;->P:I

    invoke-virtual {p2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {p2, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {p2}, LJ/p;->Z()V

    iget-boolean v10, p2, LJ/p;->O:Z

    if-eqz v10, :cond_c

    invoke-virtual {p2, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_c
    invoke-virtual {p2}, LJ/p;->i0()V

    :goto_6
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, p2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, p2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, p2, LJ/p;->O:Z

    if-nez v8, :cond_d

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_e

    :cond_d
    invoke-static {v5, p2, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_e
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, p2, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, -0x7ed11e1a

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    and-int/lit8 v0, v0, 0xe

    if-ne v0, v1, :cond_f

    move v0, v7

    goto :goto_7

    :cond_f
    move v0, v6

    :goto_7
    invoke-virtual {p2, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_10

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_11

    :cond_10
    new-instance v1, LR2/c;

    const/16 v0, 0x8

    invoke-direct {v1, p0, v3, v0}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v1, LD2/c;

    invoke-virtual {p2, v6}, LJ/p;->q(Z)V

    sget-object v0, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v2, 0x6

    invoke-static {v0, v1, p2, v2}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    :goto_8
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_12

    new-instance v0, LV1/T;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, LV1/T;-><init>(Ljava/lang/String;LV/q;II)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method
