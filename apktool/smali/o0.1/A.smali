.class public final Lo0/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;
.implements Lu2/d;


# instance fields
.field public final d:LQ2/h;

.field public final synthetic e:Lo0/C;

.field public f:LQ2/h;

.field public g:Lo0/j;

.field public final synthetic h:Lo0/C;


# direct methods
.method public constructor <init>(Lo0/C;LQ2/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo0/A;->h:Lo0/C;

    iput-object p2, p0, Lo0/A;->d:LQ2/h;

    iput-object p1, p0, Lo0/A;->e:Lo0/C;

    sget-object p1, Lo0/j;->e:Lo0/j;

    iput-object p1, p0, Lo0/A;->g:Lo0/j;

    return-void
.end method


# virtual methods
.method public final A(F)J
    .locals 2

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1}, LP0/b;->A(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final D(J)J
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1, p2}, LP0/b;->D(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final E(F)F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-virtual {v0}, Lo0/C;->a()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final L(J)F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1, p2}, LP0/b;->L(J)F

    move-result p1

    return p1
.end method

.method public final S(F)I
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1}, LP0/b;->S(F)I

    move-result p1

    return p1
.end method

.method public final Z(J)J
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1, p2}, LP0/b;->Z(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-virtual {v0}, Lo0/C;->a()F

    move-result v0

    return v0
.end method

.method public final c(Lo0/j;Lw2/a;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LQ2/h;

    invoke-static {p2}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v0}, LQ2/h;->r()V

    iput-object p1, p0, Lo0/A;->g:Lo0/j;

    iput-object v0, p0, Lo0/A;->f:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c0(J)F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    return p1
.end method

.method public final getContext()Lu2/i;
    .locals 1

    sget-object v0, Lu2/j;->d:Lu2/j;

    return-object v0
.end method

.method public final i()J
    .locals 9

    iget-object v0, p0, Lo0/A;->h:Lo0/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v1

    iget-object v1, v1, Lu0/D;->v:Lv0/N0;

    invoke-interface {v1}, Lv0/N0;->g()J

    move-result-wide v1

    invoke-interface {v0, v1, v2}, LP0/b;->Z(J)J

    move-result-wide v1

    iget-wide v3, v0, Lo0/C;->z:J

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v0

    const/16 v5, 0x20

    shr-long v5, v3, v5

    long-to-int v5, v5

    int-to-float v5, v5

    sub-float/2addr v0, v5

    const/4 v5, 0x0

    invoke-static {v5, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v0, v6

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    const-wide v7, 0xffffffffL

    and-long v2, v3, v7

    long-to-int v2, v2

    int-to-float v2, v2

    sub-float/2addr v1, v2

    invoke-static {v5, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    div-float/2addr v1, v6

    invoke-static {v0, v1}, Lp3/d;->m(FF)J

    move-result-wide v0

    return-wide v0
.end method

.method public final j()Lv0/N0;
    .locals 1

    iget-object v0, p0, Lo0/A;->h:Lo0/C;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->v:Lv0/N0;

    return-object v0
.end method

.method public final k(JLD2/e;Lw2/a;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p4, Lo0/x;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lo0/x;

    iget v1, v0, Lo0/x;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lo0/x;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lo0/x;

    invoke-direct {v0, p0, p4}, Lo0/x;-><init>(Lo0/A;Lw2/a;)V

    :goto_0
    iget-object p4, v0, Lo0/x;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lo0/x;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lo0/x;->d:LQ2/B;

    :try_start_0
    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V

    const-wide/16 v4, 0x0

    cmp-long p4, p1, v4

    if-gtz p4, :cond_3

    iget-object p4, p0, Lo0/A;->f:LQ2/h;

    if-eqz p4, :cond_3

    new-instance v2, Lo0/k;

    invoke-direct {v2, p1, p2}, Lo0/k;-><init>(J)V

    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v2

    invoke-virtual {p4, v2}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_3
    iget-object p4, p0, Lo0/A;->h:Lo0/C;

    invoke-virtual {p4}, LV/p;->w0()LQ2/w;

    move-result-object p4

    new-instance v2, Lo0/y;

    const/4 v4, 0x0

    invoke-direct {v2, p1, p2, p0, v4}, Lo0/y;-><init>(JLo0/A;Lu2/d;)V

    const/4 p1, 0x3

    invoke-static {p4, v4, v4, v2, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    :try_start_1
    iput-object p1, v0, Lo0/x;->d:LQ2/B;

    iput v3, v0, Lo0/x;->g:I

    invoke-interface {p3, p0, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p4, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    sget-object p2, Lo0/b;->d:Lo0/b;

    invoke-interface {p1, p2}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    return-object p4

    :goto_2
    sget-object p3, Lo0/b;->d:Lo0/b;

    invoke-interface {p1, p3}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    throw p2
.end method

.method public final l(JLr/y0;Lw2/a;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, Lo0/z;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lo0/z;

    iget v1, v0, Lo0/z;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lo0/z;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lo0/z;

    invoke-direct {v0, p0, p4}, Lo0/z;-><init>(Lo0/A;Lw2/a;)V

    :goto_0
    iget-object p4, v0, Lo0/z;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lo0/z;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Lo0/k; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iput v3, v0, Lo0/z;->f:I

    invoke-virtual {p0, p1, p2, p3, v0}, Lo0/A;->k(JLD2/e;Lw2/a;)Ljava/lang/Object;

    move-result-object p4
    :try_end_1
    .catch Lo0/k; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p4, v1, :cond_3

    return-object v1

    :catch_0
    const/4 p4, 0x0

    :cond_3
    :goto_1
    return-object p4
.end method

.method public final l0(F)J
    .locals 2

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1}, LP0/b;->l0(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-virtual {v0}, Lo0/C;->p()F

    move-result v0

    return v0
.end method

.method public final r0(I)F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-interface {v0, p1}, LP0/b;->r0(I)F

    move-result p1

    return p1
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lo0/A;->h:Lo0/C;

    iget-object v1, v0, Lo0/C;->w:LL/d;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lo0/C;->w:LL/d;

    invoke-virtual {v0, p0}, LL/d;->n(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object v0, p0, Lo0/A;->d:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final s0(F)F
    .locals 1

    iget-object v0, p0, Lo0/A;->e:Lo0/C;

    invoke-virtual {v0}, Lo0/C;->a()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method
