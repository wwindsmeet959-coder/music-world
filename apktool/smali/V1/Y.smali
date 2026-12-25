.class public final LV1/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LW1/b;

.field public final synthetic e:LW1/a;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lcom/ar/music/app/data/Palette;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LD2/a;

.field public final synthetic o:Z


# direct methods
.method public constructor <init>(LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/ar/music/app/data/Palette;Ljava/lang/String;Ljava/lang/String;LD2/a;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Y;->d:LW1/b;

    iput-object p2, p0, LV1/Y;->e:LW1/a;

    iput-object p3, p0, LV1/Y;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/Y;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/Y;->h:Ljava/lang/String;

    iput-boolean p6, p0, LV1/Y;->i:Z

    iput-object p7, p0, LV1/Y;->j:Ljava/lang/String;

    iput-object p8, p0, LV1/Y;->k:Lcom/ar/music/app/data/Palette;

    iput-object p9, p0, LV1/Y;->l:Ljava/lang/String;

    iput-object p10, p0, LV1/Y;->m:Ljava/lang/String;

    iput-object p11, p0, LV1/Y;->n:LD2/a;

    iput-boolean p12, p0, LV1/Y;->o:Z

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v0, p0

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

    goto/16 :goto_8

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v14, 0x0

    invoke-static {v2, v3, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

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

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v8

    invoke-static {v8}, Landroidx/compose/foundation/layout/a;->d(LV/q;)LV/q;

    move-result-object v8

    sget-object v10, LV/b;->d:LV/i;

    invoke-static {v10, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v11, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v13, v15, LJ/p;->O:Z

    if-eqz v13, :cond_5

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v7, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v11, v15, v11, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v3, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    iget-boolean v2, v0, LV1/Y;->i:Z

    if-eqz v2, :cond_8

    const/16 v2, 0x5a

    :goto_3
    int-to-float v2, v2

    move v6, v2

    goto :goto_4

    :cond_8
    const/16 v2, 0x12

    goto :goto_3

    :goto_4
    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v2}, Landroidx/compose/foundation/layout/a;->d(LV/q;)LV/q;

    move-result-object v4

    const/16 v9, 0x180

    iget-object v2, v0, LV1/Y;->j:Ljava/lang/String;

    iget-object v3, v0, LV1/Y;->k:Lcom/ar/music/app/data/Palette;

    iget-object v5, v0, LV1/Y;->l:Ljava/lang/String;

    iget-object v13, v0, LV1/Y;->f:Ljava/lang/String;

    move-object v7, v13

    move-object v8, v15

    invoke-static/range {v2 .. v9}, Lm0/d;->a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V

    const v2, -0x4b8b26ee

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    const/16 v2, 0x8

    iget-object v3, v0, LV1/Y;->m:Ljava/lang/String;

    if-eqz v3, :cond_9

    invoke-virtual {v11, v1, v10}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v4

    int-to-float v5, v2

    invoke-static {v4, v5}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v3, v4, v15, v14}, Lp3/d;->c(Ljava/lang/String;LV/q;LJ/p;I)V

    :cond_9
    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const v3, -0x4b8b197b

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/Y;->n:LD2/a;

    if-eqz v3, :cond_a

    sget-object v4, LV/b;->l:LV/i;

    invoke-virtual {v11, v1, v4}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v4

    int-to-float v2, v2

    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v4

    const/4 v9, 0x0

    const/16 v10, 0x38

    iget-boolean v2, v0, LV1/Y;->o:Z

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v15

    invoke-static/range {v2 .. v10}, Lp3/d;->h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V

    :cond_a
    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v4, 0x1

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v5, v0, LV1/Y;->d:LW1/b;

    iget-object v2, v5, LW1/b;->j:LD0/J;

    sget-object v21, LI0/y;->j:LI0/y;

    const-wide/high16 v6, 0x402d000000000000L    # 14.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffff9

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v2, v0, LV1/Y;->e:LW1/a;

    iget-wide v11, v2, LW1/a;->b:J

    const/4 v3, 0x4

    int-to-float v10, v3

    const/4 v9, 0x0

    const/4 v8, 0x2

    invoke-static {v1, v10, v9, v8}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    const-wide/16 v6, 0x0

    const/16 v16, 0x0

    move-object/from16 v8, v16

    move-object/from16 v9, v16

    move/from16 v31, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v23, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x30

    move-object/from16 v32, v2

    move-object/from16 v2, v23

    move-object/from16 v33, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, -0x194c4c1e

    move-object/from16 v15, p1

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/Y;->g:Ljava/lang/String;

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_b

    const/4 v14, 0x2

    int-to-float v3, v14

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    move/from16 v13, v31

    const/4 v11, 0x0

    invoke-static {v1, v13, v11, v14}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    const/16 v25, 0xc30

    const v26, 0xd7f8

    move-object/from16 v4, v32

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move/from16 v34, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v33

    iget-object v6, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x30

    move-object/from16 v23, p1

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v8, p1

    :goto_5
    const/4 v9, 0x0

    goto :goto_6

    :cond_b
    move/from16 v34, v31

    move-object v8, v15

    goto :goto_5

    :goto_6
    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    const v2, -0x194c1ad0

    invoke-virtual {v8, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/Y;->h:Ljava/lang/String;

    if-eqz v2, :cond_d

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_c

    goto :goto_7

    :cond_c
    const/4 v3, 0x6

    int-to-float v3, v3

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v8, v3}, Lt/b;->b(LJ/p;LV/q;)V

    move/from16 v3, v34

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-static {v1, v3, v4, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v16

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v20, v3

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    const/16 v6, 0x30

    const/4 v7, 0x4

    move-object v5, v8

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    :cond_d
    :goto_7
    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    :goto_8
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
