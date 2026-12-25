.class public abstract Lu0/O;
.super Lu0/N;
.source "SourceFile"

# interfaces
.implements Ls0/G;


# instance fields
.field public final o:Lu0/Z;

.field public p:J

.field public q:Ljava/util/LinkedHashMap;

.field public final r:Ls0/F;

.field public s:Ls0/I;

.field public final t:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lu0/Z;)V
    .locals 2

    invoke-direct {p0}, Lu0/N;-><init>()V

    iput-object p1, p0, Lu0/O;->o:Lu0/Z;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lu0/O;->p:J

    new-instance p1, Ls0/F;

    invoke-direct {p1, p0}, Ls0/F;-><init>(Lu0/O;)V

    iput-object p1, p0, Lu0/O;->r:Ls0/F;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lu0/O;->t:Ljava/util/LinkedHashMap;

    return-void
.end method

.method public static final J0(Lu0/O;Ls0/I;)V
    .locals 2

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ls0/I;->k()I

    move-result v0

    invoke-interface {p1}, Ls0/I;->d()I

    move-result v1

    invoke-static {v0, v1}, Lp3/d;->f(II)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ls0/Q;->t0(J)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, Ls0/Q;->t0(J)V

    :cond_1
    iget-object v0, p0, Lu0/O;->s:Ls0/I;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    if-eqz p1, :cond_5

    iget-object v0, p0, Lu0/O;->q:Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    :cond_3
    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lu0/O;->q:Ljava/util/LinkedHashMap;

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v0, v0, Lu0/I;->s:Lu0/E;

    invoke-virtual {v0}, Lu0/E;->f()V

    iget-object v0, p0, Lu0/O;->q:Ljava/util/LinkedHashMap;

    if-nez v0, :cond_4

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lu0/O;->q:Ljava/util/LinkedHashMap;

    :cond_4
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_5
    iput-object p1, p0, Lu0/O;->s:Ls0/I;

    return-void
.end method


# virtual methods
.method public final A0()Lu0/N;
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final B0()Ls0/r;
    .locals 1

    iget-object v0, p0, Lu0/O;->r:Ls0/F;

    return-object v0
.end method

.method public final C0()Z
    .locals 1

    iget-object v0, p0, Lu0/O;->s:Ls0/I;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final D0()Lu0/D;
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    return-object v0
.end method

.method public final E0()Ls0/I;
    .locals 2

    iget-object v0, p0, Lu0/O;->s:Ls0/I;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "LookaheadDelegate has not been measured yet when measureResult is requested."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final F0()Lu0/N;
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final G0()J
    .locals 2

    iget-wide v0, p0, Lu0/O;->p:J

    return-wide v0
.end method

.method public final I0()V
    .locals 4

    iget-wide v0, p0, Lu0/O;->p:J

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual {p0, v0, v1, v2, v3}, Lu0/O;->q0(JFLD2/c;)V

    return-void
.end method

.method public K0()V
    .locals 1

    invoke-virtual {p0}, Lu0/O;->E0()Ls0/I;

    move-result-object v0

    invoke-interface {v0}, Ls0/I;->m()V

    return-void
.end method

.method public final L0(J)V
    .locals 2

    iget-wide v0, p0, Lu0/O;->p:J

    invoke-static {v0, v1, p1, p2}, LP0/h;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    iput-wide p1, p0, Lu0/O;->p:J

    iget-object p1, p0, Lu0/O;->o:Lu0/Z;

    iget-object p2, p1, Lu0/Z;->o:Lu0/D;

    iget-object p2, p2, Lu0/D;->z:Lu0/K;

    iget-object p2, p2, Lu0/K;->s:Lu0/I;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lu0/I;->z0()V

    :cond_0
    invoke-static {p1}, Lu0/N;->H0(Lu0/Z;)V

    :cond_1
    iget-boolean p1, p0, Lu0/N;->k:Z

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lu0/O;->E0()Ls0/I;

    move-result-object p1

    new-instance p2, Lu0/j0;

    invoke-direct {p2, p1, p0}, Lu0/j0;-><init>(Ls0/I;Lu0/N;)V

    invoke-virtual {p0, p2}, Lu0/N;->y0(Lu0/j0;)V

    :cond_2
    return-void
.end method

.method public final M0(Lu0/O;Z)J
    .locals 5

    const-wide/16 v0, 0x0

    move-object v2, p0

    :goto_0
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    iget-boolean v3, v2, Lu0/N;->i:Z

    if-eqz v3, :cond_0

    if-nez p2, :cond_1

    :cond_0
    iget-wide v3, v2, Lu0/O;->p:J

    invoke-static {v0, v1, v3, v4}, LP0/h;->c(JJ)J

    move-result-wide v0

    :cond_1
    iget-object v2, v2, Lu0/O;->o:Lu0/Z;

    iget-object v2, v2, Lu0/Z;->q:Lu0/Z;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lu0/Z;->T0()Lu0/O;

    move-result-object v2

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    return-wide v0
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->a()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->u:LP0/k;

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->j()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->p()F

    move-result v0

    return v0
.end method

.method public final q0(JFLD2/c;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lu0/O;->L0(J)V

    iget-boolean p1, p0, Lu0/N;->j:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lu0/O;->K0()V

    return-void
.end method

.method public final w()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
