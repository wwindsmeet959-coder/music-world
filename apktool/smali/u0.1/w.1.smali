.class public interface abstract Lu0/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/m;


# virtual methods
.method public H(Lu0/N;Ls0/G;I)I
    .locals 3

    new-instance v0, Ls0/k;

    const/4 v1, 0x2

    const/4 v2, 0x2

    invoke-direct {v0, p2, v1, v1, v2}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x0

    const/16 v1, 0xd

    invoke-static {p3, p2, v1}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v1, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {p0, v1, v0, p2, p3}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->d()I

    move-result p1

    return p1
.end method

.method public V(Lu0/N;Ls0/G;I)I
    .locals 4

    new-instance v0, Ls0/k;

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v3, 0x2

    invoke-direct {v0, p2, v1, v2, v3}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x0

    const/16 v1, 0xd

    invoke-static {p3, p2, v1}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v1, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {p0, v1, v0, p2, p3}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->d()I

    move-result p1

    return p1
.end method

.method public abstract e(Ls0/J;Ls0/G;J)Ls0/I;
.end method

.method public k0(Lu0/N;Ls0/G;I)I
    .locals 4

    new-instance v0, Ls0/k;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x2

    invoke-direct {v0, p2, v1, v2, v3}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x0

    const/4 v1, 0x7

    invoke-static {p2, p3, v1}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v1, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {p0, v1, v0, p2, p3}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->k()I

    move-result p1

    return p1
.end method

.method public u(Lu0/N;Ls0/G;I)I
    .locals 3

    new-instance v0, Ls0/k;

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {v0, p2, v1, v1, v2}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x0

    const/4 v1, 0x7

    invoke-static {p2, p3, v1}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v1, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {p0, v1, v0, p2, p3}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->k()I

    move-result p1

    return p1
.end method
