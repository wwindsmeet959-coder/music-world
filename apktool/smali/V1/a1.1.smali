.class public final LV1/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:LV1/R0;


# direct methods
.method public constructor <init>(LV1/R0;LW1/b;LW1/a;LV1/S2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/a1;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/a1;->h:LV1/R0;

    iput-object p2, p0, LV1/a1;->e:LW1/b;

    iput-object p3, p0, LV1/a1;->f:LW1/a;

    iput-object p4, p0, LV1/a1;->g:LV1/S2;

    return-void
.end method

.method public constructor <init>(LW1/b;LW1/a;LV1/S2;LV1/R0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/a1;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/a1;->e:LW1/b;

    iput-object p2, p0, LV1/a1;->f:LW1/a;

    iput-object p3, p0, LV1/a1;->g:LV1/S2;

    iput-object p4, p0, LV1/a1;->h:LV1/R0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    move-object/from16 v0, p0

    iget v1, v0, LV1/a1;->d:I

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

    const/16 v14, 0x10

    if-ne v1, v14, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v2, v3, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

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

    const/16 v8, 0x8

    int-to-float v8, v8

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    const/16 v9, 0x36

    invoke-static {v8, v5, v15, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_5

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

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
    invoke-static {v3, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v2

    iget-object v11, v0, LV1/a1;->f:LW1/a;

    const/16 v3, 0xf

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    const/16 v8, 0x1b0

    iget-wide v5, v11, LW1/a;->h:J

    move-object v7, v15

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Your music starts here"

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v12, 0x1

    invoke-virtual {v15, v12}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v10, v2

    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v9, v0, LV1/a1;->e:LW1/b;

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x20

    :goto_3
    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v2

    move-wide/from16 v19, v2

    goto :goto_4

    :cond_8
    const/16 v2, 0x2a

    goto :goto_3

    :goto_4
    const/16 v29, 0x0

    const v30, 0xfffffd

    iget-object v2, v9, LW1/b;->g:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Search a song. Start a radio."

    const/4 v3, 0x0

    iget-wide v4, v11, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/16 v16, 0x0

    move-object/from16 v31, v9

    move-object/from16 v9, v16

    move/from16 v32, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v33, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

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

    move/from16 v15, v32

    invoke-static {v1, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p1

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v2, 0x0

    const/4 v3, 0x6

    const/4 v13, 0x0

    invoke-static {v13, v3, v14, v2}, LV1/C0;->p(IILJ/p;LV/q;)V

    const/16 v2, 0x10

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const v2, 0x2af6d9da

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/a1;->g:LV1/S2;

    invoke-virtual {v14, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_9

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_a

    :cond_9
    new-instance v4, LV1/c1;

    const/4 v3, 0x0

    invoke-direct {v4, v2, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v14, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    move-object v3, v4

    check-cast v3, LD2/a;

    invoke-virtual {v14, v13}, LJ/p;->q(Z)V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v5

    const v16, 0x6030006

    const/16 v17, 0x2d4

    const-string v2, "Find music"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v11, 0x0

    move-object v12, v14

    move/from16 v13, v16

    move-object/from16 p1, v1

    move-object v1, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, 0x2af6e8bf

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/a1;->h:LV1/R0;

    const-string v3, "loading"

    iget-object v2, v2, LV1/R0;->a:Ljava/lang/String;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    move-object/from16 v2, p1

    invoke-static {v2, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v1, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Loading fresh songs\u2026"

    const/4 v3, 0x0

    move-object/from16 v4, v33

    iget-wide v4, v4, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v31

    iget-object v3, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v3

    const/16 v24, 0x6

    move-object/from16 v23, v1

    const/4 v3, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_b
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_5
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

    if-ne v1, v3, :cond_d

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_6

    :cond_c
    invoke-virtual {v2}, LJ/p;->Q()V

    goto/16 :goto_8

    :cond_d
    :goto_6
    sget-object v1, LV/n;->a:LV/n;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    sget-object v4, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->f:Lt/d;

    const/16 v6, 0x36

    invoke-static {v5, v4, v2, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v2, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v8, v2, LJ/p;->O:Z

    if-eqz v8, :cond_e

    invoke-virtual {v2, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_e
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_7
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v2, LJ/p;->O:Z

    if-nez v6, :cond_f

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_10

    :cond_f
    invoke-static {v5, v2, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/a1;->h:LV1/R0;

    iget-object v1, v1, LV1/R0;->e:Ljava/lang/String;

    if-nez v1, :cond_11

    const-string v1, "Could not load fresh music right now."

    :cond_11
    iget-object v15, v0, LV1/a1;->e:LW1/b;

    iget-object v4, v0, LV1/a1;->f:LW1/a;

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object v6, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v6, v6, LW1/b;->j:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move-object v6, v2

    move-object v2, v1

    move-object/from16 v23, v6

    move-object v1, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x2af8d350

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/a1;->g:LV1/S2;

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_12

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_13

    :cond_12
    new-instance v4, LV1/f;

    const/16 v3, 0x1d

    invoke-direct {v4, v2, v3}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Try again"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_8
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
