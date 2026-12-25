.class public final Lu0/x;
.super Lu0/O;
.source "SourceFile"


# instance fields
.field public final synthetic u:Lu0/y;


# direct methods
.method public constructor <init>(Lu0/y;)V
    .locals 0

    iput-object p1, p0, Lu0/x;->u:Lu0/y;

    invoke-direct {p0, p1}, Lu0/O;-><init>(Lu0/Z;)V

    return-void
.end method


# virtual methods
.method public final c(J)Ls0/Q;
    .locals 2

    invoke-virtual {p0, p1, p2}, Ls0/Q;->w0(J)V

    new-instance v0, LP0/a;

    invoke-direct {v0, p1, p2}, LP0/a;-><init>(J)V

    iget-object v0, p0, Lu0/x;->u:Lu0/y;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, Lu0/y;->M:Lu0/w;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1, p2}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-static {p0, p1}, Lu0/O;->J0(Lu0/O;Ls0/I;)V

    return-object p0
.end method

.method public final d(I)I
    .locals 2

    iget-object v0, p0, Lu0/x;->u:Lu0/y;

    iget-object v1, v0, Lu0/y;->M:Lu0/w;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, Lu0/w;->H(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final f0(I)I
    .locals 2

    iget-object v0, p0, Lu0/x;->u:Lu0/y;

    iget-object v1, v0, Lu0/y;->M:Lu0/w;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, Lu0/w;->u(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final i0(I)I
    .locals 2

    iget-object v0, p0, Lu0/x;->u:Lu0/y;

    iget-object v1, v0, Lu0/y;->M:Lu0/w;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, Lu0/w;->k0(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final j0(I)I
    .locals 2

    iget-object v0, p0, Lu0/x;->u:Lu0/y;

    iget-object v1, v0, Lu0/y;->M:Lu0/w;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v1, p0, v0, p1}, Lu0/w;->V(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final x0(Ls0/n;)I
    .locals 3

    invoke-static {p0, p1}, Lu0/f;->c(Lu0/N;Ls0/n;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lu0/O;->t:Ljava/util/LinkedHashMap;

    invoke-interface {v2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return v0
.end method
