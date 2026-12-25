.class public final LV1/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LJ/c0;LV1/S2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/H;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/H;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/H;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, LV1/H;->d:I

    iput-object p1, p0, LV1/H;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/H;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v0, p0

    iget v1, v0, LV1/H;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v6, p1

    check-cast v6, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual {v6}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v6}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v1, LG/O;->a:LJ/Y0;

    invoke-virtual {v6, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, LG/N;

    iget-object v1, v0, LV1/H;->e:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LR/a;

    iget-object v1, v0, LV1/H;->f:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, LG/f;

    const/4 v7, 0x0

    const/4 v3, 0x0

    invoke-static/range {v2 .. v7}, LG/q;->a(LG/f;LG/E;LG/N;LR/a;LJ/p;I)V

    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_3

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    iget-object v2, v0, LV1/H;->e:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    new-instance v4, LV1/H;

    iget-object v5, v0, LV1/H;->f:Ljava/lang/Object;

    check-cast v5, LV1/S2;

    const/4 v6, 0x0

    invoke-direct {v4, v5, v2, v6}, LV1/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v2, 0x367c365f

    invoke-static {v2, v4, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/16 v4, 0x30

    invoke-static {v3, v2, v1, v4}, LW1/c;->a(Lcom/ar/music/app/data/Settings;LR/a;LJ/p;I)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const/4 v3, 0x3

    and-int/2addr v2, v3

    const/4 v4, 0x2

    if-ne v2, v4, :cond_5

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_21

    :cond_5
    :goto_4
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/content/Context;

    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/res/Configuration;

    iget v2, v2, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v5, 0x400

    const/4 v13, 0x0

    if-lt v2, v5, :cond_6

    const/4 v2, 0x1

    goto :goto_5

    :cond_6
    move v2, v13

    :goto_5
    invoke-static {v6, v1}, LW1/c;->b(Landroid/content/Context;LJ/p;)Landroid/app/Activity;

    move-result-object v5

    const v7, -0x2a172201

    invoke-virtual {v1, v7}, LJ/p;->V(I)V

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    iget-object v8, v0, LV1/H;->f:Ljava/lang/Object;

    move-object v14, v8

    check-cast v14, LV1/S2;

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v7, :cond_7

    if-ne v8, v15, :cond_8

    :cond_7
    new-instance v8, LR2/c;

    const/4 v7, 0x1

    invoke-direct {v8, v5, v14, v7}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v8, LD2/c;

    invoke-virtual {v1, v13}, LJ/p;->q(Z)V

    invoke-static {v5, v8, v1}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    iget-object v7, v0, LV1/H;->e:Ljava/lang/Object;

    move-object v11, v7

    check-cast v11, LJ/c0;

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LV1/j4;

    iget-object v7, v7, LV1/j4;->V:LU1/n;

    iget v7, v7, LU1/n;->c:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LV1/j4;

    iget-object v8, v8, LV1/j4;->V:LU1/n;

    iget-object v8, v8, LU1/n;->d:LU1/a;

    iget-boolean v8, v8, LU1/a;->e:Z

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    const v9, -0x2a16dae4

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v9, v10

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    const/4 v3, 0x0

    if-nez v9, :cond_9

    if-ne v10, v15, :cond_a

    :cond_9
    new-instance v10, LV1/C;

    invoke-direct {v10, v5, v11, v3}, LV1/C;-><init>(Landroid/app/Activity;LJ/c0;Lu2/d;)V

    invoke-virtual {v1, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v10, LD2/e;

    invoke-virtual {v1, v13}, LJ/p;->q(Z)V

    invoke-static {v7, v8, v5, v10, v1}, LJ/d;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LV1/j4;

    iget-boolean v7, v7, LV1/j4;->y:Z

    if-nez v7, :cond_c

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LV1/j4;

    iget-boolean v7, v7, LV1/j4;->z:Z

    if-eqz v7, :cond_b

    goto :goto_6

    :cond_b
    move v7, v13

    goto :goto_7

    :cond_c
    :goto_6
    const/4 v7, 0x1

    :goto_7
    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LV1/j4;

    iget-boolean v8, v8, LV1/j4;->a:Z

    if-nez v8, :cond_d

    if-nez v7, :cond_d

    const/4 v8, 0x1

    goto :goto_8

    :cond_d
    move v8, v13

    :goto_8
    sget-object v9, LW1/c;->e:LJ/Y0;

    invoke-virtual {v1, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const v12, -0x2a1698e5

    invoke-virtual {v1, v12}, LJ/p;->V(I)V

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v1, v8}, LJ/p;->h(Z)Z

    move-result v17

    or-int v12, v12, v17

    invoke-virtual {v1, v10}, LJ/p;->h(Z)Z

    move-result v17

    or-int v12, v12, v17

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_e

    if-ne v13, v15, :cond_f

    :cond_e
    new-instance v13, LV1/D;

    invoke-direct {v13, v5, v8, v10, v3}, LV1/D;-><init>(Landroid/app/Activity;ZZLu2/d;)V

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v13, LD2/e;

    const/4 v10, 0x0

    invoke-virtual {v1, v10}, LJ/p;->q(Z)V

    invoke-static {v9, v4, v5, v13, v1}, LJ/d;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    const v4, -0x2a1639d2

    invoke-virtual {v1, v4}, LJ/p;->V(I)V

    sget-object v4, LV/b;->d:LV/i;

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    if-nez v8, :cond_19

    const v2, -0x2a16346d

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_10

    if-ne v5, v15, :cond_11

    :cond_10
    new-instance v5, LV1/f;

    const/16 v2, 0xd

    invoke-direct {v5, v14, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v5, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-static {v7, v5, v1, v2, v2}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-wide v5, Lc0/u;->b:J

    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v12, v5, v6, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    invoke-static {v4, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v2, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v1, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v9, v1, LJ/p;->O:Z

    if-eqz v9, :cond_12

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_9
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v1, LJ/p;->O:Z

    if-nez v6, :cond_13

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v6, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_14

    :cond_13
    invoke-static {v2, v1, v2, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x52951c4d

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    if-eqz v7, :cond_18

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget v2, v2, LV1/j4;->A:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const v4, 0x529520b6

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5, v2, v3}, LJ/p;->R(IILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v2

    if-eqz v2, :cond_15

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-boolean v2, v2, LV1/j4;->z:Z

    if-nez v2, :cond_15

    const/4 v2, 0x1

    goto :goto_a

    :cond_15
    const/4 v2, 0x0

    :goto_a
    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Settings;->getLaunchSound()Z

    move-result v3

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-object v4, v4, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getLaunchDuration()F

    move-result v4

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget v5, v5, LV1/j4;->A:I

    const v6, 0x529550f5

    invoke-virtual {v1, v6}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_16

    if-ne v7, v15, :cond_17

    :cond_16
    new-instance v7, LV1/f;

    const/16 v6, 0xe

    invoke-direct {v7, v14, v6}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    move-object v6, v7

    check-cast v6, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, LJ/p;->q(Z)V

    const/4 v8, 0x0

    move-object v7, v1

    invoke-static/range {v2 .. v8}, LG2/a;->b(ZZFILD2/a;LJ/p;I)V

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, LJ/p;->q(Z)V

    goto :goto_b

    :cond_18
    const/4 v5, 0x0

    :goto_b
    invoke-virtual {v1, v5}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-virtual {v1, v5}, LJ/p;->q(Z)V

    goto/16 :goto_21

    :cond_19
    const/4 v5, 0x0

    const v7, -0x2a15d0de

    invoke-static {v1, v5, v7}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v7

    sget-object v5, LJ/W;->i:LJ/W;

    if-ne v7, v15, :cond_1a

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v7, v5}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v7

    invoke-virtual {v1, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object v13, v7

    check-cast v13, LJ/c0;

    const v7, -0x2a15c83e

    const/4 v8, 0x0

    invoke-static {v1, v8, v7}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v15, :cond_1b

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v7, v5}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v7

    invoke-virtual {v1, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object v9, v7

    check-cast v9, LJ/c0;

    invoke-virtual {v1, v8}, LJ/p;->q(Z)V

    new-instance v5, Lg/a;

    const/4 v7, 0x3

    invoke-direct {v5, v7}, Lg/a;-><init>(I)V

    const v7, -0x2a15b515

    invoke-virtual {v1, v7}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_1c

    if-ne v8, v15, :cond_1d

    :cond_1c
    new-instance v8, LV1/A;

    const/4 v7, 0x0

    invoke-direct {v8, v14, v7}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v8, LD2/c;

    const/4 v7, 0x0

    invoke-virtual {v1, v7}, LJ/p;->q(Z)V

    invoke-static {v5, v8, v1, v7}, Lp3/d;->N(Ld1/S;LD2/c;LJ/p;I)Ld/i;

    move-result-object v10

    new-instance v5, Lg/a;

    const/4 v7, 0x3

    invoke-direct {v5, v7}, Lg/a;-><init>(I)V

    const v7, -0x2a159c5d

    invoke-virtual {v1, v7}, LJ/p;->V(I)V

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v15, :cond_1e

    new-instance v7, LG1/c;

    const/4 v8, 0x4

    invoke-direct {v7, v8}, LG1/c;-><init>(I)V

    invoke-virtual {v1, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v7, LD2/c;

    const/4 v8, 0x0

    invoke-virtual {v1, v8}, LJ/p;->q(Z)V

    const/16 v8, 0x30

    invoke-static {v5, v7, v1, v8}, Lp3/d;->N(Ld1/S;LD2/c;LJ/p;I)Ld/i;

    move-result-object v7

    invoke-interface {v11}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-boolean v5, v5, LV1/j4;->c:Z

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const v8, -0x2a15936c

    invoke-virtual {v1, v8}, LJ/p;->V(I)V

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v1, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    or-int v8, v8, v19

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    or-int v8, v8, v19

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    or-int v8, v8, v19

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v8, :cond_20

    if-ne v3, v15, :cond_1f

    goto :goto_c

    :cond_1f
    move/from16 v18, v2

    move-object v0, v5

    move-object v2, v10

    move-object/from16 v21, v11

    goto :goto_d

    :cond_20
    :goto_c
    new-instance v3, LV1/E;

    const/16 v20, 0x0

    iget-object v8, v0, LV1/H;->f:Ljava/lang/Object;

    check-cast v8, LV1/S2;

    move-object v0, v5

    move-object v5, v3

    move-object/from16 v21, v7

    move-object v7, v8

    move-object v8, v11

    move/from16 v18, v2

    move-object v2, v10

    move-object/from16 v10, v21

    move-object/from16 v21, v11

    move-object/from16 v11, v20

    invoke-direct/range {v5 .. v11}, LV1/E;-><init>(Landroid/content/Context;LV1/S2;LJ/c0;LJ/c0;Ld/i;Lu2/d;)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_d
    check-cast v3, LD2/e;

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, LJ/p;->q(Z)V

    invoke-static {v3, v1, v0}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface/range {v21 .. v21}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface/range {v21 .. v21}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-boolean v3, v3, LV1/j4;->c:Z

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-interface/range {v21 .. v21}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-boolean v5, v5, LV1/j4;->U:Z

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const v6, -0x2a15322f

    invoke-virtual {v1, v6}, LJ/p;->V(I)V

    move-object/from16 v7, v21

    invoke-virtual {v1, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v6, v8

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v6, :cond_21

    if-ne v8, v15, :cond_22

    :cond_21
    new-instance v8, LV1/F;

    const/4 v6, 0x0

    invoke-direct {v8, v7, v13, v2, v6}, LV1/F;-><init>(LJ/c0;LJ/c0;Ld/i;Lu2/d;)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_22
    check-cast v8, LD2/e;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-static {v0, v3, v5, v8, v1}, LJ/d;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->o:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->q:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->r:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->x:LV1/i4;

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->w:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->s:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->t:Z

    if-nez v0, :cond_24

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->u:Z

    if-eqz v0, :cond_23

    goto :goto_e

    :cond_23
    const/4 v0, 0x1

    const/16 v16, 0x0

    goto :goto_f

    :cond_24
    :goto_e
    const/4 v0, 0x1

    const/16 v16, 0x1

    :goto_f
    xor-int/lit8 v2, v16, 0x1

    const v0, -0x2a14e1e2

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-virtual {v1, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_25

    if-ne v3, v15, :cond_26

    :cond_25
    new-instance v3, LV1/B;

    const/4 v0, 0x0

    invoke-direct {v3, v14, v7, v0}, LV1/B;-><init>(LV1/S2;LJ/c0;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    check-cast v3, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-static {v2, v3, v1, v0, v0}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-object v2, LV/n;->a:LV/n;

    invoke-static {v4, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v0, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v12}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v9, v1, LJ/p;->O:Z

    if-eqz v9, :cond_27

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_27
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_10
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v1, LJ/p;->O:Z

    if-nez v10, :cond_28

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_29

    :cond_28
    invoke-static {v0, v1, v0, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x0

    const/4 v10, 0x0

    invoke-static {v10, v1, v6}, LV1/C0;->a(LV/q;LJ/p;I)V

    const/4 v13, 0x0

    const/high16 v15, 0x3f800000    # 1.0f

    if-eqz v18, :cond_30

    const v2, 0x3a17bd

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    sget-object v2, Lt/i;->a:Lt/g0;

    sget-object v11, LV/b;->m:LV/h;

    invoke-static {v2, v11, v1, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v6, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v1, v12}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v10, v1, LJ/p;->O:Z

    if-eqz v10, :cond_2a

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_2a
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_11
    invoke-static {v9, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v1, LJ/p;->O:Z

    if-nez v2, :cond_2b

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v2, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2c

    :cond_2b
    invoke-static {v6, v1, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2c
    invoke-static {v0, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    const/4 v6, 0x0

    invoke-static {v2, v14, v1, v6}, Landroid/support/v4/media/session/b;->l(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-static {v15}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    invoke-static {v2, v15}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v4, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v6, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v1, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v11, v1, LJ/p;->O:Z

    if-eqz v11, :cond_2d

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_12

    :cond_2d
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_12
    invoke-static {v9, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v1, LJ/p;->O:Z

    if-nez v3, :cond_2e

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2f

    :cond_2e
    invoke-static {v6, v1, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2f
    invoke-static {v0, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/16 v2, 0xe

    int-to-float v2, v2

    const/16 v3, 0x1e

    int-to-float v3, v3

    const/4 v4, 0x5

    invoke-static {v2, v13, v3, v4}, Landroidx/compose/foundation/layout/a;->c(FFFI)Lt/Z;

    move-result-object v2

    const/16 v3, 0x180

    invoke-static {v0, v14, v2, v1, v3}, Landroid/support/v4/media/session/b;->e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v6, 0x0

    invoke-virtual {v1, v6}, LJ/p;->q(Z)V

    goto/16 :goto_1a

    :cond_30
    const v10, 0x3f3520

    invoke-virtual {v1, v10}, LJ/p;->V(I)V

    invoke-static {v4, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v6, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v1, v12}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v15, v1, LJ/p;->O:Z

    if-eqz v15, :cond_31

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_31
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_13
    invoke-static {v9, v1, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v10, v1, LJ/p;->O:Z

    if-nez v10, :cond_32

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_33

    :cond_32
    invoke-static {v6, v1, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_33
    invoke-static {v0, v1, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    sget-object v10, Lt/i;->c:Lt/c;

    sget-object v11, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v10, v11, v1, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v11

    iget v13, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v1, v12}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-virtual {v1}, LJ/p;->Z()V

    move-object/from16 v22, v10

    iget-boolean v10, v1, LJ/p;->O:Z

    if-eqz v10, :cond_34

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_14

    :cond_34
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_14
    invoke-static {v9, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v10, v1, LJ/p;->O:Z

    if-nez v10, :cond_35

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_36

    :cond_35
    invoke-static {v13, v1, v13, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_36
    invoke-static {v0, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LV1/j4;

    const/4 v11, 0x0

    invoke-static {v10, v14, v1, v11}, Landroid/support/v4/media/session/b;->h(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-static {v2}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v10

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v10, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v4, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v11, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v1, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v13, v1, LJ/p;->O:Z

    if-eqz v13, :cond_37

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_15

    :cond_37
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_15
    invoke-static {v9, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v1, LJ/p;->O:Z

    if-nez v4, :cond_38

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v4, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_39

    :cond_38
    invoke-static {v11, v1, v11, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_39
    invoke-static {v0, v1, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-object v4, v4, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LV1/j4;

    iget-object v10, v10, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_3a

    const/4 v4, 0x1

    goto :goto_16

    :cond_3a
    const/4 v4, 0x0

    :goto_16
    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LV1/j4;

    const/4 v11, 0x2

    int-to-float v12, v11

    if-eqz v4, :cond_3b

    const/16 v4, 0xbc

    :goto_17
    int-to-float v4, v4

    const/4 v11, 0x5

    const/4 v13, 0x0

    goto :goto_18

    :cond_3b
    const/16 v4, 0x6e

    goto :goto_17

    :goto_18
    invoke-static {v12, v13, v4, v11}, Landroidx/compose/foundation/layout/a;->c(FFFI)Lt/Z;

    move-result-object v4

    const/4 v11, 0x0

    invoke-static {v10, v14, v4, v1, v11}, Landroid/support/v4/media/session/b;->e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V

    const/4 v4, 0x1

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    invoke-virtual {v1, v4}, LJ/p;->q(Z)V

    sget-object v4, LV/b;->k:LV/i;

    invoke-virtual {v6, v2, v4}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v4

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    new-instance v6, Lt/M;

    const/4 v10, 0x4

    const/4 v11, 0x3

    invoke-direct {v6, v11, v10}, Lt/M;-><init>(II)V

    invoke-static {v4, v6}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v23

    const/4 v4, 0x6

    int-to-float v4, v4

    const/16 v24, 0x0

    const/16 v28, 0x7

    const/16 v25, 0x0

    const/16 v26, 0x0

    move/from16 v27, v4

    invoke-static/range {v23 .. v28}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->q:LV/g;

    move-object/from16 v11, v22

    const/16 v10, 0x30

    invoke-static {v11, v6, v1, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v10, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v1, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v13, v1, LJ/p;->O:Z

    if-eqz v13, :cond_3c

    invoke-virtual {v1, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_19

    :cond_3c
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_19
    invoke-static {v9, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v1, LJ/p;->O:Z

    if-nez v3, :cond_3d

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3e

    :cond_3d
    invoke-static {v10, v1, v10, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3e
    invoke-static {v0, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, -0x24bea907

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_3f

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v4, 0xa

    int-to-float v4, v4

    invoke-static {v3, v4, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/16 v4, 0x180

    invoke-static {v0, v14, v3, v1, v4}, Lm0/d;->f(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const/4 v0, 0x4

    int-to-float v0, v0

    invoke-static {v2, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v1, v0}, Lt/b;->b(LJ/p;LV/q;)V

    :cond_3f
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/16 v3, 0xc

    int-to-float v3, v3

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static {v2, v3, v5, v4}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    const/16 v3, 0x180

    invoke-static {v0, v14, v2, v1, v3}, Landroid/support/v4/media/session/b;->b(LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_1a
    const v0, 0x529771ad

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->o:Z

    if-eqz v0, :cond_40

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, Lm0/d;->j(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_1b

    :cond_40
    const/4 v2, 0x0

    :goto_1b
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const v0, 0x52977d0c    # 3.25319E11f

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->q:Z

    if-eqz v0, :cond_41

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, La/a;->I(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_1c

    :cond_41
    const/4 v2, 0x0

    :goto_1c
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const v0, 0x52978851

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->r:Z

    if-eqz v0, :cond_42

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, LV1/g4;->f(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_1d

    :cond_42
    const/4 v2, 0x0

    :goto_1d
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    invoke-static {v0, v14, v1, v2}, Landroid/support/v4/media/session/b;->q(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    invoke-static {v0, v14, v1, v2}, Landroid/support/v4/media/session/b;->i(LV1/j4;LV1/S2;LJ/p;I)V

    const v0, 0x52979db2

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->s:Z

    if-eqz v0, :cond_43

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, LV1/q;->b(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_1e

    :cond_43
    const/4 v2, 0x0

    :goto_1e
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const v0, 0x5297a5ab

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->t:Z

    if-eqz v0, :cond_44

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, LV1/q;->f(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_1f

    :cond_44
    const/4 v2, 0x0

    :goto_1f
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const v0, 0x5297acdb

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->u:Z

    if-eqz v0, :cond_45

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    const/4 v2, 0x0

    invoke-static {v0, v14, v1, v2}, Lp3/l;->l(LV1/j4;LV1/S2;LJ/p;I)V

    goto :goto_20

    :cond_45
    const/4 v2, 0x0

    :goto_20
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-interface {v7}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    invoke-static {v0, v14, v1, v2}, Landroid/support/v4/media/session/b;->p(LV1/j4;LV1/S2;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_21
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
