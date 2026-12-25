.class public final Lp/E0;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:Lp/C0;

.field public r:Z

.field public s:Z


# virtual methods
.method public final H(Lu0/N;Ls0/G;I)I
    .locals 0

    iget-boolean p1, p0, Lp/E0;->s:Z

    if-eqz p1, :cond_0

    invoke-interface {p2, p3}, Ls0/G;->d(I)I

    move-result p1

    goto :goto_0

    :cond_0
    const p1, 0x7fffffff

    invoke-interface {p2, p1}, Ls0/G;->d(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 0

    iget-boolean p1, p0, Lp/E0;->s:Z

    if-eqz p1, :cond_0

    invoke-interface {p2, p3}, Ls0/G;->j0(I)I

    move-result p1

    goto :goto_0

    :cond_0
    const p1, 0x7fffffff

    invoke-interface {p2, p1}, Ls0/G;->j0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 9

    iget-boolean v0, p0, Lp/E0;->s:Z

    if-eqz v0, :cond_0

    sget-object v0, Lr/T;->d:Lr/T;

    goto :goto_0

    :cond_0
    sget-object v0, Lr/T;->e:Lr/T;

    :goto_0
    invoke-static {p3, p4, v0}, Lr2/x;->g(JLr/T;)V

    iget-boolean v0, p0, Lp/E0;->s:Z

    const v1, 0x7fffffff

    if-eqz v0, :cond_1

    move v7, v1

    goto :goto_1

    :cond_1
    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v0

    move v7, v0

    :goto_1
    iget-boolean v0, p0, Lp/E0;->s:Z

    if-eqz v0, :cond_2

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v1

    :cond_2
    move v5, v1

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x5

    move-wide v2, p3

    invoke-static/range {v2 .. v8}, LP0/a;->a(JIIIII)J

    move-result-wide v0

    invoke-interface {p2, v0, v1}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget v0, p2, Ls0/Q;->d:I

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v1

    if-le v0, v1, :cond_3

    move v0, v1

    :cond_3
    iget v1, p2, Ls0/Q;->e:I

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result p3

    if-le v1, p3, :cond_4

    move v1, p3

    :cond_4
    iget p3, p2, Ls0/Q;->e:I

    sub-int/2addr p3, v1

    iget p4, p2, Ls0/Q;->d:I

    sub-int/2addr p4, v0

    iget-boolean v2, p0, Lp/E0;->s:Z

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    move p3, p4

    :goto_2
    iget-object p4, p0, Lp/E0;->q:Lp/C0;

    iget-object v2, p4, Lp/C0;->d:LJ/g0;

    iget-object p4, p4, Lp/C0;->a:LJ/g0;

    invoke-virtual {v2, p3}, LJ/g0;->i(I)V

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v2}, LT/i;->f()LD2/c;

    move-result-object v3

    goto :goto_3

    :cond_6
    const/4 v3, 0x0

    :goto_3
    invoke-static {v2}, LT/u;->d(LT/i;)LT/i;

    move-result-object v4

    :try_start_0
    invoke-virtual {p4}, LJ/g0;->f()I

    move-result v5

    if-le v5, p3, :cond_7

    invoke-virtual {p4, p3}, LJ/g0;->i(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_7
    :goto_4
    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    iget-object p4, p0, Lp/E0;->q:Lp/C0;

    iget-boolean v2, p0, Lp/E0;->s:Z

    if-eqz v2, :cond_8

    move v2, v1

    goto :goto_5

    :cond_8
    move v2, v0

    :goto_5
    iget-object p4, p4, Lp/C0;->b:LJ/g0;

    invoke-virtual {p4, v2}, LJ/g0;->i(I)V

    new-instance p4, LJ/r0;

    const/4 v2, 0x1

    invoke-direct {p4, p3, v2, p0, p2}, LJ/r0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, v0, v1, p2, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :goto_6
    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 0

    iget-boolean p1, p0, Lp/E0;->s:Z

    if-eqz p1, :cond_0

    const p1, 0x7fffffff

    invoke-interface {p2, p1}, Ls0/G;->i0(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->i0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 0

    iget-boolean p1, p0, Lp/E0;->s:Z

    if-eqz p1, :cond_0

    const p1, 0x7fffffff

    invoke-interface {p2, p1}, Ls0/G;->f0(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->f0(I)I

    move-result p1

    :goto_0
    return p1
.end method
