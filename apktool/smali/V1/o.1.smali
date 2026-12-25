.class public final LV1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:LW1/b;

.field public final synthetic g:LW1/a;

.field public final synthetic h:LJ/c0;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ZLV1/S2;LW1/b;LW1/a;Lcom/ar/music/app/data/Settings;LV1/j4;LJ/c0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/o;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/o;->e:Z

    iput-object p2, p0, LV1/o;->i:Ljava/lang/Object;

    iput-object p3, p0, LV1/o;->f:LW1/b;

    iput-object p4, p0, LV1/o;->g:LW1/a;

    iput-object p5, p0, LV1/o;->j:Ljava/lang/Object;

    iput-object p6, p0, LV1/o;->k:Ljava/lang/Object;

    iput-object p7, p0, LV1/o;->h:LJ/c0;

    return-void
.end method

.method public constructor <init>(ZLW1/a;LD2/a;LW1/b;LJ/c0;Ljava/util/List;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/o;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/o;->e:Z

    iput-object p2, p0, LV1/o;->g:LW1/a;

    iput-object p3, p0, LV1/o;->i:Ljava/lang/Object;

    iput-object p4, p0, LV1/o;->f:LW1/b;

    iput-object p5, p0, LV1/o;->h:LJ/c0;

    iput-object p6, p0, LV1/o;->j:Ljava/lang/Object;

    iput-object p7, p0, LV1/o;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 79

    move-object/from16 v0, p0

    sget-object v3, LJ/l;->a:LJ/W;

    iget-object v4, v0, LV1/o;->i:Ljava/lang/Object;

    const/high16 v13, 0x3f800000    # 1.0f

    sget-object v14, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    sget-object v15, LV/n;->a:LV/n;

    const/16 v1, 0x10

    const/16 v2, 0x11

    const-string v5, "$this$GlassPanel"

    const/4 v6, 0x0

    iget v7, v0, LV1/o;->d:I

    packed-switch v7, :pswitch_data_0

    move-object/from16 v7, p1

    check-cast v7, Lt/r;

    move-object/from16 v8, p2

    check-cast v8, LJ/p;

    move-object/from16 v20, p3

    check-cast v20, Ljava/lang/Number;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Number;->intValue()I

    move-result v20

    invoke-static {v5, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v20, 0x11

    if-ne v2, v1, :cond_1

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v8}, LJ/p;->Q()V

    goto/16 :goto_1d

    :cond_1
    :goto_0
    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v5, LV/b;->p:LV/g;

    invoke-static {v2, v5, v8, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v7

    iget v6, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v8, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v14

    sget-object v20, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v8}, LJ/p;->Z()V

    iget-boolean v10, v8, LJ/p;->O:Z

    if-eqz v10, :cond_2

    invoke-virtual {v8, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_1
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v8, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v8, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v11, v8, LJ/p;->O:Z

    if-nez v11, :cond_3

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    :cond_3
    invoke-static {v6, v8, v6, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v8, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v11

    iget-boolean v12, v0, LV1/o;->e:Z

    if-eqz v12, :cond_5

    const/16 v14, 0x12

    int-to-float v13, v14

    goto :goto_2

    :cond_5
    const/16 v13, 0x1c

    int-to-float v13, v13

    :goto_2
    if-eqz v12, :cond_6

    move-object/from16 v45, v3

    const/16 v14, 0xc

    int-to-float v3, v14

    goto :goto_3

    :cond_6
    move-object/from16 v45, v3

    const/16 v3, 0x14

    int-to-float v3, v3

    :goto_3
    if-eqz v12, :cond_7

    move-object/from16 v46, v4

    const/16 v14, 0x10

    int-to-float v4, v14

    :goto_4
    const/16 v14, 0xc

    goto :goto_5

    :cond_7
    move-object/from16 v46, v4

    const/16 v4, 0x18

    int-to-float v14, v4

    move v4, v14

    goto :goto_4

    :goto_5
    int-to-float v14, v14

    invoke-static {v11, v13, v4, v3, v14}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v3

    sget-object v4, LV/b;->m:LV/h;

    sget-object v11, Lt/i;->a:Lt/g0;

    const/16 v13, 0x30

    invoke-static {v11, v4, v8, v13}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v11, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v8, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v8}, LJ/p;->Z()V

    move/from16 v19, v14

    iget-boolean v14, v8, LJ/p;->O:Z

    if-eqz v14, :cond_8

    invoke-virtual {v8, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_8
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_6
    invoke-static {v10, v8, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v8, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v8, LJ/p;->O:Z

    if-nez v4, :cond_9

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v4, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    :cond_9
    invoke-static {v11, v8, v11, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v6, v8, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    invoke-static {v2, v5, v8, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v8, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v8}, LJ/p;->Z()V

    iget-boolean v13, v8, LJ/p;->O:Z

    if-eqz v13, :cond_b

    invoke-virtual {v8, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_b
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_7
    invoke-static {v10, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v8, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v8, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v2, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    invoke-static {v3, v8, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v6, v8, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v24, 0x6

    const/16 v25, 0x6

    const-string v20, "Preferences"

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v23, v8

    invoke-static/range {v20 .. v25}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v8, v3}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v3, v0, LV1/o;->f:LW1/b;

    iget-object v4, v3, LW1/b;->g:LD0/J;

    if-eqz v12, :cond_e

    const/16 v11, 0x1e

    :goto_8
    invoke-static {v11}, Lp3/l;->M(I)J

    move-result-wide v13

    move-wide/from16 v23, v13

    goto :goto_9

    :cond_e
    const/16 v11, 0x26

    goto :goto_8

    :goto_9
    const/16 v33, 0x0

    const v34, 0xfffffd

    const-wide/16 v21, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    move-object/from16 v20, v4

    invoke-static/range {v20 .. v34}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v40

    iget-object v4, v0, LV1/o;->g:LW1/a;

    const/16 v43, 0x0

    const v44, 0xfffa

    const-string v20, "Settings"

    const/16 v21, 0x0

    iget-wide v13, v4, LW1/a;->b:J

    move-wide/from16 v22, v13

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v42, 0x6

    move-object/from16 v41, v8

    invoke-static/range {v20 .. v44}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v8, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v43, 0x0

    const v44, 0xfffa

    const-string v20, "Every control here drives the live glass engine, playback transport and motion system directly."

    const/16 v21, 0x0

    iget-wide v13, v4, LW1/a;->c:J

    move-wide/from16 v22, v13

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    iget-object v2, v3, LW1/b;->k:LD0/J;

    move-object/from16 v40, v2

    const/16 v42, 0x6

    move-object/from16 v41, v8

    invoke-static/range {v20 .. v44}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v20

    const/16 v2, 0x26

    int-to-float v2, v2

    const/16 v11, 0x12

    int-to-float v11, v11

    const v13, -0x731d0a8e

    invoke-virtual {v8, v13}, LJ/p;->V(I)V

    move-object/from16 v13, v46

    check-cast v13, LV1/S2;

    invoke-virtual {v8, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    move-object/from16 v17, v3

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v14, :cond_10

    move-object/from16 v14, v45

    if-ne v3, v14, :cond_f

    goto :goto_a

    :cond_f
    move-object/from16 v45, v14

    goto :goto_b

    :cond_10
    move-object/from16 v14, v45

    :goto_a
    new-instance v3, LV1/h3;

    move-object/from16 v45, v14

    const/16 v14, 0x1d

    invoke-direct {v3, v13, v14}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v8, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_b
    move-object/from16 v21, v3

    check-cast v21, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v8, v3}, LJ/p;->q(Z)V

    const v31, 0xd80c00

    const/16 v32, 0x334

    const/16 v22, 0x0

    const-string v23, "Close settings"

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    move/from16 v26, v2

    move/from16 v27, v11

    move-object/from16 v30, v8

    invoke-static/range {v20 .. v32}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    const/4 v11, 0x0

    invoke-static {v3, v2, v8, v11}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v15}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v8}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v3

    invoke-static {v2, v3}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    if-eqz v12, :cond_11

    move/from16 v11, v19

    :goto_c
    const/16 v3, 0x10

    goto :goto_d

    :cond_11
    const/16 v3, 0x18

    int-to-float v11, v3

    goto :goto_c

    :goto_d
    int-to-float v3, v3

    invoke-static {v2, v11, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    const/16 v3, 0xe

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    const/4 v14, 0x6

    invoke-static {v11, v5, v8, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v11, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v8, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v8}, LJ/p;->Z()V

    move/from16 v16, v3

    iget-boolean v3, v8, LJ/p;->O:Z

    if-eqz v3, :cond_12

    invoke-virtual {v8, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_12
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_e
    invoke-static {v10, v8, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v8, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v8, LJ/p;->O:Z

    if-nez v3, :cond_13

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    :cond_13
    invoke-static {v11, v8, v11, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    invoke-static {v6, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lm0/d;->S()Li0/f;

    move-result-object v20

    new-instance v2, LV1/b4;

    iget-object v3, v0, LV1/o;->j:Ljava/lang/Object;

    check-cast v3, Lcom/ar/music/app/data/Settings;

    const/4 v5, 0x2

    invoke-direct {v2, v3, v13, v5}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v5, 0x70fdb099

    invoke-static {v5, v2, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Appearance"

    const-string v22, "Light is the native white studio; dark is smoked graphite."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v20

    new-instance v2, LV1/b4;

    const/4 v5, 0x6

    invoke-direct {v2, v3, v13, v5}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v5, -0x7afd21b0

    invoke-static {v5, v2, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Launch Experience"

    const-string v22, "AMOLED-black cinematic launch on every fresh start \u2014 never on rotation, resume or restoration. A Skip control is always shown."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v20

    new-instance v2, LV1/b4;

    const/4 v5, 0x7

    invoke-direct {v2, v3, v13, v5}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v5, -0x5895d2ef

    invoke-static {v5, v2, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Liquid Glass"

    const-string v22, "Native glass optics \u2014 refraction, frost, edge reflection and thickness."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object v2, LG2/a;->i:Li0/f;

    if-eqz v2, :cond_15

    move-object/from16 p3, v1

    move-object v1, v2

    move-object/from16 p2, v6

    move-object/from16 p1, v7

    goto/16 :goto_f

    :cond_15
    new-instance v2, Li0/e;

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-string v21, "Rounded.Speed"

    const/high16 v22, 0x41c00000    # 24.0f

    const/high16 v23, 0x41c00000    # 24.0f

    const/high16 v24, 0x41c00000    # 24.0f

    const/high16 v25, 0x41c00000    # 24.0f

    const-wide/16 v26, 0x0

    const/16 v30, 0x60

    move-object/from16 v20, v2

    invoke-direct/range {v20 .. v30}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v5, Li0/G;->a:I

    new-instance v5, Lc0/S;

    move-object/from16 p2, v6

    move-object/from16 p1, v7

    sget-wide v6, Lc0/u;->b:J

    invoke-direct {v5, v6, v7}, Lc0/S;-><init>(J)V

    const v11, 0x419bae14    # 19.46f

    const/high16 v14, 0x41200000    # 10.0f

    invoke-static {v11, v14}, LB/j;->d(FF)LE2/z;

    move-result-object v11

    const/high16 v24, 0x3f800000    # 1.0f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const/16 v25, 0x0

    const v23, -0x4270a3d7    # -0.07f

    move-object/from16 v20, v11

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, 0x3fe7ae14    # 1.81f

    const v21, 0x40f1999a    # 7.55f

    const v22, 0x40f1999a    # 7.55f

    const/16 v25, 0x1

    const v23, 0x3f051eb8    # 0.52f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, 0x40975c29    # 4.73f

    const/high16 v21, 0x41000000    # 8.0f

    const/high16 v22, 0x41000000    # 8.0f

    const v23, -0x40cf5c29    # -0.69f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, 0x3f07ae14    # 0.53f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const v23, -0x409c28f6    # -0.89f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v14, 0x40b5c28f    # 5.68f

    invoke-virtual {v11, v14}, LE2/z;->i(F)V

    const v24, -0x40f5c28f    # -0.54f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    iget-object v14, v11, LE2/z;->d:Ljava/util/ArrayList;

    move-object/from16 p3, v1

    new-instance v1, Li0/i;

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/high16 v21, 0x41000000    # 8.0f

    const/high16 v22, 0x41000000    # 8.0f

    const/16 v25, 0x1

    const/high16 v26, 0x41500000    # 13.0f

    const v27, 0x40c1eb85    # 6.06f

    move-object/from16 v20, v1

    invoke-direct/range {v20 .. v27}, Li0/i;-><init>(FFFZZFF)V

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const v24, 0x3f0f5c29    # 0.56f

    const v21, 0x40f6147b    # 7.69f

    const v22, 0x40f6147b    # 7.69f

    const/16 v25, 0x1

    const v23, 0x40070a3d    # 2.11f

    move-object/from16 v20, v11

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, -0x4270a3d7    # -0.07f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const/16 v25, 0x0

    const/high16 v23, 0x3f800000    # 1.0f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, -0x401eb852    # -1.76f

    const v23, -0x41d1eb85    # -0.17f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    new-instance v1, Li0/i;

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/high16 v27, 0x41200000    # 10.0f

    const/high16 v28, 0x41200000    # 10.0f

    const/16 v31, 0x0

    const v32, 0x40566666    # 3.35f

    const/high16 v33, 0x41980000    # 19.0f

    move-object/from16 v26, v1

    invoke-direct/range {v26 .. v33}, Li0/i;-><init>(FFFZZFF)V

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/high16 v24, 0x3f800000    # 1.0f

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, 0x40000000    # 2.0f

    const/16 v25, 0x0

    const v23, 0x3fdc28f6    # 1.72f

    move-object/from16 v20, v11

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v1, 0x415d999a    # 13.85f

    invoke-virtual {v11, v1}, LE2/z;->j(F)V

    const/high16 v24, -0x40800000    # -1.0f

    const v23, 0x3fdeb852    # 1.74f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, -0x3ef1c28f    # -8.89f

    const/high16 v21, 0x41200000    # 10.0f

    const/high16 v22, 0x41200000    # 10.0f

    const v23, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    const v24, -0x421eb852    # -0.11f

    const/high16 v21, 0x3f800000    # 1.0f

    const/high16 v22, 0x3f800000    # 1.0f

    const/high16 v23, -0x40200000    # -1.75f

    invoke-virtual/range {v20 .. v25}, LE2/z;->d(FFFFZ)V

    invoke-virtual {v11}, LE2/z;->f()V

    invoke-static {v2, v14, v5}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v1, Lc0/S;

    invoke-direct {v1, v6, v7}, Lc0/S;-><init>(J)V

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0x20

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v6, Li0/n;

    const v7, 0x412970a4    # 10.59f

    const v11, 0x414970a4    # 12.59f

    invoke-direct {v6, v7, v11}, Li0/n;-><init>(FF)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v6, Li0/r;

    const v26, 0x40351eb8    # 2.83f

    const v27, 0x40351eb8    # 2.83f

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, 0x40000000    # 2.0f

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v20, v6

    invoke-direct/range {v20 .. v27}, Li0/r;-><init>(FFFZZFF)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v6, Li0/u;

    const v7, 0x40b51eb8    # 5.66f

    const v11, -0x3ef828f6    # -8.49f

    invoke-direct {v6, v7, v11}, Li0/u;-><init>(FF)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v6, Li0/j;->c:Li0/j;

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v2, v5, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v1

    sput-object v1, LG2/a;->i:Li0/f;

    :goto_f
    invoke-virtual {v3}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_0

    goto :goto_10

    :sswitch_0
    const-string v5, "high"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_16

    goto :goto_10

    :cond_16
    const-string v2, "HIGH PERFORMANCE"

    goto :goto_11

    :sswitch_1
    const-string v5, "low"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17

    goto :goto_10

    :sswitch_2
    const-string v5, "battery"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17

    goto :goto_10

    :cond_17
    const-string v2, "BATTERY SAVER"

    goto :goto_11

    :sswitch_3
    const-string v5, "balanced"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    :goto_10
    const-string v2, "AUTO \u00b7 ADAPTIVE"

    goto :goto_11

    :cond_18
    const-string v2, "BALANCED"

    :goto_11
    invoke-virtual {v3}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v5

    const-string v6, "auto"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_19

    const-string v5, " (auto-adapted)"

    goto :goto_12

    :cond_19
    const-string v5, ""

    :goto_12
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Current rendering profile: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v5, LV1/P3;

    iget-object v6, v0, LV1/o;->k:Ljava/lang/Object;

    move-object/from16 v25, v6

    check-cast v25, LV1/j4;

    iget-object v6, v0, LV1/o;->h:LJ/c0;

    move-object/from16 v20, v5

    move-object/from16 v21, v4

    move-object/from16 v22, v3

    move-object/from16 v23, v13

    move-object/from16 v24, v17

    move-object/from16 v26, v6

    invoke-direct/range {v20 .. v26}, LV1/P3;-><init>(LW1/a;Lcom/ar/music/app/data/Settings;LV1/S2;LW1/b;LV1/j4;LJ/c0;)V

    const v6, -0x362e842e

    invoke-static {v6, v5, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const-string v21, "Performance"

    const/16 v25, 0xc30

    move-object/from16 v20, v1

    move-object/from16 v22, v2

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, Lp3/d;->D()Li0/f;

    move-result-object v20

    new-instance v1, LV1/b4;

    const/16 v2, 0x8

    invoke-direct {v1, v3, v13, v2}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v2, -0x13c7356d

    invoke-static {v2, v1, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Lyrics"

    const-string v22, "Applies live to the lyric screen and the full player\'s lyric pane."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v20

    new-instance v1, LV1/c4;

    move-object/from16 v2, v17

    invoke-direct {v1, v13, v4, v2, v3}, LV1/c4;-><init>(LV1/S2;LW1/a;LW1/b;Lcom/ar/music/app/data/Settings;)V

    const v5, 0xea01954

    invoke-static {v5, v1, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Artwork transitions"

    const-string v22, "Choose how the cover art changes when the track changes in the full player."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, Lm0/d;->W()Li0/f;

    move-result-object v20

    new-instance v1, LV1/d4;

    move-object/from16 v23, v1

    move-object/from16 v24, v3

    move-object/from16 v25, v13

    move-object/from16 v26, v4

    move/from16 v27, v12

    move-object/from16 v28, v2

    invoke-direct/range {v23 .. v28}, LV1/d4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;LW1/a;ZLW1/b;)V

    const v5, 0x31076815

    invoke-static {v5, v1, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Playback"

    const-string v22, "Audio behaviour is wired to the Media3 transport and device audio effects."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object v1, Landroid/support/v4/media/session/b;->b:Li0/f;

    if-eqz v1, :cond_1a

    move-object/from16 v20, v1

    goto/16 :goto_13

    :cond_1a
    new-instance v1, Li0/e;

    const-wide/16 v26, 0x0

    const/16 v30, 0x60

    const-string v21, "Rounded.Equalizer"

    const/high16 v22, 0x41c00000    # 24.0f

    const/high16 v23, 0x41c00000    # 24.0f

    const/high16 v24, 0x41c00000    # 24.0f

    const/high16 v25, 0x41c00000    # 24.0f

    const/16 v28, 0x0

    const/16 v29, 0x0

    move-object/from16 v20, v1

    invoke-direct/range {v20 .. v30}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v5, Li0/G;->a:I

    new-instance v5, Lc0/S;

    sget-wide v6, Lc0/u;->b:J

    invoke-direct {v5, v6, v7}, Lc0/S;-><init>(J)V

    const/high16 v6, 0x41400000    # 12.0f

    const/high16 v7, 0x41a00000    # 20.0f

    invoke-static {v6, v7}, LB/j;->d(FF)LE2/z;

    move-result-object v11

    const/high16 v25, 0x40000000    # 2.0f

    const/high16 v26, -0x40000000    # -2.0f

    const v21, 0x3f8ccccd    # 1.1f

    const/16 v22, 0x0

    const/high16 v23, 0x40000000    # 2.0f

    const v24, -0x4099999a    # -0.9f

    move-object/from16 v20, v11

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const/high16 v14, 0x41600000    # 14.0f

    const/high16 v7, 0x40c00000    # 6.0f

    invoke-virtual {v11, v14, v7}, LE2/z;->k(FF)V

    const/high16 v25, -0x40000000    # -2.0f

    const/16 v21, 0x0

    const v22, -0x40733333    # -1.1f

    const v23, -0x4099999a    # -0.9f

    const/high16 v24, -0x40000000    # -2.0f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const/high16 v14, -0x40000000    # -2.0f

    const v7, 0x3f666666    # 0.9f

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {v11, v14, v7, v14, v0}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v6}, LE2/z;->r(F)V

    const/high16 v25, 0x40000000    # 2.0f

    const/high16 v26, 0x40000000    # 2.0f

    const v22, 0x3f8ccccd    # 1.1f

    const v23, 0x3f666666    # 0.9f

    const/high16 v24, 0x40000000    # 2.0f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v0, 0x40c00000    # 6.0f

    const/high16 v6, 0x41a00000    # 20.0f

    invoke-virtual {v11, v0, v6}, LE2/z;->m(FF)V

    const/high16 v26, -0x40000000    # -2.0f

    const v21, 0x3f8ccccd    # 1.1f

    const/16 v22, 0x0

    const/high16 v23, 0x40000000    # 2.0f

    const v24, -0x4099999a    # -0.9f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const/high16 v0, -0x3f800000    # -4.0f

    invoke-virtual {v11, v0}, LE2/z;->r(F)V

    const/high16 v25, -0x40000000    # -2.0f

    const/16 v21, 0x0

    const v22, -0x40733333    # -1.1f

    const v23, -0x4099999a    # -0.9f

    const/high16 v24, -0x40000000    # -2.0f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {v11, v14, v7, v14, v0}, LE2/z;->o(FFFF)V

    const/high16 v0, 0x40800000    # 4.0f

    invoke-virtual {v11, v0}, LE2/z;->r(F)V

    const/high16 v25, 0x40000000    # 2.0f

    const/high16 v26, 0x40000000    # 2.0f

    const v22, 0x3f8ccccd    # 1.1f

    const v23, 0x3f666666    # 0.9f

    const/high16 v24, 0x40000000    # 2.0f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v0, 0x41800000    # 16.0f

    const/high16 v6, 0x41300000    # 11.0f

    invoke-virtual {v11, v0, v6}, LE2/z;->m(FF)V

    const/high16 v0, 0x40e00000    # 7.0f

    invoke-virtual {v11, v0}, LE2/z;->r(F)V

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const v0, -0x4099999a    # -0.9f

    const/high16 v6, 0x40000000    # 2.0f

    invoke-virtual {v11, v6, v0, v6, v14}, LE2/z;->o(FFFF)V

    const/high16 v0, -0x3f200000    # -7.0f

    invoke-virtual {v11, v0}, LE2/z;->r(F)V

    const/high16 v25, -0x40000000    # -2.0f

    const/high16 v26, -0x40000000    # -2.0f

    const v22, -0x40733333    # -1.1f

    const v23, -0x4099999a    # -0.9f

    const/high16 v24, -0x40000000    # -2.0f

    invoke-virtual/range {v20 .. v26}, LE2/z;->h(FFFFFF)V

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {v11, v14, v7, v14, v0}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v0, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v1, v0, v5}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v1}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Landroid/support/v4/media/session/b;->b:Li0/f;

    move-object/from16 v20, v0

    :goto_13
    new-instance v0, LV1/f4;

    invoke-direct {v0, v13, v4, v2, v3}, LV1/f4;-><init>(LV1/S2;LW1/a;LW1/b;Lcom/ar/music/app/data/Settings;)V

    const v1, 0x536eb6d6

    invoke-static {v1, v0, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "Equalizer"

    const-string v22, "Five-band equalizer applied to the live ExoPlayer audio session, up to \u00b112 dB."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-static {}, Lp3/d;->C()Li0/f;

    move-result-object v20

    new-instance v0, LV1/w1;

    const/4 v1, 0x5

    invoke-direct {v0, v13, v1}, LV1/w1;-><init>(LV1/S2;I)V

    const v1, 0x75d60597

    invoke-static {v1, v0, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v23

    const/16 v25, 0xdb0

    const-string v21, "About & Help"

    const-string v22, "Creator story, app version, and a searchable guide to every feature."

    move-object/from16 v24, v8

    invoke-static/range {v20 .. v25}, LV1/g4;->g(Li0/f;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    const/4 v0, 0x6

    int-to-float v0, v0

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v8, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    const/4 v3, 0x0

    invoke-static {v1, v0, v8, v3}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    if-eqz v12, :cond_1b

    move/from16 v3, v16

    :goto_14
    move/from16 v0, v19

    goto :goto_15

    :cond_1b
    const/16 v0, 0x18

    int-to-float v3, v0

    goto :goto_14

    :goto_15
    invoke-static {v1, v3, v0}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->n:LV/h;

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/16 v5, 0x36

    invoke-static {v3, v1, v8, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v3, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v8, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual {v8}, LJ/p;->Z()V

    iget-boolean v6, v8, LJ/p;->O:Z

    if-eqz v6, :cond_1c

    invoke-virtual {v8, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_16

    :cond_1c
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_16
    invoke-static {v10, v8, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, p1

    invoke-static {v1, v8, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v8, LJ/p;->O:Z

    if-nez v1, :cond_1d

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    :cond_1d
    move-object/from16 v1, p3

    goto :goto_18

    :cond_1e
    :goto_17
    move-object/from16 v1, p2

    goto :goto_19

    :goto_18
    invoke-static {v3, v8, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_17

    :goto_19
    invoke-static {v1, v8, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v12, :cond_1f

    const v0, 0x10ba029e

    invoke-virtual {v8, v0}, LJ/p;->V(I)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v21

    const/16 v43, 0x0

    const v44, 0xfff8

    const-string v20, "Changes apply instantly and are saved on this device."

    iget-wide v0, v4, LW1/a;->d:J

    move-wide/from16 v22, v0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    iget-object v0, v2, LW1/b;->k:LD0/J;

    move-object/from16 v40, v0

    const/16 v42, 0x6

    move-object/from16 v41, v8

    invoke-static/range {v20 .. v44}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    goto :goto_1a

    :cond_1f
    const/4 v0, 0x0

    const v1, 0x10bcb3e2

    invoke-virtual {v8, v1}, LJ/p;->V(I)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    invoke-static {v8, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    :goto_1a
    const v0, -0x7312a0f2

    invoke-virtual {v8, v0}, LJ/p;->V(I)V

    invoke-virtual {v8, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_21

    move-object/from16 v0, v45

    if-ne v1, v0, :cond_20

    goto :goto_1b

    :cond_20
    const/4 v2, 0x0

    goto :goto_1c

    :cond_21
    move-object/from16 v0, v45

    :goto_1b
    new-instance v1, LV1/a4;

    const/4 v2, 0x0

    invoke-direct {v1, v13, v2}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v8, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_1c
    move-object/from16 v21, v1

    check-cast v21, LD2/a;

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    const v31, 0x30000006

    const/16 v32, 0x1fc

    const-string v20, "Reset all"

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x1

    move-object/from16 v30, v8

    invoke-static/range {v20 .. v32}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v1, -0x7312968e

    invoke-virtual {v8, v1}, LJ/p;->V(I)V

    invoke-virtual {v8, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_22

    if-ne v2, v0, :cond_23

    :cond_22
    new-instance v2, LV1/a4;

    const/4 v0, 0x1

    invoke-direct {v2, v13, v0}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v8, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_23
    move-object/from16 v21, v2

    check-cast v21, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    const v31, 0x30030006

    const/16 v32, 0x1dc

    const-string v20, "Done"

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x1

    move-object/from16 v30, v8

    invoke-static/range {v20 .. v32}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    invoke-virtual {v8, v0}, LJ/p;->q(Z)V

    :goto_1d
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    move-object v0, v3

    move-object/from16 v46, v4

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v3, p2

    check-cast v3, LJ/p;

    move-object/from16 v4, p3

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-static {v5, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v4, 0x11

    const/16 v4, 0x10

    if-ne v1, v4, :cond_25

    invoke-virtual {v3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_24

    goto :goto_1e

    :cond_24
    invoke-virtual {v3}, LJ/p;->Q()V

    move-object/from16 v4, p0

    goto/16 :goto_3f

    :cond_25
    :goto_1e
    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v5, 0x0

    invoke-static {v1, v4, v3, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v5, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v3, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_26

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1f

    :cond_26
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_1f
    sget-object v14, Lu0/j;->f:Lu0/h;

    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->e:Lu0/h;

    invoke-static {v12, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_27

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_28

    :cond_27
    invoke-static {v5, v3, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_28
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v15, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    move-object/from16 v10, p0

    iget-boolean v9, v10, LV1/o;->e:Z

    if-eqz v9, :cond_29

    const/16 v6, 0x12

    :goto_20
    int-to-float v8, v6

    goto :goto_21

    :cond_29
    const/16 v6, 0x1c

    goto :goto_20

    :goto_21
    if-eqz v9, :cond_2a

    const/16 v6, 0xc

    int-to-float v2, v6

    goto :goto_22

    :cond_2a
    const/16 v2, 0x14

    int-to-float v2, v2

    :goto_22
    if-eqz v9, :cond_2b

    move/from16 v20, v9

    const/16 v6, 0x10

    :goto_23
    int-to-float v9, v6

    goto :goto_24

    :cond_2b
    move/from16 v20, v9

    const/16 v6, 0x18

    goto :goto_23

    :goto_24
    const/16 v6, 0xa

    int-to-float v6, v6

    invoke-static {v7, v8, v9, v2, v6}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v2

    sget-object v6, LV/b;->m:LV/h;

    sget-object v9, Lt/i;->a:Lt/g0;

    const/16 v7, 0x30

    invoke-static {v9, v6, v3, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v3, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v3}, LJ/p;->Z()V

    move-object/from16 p1, v9

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_2c

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_25

    :cond_2c
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_25
    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_2d

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2e

    :cond_2d
    invoke-static {v7, v3, v7, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2e
    invoke-static {v5, v3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v6

    const/4 v2, 0x0

    invoke-static {v1, v4, v3, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v3, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v8, v3, LJ/p;->O:Z

    if-eqz v8, :cond_2f

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_26

    :cond_2f
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_26
    invoke-static {v14, v3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v3, LJ/p;->O:Z

    if-nez v1, :cond_30

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_31

    :cond_30
    invoke-static {v2, v3, v2, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_31
    invoke-static {v5, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x6

    const/4 v2, 0x6

    const-string v6, "Help & Guide"

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v72, p1

    move-object v9, v3

    move v10, v1

    move-object v1, v11

    move v11, v2

    invoke-static/range {v6 .. v11}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v3, v6}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v11, p0

    iget-object v9, v11, LV1/o;->f:LW1/b;

    iget-object v6, v9, LW1/b;->g:LD0/J;

    if-eqz v20, :cond_32

    const/16 v7, 0x1c

    :goto_27
    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v7

    move-wide/from16 v50, v7

    goto :goto_28

    :cond_32
    const/16 v7, 0x24

    goto :goto_27

    :goto_28
    const/16 v60, 0x0

    const v61, 0xfffffd

    const-wide/16 v48, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const-wide/16 v55, 0x0

    const-wide/16 v57, 0x0

    const/16 v59, 0x0

    move-object/from16 v47, v6

    invoke-static/range {v47 .. v61}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v67

    iget-object v10, v11, LV1/o;->g:LW1/a;

    const/16 v70, 0x0

    const v71, 0xfffa

    const-string v47, "How AR MUSIC works"

    const/16 v48, 0x0

    iget-wide v6, v10, LW1/a;->b:J

    move-wide/from16 v49, v6

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v69, 0x6

    move-object/from16 v68, v3

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v3, v6}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v70, 0x0

    const v71, 0xfffa

    const-string v47, "An accurate guide to the features in this build. Search it below."

    const/16 v48, 0x0

    iget-wide v6, v10, LW1/a;->c:J

    move-wide/from16 v49, v6

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    iget-object v6, v9, LW1/b;->k:LD0/J;

    move-object/from16 v67, v6

    const/16 v69, 0x6

    move-object/from16 v68, v3

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v23

    const/16 v6, 0x26

    int-to-float v6, v6

    const/16 v7, 0x12

    int-to-float v8, v7

    const v34, 0xd80c00

    const/16 v35, 0x334

    move-object/from16 v24, v46

    check-cast v24, LD2/a;

    const/16 v25, 0x0

    const-string v26, "Close Help and Guide"

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    move/from16 v29, v6

    move/from16 v30, v8

    move-object/from16 v33, v3

    invoke-static/range {v23 .. v35}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, LJ/p;->q(Z)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v15, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    if-eqz v20, :cond_33

    move/from16 v17, v8

    const/16 v6, 0xe

    :goto_29
    int-to-float v8, v6

    goto :goto_2a

    :cond_33
    move/from16 v17, v8

    const/16 v6, 0x18

    goto :goto_29

    :goto_2a
    invoke-static {v7, v8, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v6

    const/16 v7, 0x10

    int-to-float v7, v7

    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v6, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    iget-boolean v8, v10, LW1/a;->a:Z

    if-eqz v8, :cond_34

    move-object/from16 v18, v9

    sget-wide v8, Lc0/u;->d:J

    const v11, 0x3d75c28f    # 0.06f

    :goto_2b
    invoke-static {v11, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    goto :goto_2c

    :cond_34
    move-object/from16 v18, v9

    sget-wide v8, Lc0/u;->d:J

    const v11, 0x3f19999a    # 0.6f

    goto :goto_2b

    :goto_2c
    sget-object v11, Lc0/p;->a:LI0/E;

    invoke-static {v6, v8, v9, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v6

    const/4 v8, 0x1

    int-to-float v9, v8

    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    move-object/from16 p1, v4

    move-object/from16 p2, v5

    iget-wide v4, v10, LW1/a;->f:J

    invoke-static {v6, v9, v4, v5, v7}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v4

    const/16 v5, 0xc

    int-to-float v5, v5

    const/16 v6, 0x9

    int-to-float v6, v6

    invoke-static {v4, v5, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->n:LV/h;

    move-object/from16 v7, v72

    const/16 v8, 0x30

    invoke-static {v7, v6, v3, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v3, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_35

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_2d

    :cond_35
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_2d
    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_37

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_36

    goto :goto_2f

    :cond_36
    :goto_2e
    move-object/from16 v11, p2

    goto :goto_30

    :cond_37
    :goto_2f
    invoke-static {v7, v3, v7, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_2e

    :goto_30
    invoke-static {v11, v3, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v6

    const/16 v4, 0x11

    int-to-float v4, v4

    invoke-static {v15, v4}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    const/4 v7, 0x0

    move/from16 v19, v5

    iget-wide v4, v10, LW1/a;->d:J

    move/from16 v9, v17

    move/from16 v75, v9

    move-object/from16 v74, v10

    move-object/from16 v73, v18

    move-wide v9, v4

    move-object/from16 v4, p0

    move-object v5, v11

    move-object v11, v3

    move/from16 v17, v2

    move-object v2, v12

    const/16 v12, 0x1b0

    invoke-static/range {v6 .. v12}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v15, v6}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v3, v6}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v7

    sget-object v6, LV/b;->d:LV/i;

    const/4 v8, 0x0

    invoke-static {v6, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v8, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v3, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v10, v3, LJ/p;->O:Z

    if-eqz v10, :cond_38

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_31

    :cond_38
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_31
    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v3, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_39

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3a

    :cond_39
    invoke-static {v8, v3, v8, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3a
    invoke-static {v5, v3, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v6, 0x71eb0dc3

    invoke-virtual {v3, v6}, LJ/p;->V(I)V

    iget-object v12, v4, LV1/o;->h:LJ/c0;

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_3b

    const/16 v70, 0xc00

    const v71, 0xdffa

    const-string v47, "Search the guide \u2014 e.g. lyrics, downloads, privacy"

    const/16 v48, 0x0

    move-object/from16 v11, v74

    iget-wide v6, v11, LW1/a;->d:J

    move-wide/from16 v49, v6

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x1

    const/16 v65, 0x0

    const/16 v66, 0x0

    move-object/from16 v9, v73

    iget-object v6, v9, LW1/b;->k:LD0/J;

    move-object/from16 v67, v6

    const/16 v69, 0x6

    move-object/from16 v68, v3

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_32
    const/4 v6, 0x0

    goto :goto_33

    :cond_3b
    move-object/from16 v9, v73

    move-object/from16 v11, v74

    goto :goto_32

    :goto_33
    invoke-virtual {v3, v6}, LJ/p;->q(Z)V

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v23, v6

    check-cast v23, Ljava/lang/String;

    new-instance v6, LD0/J;

    const/16 v7, 0xe

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v27

    const-wide/16 v35, 0x0

    const v37, 0xfffffc

    iget-wide v7, v11, LW1/a;->b:J

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    const/16 v34, 0x0

    move-object/from16 v24, v6

    move-wide/from16 v25, v7

    invoke-direct/range {v24 .. v37}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    new-instance v7, Lc0/S;

    move-object/from16 v73, v9

    iget-wide v8, v11, LW1/a;->h:J

    invoke-direct {v7, v8, v9}, Lc0/S;-><init>(J)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v15, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    const-string v8, "guide-search"

    invoke-static {v9, v8}, Landroidx/compose/ui/platform/a;->a(LV/q;Ljava/lang/String;)LV/q;

    move-result-object v25

    const v8, 0x71eb3403

    invoke-virtual {v3, v8}, LJ/p;->V(I)V

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v0, :cond_3c

    new-instance v8, LV1/l;

    const/4 v9, 0x0

    invoke-direct {v8, v12, v9}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v3, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_34

    :cond_3c
    const/4 v9, 0x0

    :goto_34
    move-object/from16 v24, v8

    check-cast v24, LD2/c;

    invoke-virtual {v3, v9}, LJ/p;->q(Z)V

    const/16 v41, 0x0

    const v42, 0xbed8

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x1

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const v40, 0x60001b0

    move-object/from16 v28, v6

    move-object/from16 v37, v7

    move-object/from16 v39, v3

    invoke-static/range {v23 .. v42}, Ly/k;->a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, LJ/p;->q(Z)V

    const v6, 0x18f38e38

    invoke-virtual {v3, v6}, LJ/p;->V(I)V

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_41

    const/4 v6, 0x6

    int-to-float v7, v6

    invoke-static {v15, v7}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v3, v6}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v6, 0x18

    int-to-float v7, v6

    invoke-static {v15, v7}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v6, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v21

    const v6, 0x18f3a39b

    invoke-virtual {v3, v6}, LJ/p;->V(I)V

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v0, :cond_3d

    new-instance v6, LV1/m;

    const/4 v0, 0x0

    invoke-direct {v6, v12, v0}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v3, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_35

    :cond_3d
    const/4 v0, 0x0

    :goto_35
    move-object/from16 v25, v6

    check-cast v25, LD2/a;

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    const/16 v22, 0x0

    const/16 v26, 0x7

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    sget-object v6, LV/b;->h:LV/i;

    const/4 v7, 0x0

    invoke-static {v6, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v7, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v3, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_3e

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_36

    :cond_3e
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_36
    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_3f

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_40

    :cond_3f
    invoke-static {v7, v3, v7, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_40
    invoke-static {v5, v3, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v6

    const/16 v0, 0xf

    int-to-float v0, v0

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    const-string v7, "Clear search"

    const/16 v0, 0x1b0

    iget-wide v9, v11, LW1/a;->d:J

    move-object/from16 v76, v73

    move-object/from16 v77, v11

    move-object v11, v3

    move-object/from16 v78, v12

    move v12, v0

    invoke-static/range {v6 .. v12}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    :goto_37
    const/4 v6, 0x0

    goto :goto_38

    :cond_41
    move-object/from16 v77, v11

    move-object/from16 v78, v12

    move-object/from16 v76, v73

    const/4 v0, 0x1

    goto :goto_37

    :goto_38
    invoke-virtual {v3, v6}, LJ/p;->q(Z)V

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    const/4 v7, 0x6

    int-to-float v8, v7

    invoke-static {v15, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v7

    invoke-static {v3, v7}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v7, 0x0

    invoke-static {v6, v0, v3, v7}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v15}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v0

    invoke-static {v3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v6

    invoke-static {v0, v6}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v0

    if-eqz v20, :cond_42

    move/from16 v7, v19

    :goto_39
    const/16 v6, 0xe

    goto :goto_3a

    :cond_42
    const/16 v6, 0x18

    int-to-float v7, v6

    goto :goto_39

    :goto_3a
    int-to-float v6, v6

    invoke-static {v0, v7, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    invoke-static/range {v19 .. v19}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    move-object/from16 v7, p1

    const/4 v8, 0x6

    invoke-static {v6, v7, v3, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v3, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_43

    invoke-virtual {v3, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_3b

    :cond_43
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_3b
    invoke-static {v14, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v3, LJ/p;->O:Z

    if-nez v2, :cond_44

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_45

    :cond_44
    invoke-static {v7, v3, v7, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_45
    invoke-static {v5, v3, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v0, v4, LV1/o;->j:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_46

    const v0, 0x58c7632

    invoke-virtual {v3, v0}, LJ/p;->V(I)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v23

    const/16 v0, 0x18

    int-to-float v0, v0

    new-instance v1, Lt/Z;

    move/from16 v2, v75

    invoke-direct {v1, v2, v2, v2, v2}, Lt/Z;-><init>(FFFF)V

    new-instance v2, LV1/n;

    move-object/from16 v5, v76

    move-object/from16 v6, v77

    move-object/from16 v7, v78

    const/4 v8, 0x0

    invoke-direct {v2, v5, v6, v7, v8}, LV1/n;-><init>(LW1/b;LW1/a;LJ/c0;I)V

    const v5, 0x1a63d84b

    invoke-static {v5, v2, v3}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v28

    const/16 v27, 0x0

    const v30, 0x30db6

    const/16 v31, 0x10

    move/from16 v24, v0

    move-object/from16 v25, v1

    move/from16 v26, v17

    move-object/from16 v29, v3

    invoke-static/range {v23 .. v31}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v0, 0x0

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    :goto_3c
    const/4 v0, 0x1

    goto/16 :goto_3e

    :cond_46
    move-object/from16 v5, v76

    move-object/from16 v6, v77

    const v1, 0x595b610

    invoke-virtual {v3, v1}, LJ/p;->V(I)V

    const v1, 0x18f452ab

    invoke-virtual {v3, v1}, LJ/p;->V(I)V

    iget-object v1, v4, LV1/o;->k:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_47

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    sget-object v7, LV1/q;->a:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " of "

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " sections match"

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v47

    const-wide/high16 v7, 0x4023000000000000L    # 9.5

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v22

    const-wide v7, 0x3fe3333333333333L    # 0.6

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v27

    const/16 v32, 0x0

    const v33, 0xffff7d

    iget-object v2, v5, LW1/b;->e:LD0/J;

    const-wide/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    move-object/from16 v19, v2

    invoke-static/range {v19 .. v33}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v67

    const/16 v70, 0x0

    const v71, 0xfffa

    const/16 v48, 0x0

    iget-wide v5, v6, LW1/a;->d:J

    move-wide/from16 v49, v5

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v69, 0x0

    move-object/from16 v68, v3

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_47
    const/4 v2, 0x0

    invoke-virtual {v3, v2}, LJ/p;->q(Z)V

    const v5, 0x18f4720c

    invoke-virtual {v3, v5}, LJ/p;->V(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_48

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/Q0;

    invoke-static {v5, v1, v3, v2}, LV1/q;->g(LV1/Q0;Ljava/lang/String;LJ/p;I)V

    goto :goto_3d

    :cond_48
    invoke-virtual {v3, v2}, LJ/p;->q(Z)V

    move/from16 v0, v17

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v3, v2}, LJ/p;->q(Z)V

    goto/16 :goto_3c

    :goto_3e
    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    :goto_3f
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x72ba92f8 -> :sswitch_3
        -0x13be51f3 -> :sswitch_2
        0x1a354 -> :sswitch_1
        0x30dda2 -> :sswitch_0
    .end sparse-switch
.end method
