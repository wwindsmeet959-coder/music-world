.class public final LC/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/e;LE2/w;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LC/J;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    check-cast p1, Lw2/i;

    iput-object p1, p0, LC/J;->f:Ljava/lang/Object;

    iput-object p2, p0, LC/J;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LC/J;->d:I

    iput-object p1, p0, LC/J;->f:Ljava/lang/Object;

    iput-object p2, p0, LC/J;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LC/J;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ls/h;

    instance-of p2, p1, Ls/f;

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    move p2, v0

    goto :goto_0

    :cond_0
    instance-of p2, p1, Ls/d;

    :goto_0
    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    instance-of v0, p1, Ls/k;

    :goto_1
    iget-object p2, p0, LC/J;->f:Ljava/lang/Object;

    check-cast p2, Ll/y;

    if-eqz v0, :cond_2

    invoke-virtual {p2, p1}, Ll/y;->a(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    instance-of v0, p1, Ls/g;

    if-eqz v0, :cond_3

    check-cast p1, Ls/g;

    iget-object p1, p1, Ls/g;->a:Ls/f;

    invoke-virtual {p2, p1}, Ll/y;->c(Ls/h;)V

    goto :goto_2

    :cond_3
    instance-of v0, p1, Ls/e;

    if-eqz v0, :cond_4

    check-cast p1, Ls/e;

    iget-object p1, p1, Ls/e;->a:Ls/d;

    invoke-virtual {p2, p1}, Ll/y;->c(Ls/h;)V

    goto :goto_2

    :cond_4
    instance-of v0, p1, Ls/l;

    if-eqz v0, :cond_5

    check-cast p1, Ls/l;

    iget-object p1, p1, Ls/l;->a:Ls/k;

    invoke-virtual {p2, p1}, Ll/y;->c(Ls/h;)V

    goto :goto_2

    :cond_5
    instance-of v0, p1, Ls/j;

    if-eqz v0, :cond_6

    check-cast p1, Ls/j;

    iget-object p1, p1, Ls/j;->a:Ls/k;

    invoke-virtual {p2, p1}, Ll/y;->c(Ls/h;)V

    :cond_6
    :goto_2
    iget-object p1, p2, Ll/y;->a:[Ljava/lang/Object;

    iget p2, p2, Ll/y;->b:I

    const/4 v0, 0x0

    move v1, v0

    :goto_3
    iget-object v2, p0, LC/J;->e:Ljava/lang/Object;

    check-cast v2, Ly/c0;

    if-ge v0, p2, :cond_a

    aget-object v3, p1, v0

    check-cast v3, Ls/h;

    instance-of v4, v3, Ls/f;

    if-eqz v4, :cond_7

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v1, v1, 0x2

    goto :goto_4

    :cond_7
    instance-of v4, v3, Ls/d;

    if-eqz v4, :cond_8

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_8
    instance-of v3, v3, Ls/k;

    if-eqz v3, :cond_9

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v1, v1, 0x4

    :cond_9
    :goto_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_a
    iget-object p1, v2, Ly/c0;->a:LJ/g0;

    invoke-virtual {p1, v1}, LJ/g0;->i(I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    instance-of v0, p2, LT2/r;

    if-eqz v0, :cond_b

    move-object v0, p2

    check-cast v0, LT2/r;

    iget v1, v0, LT2/r;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_b

    sub-int/2addr v1, v2

    iput v1, v0, LT2/r;->f:I

    goto :goto_5

    :cond_b
    new-instance v0, LT2/r;

    invoke-direct {v0, p0, p2}, LT2/r;-><init>(LC/J;Lu2/d;)V

    :goto_5
    iget-object p2, v0, LT2/r;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/r;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_d

    if-ne v2, v3, :cond_c

    iget-object p1, v0, LT2/r;->h:Ljava/lang/Object;

    iget-object v0, v0, LT2/r;->d:LC/J;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_6

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, LT2/r;->d:LC/J;

    iput-object p1, v0, LT2/r;->h:Ljava/lang/Object;

    iput v3, v0, LT2/r;->f:I

    iget-object p2, p0, LC/J;->f:Ljava/lang/Object;

    check-cast p2, Lw2/i;

    invoke-interface {p2, p1, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_e

    goto :goto_7

    :cond_e
    move-object v0, p0

    :goto_6
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_f

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_7
    return-object v1

    :cond_f
    iget-object p2, v0, LC/J;->e:Ljava/lang/Object;

    check-cast p2, LE2/w;

    iput-object p1, p2, LE2/w;->d:Ljava/lang/Object;

    new-instance p1, LU2/a;

    invoke-direct {p1, v0}, LU2/a;-><init>(LT2/g;)V

    throw p1

    :pswitch_1
    instance-of v0, p2, LT2/o;

    if-eqz v0, :cond_10

    move-object v0, p2

    check-cast v0, LT2/o;

    iget v1, v0, LT2/o;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_10

    sub-int/2addr v1, v2

    iput v1, v0, LT2/o;->f:I

    goto :goto_8

    :cond_10
    new-instance v0, LT2/o;

    invoke-direct {v0, p0, p2}, LT2/o;-><init>(LC/J;Lu2/d;)V

    :goto_8
    iget-object p2, v0, LT2/o;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/o;->f:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_13

    if-eq v2, v4, :cond_12

    if-ne v2, v3, :cond_11

    iget-object p1, v0, LT2/o;->d:LC/J;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_a

    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    iget-object p1, v0, LT2/o;->h:Ljava/lang/Object;

    iget-object v2, v0, LT2/o;->d:LC/J;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v11, p2

    move-object p2, p1

    move-object p1, v2

    move-object v2, v11

    goto :goto_9

    :cond_13
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, LT2/o;->d:LC/J;

    iput-object p1, v0, LT2/o;->h:Ljava/lang/Object;

    iput v4, v0, LT2/o;->f:I

    iget-object p2, p0, LC/J;->f:Ljava/lang/Object;

    check-cast p2, Lh1/v;

    invoke-virtual {p2, p1, v0}, Lh1/v;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_14

    goto :goto_b

    :cond_14
    move-object v2, p2

    move-object p2, p1

    move-object p1, p0

    :goto_9
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_15

    iget-object v2, p1, LC/J;->e:Ljava/lang/Object;

    check-cast v2, LT2/g;

    iput-object p1, v0, LT2/o;->d:LC/J;

    const/4 v5, 0x0

    iput-object v5, v0, LT2/o;->h:Ljava/lang/Object;

    iput v3, v0, LT2/o;->f:I

    invoke-interface {v2, p2, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_16

    goto :goto_b

    :cond_15
    const/4 v4, 0x0

    :cond_16
    :goto_a
    if-eqz v4, :cond_17

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_b
    return-object v1

    :cond_17
    new-instance p2, LU2/a;

    invoke-direct {p2, p1}, LU2/a;-><init>(LT2/g;)V

    throw p2

    :pswitch_2
    check-cast p1, Ls/h;

    instance-of p2, p1, Ls/m;

    iget-object v0, p0, LC/J;->f:Ljava/lang/Object;

    check-cast v0, LF/y;

    if-eqz p2, :cond_19

    iget-boolean p2, v0, LF/y;->y:Z

    if-eqz p2, :cond_18

    check-cast p1, Ls/m;

    invoke-virtual {v0, p1}, LF/y;->K0(Ls/m;)V

    goto :goto_c

    :cond_18
    iget-object p2, v0, LF/y;->z:Ll/y;

    invoke-virtual {p2, p1}, Ll/y;->a(Ljava/lang/Object;)V

    goto :goto_c

    :cond_19
    iget-object p2, v0, LF/y;->v:LF/F;

    if-nez p2, :cond_1a

    new-instance p2, LF/F;

    iget-object v1, v0, LF/y;->u:LG/k;

    iget-boolean v2, v0, LF/y;->r:Z

    invoke-direct {p2, v1, v2}, LF/F;-><init>(LD2/a;Z)V

    invoke-static {v0}, Lu0/f;->n(Lu0/o;)V

    iput-object p2, v0, LF/y;->v:LF/F;

    :cond_1a
    iget-object v0, p0, LC/J;->e:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    invoke-virtual {p2, p1, v0}, LF/F;->c(Ls/h;LQ2/w;)V

    :goto_c
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Ls/h;

    instance-of p2, p1, Ls/k;

    iget-object v0, p0, LC/J;->f:Ljava/lang/Object;

    check-cast v0, LF/a;

    if-eqz p2, :cond_1c

    move-object v2, p1

    check-cast v2, Ls/k;

    iget-object p1, v0, LF/a;->k:LF/r;

    if-eqz p1, :cond_1b

    goto :goto_d

    :cond_1b
    iget-object p1, v0, LF/a;->j:Landroid/view/ViewGroup;

    invoke-static {p1}, LF/C;->a(Landroid/view/ViewGroup;)LF/r;

    move-result-object p1

    iput-object p1, v0, LF/a;->k:LF/r;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_d
    invoke-virtual {p1, v0}, LF/r;->a(LF/s;)LF/u;

    move-result-object p1

    iget-wide v4, v0, LF/a;->n:J

    iget v6, v0, LF/a;->o:I

    iget-object p2, v0, LF/a;->h:LJ/c0;

    invoke-interface {p2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc0/u;

    iget-wide v7, p2, Lc0/u;->a:J

    iget-object p2, v0, LF/a;->i:LJ/c0;

    invoke-interface {p2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LF/h;

    iget v9, p2, LF/h;->d:F

    iget-object v10, v0, LF/a;->p:LA/z;

    iget-boolean v3, v0, LF/a;->f:Z

    move-object v1, p1

    invoke-virtual/range {v1 .. v10}, LF/u;->b(Ls/k;ZJIJFLD2/a;)V

    iget-object p2, v0, LF/a;->l:LJ/j0;

    invoke-virtual {p2, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_e

    :cond_1c
    instance-of p2, p1, Ls/l;

    if-eqz p2, :cond_1d

    check-cast p1, Ls/l;

    iget-object p1, p1, Ls/l;->a:Ls/k;

    iget-object p1, v0, LF/a;->l:LJ/j0;

    invoke-virtual {p1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LF/u;

    if-eqz p1, :cond_1f

    invoke-virtual {p1}, LF/u;->d()V

    goto :goto_e

    :cond_1d
    instance-of p2, p1, Ls/j;

    if-eqz p2, :cond_1e

    check-cast p1, Ls/j;

    iget-object p1, p1, Ls/j;->a:Ls/k;

    iget-object p1, v0, LF/a;->l:LJ/j0;

    invoke-virtual {p1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LF/u;

    if-eqz p1, :cond_1f

    invoke-virtual {p1}, LF/u;->d()V

    goto :goto_e

    :cond_1e
    iget-object p2, v0, LF/a;->e:LF/F;

    iget-object v0, p0, LC/J;->e:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    invoke-virtual {p2, p1, v0}, LF/F;->c(Ls/h;LQ2/w;)V

    :cond_1f
    :goto_e
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, LC/J;->f:Ljava/lang/Object;

    check-cast p1, Lo/d;

    invoke-virtual {p1}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-static {v2, v3}, La/a;->t0(J)Z

    move-result v2

    sget-object v3, Lq2/y;->a:Lq2/y;

    if-eqz v2, :cond_21

    invoke-static {v0, v1}, La/a;->t0(J)Z

    move-result v2

    if-eqz v2, :cond_21

    invoke-virtual {p1}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v4, v2, Lb0/c;->a:J

    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v4

    cmpg-float v2, v2, v4

    if-nez v2, :cond_20

    goto :goto_f

    :cond_20
    new-instance p2, LC/I;

    const/4 v2, 0x0

    invoke-direct {p2, p1, v0, v1, v2}, LC/I;-><init>(Lo/d;JLu2/d;)V

    iget-object p1, p0, LC/J;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    const/4 v0, 0x3

    invoke-static {p1, v2, v2, p2, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_10

    :cond_21
    :goto_f
    new-instance v2, Lb0/c;

    invoke-direct {v2, v0, v1}, Lb0/c;-><init>(J)V

    invoke-virtual {p1, v2, p2}, Lo/d;->e(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_22

    move-object v3, p1

    :cond_22
    :goto_10
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
