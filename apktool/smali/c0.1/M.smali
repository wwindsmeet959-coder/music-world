.class public final Lc0/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;


# instance fields
.field public d:I

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:J

.field public l:J

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:J

.field public r:Lc0/P;

.field public s:Z

.field public t:I

.field public u:J

.field public v:LP0/b;

.field public w:LP0/k;

.field public x:Lc0/K;

.field public y:Lc0/H;


# virtual methods
.method public final B(F)V
    .locals 1

    iget v0, p0, Lc0/M;->h:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->h:F

    :goto_0
    return-void
.end method

.method public final F(F)V
    .locals 1

    iget v0, p0, Lc0/M;->i:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->i:F

    :goto_0
    return-void
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lc0/M;->v:LP0/b;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final c(F)V
    .locals 1

    iget v0, p0, Lc0/M;->g:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->g:F

    :goto_0
    return-void
.end method

.method public final d(J)V
    .locals 2

    iget-wide v0, p0, Lc0/M;->k:J

    invoke-static {v0, v1, p1, p2}, Lc0/u;->d(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lc0/M;->d:I

    iput-wide p1, p0, Lc0/M;->k:J

    :cond_0
    return-void
.end method

.method public final e(Z)V
    .locals 1

    iget-boolean v0, p0, Lc0/M;->s:Z

    if-eq v0, p1, :cond_0

    iget v0, p0, Lc0/M;->d:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lc0/M;->d:I

    iput-boolean p1, p0, Lc0/M;->s:Z

    :cond_0
    return-void
.end method

.method public final h(Lc0/K;)V
    .locals 2

    iget-object v0, p0, Lc0/M;->x:Lc0/K;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lc0/M;->d:I

    const/high16 v1, 0x20000

    or-int/2addr v0, v1

    iput v0, p0, Lc0/M;->d:I

    iput-object p1, p0, Lc0/M;->x:Lc0/K;

    :cond_0
    return-void
.end method

.method public final i(F)V
    .locals 1

    iget v0, p0, Lc0/M;->o:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->o:F

    :goto_0
    return-void
.end method

.method public final j(F)V
    .locals 1

    iget v0, p0, Lc0/M;->e:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->e:F

    :goto_0
    return-void
.end method

.method public final k(F)V
    .locals 1

    iget v0, p0, Lc0/M;->f:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->f:F

    :goto_0
    return-void
.end method

.method public final l(F)V
    .locals 1

    iget v0, p0, Lc0/M;->j:F

    cmpg-float v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lc0/M;->d:I

    iput p1, p0, Lc0/M;->j:F

    :goto_0
    return-void
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lc0/M;->v:LP0/b;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method

.method public final u(Lc0/P;)V
    .locals 1

    iget-object v0, p0, Lc0/M;->r:Lc0/P;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lc0/M;->d:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, Lc0/M;->d:I

    iput-object p1, p0, Lc0/M;->r:Lc0/P;

    :cond_0
    return-void
.end method

.method public final v(J)V
    .locals 2

    iget-wide v0, p0, Lc0/M;->l:J

    invoke-static {v0, v1, p1, p2}, Lc0/u;->d(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lc0/M;->d:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, Lc0/M;->d:I

    iput-wide p1, p0, Lc0/M;->l:J

    :cond_0
    return-void
.end method

.method public final z(J)V
    .locals 3

    iget-wide v0, p0, Lc0/M;->q:J

    sget v2, Lc0/U;->c:I

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lc0/M;->d:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, Lc0/M;->d:I

    iput-wide p1, p0, Lc0/M;->q:J

    :goto_0
    return-void
.end method
