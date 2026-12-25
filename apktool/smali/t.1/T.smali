.class public final Lt/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/s;
.implements Lt0/e;
.implements LV/o;


# instance fields
.field public final a:Lt/a;

.field public final b:LJ/j0;

.field public final c:LJ/j0;


# direct methods
.method public constructor <init>(Lt/a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt/T;->a:Lt/a;

    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, Lt/T;->b:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lt/T;->c:LJ/j0;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 6

    iget-object v0, p0, Lt/T;->b:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lt/l0;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-interface {v1, p1, v2}, Lt/l0;->d(Ls0/J;LP0/k;)I

    move-result v1

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt/l0;

    invoke-interface {v2, p1}, Lt/l0;->a(Ls0/J;)I

    move-result v2

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lt/l0;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v4

    invoke-interface {v3, p1, v4}, Lt/l0;->c(Ls0/J;LP0/k;)I

    move-result v3

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt/l0;

    invoke-interface {v0, p1}, Lt/l0;->b(Ls0/J;)I

    move-result v0

    add-int/2addr v3, v1

    add-int/2addr v0, v2

    neg-int v4, v3

    neg-int v5, v0

    invoke-static {v4, p3, p4, v5}, Lp3/l;->V(IJI)J

    move-result-wide v4

    invoke-interface {p2, v4, v5}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget v4, p2, Ls0/Q;->d:I

    add-int/2addr v4, v3

    invoke-static {v4, p3, p4}, Lp3/l;->A(IJ)I

    move-result v3

    iget v4, p2, Ls0/Q;->e:I

    add-int/2addr v4, v0

    invoke-static {v4, p3, p4}, Lp3/l;->z(IJ)I

    move-result p3

    new-instance p4, Lp/D0;

    const/4 v0, 0x1

    invoke-direct {p4, v1, v2, v0, p2}, Lp/D0;-><init>(IIILjava/lang/Object;)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, v3, p3, p2, p4}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lt/T;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lt/T;

    iget-object p1, p1, Lt/T;->a:Lt/a;

    iget-object v0, p0, Lt/T;->a:Lt/a;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f(Lt0/f;)V
    .locals 3

    sget-object v0, Lt/o0;->a:Lt0/g;

    invoke-interface {p1, v0}, Lt0/f;->c(Lt0/g;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lt/l0;

    new-instance v0, Lt/A;

    iget-object v1, p0, Lt/T;->a:Lt/a;

    invoke-direct {v0, v1, p1}, Lt/A;-><init>(Lt/a;Lt/l0;)V

    iget-object v2, p0, Lt/T;->b:LJ/j0;

    invoke-virtual {v2, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lt/i0;

    invoke-direct {v0, p1, v1}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    iget-object p1, p0, Lt/T;->c:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final getKey()Lt0/g;
    .locals 1

    sget-object v0, Lt/o0;->a:Lt0/g;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lt/T;->c:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt/l0;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lt/T;->a:Lt/a;

    invoke-virtual {v0}, Lt/a;->hashCode()I

    move-result v0

    return v0
.end method
