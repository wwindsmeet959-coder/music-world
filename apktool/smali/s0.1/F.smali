.class public final Ls0/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/r;


# instance fields
.field public final d:Lu0/O;


# direct methods
.method public constructor <init>(Lu0/O;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls0/F;->d:Lu0/O;

    return-void
.end method


# virtual methods
.method public final M(J)J
    .locals 2

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, p1, p2}, Lu0/Z;->M(J)J

    move-result-wide p1

    invoke-virtual {p0}, Ls0/F;->a()J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Lb0/c;->h(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final U()Z
    .locals 1

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    return v0
.end method

.method public final V([F)V
    .locals 1

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, p1}, Lu0/Z;->V([F)V

    return-void
.end method

.method public final Y()J
    .locals 2

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget v1, v0, Ls0/Q;->d:I

    iget v0, v0, Ls0/Q;->e:I

    invoke-static {v1, v0}, Lp3/d;->f(II)J

    move-result-wide v0

    return-wide v0
.end method

.method public final a()J
    .locals 7

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    invoke-static {v0}, Ls0/W;->h(Lu0/O;)Lu0/O;

    move-result-object v1

    iget-object v2, v1, Lu0/O;->r:Ls0/F;

    const-wide/16 v3, 0x0

    invoke-virtual {p0, v2, v3, v4}, Ls0/F;->b(Ls0/r;J)J

    move-result-wide v5

    iget-object v1, v1, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, v1, v3, v4}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide v0

    invoke-static {v5, v6, v0, v1}, Lb0/c;->g(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public final a0(J)J
    .locals 3

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {p0}, Ls0/F;->a()J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lb0/c;->h(JJ)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, Lu0/Z;->a0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final b(Ls0/r;J)J
    .locals 10

    instance-of v0, p1, Ls0/F;

    iget-object v1, p0, Ls0/F;->d:Lu0/O;

    if-eqz v0, :cond_1

    check-cast p1, Ls0/F;

    iget-object p1, p1, Ls0/F;->d:Lu0/O;

    iget-object v0, p1, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->e1()V

    iget-object v0, v1, Lu0/O;->o:Lu0/Z;

    iget-object v2, p1, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, v2}, Lu0/Z;->R0(Lu0/Z;)Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    const/4 v2, 0x0

    const-wide v3, 0xffffffffL

    const/16 v5, 0x20

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0, v2}, Lu0/O;->M0(Lu0/O;Z)J

    move-result-wide v6

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->X(J)J

    move-result-wide p1

    invoke-static {v6, v7, p1, p2}, LP0/h;->c(JJ)J

    move-result-wide p1

    invoke-virtual {v1, v0, v2}, Lu0/O;->M0(Lu0/O;Z)J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, LP0/h;->b(JJ)J

    move-result-wide p1

    shr-long v0, p1, v5

    long-to-int p3, v0

    int-to-float p3, p3

    and-long/2addr p1, v3

    long-to-int p1, p1

    int-to-float p1, p1

    invoke-static {p3, p1}, La/a;->P(FF)J

    move-result-wide p1

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ls0/W;->h(Lu0/O;)Lu0/O;

    move-result-object v0

    invoke-virtual {p1, v0, v2}, Lu0/O;->M0(Lu0/O;Z)J

    move-result-wide v6

    iget-wide v8, v0, Lu0/O;->p:J

    invoke-static {v6, v7, v8, v9}, LP0/h;->c(JJ)J

    move-result-wide v6

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->X(J)J

    move-result-wide p1

    invoke-static {v6, v7, p1, p2}, LP0/h;->c(JJ)J

    move-result-wide p1

    invoke-static {v1}, Ls0/W;->h(Lu0/O;)Lu0/O;

    move-result-object p3

    invoke-virtual {v1, p3, v2}, Lu0/O;->M0(Lu0/O;Z)J

    move-result-wide v1

    iget-wide v6, p3, Lu0/O;->p:J

    invoke-static {v1, v2, v6, v7}, LP0/h;->c(JJ)J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, LP0/h;->b(JJ)J

    move-result-wide p1

    shr-long v1, p1, v5

    long-to-int v1, v1

    int-to-float v1, v1

    and-long/2addr p1, v3

    long-to-int p1, p1

    int-to-float p1, p1

    invoke-static {v1, p1}, La/a;->P(FF)J

    move-result-wide p1

    iget-object p3, p3, Lu0/O;->o:Lu0/Z;

    iget-object p3, p3, Lu0/Z;->q:Lu0/Z;

    invoke-static {p3}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p3, v0, p1, p2}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide p1

    :goto_0
    return-wide p1

    :cond_1
    invoke-static {v1}, Ls0/W;->h(Lu0/O;)Lu0/O;

    move-result-object v0

    iget-object v1, v0, Lu0/O;->r:Ls0/F;

    invoke-virtual {p0, v1, p2, p3}, Ls0/F;->b(Ls0/r;J)J

    move-result-wide p2

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide v0

    invoke-static {p2, p3, v0, v1}, Lb0/c;->h(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final e(J)J
    .locals 2

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, p1, p2}, Lu0/Z;->e(J)J

    move-result-wide p1

    invoke-virtual {p0}, Ls0/F;->a()J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Lb0/c;->h(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final h(Ls0/r;J)J
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Ls0/F;->b(Ls0/r;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final i(J)J
    .locals 3

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {p0}, Ls0/F;->a()J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lb0/c;->h(JJ)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, Lu0/Z;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final k()Ls0/r;
    .locals 2

    invoke-virtual {p0}, Ls0/F;->U()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Lu0/Z;

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lu0/O;->r:Ls0/F;

    :cond_0
    return-object v1

    :cond_1
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public final k0(Ls0/r;[F)V
    .locals 1

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, p1, p2}, Lu0/Z;->k0(Ls0/r;[F)V

    return-void
.end method

.method public final u(Ls0/r;Z)Lb0/d;
    .locals 1

    iget-object v0, p0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0, p1, p2}, Lu0/Z;->u(Ls0/r;Z)Lb0/d;

    move-result-object p1

    return-object p1
.end method
