.class public final Lp/c;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Ls/k;

.field public e:I

.field public final synthetic f:Lp/j;

.field public final synthetic g:J

.field public final synthetic h:Ls/i;


# direct methods
.method public constructor <init>(Lp/j;JLs/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lp/c;->f:Lp/j;

    iput-wide p2, p0, Lp/c;->g:J

    iput-object p4, p0, Lp/c;->h:Ls/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, Lp/c;

    iget-wide v2, p0, Lp/c;->g:J

    iget-object v4, p0, Lp/c;->h:Ls/i;

    iget-object v1, p0, Lp/c;->f:Lp/j;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lp/c;-><init>(Lp/j;JLs/i;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lp/c;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lp/c;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lp/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    const/4 v1, 0x2

    const/4 v2, 0x1

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v0, Lp/c;->e:I

    iget-object v5, v0, Lp/c;->f:Lp/j;

    if-eqz v4, :cond_2

    if-eq v4, v2, :cond_1

    if-ne v4, v1, :cond_0

    iget-object v1, v0, Lp/c;->d:Ls/k;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_e

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_d

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LE2/s;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    sget-object v6, Lr/Y;->r:Lr/a;

    new-instance v7, LY/c;

    invoke-direct {v7, v4, v1}, LY/c;-><init>(LE2/s;I)V

    iget-object v8, v5, LV/p;->d:LV/p;

    iget-boolean v9, v8, LV/p;->p:Z

    if-eqz v9, :cond_17

    iget-object v8, v8, LV/p;->h:LV/p;

    invoke-static {v5}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v9

    :goto_0
    if-eqz v9, :cond_10

    iget-object v11, v9, Lu0/D;->y:LJ/t;

    iget-object v11, v11, LJ/t;->f:Ljava/lang/Object;

    check-cast v11, LV/p;

    iget v11, v11, LV/p;->g:I

    const/high16 v12, 0x40000

    and-int/2addr v11, v12

    if-eqz v11, :cond_e

    :goto_1
    if-eqz v8, :cond_e

    iget v11, v8, LV/p;->f:I

    and-int/2addr v11, v12

    if-eqz v11, :cond_d

    move-object v11, v8

    const/4 v14, 0x0

    :goto_2
    if-eqz v11, :cond_d

    instance-of v15, v11, Lu0/p0;

    if-eqz v15, :cond_4

    check-cast v11, Lu0/p0;

    invoke-interface {v11}, Lu0/p0;->l()Ljava/lang/Object;

    move-result-object v15

    invoke-virtual {v6, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_3

    invoke-virtual {v7, v11}, LY/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    goto :goto_3

    :cond_3
    move v11, v2

    :goto_3
    if-nez v11, :cond_c

    goto :goto_8

    :cond_4
    iget v15, v11, LV/p;->f:I

    and-int/2addr v15, v12

    if-eqz v15, :cond_5

    move v15, v2

    goto :goto_4

    :cond_5
    const/4 v15, 0x0

    :goto_4
    if-eqz v15, :cond_c

    instance-of v15, v11, Lu0/n;

    if-eqz v15, :cond_c

    move-object v15, v11

    check-cast v15, Lu0/n;

    iget-object v15, v15, Lu0/n;->r:LV/p;

    const/4 v10, 0x0

    :goto_5
    if-eqz v15, :cond_b

    iget v13, v15, LV/p;->f:I

    and-int/2addr v13, v12

    if-eqz v13, :cond_6

    move v13, v2

    goto :goto_6

    :cond_6
    const/4 v13, 0x0

    :goto_6
    if-eqz v13, :cond_a

    add-int/2addr v10, v2

    if-ne v10, v2, :cond_7

    move-object v11, v15

    goto :goto_7

    :cond_7
    if-nez v14, :cond_8

    new-instance v14, LL/d;

    const/16 v13, 0x10

    new-array v13, v13, [LV/p;

    invoke-direct {v14, v13}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_8
    if-eqz v11, :cond_9

    invoke-virtual {v14, v11}, LL/d;->c(Ljava/lang/Object;)V

    const/4 v11, 0x0

    :cond_9
    invoke-virtual {v14, v15}, LL/d;->c(Ljava/lang/Object;)V

    :cond_a
    :goto_7
    iget-object v15, v15, LV/p;->i:LV/p;

    goto :goto_5

    :cond_b
    if-ne v10, v2, :cond_c

    goto :goto_2

    :cond_c
    invoke-static {v14}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v11

    goto :goto_2

    :cond_d
    iget-object v8, v8, LV/p;->h:LV/p;

    goto :goto_1

    :cond_e
    invoke-virtual {v9}, Lu0/D;->s()Lu0/D;

    move-result-object v9

    if-eqz v9, :cond_f

    iget-object v8, v9, Lu0/D;->y:LJ/t;

    if-eqz v8, :cond_f

    iget-object v8, v8, LJ/t;->e:Ljava/lang/Object;

    check-cast v8, Lu0/n0;

    goto/16 :goto_0

    :cond_f
    const/4 v8, 0x0

    goto/16 :goto_0

    :cond_10
    :goto_8
    iget-boolean v4, v4, LE2/s;->d:Z

    if-nez v4, :cond_14

    sget v4, Lp/x;->b:I

    invoke-static {v5}, Lu0/f;->x(Lu0/m;)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    :goto_9
    if-eqz v4, :cond_12

    instance-of v6, v4, Landroid/view/ViewGroup;

    if-eqz v6, :cond_12

    check-cast v4, Landroid/view/ViewGroup;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->shouldDelayChildPressedState()Z

    move-result v6

    if-eqz v6, :cond_11

    move v4, v2

    goto :goto_a

    :cond_11
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    goto :goto_9

    :cond_12
    const/4 v4, 0x0

    :goto_a
    if-eqz v4, :cond_13

    goto :goto_b

    :cond_13
    const/4 v10, 0x0

    goto :goto_c

    :cond_14
    :goto_b
    move v10, v2

    :goto_c
    if-eqz v10, :cond_15

    sget-wide v6, Lp/x;->a:J

    iput v2, v0, Lp/c;->e:I

    invoke-static {v6, v7, v0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_15

    return-object v3

    :cond_15
    :goto_d
    new-instance v2, Ls/k;

    iget-wide v6, v0, Lp/c;->g:J

    invoke-direct {v2, v6, v7}, Ls/k;-><init>(J)V

    iput-object v2, v0, Lp/c;->d:Ls/k;

    iput v1, v0, Lp/c;->e:I

    iget-object v1, v0, Lp/c;->h:Ls/i;

    invoke-virtual {v1, v2, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_16

    return-object v3

    :cond_16
    move-object v1, v2

    :goto_e
    iput-object v1, v5, Lp/j;->C:Ls/k;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :cond_17
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "visitAncestors called on an unattached node"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
