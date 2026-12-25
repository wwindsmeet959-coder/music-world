.class public final LV1/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# static fields
.field public static final d:LV1/D0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LV1/D0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LV1/D0;->d:LV1/D0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p1

    check-cast v0, Lt/r;

    move-object/from16 v14, p2

    check-cast v14, LJ/p;

    move-object/from16 v1, p3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const-string v2, "$this$GlassPanel"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v0, v1, 0x11

    const/16 v1, 0x10

    if-ne v0, v1, :cond_1

    invoke-virtual {v14}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v14}, LJ/p;->Q()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    sget-object v0, LV/b;->n:LV/h;

    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    sget-object v2, LV/n;->a:LV/n;

    const/16 v3, 0x36

    invoke-static {v1, v0, v14, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v0

    iget v1, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v14, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v5, v14, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_1
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v14, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v1, v14, v1, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v11, Lu0/j;->d:Lu0/h;

    invoke-static {v11, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0x2a

    int-to-float v1, v1

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    sget-object v3, Lx/e;->a:Lx/d;

    invoke-static {v1, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    sget-object v15, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v15}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/a;

    iget-wide v3, v3, LW1/a;->j:J

    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    const/4 v12, 0x0

    invoke-static {v3, v12}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v6, v14, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_2
    invoke-static {v9, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v0, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_6

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    :cond_6
    invoke-static {v4, v14, v4, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v11, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LE1/b;->P()Li0/f;

    move-result-object v1

    invoke-virtual {v14, v15}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/a;

    iget-wide v4, v3, LW1/a;->h:J

    const/16 v3, 0x14

    int-to-float v3, v3

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    const/4 v2, 0x0

    const/16 v7, 0x1b0

    move-object v6, v14

    invoke-static/range {v1 .. v7}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v3, 0x1

    invoke-virtual {v14, v3}, LJ/p;->q(Z)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    invoke-static {v2, v4, v14, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v6, v14, LJ/p;->O:Z

    if-eqz v6, :cond_8

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_3
    invoke-static {v9, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v0, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v14, LJ/p;->O:Z

    if-nez v0, :cond_9

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    :cond_9
    invoke-static {v4, v14, v4, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v11, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    iget-object v4, v1, LW1/b;->i:LD0/J;

    invoke-virtual {v14, v15}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    iget-wide v12, v1, LW1/a;->b:J

    const/16 v24, 0x0

    const v25, 0xfffa

    const-string v1, "No followed artists yet"

    const/4 v2, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/16 v16, 0x0

    move-wide/from16 v21, v12

    move-object/from16 v12, v16

    const/4 v13, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-object/from16 v26, v15

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x6

    move-object/from16 v27, v4

    move-wide/from16 v3, v21

    move-object/from16 v21, v27

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, p1

    invoke-virtual {v3, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/b;

    iget-object v0, v0, LW1/b;->k:LD0/J;

    move-object/from16 v1, v26

    invoke-virtual {v3, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    iget-wide v14, v1, LW1/a;->c:J

    const/16 v24, 0x0

    const v25, 0xfffa

    const-string v1, "Open an artist from any song or search result and tap Follow to save them here."

    const/4 v2, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v21, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x6

    move-object/from16 p1, v3

    move-wide/from16 v3, v21

    move-object/from16 v21, v0

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p1

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_4
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
