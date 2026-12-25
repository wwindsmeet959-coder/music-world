.class public final LC/H;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/c;Ls/i;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LC/H;->e:I

    .line 1
    iput-object p1, p0, LC/H;->g:Ljava/lang/Object;

    iput-object p2, p0, LC/H;->f:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, LC/H;->e:I

    iput-object p1, p0, LC/H;->f:Ljava/lang/Object;

    iput-object p2, p0, LC/H;->g:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LC/H;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p1, -0x620472b

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne p1, p3, :cond_0

    invoke-static {p2}, LJ/d;->B(LJ/p;)LV2/c;

    move-result-object p1

    new-instance v0, LJ/y;

    invoke-direct {v0, p1}, LJ/y;-><init>(LV2/c;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object p1, v0

    :cond_0
    check-cast p1, LJ/y;

    iget-object v1, p1, LJ/y;->d:LV2/c;

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, p3, :cond_1

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 v0, 0x0

    invoke-static {v0, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    move-object v2, p1

    check-cast v2, LJ/c0;

    iget-object p1, p0, LC/H;->g:Ljava/lang/Object;

    check-cast p1, LD2/c;

    invoke-static {p1, p2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v4

    iget-object p1, p0, LC/H;->f:Ljava/lang/Object;

    check-cast p1, Ls/i;

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_2

    if-ne v3, p3, :cond_3

    :cond_2
    new-instance v3, Lv/M;

    const/16 v0, 0xb

    invoke-direct {v3, v2, p1, v0}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, LD2/c;

    invoke-static {p1, v3, p2}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    sget-object v6, LV/n;->a:LV/n;

    invoke-virtual {p2, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_4

    if-ne v3, p3, :cond_5

    :cond_4
    new-instance p3, Ly/w0;

    const/4 v5, 0x0

    iget-object v0, p0, LC/H;->f:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ls/i;

    move-object v0, p3

    invoke-direct/range {v0 .. v5}, Ly/w0;-><init>(LV2/c;LJ/c0;Ls/i;LJ/c0;Lu2/d;)V

    invoke-virtual {p2, p3}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v3, p3

    :cond_5
    check-cast v3, LD2/e;

    invoke-static {v6, p1, v3}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1

    :pswitch_0
    check-cast p1, Lo0/s;

    check-cast p2, Lo0/s;

    check-cast p3, Lb0/c;

    iget-wide v0, p3, Lb0/c;->a:J

    iget-object p3, p0, LC/H;->f:Ljava/lang/Object;

    check-cast p3, Lr/n0;

    iget-object v2, p3, Lr/n0;->t:Lr/e;

    invoke-virtual {v2, p1}, Lr/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_8

    iget-boolean v2, p3, Lr/n0;->y:Z

    if-nez v2, :cond_7

    iget-object v2, p3, Lr/n0;->w:LS2/e;

    const/4 v3, 0x0

    if-nez v2, :cond_6

    const v2, 0x7fffffff

    const/4 v4, 0x6

    invoke-static {v2, v4, v3}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v2

    iput-object v2, p3, Lr/n0;->w:LS2/e;

    :cond_6
    const/4 v2, 0x1

    iput-boolean v2, p3, Lr/n0;->y:Z

    invoke-virtual {p3}, LV/p;->w0()LQ2/w;

    move-result-object v2

    new-instance v4, Lr/N;

    invoke-direct {v4, p3, v3}, Lr/N;-><init>(Lr/n0;Lu2/d;)V

    const/4 v5, 0x3

    invoke-static {v2, v3, v3, v4, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_7
    iget-object v2, p0, LC/H;->g:Ljava/lang/Object;

    check-cast v2, Lp0/c;

    invoke-static {v2, p1}, Ld1/L;->b(Lp0/c;Lo0/s;)V

    iget-wide p1, p2, Lo0/s;->c:J

    invoke-static {p1, p2, v0, v1}, Lb0/c;->g(JJ)J

    move-result-wide p1

    iget-object p3, p3, Lr/n0;->w:LS2/e;

    if-eqz p3, :cond_8

    new-instance v0, Lr/t;

    invoke-direct {v0, p1, p2}, Lr/t;-><init>(J)V

    invoke-interface {p3, v0}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lt/x;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_a

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_0

    :cond_9
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_1

    :cond_a
    :goto_0
    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne p1, p3, :cond_b

    new-instance p1, Lq/i;

    invoke-direct {p1}, Lq/i;-><init>()V

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast p1, Lq/i;

    iget-object p3, p1, Lq/i;->a:LT/t;

    invoke-virtual {p3}, LT/t;->clear()V

    iget-object p3, p0, LC/H;->f:Ljava/lang/Object;

    check-cast p3, LA/w;

    invoke-virtual {p3, p1}, LA/w;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p3, 0x0

    iget-object v0, p0, LC/H;->g:Ljava/lang/Object;

    check-cast v0, Lq/b;

    invoke-virtual {p1, v0, p2, p3}, Lq/i;->a(Lq/b;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p1, -0x15193045

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LC/H;->f:Ljava/lang/Object;

    check-cast p1, Lp/Z;

    iget-object p3, p0, LC/H;->g:Ljava/lang/Object;

    check-cast p3, Ls/i;

    invoke-interface {p1, p3, p2}, Lp/Z;->a(Ls/i;LJ/p;)Lp/a0;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_c

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne v0, p3, :cond_d

    :cond_c
    new-instance v0, Lp/c0;

    invoke-direct {v0, p1}, Lp/c0;-><init>(Lp/a0;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v0, Lp/c0;

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    return-object v0

    :pswitch_3
    check-cast p1, LD0/B;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    new-instance v0, LG0/b;

    iget-object v1, p1, LD0/B;->f:LI0/l;

    iget-object v2, p1, LD0/B;->c:LI0/y;

    if-nez v2, :cond_e

    sget-object v2, LI0/y;->h:LI0/y;

    :cond_e
    iget-object v3, p1, LD0/B;->d:LI0/s;

    if-eqz v3, :cond_f

    iget v3, v3, LI0/s;->a:I

    goto :goto_2

    :cond_f
    const/4 v3, 0x0

    :goto_2
    iget-object p1, p1, LD0/B;->e:LI0/t;

    if-eqz p1, :cond_10

    iget p1, p1, LI0/t;->a:I

    goto :goto_3

    :cond_10
    const/4 p1, 0x1

    :goto_3
    iget-object v4, p0, LC/H;->g:Ljava/lang/Object;

    check-cast v4, LL0/c;

    iget-object v4, v4, LL0/c;->f:Ljava/lang/Object;

    check-cast v4, LL0/d;

    iget-object v5, v4, LL0/d;->h:LI0/k;

    check-cast v5, LI0/m;

    invoke-virtual {v5, v1, v2, v3, p1}, LI0/m;->b(LI0/l;LI0/y;II)LI0/M;

    move-result-object p1

    instance-of v1, p1, LI0/L;

    const-string v2, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v1, :cond_11

    new-instance v1, LI0/h;

    iget-object v3, v4, LL0/d;->m:LI0/h;

    invoke-direct {v1, p1, v3}, LI0/h;-><init>(LI0/M;LI0/h;)V

    iput-object v1, v4, LL0/d;->m:LI0/h;

    iget-object p1, v1, LI0/h;->g:Ljava/lang/Object;

    invoke-static {v2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/graphics/Typeface;

    goto :goto_4

    :cond_11
    check-cast p1, LI0/L;

    iget-object p1, p1, LI0/L;->d:Ljava/lang/Object;

    invoke-static {v2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/graphics/Typeface;

    :goto_4
    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, LG0/b;-><init>(ILjava/lang/Object;)V

    const/16 p1, 0x21

    iget-object v1, p0, LC/H;->f:Ljava/lang/Object;

    check-cast v1, Landroid/text/Spannable;

    invoke-interface {v1, v0, p2, p3, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p1, 0x2d4acc1b

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne p1, p3, :cond_12

    iget-object p1, p0, LC/H;->f:Ljava/lang/Object;

    check-cast p1, LD2/a;

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast p1, LJ/X0;

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p3, :cond_13

    new-instance v0, Lo/d;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb0/c;

    iget-wide v1, v1, Lb0/c;->a:J

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    new-instance v1, Lb0/c;

    sget-wide v4, LC/L;->c:J

    invoke-direct {v1, v4, v5}, Lb0/c;-><init>(J)V

    sget-object v2, LC/L;->b:Lo/n0;

    const/16 v4, 0x8

    invoke-direct {v0, v3, v2, v1, v4}, Lo/d;-><init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;I)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    check-cast v0, Lo/d;

    sget-object v1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p2, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_14

    if-ne v3, p3, :cond_15

    :cond_14
    new-instance v3, LC/K;

    const/4 v2, 0x0

    invoke-direct {v3, p1, v0, v2}, LC/K;-><init>(LJ/X0;Lo/d;Lu2/d;)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, LD2/e;

    invoke-static {v3, p2, v1}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object p1, v0, Lo/d;->c:Lo/m;

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_16

    if-ne v1, p3, :cond_17

    :cond_16
    new-instance v1, LC/G;

    const/4 p3, 0x0

    invoke-direct {v1, p3, p1}, LC/G;-><init>(ILo/m;)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v1, LD2/a;

    iget-object p1, p0, LC/H;->g:Ljava/lang/Object;

    check-cast p1, LD2/c;

    invoke-interface {p1, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV/q;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
