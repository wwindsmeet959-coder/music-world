.class public final LV1/A3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:Lcom/ar/music/app/data/Track;


# direct methods
.method public constructor <init>(FFFLcom/ar/music/app/data/Track;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/A3;->d:F

    iput p2, p0, LV1/A3;->e:F

    iput p3, p0, LV1/A3;->f:F

    iput-object p4, p0, LV1/A3;->g:Lcom/ar/music/app/data/Track;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lt/t;

    move-object/from16 v2, p2

    check-cast v2, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "$this$BoxWithConstraints"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v4, v3, 0x6

    const/4 v5, 0x2

    if-nez v4, :cond_1

    invoke-virtual {v2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    or-int/2addr v3, v4

    :cond_1
    and-int/lit8 v3, v3, 0x13

    const/16 v4, 0x12

    if-ne v3, v4, :cond_3

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_3
    :goto_1
    iget-wide v3, v1, Lt/t;->b:J

    invoke-static {v3, v4}, LP0/a;->d(J)Z

    move-result v6

    const/high16 v7, 0x7f800000    # Float.POSITIVE_INFINITY

    iget-object v1, v1, Lt/t;->a:Ls0/a0;

    if-eqz v6, :cond_4

    invoke-static {v3, v4}, LP0/a;->h(J)I

    move-result v6

    invoke-interface {v1, v6}, LP0/b;->r0(I)F

    move-result v6

    goto :goto_2

    :cond_4
    move v6, v7

    :goto_2
    invoke-static {v3, v4}, LP0/a;->c(J)Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-static {v3, v4}, LP0/a;->g(J)I

    move-result v3

    invoke-interface {v1, v3}, LP0/b;->r0(I)F

    move-result v7

    :cond_5
    const/4 v1, 0x0

    move v3, v1

    :goto_3
    if-ge v3, v5, :cond_10

    const v4, 0x1ac68343

    invoke-virtual {v2, v4}, LJ/p;->V(I)V

    move v4, v1

    :goto_4
    if-ge v4, v5, :cond_f

    const/high16 v8, 0x3f800000    # 1.0f

    const/high16 v9, -0x40800000    # -1.0f

    if-nez v4, :cond_6

    move v10, v9

    goto :goto_5

    :cond_6
    move v10, v8

    :goto_5
    if-nez v3, :cond_7

    move v8, v9

    :cond_7
    sget-object v9, LV/n;->a:LV/n;

    int-to-float v11, v5

    div-float v12, v6, v11

    div-float v11, v7, v11

    invoke-static {v9, v12, v11}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v13

    iget v14, v0, LV1/A3;->d:F

    mul-float v15, v10, v14

    mul-float/2addr v15, v6

    const v16, 0x3e23d70a    # 0.16f

    mul-float v15, v15, v16

    mul-float/2addr v8, v14

    mul-float/2addr v8, v7

    mul-float v8, v8, v16

    invoke-static {v13, v15, v8}, Landroidx/compose/foundation/layout/a;->l(LV/q;FF)LV/q;

    move-result-object v8

    const v13, 0x1ac6aec8

    invoke-virtual {v2, v13}, LJ/p;->V(I)V

    invoke-virtual {v2, v14}, LJ/p;->d(F)Z

    move-result v13

    invoke-virtual {v2, v10}, LJ/p;->d(F)Z

    move-result v15

    or-int/2addr v13, v15

    iget v15, v0, LV1/A3;->e:F

    invoke-virtual {v2, v15}, LJ/p;->d(F)Z

    move-result v16

    or-int v13, v13, v16

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v13, :cond_8

    sget-object v13, LJ/l;->a:LJ/W;

    if-ne v5, v13, :cond_9

    :cond_8
    new-instance v5, LV1/z3;

    invoke-direct {v5, v14, v10, v15}, LV1/z3;-><init>(FFF)V

    invoke-virtual {v2, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    check-cast v5, LD2/c;

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    invoke-static {v8, v5}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v5

    const v8, 0x3ea3d70a    # 0.32f

    iget v10, v0, LV1/A3;->f:F

    mul-float/2addr v8, v10

    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v5, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    invoke-static {v5}, LG2/a;->o(LV/q;)LV/q;

    move-result-object v5

    sget-object v8, LV/b;->d:LV/i;

    invoke-static {v8, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v13, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v15, Lu0/k;->c:Lu0/j;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v1, v2, LJ/p;->O:Z

    if-eqz v1, :cond_a

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_6
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v2, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v2, LJ/p;->O:Z

    if-nez v8, :cond_b

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v8, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c

    :cond_b
    invoke-static {v13, v2, v13, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v6, v7}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v1

    if-nez v4, :cond_d

    const/4 v5, 0x0

    int-to-float v8, v5

    goto :goto_7

    :cond_d
    const/4 v5, 0x0

    neg-float v8, v12

    :goto_7
    if-nez v3, :cond_e

    int-to-float v9, v5

    goto :goto_8

    :cond_e
    neg-float v9, v11

    :goto_8
    invoke-static {v1, v8, v9}, Landroidx/compose/foundation/layout/a;->l(LV/q;FF)LV/q;

    move-result-object v1

    iget-object v8, v0, LV1/A3;->g:Lcom/ar/music/app/data/Track;

    invoke-static {v8, v1, v10, v2, v5}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    add-int/lit8 v4, v4, 0x1

    move v1, v5

    const/4 v5, 0x2

    goto/16 :goto_4

    :cond_f
    move v5, v1

    invoke-virtual {v2, v5}, LJ/p;->q(Z)V

    add-int/lit8 v3, v3, 0x1

    move v1, v5

    const/4 v5, 0x2

    goto/16 :goto_3

    :cond_10
    :goto_9
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
