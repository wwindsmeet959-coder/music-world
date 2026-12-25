.class public final Ls0/A;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Ls0/A;->e:I

    iput-object p2, p0, Ls0/A;->f:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Ls0/A;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Ly/B0;

    iget-object v1, v0, Ly/B0;->a:LJ/f0;

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v1

    add-float/2addr v1, p1

    iget-object v2, v0, Ly/B0;->b:LJ/f0;

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result v3

    cmpl-float v3, v1, v3

    iget-object v0, v0, Ly/B0;->a:LJ/f0;

    if-lez v3, :cond_0

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result p1

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v1

    sub-float/2addr p1, v1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-gez v1, :cond_1

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result p1

    neg-float p1, p1

    :cond_1
    :goto_0
    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v1

    add-float/2addr v1, p1

    invoke-virtual {v0, v1}, LJ/f0;->i(F)V

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lc0/D;

    iget-object p1, p1, Lc0/D;->a:[F

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Ls0/r;

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {v0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v1

    invoke-interface {v1, v0, p1}, Ls0/r;->k0(Ls0/r;[F)V

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, LB0/i;

    sget-object v0, LC/E;->c:LB0/t;

    new-instance v7, LC/D;

    sget-object v2, Ly/O;->d:Ly/O;

    iget-object v1, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v1, LC/n;

    invoke-interface {v1}, LC/n;->a()J

    move-result-wide v3

    const/4 v5, 0x2

    const/4 v6, 0x1

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LC/D;-><init>(Ly/O;JIZ)V

    invoke-virtual {p1, v0, v7}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Lc0/r;

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, LD0/a;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LD0/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, LJ0/p;

    iget-object v0, p1, LJ0/p;->b:LA/K;

    if-eqz v0, :cond_3

    invoke-virtual {p1, v0}, LJ0/p;->a(LA/K;)V

    const/4 v0, 0x0

    iput-object v0, p1, LJ0/p;->b:LA/K;

    :cond_3
    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Lv0/q0;

    iget-object v1, v0, Lv0/q0;->d:LL/d;

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_6

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_4
    aget-object v4, v1, v3

    check-cast v4, Ljava/lang/ref/WeakReference;

    invoke-static {v4, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_1

    :cond_5
    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_4

    :cond_6
    const/4 v3, -0x1

    :goto_1
    iget-object p1, v0, Lv0/q0;->d:LL/d;

    if-ltz v3, :cond_7

    invoke-virtual {p1, v3}, LL/d;->o(I)Ljava/lang/Object;

    :cond_7
    invoke-virtual {p1}, LL/d;->l()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, v0, Lv0/q0;->b:Lp/K;

    invoke-virtual {p1}, Lp/K;->a()Ljava/lang/Object;

    :cond_8
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Le0/d;

    invoke-interface {p1}, Le0/d;->I()LI0/h;

    move-result-object v0

    invoke-virtual {v0}, LI0/h;->j()Lc0/r;

    move-result-object v0

    iget-object v1, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v1, Lv0/o0;

    iget-object v1, v1, Lv0/o0;->g:LD0/a;

    if-eqz v1, :cond_9

    invoke-interface {p1}, Le0/d;->I()LI0/h;

    move-result-object p1

    iget-object p1, p1, LI0/h;->f:Ljava/lang/Object;

    check-cast p1, Lf0/b;

    invoke-virtual {v1, v0, p1}, LD0/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    sget-object p1, Lv0/n0;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-eqz p1, :cond_a

    iget-object p1, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast p1, LS2/e;

    invoke-interface {p1, v0}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    return-object v0

    :pswitch_6
    check-cast p1, LJ/J;

    new-instance p1, LS0/b;

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Lv0/i0;

    const/4 v1, 0x7

    invoke-direct {p1, v1, v0}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    :pswitch_7
    check-cast p1, LJ/J;

    new-instance p1, LS0/b;

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Lv/A;

    const/4 v1, 0x6

    invoke-direct {p1, v1, v0}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    :pswitch_8
    check-cast p1, LJ/J;

    new-instance p1, LS0/b;

    iget-object v0, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v0, Lv/u;

    const/4 v1, 0x4

    invoke-direct {p1, v1, v0}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    :pswitch_9
    check-cast p1, Lu0/a;

    invoke-interface {p1}, Lu0/a;->K()Z

    move-result v0

    if-nez v0, :cond_b

    goto/16 :goto_5

    :cond_b
    invoke-interface {p1}, Lu0/a;->l()Lu0/E;

    move-result-object v0

    iget-boolean v0, v0, Lu0/E;->b:Z

    if-eqz v0, :cond_c

    invoke-interface {p1}, Lu0/a;->H()V

    :cond_c
    invoke-interface {p1}, Lu0/a;->l()Lu0/E;

    move-result-object v0

    iget-object v0, v0, Lu0/E;->g:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    iget-object v2, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v2, Lu0/E;

    if-eqz v1, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/n;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-interface {p1}, Lu0/a;->v()Lu0/t;

    move-result-object v4

    invoke-static {v2, v3, v1, v4}, Lu0/E;->a(Lu0/E;Ls0/n;ILu0/Z;)V

    goto :goto_2

    :cond_d
    invoke-interface {p1}, Lu0/a;->v()Lu0/t;

    move-result-object p1

    iget-object p1, p1, Lu0/Z;->q:Lu0/Z;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_3
    iget-object v0, v2, Lu0/E;->a:Ls0/Q;

    invoke-interface {v0}, Lu0/a;->v()Lu0/t;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {v2, p1}, Lu0/E;->b(Lu0/Z;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls0/n;

    invoke-virtual {v2, p1, v1}, Lu0/E;->c(Lu0/Z;Ls0/n;)I

    move-result v3

    invoke-static {v2, v1, v3, p1}, Lu0/E;->a(Lu0/E;Ls0/n;ILu0/Z;)V

    goto :goto_4

    :cond_e
    iget-object p1, p1, Lu0/Z;->q:Lu0/Z;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_3

    :cond_f
    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    neg-float p1, p1

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    iget-object v2, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v2, Lu/w;

    if-gez v1, :cond_10

    invoke-virtual {v2}, Lu/w;->d()Z

    move-result v1

    if-eqz v1, :cond_11

    :cond_10
    cmpl-float v1, p1, v0

    if-lez v1, :cond_12

    invoke-virtual {v2}, Lu/w;->a()Z

    move-result v1

    if-nez v1, :cond_12

    :cond_11
    move p1, v0

    goto :goto_7

    :cond_12
    iget v1, v2, Lu/w;->h:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v3, 0x3f000000    # 0.5f

    cmpg-float v1, v1, v3

    if-gtz v1, :cond_18

    iget v1, v2, Lu/w;->h:F

    add-float/2addr v1, p1

    iput v1, v2, Lu/w;->h:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    cmpl-float v1, v1, v3

    if-lez v1, :cond_16

    iget-object v1, v2, Lu/w;->f:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/o;

    iget v4, v2, Lu/w;->h:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v5

    iget-object v6, v2, Lu/w;->c:Lu/o;

    iget-boolean v7, v2, Lu/w;->b:Z

    const/4 v8, 0x1

    xor-int/2addr v7, v8

    invoke-virtual {v1, v5, v7}, Lu/o;->a(IZ)Z

    move-result v7

    if-eqz v7, :cond_13

    if-eqz v6, :cond_13

    invoke-virtual {v6, v5, v8}, Lu/o;->a(IZ)Z

    move-result v7

    :cond_13
    if-eqz v7, :cond_14

    iget-boolean v5, v2, Lu/w;->b:Z

    invoke-virtual {v2, v1, v5, v8}, Lu/w;->f(Lu/o;ZZ)V

    sget-object v5, Lq2/y;->a:Lq2/y;

    iget-object v6, v2, Lu/w;->v:LJ/c0;

    invoke-interface {v6, v5}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget v5, v2, Lu/w;->h:F

    sub-float/2addr v4, v5

    invoke-virtual {v2, v4, v1}, Lu/w;->h(FLu/o;)V

    goto :goto_6

    :cond_14
    iget-object v1, v2, Lu/w;->k:Lu0/D;

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Lu0/D;->k()V

    :cond_15
    iget v1, v2, Lu/w;->h:F

    sub-float/2addr v4, v1

    invoke-virtual {v2}, Lu/w;->g()Lu/o;

    move-result-object v1

    invoke-virtual {v2, v4, v1}, Lu/w;->h(FLu/o;)V

    :cond_16
    :goto_6
    iget v1, v2, Lu/w;->h:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    cmpg-float v1, v1, v3

    if-gtz v1, :cond_17

    goto :goto_7

    :cond_17
    iget v1, v2, Lu/w;->h:F

    sub-float/2addr p1, v1

    iput v0, v2, Lu/w;->h:F

    :goto_7
    neg-float p1, p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :cond_18
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "entered drag with non-zero pending scroll: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v2, Lu/w;->h:F

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_b
    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls0/X;

    iget-object v1, p0, Ls0/A;->f:Ljava/lang/Object;

    check-cast v1, Ls0/D;

    iget-object v2, v1, Ls0/D;->p:LL/d;

    invoke-virtual {v2, v0}, LL/d;->k(Ljava/lang/Object;)I

    move-result v0

    if-ltz v0, :cond_1a

    iget v1, v1, Ls0/D;->h:I

    if-lt v0, v1, :cond_19

    goto :goto_8

    :cond_19
    const/4 p1, 0x0

    goto :goto_9

    :cond_1a
    :goto_8
    invoke-interface {p1}, Ls0/X;->a()V

    const/4 p1, 0x1

    :goto_9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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
