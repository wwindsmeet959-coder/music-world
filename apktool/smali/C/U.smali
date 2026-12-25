.class public final LC/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly/m0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LC/X;


# direct methods
.method public synthetic constructor <init>(LC/X;I)V
    .locals 0

    iput p2, p0, LC/U;->a:I

    iput-object p1, p0, LC/U;->b:LC/X;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final f()V
    .locals 0

    return-void
.end method

.method private final g()V
    .locals 0

    return-void
.end method

.method private final h()V
    .locals 0

    return-void
.end method

.method private final j()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, LC/U;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LC/U;->i()V

    return-void

    :pswitch_0
    iget-object v0, p0, LC/U;->b:LC/X;

    iget-object v1, v0, LC/X;->o:LJ/j0;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, v0, LC/X;->p:LJ/j0;

    invoke-virtual {v0, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()V
    .locals 3

    iget v0, p0, LC/U;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, LC/U;->b:LC/X;

    iget-object v1, v0, LC/X;->o:LJ/j0;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, v0, LC/X;->p:LJ/j0;

    invoke-virtual {v0, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(J)V
    .locals 13

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget v4, p0, LC/U;->a:I

    packed-switch v4, :pswitch_data_0

    iget-object v4, p0, LC/U;->b:LC/X;

    invoke-virtual {v4}, LC/X;->h()Z

    move-result v5

    if-eqz v5, :cond_5

    iget-object v5, v4, LC/X;->o:LJ/j0;

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ly/O;

    if-eqz v6, :cond_0

    goto/16 :goto_1

    :cond_0
    sget-object v6, Ly/O;->f:Ly/O;

    invoke-virtual {v5, v6}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v5, -0x1

    iput v5, v4, LC/X;->q:I

    invoke-virtual {v4}, LC/X;->k()V

    iget-object v5, v4, LC/X;->d:Ly/b0;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ly/b0;->d()Ly/D0;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-virtual {v5, p1, p2}, Ly/D0;->c(J)Z

    move-result v5

    if-ne v5, v3, :cond_2

    invoke-virtual {v4}, LC/X;->j()LJ0/w;

    move-result-object v3

    iget-object v3, v3, LJ0/w;->a:LD0/g;

    iget-object v3, v3, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v2}, LC/X;->f(Z)V

    invoke-virtual {v4}, LC/X;->j()LJ0/w;

    move-result-object v2

    sget-wide v5, LD0/I;->b:J

    const/4 v3, 0x5

    const/4 v7, 0x0

    invoke-static {v2, v7, v5, v6, v3}, LJ0/w;->a(LJ0/w;LD0/g;JI)LJ0/w;

    move-result-object v6

    sget-object v11, LC/s;->e:LC/r;

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v12, 0x1

    move-object v5, v4

    move-wide v7, p1

    invoke-static/range {v5 .. v12}, LC/X;->a(LC/X;LJ0/w;JZZLC/r;Z)J

    move-result-wide v2

    const/16 v5, 0x20

    shr-long/2addr v2, v5

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v4, LC/X;->m:Ljava/lang/Integer;

    goto :goto_0

    :cond_2
    iget-object v5, v4, LC/X;->d:Ly/b0;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Ly/b0;->d()Ly/D0;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {v5, p1, p2, v3}, Ly/D0;->b(JZ)I

    move-result v3

    iget-object v5, v4, LC/X;->b:Ly/J0;

    invoke-virtual {v5, v3}, Ly/J0;->b(I)I

    invoke-virtual {v4}, LC/X;->j()LJ0/w;

    move-result-object v5

    iget-object v5, v5, LJ0/w;->a:LD0/g;

    invoke-static {v3, v3}, Lm0/d;->p(II)J

    move-result-wide v6

    invoke-static {v5, v6, v7}, LC/X;->c(LD0/g;J)LJ0/w;

    move-result-object v3

    invoke-virtual {v4, v2}, LC/X;->f(Z)V

    iget-object v2, v4, LC/X;->h:Lk0/a;

    if-eqz v2, :cond_3

    check-cast v2, Lk0/b;

    invoke-virtual {v2}, Lk0/b;->a()V

    :cond_3
    iget-object v2, v4, LC/X;->c:LE2/m;

    invoke-interface {v2, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    :goto_0
    sget-object v2, Ly/P;->d:Ly/P;

    invoke-virtual {v4, v2}, LC/X;->n(Ly/P;)V

    iput-wide p1, v4, LC/X;->l:J

    new-instance v2, Lb0/c;

    invoke-direct {v2, p1, p2}, Lb0/c;-><init>(J)V

    iget-object p1, v4, LC/X;->p:LJ/j0;

    invoke-virtual {p1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iput-wide v0, v4, LC/X;->n:J

    :cond_5
    :goto_1
    return-void

    :pswitch_0
    iget-object p1, p0, LC/U;->b:LC/X;

    invoke-virtual {p1, v3}, LC/X;->i(Z)J

    move-result-wide v3

    sget p2, LC/E;->a:F

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result p2

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    sub-float/2addr v3, v4

    invoke-static {p2, v3}, La/a;->P(FF)J

    move-result-wide v3

    iget-object p2, p1, LC/X;->d:Ly/b0;

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Ly/b0;->d()Ly/D0;

    move-result-object p2

    if-nez p2, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {p2, v3, v4}, Ly/D0;->e(J)J

    move-result-wide v3

    iput-wide v3, p1, LC/X;->l:J

    new-instance p2, Lb0/c;

    invoke-direct {p2, v3, v4}, Lb0/c;-><init>(J)V

    iget-object v3, p1, LC/X;->p:LJ/j0;

    invoke-virtual {v3, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iput-wide v0, p1, LC/X;->n:J

    sget-object p2, Ly/O;->d:Ly/O;

    iget-object v0, p1, LC/X;->o:LJ/j0;

    invoke-virtual {v0, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p1, v2}, LC/X;->p(Z)V

    :cond_7
    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()V
    .locals 1

    iget v0, p0, LC/U;->a:I

    return-void
.end method

.method public final e(J)V
    .locals 10

    const/4 v0, 0x1

    iget v1, p0, LC/U;->a:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, p0, LC/U;->b:LC/X;

    invoke-virtual {v1}, LC/X;->h()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v1}, LC/X;->j()LJ0/w;

    move-result-object v2

    iget-object v2, v2, LJ0/w;->a:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-wide v2, v1, LC/X;->n:J

    invoke-static {v2, v3, p1, p2}, Lb0/c;->h(JJ)J

    move-result-wide p1

    iput-wide p1, v1, LC/X;->n:J

    iget-object p1, v1, LC/X;->d:Ly/b0;

    const/4 p2, 0x0

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-wide v2, v1, LC/X;->l:J

    iget-wide v4, v1, LC/X;->n:J

    invoke-static {v2, v3, v4, v5}, Lb0/c;->h(JJ)J

    move-result-wide v2

    new-instance v4, Lb0/c;

    invoke-direct {v4, v2, v3}, Lb0/c;-><init>(J)V

    iget-object v2, v1, LC/X;->p:LJ/j0;

    invoke-virtual {v2, v4}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v2, v1, LC/X;->m:Ljava/lang/Integer;

    sget-object v8, LC/s;->e:LC/r;

    if-nez v2, :cond_2

    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object v2

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-virtual {p1, v2, v3}, Ly/D0;->c(J)Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v2, v1, LC/X;->b:Ly/J0;

    iget-wide v3, v1, LC/X;->l:J

    invoke-virtual {p1, v3, v4, v0}, Ly/D0;->b(JZ)I

    move-result v3

    invoke-virtual {v2, v3}, Ly/J0;->b(I)I

    iget-object v2, v1, LC/X;->b:Ly/J0;

    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object v4

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v4, v4, Lb0/c;->a:J

    invoke-virtual {p1, v4, v5, v0}, Ly/D0;->b(JZ)I

    move-result p1

    invoke-virtual {v2, p1}, Ly/J0;->b(I)I

    if-ne v3, p1, :cond_1

    sget-object p1, LC/s;->d:LC/r;

    move-object v8, p1

    :cond_1
    invoke-virtual {v1}, LC/X;->j()LJ0/w;

    move-result-object v3

    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v4, p1, Lb0/c;->a:J

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x1

    move-object v2, v1

    invoke-static/range {v2 .. v9}, LC/X;->a(LC/X;LJ0/w;JZZLC/r;Z)J

    goto :goto_1

    :cond_2
    iget-object v0, v1, LC/X;->m:Ljava/lang/Integer;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_3
    iget-wide v2, v1, LC/X;->l:J

    invoke-virtual {p1, v2, v3, p2}, Ly/D0;->b(JZ)I

    move-result v0

    :goto_0
    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object v2

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-virtual {p1, v2, v3, p2}, Ly/D0;->b(JZ)I

    move-result p1

    iget-object v2, v1, LC/X;->m:Ljava/lang/Integer;

    if-nez v2, :cond_4

    if-ne v0, p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, LC/X;->j()LJ0/w;

    move-result-object v3

    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-wide v4, p1, Lb0/c;->a:J

    const/4 v9, 0x1

    move-object v2, v1

    invoke-static/range {v2 .. v9}, LC/X;->a(LC/X;LJ0/w;JZZLC/r;Z)J

    :goto_1
    sget p1, LD0/I;->c:I

    :cond_5
    invoke-virtual {v1, p2}, LC/X;->p(Z)V

    :cond_6
    :goto_2
    return-void

    :pswitch_0
    iget-object v1, p0, LC/U;->b:LC/X;

    iget-wide v2, v1, LC/X;->n:J

    invoke-static {v2, v3, p1, p2}, Lb0/c;->h(JJ)J

    move-result-wide p1

    iput-wide p1, v1, LC/X;->n:J

    iget-object p1, v1, LC/X;->d:Ly/b0;

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object p1

    if-eqz p1, :cond_a

    iget-wide v2, v1, LC/X;->l:J

    iget-wide v4, v1, LC/X;->n:J

    invoke-static {v2, v3, v4, v5}, Lb0/c;->h(JJ)J

    move-result-wide v2

    new-instance p2, Lb0/c;

    invoke-direct {p2, v2, v3}, Lb0/c;-><init>(J)V

    iget-object v2, v1, LC/X;->p:LJ/j0;

    invoke-virtual {v2, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object p2, v1, LC/X;->b:Ly/J0;

    invoke-virtual {v1}, LC/X;->g()Lb0/c;

    move-result-object v2

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-virtual {p1, v2, v3, v0}, Ly/D0;->b(JZ)I

    move-result p1

    invoke-virtual {p2, p1}, Ly/J0;->b(I)I

    invoke-static {p1, p1}, Lm0/d;->p(II)J

    move-result-wide p1

    invoke-virtual {v1}, LC/X;->j()LJ0/w;

    move-result-object v0

    iget-wide v2, v0, LJ0/w;->b:J

    invoke-static {p1, p2, v2, v3}, LD0/I;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_4

    :cond_7
    iget-object v0, v1, LC/X;->d:Ly/b0;

    if-eqz v0, :cond_8

    iget-object v0, v0, Ly/b0;->q:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_3

    :cond_8
    iget-object v0, v1, LC/X;->h:Lk0/a;

    if-eqz v0, :cond_9

    check-cast v0, Lk0/b;

    invoke-virtual {v0}, Lk0/b;->a()V

    :cond_9
    :goto_3
    iget-object v0, v1, LC/X;->c:LE2/m;

    invoke-virtual {v1}, LC/X;->j()LJ0/w;

    move-result-object v1

    iget-object v1, v1, LJ0/w;->a:LD0/g;

    invoke-static {v1, p1, p2}, LC/X;->c(LD0/g;J)LJ0/w;

    move-result-object p1

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_4
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public i()V
    .locals 6

    iget-object v0, p0, LC/U;->b:LC/X;

    const/4 v1, 0x0

    iget-object v2, v0, LC/X;->o:LJ/j0;

    invoke-virtual {v2, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v2, v0, LC/X;->p:LJ/j0;

    invoke-virtual {v2, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, LC/X;->p(Z)V

    iput-object v1, v0, LC/X;->m:Ljava/lang/Integer;

    invoke-virtual {v0}, LC/X;->j()LJ0/w;

    move-result-object v1

    iget-wide v3, v1, LJ0/w;->b:J

    invoke-static {v3, v4}, LD0/I;->b(J)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v3, Ly/P;->f:Ly/P;

    goto :goto_0

    :cond_0
    sget-object v3, Ly/P;->e:Ly/P;

    :goto_0
    invoke-virtual {v0, v3}, LC/X;->n(Ly/P;)V

    iget-object v3, v0, LC/X;->d:Ly/b0;

    const/4 v4, 0x0

    if-nez v3, :cond_1

    goto :goto_2

    :cond_1
    if-nez v1, :cond_2

    invoke-static {v0, v2}, Lp3/d;->I(LC/X;Z)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v2

    goto :goto_1

    :cond_2
    move v5, v4

    :goto_1
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iget-object v3, v3, Ly/b0;->m:LJ/j0;

    invoke-virtual {v3, v5}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_2
    iget-object v3, v0, LC/X;->d:Ly/b0;

    if-nez v3, :cond_3

    goto :goto_4

    :cond_3
    if-nez v1, :cond_4

    invoke-static {v0, v4}, Lp3/d;->I(LC/X;Z)Z

    move-result v5

    if-eqz v5, :cond_4

    move v5, v2

    goto :goto_3

    :cond_4
    move v5, v4

    :goto_3
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iget-object v3, v3, Ly/b0;->n:LJ/j0;

    invoke-virtual {v3, v5}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_4
    iget-object v3, v0, LC/X;->d:Ly/b0;

    if-nez v3, :cond_5

    goto :goto_6

    :cond_5
    if-eqz v1, :cond_6

    invoke-static {v0, v2}, Lp3/d;->I(LC/X;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_5

    :cond_6
    move v2, v4

    :goto_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, v3, Ly/b0;->o:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_6
    return-void
.end method

.method public final onCancel()V
    .locals 1

    iget v0, p0, LC/U;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LC/U;->i()V

    :pswitch_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
