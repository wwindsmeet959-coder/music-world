.class public final LC/T;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LD0/g;

.field public final b:J

.field public final c:LD0/G;

.field public final d:Ly/J0;

.field public final e:LC/g0;

.field public f:J

.field public final g:LD0/g;

.field public final h:LJ0/w;

.field public final i:Ly/D0;


# direct methods
.method public constructor <init>(LJ0/w;Ly/J0;Ly/D0;LC/g0;)V
    .locals 4

    iget-object v0, p1, LJ0/w;->a:LD0/g;

    if-eqz p3, :cond_0

    iget-object v1, p3, Ly/D0;->a:LD0/G;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-wide v2, p1, LJ0/w;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LC/T;->a:LD0/g;

    iput-wide v2, p0, LC/T;->b:J

    iput-object v1, p0, LC/T;->c:LD0/G;

    iput-object p2, p0, LC/T;->d:Ly/J0;

    iput-object p4, p0, LC/T;->e:LC/g0;

    iput-wide v2, p0, LC/T;->f:J

    iput-object v0, p0, LC/T;->g:LD0/g;

    iput-object p1, p0, LC/T;->h:LJ0/w;

    iput-object p3, p0, LC/T;->i:Ly/D0;

    return-void
.end method


# virtual methods
.method public final a(LD2/c;)Ljava/util/List;
    .locals 5

    const/4 v0, 0x0

    iget-wide v1, p0, LC/T;->f:J

    invoke-static {v1, v2}, LD0/I;->b(J)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ0/i;

    if-eqz p1, :cond_0

    invoke-static {p1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    new-instance p1, LJ0/a;

    const-string v1, ""

    invoke-direct {p1, v1, v0}, LJ0/a;-><init>(Ljava/lang/String;I)V

    new-instance v1, LJ0/v;

    iget-wide v2, p0, LC/T;->f:J

    invoke-static {v2, v3}, LD0/I;->e(J)I

    move-result v2

    iget-wide v3, p0, LC/T;->f:J

    invoke-static {v3, v4}, LD0/I;->e(J)I

    move-result v3

    invoke-direct {v1, v2, v3}, LJ0/v;-><init>(II)V

    const/4 v2, 0x2

    new-array v2, v2, [LJ0/i;

    aput-object p1, v2, v0

    const/4 p1, 0x1

    aput-object v1, v2, p1

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final b()Ljava/lang/Integer;
    .locals 4

    iget-object v0, p0, LC/T;->c:LD0/G;

    if-eqz v0, :cond_0

    iget-wide v1, p0, LC/T;->f:J

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    iget-object v2, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v2, v1}, Ly/J0;->a(I)I

    invoke-virtual {v0, v1}, LD0/G;->e(I)I

    move-result v1

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v3}, LD0/G;->d(IZ)I

    move-result v0

    invoke-virtual {v2, v0}, Ly/J0;->b(I)I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final c()Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, LC/T;->c:LD0/G;

    if-eqz v0, :cond_0

    iget-wide v1, p0, LC/T;->f:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result v1

    iget-object v2, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v2, v1}, Ly/J0;->a(I)I

    invoke-virtual {v0, v1}, LD0/G;->e(I)I

    move-result v1

    invoke-virtual {v0, v1}, LD0/G;->h(I)I

    move-result v0

    invoke-virtual {v2, v0}, Ly/J0;->b(I)I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final d()Ljava/lang/Integer;
    .locals 6

    iget-object v0, p0, LC/T;->c:LD0/G;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LC/T;->q()I

    move-result v1

    :goto_0
    iget-object v2, p0, LC/T;->a:LD0/g;

    iget-object v3, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lt v1, v3, :cond_0

    iget-object v0, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    goto :goto_2

    :cond_0
    iget-object v2, p0, LC/T;->g:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-le v1, v2, :cond_1

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    invoke-virtual {v0, v2}, LD0/G;->k(I)J

    move-result-wide v2

    sget v4, LD0/I;->c:I

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    if-gt v2, v1, :cond_2

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v0, v2}, Ly/J0;->b(I)I

    move v0, v2

    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return-object v0
.end method

.method public final e()Ljava/lang/Integer;
    .locals 5

    iget-object v0, p0, LC/T;->c:LD0/G;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LC/T;->q()I

    move-result v1

    :goto_0
    if-gtz v1, :cond_0

    const/4 v0, 0x0

    goto :goto_2

    :cond_0
    iget-object v2, p0, LC/T;->g:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-le v1, v2, :cond_1

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    invoke-virtual {v0, v2}, LD0/G;->k(I)J

    move-result-wide v2

    sget v4, LD0/I;->c:I

    const/16 v4, 0x20

    shr-long/2addr v2, v4

    long-to-int v2, v2

    if-lt v2, v1, :cond_2

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v0, v2}, Ly/J0;->b(I)I

    move v0, v2

    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return-object v0
.end method

.method public final f()Z
    .locals 2

    iget-object v0, p0, LC/T;->c:LD0/G;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LC/T;->q()I

    move-result v1

    invoke-virtual {v0, v1}, LD0/G;->i(I)LO0/f;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    sget-object v1, LO0/f;->e:LO0/f;

    if-eq v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public final g(LD0/G;I)I
    .locals 6

    invoke-virtual {p0}, LC/T;->q()I

    move-result v0

    iget-object v1, p0, LC/T;->e:LC/g0;

    iget-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    if-nez v2, :cond_0

    invoke-virtual {p1, v0}, LD0/G;->c(I)Lb0/d;

    move-result-object v2

    iget v2, v2, Lb0/d;->a:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    :cond_0
    invoke-virtual {p1, v0}, LD0/G;->e(I)I

    move-result v0

    add-int/2addr v0, p2

    if-gez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object p2, p1, LD0/G;->b:LD0/n;

    iget v2, p2, LD0/n;->f:I

    if-lt v0, v2, :cond_2

    iget-object p1, p0, LC/T;->g:LD0/g;

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    return p1

    :cond_2
    invoke-virtual {p2, v0}, LD0/n;->b(I)F

    move-result v2

    const/4 v3, 0x1

    int-to-float v4, v3

    sub-float/2addr v2, v4

    iget-object v1, v1, LC/g0;->a:Ljava/lang/Float;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {p0}, LC/T;->f()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {p1, v0}, LD0/G;->g(I)F

    move-result v5

    cmpl-float v5, v4, v5

    if-gez v5, :cond_4

    :cond_3
    invoke-virtual {p0}, LC/T;->f()Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {p1, v0}, LD0/G;->f(I)F

    move-result v5

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_5

    :cond_4
    invoke-virtual {p1, v0, v3}, LD0/G;->d(IZ)I

    move-result p1

    return p1

    :cond_5
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p1, v2}, La/a;->P(FF)J

    move-result-wide v0

    invoke-virtual {p2, v0, v1}, LD0/n;->e(J)I

    move-result p1

    iget-object p2, p0, LC/T;->d:Ly/J0;

    invoke-virtual {p2, p1}, Ly/J0;->b(I)I

    return p1
.end method

.method public final h(Ly/D0;I)I
    .locals 5

    iget-object v0, p1, Ly/D0;->b:Ls0/r;

    if-eqz v0, :cond_1

    iget-object v1, p1, Ly/D0;->c:Ls0/r;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-interface {v1, v0, v2}, Ls0/r;->u(Ls0/r;Z)Lb0/d;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    :cond_1
    sget-object v0, Lb0/d;->e:Lb0/d;

    :cond_2
    iget-object v1, p0, LC/T;->h:LJ0/w;

    iget-wide v1, v1, LJ0/w;->b:J

    sget v3, LD0/I;->c:I

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int v1, v1

    iget-object v2, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v2, v1}, Ly/J0;->a(I)I

    iget-object p1, p1, Ly/D0;->a:LD0/G;

    invoke-virtual {p1, v1}, LD0/G;->c(I)Lb0/d;

    move-result-object v1

    invoke-virtual {v0}, Lb0/d;->c()F

    move-result v3

    invoke-virtual {v0}, Lb0/d;->b()F

    move-result v0

    invoke-static {v3, v0}, Lp3/d;->m(FF)J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v0

    int-to-float p2, p2

    mul-float/2addr v0, p2

    iget p2, v1, Lb0/d;->b:F

    add-float/2addr v0, p2

    iget p2, v1, Lb0/d;->a:F

    invoke-static {p2, v0}, La/a;->P(FF)J

    move-result-wide v0

    iget-object p1, p1, LD0/G;->b:LD0/n;

    invoke-virtual {p1, v0, v1}, LD0/n;->e(J)I

    move-result p1

    invoke-virtual {v2, p1}, Ly/J0;->b(I)I

    return p1
.end method

.method public final i()V
    .locals 7

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v1, p0, LC/T;->e:LC/g0;

    const/4 v2, 0x0

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v3, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1

    invoke-virtual {p0}, LC/T;->f()Z

    move-result v3

    const/4 v4, -0x1

    const-wide v5, 0xffffffffL

    if-eqz v3, :cond_0

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    iget-wide v1, p0, LC/T;->f:J

    sget v3, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1, v0}, Ly/X;->s(ILjava/lang/String;)I

    move-result v0

    if-eq v0, v4, :cond_1

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    goto :goto_0

    :cond_0
    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    iget-wide v1, p0, LC/T;->f:J

    sget v3, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1, v0}, Ly/X;->p(ILjava/lang/String;)I

    move-result v0

    if-eq v0, v4, :cond_1

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final j()V
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, LC/T;->e:LC/g0;

    iput-object v0, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-wide v1, p0, LC/T;->f:J

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Ly/X;->q(Ljava/lang/CharSequence;I)I

    move-result v1

    iget-wide v2, p0, LC/T;->f:J

    invoke-static {v2, v3}, LD0/I;->d(J)I

    move-result v2

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eq v1, v2, :cond_0

    add-int/lit8 v1, v1, 0x1

    invoke-static {v0, v1}, Ly/X;->q(Ljava/lang/CharSequence;I)I

    move-result v1

    :cond_0
    invoke-virtual {p0, v1, v1}, LC/T;->p(II)V

    :cond_1
    return-void
.end method

.method public final k()V
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, LC/T;->e:LC/g0;

    iput-object v0, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-wide v1, p0, LC/T;->f:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result v1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Ly/X;->r(Ljava/lang/CharSequence;I)I

    move-result v1

    iget-wide v2, p0, LC/T;->f:J

    invoke-static {v2, v3}, LD0/I;->e(J)I

    move-result v2

    if-ne v1, v2, :cond_0

    if-eqz v1, :cond_0

    add-int/lit8 v1, v1, -0x1

    invoke-static {v0, v1}, Ly/X;->r(Ljava/lang/CharSequence;I)I

    move-result v1

    :cond_0
    invoke-virtual {p0, v1, v1}, LC/T;->p(II)V

    :cond_1
    return-void
.end method

.method public final l()V
    .locals 7

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v1, p0, LC/T;->e:LC/g0;

    const/4 v2, 0x0

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v3, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1

    invoke-virtual {p0}, LC/T;->f()Z

    move-result v3

    const/4 v4, -0x1

    const-wide v5, 0xffffffffL

    if-eqz v3, :cond_0

    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    iget-wide v1, p0, LC/T;->f:J

    sget v3, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1, v0}, Ly/X;->p(ILjava/lang/String;)I

    move-result v0

    if-eq v0, v4, :cond_1

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    goto :goto_0

    :cond_0
    iput-object v2, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v1, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    iget-wide v1, p0, LC/T;->f:J

    sget v3, LD0/I;->c:I

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1, v0}, Ly/X;->s(ILjava/lang/String;)I

    move-result v0

    if-eq v0, v4, :cond_1

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final m()V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LC/T;->e:LC/g0;

    iput-object v0, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    invoke-virtual {p0}, LC/T;->b()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    :cond_0
    return-void
.end method

.method public final n()V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LC/T;->e:LC/g0;

    iput-object v0, v1, LC/g0;->a:Ljava/lang/Float;

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    invoke-virtual {p0}, LC/T;->c()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0, v0, v0}, LC/T;->p(II)V

    :cond_0
    return-void
.end method

.method public final o()V
    .locals 5

    iget-object v0, p0, LC/T;->g:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    sget v0, LD0/I;->c:I

    const/16 v0, 0x20

    iget-wide v1, p0, LC/T;->b:J

    shr-long v0, v1, v0

    long-to-int v0, v0

    iget-wide v1, p0, LC/T;->f:J

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int v1, v1

    invoke-static {v0, v1}, Lm0/d;->p(II)J

    move-result-wide v0

    iput-wide v0, p0, LC/T;->f:J

    :cond_0
    return-void
.end method

.method public final p(II)V
    .locals 0

    invoke-static {p1, p2}, Lm0/d;->p(II)J

    move-result-wide p1

    iput-wide p1, p0, LC/T;->f:J

    return-void
.end method

.method public final q()I
    .locals 4

    iget-wide v0, p0, LC/T;->f:J

    sget v2, LD0/I;->c:I

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    iget-object v1, p0, LC/T;->d:Ly/J0;

    invoke-virtual {v1, v0}, Ly/J0;->a(I)I

    return v0
.end method
