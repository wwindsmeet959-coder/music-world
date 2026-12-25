.class public final Lu0/s;
.super Lu0/O;
.source "SourceFile"


# virtual methods
.method public final K0()V
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/I;->B0()V

    return-void
.end method

.method public final c(J)Ls0/Q;
    .locals 6

    invoke-virtual {p0, p1, p2}, Ls0/Q;->w0(J)V

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v1, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_1

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_0
    aget-object v4, v1, v3

    check-cast v4, Lu0/D;

    iget-object v4, v4, Lu0/D;->z:Lu0/K;

    iget-object v4, v4, Lu0/K;->s:Lu0/I;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v5, 0x3

    iput v5, v4, Lu0/I;->l:I

    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_0

    :cond_1
    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v1, v0, Lu0/D;->r:Ls0/H;

    invoke-virtual {v0}, Lu0/D;->l()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, p0, v0, p1, p2}, Ls0/H;->e(Ls0/J;Ljava/util/List;J)Ls0/I;

    move-result-object p1

    invoke-static {p0, p1}, Lu0/O;->J0(Lu0/O;Ls0/I;)V

    return-object p0
.end method

.method public final d(I)I
    .locals 3

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->l()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->j(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final f0(I)I
    .locals 3

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->l()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->b(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final i0(I)I
    .locals 3

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->l()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->f(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final j0(I)I
    .locals 3

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->l()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->a(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final x0(Ls0/n;)I
    .locals 6

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v1, v0, Lu0/I;->z:Lu0/K;

    iget v2, v1, Lu0/K;->c:I

    const/4 v3, 0x1

    const/4 v4, 0x2

    iget-object v5, v0, Lu0/I;->s:Lu0/E;

    if-ne v2, v4, :cond_0

    iput-boolean v3, v5, Lu0/E;->d:Z

    iget-boolean v2, v5, Lu0/E;->b:Z

    if-eqz v2, :cond_1

    iput-boolean v3, v1, Lu0/K;->h:Z

    iput-boolean v3, v1, Lu0/K;->i:Z

    goto :goto_0

    :cond_0
    iput-boolean v3, v5, Lu0/E;->e:Z

    :cond_1
    :goto_0
    invoke-virtual {v0}, Lu0/I;->v()Lu0/t;

    move-result-object v1

    iget-object v1, v1, Lu0/t;->N:Lu0/s;

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    iput-boolean v3, v1, Lu0/N;->k:Z

    :goto_1
    invoke-virtual {v0}, Lu0/I;->H()V

    invoke-virtual {v0}, Lu0/I;->v()Lu0/t;

    move-result-object v0

    iget-object v0, v0, Lu0/t;->N:Lu0/s;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v1, 0x0

    iput-boolean v1, v0, Lu0/N;->k:Z

    :goto_2
    iget-object v0, v5, Lu0/E;->g:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_3

    :cond_4
    const/high16 v0, -0x80000000

    :goto_3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lu0/O;->t:Ljava/util/LinkedHashMap;

    invoke-interface {v2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return v0
.end method
