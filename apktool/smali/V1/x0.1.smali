.class public final LV1/x0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW1/b;LW1/a;Ld/i;Lcom/ar/music/app/data/UserProfile;LV1/S2;LJ/c0;LJ/c0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/x0;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/x0;->e:LW1/b;

    iput-object p2, p0, LV1/x0;->f:LW1/a;

    iput-object p3, p0, LV1/x0;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/x0;->h:Ljava/lang/Object;

    iput-object p5, p0, LV1/x0;->i:Ljava/lang/Object;

    iput-object p6, p0, LV1/x0;->j:Ljava/lang/Object;

    iput-object p7, p0, LV1/x0;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Li0/f;LW1/a;LW1/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/x0;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/x0;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/x0;->f:LW1/a;

    iput-object p3, p0, LV1/x0;->e:LW1/b;

    iput-object p4, p0, LV1/x0;->h:Ljava/lang/Object;

    iput-object p5, p0, LV1/x0;->i:Ljava/lang/Object;

    iput-object p6, p0, LV1/x0;->j:Ljava/lang/Object;

    iput-object p7, p0, LV1/x0;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v0, p0

    iget v1, v0, LV1/x0;->d:I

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

    goto/16 :goto_2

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
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "Profile picture"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v0, LV1/x0;->e:LW1/b;

    iget-object v2, v2, LW1/b;->k:LD0/J;

    const/16 v3, 0xc

    invoke-static {v3}, Lp3/l;->M(I)J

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

    move-result-object v22

    iget-object v4, v0, LV1/x0;->f:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Optional. The picture is copied into app-private storage and shown only when \u201cShow profile picture\u201d is on."

    const/4 v3, 0x0

    iget-wide v4, v4, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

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

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    move-object/from16 v12, p1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v1, LV1/O0;

    iget-object v2, v0, LV1/x0;->j:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, LJ/c0;

    iget-object v2, v0, LV1/x0;->k:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, LJ/c0;

    iget-object v2, v0, LV1/x0;->h:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, Lcom/ar/music/app/data/UserProfile;

    iget-object v2, v0, LV1/x0;->i:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, LV1/S2;

    iget-object v2, v0, LV1/x0;->g:Ljava/lang/Object;

    move-object v6, v2

    check-cast v6, Ld/i;

    move-object v5, v1

    invoke-direct/range {v5 .. v10}, LV1/O0;-><init>(Ld/i;Lcom/ar/music/app/data/UserProfile;LV1/S2;LJ/c0;LJ/c0;)V

    const v2, 0x2037d47c

    invoke-static {v2, v1, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v12

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v12, v1}, LJ/p;->q(Z)V

    :goto_2
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v14, p2

    check-cast v14, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_6

    invoke-virtual {v14}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v14}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_6
    :goto_3
    sget-object v1, LV/n;->a:LV/n;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->q:LV/g;

    sget-object v4, Lt/i;->c:Lt/c;

    const/16 v5, 0x30

    invoke-static {v4, v3, v14, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v7, v14, LJ/p;->O:Z

    if-eqz v7, :cond_7

    invoke-virtual {v14, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_4
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v14, LJ/p;->O:Z

    if-nez v8, :cond_8

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    :cond_8
    invoke-static {v4, v14, v4, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_9
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x515a602

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    const/4 v15, 0x1

    const/4 v13, 0x0

    iget-object v2, v0, LV1/x0;->g:Ljava/lang/Object;

    check-cast v2, Li0/f;

    iget-object v11, v0, LV1/x0;->f:LW1/a;

    if-eqz v2, :cond_d

    const/16 v8, 0x2e

    int-to-float v8, v8

    invoke-static {v1, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    sget-object v9, Lx/e;->a:Lx/d;

    invoke-static {v8, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    iget-wide v9, v11, LW1/a;->j:J

    sget-object v12, Lc0/p;->a:LI0/E;

    invoke-static {v8, v9, v10, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v8

    sget-object v9, LV/b;->h:LV/i;

    invoke-static {v9, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v10, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v14, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v13, v14, LJ/p;->O:Z

    if-eqz v13, :cond_a

    invoke-virtual {v14, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_a
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_5
    invoke-static {v7, v14, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v14, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_b

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    :cond_b
    invoke-static {v10, v14, v10, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    invoke-static {v4, v14, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v3, 0x15

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-wide v5, v11, LW1/a;->h:J

    const/16 v8, 0x1b0

    const/4 v3, 0x0

    move-object v7, v14

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    const/16 v2, 0xc

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v4, 0x0

    goto :goto_6

    :cond_d
    move v4, v13

    :goto_6
    invoke-virtual {v14, v4}, LJ/p;->q(Z)V

    iget-object v5, v0, LV1/x0;->e:LW1/b;

    iget-object v2, v5, LW1/b;->h:LD0/J;

    const/16 v3, 0x18

    invoke-static {v3}, Lp3/l;->M(I)J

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

    move-result-object v22

    iget-wide v12, v11, LW1/a;->b:J

    new-instance v10, LO0/g;

    const/4 v9, 0x3

    invoke-direct {v10, v9}, LO0/g;-><init>(I)V

    const/16 v25, 0x0

    const v26, 0xfdfa

    iget-object v2, v0, LV1/x0;->h:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/16 v16, 0x0

    move-object/from16 v9, v16

    move-object/from16 v23, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v12

    move-object v13, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v31, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v32, v5

    move-wide/from16 v4, v27

    move-object/from16 p1, v14

    move-object/from16 v14, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p1

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v2, 0x1a4

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v3

    new-instance v15, LO0/g;

    const/4 v2, 0x3

    invoke-direct {v15, v2}, LO0/g;-><init>(I)V

    iget-object v2, v0, LV1/x0;->i:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/16 v25, 0x0

    const v26, 0xfdf8

    move-object/from16 v4, v31

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v23, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v32

    iget-object v6, v6, LW1/b;->j:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x30

    move-object v6, v14

    move-object/from16 v14, v23

    move-object/from16 v23, v6

    move-object/from16 p3, v1

    move-object v1, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x515f304

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/x0;->j:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_e

    iget-object v3, v0, LV1/x0;->k:Ljava/lang/Object;

    check-cast v3, LD2/a;

    if-eqz v3, :cond_e

    const/16 v4, 0xe

    int-to-float v4, v4

    move-object/from16 v5, p3

    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v1, v4}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v13, 0x30000

    const/16 v14, 0x3dc

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v12, v1

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :cond_e
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_7
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
