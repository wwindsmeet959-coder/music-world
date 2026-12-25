.class public final LJ/F;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ/F;->e:I

    iput-object p3, p0, LJ/F;->g:Ljava/lang/Object;

    iput-object p4, p0, LJ/F;->h:Ljava/lang/Object;

    iput-object p5, p0, LJ/F;->i:Ljava/lang/Object;

    iput p1, p0, LJ/F;->f:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;ILjava/io/Serializable;I)V
    .locals 0

    .line 2
    iput p5, p0, LJ/F;->e:I

    iput-object p1, p0, LJ/F;->g:Ljava/lang/Object;

    iput-object p2, p0, LJ/F;->h:Ljava/lang/Object;

    iput p3, p0, LJ/F;->f:I

    iput-object p4, p0, LJ/F;->i:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LJ/F;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ls0/P;

    iget-object v0, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v0, Ly/K0;

    iget v2, v0, Ly/K0;->b:I

    iget-object v1, v0, Ly/K0;->d:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly/D0;

    if-eqz v1, :cond_0

    iget-object v1, v1, Ly/D0;->a:LD0/G;

    :goto_0
    move-object v4, v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    iget-object v1, p0, LJ/F;->i:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Ls0/Q;

    iget v6, v7, Ls0/Q;->d:I

    iget-object v1, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v1, Ls0/J;

    iget-object v3, v0, Ly/K0;->c:LJ0/D;

    const/4 v5, 0x0

    invoke-static/range {v1 .. v6}, Ly/X;->j(LP0/b;ILJ0/D;LD0/G;ZI)Lb0/d;

    move-result-object v1

    sget-object v2, Lr/T;->d:Lr/T;

    iget v3, v7, Ls0/Q;->e:I

    iget-object v0, v0, Ly/K0;->a:Ly/B0;

    iget v4, p0, LJ/F;->f:I

    invoke-virtual {v0, v2, v1, v4, v3}, Ly/B0;->a(Lr/T;Lb0/d;II)V

    iget-object v0, v0, Ly/B0;->a:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    neg-float v0, v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {p1, v7, v1, v0}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/P;

    iget-object v0, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v0, Ly/S;

    iget v2, v0, Ly/S;->b:I

    iget-object v1, v0, Ly/S;->d:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly/D0;

    if-eqz v1, :cond_1

    iget-object v1, v1, Ly/D0;->a:LD0/G;

    :goto_2
    move-object v4, v1

    goto :goto_3

    :cond_1
    const/4 v1, 0x0

    goto :goto_2

    :goto_3
    iget-object v1, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v1, Ls0/J;

    invoke-interface {v1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    sget-object v5, LP0/k;->e:LP0/k;

    const/4 v7, 0x0

    if-ne v3, v5, :cond_2

    const/4 v3, 0x1

    move v5, v3

    goto :goto_4

    :cond_2
    move v5, v7

    :goto_4
    iget-object v3, p0, LJ/F;->i:Ljava/lang/Object;

    move-object v8, v3

    check-cast v8, Ls0/Q;

    iget v6, v8, Ls0/Q;->d:I

    iget-object v3, v0, Ly/S;->c:LJ0/D;

    invoke-static/range {v1 .. v6}, Ly/X;->j(LP0/b;ILJ0/D;LD0/G;ZI)Lb0/d;

    move-result-object v1

    sget-object v2, Lr/T;->e:Lr/T;

    iget v3, v8, Ls0/Q;->d:I

    iget-object v0, v0, Ly/S;->a:Ly/B0;

    iget v4, p0, LJ/F;->f:I

    invoke-virtual {v0, v2, v1, v4, v3}, Ly/B0;->a(Lr/T;Lb0/d;II)V

    iget-object v0, v0, Ly/B0;->a:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    neg-float v0, v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {p1, v8, v0, v7}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ls0/P;

    iget-object v0, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v0, [Ls0/Q;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_5
    if-ge v3, v1, :cond_6

    aget-object v5, v0, v3

    add-int/lit8 v6, v4, 0x1

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ls0/Q;->j()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Lt/c0;

    const/4 v9, 0x0

    if-eqz v8, :cond_3

    check-cast v7, Lt/c0;

    goto :goto_6

    :cond_3
    move-object v7, v9

    :goto_6
    iget-object v8, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v8, Lt/e0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v7, :cond_4

    iget-object v9, v7, Lt/c0;->c:Lt/b;

    :cond_4
    iget v7, p0, LJ/F;->f:I

    if-eqz v9, :cond_5

    iget v8, v5, Ls0/Q;->e:I

    sub-int/2addr v7, v8

    sget-object v8, LP0/k;->d:LP0/k;

    invoke-virtual {v9, v7, v8}, Lt/b;->c(ILP0/k;)I

    move-result v7

    goto :goto_7

    :cond_5
    iget v9, v5, Ls0/Q;->e:I

    sub-int/2addr v7, v9

    iget-object v8, v8, Lt/e0;->b:LV/h;

    invoke-virtual {v8, v2, v7}, LV/h;->a(II)I

    move-result v7

    :goto_7
    iget-object v8, p0, LJ/F;->i:Ljava/lang/Object;

    check-cast v8, [I

    aget v4, v8, v4

    invoke-static {p1, v5, v4, v7}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    add-int/lit8 v3, v3, 0x1

    move v4, v6

    goto :goto_5

    :cond_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ls0/d;

    iget-object v0, p0, LJ/F;->i:Ljava/lang/Object;

    check-cast v0, LS/h;

    iget-object v1, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v1, La0/t;

    iget-object v2, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v2, Lb0/d;

    iget v3, p0, LJ/F;->f:I

    invoke-static {v3, v0, v1, v2}, La0/d;->H(ILS/h;La0/t;Lb0/d;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v0, :cond_8

    invoke-interface {p1}, Ls0/d;->a()Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_8

    :cond_7
    const/4 v1, 0x0

    :cond_8
    :goto_8
    return-object v1

    :pswitch_3
    check-cast p1, Ls0/d;

    iget-object v0, p0, LJ/F;->i:Ljava/lang/Object;

    check-cast v0, LS/h;

    iget-object v1, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v1, La0/t;

    iget-object v2, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v2, La0/t;

    iget v3, p0, LJ/F;->f:I

    invoke-static {v1, v2, v3, v0}, La0/d;->I(La0/t;La0/t;ILS/h;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v0, :cond_a

    invoke-interface {p1}, Ls0/d;->a()Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_9

    :cond_9
    const/4 v1, 0x0

    :cond_a
    :goto_9
    return-object v1

    :pswitch_4
    iget-object v0, p0, LJ/F;->g:Ljava/lang/Object;

    check-cast v0, LJ/G;

    if-eq p1, v0, :cond_d

    instance-of v0, p1, LT/y;

    if-eqz v0, :cond_c

    iget-object v0, p0, LJ/F;->h:Ljava/lang/Object;

    check-cast v0, LR/b;

    iget v0, v0, LR/b;->a:I

    iget v1, p0, LJ/F;->f:I

    sub-int/2addr v0, v1

    iget-object v1, p0, LJ/F;->i:Ljava/lang/Object;

    check-cast v1, Ll/x;

    invoke-virtual {v1, p1}, Ll/x;->c(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_b

    iget-object v3, v1, Ll/x;->c:[I

    aget v2, v3, v2

    goto :goto_a

    :cond_b
    const v2, 0x7fffffff

    :goto_a
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v1, v0, p1}, Ll/x;->f(ILjava/lang/Object;)V

    :cond_c
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "A derived state calculation cannot read itself"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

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
