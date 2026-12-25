.class public final LG1/y;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/o;
.implements Lu0/w;


# instance fields
.field public q:LG1/r;

.field public r:LV/d;

.field public s:Ls0/j;

.field public t:F

.field public u:Lc0/l;


# virtual methods
.method public final H(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object p1, p0, LG1/y;->q:LG1/r;

    invoke-virtual {p1}, LG1/r;->h()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/16 p1, 0xd

    const/4 v0, 0x0

    invoke-static {p3, v0, p1}, Lp3/l;->e(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LG1/y;->J0(J)J

    move-result-wide v0

    invoke-static {v0, v1}, LP0/a;->h(J)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->d(I)I

    move-result p1

    int-to-float p2, p3

    int-to-float p3, p1

    invoke-static {p2, p3}, Lp3/d;->m(FF)J

    move-result-wide p2

    invoke-virtual {p0, p2, p3}, LG1/y;->I0(J)J

    move-result-wide p2

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    invoke-static {p2}, LG2/a;->H(F)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->d(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final I0(J)J
    .locals 11

    invoke-static {p1, p2}, Lb0/f;->f(J)Z

    move-result v0

    if-eqz v0, :cond_0

    const-wide/16 p1, 0x0

    return-wide p1

    :cond_0
    iget-object v0, p0, LG1/y;->q:LG1/r;

    invoke-virtual {v0}, LG1/r;->h()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v2, v0, v2

    if-nez v2, :cond_1

    return-wide p1

    :cond_1
    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v2

    :goto_0
    invoke-static {v0, v1}, Lb0/f;->b(J)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result v0

    :goto_1
    invoke-static {v2, v0}, Lp3/d;->m(FF)J

    move-result-wide v0

    iget-object v2, p0, LG1/y;->s:Ls0/j;

    invoke-interface {v2, v0, v1, p1, p2}, Ls0/j;->a(JJ)J

    move-result-wide v2

    sget-wide v4, Ls0/V;->a:J

    cmp-long v6, v2, v4

    const/4 v7, 0x0

    const-string v8, "ScaleFactor is unspecified"

    if-eqz v6, :cond_6

    const/16 v6, 0x20

    shr-long v9, v2, v6

    long-to-int v6, v9

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v9

    if-nez v9, :cond_5

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-nez v6, :cond_5

    cmp-long v4, v2, v4

    if-eqz v4, :cond_4

    const-wide v4, 0xffffffffL

    and-long/2addr v4, v2

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-static {v0, v1, v2, v3}, Ls0/W;->i(JJ)J

    move-result-wide p1

    return-wide p1

    :cond_4
    invoke-static {v8}, Ld1/r;->r(Ljava/lang/String;)V

    throw v7

    :cond_5
    return-wide p1

    :cond_6
    invoke-static {v8}, Ld1/r;->r(Ljava/lang/String;)V

    throw v7
.end method

.method public final J0(J)J
    .locals 13

    invoke-static {p1, p2}, LP0/a;->f(J)Z

    move-result v0

    invoke-static {p1, p2}, LP0/a;->e(J)Z

    move-result v1

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    return-wide p1

    :cond_0
    invoke-static {p1, p2}, LP0/a;->d(J)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {p1, p2}, LP0/a;->c(J)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, LG1/y;->q:LG1/r;

    invoke-virtual {v3}, LG1/r;->h()J

    move-result-wide v3

    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v5, v3, v5

    if-nez v5, :cond_3

    if-eqz v2, :cond_2

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v8

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result v10

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/16 v12, 0xa

    move-wide v6, p1

    invoke-static/range {v6 .. v12}, LP0/a;->a(JIIIII)J

    move-result-wide p1

    :cond_2
    return-wide p1

    :cond_3
    if-eqz v2, :cond_5

    if-nez v0, :cond_4

    if-eqz v1, :cond_5

    :cond_4
    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v0

    int-to-float v0, v0

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result v1

    :goto_1
    int-to-float v1, v1

    goto :goto_3

    :cond_5
    invoke-static {v3, v4}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v1

    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v2

    if-nez v2, :cond_6

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_6

    sget-object v2, LG1/D;->b:LQ1/e;

    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v2

    int-to-float v2, v2

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v3

    int-to-float v3, v3

    invoke-static {v0, v2, v3}, LE1/b;->B(FFF)F

    move-result v0

    goto :goto_2

    :cond_6
    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v0

    int-to-float v0, v0

    :goto_2
    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v2

    if-nez v2, :cond_7

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_7

    sget-object v2, LG1/D;->b:LQ1/e;

    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result v2

    int-to-float v2, v2

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result v3

    int-to-float v3, v3

    invoke-static {v1, v2, v3}, LE1/b;->B(FFF)F

    move-result v1

    goto :goto_3

    :cond_7
    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result v1

    goto :goto_1

    :goto_3
    invoke-static {v0, v1}, Lp3/d;->m(FF)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LG1/y;->I0(J)J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/f;->b(J)F

    move-result v0

    invoke-static {v2}, LG2/a;->H(F)I

    move-result v1

    invoke-static {v1, p1, p2}, Lp3/l;->A(IJ)I

    move-result v4

    invoke-static {v0}, LG2/a;->H(F)I

    move-result v0

    invoke-static {v0, p1, p2}, Lp3/l;->z(IJ)I

    move-result v6

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xa

    move-wide v2, p1

    invoke-static/range {v2 .. v8}, LP0/a;->a(JIIIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object p1, p0, LG1/y;->q:LG1/r;

    invoke-virtual {p1}, LG1/r;->h()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/16 p1, 0xd

    const/4 v0, 0x0

    invoke-static {p3, v0, p1}, Lp3/l;->e(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LG1/y;->J0(J)J

    move-result-wide v0

    invoke-static {v0, v1}, LP0/a;->h(J)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->j0(I)I

    move-result p1

    int-to-float p2, p3

    int-to-float p3, p1

    invoke-static {p2, p3}, Lp3/d;->m(FF)J

    move-result-wide p2

    invoke-virtual {p0, p2, p3}, LG1/y;->I0(J)J

    move-result-wide p2

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    invoke-static {p2}, LG2/a;->H(F)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->j0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final d(Lu0/F;)V
    .locals 13

    iget-object v0, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-virtual {p0, v1, v2}, LG1/y;->I0(J)J

    move-result-wide v5

    iget-object v7, p0, LG1/y;->r:LV/d;

    sget-object v1, LG1/D;->b:LQ1/e;

    invoke-static {v5, v6}, Lb0/f;->e(J)F

    move-result v1

    invoke-static {v1}, LG2/a;->H(F)I

    move-result v1

    invoke-static {v5, v6}, Lb0/f;->b(J)F

    move-result v2

    invoke-static {v2}, LG2/a;->H(F)I

    move-result v2

    invoke-static {v1, v2}, Lp3/d;->f(II)J

    move-result-wide v8

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v3

    invoke-static {v3}, LG2/a;->H(F)I

    move-result v3

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    invoke-static {v1}, LG2/a;->H(F)I

    move-result v1

    invoke-static {v3, v1}, Lp3/d;->f(II)J

    move-result-wide v10

    invoke-virtual {p1}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object v12

    invoke-interface/range {v7 .. v12}, LV/d;->a(JJLP0/k;)J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long v3, v1, v3

    long-to-int v3, v3

    const-wide v7, 0xffffffffL

    and-long/2addr v1, v7

    long-to-int v1, v1

    int-to-float v2, v3

    int-to-float v1, v1

    iget-object v3, v0, Le0/b;->e:LI0/h;

    iget-object v3, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v3, LA/G;

    invoke-virtual {v3, v2, v1}, LA/G;->B(FF)V

    iget-object v3, p0, LG1/y;->q:LG1/r;

    iget v7, p0, LG1/y;->t:F

    iget-object v8, p0, LG1/y;->u:Lc0/l;

    move-object v4, p1

    invoke-virtual/range {v3 .. v8}, Lh0/b;->g(Lu0/F;JFLc0/l;)V

    iget-object v0, v0, Le0/b;->e:LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    neg-float v2, v2

    neg-float v1, v1

    invoke-virtual {v0, v2, v1}, LA/G;->B(FF)V

    invoke-virtual {p1}, Lu0/F;->c()V

    return-void
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 2

    invoke-virtual {p0, p3, p4}, LG1/y;->J0(J)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LG1/v;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, LG1/v;-><init>(Ls0/Q;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p3, p4, p2, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object p1, p0, LG1/y;->q:LG1/r;

    invoke-virtual {p1}, LG1/r;->h()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/4 p1, 0x7

    const/4 v0, 0x0

    invoke-static {v0, p3, p1}, Lp3/l;->e(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LG1/y;->J0(J)J

    move-result-wide v0

    invoke-static {v0, v1}, LP0/a;->g(J)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->i0(I)I

    move-result p1

    int-to-float p2, p1

    int-to-float p3, p3

    invoke-static {p2, p3}, Lp3/d;->m(FF)J

    move-result-wide p2

    invoke-virtual {p0, p2, p3}, LG1/y;->I0(J)J

    move-result-wide p2

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result p2

    invoke-static {p2}, LG2/a;->H(F)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->i0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object p1, p0, LG1/y;->q:LG1/r;

    invoke-virtual {p1}, LG1/r;->h()J

    move-result-wide v0

    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/4 p1, 0x7

    const/4 v0, 0x0

    invoke-static {v0, p3, p1}, Lp3/l;->e(III)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LG1/y;->J0(J)J

    move-result-wide v0

    invoke-static {v0, v1}, LP0/a;->g(J)I

    move-result p1

    invoke-interface {p2, p1}, Ls0/G;->f0(I)I

    move-result p1

    int-to-float p2, p1

    int-to-float p3, p3

    invoke-static {p2, p3}, Lp3/d;->m(FF)J

    move-result-wide p2

    invoke-virtual {p0, p2, p3}, LG1/y;->I0(J)J

    move-result-wide p2

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result p2

    invoke-static {p2}, LG2/a;->H(F)I

    move-result p2

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {p2, p3}, Ls0/G;->f0(I)I

    move-result p1

    :goto_0
    return p1
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
