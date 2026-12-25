.class public abstract Ls0/W;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ls0/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ls0/L;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ls0/L;-><init>(I)V

    sput-object v0, Ls0/W;->a:Ls0/L;

    return-void
.end method

.method public static final a(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    sget v0, Ls0/V;->b:I

    return-wide p0
.end method

.method public static final b(LV/q;LD2/e;LJ/p;I)V
    .locals 3

    const v0, -0x4d634bd0    # -1.824273E-8f

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_4

    :cond_5
    :goto_3
    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v1, v2, :cond_6

    new-instance v1, Ls0/Z;

    sget-object v2, Ls0/L;->e:Ls0/L;

    invoke-direct {v1, v2}, Ls0/Z;-><init>(Ls0/c0;)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v1, Ls0/Z;

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x3f0

    invoke-static {v1, p0, p1, p2, v0}, Ls0/W;->c(Ls0/Z;LV/q;LD2/e;LJ/p;I)V

    :goto_4
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_7

    new-instance v0, LC/Q;

    const/16 v1, 0x8

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final c(Ls0/Z;LV/q;LD2/e;LJ/p;I)V
    .locals 7

    const v0, -0x1e845847

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_7
    :goto_4
    iget v0, p3, LJ/p;->P:I

    invoke-static {p3}, LJ/d;->Q(LJ/p;)LJ/n;

    move-result-object v1

    invoke-static {p3, p1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {p3}, LJ/p;->n()LJ/n0;

    move-result-object v3

    sget-object v4, Lu0/i;->h:Lu0/i;

    invoke-virtual {p3}, LJ/p;->Z()V

    iget-boolean v5, p3, LJ/p;->O:Z

    if-eqz v5, :cond_8

    invoke-virtual {p3, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_8
    invoke-virtual {p3}, LJ/p;->i0()V

    :goto_5
    iget-object v4, p0, Ls0/Z;->c:Ls0/Y;

    invoke-static {v4, p3, p0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v4, p0, Ls0/Z;->d:Ls0/Y;

    invoke-static {v4, p3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, p0, Ls0/Z;->e:Ls0/Y;

    invoke-static {v1, p3, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/k;->c:Lu0/j;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, p3, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, p3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v2, p3, LJ/p;->O:Z

    if-nez v2, :cond_9

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    :cond_9
    invoke-static {v0, p3, v0, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    const/4 v0, 0x1

    invoke-virtual {p3, v0}, LJ/p;->q(Z)V

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_d

    const v0, -0x1959576

    invoke-virtual {p3, v0}, LJ/p;->V(I)V

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_b

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v2, v0, :cond_c

    :cond_b
    new-instance v2, Lp/K;

    const/4 v0, 0x2

    invoke-direct {v2, v0, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p3, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v2, LD2/a;

    invoke-static {v2, p3}, LJ/d;->j(LD2/a;LJ/p;)V

    invoke-virtual {p3, v1}, LJ/p;->q(Z)V

    goto :goto_6

    :cond_d
    const v0, -0x1946565

    invoke-virtual {p3, v0}, LJ/p;->V(I)V

    invoke-virtual {p3, v1}, LJ/p;->q(Z)V

    :goto_6
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_e

    new-instance v6, LC/a;

    const/4 v5, 0x4

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LC/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v6, p3, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final d(Ls0/r;)Lb0/d;
    .locals 6

    invoke-interface {p0}, Ls0/r;->k()Ls0/r;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-interface {v0, p0, v1}, Ls0/r;->u(Ls0/r;Z)Lb0/d;

    move-result-object p0

    goto :goto_0

    :cond_0
    new-instance v0, Lb0/d;

    invoke-interface {p0}, Ls0/r;->Y()J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long/2addr v1, v3

    long-to-int v1, v1

    int-to-float v1, v1

    invoke-interface {p0}, Ls0/r;->Y()J

    move-result-wide v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int p0, v2

    int-to-float p0, p0

    const/4 v2, 0x0

    invoke-direct {v0, v2, v2, v1, p0}, Lb0/d;-><init>(FFFF)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static final e(Ls0/r;)Lb0/d;
    .locals 12

    invoke-static {p0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v0

    invoke-interface {v0}, Ls0/r;->Y()J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long/2addr v1, v3

    long-to-int v1, v1

    int-to-float v1, v1

    invoke-interface {v0}, Ls0/r;->Y()J

    move-result-wide v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    int-to-float v2, v2

    invoke-static {p0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v3

    const/4 v4, 0x1

    invoke-interface {v3, p0, v4}, Ls0/r;->u(Ls0/r;Z)Lb0/d;

    move-result-object p0

    iget v3, p0, Lb0/d;->a:F

    const/4 v4, 0x0

    cmpg-float v5, v3, v4

    if-gez v5, :cond_0

    move v3, v4

    :cond_0
    cmpl-float v5, v3, v1

    if-lez v5, :cond_1

    move v3, v1

    :cond_1
    iget v5, p0, Lb0/d;->b:F

    cmpg-float v6, v5, v4

    if-gez v6, :cond_2

    move v5, v4

    :cond_2
    cmpl-float v6, v5, v2

    if-lez v6, :cond_3

    move v5, v2

    :cond_3
    iget v6, p0, Lb0/d;->c:F

    cmpg-float v7, v6, v4

    if-gez v7, :cond_4

    move v6, v4

    :cond_4
    cmpl-float v7, v6, v1

    if-lez v7, :cond_5

    goto :goto_0

    :cond_5
    move v1, v6

    :goto_0
    iget p0, p0, Lb0/d;->d:F

    cmpg-float v6, p0, v4

    if-gez v6, :cond_6

    goto :goto_1

    :cond_6
    move v4, p0

    :goto_1
    cmpl-float p0, v4, v2

    if-lez p0, :cond_7

    goto :goto_2

    :cond_7
    move v2, v4

    :goto_2
    cmpg-float p0, v3, v1

    if-nez p0, :cond_8

    goto :goto_3

    :cond_8
    cmpg-float p0, v5, v2

    if-nez p0, :cond_9

    :goto_3
    sget-object p0, Lb0/d;->e:Lb0/d;

    return-object p0

    :cond_9
    invoke-static {v3, v5}, La/a;->P(FF)J

    move-result-wide v6

    invoke-interface {v0, v6, v7}, Ls0/r;->i(J)J

    move-result-wide v6

    invoke-static {v1, v5}, La/a;->P(FF)J

    move-result-wide v4

    invoke-interface {v0, v4, v5}, Ls0/r;->i(J)J

    move-result-wide v4

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v8

    invoke-interface {v0, v8, v9}, Ls0/r;->i(J)J

    move-result-wide v8

    invoke-static {v3, v2}, La/a;->P(FF)J

    move-result-wide v1

    invoke-interface {v0, v1, v2}, Ls0/r;->i(J)J

    move-result-wide v0

    invoke-static {v6, v7}, Lb0/c;->d(J)F

    move-result p0

    invoke-static {v4, v5}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v3

    invoke-static {v8, v9}, Lb0/c;->d(J)F

    move-result v10

    invoke-static {v3, v10}, Ljava/lang/Math;->min(FF)F

    move-result v11

    invoke-static {v2, v11}, Ljava/lang/Math;->min(FF)F

    move-result v11

    invoke-static {p0, v11}, Ljava/lang/Math;->min(FF)F

    move-result v11

    invoke-static {v3, v10}, Ljava/lang/Math;->max(FF)F

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    move-result v2

    invoke-static {p0, v2}, Ljava/lang/Math;->max(FF)F

    move-result p0

    invoke-static {v6, v7}, Lb0/c;->e(J)F

    move-result v2

    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result v3

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    invoke-static {v8, v9}, Lb0/c;->e(J)F

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v4

    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    move-result v4

    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    new-instance v1, Lb0/d;

    invoke-direct {v1, v11, v4, p0, v0}, Lb0/d;-><init>(FFFF)V

    return-object v1
.end method

.method public static final f(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final g(Ls0/r;)Ls0/r;
    .locals 2

    invoke-interface {p0}, Ls0/r;->k()Ls0/r;

    move-result-object v0

    :goto_0
    move-object v1, v0

    move-object v0, p0

    move-object p0, v1

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ls0/r;->k()Ls0/r;

    move-result-object v0

    goto :goto_0

    :cond_0
    instance-of p0, v0, Lu0/Z;

    if-eqz p0, :cond_1

    move-object p0, v0

    check-cast p0, Lu0/Z;

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    if-nez p0, :cond_2

    return-object v0

    :cond_2
    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    :goto_2
    move-object v1, v0

    move-object v0, p0

    move-object p0, v1

    if-eqz p0, :cond_3

    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    goto :goto_2

    :cond_3
    return-object v0
.end method

.method public static final h(Lu0/O;)Lu0/O;
    .locals 2

    iget-object p0, p0, Lu0/O;->o:Lu0/Z;

    iget-object p0, p0, Lu0/Z;->o:Lu0/D;

    :goto_0
    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/D;->f:Lu0/D;

    goto :goto_1

    :cond_0
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lu0/D;->f:Lu0/D;

    :cond_1
    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object p0

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p0, p0, Lu0/D;->f:Lu0/D;

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    iget-object p0, p0, Lu0/D;->y:LJ/t;

    iget-object p0, p0, LJ/t;->d:Ljava/lang/Object;

    check-cast p0, Lu0/Z;

    invoke-virtual {p0}, Lu0/Z;->T0()Lu0/O;

    move-result-object p0

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final i(JJ)J
    .locals 8

    invoke-static {p0, p1}, Lb0/f;->e(J)F

    move-result v0

    sget-wide v1, Ls0/V;->a:J

    cmp-long v3, p2, v1

    const/4 v4, 0x0

    const-string v5, "ScaleFactor is unspecified"

    if-eqz v3, :cond_1

    const/16 v3, 0x20

    shr-long v6, p2, v3

    long-to-int v3, v6

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    mul-float/2addr v3, v0

    invoke-static {p0, p1}, Lb0/f;->b(J)F

    move-result p0

    cmp-long p1, p2, v1

    if-eqz p1, :cond_0

    const-wide v0, 0xffffffffL

    and-long p1, p2, v0

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    mul-float/2addr p1, p0

    invoke-static {v3, p1}, Lp3/d;->m(FF)J

    move-result-wide p0

    return-wide p0

    :cond_0
    invoke-static {v5}, Ld1/r;->r(Ljava/lang/String;)V

    throw v4

    :cond_1
    invoke-static {v5}, Ld1/r;->r(Ljava/lang/String;)V

    throw v4
.end method
