.class public final Lt/V;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:I

.field public r:Z


# virtual methods
.method public final H(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->d(I)I

    move-result p1

    return p1
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->j0(I)I

    move-result p1

    return p1
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 3

    iget v0, p0, Lt/V;->q:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v0

    invoke-interface {p2, v0}, Ls0/G;->f0(I)I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v0

    invoke-interface {p2, v0}, Ls0/G;->i0(I)I

    move-result v0

    :goto_0
    const/4 v1, 0x0

    if-gez v0, :cond_1

    move v0, v1

    :cond_1
    if-ltz v0, :cond_3

    const v2, 0x7fffffff

    invoke-static {v0, v0, v1, v2}, Lp3/l;->B(IIII)J

    move-result-wide v0

    iget-boolean v2, p0, Lt/V;->r:Z

    if-eqz v2, :cond_2

    invoke-static {p3, p4, v0, v1}, Lp3/l;->y(JJ)J

    move-result-wide v0

    :cond_2
    invoke-interface {p2, v0, v1}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LB/h;

    const/16 v1, 0xa

    invoke-direct {v0, p2, v1}, LB/h;-><init>(Ls0/Q;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p3, p4, p2, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "width("

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ") must be >= 0"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, La/a;->B0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 1

    iget p1, p0, Lt/V;->q:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    invoke-interface {p2, p3}, Ls0/G;->f0(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->i0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 1

    iget p1, p0, Lt/V;->q:I

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    invoke-interface {p2, p3}, Ls0/G;->f0(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->i0(I)I

    move-result p1

    :goto_0
    return p1
.end method
