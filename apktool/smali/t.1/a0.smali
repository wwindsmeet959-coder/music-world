.class public final Lt/a0;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public q:Lt/Z;


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 5

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v1

    invoke-virtual {v0, v1}, Lt/Z;->a(LP0/k;)F

    move-result v0

    const/4 v1, 0x0

    int-to-float v1, v1

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    iget v0, v0, Lt/Z;->b:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/Z;->b(LP0/k;)F

    move-result v0

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    iget v0, v0, Lt/Z;->d:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v1

    invoke-virtual {v0, v1}, Lt/Z;->a(LP0/k;)F

    move-result v0

    invoke-interface {p1, v0}, LP0/b;->S(F)I

    move-result v0

    iget-object v1, p0, Lt/a0;->q:Lt/Z;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-virtual {v1, v2}, Lt/Z;->b(LP0/k;)F

    move-result v1

    invoke-interface {p1, v1}, LP0/b;->S(F)I

    move-result v1

    add-int/2addr v1, v0

    iget-object v0, p0, Lt/a0;->q:Lt/Z;

    iget v0, v0, Lt/Z;->b:F

    invoke-interface {p1, v0}, LP0/b;->S(F)I

    move-result v0

    iget-object v2, p0, Lt/a0;->q:Lt/Z;

    iget v2, v2, Lt/Z;->d:F

    invoke-interface {p1, v2}, LP0/b;->S(F)I

    move-result v2

    add-int/2addr v2, v0

    neg-int v0, v1

    neg-int v3, v2

    invoke-static {v0, p3, p4, v3}, Lp3/l;->V(IJI)J

    move-result-wide v3

    invoke-interface {p2, v3, v4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget v0, p2, Ls0/Q;->d:I

    add-int/2addr v0, v1

    invoke-static {v0, p3, p4}, Lp3/l;->A(IJ)I

    move-result v0

    iget v1, p2, Ls0/Q;->e:I

    add-int/2addr v1, v2

    invoke-static {v1, p3, p4}, Lp3/l;->z(IJ)I

    move-result p3

    new-instance p4, LS/h;

    const/16 v1, 0x8

    invoke-direct {p4, p2, p1, p0, v1}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, v0, p3, p2, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Padding must be non-negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
