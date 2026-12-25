.class public final LG/o;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LR/a;Lt/t;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LG/o;->e:I

    .line 1
    iput-object p1, p0, LG/o;->g:Ljava/lang/Object;

    iput-object p2, p0, LG/o;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, LG/o;->e:I

    iput-object p1, p0, LG/o;->f:Ljava/lang/Object;

    iput-object p2, p0, LG/o;->g:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LG/o;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    const p2, -0x2f7337b1

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    const/4 p2, 0x0

    new-array v1, p2, [Ljava/lang/Object;

    sget-object v2, LS/i;->d:LA/A;

    sget-object v3, LS/j;->f:LS/j;

    const/16 v5, 0xc00

    const/4 v6, 0x4

    move-object v4, p1

    invoke-static/range {v1 .. v6}, Lp3/l;->Z([Ljava/lang/Object;LA/A;LD2/a;LJ/p;II)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LS/i;

    sget-object v1, LS/m;->a:LJ/Y0;

    invoke-virtual {p1, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LS/k;

    iput-object v1, v0, LS/i;->c:LS/k;

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    iget-object v1, p0, LG/o;->f:Ljava/lang/Object;

    check-cast v1, Lv/N;

    iget-object v2, v1, Lv/N;->b:LJ/j0;

    invoke-virtual {v2, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v0, LR/a;

    invoke-virtual {v0, v1, p1, p2}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/a0;

    check-cast p2, LP0/a;

    iget-wide v0, p2, LP0/a;->a:J

    new-instance p2, Lv/y;

    iget-object v2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast v2, Lv/v;

    invoke-direct {p2, v2, p1}, Lv/y;-><init>(Lv/v;Ls0/a0;)V

    new-instance p1, LP0/a;

    invoke-direct {p1, v0, v1}, LP0/a;-><init>(J)V

    iget-object v0, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v0, LD2/e;

    invoke-interface {v0, p2, p1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls0/I;

    return-object p1

    :pswitch_1
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_3

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_3
    :goto_2
    iget-object p2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast p2, Lv/v;

    iget-object v0, p2, Lv/v;->b:LF/v;

    invoke-virtual {v0}, LF/v;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu/i;

    iget-object v1, p0, LG/o;->g:Ljava/lang/Object;

    move-object v6, v1

    check-cast v6, Lv/u;

    iget v1, v6, Lv/u;->c:I

    invoke-virtual {v0}, Lu/i;->c()I

    move-result v2

    iget-object v7, v6, Lv/u;->a:Ljava/lang/Object;

    const/4 v3, -0x1

    if-ge v1, v2, :cond_5

    invoke-virtual {v0, v1}, Lu/i;->d(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_4

    :cond_4
    :goto_3
    move v2, v1

    goto :goto_5

    :cond_5
    :goto_4
    iget-object v1, v0, Lu/i;->d:LC/l;

    invoke-virtual {v1, v7}, LC/l;->b(Ljava/lang/Object;)I

    move-result v1

    if-eq v1, v3, :cond_4

    iput v1, v6, Lv/u;->c:I

    goto :goto_3

    :goto_5
    const/4 v8, 0x0

    if-eq v2, v3, :cond_6

    const v1, -0x275e1e87

    invoke-virtual {p1, v1}, LJ/p;->V(I)V

    iget-object v1, p2, Lv/v;->a:LS/c;

    const/4 v5, 0x0

    move-object v3, v7

    move-object v4, p1

    invoke-static/range {v0 .. v5}, Lr2/x;->b(Lu/i;Ljava/lang/Object;ILjava/lang/Object;LJ/p;I)V

    invoke-virtual {p1, v8}, LJ/p;->q(Z)V

    goto :goto_6

    :cond_6
    const p2, -0x275af3af

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    invoke-virtual {p1, v8}, LJ/p;->q(Z)V

    :goto_6
    invoke-virtual {p1, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_7

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_8

    :cond_7
    new-instance v0, Ls0/A;

    const/4 p2, 0x3

    invoke-direct {v0, p2, v6}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v0, LD2/c;

    invoke-static {v7, v0, p1}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    :goto_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ls0/a0;

    check-cast p2, LP0/a;

    iget-wide v0, p2, LP0/a;->a:J

    new-instance p2, Lt/t;

    invoke-direct {p2, p1, v0, v1}, Lt/t;-><init>(Ls0/a0;J)V

    sget-object v2, Lq2/y;->a:Lq2/y;

    new-instance v3, LG/o;

    iget-object v4, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v4, LR/a;

    invoke-direct {v3, v4, p2}, LG/o;-><init>(LR/a;Lt/t;)V

    new-instance p2, LR/a;

    const v4, -0x73eea2c7

    const/4 v5, 0x1

    invoke-direct {p2, v4, v5, v3}, LR/a;-><init>(IZLq2/e;)V

    invoke-interface {p1, v2, p2}, Ls0/a0;->m(Ljava/lang/Object;LD2/e;)Ljava/util/List;

    move-result-object p2

    iget-object v2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast v2, Ls0/H;

    invoke-interface {v2, p1, p2, v0, v1}, Ls0/H;->e(Ls0/J;Ljava/util/List;J)Ls0/I;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_a

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_9

    goto :goto_8

    :cond_9
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_9

    :cond_a
    :goto_8
    const/4 p2, 0x0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LG/o;->f:Ljava/lang/Object;

    check-cast v1, Lt/t;

    invoke-virtual {v0, v1, p1, p2}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_9
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_c

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_b

    goto :goto_a

    :cond_b
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_c
    :goto_a
    iget-object p2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast p2, Ls0/u;

    iget-object p2, p2, Ls0/u;->f:LJ/j0;

    invoke-virtual {p2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {p1, p2}, LJ/p;->Y(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LJ/p;->h(Z)Z

    move-result p2

    const v1, -0x33d6b053    # -4.4383924E7f

    invoke-virtual {p1, v1}, LJ/p;->V(I)V

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v0, LD2/e;

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    :cond_d
    iget v0, p1, LJ/p;->k:I

    if-nez v0, :cond_e

    const/4 v0, 0x1

    goto :goto_b

    :cond_e
    move v0, v1

    :goto_b
    if-eqz v0, :cond_12

    iget-boolean v0, p1, LJ/p;->O:Z

    if-nez v0, :cond_10

    if-nez p2, :cond_f

    invoke-virtual {p1}, LJ/p;->P()V

    goto :goto_c

    :cond_f
    iget-object p2, p1, LJ/p;->F:LJ/E0;

    iget v0, p2, LJ/E0;->g:I

    iget p2, p2, LJ/E0;->h:I

    iget-object v2, p1, LJ/p;->L:LK/b;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, v1}, LK/b;->d(Z)V

    iget-object v2, v2, LK/b;->b:LK/a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LK/f;->c:LK/f;

    iget-object v2, v2, LK/a;->p:LK/D;

    invoke-virtual {v2, v3}, LK/D;->i0(LK/C;)V

    iget-object v2, p1, LJ/p;->r:Ljava/util/ArrayList;

    invoke-static {v2, v0, p2}, LJ/d;->t(Ljava/util/ArrayList;II)V

    iget-object p2, p1, LJ/p;->F:LJ/E0;

    invoke-virtual {p2}, LJ/E0;->m()V

    :cond_10
    :goto_c
    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    iget-boolean p2, p1, LJ/p;->x:Z

    if-eqz p2, :cond_11

    iget-object p2, p1, LJ/p;->F:LJ/E0;

    iget p2, p2, LJ/E0;->i:I

    iget v0, p1, LJ/p;->y:I

    if-ne p2, v0, :cond_11

    const/4 p2, -0x1

    iput p2, p1, LJ/p;->y:I

    iput-boolean v1, p1, LJ/p;->x:Z

    :cond_11
    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    :goto_d
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_12
    const-string p1, "No nodes can be emitted before calling dactivateToEndGroup"

    invoke-static {p1}, LJ/d;->y(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :pswitch_5
    check-cast p1, Lo0/s;

    check-cast p2, Lb0/c;

    iget-wide v0, p2, Lb0/c;->a:J

    iget-object p2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast p2, Lp0/c;

    invoke-static {p2, p1}, Ld1/L;->b(Lp0/c;Lo0/s;)V

    iget-object p1, p0, LG/o;->g:Ljava/lang/Object;

    check-cast p1, Lr/n0;

    iget-object p1, p1, Lr/n0;->w:LS2/e;

    if-eqz p1, :cond_13

    new-instance p2, Lr/s;

    invoke-direct {p2, v0, v1}, Lr/s;-><init>(J)V

    invoke-interface {p1, p2}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_13
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_15

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_14

    goto :goto_e

    :cond_14
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_11

    :cond_15
    :goto_e
    sget-object p2, LV/n;->a:LV/n;

    sget-object v0, LS0/e;->h:LS0/e;

    invoke-static {p2, v0}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object p2

    iget-object v0, p0, LG/o;->f:Ljava/lang/Object;

    check-cast v0, LS0/t;

    invoke-virtual {p1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_16

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v2, v1, :cond_17

    :cond_16
    new-instance v2, LS0/g;

    const/4 v1, 0x1

    invoke-direct {v2, v0, v1}, LS0/g;-><init>(LS0/t;I)V

    invoke-virtual {p1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v2, LD2/c;

    invoke-static {p2, v2}, Landroidx/compose/ui/layout/a;->c(LV/q;LD2/c;)LV/q;

    move-result-object p2

    invoke-virtual {v0}, LS0/t;->getCanCalculatePosition()Z

    move-result v0

    if-eqz v0, :cond_18

    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_f

    :cond_18
    const/4 v0, 0x0

    :goto_f
    invoke-static {p2, v0}, Lp3/l;->p(LV/q;F)LV/q;

    move-result-object p2

    new-instance v0, LG/c;

    iget-object v1, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LG/c;-><init>(LJ/c0;I)V

    const v1, 0x24266c85

    invoke-static {v1, v0, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    sget-object v1, LS0/j;->a:LS0/j;

    iget v2, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v5, p1, LJ/p;->O:Z

    if-eqz v5, :cond_19

    invoke-virtual {p1, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_19
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_10
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, p1, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, p1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p1, LJ/p;->O:Z

    if-nez v3, :cond_1a

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1b

    :cond_1a
    invoke-static {v2, p1, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 p2, 0x6

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    :goto_11
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1d

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_1c

    goto :goto_12

    :cond_1c
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_13

    :cond_1d
    :goto_12
    iget-object p2, p0, LG/o;->f:Ljava/lang/Object;

    check-cast p2, LG/N;

    iget-object p2, p2, LG/N;->j:LD0/J;

    iget-object v0, p0, LG/o;->g:Ljava/lang/Object;

    check-cast v0, LR/a;

    const/4 v1, 0x0

    invoke-static {p2, v0, p1, v1}, LG/M;->a(LD0/J;LR/a;LJ/p;I)V

    :goto_13
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
