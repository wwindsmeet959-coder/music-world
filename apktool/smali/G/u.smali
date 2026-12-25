.class public final LG/u;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LG/u;->e:I

    iput-object p1, p0, LG/u;->g:Ljava/lang/Object;

    iput-object p2, p0, LG/u;->h:Ljava/lang/Object;

    iput-object p3, p0, LG/u;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lq/b;LV/q;LA/w;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LG/u;->e:I

    .line 2
    iput-object p1, p0, LG/u;->h:Ljava/lang/Object;

    iput-object p2, p0, LG/u;->g:Ljava/lang/Object;

    iput-object p3, p0, LG/u;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LG/u;->e:I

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
    iget-object p2, p0, LG/u;->g:Ljava/lang/Object;

    check-cast p2, Lv0/t;

    iget-object v0, p0, LG/u;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    const/4 v1, 0x0

    iget-object v2, p0, LG/u;->h:Ljava/lang/Object;

    check-cast v2, Lv0/W;

    invoke-static {p2, v2, v0, p1, v1}, Lv0/f0;->a(Lu0/f0;Lv0/W;LR/a;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    iget-object p2, p0, LG/u;->g:Ljava/lang/Object;

    check-cast p2, LE2/t;

    iget v0, p2, LE2/t;->d:F

    sub-float/2addr p1, v0

    iget-object v0, p0, LG/u;->h:Ljava/lang/Object;

    check-cast v0, Lr/w0;

    invoke-virtual {v0, p1}, Lr/w0;->c(F)F

    move-result p1

    invoke-virtual {v0, p1}, Lr/w0;->g(F)J

    move-result-wide v1

    iget-object p1, p0, LG/u;->f:Ljava/lang/Object;

    check-cast p1, Lr/t0;

    iget-object p1, p1, Lr/t0;->a:Lr/w0;

    iget-object v3, p1, Lr/w0;->h:Lr/X;

    const/4 v4, 0x1

    invoke-static {p1, v3, v1, v2, v4}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lr/w0;->f(J)F

    move-result p1

    invoke-virtual {v0, p1}, Lr/w0;->c(F)F

    move-result p1

    iget v0, p2, LE2/t;->d:F

    add-float/2addr v0, p1

    iput v0, p2, LE2/t;->d:F

    sget-object p1, Lq2/y;->a:Lq2/y;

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

    goto :goto_3

    :cond_3
    :goto_2
    new-instance p2, LC/H;

    iget-object v0, p0, LG/u;->f:Ljava/lang/Object;

    check-cast v0, LA/w;

    iget-object v1, p0, LG/u;->h:Ljava/lang/Object;

    check-cast v1, Lq/b;

    const/4 v2, 0x3

    invoke-direct {p2, v0, v1, v2}, LC/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, 0x44f1a924

    invoke-static {v0, p2, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object p2

    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    check-cast v0, LV/q;

    const/16 v2, 0x180

    invoke-static {v1, v0, p2, p1, v2}, Lq/o;->a(Lq/b;LV/q;LR/a;LJ/p;I)V

    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_5

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_a

    :cond_5
    :goto_4
    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p2}, Lt/f0;->c(F)LV/q;

    move-result-object v0

    iget-object p2, p0, LG/u;->g:Ljava/lang/Object;

    check-cast p2, LD2/e;

    const/4 v6, 0x0

    if-eqz p2, :cond_6

    sget p2, LG/y;->c:F

    :goto_5
    move v1, p2

    goto :goto_6

    :cond_6
    int-to-float p2, v6

    goto :goto_5

    :goto_6
    iget-object p2, p0, LG/u;->h:Ljava/lang/Object;

    check-cast p2, LD2/e;

    if-eqz p2, :cond_7

    sget p2, LG/y;->c:F

    :goto_7
    move v3, p2

    goto :goto_8

    :cond_7
    int-to-float p2, v6

    goto :goto_7

    :goto_8
    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object p2

    sget-object v0, LV/b;->d:LV/i;

    invoke-static {v0, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v0

    iget v1, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v2

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v3, Lu0/k;->c:Lu0/j;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v4, p1, LJ/p;->O:Z

    if-eqz v4, :cond_8

    invoke-virtual {p1, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_8
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_9
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, p1, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, p1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v2, p1, LJ/p;->O:Z

    if-nez v2, :cond_9

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    :cond_9
    invoke-static {v1, p1, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/u;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    invoke-virtual {v0, p1, p2}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    :goto_a
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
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

    goto :goto_b

    :cond_b
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_d

    :cond_c
    :goto_b
    sget p2, LG/y;->d:F

    iget-object v0, p0, LG/u;->g:Ljava/lang/Object;

    check-cast v0, LV/q;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, p2, v2}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object p2

    invoke-static {p2}, Landroidx/compose/foundation/layout/a;->w(LV/q;)LV/q;

    move-result-object p2

    iget-object v0, p0, LG/u;->h:Ljava/lang/Object;

    check-cast v0, Lp/C0;

    invoke-static {p2, v0}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object p2

    sget-object v0, Lt/i;->c:Lt/c;

    sget-object v1, LV/b;->p:LV/g;

    const/4 v3, 0x0

    invoke-static {v0, v1, p1, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    iget v1, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v5, p1, LJ/p;->O:Z

    if-eqz v5, :cond_d

    invoke-virtual {p1, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_d
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_c
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, p1, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, p1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p1, LJ/p;->O:Z

    if-nez v3, :cond_e

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    :cond_e
    invoke-static {v1, p1, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object p2, Lt/x;->a:Lt/x;

    const/4 v0, 0x6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LG/u;->f:Ljava/lang/Object;

    check-cast v1, LR/a;

    invoke-virtual {v1, p2, p1, v0}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v2}, LJ/p;->q(Z)V

    :goto_d
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
