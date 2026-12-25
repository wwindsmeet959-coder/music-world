.class public final Lu0/y;
.super Lu0/Z;
.source "SourceFile"


# static fields
.field public static final O:LT2/I;


# instance fields
.field public M:Lu0/w;

.field public N:Lu0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object v0

    sget v1, Lc0/u;->i:I

    sget-wide v1, Lc0/u;->f:J

    invoke-virtual {v0, v1, v2}, LT2/I;->e(J)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, LT2/I;->k(F)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LT2/I;->l(I)V

    sput-object v0, Lu0/y;->O:LT2/I;

    return-void
.end method

.method public constructor <init>(Lu0/D;Lu0/w;)V
    .locals 1

    invoke-direct {p0, p1}, Lu0/Z;-><init>(Lu0/D;)V

    iput-object p2, p0, Lu0/y;->M:Lu0/w;

    iget-object p1, p1, Lu0/D;->f:Lu0/D;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    new-instance v0, Lu0/x;

    invoke-direct {v0, p0}, Lu0/x;-><init>(Lu0/y;)V

    :cond_0
    iput-object v0, p0, Lu0/y;->N:Lu0/x;

    check-cast p2, LV/p;

    iget-object p1, p2, LV/p;->d:LV/p;

    iget p1, p1, LV/p;->f:I

    and-int/lit16 p1, p1, 0x200

    if-nez p1, :cond_1

    return-void

    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method


# virtual methods
.method public final Q0()V
    .locals 1

    iget-object v0, p0, Lu0/y;->N:Lu0/x;

    if-nez v0, :cond_0

    new-instance v0, Lu0/x;

    invoke-direct {v0, p0}, Lu0/x;-><init>(Lu0/y;)V

    iput-object v0, p0, Lu0/y;->N:Lu0/x;

    :cond_0
    return-void
.end method

.method public final T0()Lu0/O;
    .locals 1

    iget-object v0, p0, Lu0/y;->N:Lu0/x;

    return-object v0
.end method

.method public final V0()LV/p;
    .locals 1

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    check-cast v0, LV/p;

    iget-object v0, v0, LV/p;->d:LV/p;

    return-object v0
.end method

.method public final c(J)Ls0/Q;
    .locals 2

    invoke-virtual {p0, p1, p2}, Ls0/Q;->w0(J)V

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    iget-object v1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1, p2}, Lu0/w;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-virtual {p0, p1}, Lu0/Z;->k1(Ls0/I;)V

    invoke-virtual {p0}, Lu0/Z;->f1()V

    return-object p0
.end method

.method public final d(I)I
    .locals 2

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    iget-object v1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, Lu0/w;->H(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final f0(I)I
    .locals 2

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    iget-object v1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, Lu0/w;->u(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final h1(Lc0/r;Lf0/b;)V
    .locals 1

    iget-object v0, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0, p1, p2}, Lu0/Z;->N0(Lc0/r;Lf0/b;)V

    iget-object p2, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {p2}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object p2

    check-cast p2, Lv0/t;

    invoke-virtual {p2}, Lv0/t;->getShowLayoutBounds()Z

    move-result p2

    if-eqz p2, :cond_0

    sget-object p2, Lu0/y;->O:LT2/I;

    invoke-virtual {p0, p1, p2}, Lu0/Z;->O0(Lc0/r;LT2/I;)V

    :cond_0
    return-void
.end method

.method public final i0(I)I
    .locals 2

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    iget-object v1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, Lu0/w;->k0(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final j0(I)I
    .locals 2

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    iget-object v1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, p0, v1, p1}, Lu0/w;->V(Lu0/N;Ls0/G;I)I

    move-result p1

    return p1
.end method

.method public final q0(JFLD2/c;)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Lu0/Z;->i1(JFLD2/c;)V

    iget-boolean p1, p0, Lu0/N;->j:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lu0/Z;->g1()V

    invoke-virtual {p0}, Lu0/Z;->E0()Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->m()V

    iget-object p1, p0, Lu0/Z;->p:Lu0/Z;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final s1(Lu0/w;)V
    .locals 1

    iget-object v0, p0, Lu0/y;->M:Lu0/w;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    move-object v0, p1

    check-cast v0, LV/p;

    iget-object v0, v0, LV/p;->d:LV/p;

    iget v0, v0, LV/p;->f:I

    and-int/lit16 v0, v0, 0x200

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    iput-object p1, p0, Lu0/y;->M:Lu0/w;

    return-void
.end method

.method public final x0(Ls0/n;)I
    .locals 1

    iget-object v0, p0, Lu0/y;->N:Lu0/x;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lu0/O;->t:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    const/high16 p1, -0x80000000

    goto :goto_0

    :cond_1
    invoke-static {p0, p1}, Lu0/f;->c(Lu0/N;Ls0/n;)I

    move-result p1

    :goto_0
    return p1
.end method
