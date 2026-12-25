.class public final LG/I;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:Lc0/P;

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:LR/a;


# direct methods
.method public constructor <init>(LV/q;Lc0/P;JFFLR/a;)V
    .locals 0

    iput-object p1, p0, LG/I;->e:LV/q;

    iput-object p2, p0, LG/I;->f:Lc0/P;

    iput-wide p3, p0, LG/I;->g:J

    iput p5, p0, LG/I;->h:F

    iput p6, p0, LG/I;->i:F

    iput-object p7, p0, LG/I;->j:LR/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x2

    if-ne v2, v4, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_1
    :goto_0
    sget-object v2, LG/h;->a:LJ/Y0;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/f;

    sget-object v5, LG/h;->b:LJ/Y0;

    invoke-virtual {v1, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-wide v6, v2, LG/f;->p:J

    iget-wide v8, v0, LG/I;->g:J

    invoke-static {v8, v9, v6, v7}, Lc0/u;->d(JJ)Z

    move-result v6

    const/4 v7, 0x0

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v6, :cond_6

    if-eqz v5, :cond_6

    int-to-float v5, v11

    iget v6, v0, LG/I;->h:F

    invoke-static {v6, v5}, LP0/e;->a(FF)Z

    move-result v5

    iget-wide v8, v2, LG/f;->p:J

    if-eqz v5, :cond_2

    goto/16 :goto_4

    :cond_2
    int-to-float v5, v10

    add-float/2addr v6, v5

    float-to-double v5, v6

    invoke-static {v5, v6}, Ljava/lang/Math;->log(D)D

    move-result-wide v5

    double-to-float v5, v5

    const/high16 v6, 0x40900000    # 4.5f

    mul-float/2addr v5, v6

    const/high16 v6, 0x40000000    # 2.0f

    add-float/2addr v5, v6

    const/high16 v6, 0x42c80000    # 100.0f

    div-float/2addr v5, v6

    iget-wide v12, v2, LG/f;->t:J

    invoke-static {v5, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v5

    invoke-static {v8, v9}, Lc0/u;->g(J)Ld0/c;

    move-result-object v2

    invoke-static {v5, v6, v2}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v5

    invoke-static {v8, v9}, Lc0/u;->e(J)F

    move-result v2

    invoke-static {v5, v6}, Lc0/u;->e(J)F

    move-result v12

    const/high16 v13, 0x3f800000    # 1.0f

    sub-float/2addr v13, v12

    mul-float v14, v2, v13

    add-float/2addr v14, v12

    invoke-static {v5, v6}, Lc0/u;->i(J)F

    move-result v15

    invoke-static {v8, v9}, Lc0/u;->i(J)F

    move-result v16

    cmpg-float v17, v14, v7

    if-nez v17, :cond_3

    move v15, v7

    goto :goto_1

    :cond_3
    mul-float/2addr v15, v12

    mul-float v16, v16, v2

    mul-float v16, v16, v13

    add-float v16, v16, v15

    div-float v16, v16, v14

    move/from16 v15, v16

    :goto_1
    invoke-static {v5, v6}, Lc0/u;->h(J)F

    move-result v16

    invoke-static {v8, v9}, Lc0/u;->h(J)F

    move-result v18

    if-nez v17, :cond_4

    move v10, v7

    goto :goto_2

    :cond_4
    mul-float v16, v16, v12

    mul-float v18, v18, v2

    mul-float v18, v18, v13

    add-float v18, v18, v16

    div-float v18, v18, v14

    move/from16 v10, v18

    :goto_2
    invoke-static {v5, v6}, Lc0/u;->f(J)F

    move-result v5

    invoke-static {v8, v9}, Lc0/u;->f(J)F

    move-result v6

    if-nez v17, :cond_5

    move v6, v7

    goto :goto_3

    :cond_5
    mul-float/2addr v5, v12

    mul-float/2addr v6, v2

    mul-float/2addr v6, v13

    add-float/2addr v6, v5

    div-float/2addr v6, v14

    :goto_3
    invoke-static {v8, v9}, Lc0/u;->g(J)Ld0/c;

    move-result-object v2

    invoke-static {v15, v10, v6, v14, v2}, Lc0/p;->j(FFFFLd0/c;)J

    move-result-wide v5

    move-wide v8, v5

    :cond_6
    :goto_4
    sget-object v2, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    iget v5, v0, LG/I;->i:F

    check-cast v2, LP0/b;

    invoke-interface {v2, v5}, LP0/b;->E(F)F

    move-result v14

    cmpl-float v2, v14, v7

    sget-object v5, LV/n;->a:LV/n;

    iget-object v6, v0, LG/I;->f:Lc0/P;

    if-lez v2, :cond_7

    const/16 v16, 0x0

    const v17, 0x1e7df

    const/4 v13, 0x0

    move-object v12, v5

    move-object v15, v6

    invoke-static/range {v12 .. v17}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object v2

    goto :goto_5

    :cond_7
    move-object v2, v5

    :goto_5
    iget-object v7, v0, LG/I;->e:LV/q;

    invoke-interface {v7, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    invoke-interface {v2, v5}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v2, v8, v9, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    invoke-static {v2, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    sget-object v5, LG/G;->f:LG/G;

    sget-object v6, LB0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v6, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    invoke-direct {v6, v5, v11}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(LD2/c;Z)V

    invoke-interface {v2, v6}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    new-instance v5, LG/H;

    const/4 v6, 0x0

    invoke-direct {v5, v4, v6}, Lw2/i;-><init>(ILu2/d;)V

    invoke-static {v2, v3, v5}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v2

    sget-object v4, LV/b;->d:LV/i;

    const/4 v5, 0x1

    invoke-static {v4, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v5, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v1, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v8, v1, LJ/p;->O:Z

    if-eqz v8, :cond_8

    invoke-virtual {v1, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_8
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_6
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v1, LJ/p;->O:Z

    if-nez v6, :cond_9

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a

    :cond_9
    invoke-static {v5, v1, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v4, v0, LG/I;->j:LR/a;

    invoke-virtual {v4, v1, v2}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_7
    return-object v3
.end method
