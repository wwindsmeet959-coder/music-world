.class public final Lr/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;


# instance fields
.field public final synthetic d:LP0/b;

.field public e:Z

.field public f:Z

.field public final g:LY2/c;


# direct methods
.method public constructor <init>(LP0/b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr/W;->d:LP0/b;

    new-instance p1, LY2/c;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LY2/c;-><init>(Z)V

    iput-object p1, p0, Lr/W;->g:LY2/c;

    return-void
.end method


# virtual methods
.method public final A(F)J
    .locals 2

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->A(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final D(J)J
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->D(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final E(F)F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->E(F)F

    move-result p1

    return p1
.end method

.method public final L(J)F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->L(J)F

    move-result p1

    return p1
.end method

.method public final S(F)I
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->S(F)I

    move-result p1

    return p1
.end method

.method public final Z(J)J
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->Z(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final c(Lw2/c;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, Lr/U;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lr/U;

    iget v1, v0, Lr/U;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/U;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/U;

    invoke-direct {v0, p0, p1}, Lr/U;-><init>(Lr/W;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lr/U;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/U;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lr/U;->d:Lr/W;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, Lr/U;->d:Lr/W;

    iput v3, v0, Lr/U;->g:I

    const/4 p1, 0x0

    iget-object v2, p0, Lr/W;->g:LY2/c;

    invoke-virtual {v2, p1, v0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    const/4 p1, 0x0

    iput-boolean p1, v0, Lr/W;->e:Z

    iput-boolean p1, v0, Lr/W;->f:Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final c0(J)F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    return p1
.end method

.method public final d(Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, Lr/V;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lr/V;

    iget v1, v0, Lr/V;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/V;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/V;

    invoke-direct {v0, p0, p1}, Lr/V;-><init>(Lr/W;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lr/V;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/V;->g:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lr/V;->d:Lr/W;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lr/W;->e:Z

    if-nez p1, :cond_4

    iget-boolean p1, p0, Lr/W;->f:Z

    if-nez p1, :cond_4

    iput-object p0, v0, Lr/V;->d:Lr/W;

    iput v4, v0, Lr/V;->g:I

    iget-object p1, p0, Lr/W;->g:LY2/c;

    invoke-virtual {p1, v3, v0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    :goto_1
    iget-object p1, v0, Lr/W;->g:LY2/c;

    invoke-virtual {p1, v3}, LY2/c;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    move-object v0, p0

    :goto_2
    iget-boolean p1, v0, Lr/W;->e:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final l0(F)J
    .locals 2

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->l0(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method

.method public final r0(I)F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->r0(I)F

    move-result p1

    return p1
.end method

.method public final s0(F)F
    .locals 1

    iget-object v0, p0, Lr/W;->d:LP0/b;

    invoke-interface {v0, p1}, LP0/b;->s0(F)F

    move-result p1

    return p1
.end method
