.class public final Lt/B;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:I

.field public r:F


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 4

    invoke-static {p3, p4}, LP0/a;->d(J)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lt/B;->q:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, Lt/B;->r:F

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {p3, p4}, LP0/a;->j(J)I

    move-result v1

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v2

    invoke-static {v0, v1, v2}, LE1/b;->C(III)I

    move-result v0

    move v1, v0

    goto :goto_0

    :cond_0
    invoke-static {p3, p4}, LP0/a;->j(J)I

    move-result v0

    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v1

    :goto_0
    invoke-static {p3, p4}, LP0/a;->c(J)Z

    move-result v2

    if-eqz v2, :cond_1

    iget v2, p0, Lt/B;->q:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v2

    int-to-float v2, v2

    iget v3, p0, Lt/B;->r:F

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {p3, p4}, LP0/a;->i(J)I

    move-result v3

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result p3

    invoke-static {v2, v3, p3}, LE1/b;->C(III)I

    move-result p3

    move p4, p3

    goto :goto_1

    :cond_1
    invoke-static {p3, p4}, LP0/a;->i(J)I

    move-result v2

    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result p3

    move p4, p3

    move p3, v2

    :goto_1
    invoke-static {v0, v1, p3, p4}, Lp3/l;->d(IIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LB/h;

    const/16 v1, 0x9

    invoke-direct {v0, p2, v1}, LB/h;-><init>(Ls0/Q;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p3, p4, p2, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method
